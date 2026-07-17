package com.nettom.ace.ucmdb.domain.model.network;

import java.util.ArrayList;
import java.util.Set;

import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.mobinets.toolbox.ua.Group;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfo;
import com.nettom.ace.ucmdb.domain.model.transientinfo.TransientTelecomNode;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
public abstract class Node<T extends Followed> extends Instance implements DimNode, TelecomNodeBean<T> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	protected String site;
	protected Boolean isTunnelNode;
	protected Float totalPower;
	protected Float powerThreshold;
	protected String operator;

	// Constructors

	private final TransientTelecomNode transientTelecomNode = new TransientTelecomNode(this);

	/** Default Constructor */
	public Node() {
		super();
	}

	/** Minimal Constructor */
	public Node(String id) {
		super(id);
	}

	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	public TrafficNode getTrafficNode() {
		return null;
	}

	@Transient
	public Boolean getIsTunnelNode() {
		return isTunnelNode;
	}

	public void setIsTunnelNode(Boolean isTunnelNode) {
		this.isTunnelNode = isTunnelNode;
	}

	//////////////////////////////////// new functions from TelecomNodeBean that
	//////////////////////////////////// should have @Override as annotation

	@XmlTransient
	@Transient
	public Float getTotalPower() {
		return 0f;
	}

	public void setTotalPower(Float totalPower) {
		this.totalPower = totalPower;
	}

	@XmlTransient
	@Transient
	public Float getPowerThreshold() {
		return 0f;
	}

	public void setPowerThreshold(Float powerThreshold) {
		this.powerThreshold = powerThreshold;
	}

	public Boolean getTunnelNode() {
		return getIsTunnelNode();
	}

	public void setTunnelNode(Boolean isTunnelNode) {
		setIsTunnelNode(isTunnelNode);
	}

	 

	/*
	 * protected void copyConfigurationToNewNode(TelecomNodeBean<?> newNode) {
	 * newNode.setTelPhyInfo(NepTelecomNodePhyInfoFactory.INSTANCE().
	 * newPhyInfoInstance(this.getClass()));
	 * transientTelecomNode.copyConfigurationToNewNode(this, newNode); }
	 */

	@Transient
	@XmlTransient
	public boolean isSelectedOnGis() {
		return transientTelecomNode.getIsSelected();
	}

	public void setSelectedOnGis(boolean isSelected) {
		transientTelecomNode.setSelected(isSelected);
	}

	@Transient
	@XmlTransient
	public int getOnSiteNumber() {
		return transientTelecomNode.getOnSiteNumber();
	}

	public void setOnSiteNumber(int onSiteNumber) {
		transientTelecomNode.setOnSiteNumber(onSiteNumber);
	}

	// @Override
	@Transient
	@XmlTransient
	public String getParentTelecomComponent() {
		return transientTelecomNode.getParentTelecomComponent();
	}

	// @Override
	public void setParentTelecomComponent(String parentTelecomComponent) {
		transientTelecomNode.setParentTelecomComponent(parentTelecomComponent);
	}

	// @Override
	@Transient
	@XmlTransient
	public boolean getHasDownStream() {
		return transientTelecomNode.getHasDownStream();
	}

	// @Override
	public void setHasDownStream(boolean hasDownStream) {
		transientTelecomNode.setHasDownStream(hasDownStream);
	}

	// @Override
	@Transient
	@XmlTransient
	public boolean isDirectlyOnPort() {
		return transientTelecomNode.isDirectlyOnPort();
	}

	// @Override
	public void setDirectlyOnPort(boolean isDirectlyOnPort) {
		transientTelecomNode.setDirectlyOnPort(isDirectlyOnPort);
	}

	// @Override
	@Transient
	@XmlTransient
	public String getGroupLabel() {
		return transientTelecomNode.getGroupLabel();
	}

	// @Override
	public void setGroupLabel(String groupLabel) {
		transientTelecomNode.setGroupLabel(groupLabel);
	}

	// @Override
	@Transient
	@XmlTransient
	public ArrayList<String> getGroupLabels() {
		return transientTelecomNode.getGroupLabels();
	}

	// @Override
	public void setGroupLabels(ArrayList<String> labels) {
		transientTelecomNode.setGroupLabels(labels);
	}

	// @Override
	@Transient
	@XmlTransient
	public PossibleNodeType getNeType() {
		return transientTelecomNode.getNodeType();
	}

	// @Override
	public void setNeType(PossibleNodeType nodeType) {
		transientTelecomNode.setNodeType(nodeType);
	}

	// @Override
	@XmlTransient
	@Transient
	public final Boolean isRoutingTableEnabled() {
		Boolean flag = getRoutingTableAbility();
		return flag == null ? false : flag;
	}

	/**
	 * exist only to manage the @XmlTransient and to not return null for old
	 * processing issue
	 */
	public Boolean getRoutingTableAbility() {
		return null;
	}

	public void setRoutingTableAbility(Boolean routingTableAbility) {
	}

	// @Override
	@XmlTransient
	@Transient
	public final Boolean getAutoCreated() {
		Boolean flag = getIsAutoCreated();
		return flag == null ? false : flag;
	}

	/**
	 * exist only to manage the @XmlTransient and to not return null for old
	 * processing issue
	 */
	public Boolean getIsAutoCreated() {
		return null;
	}

	public void setIsAutoCreated(Boolean isAutoCreated) {
	}

	// @Override
	@XmlTransient
	@Transient
	public final Boolean isPseudoWNode() {
		Boolean flag = isPwNode();
		return flag == null ? false : flag;
	}

	/**
	 * exist only to manage the @XmlTransient and to not return null for old
	 * processing issue
	 */
	public Boolean isPwNode() {
		return null;
	}

	public void setPwNode(Boolean value) {
	}

	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {
		return getId();
	}

	// @Override
	public TelecomNodeBean<?> copy() {
		return (TelecomNodeBean<?>) this.clone();
	}

	@Override
	public int compareTo(Object o) {
		if (o != null)
			return toString().compareTo(o.toString());
		return -1;
	}

	@Override
	@Transient
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	// @Override
	public Object cloneTelNode() {
		return this.clone();
	}

	@Override
	public String toString() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}


	protected void copyNodeProperties(Node dest) {

		dest.setIsTunnelNode(getIsTunnelNode());
		dest.setTotalPower(getTotalPower());
		dest.setPowerThreshold(getPowerThreshold());
		// dest.setOperator(getOperator());
		dest.setOnSiteNumber(getOnSiteNumber());
		dest.setParentTelecomComponent(getParentTelecomComponent());
		dest.setHasDownStream(getHasDownStream());
		dest.setDirectlyOnPort(isDirectlyOnPort());
		dest.setNeType(getNeType());
		dest.setSite(getSite());
		dest.transientTelecomNode.setNodeSite(transientTelecomNode.getNodeSite());
		dest.setName(getName());
		dest.setObjectId(getObjectId());
		dest.setVersionId(getVersionId());
		dest.setTransientInstanceType(getTransientInstanceType());
		dest.setId(getId());
		dest.setChangedate(getChangedate());
		dest.setChangedby(getChangedby());
		dest.setInsertBy(getInsertBy());
		dest.setExternalCode(getExternalCode());
		dest.setProvisionedDate(getProvisionedDate());
		dest.setNetStatus(getNetStatus());
		dest.setSubNetStatus(getSubNetStatus());
		// dest.setImporterConnector(getImporterConnector());
	}
	
	 
}
