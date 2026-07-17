package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Where;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IpVrfRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;

@Entity
@Table(name = "UCMDB_ROUTINGTABLERECORD_VW")
@Where(clause = "dtype='IpVrfRecord'")
public class InvVrfRoutingTable extends NepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4214068817047279361L;
	private String nodeId;
	private RoutingProtocolType routingProtocolType;
	private String destIp;
	private String destMask;
	private double metric = 0d;
	private double adminCost = 0d;
	private String nextHopIp;
	private String srcInterface;
	private String age;
	private String description;
	private DataStatus status;
	private String vpnName;
	private String versionId;
	private PossibleNodeType nodeType;
	private boolean isDefaultGateway;
	private String vpnId;
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Override
	public void setId(String id) {
		super.setId(id);
	}
	
	@PropertyUI(displayName = "VRF Name", order = 0)
	@Column(name = "VPN_NAME")
	public String getVpnName() {
		return vpnName;
	}

	public void setVpnName(String vpnName) {
		this.vpnName = vpnName;
	}
	
	
	@PropertyUI(displayName = "Routing Protocol", order = 1)
	@Column(name = "ROUTINGPROTOCOLTYPE")
	@Enumerated(EnumType.STRING)
	public RoutingProtocolType getRoutingProtocolType() {
		return routingProtocolType;
	}
	
	

	public void setRoutingProtocolType(RoutingProtocolType routingProtocolType) {
		this.routingProtocolType = routingProtocolType;
	}
	
	@PropertyUI(displayName = "Destination IP", order = 2)
	@Column(name = "DESTIP")
	public String getDestIp() {
		return destIp;
	}

	public void setDestIp(String destIp) {
		this.destIp = destIp;
	}
	
	@PropertyUI(displayName = "Mask", order = 3)
	@Column(name = "DESTMASK")
	public String getDestMask() {
		return destMask;
	}

	public void setDestMask(String destMask) {
		this.destMask = destMask;
	}

	@PropertyUI(displayName = "Admin Cost", order = 4)
	@Column(name = "ADMINCOST")
	public double getAdminCost() {
		return adminCost;
	}

	public void setAdminCost(double adminCost) {
		this.adminCost = adminCost;
	}
	
	@PropertyUI(displayName = "Metric", order = 5)
	@Column(name = "METRIC")
	public double getMetric() {
		return metric;
	}

	public void setMetric(double metric) {
		this.metric = metric;
	}
	
	@PropertyUI(displayName = "Next Hop IP", order = 6)
	@Column(name = "NEXTHOPIP")
	public String getNextHopIp() {
		return nextHopIp;
	}

	public void setNextHopIp(String nextHopIp) {
		this.nextHopIp = nextHopIp;
	}

	@PropertyUI(displayName = "Local Interface", order = 7)
	@Column(name = "SRCINTERFACE")
	public String getSrcInterface() {
		return srcInterface;
	}

	public void setSrcInterface(String srcInterface) {
		this.srcInterface = srcInterface;
	}
	
	@PropertyUI(displayName = "Age", order = 8)
	@Column(name = "AGE")
	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}
	
	@PropertyUI(displayName = "Description", order = 9)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "Status", order = 10)
	@Column(name = "STATUS")
	@Enumerated(EnumType.STRING)
	public DataStatus getStatus() {
		return status;
	}
	
	public void setStatus(DataStatus status) {
		this.status = status;
	}

	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	
	@Column(name = "NODETYPE")
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "ISDEFAULTGATEWAY")
	public boolean isDefaultGateway() {
		return isDefaultGateway;
	}

	public void setDefaultGateway(boolean isDefaultGateway) {
		this.isDefaultGateway = isDefaultGateway;
	}

	@Column(name = "VPNID")
	public String getVpnId() {
		return vpnId;
	}

	public void setVpnId(String vpnId) {
		this.vpnId = vpnId;
	}

	public IpVrfRecord toIpVrfRecord() {
		IpVrfRecord ipVrfRecord=new IpVrfRecord();
		
		ipVrfRecord.setVpnId(getVpnId());
		ipVrfRecord.setId(getId());
		ipVrfRecord.setAdminCost(getAdminCost());
		ipVrfRecord.setDestinationIP(getDestIp());
		ipVrfRecord.setMask(getDestMask());
		ipVrfRecord.setRoutingProtocolType(getRoutingProtocolType());
		ipVrfRecord.setNodeId(getNodeId());
		ipVrfRecord.setNodeType(getNodeType());
		ipVrfRecord.setNextHopIP(getNextHopIp() == null ? "" : getNextHopIp());
		ipVrfRecord.setMetric(getMetric());
		ipVrfRecord.setAge(getAge());
		ipVrfRecord.setDefaultGateway(isDefaultGateway());
		ipVrfRecord.setDescription(getDescription());
		//ipVrfRecord.setRecordOrder(getRecordOrder());
		ipVrfRecord.setSrcInterface(getSrcInterface());
		ipVrfRecord.setStatus(getStatus());
		ipVrfRecord.setVersionid(getVersionId());
		
		
		return ipVrfRecord;
	}

	public InvVrfRoutingTable fromIpVrfRecord(IpVrfRecord ipVrfRecord) {
		
		 setVpnId(ipVrfRecord.getVpnId());
		 setId(ipVrfRecord.getId());
		 setAdminCost(ipVrfRecord.getAdminCost());
		 setDestIp(ipVrfRecord.getDestinationIP());
		 setDestMask(ipVrfRecord.getMask());
		 setRoutingProtocolType(ipVrfRecord.getRoutingProtocolType());
		 setNodeId(ipVrfRecord.getNodeId());
		 setNodeType(ipVrfRecord.getNodeType());
		 setNextHopIp(ipVrfRecord.getNextHopIP());
		 setMetric(ipVrfRecord.getMetric());
		 setAge(ipVrfRecord.getAge());
		 setDefaultGateway(ipVrfRecord.isDefaultGateway());
		 setDescription(ipVrfRecord.getDescription());
		// setRecordOrder(ipVrfRecord.getRecordOrder());
		 setSrcInterface(ipVrfRecord.getSrcInterface());
		 setStatus(ipVrfRecord.getStatus());
		 setVersionId(ipVrfRecord.getVersionid());
		 
		return this;
	}
	
	@Transient
	public InvVpn getInvVpn() {
		InvVpn invVpn = new InvVpn();
		invVpn.setId(getVpnId());
		invVpn.setName(getVpnName());
		
		return invVpn;
	}

	public void setInvVpn(InvVpn invVpn) {
		if (invVpn != null) {
			setVpnId(invVpn.getId());
			setVpnName(invVpn.getName());
			
		}
	}
	
	@Transient
	public SubInterface getSubInterface() {
		SubInterface subInterface = new SubInterface();
		subInterface.setName(getSrcInterface());
		return subInterface;
	}
	
	public void setSubInterface(SubInterface subInterface) {
		if(subInterface != null) {
			setSrcInterface(subInterface.getName());
		}
	}
	
	@Transient
	public UcmdbInvNodeInterface getNodeInterface() {
		UcmdbInvNodeInterface nodeInterface = new UcmdbInvNodeInterface();
		nodeInterface.setNodeName(getSrcInterface());
		return nodeInterface;
	}
	
	public void setNodeInterface(UcmdbInvNodeInterface nodeInterface) {
		if(nodeInterface != null) {
			setSrcInterface(nodeInterface.getNodeName());
		}
		
	}
}
