package com.aps.service.mapper;

import com.aps.domain.Customer;
import com.aps.domain.CustomerOrder;
import com.aps.service.dto.CustomerOrderDTO;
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
public class CustomerOrderMapperImpl implements CustomerOrderMapper {

    @Autowired
    private CustomerMapper customerMapper;
    @Autowired
    private TeamMemberMapper teamMemberMapper;

    @Override
    public List<CustomerOrder> toEntity(List<CustomerOrderDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<CustomerOrder> list = new ArrayList<CustomerOrder>( dtoList.size() );
        for ( CustomerOrderDTO customerOrderDTO : dtoList ) {
            list.add( toEntity( customerOrderDTO ) );
        }

        return list;
    }

    @Override
    public List<CustomerOrderDTO> toDto(List<CustomerOrder> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<CustomerOrderDTO> list = new ArrayList<CustomerOrderDTO>( entityList.size() );
        for ( CustomerOrder customerOrder : entityList ) {
            list.add( toDto( customerOrder ) );
        }

        return list;
    }

    @Override
    public CustomerOrderDTO toDto(CustomerOrder s) {
        if ( s == null ) {
            return null;
        }

        CustomerOrderDTO customerOrderDTO = new CustomerOrderDTO();

        customerOrderDTO.setDeliveryPerson( teamMemberMapper.toDtoTeamMemberName( s.getDeliveryPerson() ) );
        customerOrderDTO.setCustomer( customerMapper.toDtoCustomerName( s.getCustomer() ) );
        customerOrderDTO.setTransactionId( s.getTransactionId() );
        customerOrderDTO.setId( s.getId() );
        customerOrderDTO.setOrderTime( s.getOrderTime() );
        customerOrderDTO.setTotalAmount( s.getTotalAmount() );
        customerOrderDTO.setVersion( s.getVersion() );
        customerOrderDTO.setStatus( s.getStatus() );
        customerOrderDTO.setPaymentMethod( s.getPaymentMethod() );
        customerOrderDTO.setConfirmedAt( s.getConfirmedAt() );
        customerOrderDTO.setRemovedCustomerId( s.getRemovedCustomerId() );
        customerOrderDTO.setRemovedDeliveryPersonId( s.getRemovedDeliveryPersonId() );

        return customerOrderDTO;
    }

    @Override
    public CustomerOrder toEntity(CustomerOrderDTO customerOrderDTO) {
        if ( customerOrderDTO == null ) {
            return null;
        }

        CustomerOrder customerOrder = new CustomerOrder();

        customerOrder.id( customerOrderDTO.getId() );
        customerOrder.orderTime( customerOrderDTO.getOrderTime() );
        customerOrder.totalAmount( customerOrderDTO.getTotalAmount() );
        customerOrder.setVersion( customerOrderDTO.getVersion() );
        customerOrder.status( customerOrderDTO.getStatus() );
        customerOrder.paymentMethod( customerOrderDTO.getPaymentMethod() );
        customerOrder.confirmedAt( customerOrderDTO.getConfirmedAt() );
        customerOrder.transactionId( customerOrderDTO.getTransactionId() );
        customerOrder.deliveryPerson( teamMemberMapper.toEntity( customerOrderDTO.getDeliveryPerson() ) );
        customerOrder.removedCustomerId( customerOrderDTO.getRemovedCustomerId() );
        customerOrder.removedDeliveryPersonId( customerOrderDTO.getRemovedDeliveryPersonId() );
        customerOrder.customer( customerMapper.toEntity( customerOrderDTO.getCustomer() ) );

        return customerOrder;
    }

    @Override
    public void partialUpdate(CustomerOrder entity, CustomerOrderDTO dto) {
        if ( dto == null ) {
            return;
        }

        entity.id( dto.getId() );
        entity.orderTime( dto.getOrderTime() );
        entity.totalAmount( dto.getTotalAmount() );
        entity.setVersion( dto.getVersion() );
        entity.status( dto.getStatus() );
        entity.paymentMethod( dto.getPaymentMethod() );
        entity.confirmedAt( dto.getConfirmedAt() );
        entity.transactionId( dto.getTransactionId() );
        entity.deliveryPerson( teamMemberMapper.toEntity( dto.getDeliveryPerson() ) );
        entity.removedCustomerId( dto.getRemovedCustomerId() );
        entity.removedDeliveryPersonId( dto.getRemovedDeliveryPersonId() );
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
