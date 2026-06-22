package com.shaon.autofire.metadata;

import org.springframework.stereotype.Service;

@Service
public class ProjectMetaService {

  private final ProjectMetaRepository projectMetaRepository;

  public ProjectMetaService(ProjectMetaRepository projectMetaRepository) {
    this.projectMetaRepository = projectMetaRepository;
  }



  public void saveProjectMeta(ProjectMeta projectMeta) {
    projectMetaRepository.save(projectMeta);
  }
}
