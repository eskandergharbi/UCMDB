package com.nettom.ace.ucmdb.domain.model.neighboring;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "NEIGHBORRECORD")
public class NeighborRecord extends NepObject {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String node;
	private String localPortCaption;
	private String localPortIP;
	private String farNode;
	private String farPortCaption;
	private String farPortIP;
	private String holdTime;
	private String description;
	private NeighboringStatus neighboringStatus;
	private String versionId;
	private String linkCost;

	public NeighborRecord() {
		super();
	}

	public NeighborRecord(String id) {
		super(id);
	}

	@Id
	@Column(name = "NeighborRecordId")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NodeId")
	public String getNode() {
		return node;
	}

	public void setNode(String node) {
		this.node = node;
	}

	@Column(name = "localPortCaption")
	public String getLocalPortCaption() {
		return localPortCaption;
	}

	public void setLocalPortCaption(String localPortCaption) {
		this.localPortCaption = localPortCaption;
	}

	@Column(name = "localPortIP")
	public String getLocalPortIP() {
		return localPortIP;
	}

	public void setLocalPortIP(String localPortIP) {
		this.localPortIP = localPortIP;
	}

	@Column(name = "farNodeId")
	public String getFarNode() {
		return farNode;
	}

	public void setFarNode(String farNode) {
		this.farNode = farNode;
	}

	@Column(name = "farPortCaption")
	public String getFarPortCaption() {
		return farPortCaption;
	}

	public void setFarPortCaption(String farPortCaption) {
		this.farPortCaption = farPortCaption;
	}

	@Column(name = "farPortIP")
	public String getFarPortIP() {
		return farPortIP;
	}

	public void setFarPortIP(String farPortIP) {
		this.farPortIP = farPortIP;
	}

	@Column(name = "holdTime")
	public String getHoldTime() {
		return holdTime;
	}

	public void setHoldTime(String holdTime) {
		this.holdTime = holdTime;
	}

	@Column(name = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Enumerated
	@Column(name = "neighboringStatus")
	public NeighboringStatus getNeighboringStatus() {
		return neighboringStatus;
	}

	public void setNeighboringStatus(NeighboringStatus neighboringStatus) {
		this.neighboringStatus = neighboringStatus;
	}

	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public enum NeighboringStatus {
		PLANNED(1), PLANNEDDEDUCED(2), VALID(3), NONE(-1);

		private int value;

		private NeighboringStatus(int value) {
			this.value = value;
		}

		// the identifierMethod
		public int toInt() {
			return value;
		}

		// the valueOfMethod
		public static NeighboringStatus fromInt(int value) {
			switch (value) {
			case 1:
				return PLANNED;
			case 2:
				return PLANNEDDEDUCED;
			case 3:
				return VALID;
			default:
				return NONE;
			}
		}

		public String toString() {
			switch (this) {
			case PLANNED:
				return "Planned";
			case PLANNEDDEDUCED:
				return "Planned-Deduced";
			case VALID:
				return "Valid";
			default:
				return "NONE";
			}
		}

		public static NeighboringStatus valueOfStatus(String atype) {
			for (NeighboringStatus type : NeighboringStatus.values()) {
				if (type.toString().compareTo(atype) == 0) {
					return type;
				}
			}
			return null;
		}

		public String getHash() {
			return this.toString().hashCode() + "";
		}
	}

	@Column(name = "LinkCost")
	public String getLinkCost() {
		return linkCost;
	}

	public void setLinkCost(String linkCost) {
		this.linkCost = linkCost;
	}

	@Transient
	public String getRealLocalPortIp() {
		if (localPortIP != null) {
			if (localPortIP.contains("/"))
				return localPortIP.split("/")[0];
			else
				return localPortIP;
		}
		return "";
	}

	@Transient
	public String getRealFarPortIp() {
		if (farPortIP != null) {
			if (farPortIP.contains("/"))
				return farPortIP.split("/")[0];
			else
				return farPortIP;
		}
		return "";
	}
 
}
