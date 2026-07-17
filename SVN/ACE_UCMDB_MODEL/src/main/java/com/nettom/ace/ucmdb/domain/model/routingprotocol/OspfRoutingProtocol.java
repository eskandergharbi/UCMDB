package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Vector;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "OSPFROUTINGPROTOCOL")
public class OspfRoutingProtocol extends RoutingProtocol implements CommandLineProtocol {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String versionId;
	private Integer processId;

	private boolean asbr;
	private String vpn;
	private String silentInterface;

	private Boolean bfdEnable;
	private Integer bfdMinRxInterval;
	private Integer bfdMinTxInterval;
	private Integer bfdDetectMultipler;
	private Boolean bfdFrrBinding;

	private Boolean defaultRouteAdvEnable;
	private DefaultRouteAdvLsa defaultRouteAdvLsa;
	private Integer defaultRouteAdvCost;
	private Integer defaultRouteAdvType;
	private String defaultRouteAdvPolicy;
	private Boolean defaultRouteAdvMatchAny;
	private Boolean defaultRouteAdvSummary;

	private ImportRouteProtocol importRouteProtocol;
	private Long importRouteProcessId;
	private Integer importRouteCost;
	private Integer importRouteType;
	private Long importRouteTag;
	private String importRoutePolicy;

	private Integer spfSceduleInterval;
	private Integer spfSceduleMaxInterval;
	private Integer spfSceduleStartInterval;
	private Integer spfSceduleHoldInterval;
	private Integer spfSceduleMillisecond;

	private Boolean lsaOriginateEnable;
	private Integer lsaOriginateMaxInterval;
	private Integer lsaOriginateStartInterval;
	private Integer lsaOriginateHoldInterval;
	private Integer lsaOriginateOtherType;

	private Integer lsaArrivalInterval;
	private Integer lsaArrivalMaxInterval;
	private Integer lsaArrivalStartInterval;
	private Integer lsaArrivalHoldInterval;

	private Boolean gracefulRestartEnabled;
	private Integer gracefulRestartPeriod;

	private Boolean gracefulRestartPlannedOnly;
	private Boolean gracefulRestartPartial;

	private String commandLine;

	private String routerId;
	private Boolean opaqueCapability;

	private Set<OspfNextHop> ospfNextHops = new HashSet<>();
	private Set<OspfEntries> ospfEntries = new HashSet<>();
	private Set<OspfCommand> ospfCommands = new HashSet<>();

	public enum ImportRouteProtocol {
		Limit, BGP, Direct, UNR, RIP, Static, ISIS, OSPF;

		public String toString() {
			switch (this) {
			case Limit:
				return "Limit";
			case BGP:
				return "BGP";
			case Direct:
				return "Direct";
			case UNR:
				return "UNR";
			case RIP:
				return "RIP";
			case Static:
				return "Static";
			case ISIS:
				return "ISIS";
			default:
				break;
			}
			return "OSPF";
		}

		public static Vector<ImportRouteProtocol> getImportRouteProtocols() {
			Vector<ImportRouteProtocol> protocols = new Vector<ImportRouteProtocol>();
			protocols.addElement(Limit);
			protocols.addElement(BGP);
			protocols.addElement(Direct);
			protocols.addElement(UNR);
			protocols.addElement(RIP);
			protocols.addElement(Static);
			protocols.addElement(ISIS);
			protocols.addElement(OSPF);
			return protocols;
		}
	}

	public enum DefaultRouteAdvLsa {
		Always, PermitCalculateOther;

		public String toString() {
			switch (this) {
			case Always:
				return "Always";

			default:
				break;
			}
			return "Permit-calculate-other";
		}

		public static Vector<DefaultRouteAdvLsa> getDefaultRouteAdvLsas() {
			Vector<DefaultRouteAdvLsa> protocols = new Vector<DefaultRouteAdvLsa>();
			protocols.addElement(Always);
			protocols.addElement(PermitCalculateOther);
			return protocols;
		}
	}

