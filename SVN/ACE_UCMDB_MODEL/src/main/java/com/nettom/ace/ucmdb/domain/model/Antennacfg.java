package com.nettom.ace.ucmdb.domain.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name = "ANTENNACFG", uniqueConstraints = @UniqueConstraint(columnNames = { "PARENTCFGIDX", "CELLNAME" }))
public class Antennacfg extends FollowedVersioned implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String antheight;
	private String cellname;
	private String bsMw;
	private String antenna;
	

	// Property accessors
	@Id
	@Column(name = "CFGIDX", unique = true, nullable = false, length = 32)
	public String getCfgidx() {
		return this.id;
	}

	public void setCfgidx(String cfgidx) {
		this.id = cfgidx;
	}

	@Column(name = "ANTHEIGHT", length = 24)
	public String getAntheight() {
		return this.antheight;
	}

	public void setAntheight(String antheight) {
		this.antheight = antheight;
	}

	@Column(name = "CELLNAME", nullable = false, length = 21)
	public String getCellname() {
		return this.cellname;
	}

	public void setCellname(String cellname) {
		this.cellname = cellname;
	}
	
	@Column(name = "PARENTCFGIDX")
	public String getBsMw() {
		return this.bsMw;
	}

	public void setBsMw(String bsMw) {
		this.bsMw = bsMw;
	}
	
	@Column(name = "DEVIDX", nullable = false)
	public String getAntenna() {
		return this.antenna;
	}

	public void setAntenna(String antenna) {
		this.antenna = antenna;
	}

}
