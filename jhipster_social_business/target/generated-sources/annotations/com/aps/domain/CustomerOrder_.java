package com.aps.domain;

import com.aps.domain.enumeration.OrderStatus;
import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SetAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.math.BigDecimal;
import java.time.Instant;

@StaticMetamodel(CustomerOrder.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class CustomerOrder_ {

	public static final String REMOVED_DELIVERY_PERSON_ID = "removedDeliveryPersonId";
	public static final String DELIVERY_PERSON = "deliveryPerson";
	public static final String VERSION = "version";
	public static final String TRANSACTION_ID = "transactionId";
	public static final String TOTAL_AMOUNT = "totalAmount";
	public static final String ORDER_TIME = "orderTime";
	public static final String REMOVED_CUSTOMER_ID = "removedCustomerId";
	public static final String PAYMENT_METHOD = "paymentMethod";
	public static final String ID = "id";
	public static final String CONFIRMED_AT = "confirmedAt";
	public static final String ITEMS = "items";
	public static final String STATUS = "status";
	public static final String CUSTOMER = "customer";

	
	/**
	 * @see com.aps.domain.CustomerOrder#removedDeliveryPersonId
	 **/
	public static volatile SingularAttribute<CustomerOrder, Long> removedDeliveryPersonId;
	
	/**
	 * @see com.aps.domain.CustomerOrder#deliveryPerson
	 **/
	public static volatile SingularAttribute<CustomerOrder, TeamMember> deliveryPerson;
	
	/**
	 * @see com.aps.domain.CustomerOrder#version
	 **/
	public static volatile SingularAttribute<CustomerOrder, Long> version;
	
	/**
	 * @see com.aps.domain.CustomerOrder#transactionId
	 **/
	public static volatile SingularAttribute<CustomerOrder, String> transactionId;
	
	/**
	 * @see com.aps.domain.CustomerOrder#totalAmount
	 **/
	public static volatile SingularAttribute<CustomerOrder, BigDecimal> totalAmount;
	
	/**
	 * @see com.aps.domain.CustomerOrder#orderTime
	 **/
	public static volatile SingularAttribute<CustomerOrder, Instant> orderTime;
	
	/**
	 * @see com.aps.domain.CustomerOrder#removedCustomerId
	 **/
	public static volatile SingularAttribute<CustomerOrder, Long> removedCustomerId;
	
	/**
	 * @see com.aps.domain.CustomerOrder#paymentMethod
	 **/
	public static volatile SingularAttribute<CustomerOrder, String> paymentMethod;
	
	/**
	 * @see com.aps.domain.CustomerOrder#id
	 **/
	public static volatile SingularAttribute<CustomerOrder, Long> id;
	
	/**
	 * @see com.aps.domain.CustomerOrder#confirmedAt
	 **/
	public static volatile SingularAttribute<CustomerOrder, Instant> confirmedAt;
	
	/**
	 * @see com.aps.domain.CustomerOrder
	 **/
	public static volatile EntityType<CustomerOrder> class_;
	
	/**
	 * @see com.aps.domain.CustomerOrder#items
	 **/
	public static volatile SetAttribute<CustomerOrder, OrderItem> items;
	
	/**
	 * @see com.aps.domain.CustomerOrder#status
	 **/
	public static volatile SingularAttribute<CustomerOrder, OrderStatus> status;
	
	/**
	 * @see com.aps.domain.CustomerOrder#customer
	 **/
	public static volatile SingularAttribute<CustomerOrder, Customer> customer;

}

