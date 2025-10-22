package com.pjatk.tapi.graphql;

import com.pjatk.tapi.domain.model.Customer;
import com.pjatk.tapi.domain.model.Product;
import com.pjatk.tapi.domain.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class OrderItemFieldResolver {

    private final ProductRepository productRepository;

    @SchemaMapping(typeName = "OrderItem", field = "product")
    public Product product(Customer.OrderItem item) {
        if (item == null || item.getProductSourceId() == null) return null;
        return productRepository.findBySourceId(item.getProductSourceId()).orElse(null);
    }
}

