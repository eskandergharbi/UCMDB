package com.nettom.ace.ucmdb.domain.model.ipManagement;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "DHCP_IP")
public class DhcpIp extends Followed {
	private static final long serialVersionUID = -3301675939157026144L;

	private String ipAggBlock1;
	private String ipAggBlock2;
	private String subnets;
	private String serviceOrRegional;
	private String remark;

	public DhcpIp() {
		super();
	}

	public DhcpIp(String id, String insertBy, LocalDateTime insertDate, String changedBy, LocalDateTime changeDate,
			String ipAggBlock1, String ipAggBlock2, String subnets, String serviceOrRegional, String remark) {
		super(id, insertBy, insertDate, changedBy, changeDate);
		this.ipAggBlock1 = ipAggBlock1;
		this.ipAggBlock2 = ipAggBlock2;
		this.subnets = subnets;
		this.serviceOrRegional = serviceOrRegional;
		this.remark = remark;
	}

	@Id
	public String getId() {
		return id;
	}

	@Column(name = "IP_AGGREGATE_BLOCK1")
	public String getIpAggBlock1() {
		return ipAggBlock1;
	}

	public void setIpAggBlock1(String ipAggBlock1) {
		this.ipAggBlock1 = ipAggBlock1;
	}

	@Column(name = "IP_AGGREGATE_BLOCK2")
	public String getIpAggBlock2() {
		return ipAggBlock2;
	}

	public void setIpAggBlock2(String ipAggBlock2) {
		this.ipAggBlock2 = ipAggBlock2;
	}

	@Column(name = "SUBNETS")
	public String getSubnets() {
		return subnets;
	}

	public void setSubnets(String subnets) {
		this.subnets = subnets;
	}

	@Column(name = "SERVICE_OR_REGIONAL")
	public String getServiceOrRegional() {
		return serviceOrRegional;
	}

	public void setServiceOrRegional(String serviceOrRegional) {
		this.serviceOrRegional = serviceOrRegional;
	}

	@Column(name = "REMARK")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

}
