package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;

@Entity
@Table(name = "WDM_VW")
public class InvWdm extends InvNode {

	private static final long serialVersionUID = 1001870568874428006L;

	private Boolean routingTableAbility = false;
	private Boolean staticRoutingAbility = false;
	private Boolean ospfRoutingAbility = false;
	private Boolean isisRoutingAbility = false;
	private Boolean isAutoCreated = false;
	private Boolean isTunnelNode;
	private Long maxe1Vc12CrossConnection;
	private Long maxVc3CrossConnection;
	private Long maxVc4CrossConnection;
	private Long maxMbpsSwitching;
	private String domainId;

	private Map<String, SignalFlow> signalFlows;

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Id
	@Column(name = "WDMID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Wdm Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "WDM ID", order = 0)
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

	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	@Override
	@PropertyUI(displayName = "Wdm Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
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
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@PropertyUI(displayName = "Has Routing Table", order = 6)
	public Boolean getRoutingTableAbility() {
		return routingTableAbility;
	}

	@PropertyUI(displayName = "Has Static Protocol", order = 7)
	public Boolean getStaticRoutingAbility() {
		return staticRoutingAbility;
	}

	@PropertyUI(displayName = "Has OSPF Protocol", order = 8)
	public Boolean getOspfRoutingAbility() {
		return ospfRoutingAbility;
	}

	@PropertyUI(displayName = "Has ISIS Protocol", order = 9)
	public Boolean getIsisRoutingAbility() {
		return isisRoutingAbility;
	}

	@PropertyUI(displayName = "Is Tunnel Node", order = 10)
	public Boolean getIsTunnelNode() {
		return isTunnelNode;
	}

	@Override
	@PropertyUI(displayName = "Status", order = 11)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}

	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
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

	public void setIsTunnelNode(Boolean isTunnelNode) {
		this.isTunnelNode = isTunnelNode;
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

	public Long getMaxMbpsSwitching() {
		return maxMbpsSwitching;
	}

	public void setMaxMbpsSwitching(Long maxMbpsSwitching) {
		this.maxMbpsSwitching = maxMbpsSwitching;
	}

	@Column(name = "DOMAIN_ID")
	public String getDomainId() {
		return domainId;
	}

	public void setDomainId(String domainId) {
		this.domainId = domainId;
	}

	@Transient
	@Override
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.WDM;
	}

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	@Column(name = "WDMTYPEID")
	@Override
	public String getTypeId() {
 		return this.typeId;
	}
	@Transient
	@XmlTransient
	public Map<String, SignalFlow> getSignalFlows() {
		return signalFlows;
	}

	public void setSignalFlows(Map<String, SignalFlow> signalFlows) {
		this.signalFlows = signalFlows;
	}

	@Column(name = "MANUFACTURER_NAME")
	@Override
	public String getManufacturerName() {
		return super.getManufacturerName();
	}

}
