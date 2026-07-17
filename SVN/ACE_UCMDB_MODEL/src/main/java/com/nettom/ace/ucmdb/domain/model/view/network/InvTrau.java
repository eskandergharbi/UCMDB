package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "TRAU_VW")
public class InvTrau extends InvNode{

	private static final long serialVersionUID = -7437620421827089848L;
	private String reqNb16Kbps;
	private Float aterCsMarginThreShold;
	private Float amarginThreShold;
	private String elementNodeId;

	@Id
	@Column(name = "TRAUID")
	@Override
	public String getId() {
		return super.getId();
	}


	@Override
	@PropertyUI(displayName = "Object ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}


	@PropertyUI(displayName = "TRAU Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}


	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}


	@Override
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override
	@PropertyUI(displayName = "TRAU Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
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
		return super.getNetStatusName();
	}

	@Override
	@PropertyUI(displayName = "Provisioned Date", order = 7)
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}

	@Override
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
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

	public String getReqNb16Kbps() {
		return reqNb16Kbps;
	}


	public void setReqNb16Kbps(String reqNb16Kbps) {
		this.reqNb16Kbps = reqNb16Kbps;
	}


	@Override
	public String getVersionId() {
		return versionId;
	}


	@Override
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}


	public Float getAterCsMarginThreShold() {
		return aterCsMarginThreShold;
	}


	public void setAterCsMarginThreShold(Float aterCsMarginThreShold) {
		this.aterCsMarginThreShold = aterCsMarginThreShold;
	}


	public Float getAmarginThreShold() {
		return amarginThreShold;
	}


	public void setAmarginThreShold(Float amarginThreShold) {
		this.amarginThreShold = amarginThreShold;
	}


	public String getElementNodeId() {
		return elementNodeId;
	}


	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}


	@Override
	@Column(name="TRAUTYPEID")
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
