package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;

@Entity
@Table(name = "ATMSWITCH_VW")
public class InvAtmSwitch extends InvNode{

	private static final long serialVersionUID = -8222371268907659355L;
	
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
	private String ipAddress;
	private Boolean applyMux;
	private Float muxParam1;
	private Float muxParam2;
	private Float defaultGatewayAbility;
	private String lsrId;
	private Long lspTriggerPolicy;
	private String bgpIp;
	private String prefixListId;
	private Long tunnelMode;
	private String md5Password;
	private Long ldpgRaceFulRestart;
	private Long maxe1Vc12CrossConnection;
	private Long maxVc3CrossConnection;
	private Long maxVc4CrossConnection;
	private Long maxMbPsSwitching;
	
	
	@Id
	@Column(name = "ATMSWITCHID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "ATM Switch Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "ATM Switch ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}
	
	@Override
	public void setSiteObjectId(String siteObjectId) {
		super.setSiteObjectId(siteObjectId);
	}
	
	@Override
	public void setSiteId(String siteId) {
		super.setSiteId(siteId);
	}

	@Override
	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}
	
	@Override
	public void setSiteName(String siteName) {
		super.setSiteName(siteName);
	}
	@Override
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteObjectId() {
		return super.getSiteObjectId();
	}
	@Override
	@PropertyUI(displayName = "Atm Switch Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}
	@Column(name = "TYPE_ID")
	@Override
	public String getTypeId() {
 		return this.typeId;
	}
	
	@PropertyUI(displayName = "Eth Vc Mapping",order = 4)
	@Column(name = "ETH_VC_MAPPING")
	public VCMapping getEthVCMapping() {
		return ethVCMapping;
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
	
	@PropertyUI(displayName = "Has Routing Table",order = 7)
	@Column(name = "ROUTINGTABLEABILITY")
	public Boolean getRoutingTableAbility() {
		return routingTableAbility;
	}
	
	@PropertyUI(displayName = "Has Static Protocol",order = 8)
	@Column(name = "STATICROUTINGABILITY")
	public Boolean getStaticRoutingAbility() {
		return staticRoutingAbility;
	}
	
	@PropertyUI(displayName = "Has OSPF Protocol",order = 9)
	@Column(name = "OSPFROUTINGABILITY")
	public Boolean getOspfRoutingAbility() {
		return ospfRoutingAbility;
	}
	
	@PropertyUI(displayName = "Has ISIS Protocol",order = 10)
	@Column(name = "ISISROUTINGABILITY")
	public Boolean getIsisRoutingAbility() {
		return isisRoutingAbility;
	}
	
	@Override
	@PropertyUI(displayName = "Status",order = 11)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}
	
	@Column(name = "PROVISIONEDDATE")
	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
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

	@Column(name = "MULTIPLEXINGRATIO")
	public Float getMultiplexingRatio() {
		return multiplexingRatio;
	}

	public void setMultiplexingRatio(Float multiplexingRatio) {
		this.multiplexingRatio = multiplexingRatio;
	}

	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}

	@Column(name = "MULTIPLEXINGMODE")
	public MultiplexingMode getMultiplexingMode() {
		return multiplexingMode;
	}

	public void setMultiplexingMode(MultiplexingMode multiplexingMode) {
		this.multiplexingMode = multiplexingMode;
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

	@Column(name = "AF11MUXRATIO")
	public Long getAf11MuxRatio() {
		return af11MuxRatio;
	}

	public void setAf11MuxRatio(Long af11MuxRatio) {
		this.af11MuxRatio = af11MuxRatio;
	}

	@Column(name = "AF12MUXRATIO")
	public Long getAf12MuxRatio() {
		return af12MuxRatio;
	}

	public void setAf12MuxRatio(Long af12MuxRatio) {
		this.af12MuxRatio = af12MuxRatio;
	}

	@Column(name = "BEMUXRATIO")
	public Long getBeMuxRatio() {
		return beMuxRatio;
	}

	public void setBeMuxRatio(Long beMuxRatio) {
		this.beMuxRatio = beMuxRatio;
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

	
	

	@Column(name = "IP_ADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@Column(name = "APPLYMUX")
	public Boolean getApplyMux() {
		return applyMux;
	}

	public void setApplyMux(Boolean applyMux) {
		this.applyMux = applyMux;
	}

	@Column(name = "MUXPARAM1")
	public Float getMuxParam1() {
		return muxParam1;
	}

	public void setMuxParam1(Float muxParam1) {
		this.muxParam1 = muxParam1;
	}

	@Column(name = "MUXPARAM2")
	public Float getMuxParam2() {
		return muxParam2;
	}

	public void setMuxParam2(Float muxParam2) {
		this.muxParam2 = muxParam2;
	}

	@Column(name = "DEFAULTGATEWAYABILITY" )
	public Float getDefaultGatewayAbility() {
		return defaultGatewayAbility;
	}

	public void setDefaultGatewayAbility(Float defaultGatewayAbility) {
		this.defaultGatewayAbility = defaultGatewayAbility;
	}

	@Column(name = "LSRID")
	public String getLsrId() {
		return lsrId;
	}

	public void setLsrId(String lsrId) {
		this.lsrId = lsrId;
	}

	@Column(name = "LSPTRIGGERPOLICY")
	public Long getLspTriggerPolicy() {
		return lspTriggerPolicy;
	}

	public void setLspTriggerPolicy(Long lspTriggerPolicy) {
		this.lspTriggerPolicy = lspTriggerPolicy;
	}

	@Column(name = "BGPIP")
	public String getBgpIp() {
		return bgpIp;
	}

	public void setBgpIp(String bgpIp) {
		this.bgpIp = bgpIp;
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
	public Long getLdpgRaceFulRestart() {
		return ldpgRaceFulRestart;
	}

	public void setLdpgRaceFulRestart(Long ldpgRaceFulRestart) {
		this.ldpgRaceFulRestart = ldpgRaceFulRestart;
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
	public Long getMaxMbPsSwitching() {
		return maxMbPsSwitching;
	}

	public void setMaxMbPsSwitching(Long maxMbPsSwitching) {
		this.maxMbPsSwitching = maxMbPsSwitching;
	}

	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}
	
}
