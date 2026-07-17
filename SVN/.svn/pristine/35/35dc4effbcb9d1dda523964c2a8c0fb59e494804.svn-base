package com.nettom.ace.ucmdb.domain.model.mpls.vpn;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnColor;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnCos;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VpnMode;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.CommandLineProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.cir.InvQosCir;
import com.nettom.ace.ucmdb.domain.model.view.network.vpn.command.InvVpnCommand;

@Entity
@Table(name = "VPNROUTERINSTANCE")
public class VpnRouterInstance extends NepObject implements CommandLineProtocol {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String routerId;
	private String versionId;
	private String vpnId;
	private String commandLine;
	// L2-VPN Martini
	private String peerIpaddress;

	// L2-VPN Kompella

	private Integer ceId;
	private Integer multiHomingPreference;

	// L2-VPN Martini and Kompella

	private VpnMode vpnmode;
	private VpnCos vpncos;
	private VpnColor vpncolor;
	private String vpndomain;
	private Boolean applyLabel;

	private String rtImport;
	private String rtExport;
	private String rd;

	private String dumpsScript;
	private Set<InvVpnCommand> vpnCommands;
	private Set<InvQosCir> qosProfiles=new HashSet<InvQosCir>();

	/** Default Constructor */
	public VpnRouterInstance() {
		super();
	}

	/** Minimal Constructor */
	public VpnRouterInstance(String id) {
		super(id);
	}

	@Id
	@Column(name = "ROUTERVPNID")
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "ROUTERID")
	public String getRouterId() {
		return routerId;
	}

	public void setRouterId(String routerId) {
		this.routerId = routerId;
	}

	@Column(name = "VPNID")
	public String getVpnId() {
		return vpnId;
	}

	public void setVpnId(String vpnId) {
		this.vpnId = vpnId;
	}

	@Column(name = "PEERIPADDRESS")
	public String getPeerIpaddress() {
		return peerIpaddress;
	}

	public void setPeerIpaddress(String peerIpaddress) {
		this.peerIpaddress = peerIpaddress;
	}

	@Column(name = "CEID")
	public Integer getCeId() {
		return ceId;
	}

	public void setCeId(Integer ceId) {
		this.ceId = ceId;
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

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "APPLYLABEL")
	public Boolean getApplyLabel() {
		return applyLabel;
	}

	public void setApplyLabel(Boolean applyLabel) {
		this.applyLabel = applyLabel;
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

	@Column(name = "rd")
	public String getRd() {
		return rd;
	}

	public void setRd(String rd) {
		this.rd = rd;
	}

	@Column(name = "DUMPS_SCRIPT")
	@Lob
	public String getDumpsScript() {
		return dumpsScript;
	}

	public void setDumpsScript(String dumpsScript) {
		this.dumpsScript = dumpsScript;
	}

	@Transient
	public Set<InvVpnCommand> getVpnCommands() {
		return vpnCommands;
	}
	
	@Transient
	public void setVpnCommands(Set<InvVpnCommand> vpnCommands) {
		this.vpnCommands = vpnCommands;
	}
	
	@Transient
	public Set<InvQosCir> getQosProfiles() {
		return qosProfiles;
	}

	@Transient
	public void setQosProfiles(Set<InvQosCir> qosProfiles) {
		this.qosProfiles = qosProfiles;
	}
}
