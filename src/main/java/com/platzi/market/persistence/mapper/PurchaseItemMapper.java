package com.platzi.market.persistence.mapper;

import com.platzi.market.domain.PurchaseItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface PurchaseItemMapper {
    @Mappings({
        @Mapping(source = "", target = ""),
    })
    PurchaseItem purchaseItemMapper(PurchaseItem purchaseItem);
}
