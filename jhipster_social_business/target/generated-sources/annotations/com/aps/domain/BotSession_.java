package com.aps.domain;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.Instant;

@StaticMetamodel(BotSession.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class BotSession_ {

	public static final String LAST_ACTIVE_AT = "lastActiveAt";
	public static final String SESSION_DATA = "sessionData";
	public static final String ID = "id";
	public static final String WA_PHONE_NUMBER = "waPhoneNumber";
	public static final String CURRENT_STATE = "currentState";

	
	/**
	 * @see com.aps.domain.BotSession#lastActiveAt
	 **/
	public static volatile SingularAttribute<BotSession, Instant> lastActiveAt;
	
	/**
	 * @see com.aps.domain.BotSession#sessionData
	 **/
	public static volatile SingularAttribute<BotSession, String> sessionData;
	
	/**
	 * @see com.aps.domain.BotSession#id
	 **/
	public static volatile SingularAttribute<BotSession, Long> id;
	
	/**
	 * @see com.aps.domain.BotSession#waPhoneNumber
	 **/
	public static volatile SingularAttribute<BotSession, String> waPhoneNumber;
	
	/**
	 * @see com.aps.domain.BotSession#currentState
	 **/
	public static volatile SingularAttribute<BotSession, String> currentState;
	
	/**
	 * @see com.aps.domain.BotSession
	 **/
	public static volatile EntityType<BotSession> class_;

}

