package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.network.MDU;

@Entity
@Table(name = "MDU_VW")
public class InvMdu extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1236404350740434224L;
	private String parentId;
 	private String siteExcCode;
	private String exchangeCode;

	@Id
	@Column(name = "MDUID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Mdu ID", order = 0)
	@Override
	public String getObjectId() {
		return super.getObjectId();
	}

	@PropertyUI(displayName = "Mdu Name", order = 1)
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

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@PropertyUI(displayName = "Site Exchange Code", order = 3)
	@Column(name = "SITE_EXC_CODE")
	public String getSiteExcCode() {
		return siteExcCode;
	}

	public void setSiteExcCode(String siteExcCode) {
		this.siteExcCode = siteExcCode;
	}

	@PropertyUI(displayName = "Mdu Type", order = 4)
	@Column(name = "MDU_TYPE_NAME")
	public String getTypeName() {
		return super.getTypeName();
	}

	@Override
	public LocalDateTime getInsertdate() {
		return super.getInsertdate();
	}

	@Override
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@PropertyUI(displayName = "Status", order = 7)
	@Override
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}

	 

	@PropertyUI(displayName = "Exchange Code", order = 10)
	@Override
	@Column(name = "EXC_CODE")
	public String getExternalCode() {
		return super.getExternalCode();
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	@Transient
	public String getMduTypeId() {
		return getTypeId();
	}

	public void setMduTypeId(String mduTypeId) {
		setTypeId(mduTypeId);
	}

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	@Column(name = "EXC_CODE")
	public String getExchangeCode() {
		return exchangeCode;
	}

	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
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
	@Column(name = "MDUTYPEID", length = 100)
	public String getTypeId() {
		return typeId;
	}
	
	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}
	
	public InvMdu toInvMdu(MDU entity) {
		InvMdu invMdu = new InvMdu();
		invMdu.setId(entity.getId());
		invMdu.setObjectId(entity.getObjectId());
		invMdu.setName(entity.getName());
		invMdu.setSubNetStatus(entity.getSubNetStatus());
		invMdu.setNetStatus(entity.getNetStatus());
		invMdu.setNetStatusName(entity.getNetStatus());
		invMdu.setVersionId(entity.getVersionId());
		invMdu.setTypeId(entity.getType());
		invMdu.setExternalCode(entity.getExternalCode());
		invMdu.setSiteId(entity.getSite());
		invMdu.setExchangeCode(entity.getExchangeCode());
		invMdu.setParentId(entity.getParentId());
		return invMdu;
	}
}
