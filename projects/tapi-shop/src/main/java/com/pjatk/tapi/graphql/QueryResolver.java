package com.pjatk.tapi.graphql;

import com.pjatk.tapi.domain.model.Customer;
import com.pjatk.tapi.domain.model.Product;
import com.pjatk.tapi.domain.repositories.CustomerRepository;
import com.pjatk.tapi.domain.repositories.ProductRepository;
import com.pjatk.tapi.graphql.types.ProductFilter;
import com.pjatk.tapi.graphql.types.ProductPage;
import com.pjatk.tapi.service.ProductQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Controller
@RequiredArgsConstructor
public class QueryResolver {

    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;
    private final ProductQueryService productQueryService;

    @QueryMapping
    public Product productBySourceId(@Argument Integer sourceId) {
        return productRepository.findBySourceId(sourceId)
                .orElse(null);
    }

    @QueryMapping
    public ProductPage products(@Argument ProductFilter filter,
                                @Argument Integer offset,
                                @Argument Integer limit) {
        return productQueryService.find(filter, offset, limit);
    }

    @QueryMapping
    public Customer customerBySourceId(@Argument Integer sourceId) {
        return customerRepository.findBySourceId(sourceId)
                .orElse(null);
    }

    @QueryMapping
    public List<Customer> customers(@Argument Integer offset, @Argument Integer limit) {
        int off = (offset == null ? 0 : offset);
        int lim = (limit == null ? 20 : limit);
        // Offset/limit dla kolekcji customers
        return customerRepository.findAll().stream()
                .skip(off)
                .limit(lim)
                .toList();
    }
}

