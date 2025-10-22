package com.pjatk.tapi.contract;

import com.pjatk.tapi.domain.model.Customer;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class CustomerDto {
    private Integer sourceId;
    private String firstName;
    private String lastName;
    private String email;

    public static CustomerDto from(Customer c){
        return CustomerDto.builder()
                .sourceId(c.getSourceId())
                .firstName(c.getFirstName())
                .lastName(c.getLastName())
                .email(c.getEmail())
                .build();
    }
}

