package com.aps.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SetAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.math.BigDecimal;
import java.time.Instant;

@StaticMetamodel(FishProduct.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class FishProduct_ {

	public static final String IS_AVAILABLE = "isAvailable";
	public static final String CREATED_AT = "createdAt";
	public static final String IMAGES = "images";
	public static final String IMAGE_URL = "imageUrl";
	public static final String NAME = "name";
	public static final String DESCRIPTION = "description";
	public static final String ID = "id";
	public static final String VERSION = "version";
	public static final String PRICE_PER_KG = "pricePerKg";

	
	/**
	 * @see com.aps.domain.FishProduct#isAvailable
	 **/
	public static volatile SingularAttribute<FishProduct, Boolean> isAvailable;
	
	/**
	 * @see com.aps.domain.FishProduct#createdAt
	 **/
	public static volatile SingularAttribute<FishProduct, Instant> createdAt;
	
	/**
	 * @see com.aps.domain.FishProduct#images
	 **/
	public static volatile SetAttribute<FishProduct, ProductImage> images;
	
	/**
	 * @see com.aps.domain.FishProduct#imageUrl
	 **/
	public static volatile SingularAttribute<FishProduct, String> imageUrl;
	
	/**
	 * @see com.aps.domain.FishProduct#name
	 **/
	public static volatile SingularAttribute<FishProduct, String> name;
	
	/**
	 * @see com.aps.domain.FishProduct#description
	 **/
	public static volatile SingularAttribute<FishProduct, String> description;
	
	/**
	 * @see com.aps.domain.FishProduct#id
	 **/
	public static volatile SingularAttribute<FishProduct, Long> id;
	
	/**
	 * @see com.aps.domain.FishProduct
	 **/
	public static volatile EntityType<FishProduct> class_;
	
	/**
	 * @see com.aps.domain.FishProduct#version
	 **/
	public static volatile SingularAttribute<FishProduct, Long> version;
	
	/**
	 * @see com.aps.domain.FishProduct#pricePerKg
	 **/
	public static volatile SingularAttribute<FishProduct, BigDecimal> pricePerKg;

}

