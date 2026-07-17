package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "HUB_SITE_VW")
public class InvHubSite extends InvNode{ // extends InvNode should be removed

	/**
	 * 
	 */
	private static final long serialVersionUID = -2037245643960438108L;
	private String versionId;
	private String zoneName;
	private String warehouseName;
	private Boolean isHubSite;
	private String managedBy;
	private String priority;
	private LocalDateTime onAirDate;
	private String categoryName;
	private String exchangeCode;
	private String address;
	private String parentHubSiteId;
	
	@Id
	@Column(name = "siteid")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}
	
	@PropertyUI(displayName = "Site ID", order = 0)
	@Override
	public String getObjectId() {
		// TODO Auto-generated method stub
		return super.getObjectId();
	}

	@PropertyUI(displayName = "Site Name", order = 1)
	@Override
	public String getSiteName() {
		// TODO Auto-generated method stub
		return super.getSiteName();
	}
	
	@PropertyUI(displayName = "Longitude", order = 2)
	@Column(name = "longitude")
	@Override
	public Double getSiteLong() {
		// TODO Auto-generated method stub
		return super.getSiteLong();
	}
	
	@PropertyUI(displayName = "Latitude", order = 3)
	@Column(name = "latitude")
	@Override
	public Double getSiteLat() {
		// TODO Auto-generated method stub
		return super.getSiteLat();
	}

	@PropertyUI(displayName = "Address", order = 4)
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@PropertyUI(displayName = "City", order = 5)
	@Column(name = "ZONE_NAME")
	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}


	@PropertyUI(displayName = "Associated Warehouse ", order = 6)
	@Column(name = "WAREHOUSE_NAME")
	public String getWarehouseName() {
		return warehouseName;
	}

	public void setWarehouseName(String warehouseName) {
		this.warehouseName = warehouseName;
	}

	@PropertyUI(displayName = "Is Hub Site ", order = 7)
	public Boolean getIsHubSite() {
		return isHubSite;
	}

	public void setIsHubSite(Boolean isHubSite) {
		this.isHubSite = isHubSite;
	}
	
	@PropertyUI(displayName = "Parent Hub Site Id", order = 8)
	public String getParentHubSiteId() {
		return parentHubSiteId;
	}

	public void setParentHubSiteId(String parentHubSiteId) {
		this.parentHubSiteId = parentHubSiteId;
	}

	@PropertyUI(displayName = "Managed By", order = 9)
	public String getManagedBy() {
		return managedBy;
	}

	public void setManagedBy(String managedBy) {
		this.managedBy = managedBy;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}
	
	@Override
	public LocalDateTime getInsertdate() {
		// TODO Auto-generated method stub
		return super.getInsertdate();
	}
	
	@Override
	public LocalDateTime getChangedate() {
		// TODO Auto-generated method stub
		return super.getChangedate();
	}

	public LocalDateTime getOnAirDate() {
		return onAirDate;
	}

	public void setOnAirDate(LocalDateTime onAirDate) {
		this.onAirDate = onAirDate;
	}

	@Column(name = "CATEGORY_NAME")
	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	
	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}
	
	@Override
	public LocalDateTime getProvisionedDate() {
		// TODO Auto-generated method stub
		return super.getProvisionedDate();
	}

	@Column(name = "EXC_CODE")
	public String getExchangeCode() {
		return exchangeCode;
	}

	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
	}
	
	@Override
	public String getInsertBy() {
		// TODO Auto-generated method stub
		return super.getInsertBy();
	}
	
	@Override
	public String getChangedby() {
		// TODO Auto-generated method stub
		return super.getChangedby();
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	
}
