package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;

@Entity
@Table(name = "UCMDB_STATICROUTINGPROTOCOL_VW")
public class InvStaticRoutingProtocol extends RoutingProtocol{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6177509694927257235L;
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
	public InvStaticRoutingProtocol() {
		super();
	}

	public InvStaticRoutingProtocol(String nodeId, PossibleNodeType nodeType) {
		super(nodeId, nodeType);
	}
	
	@Id
	@Column(name = "STATICROUTEID",nullable = false)
	@Override
	public String getId() {
 		return super.getId();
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
	
	@Column(name = "PREFERENCE")
	public Integer getPreference() {
		return preference;
	}

	public void setPreference(Integer preference) {
		this.preference = preference;
	}
	
	@Column(name = "TAG")
	public Long getTag() {
		return tag;
	}

	public void setTag(Long tag) {
		this.tag = tag;
	}

	@Transient
	public Double getTagD() {
		if(tag != null)
		return tag.doubleValue();
		return null;
	}
	
	@Transient
	public void setTagD(Double tag) {
		if(tag != null)
		setTag(tag.longValue());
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

	public StaticRoutingProtocol toStaticRoutingProtocol() {
		StaticRoutingProtocol staticRoutingProtocol = new StaticRoutingProtocol();
		staticRoutingProtocol.setId(getId());
		staticRoutingProtocol.setGlobalStaticRoutingProtocolId(getGlobalStaticRoutingProtocolId());
		staticRoutingProtocol.setDestIpAddress(getDestIpAddress());
		staticRoutingProtocol.setDestSubnetMask(getDestSubnetMask());
		staticRoutingProtocol.setNextHopIpAddress(getNextHopIpAddress());
		staticRoutingProtocol.setVersionId(getVersionId());
		staticRoutingProtocol.setVrfName(getVrfName());
		staticRoutingProtocol.setInterfaceName(getInterfaceName());
		staticRoutingProtocol.setDestName(getDestName());
		staticRoutingProtocol.setNextHopName(getNextHopName());
		staticRoutingProtocol.setDescription(getDescription());
		staticRoutingProtocol.setOrder(getOrder());
		staticRoutingProtocol.setValid(getValid());
		staticRoutingProtocol.setPreference(getPreference());
		staticRoutingProtocol.setTag(getTag());
		staticRoutingProtocol.setNodeId(getNodeId());
		staticRoutingProtocol.setNodeType(getNodeType());
		return staticRoutingProtocol;
	}

	public InvStaticRoutingProtocol fromStaticRoutingProtocol(StaticRoutingProtocol staticRoutingProtocol) {
		setId(staticRoutingProtocol.getId());
		setGlobalStaticRoutingProtocolId(staticRoutingProtocol.getGlobalStaticRoutingProtocolId());
		setDestIpAddress(staticRoutingProtocol.getDestIpAddress());
		setDestSubnetMask(staticRoutingProtocol.getDestSubnetMask());
		setNextHopIpAddress(staticRoutingProtocol.getNextHopIpAddress());
		setVersionId(staticRoutingProtocol.getVersionId());
		setVrfName(staticRoutingProtocol.getVrfName());
		setInterfaceName(staticRoutingProtocol.getInterfaceName());
		setDestName(staticRoutingProtocol.getDestName());
		setNextHopName(staticRoutingProtocol.getNextHopName());
		setDescription(staticRoutingProtocol.getDescription());
		setOrder(staticRoutingProtocol.getOrder());
		setValid(staticRoutingProtocol.getValid());
		setPreference(staticRoutingProtocol.getPreference());
		setTag(staticRoutingProtocol.getTag());
		return this;
	}
	

}
