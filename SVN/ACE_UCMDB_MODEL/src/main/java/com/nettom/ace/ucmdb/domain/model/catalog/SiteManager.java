package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;



@Entity
@Table(name = "SITE_MANAGER_VW")
public class SiteManager  {
	
	
	private  String id;
	
	protected String name;
	
	public SiteManager() {
		super();
	}
	
	
	
	@Id
	@Column(name = "MANAGERID", unique = true, nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "MANAGERNAME")
	public String getName() {
		return name;
	}
	
	public void setName(String managerName) {
		this.name = managerName;
	}
	
	@Override
	public String toString() {
		return name;
	}
	
	@Transient
	public String getID_NPT() {
		return getId();
	}
	
}
