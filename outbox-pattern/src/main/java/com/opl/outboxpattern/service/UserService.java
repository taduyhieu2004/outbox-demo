package com.opl.outboxpattern.service;

import com.opl.outboxpattern.dto.UserRequest;
import com.opl.outboxpattern.dto.UserResponse;
import com.opl.outboxpattern.entity.User;

public interface UserService {
  UserResponse create(UserRequest request);
}
