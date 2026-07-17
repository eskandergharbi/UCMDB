package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "BGP_VPN_INSTANCE")
public class BGPVpnInstance extends NepObject {

	private static final long serialVersionUID = 1L;
	private String vpnName;
	private BgpPreference preference;
	private String preferenceValue;
	private Boolean defaultRoute;
	private String vpnFamilyId;

	@Column(name = "VPN_INSTANCE_ID")
	@Id
	public String getId() {
		return super.getId();
	}

	@Column(name = "VPN_NAME")
	public String getVpnName() {
		return vpnName;
	}

	@Column(name = "PREFERENCE")
	public BgpPreference getPreference() {
		return preference;
	}

	@Column(name = "PREFERENCEVALUE")
	public String getPreferenceValue() {
		return preferenceValue;
	}

	@Column(name = "DEFAULT_ROUTE")
	public Boolean getDefaultRoute() {
		return defaultRoute;
	}

	@Column(name = "VPN_FAMILY_ID")
	public String getVpnFamilyId() {
		return vpnFamilyId;
	}

	public void setVpnName(String vpnName) {
		this.vpnName = vpnName;
	}

	public void setPreference(BgpPreference preference) {
		this.preference = preference;
	}

	public void setPreferenceValue(String preferenceValue) {
		this.preferenceValue = preferenceValue;
	}

	public void setDefaultRoute(Boolean defaultRoute) {
		this.defaultRoute = defaultRoute;
	}

	public void setVpnFamilyId(String vpnFamilyId) {
		this.vpnFamilyId = vpnFamilyId;
	}

	public enum BgpPreference {
		external_internal_local, route_policy, none;

		public String toString() {
			switch (this) {
			case external_internal_local:
				return "External | Internal | Local";
			case route_policy:
				return "Route Policy";
			default:
				return "";
			}
		}
	}

	@Transient
	public String getKey() {
		return getVpnName() == null ? "" : getVpnName();
	}

	@Transient
	public String toString() {
		if (getVpnName() != null)
			return "ipv4-family vpn-instance " + getVpnName();
		return "";
	}
}
