package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus;

@Entity
@Table(name = "UCMDB_VRF_VW")
public class InvVrf extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String name;
	private String versionId;
	private String objectId;
	private PossibleNodeType neType; 
	private String rd;
	private String rtExport;
	private String rtImport;
	private String description;
	private String owner;
	private String ipAddress;
	private String zone;
	private String vlanId;
	private String Identifier;
	private String mask;
	private CloudTechnology technologie;
	private String assignedBy;
	private String InsertDate;
	private VrfStatus vrfStatus;
	private String vrfLevel;
	private String type;
	

	@Id
	@Column(name = "VPNID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "VRF", order = 0)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@PropertyUI(displayName = "Object ID", order = 4)
	@Column(name = "OBJECTID")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	@Enumerated(EnumType.STRING)
	@Column(name = "NE_TYPE")
	@PropertyUI(displayName = "Node Type", order = 5)
	public PossibleNodeType getNeType() {
		return neType;
	}

	public void setNeType(PossibleNodeType neType) {
		this.neType = neType;
	}
	
	@PropertyUI(displayName = "RD", order = 1)
	@Column(name = "RD")
	public String getRd() {
		return rd;
	}
	
	public void setRd(String rd) {
		this.rd = rd;
	}
	
	@PropertyUI(displayName = "RT Import", order = 2)
	@Column(name = "RTIMPORT")
	public String getRtImport() {
		return rtImport;
	}
	
	public void setRtImport(String rtImport) {
		this.rtImport = rtImport;
	}
	
	@PropertyUI(displayName = "RT Export", order = 3)
	@Column(name = "RTEXPORT")
	public String getRtExport() {
		return rtExport;
	}
	
	public void setRtExport(String rtExport) {
		this.rtExport = rtExport;
	}
	
	@PropertyUI(displayName = "Description", order = 15)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	@PropertyUI(displayName = "Owner", order = 11)
	@Column(name = "OWNER")
	public String getOwner() {
		return owner;
	}
	
	public void setOwner(String owner) {
		this.owner = owner;
	}
	
	@Column(name = "IP_ADDRESS")
	@PropertyUI(displayName = "IP Address", order = 7)
	public String getIpAddress() {
		return ipAddress;
	}
	
	public void setIpAddress(String IpAddress) {
		this.ipAddress = IpAddress;
	}
	
	@PropertyUI(displayName = "Zone", order = 13)
	@Column(name = "ZONE_NAME")
	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}
	
	@Column(name = "TECHNOLOGY")
	public CloudTechnology getTechnologie() {
		return technologie;
	}

	public void setTechnologie(CloudTechnology technologie) {
		this.technologie = technologie;
	}
	
	@Column(name = "INSERTDATE")
	@PropertyUI(displayName = "Date", order = 14)
	public String getInsertDate() {
		return InsertDate;
	}
	
	public void setInsertDate(String insertDate) {
		InsertDate = insertDate;
	}

	@Column(name = "ASSIGNEDBY")
	@PropertyUI(displayName = "Assigned By", order = 11)
	public String getAssignedBy() {
		return assignedBy;
	}

	public void setAssignedBy(String assignedBy) {
		this.assignedBy = assignedBy;
	}

	@Column(name = "VLANID")
	@PropertyUI(displayName = "S-VLAN", order = 9)
	public String getVlanId() {
		return vlanId;
	}

	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}

	@Column(name = "IDENTIFIER")
	public String getIdentifier() {
		return Identifier;
	}

	public void setIdentifier(String identifier) {
		Identifier = identifier;
	}

	@Column(name = "MASK")
	@PropertyUI(displayName = "Mask", order = 8)
	public String getMask() {
		return mask;
	}

	public void setMask(String mask) {
		this.mask = mask;
	}

	@Column(name = "VRFSTATUS")
	@Enumerated(EnumType.STRING)
	@PropertyUI(displayName = "VRF Status", order = 10)
	public VrfStatus getVrfStatus() {
		return vrfStatus;
	}

	public void setVrfStatus(VrfStatus vrfStatus) {
		this.vrfStatus = vrfStatus;
	}

	@PropertyUI(displayName = "VRF Level", order = 6)
	@Column(name = "VRF_LEVEL")
	public String getVrfLevel() {
		return vrfLevel;
	}

	public void setVrfLevel(String vrfLevel) {
		this.vrfLevel = vrfLevel;
	}

	@Column(name = "TYPE")
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
	
}
