package com.opl.outboxpattern.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserOutbox {
  @Id
  private String id;
  private String aggregateId;
  private String aggregateType;
  private String messageType;
  private String messagePayload;
  private String creationDate;
  private int status;

  public UserOutbox(String aggregateId, String aggregateType, String messagePayload) {
    this.aggregateId = aggregateId;
    this.aggregateType = aggregateType;
    this.messagePayload = messagePayload;
    this.id = UUID.randomUUID().toString();
    this.creationDate = LocalDate.now().toString();
    this.messageType = null;
    this.status = 0;
  }

}
