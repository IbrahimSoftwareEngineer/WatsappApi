package com.aps.domain;

import com.aps.domain.enumeration.AccountStatus;
import com.aps.domain.enumeration.UserRole;
import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.Instant;

@StaticMetamodel(RemovedUser.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class RemovedUser_ {

	public static final String LOCATION_LAT = "locationLat";
	public static final String ROLE = "role";
	public static final String ADDRESS = "address";
	public static final String ORDER_HISTORY_ID = "orderHistoryId";
	public static final String JOINED_AT = "joinedAt";
	public static final String LAST_SESSION_DATA = "lastSessionData";
	public static final String REASON_FOR_REMOVAL = "reasonForRemoval";
	public static final String WHATSAPP_NUMBER = "whatsappNumber";
	public static final String PHONE_NUMBER = "phoneNumber";
	public static final String NAME = "name";
	public static final String ID = "id";
	public static final String ORIGINAL_ID = "originalId";
	public static final String REMOVED_AT = "removedAt";
	public static final String LOCATION_LON = "locationLon";
	public static final String STATUS = "status";

	
	/**
	 * @see com.aps.domain.RemovedUser#locationLat
	 **/
	public static volatile SingularAttribute<RemovedUser, Double> locationLat;
	
	/**
	 * @see com.aps.domain.RemovedUser#role
	 **/
	public static volatile SingularAttribute<RemovedUser, UserRole> role;
	
	/**
	 * @see com.aps.domain.RemovedUser#address
	 **/
	public static volatile SingularAttribute<RemovedUser, String> address;
	
	/**
	 * @see com.aps.domain.RemovedUser#orderHistoryId
	 **/
	public static volatile SingularAttribute<RemovedUser, Long> orderHistoryId;
	
	/**
	 * @see com.aps.domain.RemovedUser#joinedAt
	 **/
	public static volatile SingularAttribute<RemovedUser, Instant> joinedAt;
	
	/**
	 * @see com.aps.domain.RemovedUser#lastSessionData
	 **/
	public static volatile SingularAttribute<RemovedUser, String> lastSessionData;
	
	/**
	 * @see com.aps.domain.RemovedUser#reasonForRemoval
	 **/
	public static volatile SingularAttribute<RemovedUser, String> reasonForRemoval;
	
	/**
	 * @see com.aps.domain.RemovedUser#whatsappNumber
	 **/
	public static volatile SingularAttribute<RemovedUser, String> whatsappNumber;
	
	/**
	 * @see com.aps.domain.RemovedUser#phoneNumber
	 **/
	public static volatile SingularAttribute<RemovedUser, String> phoneNumber;
	
	/**
	 * @see com.aps.domain.RemovedUser#name
	 **/
	public static volatile SingularAttribute<RemovedUser, String> name;
	
	/**
	 * @see com.aps.domain.RemovedUser#id
	 **/
	public static volatile SingularAttribute<RemovedUser, Long> id;
	
	/**
	 * @see com.aps.domain.RemovedUser#originalId
	 **/
	public static volatile SingularAttribute<RemovedUser, Long> originalId;
	
	/**
	 * @see com.aps.domain.RemovedUser#removedAt
	 **/
	public static volatile SingularAttribute<RemovedUser, Instant> removedAt;
	
	/**
	 * @see com.aps.domain.RemovedUser
	 **/
	public static volatile EntityType<RemovedUser> class_;
	
	/**
	 * @see com.aps.domain.RemovedUser#locationLon
	 **/
	public static volatile SingularAttribute<RemovedUser, Double> locationLon;
	
	/**
	 * @see com.aps.domain.RemovedUser#status
	 **/
	public static volatile SingularAttribute<RemovedUser, AccountStatus> status;

}

