package com.pjatk.tapi.domain.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
@Document("products")
public class Product {
    @Id private String id;
    @Indexed(unique = true)
    @Field("source_id") private Integer sourceId;
    private String name;
    private String description;
    private Double price;
    private Boolean active;
    private Inventory inventory;

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Inventory {
        private Integer quantity;
        @Field("last_updated") private String lastUpdated;
    }
}

