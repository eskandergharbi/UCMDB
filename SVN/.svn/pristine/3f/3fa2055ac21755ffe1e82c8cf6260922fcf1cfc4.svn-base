package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.CapacityPlanningElement;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */

@Entity
@Table(name = "WDM")
public class Wdm extends CrossConnection<Wdm> implements CapacityPlanningElement{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
 	
	private Boolean routingTableAbility = false;
	private Boolean staticRoutingAbility = false;
	private Boolean ospfRoutingAbility = false;
	private Boolean isisRoutingAbility = false;
	private Boolean isAutoCreated = false;

	private CapacityPlanningInfo capacityPlanningInfo = new CapacityPlanningInfo();
	
 	
	// Constructors
	/** default constructor */
	public Wdm() {
		setNeType(PossibleNodeType.WDM);
	 
	}
	
	/** minimal constructor */
	public Wdm(String id) {
		this();
		this.id = id;
	}
	
//	public Wdm(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}

	
	// Property accessors
	@Id
	@Column(name = "WdmID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "WdmTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}
	
	public void setType(String admType) {
		this.instanceType = admType;
	}
	
	@Column(name = "SiteID")
	@XmlIDREF
	public String getSite() {
		return this.site;
	}
	
	public void setSite(String site) {
		this.site = site;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
 
	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}
	
	@Column(name="routingTableAbility")
	public Boolean getRoutingTableAbility() {
		if(routingTableAbility == null)
			return false;
    	return routingTableAbility;
    }

	public void setRoutingTableAbility(Boolean routingTableAbility) {
    	this.routingTableAbility = routingTableAbility;
    }

	@Column(name="staticRoutingAbility")
	public Boolean getStaticRoutingAbility() {
		if(staticRoutingAbility == null)
			return false;
    	return staticRoutingAbility;
    }

	public void setStaticRoutingAbility(Boolean staticRoutingAbility) {
    	this.staticRoutingAbility = staticRoutingAbility;
    }

	@Column(name="ospfRoutingAbility")
	public Boolean getOspfRoutingAbility() {
		if(ospfRoutingAbility == null)
			return false;
    	return ospfRoutingAbility;
    }

	public void setOspfRoutingAbility(Boolean ospfRoutingAbility) {
    	this.ospfRoutingAbility = ospfRoutingAbility;
    }

	@Column(name="isisRoutingAbility")
	public Boolean getIsisRoutingAbility() {
		if(isisRoutingAbility == null)
			return false;
    	return isisRoutingAbility;
    }

	public void setIsisRoutingAbility(Boolean isisRoutingAbility) {
    	this.isisRoutingAbility = isisRoutingAbility;
    }
	
	@Column(name = "IsAutoCreated")
	public Boolean getIsAutoCreated() {
		return isAutoCreated;
	}
	
	public void setIsAutoCreated(Boolean isAutoCreated) {
		this.isAutoCreated = isAutoCreated;
	}
	
	@Transient
	@Override
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.WDM;
	}
	
	@Column(name="isTunnelNode")
	public Boolean getIsTunnelNode(){
		return isTunnelNode;
	}

	@Override
	@Column(name = "maxE1Vc12CrossConnection")
    public Long getMaxE1Vc12CrossConnection() {
		return capacityPlanningInfo.getMaxE1Vc12CrossConnection();
    }

	@Override
    public void setMaxE1Vc12CrossConnection(Long maxE1Vc12CrossConnection) {
		capacityPlanningInfo.setMaxE1Vc12CrossConnection(maxE1Vc12CrossConnection);
    }

	@Override
	@Column(name = "maxVc3CrossConnection")
    public Long getMaxVc3CrossConnection() {
		return capacityPlanningInfo.getMaxVc3CrossConnection();
    }

	@Override
    public void setMaxVc3CrossConnection(Long maxVc3CrossConnection) {
		capacityPlanningInfo.setMaxVc3CrossConnection(maxVc3CrossConnection);
    }

	@Override
	@Column(name = "maxVc4CrossConnection")
    public Long getMaxVc4CrossConnection() {
		return capacityPlanningInfo.getMaxVc4CrossConnection();
    }

	@Override
    public void setMaxVc4CrossConnection(Long maxVc4CrossConnection) {
		capacityPlanningInfo.setMaxVc4CrossConnection(maxVc4CrossConnection);
    }

	@Override
	@Column(name = "maxMbpsSwitching")
    public Float getMaxMbpsSwitching() {
		return capacityPlanningInfo.getMaxMbpsSwitching();
    }

	@Override
    public void setMaxMbpsSwitching(Float maxMbpsSwitching) {
		capacityPlanningInfo.setMaxMbpsSwitching(maxMbpsSwitching);
    }

	@Override
    public void fillCapacityPlanningInfo(CapacityPlanningInfo capacityPlanningInfo) {
		setMaxE1Vc12CrossConnection(capacityPlanningInfo.getMaxE1Vc12CrossConnection());
		setMaxVc3CrossConnection(capacityPlanningInfo.getMaxVc3CrossConnection());
		setMaxVc4CrossConnection(capacityPlanningInfo.getMaxVc4CrossConnection());
		setMaxMbpsSwitching(capacityPlanningInfo.getMaxMbpsSwitching());
	
    }
	
    @Transient
    public CapacityPlanningInfo getCapacityPlanningInfo(){
		return capacityPlanningInfo;
	}
    
    //********************** Functions from bean
    
    @Override
    public Wdm copy() {
		Wdm newInstance = new Wdm(getId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite()); 
		newInstance.setType(getType());
		newInstance.setObjectId(getObjectId());
	
		return newInstance;
	}
 
 
	@Override
	@Transient
	public String getCatalogType() {		
		return getType();
	}
 
	@Override
	@Transient
	public Wdm getNptView() {		
		return this;
	}

	public InvWdm toInvWdm() {
		InvWdm invWdm = new InvWdm();
		
		invWdm.setId(getId());
		invWdm.setName(getName());
		invWdm.setExternalCode(getExternalCode());
		invWdm.setVersionId(getVersionId());
		invWdm.setSiteId(getSite()); 
		invWdm.setTypeId(getType());
		invWdm.setIsAutoCreated(getIsAutoCreated());
		invWdm.setIsisRoutingAbility(getIsisRoutingAbility());
		invWdm.setIsTunnelNode(getIsTunnelNode());
//		invWdm.setManufacturerName(getManufacturer().name());
		invWdm.setMaxe1Vc12CrossConnection(getMaxE1Vc12CrossConnection());
		invWdm.setMaxMbpsSwitching(getMaxMbpsSwitching().longValue());
		invWdm.setMaxVc3CrossConnection(getMaxVc3CrossConnection());
		invWdm.setMaxVc4CrossConnection(getMaxVc4CrossConnection());
		invWdm.setRoutingTableAbility(getRoutingTableAbility());
		invWdm.setOspfRoutingAbility(getOspfRoutingAbility());
		invWdm.setRoutingTableAbility(getRoutingTableAbility());
		invWdm.setStaticRoutingAbility(getStaticRoutingAbility());
		invWdm.setNodeType(getNeType());
		invWdm.setObjectId(getObjectId());
		
		return invWdm;
	}
}