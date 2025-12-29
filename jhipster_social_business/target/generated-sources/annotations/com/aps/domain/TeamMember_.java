package com.aps.domain;

import com.aps.domain.enumeration.UserRole;
import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

@StaticMetamodel(TeamMember.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class TeamMember_ {

	public static final String PHONE_NUMBER = "phoneNumber";
	public static final String ROLE = "role";
	public static final String NAME = "name";
	public static final String ID = "id";
	public static final String WA_PHONE_NUMBER = "waPhoneNumber";
	public static final String IS_ACTIVE = "isActive";

	
	/**
	 * @see com.aps.domain.TeamMember#phoneNumber
	 **/
	public static volatile SingularAttribute<TeamMember, String> phoneNumber;
	
	/**
	 * @see com.aps.domain.TeamMember#role
	 **/
	public static volatile SingularAttribute<TeamMember, UserRole> role;
	
	/**
	 * @see com.aps.domain.TeamMember#name
	 **/
	public static volatile SingularAttribute<TeamMember, String> name;
	
	/**
	 * @see com.aps.domain.TeamMember#id
	 **/
	public static volatile SingularAttribute<TeamMember, Long> id;
	
	/**
	 * @see com.aps.domain.TeamMember#waPhoneNumber
	 **/
	public static volatile SingularAttribute<TeamMember, String> waPhoneNumber;
	
	/**
	 * @see com.aps.domain.TeamMember#isActive
	 **/
	public static volatile SingularAttribute<TeamMember, Boolean> isActive;
	
	/**
	 * @see com.aps.domain.TeamMember
	 **/
	public static volatile EntityType<TeamMember> class_;

}

