package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class VpnAggregateCommand extends BgpAggregateCommand {
	
	private static final long serialVersionUID = 1L;
	
	private String vpnInstanceId;
	
	public VpnAggregateCommand(){
		
	}
	
	public VpnAggregateCommand(String vpnInstanceId){
		this.vpnInstanceId=vpnInstanceId;
	}
	
	@Id
	@Column(name="vpnAggregateCommandId")
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name="ipAddress")
	public String getIpAddress() {
		return ipAddress;
	}
	
	@Column(name="length")
	public Integer getLength() {
		return length;
	}
	
	@Column(name="mask")
	public String getMask() {
		return mask;
	}
	
	@Column(name="asSetPathAttribute")
	public Boolean getAsSetPathAttribute() {
		return asSetPathAttribute;
	}
	
	@Column(name="attributePolicy")
	public Boolean getAttributePolicy() {
		return attributePolicy;
	}
	
	@Column(name="attributePolicyRouteMap")
	public String getAttributePolicyRouteMap() {
		return attributePolicyRouteMap;
	}
	
	@Column(name="detailSuppressed")
	public Boolean getDetailSuppressed() {
		return detailSuppressed;
	}
	
	@Column(name="originPolicy")
	public Boolean getOriginPolicy() {
		return originPolicy;
	}
	
	@Column(name="originPolicyRouteMap")
	public String getOriginPolicyRouteMap() {
		return originPolicyRouteMap;
	}
	
	@Column(name="suppressPolicy")
	public Boolean getSuppressPolicy() {
		return suppressPolicy;
	}
	
	@Column(name="suppressPolicyRouteMap")
	public String getSuppressPolicyRouteMap() {
		return suppressPolicyRouteMap;
	}
	
	@Column(name="VPN_INSTANCE_ID", insertable = false, updatable = false)
	public String getVpnInstanceId() {
	    return vpnInstanceId;
    }

	public void setVpnInstanceId(String vpnInstanceId) {
	    this.vpnInstanceId = vpnInstanceId;
    }
}
