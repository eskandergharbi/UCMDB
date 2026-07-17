package com.nettom.ace.ucmdb.domain.model.network.threeg;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import com.nettom.ace.ucmdb.domain.model.dimension.DimPwNode;
import com.nettom.ace.ucmdb.domain.model.dimension.DimQosNode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;
import com.nettom.ace.ucmdb.domain.model.network.MultiplexingNode;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "ROUTER")
public class Router extends MultiplexingNode<Router> implements DimQosNode, DimPwNode {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private Float multiplexingRatio;
	private Float opticalMuxRatio;
	private VCMapping ethVCMapping;
	private MultiplexingMode multiplexingMode = MultiplexingMode.MULTIPLEXING_PER_COS;
	private Boolean switchingProviderEdge;
	private Long af11MuxRatio;
	private Long af12MuxRatio;
	private Long beMuxRatio;
	private Long af11BwPriority;
	private Long af12BwPriority;
	private Long beBwPriority;
	private Boolean ethOverMlppp;
	private Boolean isAutoCreated = false;
	private Boolean enablePW;
	// private Set<Rsvp> rsvps = new HashSet<Rsvp>();

	// Constructors
	/** default constructor */
	public Router() {
		setNeType(PossibleNodeType.Router);
		setSelectedOnGis(false);
		setOnSiteNumber(0);// will be filled when adding new components to
							// site(filling the treemaps);
	}

	/** minimal constructor */
	public Router(String id) {
		this();
		this.id = id;
	}

	public Router(String _version, String _RouterID, String _RouterSite, String _RouterType, boolean _isSelected,
			int _onSiteNumber) {
		this(_RouterID);
		setVersionId(_version);
		setSite(_RouterSite);
		setType(_RouterType);
		setSelectedOnGis(_isSelected);
		setOnSiteNumber(_onSiteNumber);
	}

	// Property accessors
	@Id
	@Column(name = "RouterID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "RouterTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String routerType) {
		this.instanceType = routerType;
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

	@Column(name = "OpticalMuxRatio")
	public Float getOpticalMuxRatio() {
		return opticalMuxRatio;
	}

	public void setOpticalMuxRatio(Float opticalMuxRatio) {
		this.opticalMuxRatio = opticalMuxRatio;
	}

	@Column(name = "ETH_VC_Mapping")
	public VCMapping getEthVCMapping() {
		return ethVCMapping;
	}

	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}

	@Column(name = "SwitchingProviderEdge")
	public Boolean isSwitchingProviderEdge() {
		return switchingProviderEdge != null ? switchingProviderEdge : false;
	}

	public void setSwitchingProviderEdge(Boolean switchingProviderEdge) {
		this.switchingProviderEdge = switchingProviderEdge;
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

	@Column(name = "AF11BwPriority")
	public Long getAf11BwPriority() {
		return af11BwPriority != null ? af11BwPriority : 50;
	}

	public void setAf11BwPriority(Long af11BwPriority) {
		this.af11BwPriority = af11BwPriority;
	}

	@Column(name = "AF12BwPriority")
	public Long getAf12BwPriority() {
		return af12BwPriority != null ? af12BwPriority : 30;
	}

	public void setAf12BwPriority(Long af12BwPriority) {
		this.af12BwPriority = af12BwPriority;
	}

	@Column(name = "BEBwPriority")
	public Long getBeBwPriority() {
		return beBwPriority != null ? beBwPriority : 20;
	}

	public void setBeBwPriority(Long beBwPriority) {
		this.beBwPriority = beBwPriority;
	}

	@Column(name = "ETHOVERMLPPP")
	public Boolean getEthOverMlppp() {
		return ethOverMlppp != null ? ethOverMlppp : false;
	}

	public void setEthOverMlppp(Boolean ethOverMlppp) {
		this.ethOverMlppp = ethOverMlppp;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.ROUTER;
	}

	/*
	 * @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	 * 
	 * @JoinColumn(name = "routerid", insertable = true, updatable = true)
	 * 
	 * @XmlIDREF
	 * 
	 * @XmlElement(name = "Rsvp")
	 * 
	 * @XmlList public Set<Rsvp> getRsvps() { return rsvps; } public void
	 * setRsvps(Set<Rsvp> rsvps) { this.rsvps = rsvps; }
	 */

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
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.Router;
	}

