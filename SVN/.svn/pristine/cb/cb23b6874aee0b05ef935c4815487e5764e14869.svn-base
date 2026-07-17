package com.nettom.ace.ucmdb.domain.model.network.threeg;

import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Sgsn;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */

@Entity
public class ThreeGSgsn extends Sgsn {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	/** Default constructor */
	public ThreeGSgsn() {
		setNeType(PossibleNodeType.UMTS_SGSN);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	/** Minimal constructor */
	public ThreeGSgsn(String id) {
		this();
		this.id = id;
	}

	public void setSgsnType(String sgsnType) {
		super.setSgsnType(sgsnType);
	}

	@Deprecated
	@Transient
	public String getGGSNId() {
		return "";
	}

}
