package com.nettom.ace.ucmdb.domain.model.hibernate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.nettom.ace.ucmdb.domain.model.Versioned;

/**
 * Chanplan entity. @author radhami
 */
@Entity
@Table(name = "CHANPLANTYPE", uniqueConstraints = @UniqueConstraint(columnNames = { "NAME", "VERSION", "OWNER",
		"DATASET" }))
public class Chanplan extends Versioned implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String name;

	/** default constructor */
	public Chanplan() {
	}

	// Property accessors
	@Id
	@Column(name = "CHPLANIDX", unique = true, nullable = false, length = 32)
	public String getChplanidx() {
		return this.id;
	}

	public void setChplanidx(String chplanidx) {
		this.id = chplanidx;
	}

	@Column(name = "NAME", nullable = false, length = 16)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "VERSION", nullable = false, length = 16)
	public String getVersion() {
		return this.version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	@Column(name = "OWNER", nullable = false, length = 16)
	public String getOwner() {
		return this.owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	@Column(name = "DATASET", nullable = false, length = 8)
	public String getDataset() {
		return this.datasetVd;
	}

	public void setDataset(String dataset) {
		this.datasetVd = dataset;
	}

}
