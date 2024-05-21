package com.opl.outboxconsum.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opl.outboxconsum.dto.UserRequest;
import com.opl.outboxconsum.entity.UserOutbox;
import com.opl.outboxconsum.service.AddressService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class Consumer {
  private final AddressService addressService;
  private final ObjectMapper objectMapper;

  @KafkaListener(topics = "duyhieu",groupId = "group_id")
  public void consumeMessage(String message) throws JsonProcessingException {
    log.info("Consume message: " + message);

    UserOutbox userOutbox = objectMapper.readValue(message, UserOutbox.class);
    log.info("userOutbox: " + userOutbox);
    UserRequest request = objectMapper.readValue(userOutbox.getMessagePayload(), UserRequest.class);

    addressService.create(request.getAddress());

  }
}
