package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "UCMDB_POWER_BUDGETING_VW")
public class InvPowerBudgeting extends NepObject {

	private static final long serialVersionUID = 1L;

	private PossibleNodeType nodeType;
	private Float powerConsumption;
	private Float totalPower;
	private Float powerThreshold;
	private String name;
	private String objectId;
	private String versionId;

	public InvPowerBudgeting() {
	}

	public InvPowerBudgeting(String id) {
		this();
		this.id = id;
	}

	@Id
	@Column(name = "NODE_ID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "totalPower")
	public Float getTotalPower() {
		if (totalPower != null)
			return totalPower;
		return 0f;
	}

	public void setTotalPower(Float totalPower) {
		this.totalPower = totalPower;
	}

	@Column(name = "powerThreshold")
	public Float getPowerThreshold() {
		if (powerThreshold != null)
			return powerThreshold;
		return 0f;
	}

	public void setPowerThreshold(Float powerThreshold) {
		this.powerThreshold = powerThreshold;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NODE_TYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "totalpowerused")
	public Float getPowerConsumption() {
		if (powerConsumption != null)
			return powerConsumption;
		return 0f;
	}

	public void setPowerConsumption(Float powerConsumption) {
		this.powerConsumption = powerConsumption;
	}

	@Transient
	public Float getRemainingPower() {
		return getTotalPower() - getPowerConsumption();
	}

	@Transient
	public Float getPercentageUsed() {
		return (getPowerConsumption() * 100) - getTotalPower();
	}
}
