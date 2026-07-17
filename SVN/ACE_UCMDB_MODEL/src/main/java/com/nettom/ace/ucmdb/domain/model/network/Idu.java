package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dimension.DimPwNode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LdpGracefulRestart;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LspTriggerPolicy;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TunnelMode;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 */

@Entity
@Table(name = "IDU")
public class Idu extends MultiplexingNode<Idu> implements DimPwNode {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String subnetMask;
	private String preCfg;
	private String neId;
	private String docketNo;
	private Boolean routingTableAbility;
	private Boolean staticRoutingAbility;
	private Boolean ospfRoutingAbility;
	private Boolean isisRoutingAbility;
	private Boolean isAutoCreated = false;

	private Boolean xpicAbility = false;
	private Boolean enablePW;
	private String farEndSiteId;
	private String satelliteCategory;

	// Constructors
	/** default constructor */
	public Idu() {
		setNeType(PossibleNodeType.IDU);

	}

	/** minimal constructor */
	public Idu(String id) {
		this();
		this.id = id;
	}

	private Idu(String version, String iduId, String site, String iduType, boolean isSelected) {
		this(iduId);
		setVersionId(version);
		setSite(site);
		setType(iduType);
	}

	// Property accessors
	@Id
	@Column(name = "IduID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "IduTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String iduType) {
		this.instanceType = iduType;
	}

	@Column(name = "SiteID")
	@XmlIDREF
	public String getSite() {
		return this.site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "FAR_END_SITE")
	public String getFarEndSiteId() {
		return farEndSiteId;
	}

	public void setFarEndSiteId(String farEndSiteId) {
		this.farEndSiteId = farEndSiteId;
	}

	@Column(name = "SATELLITE_CATEGORY_ID")
	public String getSatelliteCategory() {
		return satelliteCategory;
	}

	public void setSatelliteCategory(String satelliteCategory) {
		this.satelliteCategory = satelliteCategory;
	}

	@Column(name = "DOCKET_NO")
	public String getDocketNo() {
		return docketNo;
	}

	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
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

	@Column(name = "SubnetMask")
	public String getSubnetMask() {
		return subnetMask;
	}

	public void setSubnetMask(String subnetMask) {
		this.subnetMask = subnetMask;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Column(name = "PreCfg")
	public String getPreCfg() {
		return preCfg;
	}

	public void setPreCfg(String preCfg) {
		this.preCfg = preCfg;
	}

	@Column(name = "applyMux")
	public Boolean getApplyMux() {
		return applyMux != null ? applyMux : false;
	}

	public void setApplyMux(Boolean applyMux) {
		this.applyMux = applyMux;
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

	@Column(name = "MultiplexingRatio")
	public Float getMultiplexingRatio() {
		return multiplexingRatio != null ? multiplexingRatio : 100f;
	}

	public void setMultiplexingRatio(Float multiplexingRatio) {
		this.multiplexingRatio = multiplexingRatio;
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

	@Column(name = "neid")
	public String getNeId() {
		return neId;
	}

	public void setNeId(String neId) {
		this.neId = neId;
	}

	@Column(name = "routingTableAbility")
	public Boolean getRoutingTableAbility() {
		return routingTableAbility != null ? routingTableAbility : false;
	}

	public void setRoutingTableAbility(Boolean routingTableAbility) {
		this.routingTableAbility = routingTableAbility;
	}

	@Column(name = "staticRoutingAbility")
	public Boolean getStaticRoutingAbility() {
		return staticRoutingAbility != null ? staticRoutingAbility : false;
	}

	public void setStaticRoutingAbility(Boolean staticRoutingAbility) {
		this.staticRoutingAbility = staticRoutingAbility;
	}

	@Column(name = "ospfRoutingAbility")
	public Boolean getOspfRoutingAbility() {
		return ospfRoutingAbility != null ? ospfRoutingAbility : false;
	}

	public void setOspfRoutingAbility(Boolean ospfRoutingAbility) {
		this.ospfRoutingAbility = ospfRoutingAbility;
	}

	@Column(name = "isisRoutingAbility")
	public Boolean getIsisRoutingAbility() {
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

	@Column(name = "xpicAbility")
	public Boolean getXpicAbility() {
		return xpicAbility;
	}

	public void setXpicAbility(Boolean xpicAbility) {
		this.xpicAbility = xpicAbility;
	}

	@Column(name = "isTunnelNode")
	public Boolean getIsTunnelNode() {
		return isTunnelNode;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.IDU;
	}

	@Column(name = "enablePW")
	public Boolean getEnablePW() {
		return enablePW != null ? enablePW : false;
	}

	public void setEnablePW(Boolean enablePW) {
		this.enablePW = enablePW;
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

	// *************** Functions from Bean

	@Override
	public Idu copy() {
		Idu newInstance = new Idu(getVersionId(), getId(), getSite(), getType(), false);
		newInstance.setName(getName());
		newInstance.setObjectId(getObjectId());

		newInstance.setAf11MuxRatio(getAf11MuxRatio());
		newInstance.setAf12MuxRatio(getAf12MuxRatio());
		newInstance.setBeMuxRatio(getBeMuxRatio());
		newInstance.setMultiplexingRatio(getMultiplexingRatio());
		newInstance.setMultiplexingMode(getMultiplexingMode());
		newInstance.setApplyMux(getApplyMux());
		newInstance.setMuxParam1(getMuxParam1());
		newInstance.setMuxParam2(getMuxParam2());
		newInstance.setNeId(getNeId());
		newInstance.setRoutingTableAbility(getRoutingTableAbility());
		newInstance.setStaticRoutingAbility(getStaticRoutingAbility());
		newInstance.setOspfRoutingAbility(getOspfRoutingAbility());
		newInstance.setIsisRoutingAbility(getIsisRoutingAbility());
		newInstance.setXpicAbility(getXpicAbility());
		newInstance.setEnablePW(getEnablePW());
		return newInstance;
	}

	@Transient
	@XmlTransient
	public Boolean isPwNode() {
		return getEnablePW();
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Idu getNptView() {
		return this;
	}

	public InvIdu toInvIdu() {
		InvIdu invIdu = new InvIdu();

		invIdu.setName(getName());
		invIdu.setObjectId(getObjectId());
		invIdu.setNeId(getNeId());
		invIdu.setId(getId());
		invIdu.setExternalCode(getExternalCode());
		invIdu.setPreCfg(getPreCfg());
		invIdu.setDocketNo(getDocketNo());
		invIdu.setVersionId(versionId);
		invIdu.setNetStatus(getNetStatus());
		invIdu.setRoutingTableAbility(getRoutingTableAbility());
		invIdu.setStaticRoutingAbility(getStaticRoutingAbility());
		invIdu.setOspfRoutingAbility(getOspfRoutingAbility());
		invIdu.setIsisRoutingAbility(getIsisRoutingAbility());
		invIdu.setXpicAbility(getXpicAbility());
		invIdu.setIsTunnelNode(getIsTunnelNode());
		invIdu.setTypeId(getType());
		invIdu.setSiteId(getSite());
		invIdu.setSatelliteCategory(getSatelliteCategory());
		invIdu.setFarEndSiteId(getFarEndSiteId());

		return invIdu;
	}
}