	@Override
	@Column(name = "totalPower")
	public Float getTotalPower() {
		return totalPower;
	}

	public void setTotalPower(Float totalPower) {
		this.totalPower = totalPower;
	}

	@Override
	@Column(name = "powerThreshold")
	public Float getPowerThreshold() {
		return powerThreshold;
	}

	public void setPowerThreshold(Float powerThreshold) {
		this.powerThreshold = powerThreshold;
	}

	@Column(name = "enablePW")
	public Boolean getEnablePW() {
		return enablePW != null ? enablePW : false;
	}

	public void setEnablePW(Boolean enablePW) {
		this.enablePW = enablePW;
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

	// ************ Functions from Bean

	@Override
	public Router copy() {
		Router newInstance = new Router(getVersionId(), getId(), getSite(), getType(), false, getOnSiteNumber());
		newInstance.setName(getName());
		newInstance.setVersionId(getVersionId());
		newInstance.setObjectId(getObjectId());
		newInstance.setEthVCMapping(getEthVCMapping());
		newInstance.setSwitchingProviderEdge(isSwitchingProviderEdge());
		newInstance.setEnablePW(getEnablePW());

		newInstance.setEthOverMlppp(getEthOverMlppp());
		newInstance.setAf11MuxRatio(getAf11MuxRatio());
		newInstance.setAf12MuxRatio(getAf12MuxRatio());
		newInstance.setBeMuxRatio(getBeMuxRatio());
		newInstance.setMultiplexingRatio(getMultiplexingRatio());
		newInstance.setMultiplexingMode(getMultiplexingMode());
		newInstance.setApplyMux(getApplyMux());
		newInstance.setMuxParam1(getMuxParam1());
		newInstance.setMuxParam2(getMuxParam2());
		newInstance.setTotalPower(getTotalPower());
		newInstance.setPowerThreshold(getPowerThreshold());
		// copyConfigurationToNewNode(newInstance);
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
	public Router getNptView() {
		return this;
	}

	@Transient
	public static Map<String, Router> getRoutersByUpperName(String versionId, List<Router> routers) {
		Map<String, Router> result = new HashMap<String, Router>();
		if (versionId != null && routers != null) {
			for (Router router : routers) {
				if (versionId.equals(router.getVersionId())) {
					result.put(router.getNptName().toUpperCase(), router);
				}
			}
		}
		return result;
	}

	public InvRouter toInvRouter() {
		InvRouter invRouter = new InvRouter();

		invRouter.setId(getId());
		invRouter.setName(getName());
		invRouter.setVersionId(getVersionId());
		invRouter.setObjectId(getObjectId());
		invRouter.setEthVCMapping(getEthVCMapping());
		invRouter.setSwitchingProviderEdge(isSwitchingProviderEdge());
		invRouter.setEnablePW(getEnablePW());
		invRouter.setEthOverMlppp(getEthOverMlppp());
		invRouter.setAf11MuxRatio(getAf11MuxRatio());
		invRouter.setAf12MuxRatio(getAf12MuxRatio());
		invRouter.setBeMuxRatio(getBeMuxRatio());
		invRouter.setMultiplexingRatio(getMultiplexingRatio());
		invRouter.setMultiplexingMode(getMultiplexingMode());
		invRouter.setTotalPower(getTotalPower());
		invRouter.setPowerThreshold(getPowerThreshold());
		invRouter.setAf11BwPriority(getAf11BwPriority());
		invRouter.setAf12BwPriority(getAf12BwPriority());
		invRouter.setBeBwPriority(getBeBwPriority());
		invRouter.setIsAutoCreated(getIsAutoCreated());
		invRouter.setIsTunnelNode(getIsTunnelNode());
		invRouter.setMaxE1Vc12CrossConnection(getMaxE1Vc12CrossConnection());
		invRouter.setMaxMbpsSwitching(getMaxMbpsSwitching());
		invRouter.setMaxVc3CrossConnection(getMaxVc3CrossConnection());
		invRouter.setMaxVc4CrossConnection(getMaxVc4CrossConnection());
		invRouter.setSiteId(getSite());
//		invRouter.setApplyMux(getApplyMux());
//		invRouter.setMuxParam1(getMuxParam1());
//		invRouter.setMuxParam2(getMuxParam2());
//		copyConfigurationToNewNode(newInstance);
		
		return invRouter;
	}
}
