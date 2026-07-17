package com.nettom.ace.ucmdb.domain.model.view.network.vpn.command;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "VPN_COMMAND_VIEW")
public class InvVpnCommand extends NepObject {

	private static final long serialVersionUID = 1L;
	
	private String parentRouterVpnId;
	private String versionId;
	private String command;
	private String attribute;
	private String parentVpnId;

	/** Default Constructor */
	public InvVpnCommand() {
		super();
	}

	/** Minimal Constructor */
	public InvVpnCommand(String id) {
		super();
	}

	@Id
	@Column(name = "VpnCommandID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "VersionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "Command")
	public String getCommand() {
		return command;
	}

	public void setCommand(String command) {
		this.command = command;
	}

	@Column(name = "Attribute")
	public String getAttribute() {
		return attribute;
	}

	public void setAttribute(String attribute) {
		this.attribute = attribute;
	}

	@Column(name = "PARENTROUTERVPNID")
	public String getParentRouterVpnId() {
		return parentRouterVpnId;
	}

	public void setParentRouterVpnId(String parentRouterVpnId) {
		this.parentRouterVpnId = parentRouterVpnId;
	}
	
	@Column(name = "ParentVpnId")
	public String getParentVpnId() {
		return parentVpnId;
	}

	public void setParentVpnId(String vpnId) {
		this.parentVpnId = vpnId;
	}

}
