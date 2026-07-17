package com.nettom.ace.ucmdb.domain.model.view.ipmpls;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.dto.LightSubInterface;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_SUBINTERFACE_VW")
public class InvSubInterface extends InvNepObject{

	/**
	 *
	 */
	private static final long serialVersionUID = 782736300088353363L;

	private Integer subInterfaceIndex;
	private String vlanId;
	private String objectId;
	private PossibleNodeType neType;
	private String typeName;
	private String interfaceName;
	private String ipAddress;
	private String mask;
	private String v6IpAddress;
	private Float prefix;
	private String linkLocal;
	private String cVlanId;
	private String encapsulationType;
	private String timeSlot;
	private String description;
	private String physicalAddress;
	private String adminStatus;
	private String nodeId;
	private String versionId;
	private String nodeInterfaceId;
	private String name;
	private String ipDataId;



	@Override
	@Id
	@Column(name = "subinterfaceid",nullable = false)
	public String getId() {
		return this.id;
	}


	@Override
	public void setId(String id) {
		super.setId(id);
	}
	@PropertyUI(displayName = "Object ID", order = 0)
	@Column(name = "NODE_OBJECTID")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@PropertyUI(displayName = "Node Type", order = 1)
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNeType() {
		return neType;
	}

	public void setNeType(PossibleNodeType neType) {
		this.neType = neType;
	}

	@PropertyUI(displayName = "Interface Name", order = 2)
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	@PropertyUI(displayName = "SubInterface Index", order = 3)
	public Integer getSubInterfaceIndex() {
		return subInterfaceIndex;
	}

	public void setSubInterfaceIndex(Integer subInterfaceIndex) {
		this.subInterfaceIndex = subInterfaceIndex;
	}

	@PropertyUI(displayName = "IP Address", order = 4)
	public String getIpAddress() {
		return ipAddress;
	}


	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@PropertyUI(displayName = "Subnet Mask", order = 5)
	public String getMask() {
		return mask;
	}


	public void setMask(String mask) {
		this.mask = mask;
	}

	@PropertyUI(displayName = "IP Address V6", order = 6)
	@Column(name = "V6_IPADDRESS")
	public String getV6IpAddress() {
		return v6IpAddress;
	}


	public void setV6IpAddress(String v6IpAddress) {
		this.v6IpAddress = v6IpAddress;
	}

	@PropertyUI(displayName = "Prefix", order = 7)
	public Float getPrefix() {
		return prefix;
	}


	public void setPrefix(Float prefix) {
		this.prefix = prefix;
	}

	@PropertyUI(displayName = "Link Local Address", order = 8)
	public String getLinkLocal() {
		return linkLocal;
	}


	public void setLinkLocal(String linkLocal) {
		this.linkLocal = linkLocal;
	}

	@PropertyUI(displayName = "S-VLAN", order = 9)
	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}

	@PropertyUI(displayName = "C-VLAN", order = 10)
	public String getcVlanId() {
		return cVlanId;
	}


	public void setcVlanId(String cVlanId) {
		this.cVlanId = cVlanId;
	}

	@PropertyUI(displayName = "Encapsulation Type", order = 11)
	@Column(name = "ENCAPSULATION_TYPE")
	public String getEncapsulationType() {
		return encapsulationType;
	}


	public void setEncapsulationType(String encapsulationType) {
		this.encapsulationType = encapsulationType;
	}

	@PropertyUI(displayName = "Time Slot", order = 12)
	public String getTimeSlot() {
		return timeSlot;
	}


	public void setTimeSlot(String timeSlot) {
		this.timeSlot = timeSlot;
	}

	@PropertyUI(displayName = "Description", order = 13)
	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "MAC", order = 14)
	public String getPhysicalAddress() {
		return physicalAddress;
	}


	public void setPhysicalAddress(String physicalAddress) {
		this.physicalAddress = physicalAddress;
	}

	@PropertyUI(displayName = "Admin Status", order = 15)
	public String getAdminStatus() {
		return adminStatus;
	}


	public void setAdminStatus(String adminStatus) {
		this.adminStatus = adminStatus;
	}


	@Column(name = "NODE_ID")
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

	@Column(name="NODEINTERFACEID")
	public String getNodeInterfaceId() {
		return nodeInterfaceId;
	}


	public void setNodeInterfaceId(String nodeInterfaceId) {
		this.nodeInterfaceId = nodeInterfaceId;
	}

	@Column(name="NAME")
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}

	@Column(name="IPDATAID")
	public String getIpDataId() {
		return ipDataId;
	}


	public void setIpDataId(String ipDataId) {
		this.ipDataId = ipDataId;
	}
	@Transient
	public LightSubInterface toLightSubInterface() {
		LightSubInterface lightSubNodeInterface = new LightSubInterface();
		lightSubNodeInterface.setId(getId());
		lightSubNodeInterface.setName(getName());
		lightSubNodeInterface.setNodeInterfaceId(getNodeInterfaceId());
		lightSubNodeInterface.setNodeId(getNodeId());
		lightSubNodeInterface.setVersionId(getVersionId());
		return lightSubNodeInterface;
	}


}
