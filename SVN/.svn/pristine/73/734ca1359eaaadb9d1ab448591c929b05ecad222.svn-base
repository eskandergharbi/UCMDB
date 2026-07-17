package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "ROUTEMAPCOMMAND")
public class RouteMapCommand extends Followed {

	private static final long serialVersionUID = 1L;

	private String routeMapId;
	private String versionId;
	private String command;
	private String attribute;

	/** Default Constructor */
	public RouteMapCommand() {
		super();
	}

	/** Minimal Constructor */
	public RouteMapCommand(String id) {
		super(id);
	}

	@Id
	@Column(name = "RouteMapCommandID")
	public String getId() {
		return super.getId();
	}

	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "RouteMapId")
	public String getRouteMapId() {
		return routeMapId;
	}

	public void setRouteMapId(String routeMapId) {
		this.routeMapId = routeMapId;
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
}
