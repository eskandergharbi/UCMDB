package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Idu;

@Entity
@Table(name = "IDU_VW")
public class InvIdu extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6812967449717873471L;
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
 		private String ipAddress;
		private Boolean applyMux;
		private Float muxParam1;
		private Float muxParam2;
		private Boolean multiPlexingMode;
		private Long af11MuxRatio;
		private Float af12MuxRatio;
		private Float beMuxRatio;
		private Float multiPlexingRatio;
		private Boolean defaultGatewayAbility;
		private Boolean isTunnelNode;
		private String lsrId;
		private Long lspTriggerPolicy;
		private String bgpIp;
		private String prefixListId;
		private Long tunnelMode;
		private String md5Password;
		private Long ldpGraceFulRestart;
		private Long maxe1Vc12CrossConnection;
		private Long maxVc3CrossConnection;
		private Long maxVc4CrossConnection;
		private Long maxMbPsSwitching;
 		
		
		@Id
		@Column(name = "iduid")
		@Override
		public String getId() {
			return super.getId();
		}

		@PropertyUI(displayName = "Idu Name", order = 1)
		@Column(name = "NAME", length = 100)
		@Override
		public String getName() {
			return super.getName();
		}

		
		@Override
		@PropertyUI(displayName = "Object ID", order = 0)
		public String getObjectId() {
 			return super.getObjectId();
		}

		@Override
 		@Column(name = "SITEID", length = 100)
		public String getSiteId() {
 			return super.getSiteId();
		}

		@PropertyUI(displayName = "Site ID", order = 2)
		@Column(name = "SITE_OBJECTID", length = 100)
		@Override
		public String getSiteObjectId() {
 			return super.getSiteObjectId();
		}
		
		@Override
		@PropertyUI(displayName = "Idu Type", order = 3)
		@Column(name = "TYPE_NAME", length = 100)
		public String getTypeName() {
 			return typeName;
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

		@PropertyUI(displayName = "Ne Id", order = 6)
		@Column(name = "NEID")
		public String getNeId() {
			return neId;
		}

		@PropertyUI(displayName = "Routing Table Ability", order = 7)
		public Boolean getRoutingTableAbility() {
			return routingTableAbility;
		}

		@PropertyUI(displayName = "Static Routing Ability", order = 8)
		public Boolean getStaticRoutingAbility() {
			return staticRoutingAbility;
		}
		
		@PropertyUI(displayName = "Ospf Routing Ability", order = 9)
		public Boolean getOspfRoutingAbility() {
			return ospfRoutingAbility;
		}
		
		@PropertyUI(displayName = "Isis Routing Ability", order = 10)
		public Boolean getIsisRoutingAbility() {
			return isisRoutingAbility;
		}
		
		public void setPreCfg(String preCfg) {
			this.preCfg = preCfg;
		}

		
		public void setNeId(String neId) {
			this.neId = neId;
		}


		public void setDocketNo(String docketNo) {
			this.docketNo = docketNo;
		}

		
		public void setRoutingTableAbility(Boolean routingTableAbility) {
			this.routingTableAbility = routingTableAbility;
		}

		

		public void setStaticRoutingAbility(Boolean staticRoutingAbility) {
			this.staticRoutingAbility = staticRoutingAbility;
		}

		

		public void setOspfRoutingAbility(Boolean ospfRoutingAbility) {
			this.ospfRoutingAbility = ospfRoutingAbility;
		}

		

		public void setIsisRoutingAbility(Boolean isisRoutingAbility) {
			this.isisRoutingAbility = isisRoutingAbility;
		}

		public Boolean getIsAutoCreated() {
			return isAutoCreated;
		}

		public void setIsAutoCreated(Boolean isAutoCreated) {
			this.isAutoCreated = isAutoCreated;
		}

		

		public void setXpicAbility(Boolean xpicAbility) {
			this.xpicAbility = xpicAbility;
		}

		
		@PropertyUI(displayName = "Is Tunnel Node", order = 11)
		public Boolean getIsTunnelNode() {
			return isTunnelNode;
		}

		@PropertyUI(displayName = "Xpic Ability", order = 12)
		@Column(name="XPICABILITY")
		public Boolean getXpicAbility() {
			return xpicAbility;
		}
		
		@Override
		@PropertyUI(displayName = "Net Status Name", order = 13)
		@Column(name = "NET_STATUS_NAME")
		public String getNetStatusName() {
 			return super.getNetStatusName();
		}
		
		public void setIsTunnelNode(Boolean isTunnelNode) {
			this.isTunnelNode = isTunnelNode;
		}
		
		@Override
		public LocalDateTime getProvisionedDate() {
			return super.getProvisionedDate();
		}
		
		@PropertyUI(displayName = "Site Name", order = 15)
		@Column(name = "SITE_NAME")
		public String getSiteName() {
			return siteName;
		}

	 
		@PropertyUI(displayName = "Far End Site", order = 17)
		@Column(name = "FAR_END_SITE")
		public String getFarEndSiteId() {
			return farEndSiteId;
		}
		
		@PropertyUI(displayName = "Docket No", order = 18)
		@Column(name = "DOCKET_NO")
		public String getDocketNo() {
			return docketNo;
		}
 
		public void setSiteName(String siteName) {
			this.siteName = siteName;
		}

		@Column(name = "LATITUDE", length = 100)
		public Double getSiteLat() {
			return super.getSiteLat();
		}

		@Column(name = "LONGITUDE", length = 100)
		public Double getSiteLong() {
			return super.getSiteLong();
		}

		@Override
		@Column(name = "INSERTEDBY")
		public String getInsertBy() {
			return super.getInsertBy();
		}

		@Override
		@Column(name = "CHANGEDBY")
		public String getChangedby() {
			return super.getChangedby();
		}
		
		public void setFarEndSiteId(String farEndSiteId) {
			this.farEndSiteId = farEndSiteId;
		}

		
		
		public String getSubnetMask() {
			return subnetMask;
		}

		public void setSubnetMask(String subnetMask) {
			this.subnetMask = subnetMask;
		}

		public String getPreCfg() {
			return preCfg;
		}

		
		public Boolean getEnablePW() {
			return enablePW;
		}

		public void setEnablePW(Boolean enablePW) {
			this.enablePW = enablePW;
		}

	

		@Column(name = "SATELLITE_CATEGORY_ID")
		public String getSatelliteCategory() {
			return satelliteCategory;
		}

		public void setSatelliteCategory(String satelliteCategory) {
			this.satelliteCategory = satelliteCategory;
		}

		

		@Column(name = "IP_ADDRESS")
		public String getIpAddress() {
			return ipAddress;
		}

		public void setIpAddress(String ipAddress) {
			this.ipAddress = ipAddress;
		}

		public Boolean getApplyMux() {
			return applyMux;
		}

		public void setApplyMux(Boolean applyMux) {
			this.applyMux = applyMux;
		}

		public Float getMuxParam1() {
			return muxParam1;
		}

		public void setMuxParam1(Float muxParam1) {
			this.muxParam1 = muxParam1;
		}

		public Float getMuxParam2() {
			return muxParam2;
		}

		
		public void setMuxParam2(Float muxParam2) {
			this.muxParam2 = muxParam2;
		}
		
		public Boolean getMultiPlexingMode() {
			return multiPlexingMode;
		}

		public void setMultiPlexingMode(Boolean multiPlexingMode) {
			this.multiPlexingMode = multiPlexingMode;
		}

		public Long getAf11MuxRatio() {
			return af11MuxRatio;
		}

		public void setAf11MuxRatio(Long af11MuxRatio) {
			this.af11MuxRatio = af11MuxRatio;
		}

		public Float getAf12MuxRatio() {
			return af12MuxRatio;
		}

		public void setAf12MuxRatio(Float af12MuxRatio) {
			this.af12MuxRatio = af12MuxRatio;
		}

		public Float getBeMuxRatio() {
			return beMuxRatio;
		}

		public void setBeMuxRatio(Float beMuxRatio) {
			this.beMuxRatio = beMuxRatio;
		}

		public Float getMultiPlexingRatio() {
			return multiPlexingRatio;
		}

		public void setMultiPlexingRatio(Float multiPlexingRatio) {
			this.multiPlexingRatio = multiPlexingRatio;
		}
		
		public Boolean getDefaultGatewayAbility() {
			return defaultGatewayAbility;
		}

		public void setDefaultGatewayAbility(Boolean defaultGatewayAbility) {
			this.defaultGatewayAbility = defaultGatewayAbility;
		}

		

		public String getLsrId() {
			return lsrId;
		}

		public void setLsrId(String lsrId) {
			this.lsrId = lsrId;
		}

		public Long getLspTriggerPolicy() {
			return lspTriggerPolicy;
		}

		public void setLspTriggerPolicy(Long lspTriggerPolicy) {
			this.lspTriggerPolicy = lspTriggerPolicy;
		}
		
		public String getBgpIp() {
			return bgpIp;
		}

		public void setBgpIp(String bgpIp) {
			this.bgpIp = bgpIp;
		}

		public String getPrefixListId() {
			return prefixListId;
		}

		public void setPrefixListId(String prefixListId) {
			this.prefixListId = prefixListId;
		}
		
		public Long getTunnelMode() {
			return tunnelMode;
		}

		public void setTunnelMode(Long tunnelMode) {
			this.tunnelMode = tunnelMode;
		}

		public String getMd5Password() {
			return md5Password;
		}

		public void setMd5Password(String md5Password) {
			this.md5Password = md5Password;
		}

		public Long getLdpGraceFulRestart() {
			return ldpGraceFulRestart;
		}

		public void setLdpGraceFulRestart(Long ldpGraceFulRestart) {
			this.ldpGraceFulRestart = ldpGraceFulRestart;
		}

		public Long getMaxe1Vc12CrossConnection() {
			return maxe1Vc12CrossConnection;
		}

		public void setMaxe1Vc12CrossConnection(Long maxe1Vc12CrossConnection) {
			this.maxe1Vc12CrossConnection = maxe1Vc12CrossConnection;
		}

		public Long getMaxVc3CrossConnection() {
			return maxVc3CrossConnection;
		}

		public void setMaxVc3CrossConnection(Long maxVc3CrossConnection) {
			this.maxVc3CrossConnection = maxVc3CrossConnection;
		}

		public Long getMaxVc4CrossConnection() {
			return maxVc4CrossConnection;
		}

		public void setMaxVc4CrossConnection(Long maxVc4CrossConnection) {
			this.maxVc4CrossConnection = maxVc4CrossConnection;
		}

		public Long getMaxMbPsSwitching() {
			return maxMbPsSwitching;
		}

		public void setMaxMbPsSwitching(Long maxMbPsSwitching) {
			this.maxMbPsSwitching = maxMbPsSwitching;
		}
		
		
		
		public String getVersionId() {
			return versionId;
		}

		public void setVersionId(String versionId) {
			this.versionId = versionId;
		}
		
		@Transient
		@Override
		public PossibleNodeType getNodeType() {
			return PossibleNodeType.IDU;
		}
		@Column(name = "MANUFACTURER_NAME")
		@Override
		public String getManufacturerName() {
 			return super.getManufacturerName();
		}
		@Column(name = "TYPE_FAMILY")
		@Override
		public String getEquipementModelFamily() {
 			return super.getEquipementModelFamily();
		}
		
		@PropertyUI(displayName = "Type Category", order = 16)
		@Column(name = "TYPE_CATEOGRY")
		@Override
 		public String getTypeCategory() {
 			return super.getTypeCategory();
		}
		@Column(name = "TYPE_MODEL")
		@Override
		public String getTypeModel() {
 			return super.getTypeModel();
		}
		@Column(name = "idutypeid")
		public String getTypeId() {
			return this.typeId;
		}

		public void setTypeId(String routerType) {
			this.typeId = routerType;
		}

		public InvIdu toInvIdu(Idu entity) {
			InvIdu invIdu = new InvIdu();
			invIdu.setId(entity.getId());
			invIdu.setObjectId(entity.getObjectId());
			invIdu.setName(entity.getName());
			invIdu.setSubNetStatus(entity.getSubNetStatus());
			invIdu.setNetStatus(entity.getNetStatus());
			invIdu.setNetStatusName(entity.getNetStatus());
			invIdu.setVersionId(entity.getVersionId());
			invIdu.setTypeId(entity.getType());
			invIdu.setExternalCode(entity.getExternalCode());
			invIdu.setSiteId(entity.getSite());
			invIdu.setRoutingTableAbility(entity.getRoutingTableAbility());
			invIdu.setStaticRoutingAbility(entity.getStaticRoutingAbility());
			invIdu.setOspfRoutingAbility(entity.getOspfRoutingAbility());
			invIdu.setIsisRoutingAbility(entity.getIsisRoutingAbility());
			invIdu.setXpicAbility(entity.getXpicAbility());
			invIdu.setIsTunnelNode(entity.getIsTunnelNode());
			invIdu.setPreCfg(entity.getPreCfg());
			invIdu.setFarEndSiteId(entity.getFarEndSiteId());
			invIdu.setDocketNo(entity.getDocketNo());
			return invIdu;
		}
}
