package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PCU_CARD_VW")
public class InvPcuCard extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = -9196986144126782785L;
	private String elementNodeId;
	private String bscName;
	private String sgsnName;
	private String mfsName;
	private String bscId;

	// Constructors
	/** default constructor */
	public InvPcuCard() {
	}

	/** minimal constructor */
	public InvPcuCard(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "PCUCARDID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}
	
	@Column(name = "NAME", length = 100)
	public String getName() {
		if(this.name != null)
			return this.name;
		return null;
	}
	
	@Override
	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}
	
	@Override
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "ELEMENTNODEID", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}
	
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return typeName;
	}

	@Column(name = "BSC_NAME", length = 100)
	public String getBscName() {
		return bscName;
	}

	public void setBscName(String bscName) {
		this.bscName = bscName;
	}

	@Column(name = "SGSN_NAME", length = 100)
	public String getSgsnName() {
		return sgsnName;
	}

	public void setSgsnName(String sgsnName) {
		this.sgsnName = sgsnName;
	}
	@Column(name = "MFS_NAME", length = 100)
	public String getMfsName() {
		return mfsName;
	}

	public void setMfsName(String mfsName) {
		this.mfsName = mfsName;
	}
	
	@Column(name = "INSERTDATE", length = 100)
	public LocalDateTime getInsertdate() {
		return insertdate;
	}
	
	@Column(name = "CHANGEDATE", length = 100)
	public LocalDateTime getChangedate() {
		return changedate;
	}
	
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return siteId;
	}
	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	@Column(name = "BSCID", length = 100)
	public String getBscId() {
		return bscId;
	}

	public void setBscId(String bscId) {
		this.bscId = bscId;
	}
	
	
}
