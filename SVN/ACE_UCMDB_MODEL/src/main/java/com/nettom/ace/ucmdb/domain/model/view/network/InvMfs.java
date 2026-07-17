package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Mfs;

@Entity
@Table(name = "MFS_VW")
public class InvMfs extends InvNode{

	private static final long serialVersionUID = -758010479941450672L;
 	
	@Id
	@Column(name = "mfsid")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "MFS ID", order = 0)
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}
	
	@PropertyUI(displayName = "MFS Name", order = 1)
	@Column(name = "Name", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}
	
	@Override
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteObjectId() {
 		return super.getSiteObjectId();
	}
	
	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
 		return super.getSiteId();
	}


	@Override
	@PropertyUI(displayName = "MFS Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}


	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@PropertyUI(displayName = "Site Name", order = 5)
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@PropertyUI(displayName = "Status", order = 8)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	@Column(name = "latitude", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	
	@Column(name = "longitude", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}

	
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}

	public Mfs toMfs() {
		Mfs mfs = new Mfs();
		mfs.setId(getId());
		mfs.setVersionId(getVersionId());
		mfs.setChangedate(getChangedate());
		mfs.setChangedby(getChangedby());
		mfs.setExternalCode(getExternalCode());
		mfs.setInsertBy(getInsertBy());
		mfs.setInsertdate(getInsertdate());
		mfs.setName(getName());
		mfs.setNetStatus(getNetStatus());
		mfs.setObjectId(getObjectId());
		mfs.setOperator(getOperator());
		mfs.setProvisionedDate(getProvisionedDate());
		mfs.setSubNetStatus(getSubNetStatus());
		mfs.setType(getTypeId());
		mfs.setSite(getSiteId());
		return mfs;
	}	
}
