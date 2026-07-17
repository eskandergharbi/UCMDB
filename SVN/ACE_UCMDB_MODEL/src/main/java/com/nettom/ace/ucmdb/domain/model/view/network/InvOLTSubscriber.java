package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "OLT_SUBSCRIBER_VW")
public class InvOLTSubscriber extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8622270127509743456L;
 	private String siteObjectId;
	private String realPortName;
	private String interfaceType;
	private String multitechnologyAccessTypeId;
	private String parentId;

	@Id
	@Override
	@Column(name = "multitechnologyaccessid")
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}
	
	@PropertyUI(displayName = "Olt Name", order = 0)
	@Override
	public String getObjectId() {
		// TODO Auto-generated method stub
		return super.getObjectId();
	}
	
	@PropertyUI(displayName = "Site ID", order = 1)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	
	
	@PropertyUI(displayName = "Port", order = 2)
	public String getRealPortName() {
		return realPortName;
	}

	public void setRealPortName(String realPortName) {
		this.realPortName = realPortName;
	}

	@PropertyUI(displayName = "Port Type", order = 3)
	public String getInterfaceType() {
		return interfaceType;
	}

	public void setInterfaceType(String interfaceType) {
		this.interfaceType = interfaceType;
	}

	public String getMultitechnologyAccessTypeId() {
		return multitechnologyAccessTypeId;
	}

	public void setMultitechnologyAccessTypeId(String multitechnologyAccessTypeId) {
		this.multitechnologyAccessTypeId = multitechnologyAccessTypeId;
	}

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
	
}
