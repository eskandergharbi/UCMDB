package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol.RoutingProtocolEnum;

@Entity
public class BGPVpnInstanceRecord extends NepObject {

	private static final long serialVersionUID = 1L;
	private RoutingProtocolEnum routeProtocol;
	private String processId;
	private String med;
	private String routePolicy;
	private String vpnInstanceId;

	@Id
	@Column(name = "BGPVPNINSTANCERECORDID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public BGPVpnInstanceRecord() {

	}

	public BGPVpnInstanceRecord(String vpnInstanceId) {
		this.vpnInstanceId = vpnInstanceId;
	}

	@Column(name = "ROUTE_PROTOCOL")
	@Enumerated(EnumType.STRING)
	public RoutingProtocolEnum getRouteProtocol() {
		return routeProtocol;
	}

	@Column(name = "PROCESS_ID")
	public String getProcessId() {
		return processId;
	}

	@Column(name = "MED")
	public String getMed() {
		return med;
	}

	@Column(name = "ROUTE_POLICY")
	public String getRoutePolicy() {
		return routePolicy;
	}

	public void setRouteProtocol(RoutingProtocolEnum routeProtocol) {
		this.routeProtocol = routeProtocol;
	}

	public void setProcessId(String processId) {
		this.processId = processId;
	}

	public void setMed(String med) {
		this.med = med;
	}

	public void setRoutePolicy(String routePolicy) {
		this.routePolicy = routePolicy;
	}

	@Column(name = "VPN_INSTANCE_ID")
	public String getVpnInstanceId() {
		return vpnInstanceId;
	}

	public void setVpnInstanceId(String vpnInstanceId) {
		this.vpnInstanceId = vpnInstanceId;
	}

	@Transient
	public String getKey() {
		String key = "";
		if (routeProtocol != null)
			key += routeProtocol;
		if (processId != null)
			key += "_" + processId;
		if (med != null)
			key += "_" + med;
		if (routePolicy != null)
			key += "_" + routePolicy;
		return key;
	}
}
