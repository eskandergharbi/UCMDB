package com.nettom.ace.ucmdb.domain.model.network.threeg;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.dimension.DimMultiplexingNode;
import com.nettom.ace.ucmdb.domain.model.dimension.DimPwNode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LdpGracefulRestart;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LspTriggerPolicy;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TunnelMode;
import com.nettom.ace.ucmdb.domain.model.network.MultiplexingNode;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "ATMSWITCH")
public class AtmSwitch extends MultiplexingNode<AtmSwitch> implements DimMultiplexingNode, DimPwNode {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private Float multiplexingRatio;
 	private VCMapping ethVCMapping;
	private MultiplexingMode multiplexingMode = MultiplexingMode.MULTIPLEXING_PER_COS;
	private Boolean routingTableAbility;
	private Boolean staticRoutingAbility;
	private Boolean ospfRoutingAbility;
	private Boolean isisRoutingAbility;
	
	private Long af11MuxRatio;
	private Long af12MuxRatio;
	private Long beMuxRatio;	
	private Boolean enablePW;
	// Constructors
	/** default constructor */
	public AtmSwitch() {
		setNeType(PossibleNodeType.ATMSwitch);
		setSelectedOnGis(false);
		setOnSiteNumber(0);// will be filled when adding new components to
		                   // site(filling the treemaps);

	}
	
	/** minimal constructor */
	public AtmSwitch(String id) {
		this();
		this.id = id;
	}
	
