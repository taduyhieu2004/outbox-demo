package com.opl.outboxpattern.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Data
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
@Table(name = "users")
public class User {
  @Id
  private String id;
  private String username;
  private String password;
  private String fullName;
  private String addressId;

  public static User from(String username, String password, String fullName, String addressId) {
    return User.of(
          UUID.randomUUID().toString(),
          username,
          password,
          fullName,
          addressId
    );
  }

}
