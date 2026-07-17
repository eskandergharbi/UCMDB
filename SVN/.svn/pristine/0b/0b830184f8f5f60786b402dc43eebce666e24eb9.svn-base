package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "OSPFNEXTHOP")
public class OspfNextHop extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String ospfId;
	private String versionId;
	private String networkIp;
	private Integer weight;

	/** Default Constructor */
	public OspfNextHop() {
		super();
	}

	/** Minimal Constructor */
	public OspfNextHop(String id) {
		super(id);
	}

	@Id
	@Column(name = "NextHopID")
	public String getId() {
		return super.getId();
	}

	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "OspfId")
	public String getOspfId() {
		return ospfId;
	}

	public void setOspfId(String ospfId) {
		this.ospfId = ospfId;
	}

	@Column(name = "VersionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NetworkIp")
	public String getNetworkIp() {
		return networkIp;
	}

	public void setNetworkIp(String networkIp) {
		this.networkIp = networkIp;
	}

	@Column(name = "Weight")
	public Integer getWeight() {
		return weight;
	}

	public void setWeight(Integer weight) {
		this.weight = weight;
	}

	@Transient
	public String getKey() {
		return networkIp + "_" + weight;
	}
}
