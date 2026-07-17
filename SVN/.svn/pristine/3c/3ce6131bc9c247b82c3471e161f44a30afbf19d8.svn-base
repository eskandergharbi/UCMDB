package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.model.common.PersistentEntity;


/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author hNehme
 */
@Entity
@Table(name = "BOARDFAMILY")
public class BoardFamily  implements Serializable, PersistentEntity<String> {
	
	private static final long serialVersionUID = 1L;
	
	private String name;
	private String id;
	
	public BoardFamily() {
		super();
	}
	
	public BoardFamily(String id,String name) {
		super();
		this.id=id;
		this.name = name;
	}

	@Id
	@Column(name = "boardfamilyid", nullable = false)
	public String getId() {
		return id;
	}
	
	
	
	
	@Column(name = "name", nullable = false)
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	@Override
	public String toString() {
	   return this.name;
	}
}
