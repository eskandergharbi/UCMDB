package com.nettom.ace.ucmdb.domain.model.ipManagement;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "PUBLIC_IP_PREFIX")
public class PublicIpPrefix extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2377788966347991830L;

	private String ip;
	private String proposalPrefix;
	private String detailPrefix;
	private String useful;
	private String remark;
	private String freeSubnet;
	private LocalDateTime update;
	private String dialUp;

	public PublicIpPrefix() {
		super();
	}

	public PublicIpPrefix(String id, String insertBy, LocalDateTime insertdate, String changedby,
			LocalDateTime changedate, String ip, String proposalPrefix, String detailPrefix, String useful,
			String remark, String freeSubnet, LocalDateTime update, String dialUp) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.ip = ip;
		this.proposalPrefix = proposalPrefix;
		this.detailPrefix = detailPrefix;
		this.useful = useful;
		this.remark = remark;
		this.freeSubnet = freeSubnet;
		this.update = update;
		this.dialUp = dialUp;
	}

	@Id
	public String getId() {
		return id;
	}

	@Column(name = "IP")
	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	@Column(name = "PROPOSAL_PREFIX")
	public String getProposalPrefix() {
		return proposalPrefix;
	}

	public void setProposalPrefix(String proposalPrefix) {
		this.proposalPrefix = proposalPrefix;
	}

	@Column(name = "DETAIL_PREFIX")
	public String getDetailPrefix() {
		return detailPrefix;
	}

	public void setDetailPrefix(String detailPrefix) {
		this.detailPrefix = detailPrefix;
	}

	@Column(name = "USEFUL")
	public String getUseful() {
		return useful;
	}

	public void setUseful(String useful) {
		this.useful = useful;
	}

	@Column(name = "REMARK")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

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

	@Column(name = "DIALUP")
	public String getDialUp() {
		return dialUp;
	}

	public void setDialUp(String dialUp) {
		this.dialUp = dialUp;
	}

}