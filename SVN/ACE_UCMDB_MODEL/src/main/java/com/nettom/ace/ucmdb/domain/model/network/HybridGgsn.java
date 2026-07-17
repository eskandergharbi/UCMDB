package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Entity;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
public class HybridGgsn extends Ggsn {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields

	// Constructors
	/** default constructor */
	public HybridGgsn() {
		setNeType(PossibleNodeType.Hybrid_GGSN);
		setOnSiteNumber(0);
		setSelectedOnGis(false);
	}

	/** minimal constructor */
	public HybridGgsn(String id) {
		this();
		this.id = id;
	}

	// ************* Functions from bean
	public HybridGgsn copy() {
		HybridGgsn aNewGGSN = new HybridGgsn(getId());
		aNewGGSN.setVersionId(getVersionId());
		aNewGGSN.setSite(getSite());
		aNewGGSN.setType(getType());
		aNewGGSN.setSelectedOnGis(false);
		aNewGGSN.setOnSiteNumber(getOnSiteNumber());
		return aNewGGSN;
	}

	@Transient
	@XmlTransient
	public String getHybridGgsnType() {
		return getType();
	}

	public void setHybridGgsnType(String _ggsnType) {
		setType(_ggsnType);
	}

}
