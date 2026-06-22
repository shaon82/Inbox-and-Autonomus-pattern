package com.shaon.autofire.metadata;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProjectMeta {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  private String aggregate;
  private String type;

  private Boolean status;

  private String eventType;

  public Long getId() {
    return id;
  }

  public ProjectMeta setId(Long id) {
    this.id = id;
    return this;
  }

  public String getAggregate() {
    return aggregate;
  }

  public ProjectMeta setAggregate(String aggregate) {
    this.aggregate = aggregate;
    return this;
  }


  public Boolean getStatus() {
    return status;
  }

  public ProjectMeta setStatus(Boolean status) {
    this.status = status;
    return this;
  }

  public String getType() {
    return type;
  }

  public ProjectMeta setType(String type) {
    this.type = type;
    return this;
  }

  public String getEventType() {
    return eventType;
  }

  public ProjectMeta setEventType(String eventType) {
    this.eventType = eventType;
    return this;
  }
}
