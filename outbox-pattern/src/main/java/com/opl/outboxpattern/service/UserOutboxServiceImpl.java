package com.opl.outboxpattern.service;

import com.opl.outboxpattern.entity.UserOutbox;
import com.opl.outboxpattern.repository.UserOutboxRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserOutboxServiceImpl implements UserOutboxService {
  private final UserOutboxRepository repository;

  @Override
  public List<UserOutbox> find() {
    return repository.find();
  }

  @Override
  public void update(UserOutbox userOutbox) {
    repository.save(userOutbox);
  }
}
