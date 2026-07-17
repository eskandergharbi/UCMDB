package com.nettom.ace.ucmdb.domain.model.mpls.vpn;

import java.time.LocalDateTime;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.Instance;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.CommandLineProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.cir.InvQosCir;
import com.nettom.ace.ucmdb.domain.model.view.network.vpn.command.InvVpnCommand;

@Entity
@Table(name = "VPN")
public class Vpn extends Instance implements CommandLineProtocol, IElementWithAdditionalInfo {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public enum VrfStatus {
		Free, Reserved, UsedByNetwork;

		public String toString() {
			switch (this) {
			case Free:
				return "Free";
			case Reserved:
				return "Reserved";
			case UsedByNetwork:
				return "UsedByNetwork";
			default:
				break;
			}
			return super.toString();
		}
	}

	public enum L2VpnType {
		Kompella, Martini;
	}

	public enum SignalingProtocol {
		bgp, ldp;
	}

	public enum VpnMode {
		EMPTY(""), PIPE("pipe"), SHORTPIPE("short-pipe"), UNIFORM("uniform");

		private String value;

		private VpnMode(String value) {
			this.value = value;
		}

		public String toString() {
			return this.value; // This will return , # or +
		}
	}

	public enum VpnCos {
		empty(""), af1("af1"), f2("af2"), af3("af3"), af4("af4"), be("be"), cs7("cs7"), ef("ef");

		private String value;

		private VpnCos(String value) {
			this.value = value;
		}

		public String toString() {
			return this.value; // This will return , # or +
		}
	}

	public enum VpnColor {
		empty(""), green("green"), red("red"), yellow("yellow");

		private String value;

		private VpnColor(String value) {
			this.value = value;
		}

		public String toString() {
			return this.value; // This will return , # or +
		}
	}

	private String identifier;
	private CloudTechnology technology;
	private String rd;
	private String rtImport;
	private String rtExport;
	private String type;
	private String description;
	private VrfStatus vrfStatus;
	private String zone;
	private String owner;
	private String assignedBy;

	private VpnMode vpnmode;
	private VpnCos vpncos;
	private VpnColor vpncolor;
	private String vpndomain;
	private Boolean applyLabel;
	private String commandLine;

	// global L2VPN attribtues
	private L2VpnType l2VpnType;// = L2VpnType.Martini;
	private SignalingProtocol signalingProtocol;// = SignalingProtocol.bgp;

	// Kompella attributes
	private Integer ceId;
	private Integer range;
	private Integer defaultOffset;
	private Integer multiHomingPreference;
	private List<InvVpnCommand> freeCommand;
	private List<InvQosCir> qosCirs;

	// Martini attributes
	private Integer vsiId;
	private String peerIpAddress;
	private String dumpsScript;

	public static final Pattern vpnNamePattern = Pattern.compile(".*\\s/\\s(\\d)+:(\\d)+");

	/** default constructor */
	public Vpn() {
	}

