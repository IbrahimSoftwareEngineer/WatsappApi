package com.aps.service.mapper;

import com.aps.domain.Customer;
import com.aps.domain.ShoppingCart;
import com.aps.service.dto.ShoppingCartDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-29T14:58:49+0530",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class ShoppingCartMapperImpl implements ShoppingCartMapper {

    @Autowired
    private CustomerMapper customerMapper;

    @Override
    public List<ShoppingCart> toEntity(List<ShoppingCartDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<ShoppingCart> list = new ArrayList<ShoppingCart>( dtoList.size() );
        for ( ShoppingCartDTO shoppingCartDTO : dtoList ) {
            list.add( toEntity( shoppingCartDTO ) );
        }

        return list;
    }

    @Override
    public List<ShoppingCartDTO> toDto(List<ShoppingCart> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ShoppingCartDTO> list = new ArrayList<ShoppingCartDTO>( entityList.size() );
        for ( ShoppingCart shoppingCart : entityList ) {
            list.add( toDto( shoppingCart ) );
        }

        return list;
    }

    @Override
    public ShoppingCartDTO toDto(ShoppingCart s) {
        if ( s == null ) {
            return null;
        }

        ShoppingCartDTO shoppingCartDTO = new ShoppingCartDTO();

        shoppingCartDTO.setCustomer( customerMapper.toDtoCustomerName( s.getCustomer() ) );
        shoppingCartDTO.setId( s.getId() );
        shoppingCartDTO.setCreatedAt( s.getCreatedAt() );
        shoppingCartDTO.setUpdatedAt( s.getUpdatedAt() );
        shoppingCartDTO.setVersion( s.getVersion() );

        return shoppingCartDTO;
    }

    @Override
    public ShoppingCart toEntity(ShoppingCartDTO shoppingCartDTO) {
        if ( shoppingCartDTO == null ) {
            return null;
        }

        ShoppingCart shoppingCart = new ShoppingCart();

        shoppingCart.setId( shoppingCartDTO.getId() );
        shoppingCart.setCreatedAt( shoppingCartDTO.getCreatedAt() );
        shoppingCart.setUpdatedAt( shoppingCartDTO.getUpdatedAt() );
        shoppingCart.setVersion( shoppingCartDTO.getVersion() );
        shoppingCart.customer( customerMapper.toEntity( shoppingCartDTO.getCustomer() ) );

        return shoppingCart;
    }

    @Override
    public void partialUpdate(ShoppingCart entity, ShoppingCartDTO dto) {
        if ( dto == null ) {
            return;
        }

        entity.setId( dto.getId() );
        entity.setCreatedAt( dto.getCreatedAt() );
        entity.setUpdatedAt( dto.getUpdatedAt() );
        entity.setVersion( dto.getVersion() );
        if ( dto.getCustomer() != null ) {
            if ( entity.getCustomer() == null ) {
                entity.customer( new Customer() );
            }
            customerMapper.partialUpdate( entity.getCustomer(), dto.getCustomer() );
        }
        else {
            entity.customer( null );
        }
    }
}
