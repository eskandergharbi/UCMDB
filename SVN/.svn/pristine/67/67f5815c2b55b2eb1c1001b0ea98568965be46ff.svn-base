package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;

import org.hibernate.annotations.DiscriminatorOptions;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author amallat
 */
@Entity
@Table(name = "NETWORKELEMENTCONNECTION")
@Inheritance(strategy= InheritanceType.SINGLE_TABLE )
@DiscriminatorOptions(force=true)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value="ThreeWayNetworkElementConnection")
public class ThreeWayNetworkElementConnection extends NetworkElementConnection{

	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private String destinationElement2;
	private String destinationType2;
	private Long connectionOrder;

	
	// Constructors
//	/** Default Constructor */
	public ThreeWayNetworkElementConnection() {
		super();
	}
	
	/** Minimal Constructor */
	public ThreeWayNetworkElementConnection(String id) {
		super();
		this.id = id;
	}
	
	public ThreeWayNetworkElementConnection(String id, String source, String destination, String destination2, String sourceType, String destinationType, String destinationType2) {
	  super(id, source, destination, sourceType, destinationType); 
	  this.destinationType2 = destinationType2;
	  this.destinationElement2 = destination2;
	  
    }

	@Column(name = "destinationElement2", length = 100)
	public String getDestinationElement2() {
		return destinationElement2;
	}
	
	public void setDestinationElement2(String destinationElement) {
		this.destinationElement2 = destinationElement;
	}

	@Column(name = "DESTYPE2")
	public String getDestinationType2() {
		return this.destinationType2;
	}
	
	public void setDestinationType2(String destinationType) {
		this.destinationType2 = destinationType;
	}

	@Column(name = "CONNECTIONORDER")
	public Long getConnectionOrder() {
		return connectionOrder;
	}

	public void setConnectionOrder(Long connectionOrder) {
		this.connectionOrder = connectionOrder;
	}

}