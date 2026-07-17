package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterConnector;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction;

@Entity
@Table(name = "ROUTEMAP")
public class RouteMap extends NepObject {

	private static final long serialVersionUID = 1L;

	public enum RouteMapCriteria {
		MATCH(1), SET(2), UNKNOWN(-1);

		private int value;

		RouteMapCriteria(int value) {
			this.value = value;
		}

		public int toInt() {
			return value;
		}

		public String toString() {
			switch (this) {
			case MATCH:
				return "MATCH";
			case SET:
				return "SET";
			default:
				return "UNKNOWN";
			}

		}
	}

	public enum RouteMapCostType {
		empty, external, internal, type1, type2;

		public String toString() {
			switch (this) {
			case external:
				return "external";
			case internal:
				return "internal";
			case type1:
				return "type-1";
			case type2:
				return "type-2";
			case empty:
				return "";
			}
			return "";
		}
	}

	private String nodeId;
	private String identifier;
	private IpAction action;
	private Integer sequence;
	private DataStatus status;
	private RouteMapCriteria criteria;
	private String nextHopIp;
	private String versionId;
	private String description;
	protected ImporterConnector importerConnector;

	private Integer preference;
	private Long localPreference;
	private Character costSign;
	private Long costValue;
	private String community;
	private RouteMapCostType costType;
	private String ip;
	private String commandLine;
	private Boolean auto;
	private String dumpsScript;
	private String extendedCommunity;

	@Transient
	public ImporterConnector getImporterConnector() {
		return importerConnector;
	}

	public void setImporterConnector(ImporterConnector importerConnector) {
		this.importerConnector = importerConnector;
	}

	@Column(name = "routemapid")
	@Id
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "nodeid")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "identifier")
	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}

	@Column(name = "action")
	@Enumerated(EnumType.STRING)
	public IpAction getAction() {
		return action;
	}

	public void setAction(IpAction action) {
		this.action = action;
	}

	@Column(name = "sequence")
	public Integer getSequence() {
		return sequence;
	}

	public void setSequence(Integer sequence) {
		this.sequence = sequence;
	}

	@Column(name = "status")
	@Enumerated(EnumType.STRING)
	public DataStatus getStatus() {
		return status;
	}

	public void setStatus(DataStatus status) {
		this.status = status;
	}

	@Column(name = "criteria")
	@Enumerated(EnumType.STRING)
	public RouteMapCriteria getCriteria() {
		return criteria;
	}

	public void setCriteria(RouteMapCriteria criteria) {
		this.criteria = criteria;
	}

	@Column(name = "nexthopip")
	public String getNextHopIp() {
		return nextHopIp;
	}

	public void setNextHopIp(String nextHopIp) {
		this.nextHopIp = nextHopIp;
	}

	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return getIdentifier();
	}

	@Column(name = "preference")
	public Integer getPreference() {
		return preference;
	}

	public void setPreference(Integer preference) {
		this.preference = preference;
	}

	@Column(name = "localpreference")
	public Long getLocalPreference() {
		return localPreference;
	}

	public void setLocalPreference(Long localPreference) {
		this.localPreference = localPreference;
	}

	@Column(name = "costsign")
	public Character getCostSign() {
		return costSign;
	}

	public void setCostSign(Character costSign) {
		this.costSign = costSign;
	}

	@Column(name = "costvalue")
	public Long getCostValue() {
		return costValue;
	}

	public void setCostValue(Long costValue) {
		this.costValue = costValue;
	}

	@Column(name = "community")
	public String getCommunity() {
		return community;
	}

	public void setCommunity(String community) {
		this.community = community;
	}

	@Column(name = "costtype")
	public RouteMapCostType getCostType() {
		return costType;
	}

	public void setCostType(RouteMapCostType costType) {
		this.costType = costType;
	}

	@Column(name = "ip")
	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	@Column(name = "CommandLine", nullable = true)
	@Lob
	public String getCommandLine() {
		return commandLine;
	}

	public void setCommandLine(String text) {
		this.commandLine = text;
	}

	@Column(name = "isAuto")
	public Boolean getAuto() {
		return auto;
	}

	public void setAuto(Boolean isAuto) {
		this.auto = isAuto;
	}

	@Column(name = "DUMPS_SCRIPT")
	@Lob
	public String getDumpsScript() {
		return dumpsScript;
	}

	public void setDumpsScript(String dumpsScript) {
		this.dumpsScript = dumpsScript;
	}

	@Column(name = "Extended_Community")
	public String getExtendedCommunity() {
		return extendedCommunity;
	}

	public void setExtendedCommunity(String extendedCommunity) {
		this.extendedCommunity = extendedCommunity;
	}

}
