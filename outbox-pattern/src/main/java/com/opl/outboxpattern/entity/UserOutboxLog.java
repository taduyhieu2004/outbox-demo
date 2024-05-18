package com.opl.outboxpattern.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserOutboxLog {
  @JsonProperty("id")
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

}
