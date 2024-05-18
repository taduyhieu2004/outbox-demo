//package com.opl.outboxpattern.scheduler;
//
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.opl.outboxpattern.entity.UserOutbox;
//import com.opl.outboxpattern.service.UserOutboxService;
//import jakarta.transaction.Transactional;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
//
//@Component
//@RequiredArgsConstructor
//@Slf4j
//public class UserOutboxScheduler {
//  private final UserOutboxService userOutboxService;
//  private final KafkaTemplate<String, String> kafkaTemplate;
//  private final ObjectMapper objectMapper;
//
//  @Scheduled(fixedRate = 30000)
//  @Transactional
//  public void process() throws JsonProcessingException {
//    log.info("Processing ========> Started");
//    List<UserOutbox> userOutboxes = userOutboxService.find();
//    log.info("User Outboxes: " + userOutboxes.size());
//
//    for (UserOutbox userOutbox : userOutboxes) {
//
//      kafkaTemplate.send("duyhieu", objectMapper.writeValueAsString(userOutbox));
//      userOutbox.setStatus(1);
//      userOutboxService.update(userOutbox);
//    }
//  }
//}
