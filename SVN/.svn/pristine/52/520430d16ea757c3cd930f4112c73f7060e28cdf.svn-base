package com.nettom.ace.ucmdb.domain.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "SUBNETSTATUS")
public class SubNetStatus extends NepObject {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String name;
	private String description;
	
	
	public SubNetStatus() {
		
	}
	
	/**
	 * mini constructor with id only
	 * 
	 * @param id
	 */
	public SubNetStatus(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
 
	
	public String toString() {
		return name;
	}
	
	/**
	 * Use only to copy data as native(String,Boolean ...) because it doesn't need a server instance
	 * @param newNepStatus
	 */
	public void copy(SubNetStatus newNepStatus) {
		this.name = newNepStatus.getName();
		this.description = newNepStatus.getDescription();
	}
}
