package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_MGW_TYPE_VW")
public class MgwType extends NodeType {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6225702340858981171L;
	private Double mgwBhca;
	private Double simCallsMgw;
	private Double maxNbErlangs;

	@Id
	@Column(name = "TYPE_ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@Column(name = "MGWBHCA", length = 100)
	public Double getMgwBhca() {
		return mgwBhca;
	}

	public void setMgwBhca(Double mgwBhca) {
		this.mgwBhca = mgwBhca;
	}

	@Column(name = "SIMCALLSMGW", length = 100)
	public Double getSimCallsMgw() {
		return simCallsMgw;
	}

	public void setSimCallsMgw(Double simCallsMgw) {
		this.simCallsMgw = simCallsMgw;
	}

	@Column(name = "MAXNBERLANGS", length = 100)
	public Double getMaxNbErlangs() {
		return maxNbErlangs;
	}

	public void setMaxNbErlangs(Double maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
	}
}
