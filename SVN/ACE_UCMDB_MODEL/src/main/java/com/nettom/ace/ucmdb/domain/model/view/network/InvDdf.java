package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
//represent GSM DDF model
@Entity
@Table(name = "DDF_VW")
public class InvDdf extends InvNode{

	/**
	 *
	 */
	private static final long serialVersionUID = 3439801029128107006L;

	@Id
	@Column(name = "DFDID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Ddf Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	@Override
	@PropertyUI(displayName = "DDF ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	@Override
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteId() {
 		return super.getSiteId();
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
	@PropertyUI(displayName = "Status",order = 5)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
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


}
