package com.nettom.ace.ucmdb.domain.model.view.network.threeg;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "ROUTER_VW")
public class InvRouter extends InvNode {

	private static final long serialVersionUID = 1L;
	private String name;
 	private Boolean isTunnelNode=false;
	private Float totalPower;
	private Float powerThreshold;
	private VCMapping ethVCMapping;
	private Float multiplexingRatio;
	private Float opticalMuxRatio;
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
    private String typeCategory ;
	private String manufacturer;
	private Long maxE1Vc12CrossConnection;
	private Long maxVc3CrossConnection;
	private Long maxVc4CrossConnection;
	private Float maxMbpsSwitching;
	
	public InvRouter() {
	}

	public InvRouter(String id, String name,String typeCategory, String manufacturer) {
		this.id = id;
		this.name = name;
		this.typeCategory = typeCategory;
		this.manufacturer = manufacturer;
	}
	public InvRouter(String id, String name,String typeCategory, String manufacturer,String objectId) {
		this.id = id;
		this.name = name;
		this.typeCategory = typeCategory;
		this.manufacturer = manufacturer;
		this.objectId= objectId;
	}
	
	
	@Column(name = "CATEGORY")
	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}
	
	@Id
	@Column(name = "ROUTERID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "ROUTERTYPEID")
	@XmlIDREF
	public String getTypeId() {
		return this.typeId;
	}

	public void setTypeId(String routerType) {
		this.typeId = routerType;
	}

	@PropertyUI(displayName = "Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}

	@PropertyUI(displayName = "Router ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}
	
	@Column(name= "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@PropertyUI(displayName = "Site Name", order = 12)
	@Column(name = "SITE_NAME", length = 100)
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

	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID")
	@Override
	public String getSiteObjectId() {
		return super.getSiteObjectId();
	}
	
	@Override
	public void setSiteObjectId(String siteObjectId) {
		super.setSiteObjectId(siteObjectId);
	}
	@PropertyUI(displayName = "Router Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return typeName;
	}


	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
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
	@PropertyUI(displayName = "Manufacturer", order = 7)
	@Column(name = "manufacturer_name")
	public String getManufacturer() {
		return manufacturer;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	@Column(name = "ETH_VC_Mapping")
	public VCMapping getEthVCMapping() {
		return ethVCMapping;
	}

	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}

	@Column(name = "MULTIPLEXINGRATIO")
	public Float getMultiplexingRatio() {
		return multiplexingRatio != null ? multiplexingRatio : 100f;
	}

	public void setMultiplexingRatio(Float multiplexingRatio) {
		this.multiplexingRatio = multiplexingRatio;
	}

	@Column(name = "OPTICALMUXRATIO")
	public Float getOpticalMuxRatio() {
		return opticalMuxRatio;
	}

	public void setOpticalMuxRatio(Float opticalMuxRatio) {
		this.opticalMuxRatio = opticalMuxRatio;
	}

	@Column(name = "AF11MUXRATIO")
	public Long getAf11MuxRatio() {
		return af11MuxRatio != null ? af11MuxRatio : 100;
	}

	public void setAf11MuxRatio(Long af11MuxRatio) {
		this.af11MuxRatio = af11MuxRatio;
	}

	@Column(name = "AF12MUXRATIO")
	public Long getAf12MuxRatio() {
		return af12MuxRatio != null ? af12MuxRatio : 100;
	}

	public void setAf12MuxRatio(Long af12MuxRatio) {
		this.af12MuxRatio = af12MuxRatio;
	}

	@Column(name = "AF11BWPRIORITY")
	public Long getAf11BwPriority() {
		return af11BwPriority != null ? af11BwPriority : 50;
	}

	public void setAf11BwPriority(Long af11BwPriority) {
		this.af11BwPriority = af11BwPriority;
	}

	@Column(name = "AF12BWPRIORITY")
	public Long getAf12BwPriority() {
		return af12BwPriority != null ? af12BwPriority : 30;
	}

	public void setAf12BwPriority(Long af12BwPriority) {
		this.af12BwPriority = af12BwPriority;
	}

	@Column(name = "MULTIPLEXINGMODE")
	public MultiplexingMode getMultiplexingMode() {
		return multiplexingMode != null ? multiplexingMode : MultiplexingMode.MULTIPLEXING_PER_COS;
	}

	public void setMultiplexingMode(MultiplexingMode multiplexingMode) {
		this.multiplexingMode = multiplexingMode;
	}

	@Column(name = "SWITCHINGPROVIDEREDGE")
	public Boolean isSwitchingProviderEdge() {
		return switchingProviderEdge != null ? switchingProviderEdge : false;
	}

	public void setSwitchingProviderEdge(Boolean switchingProviderEdge) {
		this.switchingProviderEdge = switchingProviderEdge;
	}

	@Column(name = "BEMUXRATIO")
	public Long getBeMuxRatio() {
		return beMuxRatio != null ? beMuxRatio : 100;
	}

	public void setBeMuxRatio(Long beMuxRatio) {
		this.beMuxRatio = beMuxRatio;
	}

	@Column(name = "BEBWPRIORITY")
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

	@Column(name = "ISAUTOCREATED")
	public Boolean getIsAutoCreated() {
		return isAutoCreated;
	}

	public void setIsAutoCreated(Boolean isAutoCreated) {
		this.isAutoCreated = isAutoCreated;
	}

	@Column(name = "ENABLEPW")
	public Boolean getEnablePW() {
		return enablePW != null ? enablePW : false;
	}

	public void setEnablePW(Boolean enablePW) {
		this.enablePW = enablePW;
	}

	@PropertyUI(displayName = "isTunnelNode", order = 8)
	@Column(name = "ISTUNNELNODE")
	public Boolean getIsTunnelNode() {
		return isTunnelNode;
	}

	public void setIsTunnelNode(Boolean isTunnelNode) {
		this.isTunnelNode = isTunnelNode;
	}

	@PropertyUI(displayName = "Total Power", order = 10)
	@Column(name = "TOTALPOWER")
	public Float getTotalPower() {
		return totalPower;
	}
	
	@Override
	@PropertyUI(displayName = "Status", order = 9)
	@Column(name = "NEPSTATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}
	@Override
	public void setNetStatusName(String netStatusName) {
		super.setNetStatusName(netStatusName);
	}

	public void setTotalPower(Float totalPower) {
		this.totalPower = totalPower;
	}

	@PropertyUI(displayName = "Power Threshold", order = 11)
	@Column(name = "POWERTHRESHOLD")
	public Float getPowerThreshold() {
		return powerThreshold;
	}

	public void setPowerThreshold(Float powerThreshold) {
		this.powerThreshold = powerThreshold;
	}
	
	
	@Override
	@Transient
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.Router;
	}
	
	@Column(name = "MAXE1VC12CROSSCONNECTION")
	public Long getMaxE1Vc12CrossConnection() {
		return maxE1Vc12CrossConnection;
	}
	
	@Column(name = "MAXVC3CROSSCONNECTION")
	public Long getMaxVc3CrossConnection() {
		return maxVc3CrossConnection;
	}
	
	@Column(name = "MAXVC4CROSSCONNECTION")
	public Long getMaxVc4CrossConnection() {
		return maxVc4CrossConnection;
	}
	
	@Column(name = "MAXMBPSSWITCHING")
	public Float getMaxMbpsSwitching() {
		return maxMbpsSwitching;
	}

	public void setMaxE1Vc12CrossConnection(Long maxE1Vc12CrossConnection) {
		this.maxE1Vc12CrossConnection = maxE1Vc12CrossConnection;
	}

	public void setMaxVc3CrossConnection(Long maxVc3CrossConnection) {
		this.maxVc3CrossConnection = maxVc3CrossConnection;
	}

	public void setMaxVc4CrossConnection(Long maxVc4CrossConnection) {
		this.maxVc4CrossConnection = maxVc4CrossConnection;
	}

	public void setMaxMbpsSwitching(Float maxMbpsSwitching) {
		this.maxMbpsSwitching = maxMbpsSwitching;
	}
	
	@Override
	@Column(name= "TYPE_MODEL")
	public String getTypeModel() {
		return super.getTypeModel();
	}
	
	
}
