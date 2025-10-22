package com.pjatk.tapi.domain.repositories;


import com.pjatk.tapi.domain.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends MongoRepository<Product, String> {
    Optional<Product> findBySourceId(Integer sourceId);
    Page<Product> findByActiveTrue(Pageable pageable);


    List<Product> findByActive(Boolean active);
    List<Product> findByPriceBetween(Double min, Double max);
    List<Product> findByNameRegexIgnoreCase(String regex);
    List<Product> findByDescriptionRegexIgnoreCase(String regex);
}

