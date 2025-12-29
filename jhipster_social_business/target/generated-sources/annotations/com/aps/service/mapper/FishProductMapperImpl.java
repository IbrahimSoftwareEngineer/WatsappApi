package com.aps.service.mapper;

import com.aps.domain.FishProduct;
import com.aps.service.dto.FishProductDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-29T14:58:49+0530",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class FishProductMapperImpl implements FishProductMapper {

    @Override
    public FishProductDTO toDto(FishProduct entity) {
        if ( entity == null ) {
            return null;
        }

        FishProductDTO fishProductDTO = new FishProductDTO();

        fishProductDTO.setId( entity.getId() );
        fishProductDTO.setName( entity.getName() );
        fishProductDTO.setPricePerKg( entity.getPricePerKg() );
        fishProductDTO.setVersion( entity.getVersion() );
        fishProductDTO.setImageUrl( entity.getImageUrl() );
        fishProductDTO.setDescription( entity.getDescription() );
        fishProductDTO.setIsAvailable( entity.getIsAvailable() );
        fishProductDTO.setCreatedAt( entity.getCreatedAt() );

        return fishProductDTO;
    }

    @Override
    public List<FishProduct> toEntity(List<FishProductDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<FishProduct> list = new ArrayList<FishProduct>( dtoList.size() );
        for ( FishProductDTO fishProductDTO : dtoList ) {
            list.add( toEntity( fishProductDTO ) );
        }

        return list;
    }

    @Override
    public List<FishProductDTO> toDto(List<FishProduct> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<FishProductDTO> list = new ArrayList<FishProductDTO>( entityList.size() );
        for ( FishProduct fishProduct : entityList ) {
            list.add( toDto( fishProduct ) );
        }

        return list;
    }

    @Override
    public FishProduct toEntity(FishProductDTO fishProductDTO) {
        if ( fishProductDTO == null ) {
            return null;
        }

        FishProduct fishProduct = new FishProduct();

        fishProduct.setId( fishProductDTO.getId() );
        fishProduct.setName( fishProductDTO.getName() );
        fishProduct.setPricePerKg( fishProductDTO.getPricePerKg() );
        fishProduct.setVersion( fishProductDTO.getVersion() );
        fishProduct.setImageUrl( fishProductDTO.getImageUrl() );
        fishProduct.setDescription( fishProductDTO.getDescription() );
        fishProduct.setIsAvailable( fishProductDTO.getIsAvailable() );
        fishProduct.setCreatedAt( fishProductDTO.getCreatedAt() );

        return fishProduct;
    }

    @Override
    public void partialUpdate(FishProduct entity, FishProductDTO dto) {
        if ( dto == null ) {
            return;
        }

        entity.setId( dto.getId() );
        entity.setName( dto.getName() );
        entity.setPricePerKg( dto.getPricePerKg() );
        entity.setVersion( dto.getVersion() );
        entity.setImageUrl( dto.getImageUrl() );
        entity.setDescription( dto.getDescription() );
        entity.setIsAvailable( dto.getIsAvailable() );
        entity.setCreatedAt( dto.getCreatedAt() );
    }
}
