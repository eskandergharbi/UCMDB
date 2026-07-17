package com.nettom.ace.ucmdb.domain.model.routereflector;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "BGPROUTEREFLECTORRECORD")
public class BGPRouteReflectorRecord extends NepObject implements Serializable {

	private static final long serialVersionUID = -3655834264806329902L;

	private String reflectorId;
	private String clientRouterId;
	private String group;
	private String reflectorClusterId;
	private String peer;
	private String loopBack0;
	private String asNumber;
	private String connectInterface;
	private String description;
	private String reflectorLoopBackInterface;
	private String clientLoopBackInterface;
	private String versionId;

	public BGPRouteReflectorRecord() {
		super();
	}

	@Column(name = "RECORDID")
	@Id
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "REFLECTORID")
	public String getReflector() {
		return reflectorId;
	}

	public void setReflector(String reflector) {
		this.reflectorId = reflector;
	}

	@Column(name = "CLIENTROUTERID")
	public String getClientRouter() {
		return clientRouterId;
	}

	public void setClientRouter(String clientRouter) {
		this.clientRouterId = clientRouter;
	}

	@Column(name = "GROUPNAME")
	public String getGroup() {
		return group;
	}

	public void setGroup(String group) {
		this.group = group;
	}

	@Column(name = "REFLECTORCLUSTERID")
	public String getReflectorClusterId() {
		return reflectorClusterId;
	}

	public void setReflectorClusterId(String reflectorClusterId) {
		this.reflectorClusterId = reflectorClusterId;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "ASNUMBER")
	public String getAsNumber() {
		return asNumber;
	}

	public void setAsNumber(String asNumber) {
		this.asNumber = asNumber;
	}

	@Column(name = "CONNECTINTERFACE")
	public String getConnectInterface() {
		return connectInterface;
	}

	public void setConnectInterface(String connectInterface) {
		this.connectInterface = connectInterface;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "REFLECTORLOOPBACKINTERFACE")
	public String getReflectorLoopBackInterface() {
		return reflectorLoopBackInterface;
	}

	public void setReflectorLoopBackInterface(String reflectorLoopBackInterface) {
		this.reflectorLoopBackInterface = reflectorLoopBackInterface;
	}

	@Column(name = "CLIENTLOOPBACKINTERFACE")
	public String getClientLoopBackInterface() {
		return clientLoopBackInterface;
	}

	public void setClientLoopBackInterface(String clientLoopBackInterface) {
		this.clientLoopBackInterface = clientLoopBackInterface;
	}
}