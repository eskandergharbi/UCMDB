package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "ROUTEMAPACCESSLIST")
public class RouteMapAccessList extends NepObject {

	private static final long serialVersionUID = 1L;

	private String routeMap;
	private String accessList;
	private String versionId;

	@Column(name = "id")
	@Id
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public RouteMapAccessList() {

	}

	public RouteMapAccessList(String routeMap, String accessList, String versionId) {
		super();
		this.routeMap = routeMap;
		this.accessList = accessList;
		this.versionId = versionId;
	}

	@Column(name = "routemapid", updatable = true, insertable = true)
	@XmlTransient
	public String getRouteMap() {
		return routeMap;
	}

	public void setRouteMap(String routeMap) {
		this.routeMap = routeMap;
	}

	@Column(name = "accesslistid")
	public String getAccessList() {
		return accessList;
	}

	public void setAccessList(String accessList) {
		this.accessList = accessList;
	}

	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
}
