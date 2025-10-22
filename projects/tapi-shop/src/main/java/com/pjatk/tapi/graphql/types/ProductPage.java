
package com.pjatk.tapi.graphql.types;

import com.pjatk.tapi.domain.model.Product;

import java.util.List;

public record ProductPage(List<Product> items, int total) {}


