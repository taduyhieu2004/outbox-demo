package com.opl.outboxpattern.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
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
  @JsonProperty("aggregate_id")
  private String aggregateId;
  @JsonProperty("aggregate_type")
  private String aggregateType;
  @JsonProperty("message_type")
  private String messageType;
  @JsonProperty("message_payload")
  private String messagePayload;
  @JsonProperty("creation_date")
  private String creationDate;
  @JsonProperty("status")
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
