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
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IPRoutingTableRecord;

@Entity
@Table(name = "UCMDB_ROUTINGTABLERECORD_VW")
@Where(clause = "dtype='IPRoutingTableRecord'")
public class InvValidRoutingTable extends NepObject{


	private static final long serialVersionUID = -6267616266574125127L;
	private RoutingProtocolType routingProtocolType;
	private String destIp;
	private String destMask;
	private String nextHopIp;
	private String nodeId;
	private DataStatus status;
	private String srcInterface;
	private String description;
	private double metric = 0d;
	private double adminCost = 0d;
	private String age;
	private int recordOrder;
	private boolean isDefaultGateway;
	private String versionId;
	private String dType;
	private String vpnId;
	private String name;
	private String nodeName;
	private String nodeObjectId;
	private PossibleNodeType nodeType; 
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
 		return super.getId();
	}
	
	@Override
	public void setId(String id) {
		// TODO Auto-generated method stub
		super.setId(id);
	}

	@PropertyUI(displayName = "Routing Protocol", order = 0)
	@Column(name = "ROUTINGPROTOCOLTYPE")
	@Enumerated(EnumType.STRING)
	public RoutingProtocolType getRoutingProtocolType() {
		return routingProtocolType;
	}
	
	public void setRoutingProtocolType(RoutingProtocolType routingProtocolType) {
		this.routingProtocolType = routingProtocolType;
	}


	@PropertyUI(displayName = "Destination IP", order = 1)
	@Column(name = "DESTIP")
	public String getDestIp() {
		return destIp;
	}

	public void setDestIp(String destIp) {
		this.destIp = destIp;
	}

	@PropertyUI(displayName = "Mask", order = 2)
	@Column(name = "DESTMASK")
	public String getDestMask() {
		return destMask;
	}

	public void setDestMask(String destMask) {
		this.destMask = destMask;
	}

	@PropertyUI(displayName = "Admin Cost", order = 3)
	@Column(name = "ADMINCOST")
	public double getAdminCost() {
		return adminCost;
	}

	public void setAdminCost(double adminCost) {
		this.adminCost = adminCost;
	}
	
	@PropertyUI(displayName = "Metric", order = 4)
	@Column(name = "METRIC")
	public double getMetric() {
		return metric;
	}

	public void setMetric(double metric) {
		this.metric = metric;
	}

	@PropertyUI(displayName = "Next Hop IP", order = 5)
	@Column(name = "NEXTHOPIP")
	public String getNextHopIp() {
		return nextHopIp;
	}

	public void setNextHopIp(String nextHopIp) {
		this.nextHopIp = nextHopIp;
	}

	@PropertyUI(displayName = "Local Interface", order = 6)
	@Column(name = "SRCINTERFACE")
	public String getSrcInterface() {
		return srcInterface;
	}

	public void setSrcInterface(String srcInterface) {
		this.srcInterface = srcInterface;
	}
	
	@PropertyUI(displayName = "Age", order = 7)
	@Column(name = "AGE")
	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}
	
	@PropertyUI(displayName = "Description", order = 8)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "Status", order = 9)
	@Column(name = "STATUS")
	@Enumerated(EnumType.STRING)
	public DataStatus getStatus() {
		return status;
	}
	
	public void setStatus(DataStatus status) {
		this.status = status;
	}
	
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}


	@Column(name = "RECORDORDER")
	public int getRecordOrder() {
		return recordOrder;
	}

	public void setRecordOrder(int recordOrder) {
		this.recordOrder = recordOrder;
	}

	@Column(name = "ISDEFAULTGATEWAY")
	public boolean isDefaultGateway() {
		return isDefaultGateway;
	}

	public void setDefaultGateway(boolean isDefaultGateway) {
		this.isDefaultGateway = isDefaultGateway;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "DTYPE")
	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	@Column(name = "VPNID")
	public String getVpnId() {
		return vpnId;
	}

	public void setVpnId(String vpnId) {
		this.vpnId = vpnId;
	}

	@Column(name = "VPN_NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "NODE_NAME")
	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	@Column(name = "NODE_OBJECT_ID")
	public String getNodeObjectId() {
		return nodeObjectId;
	}

	public void setNodeObjectId(String nodeObjectId) {
		this.nodeObjectId = nodeObjectId;
	}

	@Column(name = "NODE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
	public IPRoutingTableRecord toIPRoutingTableRecord() {
		IPRoutingTableRecord ipRoutingTableRecord=new IPRoutingTableRecord();
		
		ipRoutingTableRecord.setId(getId());
		ipRoutingTableRecord.setAdminCost(getAdminCost());
		ipRoutingTableRecord.setDestinationIP(getDestIp());
		ipRoutingTableRecord.setMask(getDestMask());
		ipRoutingTableRecord.setRoutingProtocolType(getRoutingProtocolType());
		ipRoutingTableRecord.setNodeId(getNodeId());
		ipRoutingTableRecord.setNodeType(getNodeType());
		ipRoutingTableRecord.setNextHopIP(getNextHopIp() == null ? "" : getNextHopIp());
		ipRoutingTableRecord.setMetric(getMetric());
		ipRoutingTableRecord.setAge(getAge());
		ipRoutingTableRecord.setDefaultGateway(isDefaultGateway());
		ipRoutingTableRecord.setDescription(getDescription());
		ipRoutingTableRecord.setRecordOrder(getRecordOrder());
		ipRoutingTableRecord.setSrcInterface(getSrcInterface());
		ipRoutingTableRecord.setStatus(getStatus());
		ipRoutingTableRecord.setVersionid(getVersionId());
		
		
		return ipRoutingTableRecord;
	}

	public InvValidRoutingTable fromIPRoutingTableRecord(IPRoutingTableRecord ipRoutingTableRecord) {
		 setId(ipRoutingTableRecord.getId());
		 setAdminCost(ipRoutingTableRecord.getAdminCost());
		 setDestIp(ipRoutingTableRecord.getDestinationIP());
		 setDestMask(ipRoutingTableRecord.getMask());
		 setRoutingProtocolType(ipRoutingTableRecord.getRoutingProtocolType());
		 setNodeId(ipRoutingTableRecord.getNodeId());
		 setNodeType(ipRoutingTableRecord.getNodeType());
		 setNextHopIp(ipRoutingTableRecord.getNextHopIP());
		 setMetric(ipRoutingTableRecord.getMetric());
		 setAge(ipRoutingTableRecord.getAge());
		 setDefaultGateway(ipRoutingTableRecord.isDefaultGateway());
		 setDescription(ipRoutingTableRecord.getDescription());
		 setRecordOrder(ipRoutingTableRecord.getRecordOrder());
		 setSrcInterface(ipRoutingTableRecord.getSrcInterface());
		 setStatus(ipRoutingTableRecord.getStatus());
		 setVersionId(ipRoutingTableRecord.getVersionid());
		 
		return this;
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
