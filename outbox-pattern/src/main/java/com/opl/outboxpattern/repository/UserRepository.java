package com.opl.outboxpattern.repository;

import com.opl.outboxpattern.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
}
