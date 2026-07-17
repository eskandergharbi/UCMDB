package com.nettom.ace.ucmdb.domain.model.dto;

import java.time.LocalDateTime;

import com.nettom.ace.history.model.AssetChangeLog;
import com.nettom.ace.ucmdb.domain.model.view.AssetTrackingVw;

public class AssetTrackingDto {
	private String name;
	private String assetType;
	private String id;
	private String siteName;
	private String siteId;
	private String serialNumber;
	private String rfid;
	private String tag;
	private String actionType;
    private LocalDateTime changeDate;
    private String neStatus;
    
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAssetType() {
		return assetType;
	}

	public void setAssetType(String assetType) {
		this.assetType = assetType;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	public String getRfid() {
		return rfid;
	}

	public void setRfid(String rfid) {
		this.rfid = rfid;
	}

	public String getTag() {
		return tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}

	public String getActionType() {
		return actionType;
	}

	public void setActionType(String actionType) {
		this.actionType = actionType;
	}

 	public LocalDateTime getChangeDate() {
		return changeDate;
	}
	public void setChangeDate(LocalDateTime changeDate) {
		this.changeDate = changeDate;
	}
	public String getNeStatus() {
		return neStatus;
	}
	public void setNeStatus(String neStatus) {
		this.neStatus = neStatus;
	}
	
	public AssetTrackingDto() {
	}

	public AssetTrackingDto(String id, String name, String assetType, String siteName, String siteId,
			String serialNumber, String rfid, String tag, String actionType) {
		super();
		this.name = name;
		this.assetType = assetType;
		this.id = id;
		this.siteName = siteName;
		this.siteId = siteId;
		this.serialNumber = serialNumber;
		this.rfid = rfid;
		this.tag = tag;
		this.actionType = actionType;
	}
	public AssetTrackingDto(String id, String name, String assetType, String siteName, String siteId,
			String serialNumber, String rfid, String tag, String actionType,LocalDateTime changeDate,String status) {
		super();
		this.name = name;
		this.assetType = assetType;
		this.id = id;
		this.siteName = siteName;
		this.siteId = siteId;
		this.serialNumber = serialNumber;
		this.rfid = rfid;
		this.tag = tag;
		this.actionType = actionType;
		this.changeDate=changeDate;
		this.neStatus=status;
	}
	public AssetTrackingDto(AssetChangeLog assetChangeLog) {
		this.id = assetChangeLog.getElementid();
		this.name = assetChangeLog.getElementName();
		this.actionType = assetChangeLog.getActionid();
		this.assetType = assetChangeLog.getElementtype();
		this.serialNumber = assetChangeLog.getSerialNumber();
		this.rfid = assetChangeLog.getRfid();
		this.tag = assetChangeLog.getTag();
		this.siteId = assetChangeLog.getSiteId();
		this.siteName = assetChangeLog.getSiteName();

	}
	public AssetTrackingDto(AssetTrackingVw assetTracking) {
		this.id = assetTracking.getElementId();
		this.name = assetTracking.getElementName();
		this.actionType = assetTracking.getActionType();
		this.assetType = assetTracking.getElementType();
		this.serialNumber = assetTracking.getSerialNumber();
		this.rfid = assetTracking.getRfid();
		this.tag = assetTracking.getTag();
		this.siteId = assetTracking.getSiteId();
		this.siteName = assetTracking.getSiteName();
		this.changeDate=assetTracking.getChangeDate();
		 

	}

}
