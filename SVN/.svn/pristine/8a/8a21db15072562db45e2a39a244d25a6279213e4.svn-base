package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.transientinfo.TransientCell;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "CELL")
@Inheritance(strategy = InheritanceType.JOINED)
public class Cell extends Followed implements EntryWithObjectId, CellBeanBase {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	protected String name;
	protected String objectId;
	protected Long nbAssignedPdch;
	protected Long nbBcchSdcch;
	protected String locationArea;
	protected String routingArea;
	protected String serviceArea;
	protected String registrationArea;
	protected String btsOrNodeB;
	protected String oldLocationArea;
	protected String oldRoutingArea;
	protected Boolean inNRA;// in National Roaming Area

	protected float nbCsSubscriber;
	protected float nbPsSubscriber;
	protected CellTechnology cellTechnology;

	protected Float maxNeighborDist2G;
	protected Float maxNeighborDist3G;
	protected Float maxNeighborDist4G;
	protected Long maxNb2GCells;
	protected Long maxNb3GCells;
	protected Long maxNb4GCells;
	protected String trackingArea;
	protected String elementNodeId;
	
	private final TransientCell transientCell = new TransientCell();

	// Constructors
	/** Default Constructor */
	public Cell() {
		super();
	}

	/** Minimal Constructor */
	public Cell(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "CELLID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "CELLNAME", length = 100, nullable = false)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Transient
	@XmlTransient
	public String getLocationArea() {
		return locationArea;
	}

	public void setLocationArea(String locationArea) {
		this.locationArea = locationArea;
	}

	@Transient
	@XmlTransient
	public String getServiceArea() {
		return serviceArea;
	}

	public void setServiceArea(String serviceArea) {
		this.serviceArea = serviceArea;
	}

	@Transient
	@XmlTransient
	public String getRegistrationArea() {
		return registrationArea;
	}

	public void setRegistrationArea(String registrationArea) {
		this.registrationArea = registrationArea;
	}

	@Transient
	@XmlTransient
	public String getRoutingArea() {
		return routingArea;
	}

	public void setRoutingArea(String routingArea) {
		this.routingArea = routingArea;
	}

	@Transient
	public float getNbCsSubscriber() {
		return nbCsSubscriber;
	}

	public void setNbCsSubscriber(float nbCsSubscriber) {
		this.nbCsSubscriber = nbCsSubscriber;
	}

	@Transient
	public float getNbPsSubscriber() {
		return nbPsSubscriber;
	}

	public void setNbPsSubscriber(float nbpsSubscriber) {
		this.nbPsSubscriber = nbpsSubscriber;

	}

	@Column(name = "cellTechnology", nullable = false)
	public CellTechnology getCellTechnology() {
		return cellTechnology;
	}

	public void setCellTechnology(CellTechnology cellTechnology) {
		this.cellTechnology = cellTechnology;
	}

	@Column(name = "MaxNeighborDist2G")
	public Float getMaxNeighborDist2G() {
		return maxNeighborDist2G;
	}

	public void setMaxNeighborDist2G(Float maxNeighborDist2G) {
		this.maxNeighborDist2G = maxNeighborDist2G;
	}

	@Column(name = "MaxNeighborDist3G")
	public Float getMaxNeighborDist3G() {
		return maxNeighborDist3G;
	}

	public void setMaxNeighborDist3G(Float maxNeighborDist3G) {
		this.maxNeighborDist3G = maxNeighborDist3G;
	}

	@Column(name = "MaxNeighborDist4G")
	public Float getMaxNeighborDist4G() {
		return maxNeighborDist4G;
	}

	public void setMaxNeighborDist4G(Float maxNeighborDist4G) {
		this.maxNeighborDist4G = maxNeighborDist4G;
	}

	@Column(name = "MaxNb2GCells")
	public Long getMaxNb2GCells() {
		if (maxNb2GCells != null)
			return maxNb2GCells;
		if (this instanceof LteCell)
			return Long.valueOf(504);
		return Long.valueOf(32);
	}

	public void setMaxNb2GCells(Long maxNb2GCells) {
		this.maxNb2GCells = maxNb2GCells;
	}

	@Column(name = "MaxNb3GCells")
	public Long getMaxNb3GCells() {
		if (maxNb3GCells != null)
			return maxNb3GCells;
		if (this instanceof LteCell)
			return Long.valueOf(504);
		return Long.valueOf(32);
	}

	public void setMaxNb3GCells(Long maxNb3GCells) {
		this.maxNb3GCells = maxNb3GCells;
	}

	@Column(name = "MaxNb4GCells")
	public Long getMaxNb4GCells() {
		if (maxNb4GCells != null)
			return maxNb4GCells;
		if (this instanceof LteCell)
			return Long.valueOf(504);
		return Long.valueOf(32);
	}

	public void setMaxNb4GCells(Long maxNb4GCells) {
		this.maxNb4GCells = maxNb4GCells;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.Cell;
	}

	@Transient
	@XmlTransient
	public String getTrackingArea() {
		return trackingArea;
	}

	public void setTrackingArea(String trackingArea) {
		this.trackingArea = trackingArea;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	@XmlTransient
	public float getScaleFactor() {
		return 0f;
	}

	@Override
	public String toString() {
		return getName();
	}

	@Override
	@Transient
	public String getElementName() {
		return getName();
	}

	@Override
	@Transient
	public String getElementId() {
		return getID_NPT();
	}

	protected Cell copyView() {

		Cell instance = this;

		Cell newInstance = (Cell) instance.clone();

		return newInstance;
	}

	@Override
	@Transient
	public String getReportedCGI() {
		return "";
	}

	@Override
	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}
 

	@Override
	@Transient
	public String getMcc() {
		return "MCC";
	}

	@Override
	@Transient
	public String getMnc() {
		return "MNC";
	}

	@Override
	@Transient
	public Double getLongitude() {
		return 0d;
	}

	@Override
	@Transient
	public Double getLatitude() {
		return 0d;
	}

	@Override
	@Transient
	public String getManufacturer() {
		return "Manufacturer";
	}

	public Object cloneCell() {
		return super.clone();
	}

	@Transient
	public String getID_NPT() {
		return getId();
	}

	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public HashMap<String, Set<String>> getNeConnections() {
		return transientCell.getNeConnections();
	}

	@Override
	@Transient
	public void setNeConnections(HashMap<String, Set<String>> neConnections) {
		transientCell.setNeConnections(neConnections);
	}

}
