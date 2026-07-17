package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

@Entity
@Table(name = "UCMDB_MME_TYPE_VW")
@Immutable
public class MmeType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7359119678552599815L;
	
	private String mmeModel;
	private Long maxNbCells;
	private Float maxNbErlangs;
	private Long maxNbeNodeBs;
	private String transmissionStandard;
	

	
	@Id
	@Column(name = "TYPE_ID")
	public String getId() {
		return this.id;
	}
	
//	@Column(name = "TYPE_MODEL", length = 100)
//	public String getMmeModel() {
//		return mmeModel;
//	}
//	public void setMmeModel(String mmeModel) {
//		this.mmeModel = mmeModel;
//	}
	@Column(name = "MAXNBCELLS")
	public Long getMaxNbCells() {
		return maxNbCells;
	}
	public void setMaxNbCells(Long maxNbCells) {
		this.maxNbCells = maxNbCells;
	}
	
	@Column(name = "MAXNBERLANGS")
	public Float getMaxNbErlangs() {
		return maxNbErlangs;
	}
	public void setMaxNbErlangs(Float maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
	}
	@Column(name = "MAXNBENODEBS")
	public Long getMaxNbeNodeBs() {
		return maxNbeNodeBs;
	}
	public void setMaxNbeNodeBs(Long maxNbeNodeBs) {
		this.maxNbeNodeBs = maxNbeNodeBs;
	}
	@Column(name = "TRANSMISSIONSTANDARD", length = 100)
	public String getTransmissionStandard() {
		return transmissionStandard;
	}
	public void setTransmissionStandard(String transmissionStandard) {
		this.transmissionStandard = transmissionStandard;
	}
	
	
	

}
