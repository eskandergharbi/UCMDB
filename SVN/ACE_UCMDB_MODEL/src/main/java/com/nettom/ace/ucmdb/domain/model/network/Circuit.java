package com.nettom.ace.ucmdb.domain.model.network;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.dimension.DimQosNode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeBPieceType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author hhelweh
 */

@Entity
@Table(name = "CIRCUITTRAFFIC")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class Circuit extends TrafficSource<Circuit> implements DimQosNode, IpRoute {

	private static final long serialVersionUID = 1L;
	protected String protectedId;
	protected TransmissionMode transmissionMode;
	protected String nodeId;
	protected String vLan;
	protected String groupName;
	protected UserDemandsTrafficTypes demandTrafficType;
	protected Integer bwRequirement;
	protected PossibleNodeType nodeType;
	protected ENodeBPieceType serviceType;
	private String startNodeIP;
	private String endNodeIP;
	protected Float actualDemandsMbps;
	protected String parentBeforeLoop;
	protected boolean hasLoop = false;
	protected String circuit1;
	private String circuitType;
	private String backToBack;

	/** default constructor */
	public Circuit() {
		setNeType(PossibleNodeType.Circuit);
		setOnSiteNumber(0);
		setSelectedOnGis(false);
	}

	/** minimal constructor */
	public Circuit(String id) {
		this();
		this.id = id;
	}

	public Circuit(String _version, String id, String site, String parent) {
		this(id);
		setVersionId(_version);
		setSite(site);
		setParentTelecomComponent(parent);
		setNeType(PossibleNodeType.Circuit);
	}

	@Id
	@Column(name = "TrafficSourceID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Route")
	@Lob
	public String getRoute() {
		return route;
	}

	public void setRoute(String route) {
		this.route = route;
	}

	@Column(name = "ProtectedId")
	public String getProtectedId() {
		return protectedId;
	}

	public void setProtectedId(String protectedId) {
		this.protectedId = protectedId;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "Name", length = 300)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "ObjectID", length = 300)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "DestinationID")
	@XmlIDREF
	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.setParentTelecomComponent(destination);
		this.destination = destination;
	}

	@Column(name = "Vlan")
	public String getVlan() {
		return vLan;
	}

	public void setVlan(String vLan) {
		this.vLan = vLan;
	}

	@Column(name = "Capacity")
	public float getCapacity() {
		return capacity;
	}

	public void setCapacity(float capacity) {
		this.capacity = capacity;
	}

	@Column(name = "NodeId")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "NodeType")
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "TrafficType")
	public TransmissionMode getTransmissionMode() {
		return transmissionMode;
	}

	public void setTransmissionMode(TransmissionMode transmissionMode) {

		this.transmissionMode = transmissionMode;

		if (transmissionMode != null) {
			switch (transmissionMode) {
			case E1:
				setCapacity(1);
				break;
			case E2:
				setCapacity(2 * 31);
				break;
			case E3:
				setCapacity(TransmissionLinkVcCfg.VC3_CAPACITY);
				break;
			case E4:
				setCapacity(TransmissionLinkVcCfg.VC4_CAPACITY);
				break;
			case STM1:
				setCapacity(TransmissionLinkVcCfg.VC4_CAPACITY);
				break;
			case STM4:
				setCapacity(4 * TransmissionLinkVcCfg.VC4_CAPACITY);
				break;
			case STM16:
				setCapacity(16 * TransmissionLinkVcCfg.VC4_CAPACITY);
				break;
			case STM64:
				setCapacity(64 * TransmissionLinkVcCfg.VC4_CAPACITY);
				break;
			case ETHERNET: {
				if (this.capacity == 0)
					setCapacity(1);
				break;
			}
			default:
				setCapacity(1);
				break;
			}
		}
	}

	@Column(name = "GROUPNAME")
	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	@Column(name = "demandtraffictype")
	public UserDemandsTrafficTypes getDemandTrafficType() {
		return demandTrafficType;
	}

	public void setDemandTrafficType(UserDemandsTrafficTypes demandTrafficType) {
		this.demandTrafficType = demandTrafficType;
	}

	@Column(name = "bwrequirement")
	public Integer getBwRequirement() {
		return bwRequirement;
	}

	public void setBwRequirement(Integer bwRequirement) {
		this.bwRequirement = bwRequirement;
	}

	@Transient
	public Long getAf11BwPriority() {
		if (demandTrafficType != null && demandTrafficType.equals(UserDemandsTrafficTypes.PRIORITY)
				&& bwRequirement != null)
			return bwRequirement.longValue();
		return 100L;
	}

	@Transient
	public Long getAf12BwPriority() {
		if (demandTrafficType != null && demandTrafficType.equals(UserDemandsTrafficTypes.INTERACTIVE)
				&& bwRequirement != null)
			return bwRequirement.longValue();
		return 100L;
	}

	@Transient
	public Long getBeBwPriority() {
		if (demandTrafficType != null && demandTrafficType.equals(UserDemandsTrafficTypes.BESTEFFORT)
				&& bwRequirement != null)
			return bwRequirement.longValue();
		return 100L;
	}

	@Transient
	public VCMapping getEthVCMapping() {
		if (getTransmissionMode() != null)
			switch (getTransmissionMode()) {
			case E1:
				return VCMapping.VC12;
			case E3:
				return VCMapping.VC3;
			case STM1:
				return VCMapping.VC4;

			default:
				return VCMapping.VC12;
			}
		return VCMapping.VC12;
	}

	@Column(name = "operator")
	@XmlIDREF
	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	@Column(name = "startnodeip")
	public String getStartNodeIP() {
		return startNodeIP;
	}

	public void setStartNodeIP(String startNodeIP) {
		this.startNodeIP = startNodeIP;
	}

	@Column(name = "endnodeip")
	public String getEndNodeIP() {
		return endNodeIP;
	}

	public void setEndNodeIP(String endNodeIP) {
		this.endNodeIP = endNodeIP;
	}

	@Column(name = "servicetype")
	@Enumerated(EnumType.STRING)
	public ENodeBPieceType getServiceType() {
		return serviceType;
	}

	public void setServiceType(ENodeBPieceType serviceType) {
		this.serviceType = serviceType;
	}

	@Column(name = "ActualDemandsMbps")
	public Float getActualDemandsMbps() {
		return actualDemandsMbps;
	}

	public void setActualDemandsMbps(Float actualDemandsMbps) {
		this.actualDemandsMbps = actualDemandsMbps;
	}

	@Transient
	public String getParentBeforeLoop() {
		return parentBeforeLoop;
	}

	public void setParentBeforeLoop(String parentBeforeLoop) {
		this.parentBeforeLoop = parentBeforeLoop;
	}

	@Transient
	public boolean isHasLoop() {
		return hasLoop;
	}

	public void setHasLoop(boolean hasLoop) {
		this.hasLoop = hasLoop;
	}

	@Transient
	public String getParentNode(boolean breakLoop) {
		if ((this.hasLoop == true) && (breakLoop == false)) {
			if (this.getParentBeforeLoop() != null)
				return this.getParentBeforeLoop();
		}

		return destination;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.Circuit;
	}

	@Column(name = "CIRCUITTYPE")
	public String getCircuitType() {
		return circuitType;
	}

	public void setCircuitType(String circuitType) {
		this.circuitType = circuitType;
	}

	@Override
	@Transient
	@XmlTransient
	public String getRouteL1LinkIDsSeparatedwithColon() {
		return getRoute();
	}

	@Override
	public void setRouteL1LinkIDsSeparatedwithColon(String routeL1LinkIDsSeparatedwithColon) {
		setRoute(routeL1LinkIDsSeparatedwithColon);
	}

	@Override
	@Transient
	public String getID_NPT() {
		return String.valueOf(getId());
	}

	@Transient
	public Float getCapacityInMbps() {

		float circuitCapacity = 0f;

		if (getTransmissionMode() == TransmissionMode.E1)
			circuitCapacity = (getCapacity() * 64 * 32) / (1024);
		else
			circuitCapacity = getCapacity();

		return circuitCapacity;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return null;
	}

	@Override
	@Transient
	public Circuit getNptView() {
		return this;
	}

	// @Transient
	@Column(name = "BackToBack")
	public String getBackToBack() {
		return backToBack;
	}

	public void setBackToBack(String backToBack) {
		this.backToBack = backToBack;
	}

	@Transient
	public List<String> getBackToBackAsList() {
		List<String> results = new ArrayList<String>();
		if (backToBack != null) {
			String[] v = backToBack.split("\\|");
			results = Arrays.asList(v);
		}
		return results;
	}

	@Transient
	public void setBackToBackFromList(List<String> list) {
		String value = "";
		if (list != null && list.size() > 0) {
			for (String s : list)
				value += s + "|";

			if (value.contains("|"))
				value = value.substring(0, value.lastIndexOf("|"));
		}
		backToBack = value;
	}

	public String toString() {
		return groupName;
	}
}
