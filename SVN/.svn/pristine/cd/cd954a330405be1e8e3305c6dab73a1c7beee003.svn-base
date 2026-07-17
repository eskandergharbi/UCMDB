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
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */

@Entity
@Table(name = "ADM")
public class Adm extends MultiplexingNode<Adm> implements DimPwNode {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields

	private String preCfg;
	private Boolean routingTableAbility;
	private Boolean staticRoutingAbility;
	private Boolean ospfRoutingAbility;
	private Boolean isisRoutingAbility;
	private Boolean isAutoCreated = false;
	private Boolean enablePW;

	// Constructors
	/** default constructor */
	public Adm() {
		setNeType(PossibleNodeType.ADM);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	/** minimal constructor */
	public Adm(String id) {
		this();
		this.id = id;
	}

	private Adm(String version, String admId, String site, String admType, boolean isSelected, int onSiteNumber) {
		this(admId);
		setVersionId(version);
		setSite(site);
		setType(admType);
		setSelectedOnGis(isSelected);
		setOnSiteNumber(onSiteNumber);
	}

	// Property accessors
	@Id
	@Column(name = "AdmID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "AdmTypeID")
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
		return isisRoutingAbility != null ? isisRoutingAbility : false;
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

	@Column(name = "isTunnelNode")
	public Boolean getIsTunnelNode() {
		return isTunnelNode;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.ADM;
	}

	public void setEnablePW(Boolean enablePW) {
		this.enablePW = enablePW;
	}

	@Column(name = "enablePW")
	public Boolean getEnablePW() {
		return enablePW != null ? enablePW : false;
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

	// ************** Functions From bean

	@Override
	public Adm copy() {
		Adm newInstance = new Adm(getVersionId(), getId(), getSite(), getType(), false, getOnSiteNumber());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setVersionId(getVersionId());
		newInstance.setObjectId(getObjectId());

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
		// copyConfigurationToNewNode(newInstance);
		return newInstance;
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
	public Adm getNptView() {
		return this;
	}

	public InvAdm toInvAdm() {
		InvAdm invAdm = new InvAdm();
		
		invAdm.setId(getId());
		invAdm.setObjectId(getObjectId());
		invAdm.setName(getName());
		invAdm.setSiteId(getSite());
		invAdm.setVersionId(versionId);
//		invAdm.setType(getType());
		invAdm.setExternalCode(getExternalCode());
		invAdm.setPreCfg(getPreCfg());
		invAdm.setEnablePW(getEnablePW());
		invAdm.setAf11MuxRatio(getAf11MuxRatio());
		invAdm.setApplyMux(getApplyMux());
		invAdm.setBgPip(getBgpIp());
		invAdm.setIsAutoCreated(getIsAutoCreated());
		invAdm.setAf12MuxRatio(getAf12MuxRatio().floatValue());
		invAdm.setBeMuxRatio(getBeMuxRatio().floatValue());
//		invAdm.setLdpGracefulRestart(getLdpGracefulRestart());
//		invAdm.setLspTriggerPolicy(getLspTriggerPolicy());
//		invAdm.setMultiPlexingMode(getMultiplexingMode());
//		invAdm.setManufacturerName(getManufacturer().name());
		invAdm.setLsRid(getLsrId());
		invAdm.setMaxe1Vc12CrossConnection(getMaxE1Vc12CrossConnection());
		invAdm.setMaxMbpssWitching(getMaxMbpsSwitching().longValue());
		invAdm.setMaxVc3CrossConnection(getMaxVc3CrossConnection());
		invAdm.setMaxVc4CrossConnection(getMaxVc4CrossConnection());
		invAdm.setMd5Password(getMd5Password());
		invAdm.setMultiPlexingRatio(getMultiplexingRatio());
		invAdm.setMuxPaRam1(getMuxParam1());
		invAdm.setMuxPaRam2(getMuxParam2());
		invAdm.setNodeType(getNeType());
		invAdm.setRoutingTableAbility(getRoutingTableAbility());
		invAdm.setStaticRoutingAbility(getStaticRoutingAbility());
		invAdm.setOspfRoutingAbility(getOspfRoutingAbility());
		invAdm.setIsisRoutingAbility(getIsisRoutingAbility());
		invAdm.setIsTunnelNode(getIsTunnelNode());
		invAdm.setNetStatus(getNetStatus());
		
		return invAdm;
	}
}