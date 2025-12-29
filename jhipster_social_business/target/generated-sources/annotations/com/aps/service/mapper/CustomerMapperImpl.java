package com.aps.service.mapper;

import com.aps.domain.Customer;
import com.aps.service.dto.CustomerDTO;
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
public class CustomerMapperImpl implements CustomerMapper {

    @Autowired
    private TeamMemberMapper teamMemberMapper;

    @Override
    public List<Customer> toEntity(List<CustomerDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Customer> list = new ArrayList<Customer>( dtoList.size() );
        for ( CustomerDTO customerDTO : dtoList ) {
            list.add( toEntity( customerDTO ) );
        }

        return list;
    }

    @Override
    public List<CustomerDTO> toDto(List<Customer> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<CustomerDTO> list = new ArrayList<CustomerDTO>( entityList.size() );
        for ( Customer customer : entityList ) {
            list.add( toDto( customer ) );
        }

        return list;
    }

    @Override
    public CustomerDTO toDto(Customer s) {
        if ( s == null ) {
            return null;
        }

        CustomerDTO customerDTO = new CustomerDTO();

        customerDTO.setAddedBy( teamMemberMapper.toDtoTeamMemberName( s.getAddedBy() ) );
        customerDTO.setId( s.getId() );
        customerDTO.setWaPhoneNumber( s.getWaPhoneNumber() );
        customerDTO.setName( s.getName() );
        customerDTO.setPhoneNumber( s.getPhoneNumber() );
        customerDTO.setLocationLat( s.getLocationLat() );
        customerDTO.setLocationLon( s.getLocationLon() );
        customerDTO.setAddress( s.getAddress() );
        customerDTO.setDistanceFromBusinessKm( s.getDistanceFromBusinessKm() );
        customerDTO.setIsPincodeValid( s.getIsPincodeValid() );
        customerDTO.setRole( s.getRole() );
        customerDTO.setJoinedAt( s.getJoinedAt() );
        customerDTO.setLastInteractionAt( s.getLastInteractionAt() );

        return customerDTO;
    }

    @Override
    public Customer toEntity(CustomerDTO customerDTO) {
        if ( customerDTO == null ) {
            return null;
        }

        Customer customer = new Customer();

        customer.setId( customerDTO.getId() );
        customer.setWaPhoneNumber( customerDTO.getWaPhoneNumber() );
        customer.setName( customerDTO.getName() );
        customer.setPhoneNumber( customerDTO.getPhoneNumber() );
        customer.setLocationLat( customerDTO.getLocationLat() );
        customer.setLocationLon( customerDTO.getLocationLon() );
        customer.setAddress( customerDTO.getAddress() );
        customer.setDistanceFromBusinessKm( customerDTO.getDistanceFromBusinessKm() );
        customer.setIsPincodeValid( customerDTO.getIsPincodeValid() );
        customer.setRole( customerDTO.getRole() );
        customer.setJoinedAt( customerDTO.getJoinedAt() );
        customer.setLastInteractionAt( customerDTO.getLastInteractionAt() );
        customer.addedBy( teamMemberMapper.toEntity( customerDTO.getAddedBy() ) );

        return customer;
    }

    @Override
    public void partialUpdate(Customer entity, CustomerDTO dto) {
        if ( dto == null ) {
            return;
        }

        entity.setId( dto.getId() );
        entity.setWaPhoneNumber( dto.getWaPhoneNumber() );
        entity.setName( dto.getName() );
        entity.setPhoneNumber( dto.getPhoneNumber() );
        entity.setLocationLat( dto.getLocationLat() );
        entity.setLocationLon( dto.getLocationLon() );
        entity.setAddress( dto.getAddress() );
        entity.setDistanceFromBusinessKm( dto.getDistanceFromBusinessKm() );
        entity.setIsPincodeValid( dto.getIsPincodeValid() );
        entity.setRole( dto.getRole() );
        entity.setJoinedAt( dto.getJoinedAt() );
        entity.setLastInteractionAt( dto.getLastInteractionAt() );
        entity.addedBy( teamMemberMapper.toEntity( dto.getAddedBy() ) );
    }

    @Override
    public CustomerDTO toDtoCustomerName(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerDTO customerDTO = new CustomerDTO();

        customerDTO.setId( customer.getId() );
        customerDTO.setName( customer.getName() );

        return customerDTO;
    }
}
