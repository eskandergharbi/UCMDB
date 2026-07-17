package com.nettom.ace.ucmdb.domain.model.logicalCircuit;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TunnelType;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "LOGICALCIRCUIT")
public class LogicalCircuit extends Followed implements IElementWithAdditionalInfo, IElementWithName {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String identifier;
	private String name;
	private String description;
	private String startNodeId;
	private String endNodeId;
	private PossibleNodeType startNodeType;
	private PossibleNodeType endNodeType;
	private float trafficLoad; // Mbps
	private TrafficType trafficType;
	private String protectedCircuitId;
	private String versionId;
	private Boolean direction = true;
	private Integer vlanid;
	private TunnelType tunneltype = TunnelType.STATIC;
	private String affinity;

	public LogicalCircuit() {
	}

	public LogicalCircuit(String id) {
		this.id = id;
	}

	public LogicalCircuit(TunnelType tunneltype) {
		this.tunneltype = tunneltype;
	}

	@Id
	@Column(name = "logicalCircuitId", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "identifier")
	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}

	@Column(name = "name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "startnodeId")
	public String getStartNodeId() {
		return startNodeId;
	}

	public void setStartNodeId(String startNodeId) {
		this.startNodeId = startNodeId;
	}

	@Column(name = "endNodeId")
	public String getEndNodeId() {
		return endNodeId;
	}

	public void setEndNodeId(String endNodeId) {
		this.endNodeId = endNodeId;
	}

	@Column(name = "startNodeType")
	public PossibleNodeType getStartNodeType() {
		return startNodeType;
	}

	public void setStartNodeType(PossibleNodeType startNodeType) {
		this.startNodeType = startNodeType;
	}

	@Column(name = "endNodeType")
	public PossibleNodeType getEndNodeType() {
		return endNodeType;
	}

	public void setEndNodeType(PossibleNodeType endNodeType) {
		this.endNodeType = endNodeType;
	}

	@Column(name = "trafficLoad")
	public float getTrafficLoad() {
		return trafficLoad;
	}

	public void setTrafficLoad(float trafficLoad) {
		this.trafficLoad = trafficLoad;
	}

	@Column(name = "trafficType")
	@Enumerated(EnumType.STRING)
	public TrafficType getTrafficType() {
		return trafficType;
	}

	public void setTrafficType(TrafficType trafficType) {
		this.trafficType = trafficType;
	}

	@Column(name = "protectedCircuitId")
	public String getProtectedCircuitId() {
		return protectedCircuitId;
	}

	public void setProtectedCircuitId(String protectedCircuitId) {
		this.protectedCircuitId = protectedCircuitId;
	}

	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "Tunneltype")
	public TunnelType getTunneltype() {
		return tunneltype;
	}

	public void setTunneltype(TunnelType tunneltype) {
		this.tunneltype = tunneltype;
	}

	@Column(name = "Direction")
	public Boolean getDirection() {
		if (direction != null)
			return direction;
		return true;
	}

	public void setDirection(Boolean direction) {
		this.direction = direction;
	}

	@Column(name = "VlanId")
	public Integer getVlanId() {
		return vlanid;
	}

	public void setVlanId(Integer vlanid) {
		this.vlanid = vlanid;
	}

	@Column(name = "AFFINITYID")
	public String getAffinity() {
		return affinity;
	}

	public void setAffinity(String affinity) {
		this.affinity = affinity;
	}

	@Transient
	public String toString() {
		return name;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.LogicalCircuit;
	}

	@Override
	@XmlTransient
	@Transient
	public String getElementId() {
		return getId();
	}

	@Transient
	@Override
	public String getElementName() {
		return getName();
	}
}
