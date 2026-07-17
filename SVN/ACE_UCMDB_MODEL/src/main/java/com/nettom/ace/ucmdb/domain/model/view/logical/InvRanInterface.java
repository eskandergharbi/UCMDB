package com.nettom.ace.ucmdb.domain.model.view.logical;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.InterfacesTypes;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RanInterfaceTransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.network.logical.PointCode;
import com.nettom.ace.ucmdb.domain.model.network.logical.RanInterfaceParticipant;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
@Entity
@Table(name = "UCMDB_RAN_INTERFACE")
public class InvRanInterface extends Followed{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private String id;
	private String name;
	private InterfacesTypes type;
	private RanInterfaceTransmissionTechnology technology;
	private String versionId;
	private Integer txbw;
	private Integer rxbw;

	private String participant1Id;//DB ID of raninterfaceparticipant table(for node1Id)
	private String node1Id;//should be source or destination
	private String node1Name;
	private String node1Type;

	private String participant2Id;////DB ID of raninterfaceparticipant table(for node2Id)
	private String node2Id; //should be destination or source
	private String node2Name;
	private String node2Type;
	private String netStatusName;
	private Map<String, List<InvRanInterfacePort>> physicalPorts;
	private Map<String, List<InvRanInterfacePort>>  virtualPorts;
	private Map<String, List<PointCode>> pointCodes;
	private Map<String,RanInterfaceParticipant> participants = new HashMap<String,RanInterfaceParticipant>();
	@Id
	@Column(name = "interface_id")
	@Override
	public String getId() {
		return id;
	}
	@Override
	public void setId(String id) {
		this.id = id;
	}
	@PropertyUI(displayName = "Interface Name",order = 0)
	@Column(name = "INTERFACE_NAME")
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@PropertyUI(displayName = "Type",order = 1)
	@Column(name="INTERFACE_TYPE")
	@Enumerated(EnumType.STRING)
	public InterfacesTypes getType() {
		return type;
	}
	public void setType(InterfacesTypes type) {
		this.type = type;
	}

	@PropertyUI(displayName = "Technology",order = 2)
	@Column(name = "INTERFACE_TECHNOLOGY")
	@Enumerated(EnumType.STRING)
	public RanInterfaceTransmissionTechnology getTechnology() {
		return technology;
	}
	public void setTechnology(RanInterfaceTransmissionTechnology technology) {
		this.technology = technology;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	@PropertyUI(displayName = "TXBW",order = 3)
	@Column(name = "TXBW")
	public Integer getTxbw() {
		return txbw;
	}
	public void setTxbw(Integer txbw) {
		this.txbw = txbw;
	}
	@PropertyUI(displayName = "RXBW",order = 4)
	@Column(name = "RXBW")
	public Integer getRxbw() {
		return rxbw;
	}
	public void setRxbw(Integer rxbw) {
		this.rxbw = rxbw;
	}

	@Column(name = "PARTICIPANT1_ID")
	public String getParticipant1Id() {
		return participant1Id;
	}
	public void setParticipant1Id(String participant1Id) {
		this.participant1Id = participant1Id;
	}
	@Column(name = "NODE1_ID")
	public String getNode1Id() {
		return node1Id;
	}
	public void setNode1Id(String node1Id) {
		this.node1Id = node1Id;
	}

	@Column(name = "NODE1_NAME")
	public String getNode1Name() {
		return node1Name;
	}
	public void setNode1Name(String node1Name) {
		this.node1Name = node1Name;
	}
	@Column(name = "NODE1_TYPE")
	public String getNode1Type() {
		return node1Type;
	}
	public void setNode1Type(String node1Type) {
		this.node1Type = node1Type;
	}

	@Column(name = "PARTICIPANT2_ID")
	public String getParticipant2Id() {
		return participant2Id;
	}
	public void setParticipant2Id(String participant2Id) {
		this.participant2Id = participant2Id;
	}
	@Column(name = "NODE2_ID")
	public String getNode2Id() {
		return node2Id;
	}

	public void setNode2Id(String node2Id) {
		this.node2Id = node2Id;
	}

	@Column(name = "NODE2_NAME")
	public String getNode2Name() {
		return node2Name;
	}
	public void setNode2Name(String node2Name) {
		this.node2Name = node2Name;
	}
	@Column(name = "NODE2_TYPE")
	public String getNode2Type() {
		return node2Type;
	}
	public void setNode2Type(String node2Type) {
		this.node2Type = node2Type;
	}

	@Transient
	public InvNode getDestination() {
		if(getNode2Id()!=null) {
			InvNode invNode = new InvNode();
			invNode.setId(getNode2Id());
			invNode.setName(getNode2Name());
			invNode.setNodeType(PossibleNodeType.valueOfType(getNode2Type()));
			return invNode;
		}
		return null;
	}
	@Transient
	public void setDestination(InvNode invNode) {
		if(invNode!=null) {
			setNode2Id(invNode.getId());
			setNode2Name(invNode.getName());
			setNode2Type(invNode.getNodeType().name());
		}
	}
	@Transient
	public InvNode getSource() {
		if(getNode1Id()!=null) {
			InvNode invNode = new InvNode();
			invNode.setId(getNode1Id());
			invNode.setName(getNode1Name());
			invNode.setNodeType(PossibleNodeType.valueOfType(getNode1Type()));
			return invNode;
		}
		return null;
	}
	@Transient
	public void setSource(InvNode invNode) {
		if(invNode!=null) {
			setNode1Id(invNode.getId());
			setNode1Name(invNode.getName());
			setNode1Type(invNode.getNodeType().name());
		}
	}
	@Transient
	public Map<String, List<InvRanInterfacePort>> getPhysicalPorts() {
		return physicalPorts;
	}
	@Transient
	public void setPhysicalPorts(Map<String, List<InvRanInterfacePort>> physicalPorts) {
		this.physicalPorts=physicalPorts;
	}
	@Transient
	public Map<String, List<InvRanInterfacePort>> getVirtualPorts() {
		return virtualPorts;
	}
	@Transient
	public void setVirtualPorts(Map<String, List<InvRanInterfacePort>>  virtualPorts) {
		this.virtualPorts=virtualPorts;
	}
	@Transient
	public Map<String, List<PointCode>> getPointCodes() {
		return pointCodes;
	}
	@Transient
	public void setPointCodes(Map<String, List<PointCode>> pointCodes) {
		this.pointCodes = pointCodes;
	}
	@Transient
	public NetStatus getInvNetStatus() {
		if(getNetStatus()==null) return null;
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getStatusName());
		return netStatus;
	}
	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}
	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNetStatusName(netStatus.getName());
		}
	}
	@Column(name = "STATUS_NAME")
	public String getStatusName() {
		return netStatusName;
	}

	public void setStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}
	@Transient
	public Map<String,RanInterfaceParticipant> getParticipants() {
		return participants;
	}
	@Transient
	public void setParticipants(HashMap<String,RanInterfaceParticipant> participants) {
		this.participants = participants;
	}

}
