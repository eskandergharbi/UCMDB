package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "ROUTEMAPIPPREFIX")
public class RouteMapIpPrefix extends NepObject {

	private static final long serialVersionUID = 1L;

	private String routeMap;
	private String ipPrefixList;
	private String versionId;

	@Column(name = "id")
	@Id
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public RouteMapIpPrefix() {

	}

	public RouteMapIpPrefix(String routeMap, String ipPrefixList, String versionId) {
		super();
		this.routeMap = routeMap;
		this.ipPrefixList = ipPrefixList;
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

	@Column(name = "ipprefixlistid")
	public String getIpPrefixList() {
		return ipPrefixList;
	}

	public void setIpPrefixList(String ipPrefixList) {
		this.ipPrefixList = ipPrefixList;
	}

	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
}
