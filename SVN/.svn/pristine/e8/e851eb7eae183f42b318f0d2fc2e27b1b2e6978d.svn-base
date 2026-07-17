package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "AUTO_DEDUCED_CONFIGURED_RING_VW")
public class InvAutoDeducedConfiguredRing extends InvNepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = -821748958052367869L;
	private String ringId;
	private String ringName;
	private String ringTechnology;
	private String namedCapacity;
	private String realCapacity;
	private String versionId;
	private String description;
	private LocalDateTime changeDate;
	private LocalDateTime insertDate;
	private String changedBy;
	private String insertedBy;
	private String netStatusName;
	

	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Ring ID", order = 0)
	@Column(name = "RINGID")
	public String getRingId() {
		return ringId;
	}


	public void setRingId(String ringId) {
		this.ringId = ringId;
	}

	@PropertyUI(displayName = "Ring Name", order = 1)
	@Column(name = "RINGNAME")
	public String getRingName() {
		return ringName;
	}


	public void setRingName(String ringName) {
		this.ringName = ringName;
	}

	@PropertyUI(displayName = "Ring Technology", order = 2)
	@Column(name = "RINGTECHNOLOGY")
	public String getRingTechnology() {
		return ringTechnology;
	}


	public void setRingTechnology(String ringTechnology) {
		this.ringTechnology = ringTechnology;
	}

	@PropertyUI(displayName = "Named Capacity", order = 3)
	@Column(name = "NAMEDCAPACITY")
	public String getNamedCapacity() {
		return namedCapacity;
	}


	public void setNamedCapacity(String namedCapacity) {
		this.namedCapacity = namedCapacity;
	}

	@PropertyUI(displayName = "Real Capacity", order = 4)
	@Column(name = "REALCAPACITY")
	public String getRealCapacity() {
		return realCapacity;
	}
	
	public void setRealCapacity(String realCapacity) {
		this.realCapacity = realCapacity;
	}

	@PropertyUI(displayName = "Description", order = 5)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertDate() {
		return insertDate;
	}
	
	
	public void setInsertedBy(String insertedBy) {
		this.insertedBy = insertedBy;
	}
	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangeDate() {
		return changeDate;
	}

	@PropertyUI(displayName = "Changed By", order = 9)
	@Column(name = "CHANGEDBY")
	public String getChangedBy() {
		return changedBy;
	}

	@PropertyUI(displayName = "Status", order = 10)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return netStatusName;
	}
	
	public void setChangeDate(LocalDateTime changeDate) {
		this.changeDate = changeDate;
	}

	public void setInsertDate(LocalDateTime insertDate) {
		this.insertDate = insertDate;
	}

	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}

	@PropertyUI(displayName = "Inserted By", order = 7)
	@Column(name = "INSERTEDBY")
	public String getInsertedBy() {
		return insertedBy;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
}
