package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;


@Entity
@Table(name = "SITE_PRIORITY_VW")
public class SitePriority  {
	
	private String id;
	private String name;
	
	public SitePriority() {
		super();
	}
	
	@Id
	@Column(name = "PRIORITYID", unique = true, nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "PRIORITYNAME")
	public String getName() {
		return name;
	}
	
	public void setName(String priorityName) {
		this.name = priorityName;
	}
	
	@Override
	public String toString()
	{
		return name;
	}
	
	@Transient
	public String getID_NPT() {
		return String.valueOf(getId());
	}
}
