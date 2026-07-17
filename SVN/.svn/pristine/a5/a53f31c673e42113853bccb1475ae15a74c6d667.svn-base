package com.nettom.ace.ucmdb.domain.model.network;


import javax.persistence.Entity;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
public class HybridSgsn extends Sgsn {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	
	// Constructors
	/** default constructor */
	public HybridSgsn() {
		setNeType(PossibleNodeType.Hybrid_SGSN);
		setOnSiteNumber(0);
		setSelectedOnGis(false);
	}
	
	/** minimal constructor */
	public HybridSgsn(String id) {
		this();
		this.id = id;
	}
	
	//**************** Functions from Bean
	public HybridSgsn copy() {
		
		HybridSgsn aNewSGSN = new HybridSgsn(getId());
		aNewSGSN.setVersionId(getVersionId());
		aNewSGSN.setSite(getSite());
		aNewSGSN.setParentTelecomComponent(getParentTelecomComponent());
		aNewSGSN.setType(getType());
		aNewSGSN.setSelectedOnGis(false);
		aNewSGSN.setOnSiteNumber(getOnSiteNumber());
		return aNewSGSN;
	}
	
	@Deprecated
	@javax.persistence.Transient
	public String getGgsnId() {
		
		return "";
	}

	
}

