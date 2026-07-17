package com.nettom.ace.ucmdb.domain.model.view;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "UCMDB_ASSET_TRACKING_VW")
public class AssetTrackingVw extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String elementName;
	private String elementId;
	private String elementType;
	private String serialNumber;
	private String rfid;
	private String tag;
	private String siteId;
	private String siteName;
	private LocalDateTime changeDate;
	private String username;
	private String versionId;
	private String actionType;
 
	@Column(name = "CHANGEID")
	@Override
	@Id
	public String getId() {
		return super.getId();
	}
	@Column(name = "BUSINESSID")
	public String getElementId() {
		return elementId;
	}
	public void setElementId(String elementId) {
		this.elementId = elementId;
	}
	
	@Column(name = "ELEMENT_NAME")
	public String getElementName() {
		return elementName;
	}

	public void setElementName(String elementName) {
		this.elementName = elementName;
	}

	@Column(name = "ELEMENTTYPE")
	public String getElementType() {
		return elementType;
	}

	public void setElementType(String elementType) {
		this.elementType = elementType;
	}
	
	
    @Column(name = "SERIAL_NUMBER")
	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}
	 @Column(name = "RFID")
	public String getRfid() {
		return rfid;
	}

	public void setRfid(String rfid) {
		this.rfid = rfid;
	}
	 @Column(name = "TAG")
	public String getTag() {
		return tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}

	 @Column(name = "SITE_OBJECT_ID")
	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}
	 @Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Column(name = "CHANGETIME")
	public LocalDateTime getChangeDate() {
		return changeDate;
	}

	public void setChangeDate(LocalDateTime changeDate) {
		this.changeDate = changeDate;
	}

	 @Column(name = "USERNAME")
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "ACTION_TYPE")
	public String getActionType() {
		return actionType;
	}
	public void setActionType(String actionType) {
		this.actionType = actionType;
	}
	

}
