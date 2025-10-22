package com.pjatk.tapi.graphql.types;

import java.util.List;

public class MutationInputs {

    public record InventoryInput(Integer quantity, String lastUpdated) {}
    public record UpsertProductInput(Integer sourceId, String name, String description, Double price,
                                     Boolean active, InventoryInput inventory) {}

    public record AddOrderItemInput(Integer productSourceId, Integer quantity) {}
    public record AddOrderInput(Integer sourceId, String orderDate, String status, List<AddOrderItemInput> items) {}
}

