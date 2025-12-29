package com.aps.domain;

import com.aps.domain.enumeration.UserRole;
import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.Instant;

@StaticMetamodel(RemovedOrderSummary.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class RemovedOrderSummary_ {

	public static final String TOTAL_AMOUNT = "totalAmount";
	public static final String LAST_INTERACTION_AT = "lastInteractionAt";
	public static final String USER_ORIGINAL_ID = "userOriginalId";
	public static final String FIRST_INTERACTION_AT = "firstInteractionAt";
	public static final String ID = "id";
	public static final String TOTAL_ORDERS = "totalOrders";
	public static final String USER_NAME = "userName";
	public static final String USER_ROLE = "userRole";
	public static final String REMOVED_AT = "removedAt";

	
	/**
	 * @see com.aps.domain.RemovedOrderSummary#totalAmount
	 **/
	public static volatile SingularAttribute<RemovedOrderSummary, Double> totalAmount;
	
	/**
	 * @see com.aps.domain.RemovedOrderSummary#lastInteractionAt
	 **/
	public static volatile SingularAttribute<RemovedOrderSummary, Instant> lastInteractionAt;
	
	/**
	 * @see com.aps.domain.RemovedOrderSummary#userOriginalId
	 **/
	public static volatile SingularAttribute<RemovedOrderSummary, Long> userOriginalId;
	
	/**
	 * @see com.aps.domain.RemovedOrderSummary#firstInteractionAt
	 **/
	public static volatile SingularAttribute<RemovedOrderSummary, Instant> firstInteractionAt;
	
	/**
	 * @see com.aps.domain.RemovedOrderSummary#id
	 **/
	public static volatile SingularAttribute<RemovedOrderSummary, Long> id;
	
	/**
	 * @see com.aps.domain.RemovedOrderSummary#totalOrders
	 **/
	public static volatile SingularAttribute<RemovedOrderSummary, Integer> totalOrders;
	
	/**
	 * @see com.aps.domain.RemovedOrderSummary#userName
	 **/
	public static volatile SingularAttribute<RemovedOrderSummary, String> userName;
	
	/**
	 * @see com.aps.domain.RemovedOrderSummary#userRole
	 **/
	public static volatile SingularAttribute<RemovedOrderSummary, UserRole> userRole;
	
	/**
	 * @see com.aps.domain.RemovedOrderSummary#removedAt
	 **/
	public static volatile SingularAttribute<RemovedOrderSummary, Instant> removedAt;
	
	/**
	 * @see com.aps.domain.RemovedOrderSummary
	 **/
	public static volatile EntityType<RemovedOrderSummary> class_;

}

