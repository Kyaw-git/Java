package com.jdc.balance.core.model.entity.audit;

import jakarta.persistence.metamodel.MappedSuperclassType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.LocalDateTime;

@StaticMetamodel(AuditMetadataEntity.class)
public abstract class AuditMetadataEntity_ {

	public static final String CREATED_AT = "createdAt";
	public static final String CREATED_BY = "createdBy";
	public static final String MODIFIED_AT = "modifiedAt";
	public static final String MODIFIED_BY = "modifiedBy";

	
	/**
	 * @see com.jdc.balance.core.model.entity.audit.AuditMetadataEntity#createdAt
	 **/
	public static volatile SingularAttribute<AuditMetadataEntity, LocalDateTime> createdAt;
	
	/**
	 * @see com.jdc.balance.core.model.entity.audit.AuditMetadataEntity#createdBy
	 **/
	public static volatile SingularAttribute<AuditMetadataEntity, String> createdBy;
	
	/**
	 * @see com.jdc.balance.core.model.entity.audit.AuditMetadataEntity#modifiedAt
	 **/
	public static volatile SingularAttribute<AuditMetadataEntity, LocalDateTime> modifiedAt;
	
	/**
	 * @see com.jdc.balance.core.model.entity.audit.AuditMetadataEntity#modifiedBy
	 **/
	public static volatile SingularAttribute<AuditMetadataEntity, String> modifiedBy;
	
	/**
	 * @see com.jdc.balance.core.model.entity.audit.AuditMetadataEntity
	 **/
	public static volatile MappedSuperclassType<AuditMetadataEntity> class_;

}

