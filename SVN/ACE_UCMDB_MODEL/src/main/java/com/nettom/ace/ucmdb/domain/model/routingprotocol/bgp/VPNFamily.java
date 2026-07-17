package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.CommandLineProtocol;

@Entity
@Table(name = "VPN_FAMILY")
public class VPNFamily extends BGPFamily implements CommandLineProtocol {

	private static final long serialVersionUID = 1L;

	private String versionId;
	private String bgpId;
	private String commandLine;

	public VPNFamily() {
		super();
	}

	public VPNFamily(String id, String bgpId, String versionId) {
		super();
		this.id = id;
		this.versionId = versionId;
		this.bgpId = bgpId;
	}

	public VPNFamily(String id) {
		super();
		this.id = id;
	}

	@Column(name = "VPN_FAMILY_ID")
	@Id
	public String getId() {
		return super.getId();
	}

	@Column(name = "versionId")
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

	@Column(name = "CommandLine")
	@Lob
	public String getCommandLine() {
		return commandLine;
	}

	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;
	}

}
