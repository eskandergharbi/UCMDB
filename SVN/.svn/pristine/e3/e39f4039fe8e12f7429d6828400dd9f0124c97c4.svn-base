package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "CLOCK")
public class Clock extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String fromNodeId;
	private String toNodeId;
	private String trLinkId;
	private String versionId;

	/** default constructor */
	public Clock() {
	}

	/** minimal constructor */
	public Clock(String id) {
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "ClockID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "fromNodeId")
	public String getFromNodeId() {
		return fromNodeId;
	}

	public void setFromNodeId(String fromNodeId) {
		this.fromNodeId = fromNodeId;
	}

	@Column(name = "toNodeId")
	public String getToNodeId() {
		return toNodeId;
	}

	public void setToNodeId(String toNodeId) {
		this.toNodeId = toNodeId;
	}

	@Column(name = "trLinkId")
	public String getTrLinkId() {
		return trLinkId;
	}

	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}

	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

}
