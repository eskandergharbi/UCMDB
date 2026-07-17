package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "CC_INFORMATION_VW")
public class InvCCInformation extends InvNepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = -829969399238719035L;
	private String versionId;
	private String cc1;
	private String cc2;
	private String tribDetailS1;
	private String tribDetailS2;
	private String nodeId;
	private String description;
	private String userComment;
	private String bpCc1;
	private String bpCc2;
	private Long transmissionMode;
	private String circuitTransMode;
	private String objectId;
	private String siteName;
	private String nodeType;
	private String latitude;
	private String longitude;
	private String netStatusName;
	private String changedBy;
	private String insertedBy;
	private LocalDateTime changeDate;
	private LocalDateTime insertDate;

	@Id
	@Column(name = "ccinformationid")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Object Id", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
	@PropertyUI(displayName = "CC1", order = 1)
	public String getCc1() {
		return cc1;
	}

	public void setCc1(String cc1) {
		this.cc1 = cc1;
	}

	@PropertyUI(displayName = "CC2", order = 2)
	public String getCc2() {
		return cc2;
	}

	public void setCc2(String cc2) {
		this.cc2 = cc2;
	}

	@PropertyUI(displayName = "Trib Detail S1", order = 3)
	public String getTribDetailS1() {
		return tribDetailS1;
	}

	public void setTribDetailS1(String tribDetailS1) {
		this.tribDetailS1 = tribDetailS1;
	}

	@PropertyUI(displayName = "Trib Detail S2", order = 4)
	public String getTribDetailS2() {
		return tribDetailS2;
	}

	public void setTribDetailS2(String tribDetailS2) {
		this.tribDetailS2 = tribDetailS2;
	}

	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@PropertyUI(displayName = "Description", order = 5)
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "User Comment", order = 6)
	public String getUserComment() {
		return userComment;
	}

	public void setUserComment(String userComment) {
		this.userComment = userComment;
	}

	@PropertyUI(displayName = "Bp Cc1", order = 7)
	public String getBpCc1() {
		return bpCc1;
	}

	public void setBpCc1(String bpCc1) {
		this.bpCc1 = bpCc1;
	}

	@PropertyUI(displayName = "Bp Cc2", order = 8)
	public String getBpCc2() {
		return bpCc2;
	}

	public void setBpCc2(String bpCc2) {
		this.bpCc2 = bpCc2;
	}

	@PropertyUI(displayName = "Transmission Mode", order = 9)
	public Long getTransmissionMode() {
		return transmissionMode;
	}

	public void setTransmissionMode(Long transmissionMode) {
		this.transmissionMode = transmissionMode;
	}

	@PropertyUI(displayName = "Cricuit Trans Mode", order = 10)
	public String getCircuitTransMode() {
		return circuitTransMode;
	}

	public void setCircuitTransMode(String circuitTransMode) {
		this.circuitTransMode = circuitTransMode;
	}

	@PropertyUI(displayName = "Site Name", order = 11)
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@PropertyUI(displayName = "Node Type", order = 12)
	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@PropertyUI(displayName = "Latitude", order = 13)
	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	@PropertyUI(displayName = "Longitude", order = 14)
	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	@PropertyUI(displayName = "Status", order = 15)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return netStatusName;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

	@PropertyUI(displayName = "Inserted By", order = 16)
	public String getInsertedBy() {
		return insertedBy;
	}

	public void setInsertedBy(String insertedBy) {
		this.insertedBy = insertedBy;
	}

	@PropertyUI(displayName = "Changed By", order = 17)
	public String getChangedBy() {
		return changedBy;
	}

	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}

	public LocalDateTime getInsertDate() {
		return insertDate;
	}

	public void setInsertDate(LocalDateTime insertDate) {
		this.insertDate = insertDate;
	}

	public LocalDateTime getChangeDate() {
		return changeDate;
	}

	public void setChangeDate(LocalDateTime changeDate) {
		this.changeDate = changeDate;
	}

}
