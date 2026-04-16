package com.groupeisi.ecommerce.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProduitDto {
    private Long id;
    private String ref;
    private String name;
    private Double stock;
}
