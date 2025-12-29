package com.aps.service.mapper;

import com.aps.domain.CustomerOrder;
import com.aps.domain.FishProduct;
import com.aps.domain.OrderItem;
import com.aps.service.dto.CustomerOrderDTO;
import com.aps.service.dto.FishProductDTO;
import com.aps.service.dto.OrderItemDTO;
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
public class OrderItemMapperImpl implements OrderItemMapper {

    @Autowired
    private FishProductMapper fishProductMapper;
    @Autowired
    private CustomerOrderMapper customerOrderMapper;

    @Override
    public OrderItem toEntity(OrderItemDTO dto) {
        if ( dto == null ) {
            return null;
        }

        OrderItem orderItem = new OrderItem();

        orderItem.setId( dto.getId() );
        orderItem.setQuantityKg( dto.getQuantityKg() );
        orderItem.setPriceAtOrder( dto.getPriceAtOrder() );
        orderItem.product( fishProductMapper.toEntity( dto.getProduct() ) );
        orderItem.order( customerOrderMapper.toEntity( dto.getOrder() ) );

        return orderItem;
    }

    @Override
    public List<OrderItem> toEntity(List<OrderItemDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<OrderItem> list = new ArrayList<OrderItem>( dtoList.size() );
        for ( OrderItemDTO orderItemDTO : dtoList ) {
            list.add( toEntity( orderItemDTO ) );
        }

        return list;
    }

    @Override
    public List<OrderItemDTO> toDto(List<OrderItem> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<OrderItemDTO> list = new ArrayList<OrderItemDTO>( entityList.size() );
        for ( OrderItem orderItem : entityList ) {
            list.add( toDto( orderItem ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(OrderItem entity, OrderItemDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getQuantityKg() != null ) {
            entity.setQuantityKg( dto.getQuantityKg() );
        }
        if ( dto.getPriceAtOrder() != null ) {
            entity.setPriceAtOrder( dto.getPriceAtOrder() );
        }
        if ( dto.getProduct() != null ) {
            if ( entity.getProduct() == null ) {
                entity.product( new FishProduct() );
            }
            fishProductMapper.partialUpdate( entity.getProduct(), dto.getProduct() );
        }
        if ( dto.getOrder() != null ) {
            if ( entity.getOrder() == null ) {
                entity.order( new CustomerOrder() );
            }
            customerOrderMapper.partialUpdate( entity.getOrder(), dto.getOrder() );
        }
    }

    @Override
    public OrderItemDTO toDto(OrderItem s) {
        if ( s == null ) {
            return null;
        }

        OrderItemDTO orderItemDTO = new OrderItemDTO();

        orderItemDTO.setProduct( toDtoFishProductName( s.getProduct() ) );
        orderItemDTO.setOrder( toDtoCustomerOrderId( s.getOrder() ) );
        orderItemDTO.setId( s.getId() );
        orderItemDTO.setQuantityKg( s.getQuantityKg() );
        orderItemDTO.setPriceAtOrder( s.getPriceAtOrder() );

        return orderItemDTO;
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
    public CustomerOrderDTO toDtoCustomerOrderId(CustomerOrder customerOrder) {
        if ( customerOrder == null ) {
            return null;
        }

        CustomerOrderDTO customerOrderDTO = new CustomerOrderDTO();

        customerOrderDTO.setId( customerOrder.getId() );

        return customerOrderDTO;
    }
}
