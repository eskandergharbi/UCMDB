package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import org.springframework.data.annotation.Transient;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.CommandLineProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPPeer.PeerCommand;

@Entity
@Table(name = "VPLS_ATTRIBUTES_FAMILY")
public class VPLSAttributesFamily extends BGPFamily implements CommandLineProtocol {

	private static final long serialVersionUID = 1L;
	private String versionId;
	private String bgpId;

	private String clusterId;
	private Boolean policyVpnTarget;
	private Long extcommFilterNumber;
	private String extcommFilterName;
	private String commandLine;

	public VPLSAttributesFamily() {
		super();
	}

	public VPLSAttributesFamily(String id) {
		super();
		this.id = id;
	}

	@Column(name = "VPLS_ATTRIBUTES_FAMILY_ID")
	@Id
	public String getId() {
		return super.getId();
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "BGP_ID")
	public String getBgpId() {
		return bgpId;
	}

	public void setBgpId(String bgpId) {
		this.bgpId = bgpId;
	}

	@Column(name = "POLICY_VPN_TARGET")
	public Boolean isPolicyVpnTarget() {
		return policyVpnTarget;
	}

	public void setPolicyVpnTarget(Boolean policyVpnTarget) {
		this.policyVpnTarget = policyVpnTarget;
	}

	@Column(name = "EXTCOMM_FILTER_NUMBER")
	public Long getExtcommFilterNumber() {
		return extcommFilterNumber;
	}

	public void setExtcommFilterNumber(Long extcommFilterNumber) {
		this.extcommFilterNumber = extcommFilterNumber;
	}

	@Column(name = "EXTCOMM_FILTER_NAME")
	public String getExtcommFilterName() {
		return extcommFilterName;
	}

	public void setExtcommFilterName(String extcommFilterName) {
		this.extcommFilterName = extcommFilterName;
	}

	@Column(name = "CLUSTER_ID")
	public String getClusterId() {
		return clusterId;
	}

	public void setClusterId(String clusterId) {
		this.clusterId = clusterId;
	}

	@Column(name = "COMMAND_LINE")
	@Lob
	public String getCommandLine() {
		return commandLine;
	}

	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;
	}
	
	@Transient
	public static PeerCommand[] getAcceptablePeerCommand() {
		PeerCommand[] res = new PeerCommand[] { PeerCommand.ENABLE, PeerCommand.ALLOW_AS_LOOP, PeerCommand.NEXT_HOP_INVARIABLE, PeerCommand.GROUP, PeerCommand.REFLECT_CLIENT };
		return res;
	}
}