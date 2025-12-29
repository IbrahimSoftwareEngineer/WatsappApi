package com.aps.service.mapper;

import com.aps.domain.CustomerOrder;
import com.aps.domain.OrderStatusHistory;
import com.aps.service.dto.OrderStatusHistoryDTO;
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
public class OrderStatusHistoryMapperImpl implements OrderStatusHistoryMapper {

    @Autowired
    private CustomerOrderMapper customerOrderMapper;

    @Override
    public OrderStatusHistory toEntity(OrderStatusHistoryDTO dto) {
        if ( dto == null ) {
            return null;
        }

        OrderStatusHistory orderStatusHistory = new OrderStatusHistory();

        orderStatusHistory.id( dto.getId() );
        orderStatusHistory.status( dto.getStatus() );
        orderStatusHistory.changeTime( dto.getChangeTime() );
        orderStatusHistory.customerOrder( customerOrderMapper.toEntity( dto.getCustomerOrder() ) );

        return orderStatusHistory;
    }

    @Override
    public List<OrderStatusHistory> toEntity(List<OrderStatusHistoryDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<OrderStatusHistory> list = new ArrayList<OrderStatusHistory>( dtoList.size() );
        for ( OrderStatusHistoryDTO orderStatusHistoryDTO : dtoList ) {
            list.add( toEntity( orderStatusHistoryDTO ) );
        }

        return list;
    }

    @Override
    public List<OrderStatusHistoryDTO> toDto(List<OrderStatusHistory> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<OrderStatusHistoryDTO> list = new ArrayList<OrderStatusHistoryDTO>( entityList.size() );
        for ( OrderStatusHistory orderStatusHistory : entityList ) {
            list.add( toDto( orderStatusHistory ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(OrderStatusHistory entity, OrderStatusHistoryDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.id( dto.getId() );
        }
        if ( dto.getStatus() != null ) {
            entity.status( dto.getStatus() );
        }
        if ( dto.getChangeTime() != null ) {
            entity.changeTime( dto.getChangeTime() );
        }
        if ( dto.getCustomerOrder() != null ) {
            if ( entity.getCustomerOrder() == null ) {
                entity.customerOrder( new CustomerOrder() );
            }
            customerOrderMapper.partialUpdate( entity.getCustomerOrder(), dto.getCustomerOrder() );
        }
    }

    @Override
    public OrderStatusHistoryDTO toDto(OrderStatusHistory s) {
        if ( s == null ) {
            return null;
        }

        OrderStatusHistoryDTO orderStatusHistoryDTO = new OrderStatusHistoryDTO();

        orderStatusHistoryDTO.setCustomerOrder( customerOrderMapper.toDto( s.getCustomerOrder() ) );
        orderStatusHistoryDTO.setId( s.getId() );
        orderStatusHistoryDTO.setStatus( s.getStatus() );
        orderStatusHistoryDTO.setChangeTime( s.getChangeTime() );

        return orderStatusHistoryDTO;
    }
}
