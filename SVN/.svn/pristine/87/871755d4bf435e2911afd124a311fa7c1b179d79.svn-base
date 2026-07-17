package com.nettom.ace.ucmdb.domain.model.dto;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol.RoutingProtocolEnum;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPVpnInstance.BgpPreference;

// this is a DTO class that joins BgpVpnInstance and BgpVpnInstanceRecord
// an instance can have multiple records so some dtos will have the first half the same for records of the same instance
public class BgpVpnDto {
	private String vpnId;
	private String vpnName;
	private BgpPreference preference;
	private String preferenceValue;
	private Boolean defaultRoute;
	private String vpnFamilyId;
	private String vpnRecordId;
	private RoutingProtocolEnum routeProtocol;
	private String processId;
	private String med;
	private String routePolicy;

	public BgpVpnDto() {
	}

	public BgpVpnDto(String vpnId, String vpnName, BgpPreference preference, String preferenceValue,
			Boolean defaultRoute, String vpnFamilyId, String vpnRecordId, RoutingProtocolEnum routeProtocol, String processId, String med,
			String routePolicy) {
		super();
		this.vpnId = vpnId;
		this.vpnName = vpnName;
		this.preference = preference;
		this.preferenceValue = preferenceValue;
		this.defaultRoute = defaultRoute;
		this.vpnRecordId = vpnRecordId;
		this.routeProtocol = routeProtocol;
		this.processId = processId;
		this.med = med;
		this.routePolicy = routePolicy;
	}

	public String getVpnId() {
		return vpnId;
	}

	public void setVpnId(String vpnId) {
		this.vpnId = vpnId;
	}

	public String getVpnName() {
		return vpnName;
	}

	public void setVpnName(String vpnName) {
		this.vpnName = vpnName;
	}

	public BgpPreference getPreference() {
		return preference;
	}

	public void setPreference(BgpPreference preference) {
		this.preference = preference;
	}

	public String getPreferenceValue() {
		return preferenceValue;
	}

	public void setPreferenceValue(String preferenceValue) {
		this.preferenceValue = preferenceValue;
	}

	public Boolean getDefaultRoute() {
		return defaultRoute;
	}

	public void setDefaultRoute(Boolean defaultRoute) {
		this.defaultRoute = defaultRoute;
	}
	
	public String getVpnFamilyId() {
		return vpnFamilyId;
	}

	public void setVpnFamilyId(String vpnFamilyId) {
		this.vpnFamilyId = vpnFamilyId;
	}

	public String getVpnRecordId() {
		return vpnRecordId;
	}

	public void setVpnRecordId(String vpnRecordId) {
		this.vpnRecordId = vpnRecordId;
	}

	public RoutingProtocolEnum getRouteProtocol() {
		return routeProtocol;
	}

	public void setRouteProtocol(RoutingProtocolEnum routeProtocol) {
		this.routeProtocol = routeProtocol;
	}

	public String getProcessId() {
		return processId;
	}

	public void setProcessId(String processId) {
		this.processId = processId;
	}

	public String getMed() {
		return med;
	}

	public void setMed(String med) {
		this.med = med;
	}

	public String getRoutePolicy() {
		return routePolicy;
	}

	public void setRoutePolicy(String routePolicy) {
		this.routePolicy = routePolicy;
	}
}
