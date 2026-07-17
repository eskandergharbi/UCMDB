package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "UCMDB_PUBLIC_IP_PREFIX_VW")
public class InvIpPrefix extends Followed {
	/**
	 * 
	 */
	private static final long serialVersionUID = 499348021851666603L;
	private String ip;
	private String proposalPrefix;
	private String detailPrefix;
	private String useful;
	private String remark;
	private String freeSubnet;
	private LocalDateTime update;
	private String dialup;
	private String ipAddress;
	private String ipPrefix;

	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "IP", order = 0)
	@Column(name = "IP")
	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	@PropertyUI(displayName = "Proposal Prefix", order = 1)
	@Column(name = "PROPOSAL_PREFIX")
	public String getProposalPrefix() {
		return proposalPrefix;
	}

	public void setProposalPrefix(String proposalPrefix) {
		this.proposalPrefix = proposalPrefix;
	}

	@PropertyUI(displayName = "Detail Prefix", order = 2)
	@Column(name = "DETAIL_PREFIX")
	public String getDetailPrefix() {
		return detailPrefix;
	}

	public void setDetailPrefix(String detailPrefix) {
		this.detailPrefix = detailPrefix;
	}

	@PropertyUI(displayName = "Useful", order = 3)
	@Column(name = "USEFUL")
	public String getUseful() {
		return useful;
	}

	public void setUseful(String useful) {
		this.useful = useful;
	}

	@PropertyUI(displayName = "Remark", order = 4)
	@Column(name = "REMARK")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@PropertyUI(displayName = "Free Subnet", order = 5)
	@Column(name = "FREE_SUBNET")
	public String getFreeSubnet() {
		return freeSubnet;
	}

	public void setFreeSubnet(String freeSubnet) {
		this.freeSubnet = freeSubnet;
	}

	@Column(name = "UPDATE_DATE")
	public LocalDateTime getUpdate() {
		return update;
	}

	public void setUpdate(LocalDateTime update) {
		this.update = update;
	}

	@PropertyUI(displayName = "Dialup", order = 7)
	@Column(name = "DIALUP")
	public String getDialup() {
		return dialup;
	}

	public void setDialup(String dialup) {
		this.dialup = dialup;
	}

	@Column(name = "IPADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@Column(name = "IPPREFIX")
	public String getIpPrefix() {
		return ipPrefix;
	}

	public void setIpPrefix(String ipPrefix) {
		this.ipPrefix = ipPrefix;
	}

	
}
