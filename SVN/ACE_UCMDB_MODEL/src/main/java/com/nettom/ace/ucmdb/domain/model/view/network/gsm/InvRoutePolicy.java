package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IfMatchRouteMapCommand;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap.RouteMapCostType;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMap.RouteMapCriteria;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.RouteMapCommand;

@Entity
@Table(name = "UCMDB_ROUTEMAP_VW")
public class InvRoutePolicy extends NepObject{


	private static final long serialVersionUID = 2572904342739420326L;
	private String identifier;
	private Integer sequence;
	private String description;
	private String nextHopIp;
	private DataStatus status;
	private IpAction action;
	private RouteMapCriteria criteria;
	private Integer preference;
	private Long localPreference;
	private Long costValue;
	private String community;
	private RouteMapCostType costType;
	private String ip;
	private String extendedCommunity;
	private String ipPrefListNames;
	private String accessListIdentifiers;
	private String nodeId;
	private String versionId;
	private Character costSign;
	private String radioCommunity;
	private Set<RouteMapCommand> commands;
	private Set<IfMatchRouteMapCommand> ifMatchCommands;
	
	@Id
	@Column(name = "ROUTEMAPID")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@Override
	public void setId(String id) {
		// TODO Auto-generated method stub
		super.setId(id);
	}
	@PropertyUI(displayName = "Identifie", order = 0)
	@Column(name = "IDENTIFIER")
	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}
	
	@PropertyUI(displayName = "Sequence", order = 1)
	@Column(name = "SEQUENCE")
	public Integer getSequence() {
		return sequence;
	}

	public void setSequence(Integer sequence) {
		this.sequence = sequence;
	}
	
	@PropertyUI(displayName = "Description", order = 2)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	@PropertyUI(displayName = "Next Hop IP", order = 3)
	@Column(name = "NEXTHOPIP")
	public String getNextHopIp() {
		return nextHopIp;
	}

	public void setNextHopIp(String nextHopIp) {
		this.nextHopIp = nextHopIp;
	}
	
	
	@PropertyUI(displayName = "Action", order = 4)
	@Column(name = "ACTION")
	@Enumerated(EnumType.STRING)
	public IpAction getAction() {
		return action;
	}
	
	public void setAction(IpAction action) {
		this.action = action;
	}
	
	@PropertyUI(displayName = "Status", order = 5)
	@Column(name = "STATUS")
	@Enumerated(EnumType.STRING)
	public DataStatus getStatus() {
		return status;
	}
	
	public void setStatus(DataStatus status) {
		this.status = status;
	}
	
	@PropertyUI(displayName = "Criteria", order = 6)
	@Column(name = "CRITERIA")
	@Enumerated(EnumType.STRING)
	public RouteMapCriteria getCriteria() {
		return criteria;
	}
	
	public void setCriteria(RouteMapCriteria criteria) {
		this.criteria = criteria;
	}
	
	@PropertyUI(displayName = "Access Lists Identifiers", order = 7)
	@Column(name = "ACCESS_LIST_IDENTIFIERS")
	public String getAccessListIdentifiers() {
		return accessListIdentifiers;
	}

	public void setAccessListIdentifiers(String accessListIdentifiers) {
		this.accessListIdentifiers = accessListIdentifiers;
	}
	
	@PropertyUI(displayName = "IP Prefix Name", order = 8)
	@Column(name = "IP_PREF_LIST_NAMES")
	public String getIpPrefListNames() {
		return ipPrefListNames;
	}

	public void setIpPrefListNames(String ipPrefListNames) {
		this.ipPrefListNames = ipPrefListNames;
	}
	
	@PropertyUI(displayName = "Apply Preference", order = 9)
	@Column(name = "PREFERENCE")
	public Integer getPreference() {
		return preference;
	}

	public void setPreference(Integer preference) {
		this.preference = preference;
	}

	@PropertyUI(displayName = "Apply Local Preference", order = 10)
	@Column(name = "LOCALPREFERENCE")
	public Long getLocalPreference() {
		return localPreference;
	}

	public void setLocalPreference(Long localPreference) {
		this.localPreference = localPreference;
	}
	
	@PropertyUI(displayName = "Cost Sign", order = 11)
	@Column(name = "costsign")
	public Character getCostSign() {
		return costSign;
	}

	public void setCostSign(Character costSign) {
		this.costSign = costSign;
	}

	@PropertyUI(displayName = "Apply Cost", order = 12)
	@Column(name = "COSTVALUE")
	public Long getCostValue() {
		return costValue;
	}

	public void setCostValue(Long costValue) {
		this.costValue = costValue;
	}
	
	@PropertyUI(displayName = "Apply Community", order = 13)
	@Column(name = "COMMUNITY")
	public String getCommunity() {
		return community;
	}

	public void setCommunity(String community) {
		this.community = community;
	}

	@PropertyUI(displayName = "Apply Cost Type", order = 14)
	@Column(name = "COSTTYPE")
	public RouteMapCostType getCostType() {
		return costType;
	}

	public void setCostType(RouteMapCostType costType) {
		this.costType = costType;
	}

	@PropertyUI(displayName = "Apply Backup-Nexthop", order = 15)
	@Column(name = "IP")
	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	@PropertyUI(displayName = "Extended Community", order = 16)
	@Column(name = "EXTENDED_COMMUNITY")
	public String getExtendedCommunity() {
		return extendedCommunity;
	}

	public void setExtendedCommunity(String extendedCommunity) {
		this.extendedCommunity = extendedCommunity;
	}

	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Transient
	public String getRadioComminity() {
		return radioCommunity;
	}
	
	public void setRadioCommunity(String radioCommunity) {
		this.radioCommunity = radioCommunity;
	}
	
	@Transient
	public Set<RouteMapCommand> getRouteMapCommands() {
		return commands;
	}
	
	public void setRouteMapCommands(Set<RouteMapCommand> commands) {
		this.commands = commands;
	}
	
	@Transient
	public Set<IfMatchRouteMapCommand> getIfMatchRouteMapCommands() {
		return ifMatchCommands;
	}
	
	public void setIfMatchRouteMapCommands(Set<IfMatchRouteMapCommand> ifMatchCommands) {
		this.ifMatchCommands = ifMatchCommands;
	}
	
	@Transient
	public RouteMap toRouteMap() {
		RouteMap routeMap = new RouteMap();
		routeMap.setId(getId());
		routeMap.setNodeId(getNodeId());
		routeMap.setVersionId(getVersionId());
		routeMap.setAction(getAction());
		routeMap.setDescription(getDescription());
		routeMap.setIdentifier(getIdentifier());
		routeMap.setSequence(getSequence());
		routeMap.setStatus(getStatus());
		routeMap.setNextHopIp(getNextHopIp());
		routeMap.setCriteria(getCriteria());
		routeMap.setPreference(getPreference());
		routeMap.setLocalPreference(getLocalPreference());
		routeMap.setCostValue(getCostValue());
		routeMap.setCostType(getCostType());
		routeMap.setCommunity(getCommunity());
		routeMap.setIp(getIp());
		routeMap.setExtendedCommunity(getExtendedCommunity());
		return routeMap;
	}
}
