package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;

@Entity
@Table(name = "OPTICAL_SPLITTER_VW")
public class InvOpticalSplitter extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2420949668824955374L;
	private String excCode;
	private String parentType;
	private String code;
	private String zoneId;
	private String code2;
	private String newOpticalSplitter;
	private String exchangeCode;
	@Id
	@Override
	@Column(name = "ID")
	public String getId() {
		return super.getId();
	}

	@Override
	@PropertyUI(displayName = "Optical Splitter ID", order = 0)
	public String getObjectId() {
		return super.getObjectId();
	}

	@Override
	@PropertyUI(displayName = "Optical Splitter Name", order = 1)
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

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Transient
	public String getOsplitterTypeName() {
		return getTypeName();
	}

	@PropertyUI(displayName = "Parent Name", order = 4)
	public String getParentName() {
		return super.getParentNodeObjectId();
	}

	public void setParentName(String parentName) {
		setParentNodeObjectId(parentName);
	}

	@PropertyUI(displayName = "Parent Type", order = 5)
	public String getParentType() {
		return parentType;
	}

	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}

	@Override
	@PropertyUI(displayName = "Status", order = 6)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	@Override
	public LocalDateTime getInsertdate() {
		return super.getInsertdate();
	}

	@Override
	@PropertyUI(displayName = "Inserted By", order = 7)
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@PropertyUI(displayName = "Changed By", order = 8)
	public String getChangedby() {
		return super.getChangedby();
	}

	@PropertyUI(displayName = "Exchange", order = 9)
	@Column(name = "EXC_CODE")
	public String getExcCode() {
		return excCode;
	}

	@PropertyUI(displayName = "Code", order = 10)
	public String getCode() {
		return code;
	}

	@PropertyUI(displayName = "Code2", order = 11)
	public String getCode2() {
		return code2;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	public String getOsplitterTypeId() {
		return getTypeId();
	}

	public void setOsplitterTypeId(String osplitterTypeId) {
		setTypeId(osplitterTypeId);
	}

	public String getParentId() {
		return getParentNodeId();
	}

	public void setParentId(String parentId) {
		setParentNodeId(parentId);
	}

	public void setExcCode(String excCode) {
		this.excCode = excCode;
	}

	public void setParentType(String parentType) {
		this.parentType = parentType;
	}

	public void setCode(String code) {
		this.code = code;
	}

	@Column(name = "ZONE_ID")
	public String getZoneId() {
		return zoneId;
	}

	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}

	public void setCode2(String code2) {
		this.code2 = code2;
	}

	@Column(name = "NEW_OPTICAL_SPLITTER")
	public String getNewOpticalSplitter() {
		return newOpticalSplitter;
	}

	public void setNewOpticalSplitter(String newOpticalSplitter) {
		this.newOpticalSplitter = newOpticalSplitter;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	public void setOsplitterTypeName(String osplitterTypeName) {
		setTypeName(osplitterTypeName);
	}

	@PropertyUI(displayName = "Optical Splitter Type", order = 3)
	@Column(name = "OSPLITTER_TYPE_NAME")
	@Override
	public String getTypeName() {
		return typeName;
	}

	@Column(name = "OSPLITTER_TYPE_ID")
	@Override
	public String getTypeId() {
		return super.getTypeId();
	}

	@Column(name = "MANUFACTUER_NAME")
	@Override
	public String getManufacturerName() {
		return super.getManufacturerName();
	}

	@Column(name = "latitude", length = 100)
	public Double getSiteLat() {
		return this.siteLat;
	}

	@Column(name = "longitude", length = 100)
	public Double getSiteLong() {
		return this.siteLong;
	}

	@Transient
	public String getExchangeCode() {
		return getExcCode();
	}

	public void setExchangeCode(String exchangeCode) {
		setExcCode(exchangeCode);
	}
	
	public InvOpticalSplitter toInvOpticalSplitter(OpticalSplitter entity) {
		InvOpticalSplitter invOpticalSplitter = new InvOpticalSplitter();
		return invOpticalSplitter;
	}
}
