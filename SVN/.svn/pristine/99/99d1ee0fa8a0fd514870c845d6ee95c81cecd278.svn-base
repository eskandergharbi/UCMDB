package com.nettom.ace.ucmdb.domain.model.mpls.vpn;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "VPNCOMMAND")
public class VpnCommand extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String parentVpnId;
	private String parentRouterVpnId;
	private String versionId;
	private String command;
	private String attribute;

	/** Default Constructor */
	public VpnCommand() {
		super();
	}

	/** Minimal Constructor */
	public VpnCommand(String id) {
		super(id);
	}

	@Id
	@Column(name = "VpnCommandID")
	public String getId() {
		return id;
	}

	@Column(name = "ParentVpnId")
	public String getParentVpnId() {
		return parentVpnId;
	}

	public void setParentVpnId(String vpnId) {
		this.parentVpnId = vpnId;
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

	public VpnCommand copy() {
		VpnCommand copy = (VpnCommand) clone();
		return copy;
	}

}
