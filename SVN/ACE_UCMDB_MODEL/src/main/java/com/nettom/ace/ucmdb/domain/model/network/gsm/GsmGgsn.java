package com.nettom.ace.ucmdb.domain.model.network.gsm;

import javax.persistence.Entity;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Ggsn;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
public class GsmGgsn extends Ggsn {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Constructors

	/** default constructor */
	public GsmGgsn() {
		setNeType(PossibleNodeType.GSM_GGSN);
		setOnSiteNumber(0);
		setSelectedOnGis(false);
	}

	/** minimal constructor */
	public GsmGgsn(String id) {
		this();
		this.id = id;
	}

	public GsmGgsn copy() {
		GsmGgsn aNewGGSN = new GsmGgsn(getId());
		aNewGGSN.setVersionId(getVersionId());
		aNewGGSN.setSite(getSite());
		aNewGGSN.setType(getType());
		aNewGGSN.setSelectedOnGis(false);
		aNewGGSN.setOnSiteNumber(getOnSiteNumber());
		return aNewGGSN;
	}

}
