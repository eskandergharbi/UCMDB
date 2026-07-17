package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Entity;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
public class HybridMsc extends Msc {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	/** default constructor */
	public HybridMsc() {
		setSelectedOnGis(false);
		setNeType(PossibleNodeType.Hybrid_MSC);
		setOnSiteNumber(0);
	}

	/** minimal constructor */
	public HybridMsc(String id) {
		this();
		this.id = id;
	}

	public HybridMsc copy() {
		HybridMsc aNewMSC = new HybridMsc(getId());
		aNewMSC.setVersionId(getVersionId());
		aNewMSC.setSite(getSite());
		aNewMSC.setType(getType());
		aNewMSC.setSelectedOnGis(false);
		aNewMSC.setOnSiteNumber(getOnSiteNumber());
		//aNewMSC.setRncBeanList(getRncBeanList());
		//aNewMSC.setBscBeanList(getBscBeanList());
		//aNewMSC.setTrauBoardBeanList(getTrauBoardBeanList());

		return aNewMSC;
	}

}
