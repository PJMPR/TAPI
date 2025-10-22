package com.pjatk.tapi.domain.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
@Document("customers")
public class Customer {
    @Id private String id;
    @Indexed(unique = true)
    @Field("source_id") private Integer sourceId;
    @Field("first_name") private String firstName;
    @Field("last_name") private String lastName;
    @Indexed(unique = true)
    private String email;
    @Field("registration_date") private String registrationDate;
    private Address address;
    private List<Order> orders;

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Address {
        private String street;
        private String city;
        @Field("zip_code") private String zipCode;
        private String country;
    }

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class Order {
        @Field("source_id")private Integer sourceId;
        @Field("order_date")private String orderDate;
        private String status; // new/shipped/delivered/cancelled
        private List<OrderItem> items;
    }

    @Data @NoArgsConstructor @AllArgsConstructor @Builder
    public static class OrderItem {
        @Field("product_source_id")private Integer productSourceId;
        private Integer quantity;
    }
}

