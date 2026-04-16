package com.groupeisi.ecommerce.mapper;

import com.groupeisi.ecommerce.dto.ProduitDto;
import com.groupeisi.ecommerce.entities.Produit;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProduitMapper {
    ProduitDto toDto(Produit entity);
    Produit toEntity(ProduitDto dto);
}
