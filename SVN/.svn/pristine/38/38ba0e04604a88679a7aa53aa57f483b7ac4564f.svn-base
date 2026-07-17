package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "ADM_VW")
public class InvAdm extends InvNode{

	private static final long serialVersionUID = -4458115952986026167L;
	
	private String preCfg;
	private Boolean routingTableAbility;
	private Boolean staticRoutingAbility;
	private Boolean ospfRoutingAbility;
	private Boolean isisRoutingAbility;
	private Boolean isAutoCreated = false;
	private Boolean enablePW;
 	private String admTypeId;
	private String ipAddress;
	private Float opticalMuxRatio;
	private Boolean applyMux;
	private Float muxPaRam1;
	private Float muxPaRam2;
	private Boolean multiPlexingMode;
	private Long af11MuxRatio;
	private Float af12MuxRatio;
	private Float beMuxRatio;
	private Float multiPlexingRatio;
	private Boolean defaultGatewayAbility;
	private Boolean isTunnelNode;
	private String lsRid;
	private Long lspTriggerPolicy;
	private String bgPip;
	private String prefixListId;
	private Long tunnelMode;
	private String md5Password;
	private Long ldpGracefulRestart;
	private Long maxe1Vc12CrossConnection;
	private Long maxVc3CrossConnection;
	private Long maxVc4CrossConnection;
	private Long maxMbpssWitching;
	
	
	@Id
	@Column(name = "ADMID")
	@Override
	public String getId() {
		return super.getId();
	}

	

	@PropertyUI(displayName = "ADM ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	@PropertyUI(displayName = "Adm Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}
	
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override
	@Column(name = "SITEID")
	public String getSiteId() {
 		return super.getSiteId();
	}