	/** minimal constructor */
	public Vpn(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "vpnid", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "identifier", nullable = false)
	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}

	@Column(name = "technology", nullable = false)
	public CloudTechnology getTechnology() {
		return technology;
	}

	public void setTechnology(CloudTechnology technology) {
		this.technology = technology;
	}

	@Column(name = "versionid")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "rd")
	public String getRd() {
		return rd;
	}

	public void setRd(String rd) {
		this.rd = rd;
	}

	@Column(name = "rtimport")
	public String getRtImport() {
		return rtImport;
	}

	public void setRtImport(String rtImport) {
		this.rtImport = rtImport;
	}

	@Column(name = "rtexport")
	public String getRtExport() {
		return rtExport;
	}

	public void setRtExport(String rtExport) {
		this.rtExport = rtExport;
	}

	@Column(name = "type")
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Column(name = "VpnMode")
	@Enumerated(EnumType.STRING)
	public VpnMode getVpnmode() {
		return vpnmode;
	}

	public void setVpnmode(VpnMode vpnmode) {
		this.vpnmode = vpnmode;
	}

	@Column(name = "VpnCos")
	@Enumerated(EnumType.STRING)
	public VpnCos getVpncos() {
		return vpncos;
	}

	public void setVpncos(VpnCos vpncos) {
		this.vpncos = vpncos;
	}

	@Column(name = "VpnColor")
	@Enumerated(EnumType.STRING)
	public VpnColor getVpncolor() {
		return vpncolor;
	}

	public void setVpncolor(VpnColor vpncolor) {
		this.vpncolor = vpncolor;
	}

	@Column(name = "VpnDomain")
	public String getVpndomain() {
		return vpndomain;
	}

	public void setVpndomain(String vpndomain) {
		this.vpndomain = vpndomain;
	}

	@Column(name = "vrfstatus")
	@Enumerated(EnumType.STRING)
	public VrfStatus getVrfStatus() {
		return vrfStatus;
	}

	public void setVrfStatus(VrfStatus vrfStatus) {
		this.vrfStatus = vrfStatus;
	}

	@Column(name = "zone")
	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}

	@Column(name = "owner")
	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	@Column(name = "assignedBy")
	public String getAssignedBy() {
		return assignedBy;
	}

	public void setAssignedBy(String assignedBy) {
		this.assignedBy = assignedBy;
	}

	@Column(name = "ApplyLabel")
	public Boolean getApplyLabel() {
		return applyLabel;
	}

	public void setApplyLabel(Boolean applyLabel) {
		this.applyLabel = applyLabel;
	}

	@Override
	public String toString() {
		return getName();
	}

	@Column(name = "l2VpnType")
	public L2VpnType getL2VpnType() {
		return l2VpnType;
	}

	public void setL2VpnType(L2VpnType l2VpnType) {
		this.l2VpnType = l2VpnType;
	}

	@Column(name = "signalingProtocol")
	public SignalingProtocol getSignalingProtocol() {
		return signalingProtocol;
	}

	public void setSignalingProtocol(SignalingProtocol signalingProtocol) {
		this.signalingProtocol = signalingProtocol;
	}

	@Column(name = "ceId")
	public Integer getCeId() {
		return ceId;
	}

	public void setCeId(Integer ceId) {
		this.ceId = ceId;
	}

	@Column(name = "VPN_RANGE")
	public Integer getRange() {
		return range;
	}

	public void setRange(Integer range) {
		this.range = range;
	}

	@Column(name = "defaultOffset")
	public Integer getDefaultOffset() {
		return defaultOffset;
	}

	public void setDefaultOffset(Integer defaultOffset) {
		this.defaultOffset = defaultOffset;
	}

	@Column(name = "multiHomingPreference")
	public Integer getMultiHomingPreference() {
		return multiHomingPreference;
	}

	public void setMultiHomingPreference(Integer multiHomingPreference) {
		this.multiHomingPreference = multiHomingPreference;
	}

	@Column(name = "vsiId")
	public Integer getVsiId() {
		return vsiId;
	}

	public void setVsiId(Integer vsiId) {
		this.vsiId = vsiId;
	}

	@Column(name = "peerIpAddress")
	public String getPeerIpAddress() {
		return peerIpAddress;
	}

	public void setPeerIpAddress(String peerIpAddress) {
		this.peerIpAddress = peerIpAddress;
	}

	@Transient
	public boolean isL3Vpn() {
		return (technology == CloudTechnology.L3VPN);
	}

	@Transient
	public boolean isL2Vpn() {
		return (technology == CloudTechnology.L2VPLS || technology == CloudTechnology.L2VPWS);
	}

	@Transient
	public boolean isKompella() {
		return (isL2Vpn() && l2VpnType == L2VpnType.Kompella);
	}

	@Transient
	public boolean isMartini() {
		return (isL2Vpn() && l2VpnType == L2VpnType.Martini);
	}

	@Override
	@Column(name = "CommandLine")
	public String getCommandLine() {
		return this.commandLine;
	}

	@Override
	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;

	}

	@Column(name = "DUMPS_SCRIPT")
	@Lob
	public String getDumpsScript() {
		return dumpsScript;
	}

	public void setDumpsScript(String dumpsScript) {
		this.dumpsScript = dumpsScript;
	}

	@Deprecated
	public static String getVpnName(String vpnId) {
		if (vpnId != null) {
			Matcher nodeBNameMatcher = vpnNamePattern.matcher(vpnId);
//			if(vpnId.matches(".*\\s/\\s(\\d)+:(\\d)+"))
			if (nodeBNameMatcher.matches())
				return vpnId.substring(0, vpnId.indexOf(" / "));
		}
		return vpnId;
	}

	@Transient
	public String getVpnType() {
		return getType();
	}

	@Transient
	@Override
	public String getElementName() {
		return getName();
	}

	@Override
	@XmlTransient
	@Transient
	public String getElementId() {
		return getId();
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
}