package com.pjatk.tapi.domain.repositories;

import com.pjatk.tapi.domain.model.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CustomerRepository extends MongoRepository<Customer, String> {
    Optional<Customer> findBySourceId(Integer sourceId);
    Page<Customer> findAllByLastNameContainingIgnoreCase(String lastName, Pageable pageable);
}

