package com.groupeisi.ecommerce.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VenteDto {
    private Long id;
    private LocalDate dateP;
    private Double quantity;
    private ProduitDto product;
}
