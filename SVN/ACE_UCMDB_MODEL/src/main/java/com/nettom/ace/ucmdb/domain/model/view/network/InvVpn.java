package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.L2VpnType;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.SignalingProtocol;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnColor;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnCos;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnMode;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.cir.InvQosCir;
import com.nettom.ace.ucmdb.domain.model.view.network.vpn.command.InvVpnCommand;

@Entity
@Table(name = "UCMDB_VPN_VW")
public class InvVpn extends Followed {

	private static final long serialVersionUID = 1L;
	
	private String id;
	private String versionId;
	private CloudTechnology technology;
	private String rd;
	private String rtImport;
	private String rtExport;
	private String zone;
	private String name;
	private Integer range;
	private Integer defaultOffset;
	private Integer multiHomingPreference;
	private VpnMode vpnmode;
	private VpnCos vpncos;
	private VpnColor vpncolor;
	private String vpndomain;
	private Boolean applyLabel;
	private String commandLine;
	private VrfStatus vrfStatus;
	private String owner;
	private SignalingProtocol signalingProtocol;
	private String assignedBy;
	private String type;
	private String description;
	private List<InvVpnCommand> freeCommand;
	private List<InvQosCir> qosCirs;

	// global L2VPN attribtues
	private L2VpnType l2VpnType;

	// Kompella attributes
	private Integer ceId;

	// Martini attributes
	private Integer vsiId;
	private String peerIpAddress;
//	private String objectId;

	@Id
	@Column(name = "VPNID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "VPNNAME")
	@PropertyUI(displayName = "VPN Name", order = 0)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "TECHNOLOGY")
	@PropertyUI(displayName = "Technology", order = 6)
	public CloudTechnology getTechnology() {
		return technology;
	}

	public void setTechnology(CloudTechnology technology) {
		this.technology = technology;
	}

	@Column(name = "RD")
	@PropertyUI(displayName = "RD", order = 3)
	public String getRd() {
		return rd;
	}

	public void setRd(String rd) {
		this.rd = rd;
	}

	@Column(name = "RTIMPORT")
	@PropertyUI(displayName = "RT Import", order = 4)
	public String getRtImport() {
		return rtImport;
	}

	public void setRtImport(String rtImport) {
		this.rtImport = rtImport;
	}

	@Column(name = "RTEXPORT")
	@PropertyUI(displayName = "RT Export", order = 5)
	public String getRtExport() {
		return rtExport;
	}

	public void setRtExport(String rtExport) {
		this.rtExport = rtExport;
	}

