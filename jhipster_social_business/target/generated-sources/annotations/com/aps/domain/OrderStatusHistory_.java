package com.aps.domain;

import com.aps.domain.enumeration.OrderStatus;
import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.Instant;

@StaticMetamodel(OrderStatusHistory.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class OrderStatusHistory_ {

	public static final String CHANGE_TIME = "changeTime";
	public static final String CUSTOMER_ORDER = "customerOrder";
	public static final String ID = "id";
	public static final String STATUS = "status";

	
	/**
	 * @see com.aps.domain.OrderStatusHistory#changeTime
	 **/
	public static volatile SingularAttribute<OrderStatusHistory, Instant> changeTime;
	
	/**
	 * @see com.aps.domain.OrderStatusHistory#customerOrder
	 **/
	public static volatile SingularAttribute<OrderStatusHistory, CustomerOrder> customerOrder;
	
	/**
	 * @see com.aps.domain.OrderStatusHistory#id
	 **/
	public static volatile SingularAttribute<OrderStatusHistory, Long> id;
	
	/**
	 * @see com.aps.domain.OrderStatusHistory
	 **/
	public static volatile EntityType<OrderStatusHistory> class_;
	
	/**
	 * @see com.aps.domain.OrderStatusHistory#status
	 **/
	public static volatile SingularAttribute<OrderStatusHistory, OrderStatus> status;

}

