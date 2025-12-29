package com.aps.domain;

import com.aps.domain.enumeration.UserRole;
import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SetAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.Instant;

@StaticMetamodel(Customer.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class Customer_ {

	public static final String LOCATION_LAT = "locationLat";
	public static final String LAST_INTERACTION_AT = "lastInteractionAt";
	public static final String ADDRESS = "address";
	public static final String ROLE = "role";
	public static final String JOINED_AT = "joinedAt";
	public static final String ADDED_BY = "addedBy";
	public static final String DISTANCE_FROM_BUSINESS_KM = "distanceFromBusinessKm";
	public static final String WA_PHONE_NUMBER = "waPhoneNumber";
	public static final String PHONE_NUMBER = "phoneNumber";
	public static final String CARTS = "carts";
	public static final String NAME = "name";
	public static final String IS_PINCODE_VALID = "isPincodeValid";
	public static final String ORDERS = "orders";
	public static final String ID = "id";
	public static final String LOCATION_LON = "locationLon";

	
	/**
	 * @see com.aps.domain.Customer#locationLat
	 **/
	public static volatile SingularAttribute<Customer, Double> locationLat;
	
	/**
	 * @see com.aps.domain.Customer#lastInteractionAt
	 **/
	public static volatile SingularAttribute<Customer, Instant> lastInteractionAt;
	
	/**
	 * @see com.aps.domain.Customer#address
	 **/
	public static volatile SingularAttribute<Customer, String> address;
	
	/**
	 * @see com.aps.domain.Customer#role
	 **/
	public static volatile SingularAttribute<Customer, UserRole> role;
	
	/**
	 * @see com.aps.domain.Customer#joinedAt
	 **/
	public static volatile SingularAttribute<Customer, Instant> joinedAt;
	
	/**
	 * @see com.aps.domain.Customer#addedBy
	 **/
	public static volatile SingularAttribute<Customer, TeamMember> addedBy;
	
	/**
	 * @see com.aps.domain.Customer#distanceFromBusinessKm
	 **/
	public static volatile SingularAttribute<Customer, Double> distanceFromBusinessKm;
	
	/**
	 * @see com.aps.domain.Customer#waPhoneNumber
	 **/
	public static volatile SingularAttribute<Customer, String> waPhoneNumber;
	
	/**
	 * @see com.aps.domain.Customer#phoneNumber
	 **/
	public static volatile SingularAttribute<Customer, String> phoneNumber;
	
	/**
	 * @see com.aps.domain.Customer#carts
	 **/
	public static volatile SetAttribute<Customer, ShoppingCart> carts;
	
	/**
	 * @see com.aps.domain.Customer#name
	 **/
	public static volatile SingularAttribute<Customer, String> name;
	
	/**
	 * @see com.aps.domain.Customer#isPincodeValid
	 **/
	public static volatile SingularAttribute<Customer, Boolean> isPincodeValid;
	
	/**
	 * @see com.aps.domain.Customer#orders
	 **/
	public static volatile SetAttribute<Customer, CustomerOrder> orders;
	
	/**
	 * @see com.aps.domain.Customer#id
	 **/
	public static volatile SingularAttribute<Customer, Long> id;
	
	/**
	 * @see com.aps.domain.Customer
	 **/
	public static volatile EntityType<Customer> class_;
	
	/**
	 * @see com.aps.domain.Customer#locationLon
	 **/
	public static volatile SingularAttribute<Customer, Double> locationLon;

}

