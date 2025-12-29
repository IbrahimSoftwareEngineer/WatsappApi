package com.aps.service.mapper;

import com.aps.domain.FishProduct;
import com.aps.domain.ProductImage;
import com.aps.service.dto.FishProductDTO;
import com.aps.service.dto.ProductImageDTO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-29T14:58:49+0530",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class ProductImageMapperImpl implements ProductImageMapper {

    @Override
    public ProductImage toEntity(ProductImageDTO dto) {
        if ( dto == null ) {
            return null;
        }

        ProductImage productImage = new ProductImage();

        byte[] imageData = dto.getImageData();
        if ( imageData != null ) {
            productImage.setImageData( Arrays.copyOf( imageData, imageData.length ) );
        }
        productImage.setMimeType( dto.getMimeType() );
        productImage.setId( dto.getId() );
        productImage.setImageUrl( dto.getImageUrl() );
        productImage.setDisplayOrder( dto.getDisplayOrder() );
        productImage.product( fishProductDTOToFishProduct( dto.getProduct() ) );

        return productImage;
    }

    @Override
    public List<ProductImage> toEntity(List<ProductImageDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<ProductImage> list = new ArrayList<ProductImage>( dtoList.size() );
        for ( ProductImageDTO productImageDTO : dtoList ) {
            list.add( toEntity( productImageDTO ) );
        }

        return list;
    }

    @Override
    public List<ProductImageDTO> toDto(List<ProductImage> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ProductImageDTO> list = new ArrayList<ProductImageDTO>( entityList.size() );
        for ( ProductImage productImage : entityList ) {
            list.add( toDto( productImage ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(ProductImage entity, ProductImageDTO dto) {
        if ( dto == null ) {
            return;
        }

        byte[] imageData = dto.getImageData();
        if ( imageData != null ) {
            entity.setImageData( Arrays.copyOf( imageData, imageData.length ) );
        }
        if ( dto.getMimeType() != null ) {
            entity.setMimeType( dto.getMimeType() );
        }
        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getImageUrl() != null ) {
            entity.setImageUrl( dto.getImageUrl() );
        }
        if ( dto.getDisplayOrder() != null ) {
            entity.setDisplayOrder( dto.getDisplayOrder() );
        }
        if ( dto.getProduct() != null ) {
            if ( entity.getProduct() == null ) {
                entity.product( new FishProduct() );
            }
            fishProductDTOToFishProduct1( dto.getProduct(), entity.getProduct() );
        }
    }

    @Override
    public ProductImageDTO toDto(ProductImage s) {
        if ( s == null ) {
            return null;
        }

        ProductImageDTO productImageDTO = new ProductImageDTO();

        productImageDTO.setProduct( toDtoFishProductName( s.getProduct() ) );
        productImageDTO.setId( s.getId() );
        productImageDTO.setImageUrl( s.getImageUrl() );
        productImageDTO.setDisplayOrder( s.getDisplayOrder() );
        byte[] imageData = s.getImageData();
        if ( imageData != null ) {
            productImageDTO.setImageData( Arrays.copyOf( imageData, imageData.length ) );
        }
        productImageDTO.setMimeType( s.getMimeType() );

        return productImageDTO;
    }

    @Override
    public FishProductDTO toDtoFishProductName(FishProduct fishProduct) {
        if ( fishProduct == null ) {
            return null;
        }

        FishProductDTO fishProductDTO = new FishProductDTO();

        fishProductDTO.setId( fishProduct.getId() );
        fishProductDTO.setName( fishProduct.getName() );

        return fishProductDTO;
    }

    protected FishProduct fishProductDTOToFishProduct(FishProductDTO fishProductDTO) {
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

    protected void fishProductDTOToFishProduct1(FishProductDTO fishProductDTO, FishProduct mappingTarget) {
        if ( fishProductDTO == null ) {
            return;
        }

        if ( fishProductDTO.getId() != null ) {
            mappingTarget.setId( fishProductDTO.getId() );
        }
        if ( fishProductDTO.getName() != null ) {
            mappingTarget.setName( fishProductDTO.getName() );
        }
        if ( fishProductDTO.getPricePerKg() != null ) {
            mappingTarget.setPricePerKg( fishProductDTO.getPricePerKg() );
        }
        if ( fishProductDTO.getVersion() != null ) {
            mappingTarget.setVersion( fishProductDTO.getVersion() );
        }
        if ( fishProductDTO.getImageUrl() != null ) {
            mappingTarget.setImageUrl( fishProductDTO.getImageUrl() );
        }
        if ( fishProductDTO.getDescription() != null ) {
            mappingTarget.setDescription( fishProductDTO.getDescription() );
        }
        if ( fishProductDTO.getIsAvailable() != null ) {
            mappingTarget.setIsAvailable( fishProductDTO.getIsAvailable() );
        }
        if ( fishProductDTO.getCreatedAt() != null ) {
            mappingTarget.setCreatedAt( fishProductDTO.getCreatedAt() );
        }
    }
}
