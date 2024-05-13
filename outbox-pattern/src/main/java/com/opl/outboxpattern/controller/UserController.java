package com.opl.outboxpattern.controller;

import com.opl.outboxpattern.dto.UserRequest;
import com.opl.outboxpattern.dto.UserResponse;
import com.opl.outboxpattern.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UserController {
  private final UserService userService;

  @PostMapping
  public UserResponse create(
        @RequestBody UserRequest user
  ){
    return userService.create(user);
  }
}
