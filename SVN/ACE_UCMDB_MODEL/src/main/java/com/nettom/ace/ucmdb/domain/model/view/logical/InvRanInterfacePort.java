package com.nettom.ace.ucmdb.domain.model.view.logical;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.model.common.PersistentEntity;
@Entity
@Table(name = "RAN_INTERFACE_PORT_VW")
public class InvRanInterfacePort  implements PersistentEntity<String>{

	private String id;
	private String name;//equiv interfaceName in InvLogicalInterface
	private String ip;
	private String subnet;
	private Integer vlan;
	private String gateway;
	private String participantId;
	private Integer subInterfaceIndex;
	private String additionalInfo;
	private String dtype;//virtual or physical
	private String portKey; //equiv nodeIndex in InvNodeInterface and equiv Id in InvLogicalInterface
	@Id
	@Column(name = "INTERFACE_PORT_ID")
	@Override
	public String getId() {
		return id;
	}

	@Column(name = "PORT_NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "IP")
	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	@Column(name = "SUBNET")
	public String getSubnet() {
		return subnet;
	}

	public void setSubnet(String subnet) {
		this.subnet = subnet;
	}

	@Column(name = "VLAN")
	public Integer getVlan() {
		return vlan;
	}

	public void setVlan(Integer vlan) {
		this.vlan = vlan;
	}

	@Column(name = "NEXTHOPIP")
	public String getGateway() {
		return gateway;
	}
	public void setGateway(String gateway) {
		this.gateway = gateway;
	}
	@Transient
	public Boolean getVirtual() {
		return getDtype()!=null && !getDtype().equals("Physical");
	}



	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "PARTICIPANT_ID")
	public String getParticipantId() {
		return participantId;
	}
	public void setParticipantId(String participantId) {
		this.participantId = participantId;
	}
	@Column(name = "SUBINTERFACEINDEX")
	public Integer getSubInterfaceIndex() {
		return subInterfaceIndex;
	}
	public void setSubInterfaceIndex(Integer subinterfaceIndex) {
		this.subInterfaceIndex = subinterfaceIndex;
	}

	@Column(name = "ADDITIONALINFO")
	public String getAdditionalInfo() {
		return additionalInfo;
	}

	public void setAdditionalInfo(String additionalInfo) {
		this.additionalInfo = additionalInfo;
	}
	@Column(name = "DTYPE")
	public String getDtype() {
		return dtype;
	}
	public void setDtype(String dtype) {
		this.dtype = dtype;
	}
	@Column(name = "PORT_KEY")
	public String getPortKey() {
		return portKey;
	}

	public void setPortKey(String portKey) {
		this.portKey = portKey;
	}
	@Transient
	public boolean isVirtual() {
		return dtype != null && dtype.equals("Virtual");
	}
	@Override
	public String toString() {
		return getPortKey() + (getSubInterfaceIndex() == null ? "" : "_" + getSubInterfaceIndex());
	}

}
