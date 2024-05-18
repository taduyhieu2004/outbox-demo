package com.opl.outboxpattern.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opl.outboxpattern.dto.UserRequest;
import com.opl.outboxpattern.dto.UserResponse;
import com.opl.outboxpattern.entity.User;
import com.opl.outboxpattern.entity.UserOutbox;
import com.opl.outboxpattern.repository.UserOutboxRepository;
import com.opl.outboxpattern.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
  private final UserRepository userRepository;
  private final UserOutboxRepository userOutboxRepository;
  private final ObjectMapper objectMapper;

  @Override
  public UserResponse create(UserRequest request) {
    log.info("create");
    User user = toEntity(request);
//    user = userRepository.save(user);

    try {
      UserOutbox userOutbox = toOutbox(request, user.getId(), "save");
      userOutboxRepository.save(userOutbox);
    } catch (JsonProcessingException e) {
      throw new RuntimeException(e);
    }


    return new UserResponse(user.getId(), user.getFullName(), user.getAddressId());
  }

  private User toEntity(UserRequest request) {
    return User.from(request.getUsername(), request.getPassword(), request.getFullName(), request.getAddress().getId());
  }

  private UserOutbox toOutbox(UserRequest request, String aggregateId, String aggregateType) throws JsonProcessingException {
    return new UserOutbox(aggregateId, aggregateType, objectMapper.writeValueAsString(request));
  }
}
