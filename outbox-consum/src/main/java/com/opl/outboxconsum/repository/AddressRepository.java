package com.opl.outboxconsum.repository;

import com.opl.outboxconsum.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, String> {
}
