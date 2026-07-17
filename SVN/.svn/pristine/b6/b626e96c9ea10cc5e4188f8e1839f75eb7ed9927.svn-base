package com.nettom.ace.ucmdb.domain.model.network.threeg;

import javax.persistence.Entity;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Ggsn;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */

@Entity
public class ThreeGGgsn extends Ggsn {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	/** Default Constructor */
	public ThreeGGgsn() {
		setNeType(PossibleNodeType.UMTS_GGSN);
		setSelectedOnGis(false);
		setOnSiteNumber(0);// will be filled when adding new components to
							// site(filling the treemaps);
	}

	/** Minimal Constructor */
	public ThreeGGgsn(String id) {
		this();
		this.id = id;
	}

	public ThreeGGgsn copy() {
		ThreeGGgsn aNewGGSN = new ThreeGGgsn(getId());
		aNewGGSN.setVersionId(getVersionId());
		aNewGGSN.setSite(getSite());
		aNewGGSN.setType(getType());
		aNewGGSN.setSelectedOnGis(false);
		aNewGGSN.setOnSiteNumber(getOnSiteNumber());

		return aNewGGSN;
	}

}
