package com.groupeisi.ecommerce.mapper;

import com.groupeisi.ecommerce.dto.VenteDto;
import com.groupeisi.ecommerce.entities.Vente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = ProduitMapper.class)
public interface VenteMapper {
    @Mapping(target = "product", source = "product")
    VenteDto toDto(Vente entity);
    @Mapping(target = "product", source = "product")
    Vente toEntity(VenteDto dto);
}