	@Override
	@PropertyUI(displayName = "Adm Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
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
	
	@PropertyUI(displayName = "Has Routing Table",order = 4)
	@Column(name = "ROUTINGTABLEABILITY")
	public Boolean getRoutingTableAbility() {
		return routingTableAbility;
	}
	
	@PropertyUI(displayName = "Has Static Protocol",order = 5)
	@Column(name = "STATICROUTINGABILITY")
	public Boolean getStaticRoutingAbility() {
		return staticRoutingAbility;
	}
	
	@PropertyUI(displayName = "Has OSPF Protocol",order = 6)
	@Column(name = "OSPFROUTINGABILITY")
	public Boolean getOspfRoutingAbility() {
		return ospfRoutingAbility;
	}
	
	@PropertyUI(displayName = "Has ISIS Protocol",order = 7)
	@Column(name = "ISISROUTINGABILITY")
	public Boolean getIsisRoutingAbility() {
		return isisRoutingAbility;
	}
	
	@PropertyUI(displayName = "Is TunnelNode",order = 8)
	@Column(name = "ISTUNNELNODE")
	public Boolean getIsTunnelNode() {
		return isTunnelNode;
	}
	
	@Override
	@PropertyUI(displayName = "Status",order = 9)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}
	
	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}
	
	
	@Override
	@PropertyUI(displayName = "Site Name",order = 10)
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return super.getSiteName();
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
	
	@Column(name = "PRECFG")
	public String getPreCfg() {
		return preCfg;
	}

	public void setPreCfg(String preCfg) {
		this.preCfg = preCfg;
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

	@Column(name = "ISAUTOCREATED")
	public Boolean getIsAutoCreated() {
		return isAutoCreated;
	}

	public void setIsAutoCreated(Boolean isAutoCreated) {
		this.isAutoCreated = isAutoCreated;
	}

	@Column(name = "ENABLEPW")
	public Boolean getEnablePW() {
		return enablePW;
	}

	public void setEnablePW(Boolean enablePW) {
		this.enablePW = enablePW;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "ADMTYPEID")
	public String getAdmTypeId() {
		return admTypeId;
	}

	public void setAdmTypeId(String admTypeId) {
		this.admTypeId = admTypeId;
	}

	@Column(name = "IP_ADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@Column(name = "OPTICALMUXRATIO")
	public Float getOpticalMuxRatio() {
		return opticalMuxRatio;
	}

	public void setOpticalMuxRatio(Float opticalMuxRatio) {
		this.opticalMuxRatio = opticalMuxRatio;
	}

	@Column(name = "APPLYMUX")
	public Boolean getApplyMux() {
		return applyMux;
	}

	public void setApplyMux(Boolean applyMux) {
		this.applyMux = applyMux;
	}

	@Column(name = "MUXPARAM1")
	public Float getMuxPaRam1() {
		return muxPaRam1;
	}

	public void setMuxPaRam1(Float muxPaRam1) {
		this.muxPaRam1 = muxPaRam1;
	}

	@Column(name = "MUXPARAM2")
	public Float getMuxPaRam2() {
		return muxPaRam2;
	}

	public void setMuxPaRam2(Float muxPaRam2) {
		this.muxPaRam2 = muxPaRam2;
	}

	@Column(name = "MULTIPLEXINGMODE")
	public Boolean getMultiPlexingMode() {
		return multiPlexingMode;
	}

	public void setMultiPlexingMode(Boolean multiPlexingMode) {
		this.multiPlexingMode = multiPlexingMode;
	}

	@Column(name = "AF11MUXRATIO")
	public Long getAf11MuxRatio() {
		return af11MuxRatio;
	}

	public void setAf11MuxRatio(Long af11MuxRatio) {
		this.af11MuxRatio = af11MuxRatio;
	}

	@Column(name = "AF12MUXRATIO")
	public Float getAf12MuxRatio() {
		return af12MuxRatio;
	}

	public void setAf12MuxRatio(Float af12MuxRatio) {
		this.af12MuxRatio = af12MuxRatio;
	}

	@Column(name = "BEMUXRATIO")
	public Float getBeMuxRatio() {
		return beMuxRatio;
	}

	public void setBeMuxRatio(Float beMuxRatio) {
		this.beMuxRatio = beMuxRatio;
	}

	@Column(name = "MULTIPLEXINGRATIO")
	public Float getMultiPlexingRatio() {
		return multiPlexingRatio;
	}

	public void setMultiPlexingRatio(Float multiPlexingRatio) {
		this.multiPlexingRatio = multiPlexingRatio;
	}

	@Column(name = "DEFAULTGATEWAYABILITY")
	public Boolean getDefaultGatewayAbility() {
		return defaultGatewayAbility;
	}

	public void setDefaultGatewayAbility(Boolean defaultGatewayAbility) {
		this.defaultGatewayAbility = defaultGatewayAbility;
	}

	
	public void setIsTunnelNode(Boolean isTunnelNode) {
		this.isTunnelNode = isTunnelNode;
	}

	@Column(name = "LSRID")
	public String getLsRid() {
		return lsRid;
	}

	public void setLsRid(String lsRid) {
		this.lsRid = lsRid;
	}

	@Column(name = "LSPTRIGGERPOLICY")
	public Long getLspTriggerPolicy() {
		return lspTriggerPolicy;
	}

	public void setLspTriggerPolicy(Long lspTriggerPolicy) {
		this.lspTriggerPolicy = lspTriggerPolicy;
	}

	@Column(name = "BGPIP")
	public String getBgPip() {
		return bgPip;
	}

	public void setBgPip(String bgPip) {
		this.bgPip = bgPip;
	}

	@Column(name = "PREFIXLISTID")
	public String getPrefixListId() {
		return prefixListId;
	}

	public void setPrefixListId(String prefixListId) {
		this.prefixListId = prefixListId;
	}

	@Column(name = "TUNNELMODE")
	public Long getTunnelMode() {
		return tunnelMode;
	}

	public void setTunnelMode(Long tunnelMode) {
		this.tunnelMode = tunnelMode;
	}

	@Column(name = "MD5PASSWORD")
	public String getMd5Password() {
		return md5Password;
	}

	public void setMd5Password(String md5Password) {
		this.md5Password = md5Password;
	}

	@Column(name = "LDPGRACEFULRESTART")
	public Long getLdpGracefulRestart() {
		return ldpGracefulRestart;
	}

	public void setLdpGracefulRestart(Long ldpGracefulRestart) {
		this.ldpGracefulRestart = ldpGracefulRestart;
	}

	@Column(name = "MAXE1VC12CROSSCONNECTION")
	public Long getMaxe1Vc12CrossConnection() {
		return maxe1Vc12CrossConnection;
	}

	public void setMaxe1Vc12CrossConnection(Long maxe1Vc12CrossConnection) {
		this.maxe1Vc12CrossConnection = maxe1Vc12CrossConnection;
	}

	@Column(name = "MAXVC3CROSSCONNECTION")
	public Long getMaxVc3CrossConnection() {
		return maxVc3CrossConnection;
	}

	public void setMaxVc3CrossConnection(Long maxVc3CrossConnection) {
		this.maxVc3CrossConnection = maxVc3CrossConnection;
	}

	@Column(name = "MAXVC4CROSSCONNECTION")
	public Long getMaxVc4CrossConnection() {
		return maxVc4CrossConnection;
	}

	public void setMaxVc4CrossConnection(Long maxVc4CrossConnection) {
		this.maxVc4CrossConnection = maxVc4CrossConnection;
	}

	@Column(name = "MAXMBPSSWITCHING")
	public Long getMaxMbpssWitching() {
		return maxMbpssWitching;
	}

	public void setMaxMbpssWitching(Long maxMbpssWitching) {
		this.maxMbpssWitching = maxMbpssWitching;
	}
	@Transient
	@Override
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.ADM;
	}
	@Column(name="ADMTYPEID",insertable = false,updatable = false)
	@Override
	public String getTypeId() {
 		return super.getTypeId();
	} 
 	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	@Override
	public String getSiteObjectId() {
 		return super.getSiteObjectId();
	}
	@Override
	@Column(name= "TYPE_MODEL")
	public String getTypeModel() {
		return super.getTypeModel();
	}
	
	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}

	
}
