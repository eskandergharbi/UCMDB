package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.TrackingArea;

@Entity
@Table(name = "UCMDB_TRACKINGAREA_VW")
public class InvTrackingArea extends Followed {

	private static final long serialVersionUID = 1L;

	protected String tacId;
	protected LocalDateTime insertdate;
	protected LocalDateTime changedate;
	protected String changedby;
	protected String insertedby;
	protected String name;
	protected String objectId;
	protected String versionId;
	protected PossibleNodeType nodeType;

	@Id
	@Column(name = "TACID")
	public String getId() {
		return this.tacId;
	}

	public void setId(String tacId) {
		this.tacId = tacId;
	}

	@Column(name = "NAME", length = 100)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	public void setChangedate(LocalDateTime changedate) {
		this.changedate = changedate;
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		return super.getInsertdate();
	}

	public void setInsertdate(LocalDateTime insertdate) {
		this.insertdate = insertdate;
	}

	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}

	public void setChangedby(String changedby) {
		this.changedby = changedby;
	}

	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	public void setInsertedby(String insertedby) {
		this.insertedby = insertedby;
	}

	@Transient
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.TAC;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	public InvTrackingArea(String tacId, String objectId, String name) {
		this.tacId = tacId;
		this.objectId = objectId;
		this.name = name;
		this.nodeType = PossibleNodeType.TAC;
	}

	public InvTrackingArea() {
	}

	public TrackingArea toTrackingArea() {
		TrackingArea trackingArea = new TrackingArea();
		trackingArea.setId(getId());
		trackingArea.setVersionId(getVersionId());
		trackingArea.setChangedate(getChangedate());
		trackingArea.setChangedby(getChangedby());
		trackingArea.setExternalCode(getExternalCode());
		trackingArea.setInsertBy(getInsertBy());
		trackingArea.setInsertdate(getInsertdate());
		trackingArea.setName(getName());
		trackingArea.setNetStatus(getNetStatus());
		trackingArea.setObjectId(getObjectId());
		trackingArea.setProvisionedDate(getProvisionedDate());
		trackingArea.setSubNetStatus(getSubNetStatus());
		return trackingArea;
	}
}
