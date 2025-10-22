package com.pjatk.tapi.web.services;

import com.pjatk.tapi.contract.ProductDto;
import com.pjatk.tapi.domain.model.Product;
import com.pjatk.tapi.domain.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repo;

    public Page<ProductDto> list(Pageable pageable){
        return repo.findAll(pageable).map(ProductDto::from);
    }

    public ProductDto getBySourceId(Integer sourceId){
        Product p = repo.findBySourceId(sourceId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        return ProductDto.from(p);
    }
}

