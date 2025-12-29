package com.aps.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.Instant;

@StaticMetamodel(ButtonAction.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class ButtonAction_ {

	public static final String WA_MESSAGE_ID = "waMessageId";
	public static final String BUTTON_ID = "buttonId";
	public static final String CLICKED_BY = "clickedBy";
	public static final String ID = "id";
	public static final String CLICKED_AT = "clickedAt";

	
	/**
	 * @see com.aps.domain.ButtonAction#waMessageId
	 **/
	public static volatile SingularAttribute<ButtonAction, String> waMessageId;
	
	/**
	 * @see com.aps.domain.ButtonAction#buttonId
	 **/
	public static volatile SingularAttribute<ButtonAction, String> buttonId;
	
	/**
	 * @see com.aps.domain.ButtonAction#clickedBy
	 **/
	public static volatile SingularAttribute<ButtonAction, String> clickedBy;
	
	/**
	 * @see com.aps.domain.ButtonAction#id
	 **/
	public static volatile SingularAttribute<ButtonAction, Long> id;
	
	/**
	 * @see com.aps.domain.ButtonAction
	 **/
	public static volatile EntityType<ButtonAction> class_;
	
	/**
	 * @see com.aps.domain.ButtonAction#clickedAt
	 **/
	public static volatile SingularAttribute<ButtonAction, Instant> clickedAt;

}

