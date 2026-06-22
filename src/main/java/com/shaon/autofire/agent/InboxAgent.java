package com.shaon.autofire.agent;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.shaon.autofire.inbox.InboxEvent;
import com.shaon.autofire.inbox.InboxRepository;
import com.shaon.autofire.metadata.ProjectMeta;
import com.shaon.autofire.metadata.ProjectMetaRepository;
import java.lang.reflect.Method;
import java.util.List;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationContext;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class InboxAgent  implements Runnable{

  private final InboxRepository inboxRepository;
  private final ProjectMetaRepository projectMetaRepository;
  private final ApplicationContext applicationContext;

  private final ObjectMapper objectMapper;


  private volatile boolean running = true;

  public InboxAgent(InboxRepository inboxRepository, ProjectMetaRepository projectMetaRepository,
      ApplicationContext applicationContext,
      ObjectMapper objectMapper) {
    this.inboxRepository = inboxRepository;
    this.projectMetaRepository = projectMetaRepository;
    this.applicationContext = applicationContext;
    this.objectMapper = objectMapper;
  }

  @EventListener(ApplicationReadyEvent.class)
  public void init(){
    Thread.ofVirtual().start(this);
  }

  @Override
  public void run() {
    System.out.println("InboxAgent started...");
    while (running) {
      try {
        List<InboxEvent> jobs =
            inboxRepository.findByStatus("RECEIVED");

        for (InboxEvent job : jobs) {
          process(job);
        }
        System.out.println("Processing inbox events...");
        Thread.sleep(5000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.out.println("InboxAgent interrupted, stopping...");
      }
    }
  }


  private void process(InboxEvent job) {

    try {

      ProjectMeta meta =
          projectMetaRepository
              .findByStatus(
                  true)
              .orElseThrow();

      Class<?> dtoClass =
          Class.forName(meta.getType());

      Object dto =
          objectMapper.readValue(
              job.getPayload(),
              dtoClass);

      Class<?> serviceClass =
          Class.forName(meta.getAggregate());

      Object serviceBean =
          applicationContext.getBean(serviceClass);

      Method method =
          serviceClass.getMethod("save", dtoClass);

      method.invoke(serviceBean, dto);

      job.setStatus("DONE");
      inboxRepository.save(job);

    } catch (Exception ex) {

      job.setStatus("FAILED");
      inboxRepository.save(job);

      ex.printStackTrace();
    }
  }
}
