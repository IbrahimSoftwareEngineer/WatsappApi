package com.aps.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.math.BigDecimal;

@StaticMetamodel(OrderItem.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class OrderItem_ {

	public static final String PRICE_AT_ORDER = "priceAtOrder";
	public static final String PRODUCT = "product";
	public static final String QUANTITY_KG = "quantityKg";
	public static final String ID = "id";
	public static final String ORDER = "order";

	
	/**
	 * @see com.aps.domain.OrderItem#priceAtOrder
	 **/
	public static volatile SingularAttribute<OrderItem, BigDecimal> priceAtOrder;
	
	/**
	 * @see com.aps.domain.OrderItem#product
	 **/
	public static volatile SingularAttribute<OrderItem, FishProduct> product;
	
	/**
	 * @see com.aps.domain.OrderItem#quantityKg
	 **/
	public static volatile SingularAttribute<OrderItem, Double> quantityKg;
	
	/**
	 * @see com.aps.domain.OrderItem#id
	 **/
	public static volatile SingularAttribute<OrderItem, Long> id;
	
	/**
	 * @see com.aps.domain.OrderItem
	 **/
	public static volatile EntityType<OrderItem> class_;
	
	/**
	 * @see com.aps.domain.OrderItem#order
	 **/
	public static volatile SingularAttribute<OrderItem, CustomerOrder> order;

}

