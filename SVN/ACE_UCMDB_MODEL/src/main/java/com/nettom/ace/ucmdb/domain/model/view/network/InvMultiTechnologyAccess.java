package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "MULTITECHNOLOGYACCESS_VW")
public class InvMultiTechnologyAccess extends InvNode {
	
	private static final long serialVersionUID = 1L;
 	private String parentId;
	private String exchangeCode;
	

	@Id
	@Column(name = "MULTITECHNOLOGYACCESSID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	} 
	
	@Column(name= "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	@Column(name = "MULTITECHNOLOGYACCESSTYPEID")
	@XmlIDREF
	public String getTypeId() {
		return this.typeId;
	}
	
	public void setTypeId(String routerType) {
		this.typeId = routerType;
	}
	@Column(name = "Name", length = 100)
	@PropertyUI(displayName = "Multi Technology Access Name",order = 1)
	@Override
	public String getName() {
		return super.getName();
	}
	
	@Column(name = "ObjectID", length = 100)
	@PropertyUI(displayName = "Multi Technology Access Id",order = 0)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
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
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}
	
	@PropertyUI(displayName = "Site ID",order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	@Override
	public String getSiteObjectId() {
		return super.getSiteObjectId();
	}
	
	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
 		return super.getSiteId();
	}
	
	@PropertyUI(displayName = "Exchange Code", order = 3)
	@Column(name="EXC_Code")
	public String getExchangeCode(){
		return exchangeCode;
	}
	public void setExchangeCode(String exchangeCode) {
	    this.exchangeCode = exchangeCode;
    }
	
	@PropertyUI(displayName = "Multi Technology Access Type",order = 4)
	@Column(name = "TYPE_NAME", length = 100)
	@Override
	public String getTypeName() {
		return super.getTypeName();
	}
	
	
	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {
		
		return super.getInsertdate();
	}
	
	
	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}
	
	@Override
	@PropertyUI(displayName = "Status", order = 7)
	@Column(name = "NEPSTATUS_NAME")
	public String getNetStatusName() {
 		return super.getNetStatusName();
	}
	@Override
	public void setNetStatusName(String netStatusName) {
		super.setNetStatusName(netStatusName);
	}
	
	@Transient
	public InvMultiTechnologyAccess getNptView() {
		return this;
	}
	
	@Column(name = "TYPE_CATEGORY")
	@PropertyUI(displayName = "Type Category", order = 8)
	public String getTypeCategory() {
		return super.getTypeCategory();
	}

	public void setTypeCategory(String typeCategory) {
		super.setTypeCategory(typeCategory);
	}

	@Column(name = "ParentId")
	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}
	
	@Transient
	public String getNeExchange() {
		return getExchangeCode();
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.MultiTechnologyAccess;
	}
	
	@Column(name = "MANUFACTURER_NAME")
	@Override
	public String getManufacturerName() {
 		return super.getManufacturerName();
	}

	
}
