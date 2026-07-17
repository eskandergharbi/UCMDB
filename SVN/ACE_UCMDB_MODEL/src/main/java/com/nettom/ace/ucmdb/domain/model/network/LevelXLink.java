package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "LEVELXLINK")
public class LevelXLink extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private String versionId;
	private String name;
	private String objectId;
	private String site1id;
	private String site2id;
	
	// Constructors
	/** default constructor */
	public LevelXLink() {
	}
	
	/** minimal constructor */
	public LevelXLink(String id) {
		this.id = id;
	}
	
	public LevelXLink(String _site1Id, String _site2Id) {
		
		this.site1id = _site1Id;
		this.site2id = _site2Id;
	}
	
	// Property accessors
	@Id
	@Column(name = "LXLinkID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "Name", length = 200)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "ObjectID", length = 200)
	public String getObjectId() {
		return this.objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	@Column(name = "Site1ID", nullable = false)
	public String getSite1id() {
		return this.site1id;
	}
	
	public void setSite1id(String site1id) {
		this.site1id = site1id;
	}
	
	@Column(name = "Site2ID", nullable = false)
	public String getSite2id() {
		return this.site2id;
	}
	
	public void setSite2id(String site2id) {
		this.site2id = site2id;
	}
	
	@Transient
	public String getSID() {
		
		String s1;
		String s2;
		
		if(site1id.toString().compareTo(site2id.toString()) > 0)
		{
			s1 = site1id.toString();
			s2 = site2id.toString();
		}
		else
		{
			s1 = site2id.toString();
			s2 = site1id.toString();
		}
		
		return s1 + "-" + s2;
	}
	
	/*
	public int hashCode() {
		return -1;
	}
	
	public boolean equals(Object obj) {
		
		if(this == obj)
			return true;
		if(obj == null)
			return false;
		if(getClass() != obj.getClass())
			return false;
		LevelXLink other = (LevelXLink) obj;
		
		return other.getSID().equals(this.getSID());
		
	}
	*/
}