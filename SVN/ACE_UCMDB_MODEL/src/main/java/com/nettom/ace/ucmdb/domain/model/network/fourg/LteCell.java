package com.nettom.ace.ucmdb.domain.model.network.fourg;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.network.Cell;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLteCell;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author amallat
 */
@Entity
@Table(name = "LTECELL")
@PrimaryKeyJoinColumn(name = "CELLID", referencedColumnName = "CELLID")
public class LteCell extends Cell {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public enum DuplexMode {
		TDD, FDD;
	}

	private Long downlinkEarfcn;
	private Long uplinkEarfcn;
	private String mimoConfiguration;
	private DuplexMode cellDuplexingMode;
	private int pcid;

	// Constructors

	/** default constructor */
	public LteCell() {
	}

	/** minimal constructor */
	public LteCell(String id) {
		super(id);
	}

	@Column(name = "EnodebID")
	@XmlIDREF
	public String getEnodeb() {
		return this.btsOrNodeB;
	}

	public void setEnodeb(String enodeb) {
		this.btsOrNodeB = enodeb;
	}

	// @Column(name = "DOWNLINKBANDWIDTH")
	// public float getDownlinkBandwidth() {
	// return downlinkBandwidth;
	// }
	//
	// public void setDownlinkBandwidth(float downlinkBandwidth) {
	// this.downlinkBandwidth = downlinkBandwidth;
	// }
	//
	// @Column(name = "UPLINKBANDWIDTH")
	// public float getUplinkBandwidth() {
	// return uplinkBandwidth;
	// }
	//
	// public void setUplinkBandwidth(float uplinkBandwidth) {
	// this.uplinkBandwidth = uplinkBandwidth;
	// }
	//
	@Column(name = "DOWNLINKEARFCN")
	public Long getDownlinkEarfcn() {
		return downlinkEarfcn;
	}

	public void setDownlinkEarfcn(Long downlinkEarfcn) {
		this.downlinkEarfcn = downlinkEarfcn;
	}

	@Column(name = "UPLINKEARFCN")
	public Long getUplinkEarfcn() {
		return uplinkEarfcn;
	}

	public void setUplinkEarfcn(Long uplinkEarfcn) {
		this.uplinkEarfcn = uplinkEarfcn;
	}

	@Column(name = "MIMOCONFIGURATION")
	public String getMimoConfiguration() {
		return mimoConfiguration;
	}

	public void setMimoConfiguration(String mimoConfiguration) {
		this.mimoConfiguration = mimoConfiguration;
	}

	@Column(name = "CELLDUPLEXINGMODE", nullable = false)
	@Enumerated(EnumType.STRING)
	public DuplexMode getCellDuplexingMode() {
		return cellDuplexingMode;
	}

	public void setCellDuplexingMode(DuplexMode cellDuplexingMode) {
		this.cellDuplexingMode = cellDuplexingMode;
	}

	@Column(name = "PCID")
	public int getPcid() {
		return pcid;
	}

	public void setPcid(int pcid) {
		this.pcid = pcid;
	}

	@Column(name = "TacID")
	@XmlIDREF
	public String getTrackingArea() {
		return this.trackingArea;
	}

	public void setTrackingArea(String trackingArea) {
		this.trackingArea = trackingArea;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.LteCellBean;
	}

	// ******************* Functions from Bean

	@Transient
	@XmlTransient
	public String getEnodebBean() {
		return getEnodeb();
	}

	public void setEnodebBean(String node) {
		setEnodeb(node);
	}

	 @Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	 
	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	@Override
	public void setInsertBy(String insertBy) {
		super.setInsertBy(insertBy);
	}

	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	@Override
	public void setChangedby(String changedby) {
		super.setChangedby(changedby);
	}
	
	public LteCell toLteCell(InvLteCell entity) {
		LteCell lteCell = new LteCell();
		lteCell.setId(entity.getId());
		lteCell.setName(entity.getName());
		lteCell.setObjectId(entity.getObjectId());
		lteCell.setCellTechnology(entity.getCellTechnology());
		lteCell.setElementNodeId(entity.getElementNodeId());
		lteCell.setTrackingArea(entity.getTrackingArea());
		lteCell.setEnodeb(entity.getParent().getId());
		lteCell.setCellDuplexingMode(entity.getCellDuplexingMode());
//		lteCell.setRegistrationArea(entity.getRacId());
//		lteCell.setLocationArea(entity.getLacId());
		lteCell.setInsertdate(entity.getInsertdate());
		lteCell.setInsertBy(entity.getInsertBy());
		lteCell.setChangedate(entity.getChangedate());
		lteCell.setChangedby(entity.getChangedby());
		return lteCell;
	}


	@Transient
	public LteCell getNptView() {
		return this;
	}
}
