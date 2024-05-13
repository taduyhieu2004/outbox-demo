package com.example.kafkademo.kafka;

import com.example.kafkademo.dto.UserRequest;
import com.example.kafkademo.entity.Address;
import com.example.kafkademo.entity.UserOutbox;
import com.example.kafkademo.service.AddressService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class Consumer {
  private final AddressService addressService;
  private final ObjectMapper objectMapper;

  @KafkaListener(topics = "duyhieu", groupId = "group_id")
  public void consumeMessage(String message) throws JsonProcessingException {
    log.info("Consuming message");
    UserOutbox userOutbox = objectMapper.readValue(message, UserOutbox.class);
    UserRequest request = objectMapper.readValue(userOutbox.getMessagePayload(), UserRequest.class);

    addressService.create(request.getAddress());
  }
}