	/** Default Constructor */
	public OspfRoutingProtocol() {
		super();
	}

	/** Minimal Constructor */
	public OspfRoutingProtocol(String id) {
		super(id);
	}

	public OspfRoutingProtocol(String routerId, String nodeId, PossibleNodeType nodeType, Integer processId) {
		super(nodeId, nodeType);
		this.processId = processId;
		this.routerId = routerId;
	}

	@Column(name = "VersionId", nullable = false)
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NodeType", nullable = false)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "NodeId", nullable = false)
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "ProcessId", nullable = false)
	@PropertyUI(displayName = "Process ID", order = 0)
	public Integer getProcessId() {
		return processId;
	}

	public void setProcessId(Integer processId) {
		this.processId = processId;
	}

	@Id
	@Column(name = "OSPFID")
	public String getId() {
		return super.getId();
	}

	public void setId(String id) {

		super.setId(id);
	}

	@Column(name = "ISASBR")
	public boolean getAsbr() {
		return asbr;
	}

	public void setAsbr(boolean isAsbr) {
		this.asbr = isAsbr;
	}

	@Transient
	public String toString() {
		StringBuffer key = new StringBuffer();
		key.append(processId);
		if (getVpn() != null && !getVpn().isEmpty()) {
			key.append(" vpn-instance ");
			key.append(getVpn());
		}

		if (getRouterId() != null && !getRouterId().isEmpty()) {
			key.append(" router-id ");
			key.append(getRouterId());
		}
		return key.toString();
		// return processId + "";
	}

	@Column(name = "Vpn")
	public String getVpn() {
		return vpn;
	}

	public void setVpn(String vpn) {
		this.vpn = vpn;
	}

	@Column(name = "SilentInterface")
	@Lob
	public String getSilentInterface() {
		return silentInterface;
	}

	public void setSilentInterface(String silentInterface) {
		this.silentInterface = silentInterface;
	}

	@Column(name = "BfdEnable")
	public Boolean getBfdEnable() {
		return bfdEnable;
	}

	public void setBfdEnable(Boolean bfdEnable) {
		this.bfdEnable = bfdEnable;
	}

	@Column(name = "BfdMinRxInterval")
	public Integer getBfdMinRxInterval() {
		return bfdMinRxInterval;
	}

	public void setBfdMinRxInterval(Integer bfdMinRxInterval) {
		this.bfdMinRxInterval = bfdMinRxInterval;
	}

	@Column(name = "BfdMinTxInterval")
	public Integer getBfdMinTxInterval() {
		return bfdMinTxInterval;
	}

	public void setBfdMinTxInterval(Integer bfdMinTxInterval) {
		this.bfdMinTxInterval = bfdMinTxInterval;
	}

	@Column(name = "BfdDetectMultipler")
	public Integer getBfdDetectMultipler() {
		return bfdDetectMultipler;
	}

	public void setBfdDetectMultipler(Integer bfdDetectMultipler) {
		this.bfdDetectMultipler = bfdDetectMultipler;
	}

	@Column(name = "BfdFrrBinding")
	public Boolean getBfdFrrBinding() {
		return bfdFrrBinding;
	}

	public void setBfdFrrBinding(Boolean bfdFrrBinding) {
		this.bfdFrrBinding = bfdFrrBinding;
	}

	@Column(name = "DefaultRouteAdvEnable")
	public Boolean getDefaultRouteAdvEnable() {
		return defaultRouteAdvEnable;
	}

	public void setDefaultRouteAdvEnable(Boolean defaultRouteAdvEnable) {
		this.defaultRouteAdvEnable = defaultRouteAdvEnable;
	}

	@Column(name = "DefaultRouteAdvLsa")
	@Enumerated(EnumType.STRING)
	public DefaultRouteAdvLsa getDefaultRouteAdvLsa() {
		return defaultRouteAdvLsa;
	}

	public void setDefaultRouteAdvLsa(DefaultRouteAdvLsa defaultRouteAdvLsa) {
		this.defaultRouteAdvLsa = defaultRouteAdvLsa;
	}

	@Column(name = "DefaultRouteAdvCost")
	public Integer getDefaultRouteAdvCost() {
		return defaultRouteAdvCost;
	}

	public void setDefaultRouteAdvCost(Integer defaultRouteAdvCost) {
		this.defaultRouteAdvCost = defaultRouteAdvCost;
	}

	@Column(name = "DefaultRouteAdvType")
	public Integer getDefaultRouteAdvType() {
		return defaultRouteAdvType;
	}

	public void setDefaultRouteAdvType(Integer defaultRouteAdvEnableType) {
		this.defaultRouteAdvType = defaultRouteAdvEnableType;
	}

	@Column(name = "DefaultRouteAdvPolicy")
	public String getDefaultRouteAdvPolicy() {
		return defaultRouteAdvPolicy;
	}

	public void setDefaultRouteAdvPolicy(String defaultRouteAdvPolicy) {
		this.defaultRouteAdvPolicy = defaultRouteAdvPolicy;
	}

	@Column(name = "DefaultRouteAdvMatchAny")
	public Boolean getDefaultRouteAdvMatchAny() {
		return defaultRouteAdvMatchAny;
	}

	public void setDefaultRouteAdvMatchAny(Boolean defaultRouteAdvMatchAny) {
		this.defaultRouteAdvMatchAny = defaultRouteAdvMatchAny;
	}

	@Column(name = "DefaultRouteAdvSummary")
	public Boolean getDefaultRouteAdvSummary() {
		return defaultRouteAdvSummary;
	}

	public void setDefaultRouteAdvSummary(Boolean defaultRouteAdvSummary) {
		this.defaultRouteAdvSummary = defaultRouteAdvSummary;
	}

	@Column(name = "ImportRouteProtocol")
	@Enumerated(EnumType.STRING)
	public ImportRouteProtocol getImportRouteProtocol() {
		return importRouteProtocol;
	}

	public void setImportRouteProtocol(ImportRouteProtocol importRouteProtocol) {
		this.importRouteProtocol = importRouteProtocol;
	}

	@Column(name = "SpfSceduleInterval")
	public Integer getSpfSceduleInterval() {
		return spfSceduleInterval;
	}

	public void setSpfSceduleInterval(Integer spfSceduleInterval) {
		this.spfSceduleInterval = spfSceduleInterval;
	}

	@Column(name = "SpfSceduleMaxInterval")
	public Integer getSpfSceduleMaxInterval() {
		return spfSceduleMaxInterval;
	}

	public void setSpfSceduleMaxInterval(Integer spfSceduleMaxInterval) {
		this.spfSceduleMaxInterval = spfSceduleMaxInterval;
	}

	@Column(name = "SpfSceduleStartInterval")
	public Integer getSpfSceduleStartInterval() {
		return spfSceduleStartInterval;
	}

	public void setSpfSceduleStartInterval(Integer spfSceduleStartInterval) {
		this.spfSceduleStartInterval = spfSceduleStartInterval;
	}

	@Column(name = "SpfSceduleHoldInterval")
	public Integer getSpfSceduleHoldInterval() {
		return spfSceduleHoldInterval;
	}

	public void setSpfSceduleHoldInterval(Integer spfSceduleHoldInterval) {
		this.spfSceduleHoldInterval = spfSceduleHoldInterval;
	}

	@Column(name = "SpfSceduleMillisecond")
	public Integer getSpfSceduleMillisecond() {
		return spfSceduleMillisecond;
	}

	public void setSpfSceduleMillisecond(Integer spfSceduleMillisecond) {
		this.spfSceduleMillisecond = spfSceduleMillisecond;
	}

	@Column(name = "GracefulRestartPeriod")
	public Integer getGracefulRestartPeriod() {
		return gracefulRestartPeriod;
	}

	public void setGracefulRestartPeriod(Integer gracefulRestartPeriod) {
		this.gracefulRestartPeriod = gracefulRestartPeriod;
	}

	@Column(name = "GracefulRestartPlannedOnly")
	public Boolean getGracefulRestartPlannedOnly() {
		return gracefulRestartPlannedOnly;
	}

	public void setGracefulRestartPlannedOnly(Boolean gracefulRestartPlannedOnly) {
		this.gracefulRestartPlannedOnly = gracefulRestartPlannedOnly;
	}

	@Column(name = "GracefulRestartPartial")
	public Boolean getGracefulRestartPartial() {
		return gracefulRestartPartial;
	}

	public void setGracefulRestartPartial(Boolean gracefulRestartPartial) {
		this.gracefulRestartPartial = gracefulRestartPartial;
	}

	@Column(name = "LsaOriginateEnable")
	public Boolean getLsaOriginateEnable() {
		return lsaOriginateEnable;
	}

	public void setLsaOriginateEnable(Boolean lsaOriginateEnable) {
		this.lsaOriginateEnable = lsaOriginateEnable;
	}

	@Column(name = "LsaOriginateMaxInterval")
	public Integer getLsaOriginateMaxInterval() {
		return lsaOriginateMaxInterval;
	}

	public void setLsaOriginateMaxInterval(Integer lsaOriginateMaxInterval) {
		this.lsaOriginateMaxInterval = lsaOriginateMaxInterval;
	}

	@Column(name = "LsaOriginateStartInterval")
	public Integer getLsaOriginateStartInterval() {
		return lsaOriginateStartInterval;
	}

	public void setLsaOriginateStartInterval(Integer lsaOriginateStartInterval) {
		this.lsaOriginateStartInterval = lsaOriginateStartInterval;
	}

	@Column(name = "LsaOriginateHoldInterval")
	public Integer getLsaOriginateHoldInterval() {
		return lsaOriginateHoldInterval;
	}

	public void setLsaOriginateHoldInterval(Integer lsaOriginateHoldInterval) {
		this.lsaOriginateHoldInterval = lsaOriginateHoldInterval;
	}

	@Column(name = "LsaOriginateOtherType")
	public Integer getLsaOriginateOtherType() {
		return lsaOriginateOtherType;
	}

	public void setLsaOriginateOtherType(Integer lsaOriginateOtherType) {
		this.lsaOriginateOtherType = lsaOriginateOtherType;
	}

	@Column(name = "LsaArrivalInterval")
	public Integer getLsaArrivalInterval() {
		return lsaArrivalInterval;
	}

	public void setLsaArrivalInterval(Integer lsaArrivalInterval) {
		this.lsaArrivalInterval = lsaArrivalInterval;
	}

	@Column(name = "LsaArrivalStartInterval")
	public Integer getLsaArrivalStartInterval() {
		return lsaArrivalStartInterval;
	}

	public void setLsaArrivalStartInterval(Integer lsaArrivalStartInterval) {
		this.lsaArrivalStartInterval = lsaArrivalStartInterval;
	}

	@Column(name = "LsaArrivalHoldInterval")
	public Integer getLsaArrivalHoldInterval() {
		return lsaArrivalHoldInterval;
	}

	public void setLsaArrivalHoldInterval(Integer lsaArrivalHoldInterval) {
		this.lsaArrivalHoldInterval = lsaArrivalHoldInterval;
	}

	@Column(name = "LsaArrivalMaxInterval")
	public Integer getLsaArrivalMaxInterval() {
		return lsaArrivalMaxInterval;
	}

	public void setLsaArrivalMaxInterval(Integer lsaArrivalMaxInterval) {
		this.lsaArrivalMaxInterval = lsaArrivalMaxInterval;
	}

	@Column(name = "ImportRouteProcessId")
	public Long getImportRouteProcessId() {
		return importRouteProcessId;
	}

	public void setImportRouteProcessId(Long importRouteProcessId) {
		this.importRouteProcessId = importRouteProcessId;
	}

	@Column(name = "ImportRouteCost")
	public Integer getImportRouteCost() {
		return importRouteCost;
	}

	public void setImportRouteCost(Integer importRouteCost) {
		this.importRouteCost = importRouteCost;
	}

	@Column(name = "ImportRouteType")
	public Integer getImportRouteType() {
		return importRouteType;
	}

	public void setImportRouteType(Integer importRouteType) {
		this.importRouteType = importRouteType;
	}

	@Column(name = "ImportRouteTag")
	public Long getImportRouteTag() {
		return importRouteTag;
	}

	public void setImportRouteTag(Long importRouteTag) {
		this.importRouteTag = importRouteTag;
	}

	@Column(name = "ImportRoutePolicy")
	public String getImportRoutePolicy() {
		return importRoutePolicy;
	}

	public void setImportRoutePolicy(String importRoutePolicy) {
		this.importRoutePolicy = importRoutePolicy;
	}

	@Column(name = "CommandLine")
	@Lob
	public String getCommandLine() {
		return commandLine;
	}

	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;
	}

	@Column(name = "RouterId")
	public String getRouterId() {
		return routerId;
	}

	public void setRouterId(String routerId) {
		this.routerId = routerId;
	}

	@Column(name = "opaqueCapability")
	public Boolean getOpaqueCapability() {
		return opaqueCapability;
	}

	public void setOpaqueCapability(Boolean opaqueCapability) {
		this.opaqueCapability = opaqueCapability;
	}

	@Transient
	public void copy(OspfRoutingProtocol ospfRouteProto) {
		setId(ospfRouteProto.getId());
		setNodeId(ospfRouteProto.getNodeId());
		setNodeType(ospfRouteProto.getNodeType());
		setProcessId(ospfRouteProto.getProcessId());
		setAsbr(ospfRouteProto.getAsbr());
		setVersionId(ospfRouteProto.getVersionId());
		setVpn(ospfRouteProto.getVpn());
		setRouterId(ospfRouteProto.getRouterId());
		setSilentInterface(ospfRouteProto.getSilentInterface());
		setBfdEnable(ospfRouteProto.getBfdEnable());
		setBfdMinRxInterval(ospfRouteProto.getBfdMinRxInterval());
		setBfdMinTxInterval(ospfRouteProto.getBfdMinTxInterval());
		setBfdDetectMultipler(ospfRouteProto.getBfdDetectMultipler());
		setBfdFrrBinding(ospfRouteProto.getBfdFrrBinding());
		setLsaArrivalInterval(ospfRouteProto.getLsaArrivalInterval());
		setLsaArrivalMaxInterval(ospfRouteProto.getLsaArrivalMaxInterval());
		setLsaArrivalStartInterval(ospfRouteProto.getLsaArrivalStartInterval());
		setLsaArrivalHoldInterval(ospfRouteProto.getLsaArrivalHoldInterval());
		setDefaultRouteAdvLsa(ospfRouteProto.getDefaultRouteAdvLsa());
		setDefaultRouteAdvCost(ospfRouteProto.getDefaultRouteAdvCost());
		setDefaultRouteAdvType(ospfRouteProto.getDefaultRouteAdvType());
		setDefaultRouteAdvPolicy(ospfRouteProto.getDefaultRouteAdvPolicy());
		setDefaultRouteAdvMatchAny(ospfRouteProto.getDefaultRouteAdvMatchAny());
		setDefaultRouteAdvSummary(ospfRouteProto.getDefaultRouteAdvSummary());
		setDefaultRouteAdvEnable(ospfRouteProto.getDefaultRouteAdvEnable());
		setImportRouteProtocol(ospfRouteProto.getImportRouteProtocol());
		setImportRouteProcessId(ospfRouteProto.getImportRouteProcessId());
		setImportRouteCost(ospfRouteProto.getImportRouteCost());
		setImportRouteType(ospfRouteProto.getImportRouteType());
		setImportRouteTag(ospfRouteProto.getImportRouteTag());
		setImportRoutePolicy(ospfRouteProto.getImportRoutePolicy());
		setSpfSceduleHoldInterval(ospfRouteProto.getSpfSceduleHoldInterval());
		setSpfSceduleInterval(ospfRouteProto.getSpfSceduleInterval());
		setSpfSceduleMaxInterval(ospfRouteProto.getSpfSceduleMaxInterval());
		setSpfSceduleMillisecond(ospfRouteProto.getSpfSceduleMillisecond());
		setSpfSceduleStartInterval(ospfRouteProto.getSpfSceduleStartInterval());
		setLsaOriginateEnable(ospfRouteProto.getLsaOriginateEnable());
		setLsaOriginateHoldInterval(ospfRouteProto.getLsaOriginateHoldInterval());
		setLsaOriginateMaxInterval(ospfRouteProto.getLsaOriginateMaxInterval());
		setLsaOriginateOtherType(ospfRouteProto.getLsaOriginateOtherType());
		setLsaOriginateStartInterval(ospfRouteProto.getLsaOriginateStartInterval());
		setGracefulRestartPartial(ospfRouteProto.getGracefulRestartPartial());
		setGracefulRestartPlannedOnly(ospfRouteProto.getGracefulRestartPlannedOnly());
		setGracefulRestartPeriod(ospfRouteProto.getGracefulRestartPeriod());
		setCommandLine(ospfRouteProto.getCommandLine());
		setGracefulRestartEnabled(ospfRouteProto.getGracefulRestartEnabled());
		setOpaqueCapability(ospfRouteProto.getOpaqueCapability());
		setDumpsScript(ospfRouteProto.getDumpsScript());
	}

	@Column(name = "GracefulRestartEnabled")
	public Boolean getGracefulRestartEnabled() {
		return gracefulRestartEnabled;
	}

	public void setGracefulRestartEnabled(Boolean gracefulRestartEnabled) {
		this.gracefulRestartEnabled = gracefulRestartEnabled;
	}

	@Transient
	public List<String> getSilentInterfaces() {
		List<String> interfacesList = new ArrayList<String>();
		if (getSilentInterface() != null) {
			String[] interfaces = getSilentInterface().split("\\|");
			interfacesList = Arrays.asList(interfaces);
		}
		return interfacesList;
	}

	@Override
	protected void computeImportableId() {
		String generatedId = "";
		if (nodeId != null) {
			generatedId += nodeId + "_";
		}
		if (nodeType != null) {
			generatedId += nodeType + "_";
		}
		if (nodeType != null) {
			generatedId += nodeType + "_";
		}
		if (processId != null) {
			generatedId += processId + "_";
		}
		if (vpn != null) {
			generatedId += vpn + "_";
		}
		generatedId += asbr + "_";
		setId(generatedId);
	}

	@Transient
	public Set<OspfNextHop> getOspfNextHops() {
		return ospfNextHops;
	}

	public void setOspfNextHops(Set<OspfNextHop> ospfNextHops) {
		this.ospfNextHops = ospfNextHops;
	}

	@Transient
	public Set<OspfEntries> getOspfEntries() {
		return ospfEntries;
	}

	public void setOspfEntries(Set<OspfEntries> ospfEntries) {
		this.ospfEntries = ospfEntries;
	}

	@Transient
	public Set<OspfCommand> getOspfCommands() {
		return ospfCommands;
	}

	public void setOspfCommands(Set<OspfCommand> ospfCommands) {
		this.ospfCommands = ospfCommands;
	}
}
