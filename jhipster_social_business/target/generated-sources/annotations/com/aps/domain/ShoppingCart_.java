package com.aps.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SetAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.Instant;

@StaticMetamodel(ShoppingCart.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class ShoppingCart_ {

	public static final String CREATED_AT = "createdAt";
	public static final String ID = "id";
	public static final String VERSION = "version";
	public static final String ITEMS = "items";
	public static final String UPDATED_AT = "updatedAt";
	public static final String CUSTOMER = "customer";

	
	/**
	 * @see com.aps.domain.ShoppingCart#createdAt
	 **/
	public static volatile SingularAttribute<ShoppingCart, Instant> createdAt;
	
	/**
	 * @see com.aps.domain.ShoppingCart#id
	 **/
	public static volatile SingularAttribute<ShoppingCart, Long> id;
	
	/**
	 * @see com.aps.domain.ShoppingCart
	 **/
	public static volatile EntityType<ShoppingCart> class_;
	
	/**
	 * @see com.aps.domain.ShoppingCart#version
	 **/
	public static volatile SingularAttribute<ShoppingCart, Long> version;
	
	/**
	 * @see com.aps.domain.ShoppingCart#items
	 **/
	public static volatile SetAttribute<ShoppingCart, CartItem> items;
	
	/**
	 * @see com.aps.domain.ShoppingCart#updatedAt
	 **/
	public static volatile SingularAttribute<ShoppingCart, Instant> updatedAt;
	
	/**
	 * @see com.aps.domain.ShoppingCart#customer
	 **/
	public static volatile SingularAttribute<ShoppingCart, Customer> customer;

}

