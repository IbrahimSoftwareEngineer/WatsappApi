package com.aps.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(ProductImage.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class ProductImage_ {

	public static final String PRODUCT = "product";
	public static final String IMAGE_DATA = "imageData";
	public static final String IMAGE_URL = "imageUrl";
	public static final String DISPLAY_ORDER = "displayOrder";
	public static final String ID = "id";
	public static final String MIME_TYPE = "mimeType";

	
	/**
	 * @see com.aps.domain.ProductImage#product
	 **/
	public static volatile SingularAttribute<ProductImage, FishProduct> product;
	
	/**
	 * @see com.aps.domain.ProductImage#imageData
	 **/
	public static volatile SingularAttribute<ProductImage, byte[]> imageData;
	
	/**
	 * @see com.aps.domain.ProductImage#imageUrl
	 **/
	public static volatile SingularAttribute<ProductImage, String> imageUrl;
	
	/**
	 * @see com.aps.domain.ProductImage#displayOrder
	 **/
	public static volatile SingularAttribute<ProductImage, Integer> displayOrder;
	
	/**
	 * @see com.aps.domain.ProductImage#id
	 **/
	public static volatile SingularAttribute<ProductImage, Long> id;
	
	/**
	 * @see com.aps.domain.ProductImage#mimeType
	 **/
	public static volatile SingularAttribute<ProductImage, String> mimeType;
	
	/**
	 * @see com.aps.domain.ProductImage
	 **/
	public static volatile EntityType<ProductImage> class_;

}

