package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.network.XDSLSplitter;

@Entity
@Table(name = "XDSL_SPLITTER_VW")
public class InvXDSLSplitter extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5612209347950099849L;

	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "XDSL Splitter ID", order = 0)
	@Column(name = "OBJECTID")
	@Override
	public String getObjectId() {
		return super.getObjectId();
	}

	@PropertyUI(displayName = "XDSL Splitter Name", order = 1)
	@Column(name = "NAME")
	@Override
	public String getName() {
		return super.getName();
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}

	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	@Column(name = "SITE_NAME")
	@Override
	public String getSiteName() {
		return super.getSiteName();
	}

	@Override
	@PropertyUI(displayName = "XDSL Splitter Type", order = 3)
	@Column(name = "XDSL_SPLITTER_TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}

	@PropertyUI(displayName = "Insert Date", order = 4)
	@Column(name = "INSERTDATE")
	@Override
	public LocalDateTime getInsertdate() {
		return super.getInsertdate();
	}

	@PropertyUI(displayName = "Update Date", order = 5)
	@Column(name = "CHANGEDATE")
	@Override
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@PropertyUI(displayName = "Status", order = 6)
	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	@PropertyUI(displayName = "Provisioned Date", order = 7)
	@Column(name = "PROVISIONEDDATE")
	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "XDSL_TYPE_ID")
	@Override
	public String getTypeId() {
		return super.getTypeId();
	}

	@Column(name = "latitude", length = 100)
	public Double getSiteLat() {
		return this.siteLat;
	}

	@Column(name = "longitude", length = 100)
	public Double getSiteLong() {
		return this.siteLong;
	}
	
	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}
	
	public InvXDSLSplitter toInvXDSLSplitter(XDSLSplitter entity) {
		InvXDSLSplitter invXDSLSplitter = new InvXDSLSplitter();
		invXDSLSplitter.setName(entity.getName());
		invXDSLSplitter.setId(entity.getId());
		invXDSLSplitter.setSubNetStatus(entity.getSubNetStatus());
		invXDSLSplitter.setNetStatus(entity.getNetStatus());
		invXDSLSplitter.setNetStatusName(entity.getNetStatus());
		invXDSLSplitter.setVersionId(entity.getVersionId());
		invXDSLSplitter.setTypeId(entity.getType());
		invXDSLSplitter.setExternalCode(entity.getExternalCode());
		invXDSLSplitter.setSiteId(entity.getSite());
		invXDSLSplitter.setObjectId(entity.getObjectId());
		return invXDSLSplitter;
	}
}
