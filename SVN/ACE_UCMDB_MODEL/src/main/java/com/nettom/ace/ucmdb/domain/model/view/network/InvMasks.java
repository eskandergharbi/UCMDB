package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MaskType;
import com.nettom.ace.ucmdb.domain.model.dwdm.Mask;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;

@Entity
@Table(name = "MASKS_VW")
public class InvMasks extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = 450530155652182612L;
 	private String maskTypeId;
 	private String netStatusName;
	private String manufacturer;

	@Id
	@Override
	@Column(name = "maskid")
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@Override
	@PropertyUI(displayName = "Mask ID", order = 0)
	public String getObjectId() {
		// TODO Auto-generated method stub
		return super.getObjectId();
	}

	@Override
	@PropertyUI(displayName = "Mask Name", order = 1)
	public String getName() {
		// TODO Auto-generated method stub
		return super.getName();
	}

	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	@Override
	@PropertyUI(displayName = "Insert Date", order = 3)
	public LocalDateTime getInsertdate() {
		// TODO Auto-generated method stub
		return super.getInsertdate();
	}

	@Override
	@PropertyUI(displayName = "Update Date", order = 4)
	public LocalDateTime getChangedate() {
		// TODO Auto-generated method stub
		return super.getChangedate();
	}

	@PropertyUI(displayName = "MaskType", order = 5)
	@Column(name = "MASK_TYPE")
	public String getMaskType() {
		return typeName;
	}

	@PropertyUI(displayName = "Status", order = 6)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return netStatusName;
	}

	public String getMaskTypeId() {
		return maskTypeId;
	}

	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public void setMaskTypeId(String maskTypeId) {
		this.maskTypeId = maskTypeId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	public void setMaskType(String maskType) {
		this.typeName = maskType;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

//	@PropertyUI(displayName = "Vendor", order = 8)
//	public String getManufacturer() {
//		return manufacturer;
//	}
//
//	public void setManufacturer(String manufacturer) {
//		this.manufacturer = manufacturer;
//	}

	@Transient
	public InvSite getInvSite() {
		if (getSiteId() == null)
			return null;
		InvSite site = new InvSite();
		site.setId(getSiteId());
		site.setObjectId(getSiteObjectId());
		site.setName(getSiteName());
		return site;
	}

	public void setInvSite(InvSite site) {
		setSiteId(site.getId());
		setSiteName(site.getName());
		setSiteObjectId(site.getObjectId());
	}
	
	@Transient
	public MaskType getMaskTypeValue() {
		if (getMaskTypeId() == null)
			return null;
		MaskType maskType = new MaskType();
		maskType.setId(getMaskTypeId());
//		maskType.setObjectId(getMaskTypeObjectId());
		maskType.setName(getMaskType());
		return maskType;
	}

	public void setMaskTypeValue(MaskType maskType) {
		setMaskTypeId(maskType.getId());
		setMaskType(maskType.getName());
//		setObjectId(site.getObjectId());
	}

	public Mask toMask() {
		Mask mask = new Mask();
		mask.setId(getId());
		mask.setVersionId(getVersionId());
		mask.setChangedate(getChangedate());
		mask.setChangedby(getChangedby());
		mask.setExternalCode(getExternalCode());
		mask.setInsertBy(getInsertBy());
		mask.setInsertdate(getInsertdate());
		mask.setName(getName());
		mask.setNetStatus(getNetStatus());
		mask.setObjectId(getObjectId());
		mask.setOperator(getOperator());
		mask.setProvisionedDate(getProvisionedDate());
		mask.setSubNetStatus(getSubNetStatus());
		mask.setType(getTypeId());
		mask.setSite(getSiteId());
		return mask;
	}
}
