package com.aps.service.mapper;

import com.aps.domain.CartItem;
import com.aps.domain.FishProduct;
import com.aps.domain.ShoppingCart;
import com.aps.service.dto.CartItemDTO;
import com.aps.service.dto.FishProductDTO;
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
public class CartItemMapperImpl implements CartItemMapper {

    @Autowired
    private FishProductMapper fishProductMapper;
    @Autowired
    private ShoppingCartMapper shoppingCartMapper;

    @Override
    public CartItem toEntity(CartItemDTO dto) {
        if ( dto == null ) {
            return null;
        }

        CartItem cartItem = new CartItem();

        cartItem.setId( dto.getId() );
        cartItem.setQuantityKg( dto.getQuantityKg() );
        cartItem.setAddedAt( dto.getAddedAt() );
        cartItem.product( fishProductMapper.toEntity( dto.getProduct() ) );
        cartItem.cart( shoppingCartMapper.toEntity( dto.getCart() ) );

        return cartItem;
    }

    @Override
    public List<CartItem> toEntity(List<CartItemDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<CartItem> list = new ArrayList<CartItem>( dtoList.size() );
        for ( CartItemDTO cartItemDTO : dtoList ) {
            list.add( toEntity( cartItemDTO ) );
        }

        return list;
    }

    @Override
    public List<CartItemDTO> toDto(List<CartItem> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<CartItemDTO> list = new ArrayList<CartItemDTO>( entityList.size() );
        for ( CartItem cartItem : entityList ) {
            list.add( toDto( cartItem ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(CartItem entity, CartItemDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getQuantityKg() != null ) {
            entity.setQuantityKg( dto.getQuantityKg() );
        }
        if ( dto.getAddedAt() != null ) {
            entity.setAddedAt( dto.getAddedAt() );
        }
        if ( dto.getProduct() != null ) {
            if ( entity.getProduct() == null ) {
                entity.product( new FishProduct() );
            }
            fishProductMapper.partialUpdate( entity.getProduct(), dto.getProduct() );
        }
        if ( dto.getCart() != null ) {
            if ( entity.getCart() == null ) {
                entity.cart( new ShoppingCart() );
            }
            shoppingCartMapper.partialUpdate( entity.getCart(), dto.getCart() );
        }
    }

    @Override
    public CartItemDTO toDto(CartItem s) {
        if ( s == null ) {
            return null;
        }

        CartItemDTO cartItemDTO = new CartItemDTO();

        cartItemDTO.setProduct( toDtoFishProductName( s.getProduct() ) );
        cartItemDTO.setCart( toDtoShoppingCartId( s.getCart() ) );
        cartItemDTO.setId( s.getId() );
        cartItemDTO.setQuantityKg( s.getQuantityKg() );
        cartItemDTO.setAddedAt( s.getAddedAt() );

        return cartItemDTO;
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

    @Override
    public ShoppingCartDTO toDtoShoppingCartId(ShoppingCart shoppingCart) {
        if ( shoppingCart == null ) {
            return null;
        }

        ShoppingCartDTO shoppingCartDTO = new ShoppingCartDTO();

        shoppingCartDTO.setId( shoppingCart.getId() );

        return shoppingCartDTO;
    }
}
