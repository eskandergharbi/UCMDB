package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author amallat
 */
@Entity
@Table(name = "LOGICALCONNECTION")
public class LogicalConnection extends Followed implements NptObject<LogicalConnection> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String versionId;

	// Constructors
	/** Default Constructor */
	public LogicalConnection() {
		super();
	}

	/** Minimal Constructor */
	public LogicalConnection(String id) {
		super();
		this.id = id;
	}

	@Id
	@Column(name = "logicalConnection_id", nullable = false)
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
	// *********** Function from bean

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Transient
	public String getName() {
		return getId();
	}

	@Override
	@Transient
	public LogicalConnection getNptView() {
		return this;
	}

	@Override
	public String toString() {
		return getName();
	}

	@Override
	public boolean equals(Object obj) {

		if (obj == null)
			return false;

		else if (obj == this) // is the same reference really means same interface ?
			return true;
		else
			return false;
	}

	public int hashCode() {

		int result = super.hashCode();
		return (int) ((result * super.hashCode()) * result / System.currentTimeMillis());
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

}
