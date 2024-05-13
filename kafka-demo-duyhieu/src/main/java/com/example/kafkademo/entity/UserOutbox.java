package com.example.kafkademo.entity;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserOutbox {
  private String id;
  private String aggregateId;
  private String aggregateType;
  private String messageType;
  private String messagePayload;
  private String creationDate;
  private int status;

}
