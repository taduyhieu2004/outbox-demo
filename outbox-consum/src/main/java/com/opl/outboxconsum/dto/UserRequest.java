package com.opl.outboxconsum.dto;


import com.opl.outboxconsum.entity.Address;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {
  private String username;
  private String password;
  private String fullName;
  private Address address;
}
