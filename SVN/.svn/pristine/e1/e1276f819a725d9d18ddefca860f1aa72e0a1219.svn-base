package com.nettom.ace.ucmdb.domain.model.network;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "SITE_WAREHOUSE_ASSOCIATION")
public class SiteWarehouseAssociation extends Followed implements Serializable {

	private static final long serialVersionUID = -3926089055906899527L;

	private String siteObjectId;
	private String siteName;
	private String warehouseObjectId;
	private String warehouseName;
	private String versionId;
	private String versionName;
	
	public SiteWarehouseAssociation() {
		
	}	

	public SiteWarehouseAssociation(String siteObjectId, String siteName, String warehouseObjectId, String warehouseName, String versionId,
			String versionName) {
		this.siteObjectId = siteObjectId;
		this.siteName = siteName;
		this.warehouseObjectId = warehouseObjectId;
		this.warehouseName = warehouseName;
		this.versionId = versionId;
		this.versionName = versionName;
	}

	public SiteWarehouseAssociation(String id,String siteObjectId, String siteName, String warehouseObjectId, String warehouseName, String versionId,
			String versionName) {
		this.id=id;
		this.siteObjectId = siteObjectId;
		this.siteName = siteName;
		this.warehouseObjectId = warehouseObjectId;
		this.warehouseName = warehouseName;
		this.versionId = versionId;
		this.versionName = versionName;
	}


	@Id
	@Column(name = "ID")
	public String getId() {
		return this.id;
	}

	@Column(name = "SITE_OBJECT_ID")
	public String getSiteObjectId() {
		return siteObjectId;
	}
	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}
	
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}	

	@Column(name = "WAREHOUSE_OBJECT_ID")
	public String getWarehouseObjectId() {
		return warehouseObjectId;
	}
	public void setWarehouseObjectId(String warehouseObjectId) {
		this.warehouseObjectId = warehouseObjectId;
	}	

	@Column(name = "WAREHOUSE_NAME")
	public String getWarehouseName() {
		return warehouseName;
	}
	public void setWarehouseName(String warehouseName) {
		this.warehouseName = warehouseName;
	}	

	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "VERSION_NAME")
	public String getVersionName() {
		return versionName;
	}
	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}	
}