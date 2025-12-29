package com.aps.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.Instant;

@StaticMetamodel(CartItem.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class CartItem_ {

	public static final String ADDED_AT = "addedAt";
	public static final String PRODUCT = "product";
	public static final String QUANTITY_KG = "quantityKg";
	public static final String ID = "id";
	public static final String CART = "cart";

	
	/**
	 * @see com.aps.domain.CartItem#addedAt
	 **/
	public static volatile SingularAttribute<CartItem, Instant> addedAt;
	
	/**
	 * @see com.aps.domain.CartItem#product
	 **/
	public static volatile SingularAttribute<CartItem, FishProduct> product;
	
	/**
	 * @see com.aps.domain.CartItem#quantityKg
	 **/
	public static volatile SingularAttribute<CartItem, Double> quantityKg;
	
	/**
	 * @see com.aps.domain.CartItem#id
	 **/
	public static volatile SingularAttribute<CartItem, Long> id;
	
	/**
	 * @see com.aps.domain.CartItem
	 **/
	public static volatile EntityType<CartItem> class_;
	
	/**
	 * @see com.aps.domain.CartItem#cart
	 **/
	public static volatile SingularAttribute<CartItem, ShoppingCart> cart;

}

