package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

public class BgpAggregateCommand extends NepObject {

	private static final long serialVersionUID = 1L;

	protected String ipAddress;
	protected Integer length;
	protected String mask;
	protected Boolean asSetPathAttribute;
	protected Boolean detailSuppressed;
	protected Boolean attributePolicy;
	protected String attributePolicyRouteMap;
	protected Boolean originPolicy;
	protected String originPolicyRouteMap;
	protected Boolean suppressPolicy;
	protected String suppressPolicyRouteMap;

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public void setLength(Integer length) {
		this.length = length;
	}

	public void setMask(String mask) {
		this.mask = mask;
	}

	public void setAsSetPathAttribute(Boolean asSetPathAttribute) {
		this.asSetPathAttribute = asSetPathAttribute;
	}

	public void setAttributePolicy(Boolean attributePolicy) {
		this.attributePolicy = attributePolicy;
	}

	public void setAttributePolicyRouteMap(String attributePolicyRouteMap) {
		this.attributePolicyRouteMap = attributePolicyRouteMap;
	}

	public void setDetailSuppressed(Boolean detailSuppressed) {
		this.detailSuppressed = detailSuppressed;
	}

	public void setOriginPolicy(Boolean originPolicy) {
		this.originPolicy = originPolicy;
	}

	public void setOriginPolicyRouteMap(String originPolicyRouteMap) {
		this.originPolicyRouteMap = originPolicyRouteMap;
	}

	public void setSuppressPolicy(Boolean suppressPolicy) {
		this.suppressPolicy = suppressPolicy;
	}

	public void setSuppressPolicyRouteMap(String suppressPolicyRouteMap) {
		this.suppressPolicyRouteMap = suppressPolicyRouteMap;
	}

	@Transient
	public String getKey() {
		String key = "";

		if (ipAddress != null)
			key += ipAddress;
		if (length != null)
			key += "_" + length;
		if (mask != null)
			key += "_" + mask;
		if (attributePolicyRouteMap != null)
			key += "_" + attributePolicyRouteMap;
		if (originPolicyRouteMap != null)
			key += originPolicyRouteMap;
		if (suppressPolicyRouteMap != null)
			key += suppressPolicyRouteMap;

		return key;
	}

}
