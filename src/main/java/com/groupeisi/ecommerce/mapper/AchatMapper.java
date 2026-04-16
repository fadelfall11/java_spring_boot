package com.groupeisi.ecommerce.mapper;

import com.groupeisi.ecommerce.dto.AchatDto;
import com.groupeisi.ecommerce.entities.Achat;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = ProduitMapper.class)
public interface AchatMapper {
    @Mapping(target = "product", source = "product")
    AchatDto toDto(Achat entity);
    @Mapping(target = "product", source = "product")
    Achat toEntity(AchatDto dto);
}
