package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.network.XDSLBox;

@Entity
@Table(name = "XDSL_BOX_VW")
public class InvXDSLBox extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3192623215900768137L;
	private String xdslBoxTypeId;
	private Boolean enablePw;
	
 	
	@Id
	@Column(name = "id")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@PropertyUI(displayName = "XDSL Box ID", order = 0)
	@Override
	public String getObjectId() {
		// TODO Auto-generated method stub
		return super.getObjectId();
	}
	@PropertyUI(displayName = "XDSL Box Name", order = 1)
	@Override
	public String getName() {
		// TODO Auto-generated method stub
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
	public String getSiteName() {
		return siteName;
	}
 
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	@PropertyUI(displayName = "XDSL Box Type", order = 3)
	@Column(name = "XDSL_BOX_TYPE_NAME")
	@Override
	public String getTypeName() {
		return super.getTypeName();
	}

	
	@PropertyUI(displayName = "Insert Date", order = 4)
	@Override
	public LocalDateTime getInsertdate() {
		// TODO Auto-generated method stub
		return super.getInsertdate();
	}
	
	@PropertyUI(displayName = "Update Date", order = 5)
	@Override
	public LocalDateTime getChangedate() {
		// TODO Auto-generated method stub
		return super.getChangedate();
	}
	
	@PropertyUI(displayName = "Status", order = 6)
	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}

	@PropertyUI(displayName = "Provisioned Date", order = 7)
	@Override
	public LocalDateTime getProvisionedDate() {
		// TODO Auto-generated method stub
		return super.getProvisionedDate();
	}
	@Column(name = "XDSLBOX_TYPE_ID")
	public String getXdslBoxTypeId() {
		return xdslBoxTypeId;
	}

	public void setXdslBoxTypeId(String xdslBoxTypeId) {
		this.xdslBoxTypeId = xdslBoxTypeId;
	}

	public Boolean getEnablePw() {
		return enablePw;
	}

	public void setEnablePw(Boolean enablePw) {
		this.enablePw = enablePw;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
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
	
	public InvXDSLBox toInvXDSLBox(XDSLBox entity) {
		InvXDSLBox invXDSLBox = new InvXDSLBox();
		invXDSLBox.setId(entity.getId());
		invXDSLBox.setName(entity.getName());
		invXDSLBox.setSubNetStatus(entity.getSubNetStatus());
		invXDSLBox.setNetStatus(entity.getNetStatus());
		invXDSLBox.setNetStatusName(entity.getNetStatus());
		invXDSLBox.setVersionId(entity.getVersionId());
		invXDSLBox.setTypeId(entity.getType());
		invXDSLBox.setExternalCode(entity.getExternalCode());
		invXDSLBox.setEnablePw(entity.getEnablePW());
		invXDSLBox.setSiteId(entity.getSite());
		invXDSLBox.setObjectId(entity.getObjectId());
		return invXDSLBox;
	}
}
