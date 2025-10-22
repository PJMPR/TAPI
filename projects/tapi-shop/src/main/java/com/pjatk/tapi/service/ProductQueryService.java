package com.pjatk.tapi.service;

import com.pjatk.tapi.domain.model.Product;
import com.pjatk.tapi.graphql.types.ProductFilter;
import com.pjatk.tapi.graphql.types.ProductPage;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductQueryService {

    private final MongoTemplate mongoTemplate;

    public ProductPage find(ProductFilter filter, Integer offset, Integer limit) {
        if (offset == null) offset = 0;
        if (limit == null) limit = 20;

        Query q = new Query();

        List<Criteria> and = new ArrayList<>();

        if (filter != null) {
            if (filter.q() != null && !filter.q().isBlank()) {
                String regex = "(?i).*" + escapeRegex(filter.q().trim()) + ".*";
                and.add(new Criteria().orOperator(
                        Criteria.where("name").regex(regex),
                        Criteria.where("description").regex(regex)
                ));
            }
            if (filter.active() != null) {
                and.add(Criteria.where("active").is(filter.active()));
            }
            if (filter.minPrice() != null || filter.maxPrice() != null) {
                Criteria priceC = Criteria.where("price");
                if (filter.minPrice() != null) priceC = priceC.gte(filter.minPrice());
                if (filter.maxPrice() != null) priceC = priceC.lte(filter.maxPrice());
                and.add(priceC);
            }
        }

        if (!and.isEmpty()) {
            q.addCriteria(new Criteria().andOperator(and.toArray(new Criteria[0])));
        }

        // total przed nałożeniem offset/limit
        long total = mongoTemplate.count(q, Product.class);

        // Paginacja offset/limit
        q.skip(offset).limit(limit);

        List<Product> items = mongoTemplate.find(q, Product.class);
        return new ProductPage(items, (int) total);
    }

    private String escapeRegex(String in) {
        return in.replaceAll("([\\\\.*+?\\[^\\]$(){}=!<>|:-])", "\\\\$1");
    }
}

