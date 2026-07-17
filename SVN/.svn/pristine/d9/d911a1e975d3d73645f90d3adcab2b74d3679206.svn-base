package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "DXX_VW")
public class InvDxx extends InvNode{


	private static final long serialVersionUID = -5988687356959176951L;
	@Id
	@Column(name = "DXXID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Dxx Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	@Override
	@PropertyUI(displayName = "DXX ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	@Override
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		// TODO Auto-generated method stub
		return super.getSiteId();
	}

	@Override
	@PropertyUI(displayName = "Dxx Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		// TODO Auto-generated method stub
		return super.getTypeName();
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
	@PropertyUI(displayName = "Status",order = 6)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}

	@Override
	@Column(name = "LATITUDE", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@Override
	@Column(name = "LONGITUDE", length = 100)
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

	@Override
	public String getVersionId() {
		return versionId;
	}

	@Override
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Override
	@Column(name="DXXTYPEID")
	public String getTypeId() {
		return super.getTypeId();
	}


	@Override
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name="SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return manufacturerName;
	}
	@Override
	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

}
