package com.shaon.autofire;

import com.shaon.autofire.metadata.ProjectMeta;
import com.shaon.autofire.metadata.ProjectMetaService;
import com.shaon.autofire.product.ProductDto;
import com.shaon.autofire.product.ProductService;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements Runnable{

  private final ProjectMetaService projectMetaService;

  public DataLoader(ProjectMetaService projectMetaService) {
    this.projectMetaService = projectMetaService;
  }

  @EventListener(ApplicationReadyEvent.class)
  public void init(){
    new Thread(this).start();
  }

  @Override
  public void run() {

    loadData();
  }


  public void loadData() {
    ProjectMeta projectMeta = new ProjectMeta();
    projectMeta.setAggregate(ProductService.class.getName());
    projectMeta.setType(ProductDto.class.getName());
    projectMeta.setStatus(true);
    projectMeta.setEventType("SUBMITTED");
//    projectMetaService.saveProjectMeta(projectMeta);
  }
}
