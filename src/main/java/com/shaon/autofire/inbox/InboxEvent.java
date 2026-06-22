package com.shaon.autofire.inbox;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import java.time.LocalDateTime;

@Entity
public class InboxEvent {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(nullable = false)
  private String messageId;

  private String eventType;

  @Lob
  private String payload;

  private String status; // SUBMIT ,RECEIVED, PROCESSED, FAILED

  private int retryCount;

  private LocalDateTime receivedAt;

  private LocalDateTime processedAt;

  private String errorMessage;

  public String getId() {
    return id;
  }

  public InboxEvent setId(String id) {
    this.id = id;
    return this;
  }

  public String getMessageId() {
    return messageId;
  }

  public InboxEvent setMessageId(String messageId) {
    this.messageId = messageId;
    return this;
  }

  public String getEventType() {
    return eventType;
  }

  public InboxEvent setEventType(String eventType) {
    this.eventType = eventType;
    return this;
  }

  public String getPayload() {
    return payload;
  }

  public InboxEvent setPayload(String payload) {
    this.payload = payload;
    return this;
  }

  public String getStatus() {
    return status;
  }

  public InboxEvent setStatus(String status) {
    this.status = status;
    return this;
  }

  public int getRetryCount() {
    return retryCount;
  }

  public InboxEvent setRetryCount(int retryCount) {
    this.retryCount = retryCount;
    return this;
  }

  public LocalDateTime getReceivedAt() {
    return receivedAt;
  }

  public InboxEvent setReceivedAt(LocalDateTime receivedAt) {
    this.receivedAt = receivedAt;
    return this;
  }

  public LocalDateTime getProcessedAt() {
    return processedAt;
  }

  public InboxEvent setProcessedAt(LocalDateTime processedAt) {
    this.processedAt = processedAt;
    return this;
  }

  public String getErrorMessage() {
    return errorMessage;
  }

  public InboxEvent setErrorMessage(String errorMessage) {
    this.errorMessage = errorMessage;
    return this;
  }
}
