package com.opl.outboxconsum.service;

import com.opl.outboxconsum.entity.Address;
import com.opl.outboxconsum.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService{
  private final AddressRepository repository;
  @Override
  public Address create(Address address) {
    return repository.save(address);
  }
}
