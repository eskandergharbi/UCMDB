package com.nettom.ace.ucmdb.domain.model;

import javax.persistence.Column;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.network.EntryWithName;

public class InstanceType extends Followed implements EntryWithName{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	protected String name;
	protected String catalogId;
	
	// constructors
	/** default constructor */
	public InstanceType() {
		super();
	}
	
	/**
	 * minimal constructor
	 * 
	 * @param id
	 */
	public InstanceType(String id) {
		super();
		this.id = id;
	}
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
		
	
	@Column(name = "CatalogID")
	public String getCatalogId() {
		return catalogId;
	}
	
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public boolean compare(InstanceType type) {
		if(type == null)
		{
			return false;
		}
		if(getId().equals(type.getId()))
		{
			return true;
		}
		else if(type.getName() != null && getName() != null && getName().equals(type.getName()))
		{
			return true;
		}
		return false;
	}
	
	public String toString() {
		return getName();
	}
	
	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}
	
}
