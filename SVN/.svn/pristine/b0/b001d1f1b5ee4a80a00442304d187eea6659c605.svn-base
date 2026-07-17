package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LdpGracefulRestart;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.LspTriggerPolicy;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TunnelMode;
import com.nettom.ace.ucmdb.domain.model.network.threeg.EthernetSwitch;

@Entity
@Table(name = "ETHERNET_SWITCHES_VW")
public class InvEthernetSwitch extends InvNode{

	private static final long serialVersionUID = -5333988158473977382L;
	
	private VCMapping ethVCMapping;
	private Float multiplexingRatio;
	private MultiplexingMode multiplexingMode = MultiplexingMode.MULTIPLEXING_PER_COS;
	private Long af11MuxRatio;
	private Long af12MuxRatio;
	private Long beMuxRatio;
	private Boolean ethOverMlppp;
	
	private Boolean routingTableAbility;
	private Boolean staticRoutingAbility;
	private Boolean ospfRoutingAbility;
	private Boolean isisRoutingAbility;
	
	private Boolean enablePW;
	private String ethernetSwitchTypeId;
	private Boolean applyMux;
	private Float muxParam1;
	private Float muxParam2;
	private Boolean isTunnelNode;
	private Float totalPower;
	private Float powerThreShold;
	private String lsrId;
	private LspTriggerPolicy lspTriggerPolicy;
	private String bgpIp;
	private String prefixListId;
	private TunnelMode tunnelMode;
	private String md5Password;
	private LdpGracefulRestart ldpGracefulRestart;
	private Long maxe1Vc12CrossConnection;
	private Long maxVc3CrossConnection;
	private Long maxVc4CrossConnection;
	private String manufacturerName;
 
	@Id
	@Column(name = "ethernetswitchid")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Ethernet Switch Name", order = 1)
	@Column(name = "Name", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "Ethernet Switch ID", order = 0)
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	@Override
	@PropertyUI(displayName = "Ethernet Switch Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		// TODO Auto-generated method stub
		return super.getTypeName();
	}
	
	@PropertyUI(displayName = "Eth Vc Mapping", order = 4)
	@Column(name = "ETH_VC_Mapping")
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
	
	@PropertyUI(displayName = "Has Routing Table", order = 7)
	@Column(name = "ROUTINGTABLEABILITY")
	public Boolean getRoutingTableAbility() {
		return routingTableAbility;
	}
	
	@PropertyUI(displayName = "Has Static Protocol", order = 8)
	@Column(name = "STATICROUTINGABILITY")
	public Boolean getStaticRoutingAbility() {
		return staticRoutingAbility;
	}
	
	@PropertyUI(displayName = "Has OSPF Protocol", order = 9)
	@Column(name = "OspfRoutingAbility")
	public Boolean getOspfRoutingAbility() {
		return ospfRoutingAbility;
	}
	
	@PropertyUI(displayName = "Has ISIS Protocol", order = 10)
	@Column(name = "IsisRoutingAbility")
	public Boolean getIsisRoutingAbility() {
		return isisRoutingAbility;
	}
	
	@PropertyUI(displayName = "Is TunnelNode", order = 11)
	@Column(name = "IsTunnelNode")
	public Boolean getIsTunnelNode() {
		return isTunnelNode;
	}
	
