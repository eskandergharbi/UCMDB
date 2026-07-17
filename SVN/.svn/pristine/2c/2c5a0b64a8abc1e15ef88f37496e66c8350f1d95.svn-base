package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "UCMDB_DHCP_IP_VW")
public class InvDhcpIp extends Followed{
	/**
	 * 
	 */
	private static final long serialVersionUID = 499348021851666603L;
	private String ipAggBlock1;
	private String ipAggBlock2;
	private String subnets;
	private String serviceOrRegional;
	private String remark;
	private String ipAggAddress1;
	private String ipAggAddress2;
	private String ipAggPrefix1;
	private String ipAggPrefix2;
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Ip Aggregate Block 1", order = 0)
	@Column(name = "IP_AGGREGATE_BLOCK1")
	public String getIpAggBlock1() {
		return ipAggBlock1;
	}

	public void setIpAggBlock1(String ipAggBlock1) {
		this.ipAggBlock1 = ipAggBlock1;
	}

	@PropertyUI(displayName = "Ip Aggregate Block 2", order = 1)
	@Column(name = "IP_AGGREGATE_BLOCK2")
	public String getIpAggBlock2() {
		return ipAggBlock2;
	}

	public void setIpAggBlock2(String ipAggBlock2) {
		this.ipAggBlock2 = ipAggBlock2;
	}

	@PropertyUI(displayName = "Subnets", order = 2)
	@Column(name = "SUBNETS")
	public String getSubnets() {
		return subnets;
	}

	public void setSubnets(String subnets) {
		this.subnets = subnets;
	}

	@PropertyUI(displayName = "Service or Regional", order = 3)
	@Column(name = "SERVICE_OR_REGIONAL")
	public String getServiceOrRegional() {
		return serviceOrRegional;
	}

	public void setServiceOrRegional(String serviceOrRegional) {
		this.serviceOrRegional = serviceOrRegional;
	}

	@PropertyUI(displayName = "Remark", order = 4)
	@Column(name = "REMARK")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Column(name = "IPAGG1ADDRESS")
	public String getIpAggAddress1() {
		return ipAggAddress1;
	}

	public void setIpAggAddress1(String ipAggAddress1) {
		this.ipAggAddress1 = ipAggAddress1;
	}

	@Column(name = "IPAGG2ADDRESS")
	public String getIpAggAddress2() {
		return ipAggAddress2;
	}

	public void setIpAggAddress2(String ipAggAddress2) {
		this.ipAggAddress2 = ipAggAddress2;
	}

	@Column(name = "IPAGG1PREFIX")
	public String getIpAggPrefix1() {
		return ipAggPrefix1;
	}

	public void setIpAggPrefix1(String ipAggPrefix1) {
		this.ipAggPrefix1 = ipAggPrefix1;
	}

	@Column(name = "IPAGG2PREFIX")
	public String getIpAggPrefix2() {
		return ipAggPrefix2;
	}

	public void setIpAggPrefix2(String ipAggPrefix2) {
		this.ipAggPrefix2 = ipAggPrefix2;
	}
	
	
	
	
}
