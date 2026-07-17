package com.nettom.ace.ucmdb.domain.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

/**
 * Antenna entity. @author radhami
 */
@Entity
@Table(name = "ANTENNATYPE", uniqueConstraints = @UniqueConstraint(columnNames = { "DEVTYPE", "DEVNAME", "VERSION",
		"OWNER", "DATASET" }))
public class Antenna extends FollowedVersioned implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String devtype;
	private String devname;

	// Constructors

	/** default constructor */
	public Antenna() {
	}

	/** minimal constructor */
	public Antenna(String devidx) {
//			this.devidx = devidx;

		this.id = devidx;
	}

	@Id
	@Column(name = "DEVIDX", unique = true, nullable = false, length = 32)
	public String getDevidx() {
		return this.id;
	}

	public void setDevidx(String devidx) {
		this.id = devidx;
	}
	
	@Column(name = "DEVTYPE", length = 16)
	public String getDevtype() {
		return this.devtype;
	}

	public void setDevtype(String devtype) {
		this.devtype = devtype;
	}

	@Column(name = "DEVNAME", length = 40)
	public String getDevname() {
		return this.devname;
	}

	public void setDevname(String devname) {
		this.devname = devname;
	}

	@Column(name = "VERSION", length = 16)
	public String getVersion() {
		return this.version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	@Column(name = "OWNER", length = 16)
	public String getOwner() {
		return this.owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	@Column(name = "DATASET", length = 8)
	public String getDataset() {
		return this.dataset;
	}

	public void setDataset(String dataset) {
		this.dataset = dataset;
	}

}