	@Override
	@PropertyUI(displayName = "Status", order = 12)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}
	
	@PropertyUI(displayName = "Total power", order = 13)
	public Float getTotalPower() {
		return totalPower;
	}
	
	@PropertyUI(displayName = "Power Threshold percentage", order = 14)
	public Float getPowerThreShold() {
		return powerThreShold;
	}
	
	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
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
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}
	
	
	@Column(name = "MultiplexingMode")
	public MultiplexingMode getMultiplexingMode() {
		return multiplexingMode != null ? multiplexingMode : MultiplexingMode.MULTIPLEXING_PER_COS;
	}
	
	public void setMultiplexingMode(MultiplexingMode multiplexingMode) {
		this.multiplexingMode = multiplexingMode;
	}
	
	
	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}

	public Float getMultiplexingRatio() {
		return multiplexingRatio;
	}

	public void setMultiplexingRatio(Float multiplexingRatio) {
		this.multiplexingRatio = multiplexingRatio;
	}

	public Long getAf11MuxRatio() {
		return af11MuxRatio;
	}

	public void setAf11MuxRatio(Long af11MuxRatio) {
		this.af11MuxRatio = af11MuxRatio;
	}

	public Long getAf12MuxRatio() {
		return af12MuxRatio;
	}

	public void setAf12MuxRatio(Long af12MuxRatio) {
		this.af12MuxRatio = af12MuxRatio;
	}

	public Long getBeMuxRatio() {
		return beMuxRatio;
	}

	public void setBeMuxRatio(Long beMuxRatio) {
		this.beMuxRatio = beMuxRatio;
	}

	public Boolean getEthOverMlppp() {
		return ethOverMlppp;
	}

	public void setEthOverMlppp(Boolean ethOverMlppp) {
		this.ethOverMlppp = ethOverMlppp;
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

	public Boolean getEnablePW() {
		return enablePW;
	}

	public void setEnablePW(Boolean enablePW) {
		this.enablePW = enablePW;
	}

	public String getEthernetSwitchTypeId() {
		return ethernetSwitchTypeId;
	}

	public void setEthernetSwitchTypeId(String ethernetSwitchTypeId) {
		this.ethernetSwitchTypeId = ethernetSwitchTypeId;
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


	public void setIsTunnelNode(Boolean isTunnelNode) {
		this.isTunnelNode = isTunnelNode;
	}


	public void setTotalPower(Float totalPower) {
		this.totalPower = totalPower;
	}

	public void setPowerThreShold(Float powerThreShold) {
		this.powerThreShold = powerThreShold;
	}

	public String getLsrId() {
		return lsrId;
	}

	public void setLsrId(String lsrId) {
		this.lsrId = lsrId;
	}

	public LspTriggerPolicy getLspTriggerPolicy() {
		return lspTriggerPolicy;
	}

	public void setLspTriggerPolicy(LspTriggerPolicy lspTriggerPolicy) {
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

	public TunnelMode getTunnelMode() {
		return tunnelMode;
	}

	public void setTunnelMode(TunnelMode tunnelMode) {
		this.tunnelMode = tunnelMode;
	}

	public String getMd5Password() {
		return md5Password;
	}

	public void setMd5Password(String md5Password) {
		this.md5Password = md5Password;
	}

	public LdpGracefulRestart getLdpGracefulRestart() {
		return ldpGracefulRestart;
	}

	public void setLdpGracefulRestart(LdpGracefulRestart ldpGracefulRestart) {
		this.ldpGracefulRestart = ldpGracefulRestart;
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

	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return manufacturerName;
	}

	@Override
	@Column(name="ethernetswitchtypeid")
	public String getTypeId() {
		return super.getTypeId();
	}
	
	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	public EthernetSwitch toEthernetSwitch() {
		EthernetSwitch ethernetSwitch = new EthernetSwitch();
		ethernetSwitch.setId(getId());
		ethernetSwitch.setVersionId(getVersionId());
		ethernetSwitch.setChangedate(getChangedate());
		ethernetSwitch.setChangedby(getChangedby());
		ethernetSwitch.setExternalCode(getExternalCode());
		ethernetSwitch.setInsertBy(getInsertBy());
		ethernetSwitch.setInsertdate(getInsertdate());
		ethernetSwitch.setName(getName());
		ethernetSwitch.setNetStatus(getNetStatus());
		ethernetSwitch.setObjectId(getObjectId());
		ethernetSwitch.setOperator(getOperator());
		ethernetSwitch.setProvisionedDate(getProvisionedDate());
		ethernetSwitch.setSubNetStatus(getSubNetStatus());
		ethernetSwitch.setType(getTypeId());
		ethernetSwitch.setSite(getSiteId());
		ethernetSwitch.setAf11MuxRatio(getAf11MuxRatio());
		ethernetSwitch.setAf12MuxRatio(getAf12MuxRatio());
		ethernetSwitch.setApplyMux(getApplyMux());
		ethernetSwitch.setBeMuxRatio(getBeMuxRatio());
		ethernetSwitch.setBgpIp(getBgpIp());
		ethernetSwitch.setEnablePW(getEnablePW());
		ethernetSwitch.setEthOverMlppp(getEthOverMlppp());
		ethernetSwitch.setEthVCMapping(getEthVCMapping());
		ethernetSwitch.setIsisRoutingAbility(getIsisRoutingAbility());
		ethernetSwitch.setIsTunnelNode(getIsTunnelNode());
		ethernetSwitch.setLsrId(getLsrId());
		ethernetSwitch.setMaxE1Vc12CrossConnection(getMaxe1Vc12CrossConnection());
		ethernetSwitch.setMaxVc3CrossConnection(getMaxVc3CrossConnection());
		ethernetSwitch.setMaxVc4CrossConnection(getMaxVc4CrossConnection());
		ethernetSwitch.setMd5Password(getMd5Password());
		ethernetSwitch.setMultiplexingMode(getMultiplexingMode());
		ethernetSwitch.setMultiplexingRatio(getMultiplexingRatio());
		ethernetSwitch.setMuxParam1(getMuxParam1());
		ethernetSwitch.setMuxParam2(getMuxParam2());
		ethernetSwitch.setOspfRoutingAbility(getOspfRoutingAbility());
		ethernetSwitch.setPowerThreshold(getPowerThreShold());
		ethernetSwitch.setPrefixListId(getPrefixListId());
		ethernetSwitch.setRoutingTableAbility(getRoutingTableAbility());
		ethernetSwitch.setStaticRoutingAbility(getStaticRoutingAbility());
		ethernetSwitch.setTotalPower(getTotalPower());
		ethernetSwitch.setLdpGracefulRestart(getLdpGracefulRestart());
		ethernetSwitch.setLspTriggerPolicy(getLspTriggerPolicy());
		ethernetSwitch.setTunnelMode(getTunnelMode());
		return ethernetSwitch;
	}

}
