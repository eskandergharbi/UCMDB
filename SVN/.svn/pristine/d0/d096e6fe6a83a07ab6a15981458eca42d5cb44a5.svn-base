package com.nettom.ace.ucmdb.domain.model.network.threeg;

import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Msc;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */

@Entity
public class ThreeGMsc extends Msc {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	/** Default Constructor */
	public ThreeGMsc() {
		setNeType(PossibleNodeType.UMTS_MSC);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	/** Minimal Constructor */
	public ThreeGMsc(String id) {
		this();
		this.id = id;
	}

	public void setMscType(String mscType) {
		super.setType(mscType);
	}

	@Transient
	public String getMscLaOptPriority() {
		if (getLaOptPriority() != null)
			return getLaOptPriority();
		else
			return "";
	}

	@Transient
	public boolean getMscCanBtsOrNodeBCellsHaveDiffLA() {
		if (getCanBtsOrNodeBCellsHaveDiffLA() != null)
			return getCanBtsOrNodeBCellsHaveDiffLA();
		else
			return false;
	}

	@Transient
	public boolean getMscLaOptCanLAbeCreatedAndDeleted() {
		if (getLaOptCanLAbeCreatedAndDeleted() != null)
			return getLaOptCanLAbeCreatedAndDeleted();
		else
			return false;
	}

}
