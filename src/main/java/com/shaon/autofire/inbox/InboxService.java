package com.shaon.autofire.inbox;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class InboxService {


  private final InboxRepository inboxRepository;
  private static final ObjectMapper objectMapper = new ObjectMapper();


  public InboxService(InboxRepository inboxRepository) {
    this.inboxRepository = inboxRepository;
  }



  public void submit(Object object) {
    InboxEvent event = new InboxEvent();
    event.setEventType(object.getClass().getName());
    event.setPayload(toJson(object));
    event.setStatus("RECEIVED");
    event.setMessageId(java.util.UUID.randomUUID().toString());
    event.setReceivedAt(java.time.LocalDateTime.now());
    inboxRepository.save(event);
  }


  public static String toJson(Object payload) {
    try {
      return objectMapper.writeValueAsString(payload);
    } catch (Exception e) {
      throw new RuntimeException("Failed to convert object to JSON", e);
    }
  }
}
