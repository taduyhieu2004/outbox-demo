package com.opl.outboxpattern.service;

import com.opl.outboxpattern.entity.UserOutbox;

import java.util.List;

public interface UserOutboxService {
  List<UserOutbox> find();

  void update(UserOutbox userOutbox);
}
