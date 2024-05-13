package com.opl.outboxpattern.repository;

import com.opl.outboxpattern.entity.UserOutbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserOutboxRepository extends JpaRepository<UserOutbox, String> {

  @Query(value = """
        SELECT * FROM USER_OUTBOX
        WHERE status = 0
        """, nativeQuery = true)
  List<UserOutbox> find();
}
