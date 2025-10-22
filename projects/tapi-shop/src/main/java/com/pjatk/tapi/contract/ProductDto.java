package com.pjatk.tapi.contract;


import com.pjatk.tapi.domain.model.Product;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ProductDto {
    private Integer sourceId;
    private String name;
    private String description;
    private Double price;
    private Boolean active;
    private Integer inventoryQuantity;

    public static ProductDto from(Product p){
        return ProductDto.builder()
                .sourceId(p.getSourceId())
                .name(p.getName())
                .description(p.getDescription())
                .price(p.getPrice())
                .active(p.getActive())
                .inventoryQuantity(p.getInventory()!=null ? p.getInventory().getQuantity() : null)
                .build();
    }
}

