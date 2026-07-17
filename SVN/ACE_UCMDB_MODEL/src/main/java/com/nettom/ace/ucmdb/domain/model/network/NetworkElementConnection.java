package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.DiscriminatorOptions;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author msati
 */
@Entity
@Table(name = "NETWORKELEMENTCONNECTION")
@Inheritance(strategy= InheritanceType.SINGLE_TABLE )
@DiscriminatorOptions(force=true)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value="NetworkElementConnection")
public class NetworkElementConnection extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	protected String sourceElement;
	protected String destinationElement;
	protected String versionId;
	protected String destinationType;
	protected String sourceType;

	
	// Constructors
	/** Default Constructor */
	public NetworkElementConnection() {
		super();
	}
	
	/** Minimal Constructor */
	public NetworkElementConnection(String id) {
		super();
		this.id = id;
	}
		
	public NetworkElementConnection(String id, String source, String destination, String sourceType, String destinationType) {
	  super(); 
	  this.id = id; 
	  this.sourceElement = source ; 
	  this.destinationElement = destination; 
	  this.sourceType = sourceType; 
	  this.destinationType = destinationType; 
	  
    }

	@Id
	@Column(name = "connectionId", nullable = false)
	public String getId() {
		return id;
	}
	
	@Column(name = "sourceElement", length = 100)
	public String getSourceElement() {
		return sourceElement;
	}
	
	public void setSourceElement(String sourceElement) {
		this.sourceElement = sourceElement;
	}
	
	@Column(name = "destinationElement", length = 100)
	public String getDestinationElement() {
		return destinationElement;
	}
	
	public void setDestinationElement(String destinationElement) {
		this.destinationElement = destinationElement;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "SRCTYPE")
	public String getSourceType() {
		return this.sourceType;
	}
	
	public void setSourceType(String sourcetype) {
		this.sourceType = sourcetype;
	}
	
	@Column(name = "DESTYPE")
	public String getDestinationType() {
		return this.destinationType;
	}
	
	public void setDestinationType(String destinationType) {
		this.destinationType = destinationType;
	}
	
	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}
	
	@Override
	public boolean equals(Object obj) {
		
		if(obj == null)
			return false;
		
		if (obj == this)
			return true;
		
		if(! (obj instanceof NetworkElementConnection))
			return false;
		
		NetworkElementConnection neConnection = (NetworkElementConnection) obj;
		if(sourceElement == null)
		{
			if(neConnection.getSourceElement() != null)
				return false;
		}
		else if(!sourceElement.equals(neConnection.getSourceElement()))
			return false;
		if(destinationElement == null)
		{
			if(neConnection.getDestinationElement() != null)
				return false;
		}
		else if(!destinationElement.equals(neConnection.getDestinationElement()))
			return false;
		return true;
	}
	
	public int hashCode() {
		
		int result = super.hashCode();
		if(sourceElement !=null)
			result += sourceElement.hashCode();
		if(destinationElement !=null)
			result += destinationElement.hashCode();
		
		return (int) ((result*super.hashCode()) * result/System.currentTimeMillis());
	}
	
	@Transient
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.NECONNECTION;
	}
	
	@Override
	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("id:").append(id).append(", sourceElement:")
			.append(sourceElement).append(", destinationElement:")
			.append(destinationElement).append(". sourcetype:")
			.append(sourceType).append(", versionId:").append(versionId);
		return sb.toString();
			
		
	}
}
