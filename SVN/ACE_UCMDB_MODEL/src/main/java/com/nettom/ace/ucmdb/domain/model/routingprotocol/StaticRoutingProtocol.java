package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
public class StaticRoutingProtocol extends RoutingProtocol {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String globalStaticRoutingProtocolId;
	private String destIpAddress;
	private String destSubnetMask;
	private String nextHopIpAddress;

	private String versionId;
	private String vrfName;
	private String interfaceName;
	private String destName;
	private String nextHopName;
	private String description;
	private int order;

	private boolean valid = true;

	private Integer preference;
	private Long tag;

	/** Default Constructor */
	public StaticRoutingProtocol() {
		super();
	}

	public StaticRoutingProtocol(String nodeId, PossibleNodeType nodeType) {
		super(nodeId, nodeType);
	}

	/** minimal constructor */
	public StaticRoutingProtocol(String id) {
		super();
		this.id = id;
	}

	public StaticRoutingProtocol(String id, String nodeId, PossibleNodeType nodeType) {
		super();
		this.id = id;
		this.nodeId = nodeId;
		this.nodeType = nodeType;
	}

	@Id
	@Column(name = "STATICROUTEID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "GlobalStaticProtocolid", insertable = false, updatable = false)
	public String getGlobalStaticRoutingProtocolId() {
		return globalStaticRoutingProtocolId;
	}

	public void setGlobalStaticRoutingProtocolId(String globalStaticRoutingProtocolId) {
		this.globalStaticRoutingProtocolId = globalStaticRoutingProtocolId;
	}

	@Column(name = "NODETYPE")
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "DESTIPADDRESS")
	public String getDestIpAddress() {
		return destIpAddress;
	}

	public void setDestIpAddress(String destIpAddress) {
		this.destIpAddress = destIpAddress;
	}

	@Column(name = "DESTSUBNETMASK")
	public String getDestSubnetMask() {
		return destSubnetMask;
	}

	public void setDestSubnetMask(String destSubnetMask) {
		this.destSubnetMask = destSubnetMask;
	}

	@Column(name = "NEXTHOPIPADDRESS")
	public String getNextHopIpAddress() {
		return nextHopIpAddress;
	}

	public void setNextHopIpAddress(String nextHopIpAddress) {
		this.nextHopIpAddress = nextHopIpAddress;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "VRFNAME")
	public String getVrfName() {
		return vrfName;
	}

	public void setVrfName(String vrfName) {
		this.vrfName = vrfName;
	}

	@Column(name = "INTERFACENAME")
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	@Column(name = "DESTNAME")
	public String getDestName() {
		return destName;
	}

	public void setDestName(String destName) {
		this.destName = destName;
	}

	@Column(name = "NEXTHOPNAME")
	public String getNextHopName() {
		return nextHopName;
	}

	public void setNextHopName(String nextHopName) {
		this.nextHopName = nextHopName;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "ROUTEORDER")
	public int getOrder() {
		return order;
	}

	public void setOrder(int order) {
		this.order = order;
	}

	@Transient
	public boolean getValid() {
		return valid;
	}

	public void setValid(boolean valid) {
		this.valid = valid;
	}

	@Column(name = "preference")
	public Integer getPreference() {
		return preference;
	}

	public void setPreference(Integer preference) {
		this.preference = preference;
	}

	@Column(name = "tag")
	public Long getTag() {
		return tag;
	}

	public void setTag(Long tag) {
		this.tag = tag;
	}

	public boolean equals(StaticRoutingProtocol s) {

		return (this.destIpAddress.equals(s.getDestIpAddress()) && this.destIpAddress.equals(s.getDestSubnetMask())
				&& this.nextHopIpAddress.equals(s.getNextHopIpAddress()));
	}

	public boolean contains(List<StaticRoutingProtocol> l) {
		boolean res = false;
		for (StaticRoutingProtocol s : l) {
			res = res || this.equals(s);
		}
		return res;
	}

	@Transient
	public String getKey() {
		String key = "";
		if (getDestIpAddress() != null && getDestSubnetMask() != null && getNextHopIpAddress() != null) {
			key = getDestIpAddress() + "_" + getDestSubnetMask() + "_" + getNextHopIpAddress();
		}
		return key;
	}

	public void computeImportableId() {
		if (destIpAddress != null)
			id = destIpAddress + "_";
		if (destSubnetMask != null)
			id += destSubnetMask + "_";
		if (nextHopIpAddress != null)
			id += nextHopIpAddress + "_";
		if (nextHopName != null)
			id += nextHopName + "_";
		if (description != null)
			id += description + "_";
		id += order + "_";

	}
}
