package com.pjatk.tapi.graphql.types;

public record ProductFilter(
        String q,
        Boolean active,
        Double minPrice,
        Double maxPrice
) {}
