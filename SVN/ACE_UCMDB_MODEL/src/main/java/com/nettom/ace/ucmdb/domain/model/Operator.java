package com.nettom.ace.ucmdb.domain.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author gmarta
 */
@Entity
@Table(name = "OPERATOR")
public class Operator extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Attributes
	private String name;
	private String color;
	private Boolean isDefault;
	
	/** Default constructor */
	public Operator() {
		
	}
	
	/** minimal constructor */
	public Operator(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name = "OperatorID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "Color", length = 200)
	public String getColor() {
		return this.color;
	}
	
	public void setColor(String color) {
		this.color = color;
	}
	
	@Override
	public String toString() {
		return getName();
	}

	@Column(name = "ISDEFAULT")
	public Boolean getIsDefault() {
		return isDefault;
	}

	public void setIsDefault(Boolean isDefault) {
		this.isDefault = isDefault;
	}
	
	
	
}

