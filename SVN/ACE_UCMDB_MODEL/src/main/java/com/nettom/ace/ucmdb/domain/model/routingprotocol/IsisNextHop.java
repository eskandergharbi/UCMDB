package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "ISISNEXTHOP")
public class IsisNextHop extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String isisId;
	private String versionId;
	private String networkIp;
	private Integer weight;

	/** Default Constructor */
	public IsisNextHop() {
		super();
	}

	/** Minimal Constructor */
	public IsisNextHop(String id) {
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

	@Column(name = "IsisId")
	public String getIsisId() {
		return isisId;
	}

	public void setIsisId(String isisId) {
		this.isisId = isisId;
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
		String key = "";
		if (networkIp != null)
			key += networkIp;
		if (weight != null)
			key += "_" + weight;
		return key;
	}
}
