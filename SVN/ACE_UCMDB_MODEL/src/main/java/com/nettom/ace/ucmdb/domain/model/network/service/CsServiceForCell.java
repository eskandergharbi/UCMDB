package com.nettom.ace.ucmdb.domain.model.network.service;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "CSSERVICEFORCELL")
public class CsServiceForCell extends ServiceForCell {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private Float nbErlangAverage;
	private Float targetQoSValueBlocking;
	private Float unscaledNbErlangs;
	
	// Constructors
	
	/** Default Constructor */
	public CsServiceForCell() {
		super();
	}
	
	/** Minimal Constructor */
	public CsServiceForCell(String id) {
		super(id);
	}
	
	// Property accessors
	@Id
	@Column(name = "CsService4CellID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "NbErlangAverage")
	public Float getNbErlangAverage() {
		return nbErlangAverage;
	}
	
	public void setNbErlangAverage(Float nbErlangAverage) {
		this.nbErlangAverage = nbErlangAverage;
	}
	
	@Column(name = "Service4VersionID")
	@XmlIDREF
	public String getService4Version() {
		return service4Version;
	}
	
	public void setService4Version(String service4Version) {
		this.service4Version = service4Version;
	}
	
	@Column(name = "GsmCellID")
	@XmlIDREF
	public String getGsmCell() {
		return gsmCell;
	}
	
	public void setGsmCell(String gsmCell) {
		this.gsmCell = gsmCell;
	}
	
	@Column(name = "ThreeGCellID")
	@XmlIDREF
	public String getThreeGCell() {
		return threeGCell;
	}
	
	public void setThreeGCell(String threeGCell) {
		this.threeGCell = threeGCell;
	}
	
	@Column(name = "TargetQoSValueBlocking")
	public Float getTargetQoSValueBlocking() {
		return targetQoSValueBlocking;
	}
	
	public void setTargetQoSValueBlocking(Float targetQoSValueBlocking) {
		this.targetQoSValueBlocking = targetQoSValueBlocking;
	}
	
	@Column(name = "UnscaledNbErlangs")
	public Float getUnscaledNbErlangs() {
		return unscaledNbErlangs;
	}
	
	public void setUnscaledNbErlangs(Float unscaledNbErlangs) {
		this.unscaledNbErlangs = unscaledNbErlangs;
	}
	
	@Transient
	@XmlTransient
	public String getCell() {
		String result = getGsmCell();
		if(result == null)
			result = getThreeGCell();
		return result;
	}
 
}