	@Column(name = "ZONE")
	@PropertyUI(displayName = "Zone", order = 10)
	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}

	@Column(name = "L2VPNTYPE")
	@PropertyUI(displayName = "L2 VPN Type", order = 7)
	public L2VpnType getL2VpnType() {
		return l2VpnType;
	}

	public void setL2VpnType(L2VpnType l2VpnType) {
		this.l2VpnType = l2VpnType;
	}

	@Column(name = "CEID")
	@PropertyUI(displayName = "CE", order = 11)
	public Integer getCeId() {
		return ceId;
	}

	public void setCeId(Integer ceId) {
		this.ceId = ceId;
	}

	@Column(name = "VSIID")
	@PropertyUI(displayName = "VSI", order = 12)
	public Integer getVsiId() {
		return vsiId;
	}

	public void setVsiId(Integer vsiId) {
		this.vsiId = vsiId;
	}

	@Column(name = "PEER")
	@PropertyUI(displayName = "PEER", order = 13)
	public String getPeerIpAddress() {
		return peerIpAddress;
	}

	public void setPeerIpAddress(String peerIpAddress) {
		this.peerIpAddress = peerIpAddress;
	}

	@Column(name = "VPN_RANGE")
	public Integer getRange() {
		return range;
	}

	public void setRange(Integer range) {
		this.range = range;
	}

	@Column(name = "DEFAULTOFFSET")
	public Integer getDefaultOffset() {
		return defaultOffset;
	}

	public void setDefaultOffset(Integer defaultOffset) {
		this.defaultOffset = defaultOffset;
	}

	@Column(name = "MULTIHOMINGPREFERENCE")
	public Integer getMultiHomingPreference() {
		return multiHomingPreference;
	}

	public void setMultiHomingPreference(Integer multiHomingPreference) {
		this.multiHomingPreference = multiHomingPreference;
	}

	@Column(name = "VPNMODE")
	@Enumerated(EnumType.STRING)
	public VpnMode getVpnmode() {
		return vpnmode;
	}

	public void setVpnmode(VpnMode vpnmode) {
		this.vpnmode = vpnmode;
	}

	@Column(name = "VPNCOS")
	@Enumerated(EnumType.STRING)
	public VpnCos getVpncos() {
		return vpncos;
	}

	public void setVpncos(VpnCos vpncos) {
		this.vpncos = vpncos;
	}

	@Column(name = "VPNCOLOR")
	@Enumerated(EnumType.STRING)
	public VpnColor getVpncolor() {
		return vpncolor;
	}

	public void setVpncolor(VpnColor vpncolor) {
		this.vpncolor = vpncolor;
	}

	@Column(name = "VPNDOMAIN")
	public String getVpndomain() {
		return vpndomain;
	}

	public void setVpndomain(String vpndomain) {
		this.vpndomain = vpndomain;
	}

	@Column(name = "VRFSTATUS")
	@Enumerated(EnumType.STRING)
	public VrfStatus getVrfStatus() {
		return vrfStatus;
	}

	public void setVrfStatus(VrfStatus vrfStatus) {
		this.vrfStatus = vrfStatus;
	}

	@Column(name = "APPLYLABEL")
	public Boolean getApplyLabel() {
		return applyLabel;
	}

	public void setApplyLabel(Boolean applyLabel) {
		this.applyLabel = applyLabel;
	}

	@Column(name = "COMMANDLINE")
	public String getCommandLine() {
		return this.commandLine;
	}

	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;
	}

	@Column(name = "OWNER")
	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	@Column(name = "SIGNALINGPROTOCOL")
	public SignalingProtocol getSignalingProtocol() {
		return signalingProtocol;
	}

	public void setSignalingProtocol(SignalingProtocol signalingProtocol) {
		this.signalingProtocol = signalingProtocol;
	}

	@Column(name = "ASSIGNEDBY")
	public String getAssignedBy() {
		return assignedBy;
	}

	public void setAssignedBy(String assignedBy) {
		this.assignedBy = assignedBy;
	}

	@Column(name = "TYPE")
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Transient
	public List<InvVpnCommand> getFreeCommand() {
		return freeCommand;
	}

	@Transient
	public void setFreeCommand(List<InvVpnCommand> freeCommand) {
		this.freeCommand = freeCommand;
	}
	
	@Transient
	public List<InvQosCir> getQosCir() {
		return qosCirs;
	}

	@Transient
	public void setQosCir(List<InvQosCir> qosCirs) {
		this.qosCirs = qosCirs;
	}
	
	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}
	
	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}
	
	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		return super.getInsertdate();
	}
	
//	public String getObjectId() {
//		return objectId;
//	}
//	
//	public void setObjectId(String objectId) {
//		this.objectId = objectId;
//	}
	
	public Vpn toVPN() {
		Vpn vpn = new Vpn();
		vpn.setId(getId());
		vpn.setVersionId(versionId);
		vpn.setName(getName());
		if (getTechnology() == null)
			vpn.setTechnology(CloudTechnology.L3VPN);
		else
			vpn.setTechnology(getTechnology());
		vpn.setRtImport(getRtImport());
		vpn.setRtExport(getRtExport());
		vpn.setRd(getRd());
		vpn.setDescription(getDescription());
//		vpn.setType("type3");
		vpn.setOwner(getOwner());
//		vpnToSave.setAssignedBy(assigedBy);
//		vpnToSave.setInsertdate(date);
		vpn.setVpnmode(getVpnmode());
		vpn.setVpncolor(getVpncolor());
		vpn.setVpncos(getVpncos());
		vpn.setVpndomain(getVpndomain());
		vpn.setApplyLabel(getApplyLabel());
//		vpnToSave.setVpnCommands(entity.getVpnc);

		if (getPeerIpAddress() != null && !getPeerIpAddress().isEmpty())
			vpn.setPeerIpAddress(getPeerIpAddress());
		if (getVrfStatus() != null)
			vpn.setVrfStatus(getVrfStatus());

	 
		vpn.setZone(getZone());
		vpn.setSignalingProtocol(getSignalingProtocol());
		vpn.setCeId(getCeId());
		vpn.setRange(getRange());
		vpn.setDefaultOffset(getDefaultOffset());
		vpn.setMultiHomingPreference(getMultiHomingPreference());
		vpn.setVsiId(getVsiId());
		vpn.setPeerIpAddress(getPeerIpAddress());
		vpn.setL2VpnType(getL2VpnType());
//		vpn.setObjectId(getObjectId());
		vpn.setCommandLine(getCommandLine());
		vpn.setFreeCommand(getFreeCommand());
		vpn.setQosCir(getQosCir());
		vpn.setAssignedBy(getAssignedBy());
		return vpn;
	}
}
