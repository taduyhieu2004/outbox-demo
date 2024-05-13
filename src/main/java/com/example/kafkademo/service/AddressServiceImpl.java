package com.example.kafkademo.service;

import com.example.kafkademo.entity.Address;
import com.example.kafkademo.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {
  private final AddressRepository repository;

  @Override
  public Address create(Address address) {
    return repository.save(address);
  }
}
