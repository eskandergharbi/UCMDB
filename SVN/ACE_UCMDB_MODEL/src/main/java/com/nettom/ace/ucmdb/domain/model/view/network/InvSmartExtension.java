package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.network.SmartExtension;

@Entity
@Table(name = "SMARTEXTENSION_VW")
public class InvSmartExtension extends InvNode{


	private static final long serialVersionUID = 4192646225849344176L;
	
 	private String smartExtensionTypeId;
	private String ipAddress;

	@Id
	@Column(name = "smartextensionid")
	@Override
	public String getId() {
		return super.getId();
	}

	@Override
	@PropertyUI(displayName = "Smart Extension ID", order = 0)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}
	
	@Override
	@PropertyUI(displayName = "Smart Extension Name", order = 1)
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}
	
	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}
	
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}
	
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	@Override
	@PropertyUI(displayName = "Smart Extension Type", order = 3)
	@Column(name = "TYPE_NAME")
	public String getTypeName() {
		return super.getTypeName();
	}
	
	@Override
	@PropertyUI(displayName = "Insert Date", order = 4)
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@PropertyUI(displayName = "Update Date", order = 5)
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
	@PropertyUI(displayName = "Provisioned Date",order = 7)
	public LocalDateTime getProvisionedDate() {
		// TODO Auto-generated method stub
		return super.getProvisionedDate();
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

	public String getSmartExtensionTypeId() {
		return smartExtensionTypeId;
	}

	public void setSmartExtensionTypeId(String smartExtensionTypeId) {
		this.smartExtensionTypeId = smartExtensionTypeId;
	}

	@Column(name = "IP_ADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	
	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}

	public SmartExtension toSmartExtension() {
		SmartExtension smartExtension = new SmartExtension();
		smartExtension.setId(getId());
		smartExtension.setVersionId(getVersionId());
		smartExtension.setChangedate(getChangedate());
		smartExtension.setChangedby(getChangedby());
		smartExtension.setExternalCode(getExternalCode());
		smartExtension.setInsertBy(getInsertBy());
		smartExtension.setInsertdate(getInsertdate());
		smartExtension.setName(getName());
		smartExtension.setNetStatus(getNetStatus());
		smartExtension.setObjectId(getObjectId());
		smartExtension.setOperator(getOperator());
		smartExtension.setProvisionedDate(getProvisionedDate());
		smartExtension.setSubNetStatus(getSubNetStatus());
		smartExtension.setType(getTypeId());
		smartExtension.setSite(getSiteId());
		return smartExtension;
	}
	
}