	public AtmSwitch(String _versionBean, String _ATMSwitchID, String _ATMSwitchSite, String _ATMSwitchType, boolean _isSelected, int _onSiteNumber) {
		this(_ATMSwitchID);
		setVersionId(_versionBean);
		setSite(_ATMSwitchSite);
		setType(_ATMSwitchType);
		setSelectedOnGis(_isSelected);
		setOnSiteNumber(_onSiteNumber);
	}

	
	// Property accessors
	@Id
	@Column(name = "AtmSwitchID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "AtmSwitchTypeID")
	@XmlIDREF
	public String getType() {
		return  this.instanceType;
	}
	
	public void setType(String atmSwitchType) {
		this.instanceType = atmSwitchType;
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
	
	 
	@Column(name = "MultiplexingRatio")
	public Float getMultiplexingRatio() {
		return multiplexingRatio != null ? multiplexingRatio : 100f;
	}
	
	public void setMultiplexingRatio(Float multiplexingRatio) {
		this.multiplexingRatio = multiplexingRatio;
	}
	
	@Column(name = "ETH_VC_Mapping")
	public VCMapping getEthVCMapping() {
		return ethVCMapping;
	}
	
	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}
	
	@Column(name = "MultiplexingMode")
	public MultiplexingMode getMultiplexingMode() {
		return multiplexingMode != null ? multiplexingMode : MultiplexingMode.MULTIPLEXING_PER_COS;
	}
	
	public void setMultiplexingMode(MultiplexingMode multiplexingMode) {
		this.multiplexingMode = multiplexingMode;
	}
	
	@Column(name = "AF11MuxRatio")
	public Long getAf11MuxRatio() {
		return af11MuxRatio != null ? af11MuxRatio : 100;
	}
	
	public void setAf11MuxRatio(Long af11MuxRatio) {
		this.af11MuxRatio = af11MuxRatio;
	}
	
	@Column(name = "AF12MuxRatio")
	public Long getAf12MuxRatio() {
		return af12MuxRatio != null ? af12MuxRatio : 100;
	}
	
	public void setAf12MuxRatio(Long af12MuxRatio) {
		this.af12MuxRatio = af12MuxRatio;
	}
	
	@Column(name = "BEMuxRatio")
	public Long getBeMuxRatio() {
		return beMuxRatio != null ? beMuxRatio : 100;
	}
	
	public void setBeMuxRatio(Long beMuxRatio) {
		this.beMuxRatio = beMuxRatio;
	}
	
	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}
	
	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.ATM_SWITCH;
	}
	
	@Column(name = "applyMux")
	public Boolean getApplyMux() {
		return applyMux != null ? applyMux : false;
	}
	
	public void setApplyMux(Boolean applyMux) {
		this.applyMux = applyMux;
	}
	
	@Column(name = "MuxParam1")
	public Float getMuxParam1() {
		return this.muxParam1 != null ? this.muxParam1 : 0.2f;
	}
	
	public void setMuxParam1(Float muxParam1) {
		this.muxParam1 = muxParam1;
	}
	
	@Column(name = "MuxParam2")
	public Float getMuxParam2() {
		return this.muxParam2 != null ? this.muxParam2 : 0.8f;
	}
	
	public void setMuxParam2(Float muxParam2) {
		this.muxParam2 = muxParam2;
	}

	@Column(name="routingTableAbility")
	public Boolean getRoutingTableAbility() {
		return routingTableAbility != null ? routingTableAbility : false;
    }

	public void setRoutingTableAbility(Boolean routingTableAbility) {
    	this.routingTableAbility = routingTableAbility;
    }

	@Column(name="staticRoutingAbility")
	public Boolean getStaticRoutingAbility() {
		return staticRoutingAbility != null ? staticRoutingAbility : false;
    }

	public void setStaticRoutingAbility(Boolean staticRoutingAbility) {
    	this.staticRoutingAbility = staticRoutingAbility;
    }

	@Column(name="ospfRoutingAbility")
	public Boolean getOspfRoutingAbility() {
		return ospfRoutingAbility != null ?ospfRoutingAbility : false ;
    }

	public void setOspfRoutingAbility(Boolean ospfRoutingAbility) {
    	this.ospfRoutingAbility = ospfRoutingAbility;
    }

	@Column(name="isisRoutingAbility")
	public Boolean getIsisRoutingAbility() {
    	return isisRoutingAbility  != null ? isisRoutingAbility : false;
    }

	public void setIsisRoutingAbility(Boolean isisRoutingAbility) {
    	this.isisRoutingAbility = isisRoutingAbility;
    }
	
	@Transient
	@Override
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.ATMSwitch;
	}
	
	@Column(name = "enablePW")
	public Boolean getEnablePW() {
		return enablePW != null ? enablePW : false;
    }
	
	public void setEnablePW(Boolean enablePW)
	{
		this.enablePW=enablePW;
	}
	
	@Column(name = "LSRID")
	public String getLsrId() {
		return super.getLsrId();
	}

	@Column(name = "LspTriggerPolicy")
	public LspTriggerPolicy getLspTriggerPolicy() {
		return super.getLspTriggerPolicy();
	}

	@Column(name = "TunnelMode")
	public TunnelMode getTunnelMode() {
		return super.getTunnelMode();
	}

	@Column(name = "md5Password")
	public String getMd5Password() {
		return super.getMd5Password();
	}

	@Column(name = "ldpGracefulRestart")
	public LdpGracefulRestart getLdpGracefulRestart() {
		return super.getLdpGracefulRestart();
	}
	
	@Column(name = "bgpIp")
	public String getBgpIp() {
		return super.getBgpIp();
	}
	
	@Column(name = "prefixListId")
	public String getPrefixListId() {
		return super.getPrefixListId();
	}
	
	@Column(name = "maxE1Vc12CrossConnection")
	public Long getMaxE1Vc12CrossConnection() {
		return super.getMaxE1Vc12CrossConnection();
	}
	
	@Column(name = "maxVc3CrossConnection")
	public Long getMaxVc3CrossConnection() {
		return super.getMaxVc3CrossConnection();
	}
	
	@Column(name = "maxVc4CrossConnection")
	public Long getMaxVc4CrossConnection() {
		return super.getMaxVc4CrossConnection();
	}
	
	@Column(name = "maxMbpsSwitching")
	public Float getMaxMbpsSwitching() {
		return super.getMaxMbpsSwitching();
	}
	
	//******************** Functions from bean
	
	@Override
	public AtmSwitch copy() {
		AtmSwitch newInstance = new AtmSwitch(getVersionId(), getId(), getSite(), getType(), false, getOnSiteNumber());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setVersionId(getVersionId());
		newInstance.setObjectId(getObjectId());
		newInstance.setAf11MuxRatio(getAf11MuxRatio());
		newInstance.setAf12MuxRatio(getAf12MuxRatio());
		newInstance.setBeMuxRatio(getBeMuxRatio());
		newInstance.setEthVCMapping(getEthVCMapping());
		newInstance.setMultiplexingMode(getMultiplexingMode());
		newInstance.setMultiplexingRatio(getMultiplexingRatio());
		newInstance.setEnablePW(getEnablePW());
	 
 		newInstance.setAf11MuxRatio(getAf11MuxRatio());
		newInstance.setAf12MuxRatio(getAf12MuxRatio());
		newInstance.setBeMuxRatio(getBeMuxRatio());
		newInstance.setMultiplexingRatio(getMultiplexingRatio());
		newInstance.setMultiplexingMode(getMultiplexingMode());
		newInstance.setApplyMux(getApplyMux());
		newInstance.setMuxParam1(getMuxParam1());
		newInstance.setMuxParam2(getMuxParam2());
		newInstance.setRoutingTableAbility(getRoutingTableAbility());
		newInstance.setStaticRoutingAbility(getStaticRoutingAbility());
		newInstance.setOspfRoutingAbility(getOspfRoutingAbility());
		newInstance.setIsisRoutingAbility(getIsisRoutingAbility());
		//copyConfigurationToNewNode(newInstance);
		return newInstance;
	}
	
	
	 
	
	@Transient
	public boolean getLspAware() {
		return false;
	}
	
	@Transient
	public boolean getPwAware() {
		return false;
	}
	
	@Transient
	public boolean getRsvpSupport() {
		return false;
	}
	
	
	@Transient
	public boolean getL3VPNSupport() {
		return false;
	}
	
	
	
	@Override
	public Boolean hasGenericModel() {
		return true;
	}
 
	
	@Transient
	@XmlTransient
	public Boolean isPwNode() {
		return getEnablePW();
	}
	
	@Override
	public void setPwNode(Boolean value) {
		setEnablePW(value);
	}
	
 
	@Override
	@Transient
	public String getCatalogType() {		
		return getType();
	}

	@Override
	@Transient
	public AtmSwitch getNptView() {		
		return this;
	}

	public InvAtmSwitch toInvAtmSwitch() {
		InvAtmSwitch invAtmSwitch = new InvAtmSwitch();
		
		invAtmSwitch.setId(getId());
		invAtmSwitch.setName(getName());
		invAtmSwitch.setExternalCode(getExternalCode());
		invAtmSwitch.setVersionId(getVersionId());
		invAtmSwitch.setObjectId(getObjectId());
		invAtmSwitch.setAf11MuxRatio(getAf11MuxRatio());
		invAtmSwitch.setAf12MuxRatio(getAf12MuxRatio());
		invAtmSwitch.setBeMuxRatio(getBeMuxRatio());
		invAtmSwitch.setEthVCMapping(getEthVCMapping());
		invAtmSwitch.setMultiplexingMode(getMultiplexingMode());
		invAtmSwitch.setMultiplexingRatio(getMultiplexingRatio());
		invAtmSwitch.setEnablePW(getEnablePW());
 		invAtmSwitch.setAf11MuxRatio(getAf11MuxRatio());
		invAtmSwitch.setAf12MuxRatio(getAf12MuxRatio());
		invAtmSwitch.setBeMuxRatio(getBeMuxRatio());
		invAtmSwitch.setMultiplexingRatio(getMultiplexingRatio());
		invAtmSwitch.setMultiplexingMode(getMultiplexingMode());
		invAtmSwitch.setApplyMux(getApplyMux());
		invAtmSwitch.setMuxParam1(getMuxParam1());
		invAtmSwitch.setMuxParam2(getMuxParam2());
		invAtmSwitch.setRoutingTableAbility(getRoutingTableAbility());
		invAtmSwitch.setStaticRoutingAbility(getStaticRoutingAbility());
		invAtmSwitch.setOspfRoutingAbility(getOspfRoutingAbility());
		invAtmSwitch.setIsisRoutingAbility(getIsisRoutingAbility());
		invAtmSwitch.setBgpIp(getBgpIp());
		invAtmSwitch.setLsrId(getLsrId());
//		invAtmSwitch.setLspTriggerPolicy(getLspTriggerPolicy());
		
		return invAtmSwitch;
	}
}
