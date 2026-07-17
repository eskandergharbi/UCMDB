package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import java.util.Set;
import java.util.Vector;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IsisLevelIntoLevel;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "ISISROUTINGPROTOCOL")
public class IsisRoutingProtocol extends IgpRoutingProtocol implements CommandLineProtocol {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private Integer processId;
	private String vpn;
	private String routerId;
	private Boolean anyIs;
	private String nsap;
	private Boolean isNetUsed;
	private String subDomain;
	private UserTypes.PossibleIsisLevel possibleLevel = PossibleIsisLevel.L1L2;
	private Boolean gracefulRestartEnable;
	private Integer gracefulRestartInternalValue;
	private Boolean gracefulRestartSuppressSa;
	private CostStyle costStyle;
	private Boolean codeStyleRelaxSpfLimit;
	private Integer timerLspGenerationMaxInterval;
	private Long timerLspGenerationInitInterval;
	private Long timerLspGenerationIncrInterval;
	private PossibleIsisLevel timerLspGenerationLevel;
	private Integer flashFloodLspCount;
	private Integer flashFloodInterval;
	private PossibleIsisLevel flashFloodLevel;
	private Boolean bfdAllInterfaceEnabled;
	private Integer bfdAllInterfaceMinRxInterval;
	private Integer bfdAllInterfaceMinTxInterval;
	private Integer bfdAllInterfaceDetectMultip;
	private Boolean bfdAllInterfaceFrrBinding;
	private String isName;
	private Integer timerSpfMaxInterval;
	private Integer timerSpfInitInterval;
	private Integer timerSpfIncrInterval;
	private PossibleIsisLevel trafficEngLevel;
	private PasswordType areaAthModePWType;
	private String areaAthModePassword;
	private AuthenticationPasswordType areaAthModeAthPWType;
	private AuthenticationPacket areaAthModeAthPackets;
	private Boolean autoCostEnabled;
	private Long bandwidthReference;
	private Integer circuitCost;
	private PossibleIsisLevel circuitLevel;
	private Long circuitDefaultTag;
	private PossibleIsisLevel circuitDefaultLevel;
	private DefaultRouteAdvMethod defaultRouteAdvMethod;
	private String defaultRouteAdvPolicy;
	private Long defaultRouteAdvCost;
	private Long defaultRouteAdvTag;
	private PossibleIsisLevel defaultRouteAdvLevel;
	private Boolean defaultRouteAdvLearning;
	private String description;
	private PasswordType domainAthModePasswordType;
	private String domainAthModePassword;
	private AuthenticationPasswordType domainAthModeAthPasswordType;
	private AuthenticationPacket domainAthModeAthPackets;

	private Integer filterPolicyEXAclNumber;
	private String filterPolicyEXAclName;
	private String filterPolicyEXIpPrefixName;
	private String filterPolicyEXRoutePolicy;
	private FilterPolicyProtocol filterPolicyEXProtocol;
	private Integer filterPolicyEXProcessId;

	private Integer filterPolicyIMAclNumber;
	private String filterPolicyIMAclName;
	private String filterPolicyIMIpPrefixName;
	private String filterPolicyIMRoutePolicy;

	private Boolean frrEnable;
	private String frrRoutePolicy;

	private FilterPolicyProtocol importRouteProtocol;
	private Integer importRouteProcessId;
	private Boolean importRouteInheritCost;
	private Long importRouteCost;
	private CostType importRouteCostType;
	private Long importRouteTag;
	private String importRoutePolicy;
	private PossibleIsisLevel importRouteLevel;

	private Boolean localMtEnabled;
	private Integer localMtFilterAclNumber;
	private String localMtFilterAclName;
	private String localMtFilterAclIpName;
	private PossibleIsisLevel loopFreeAlternateLevel;
	private PossibleIsisLevel lspFragmentExtendLevel;
	private LspFragmentExtendMode lspFragmentExtendMode;
	private LspLenghtType lspLenghtType;
	private Integer lspLenghtMaxSize;
	private Integer maximumLoadBalancingNumber;

	private Set<IsisNextHop> nextHops;
	private Set<IsisPreference> isisPreferences;
	private PossibleIsisLevel prefixPriorityLevel;
	private PrefixPriority prefixPriority;
	private String prefixPriorityName;
	private Long prefixPriorityTag;

	private Boolean setOverLoadStartUp;
	private Integer setOverLoadTimeOut1;
	private Integer setOverLoadNbrSysId;
	private Integer setOverLoadTimeOut2;
	private Boolean setOverLoadWaitForBgp;
	private OverLoadAllow setOverLoadAllow;

	private Boolean snpAgentEnabled;
	private String snpAgentTrapName;
	private Boolean snpAgentIsisChang;
	private Boolean snpAgentIsisMisMatch;
	private Boolean snpAgentIsisAttempt;
	private Boolean snpAgentIsisAthFailure;
	private Boolean snpAgentIsisAthTypeFailure;
	private Boolean snpAgentIsisCorrupted;
	private Boolean snpAgentIsisDBOverLoad;
	private Boolean snpAgentIsisDlenMismatch;
	private Boolean snpAgentIsisLspTool;

	private Boolean snpAgentIsisManualAddress;

	private Boolean snpAgentIsisMaxAddress;

	private Boolean snpAgentIsisOrigLsp;

	private Boolean snpAgentIsisOwnLsp;

	private Boolean snpAgentIsisProtocolSupport;

	private Boolean snpAgentIsisRegected;

	private Boolean snpAgentIsisSequenceNumber;

	private Boolean snpAgentIsisVersionSkew;

	private Integer spfPriority;

	private Integer spfDurationTime;

	private String summaryIpAddress;

	private String summaryMask;

	private Boolean summaryAvoidFeedBack;

	private Boolean summaryGenerateNullRoute;

	private Long summaryTag;

	private PossibleIsisLevel summaryLevel;

	private Integer timerLspMaxAge;

	private Integer timerLspRefresh;

	private String virtualSystem;

	private Set<IsisCommand> commands;

	private IsisLevelIntoLevel importRouteIsisLevel;

	private Integer importRouteIsisAclNumber;

	private String importRouteIsisAclName;

	private String importRouteIsisIpPrefixName;

	private String importRouteIsisPolicy;

	private Long importRouteIsisTag;

	private String commandLine;

	private Boolean logPeerChangeEnabled;

	private String logPeerChange;

	private Boolean logPeerChangeTopology;

	private String versionId;

	public enum PrefixPriority {
		Critical, High, Medium, None;

		public String toString() {
			switch (this) {
			case Critical:
				return "Critical";
			case High:
				return "High";
			case None:
				return "";
			default:
				break;
			}
			return "Medium";
		}

		public static Vector<PrefixPriority> getLspLenghtTypes() {
			Vector<PrefixPriority> protocols = new Vector<PrefixPriority>();
			protocols.addElement(None);
			protocols.addElement(Critical);
			protocols.addElement(High);
			protocols.addElement(Medium);
			return protocols;
		}
	}

	public enum LspLenghtType {
		Originate, Received, None;

		public String toString() {
			switch (this) {
			case Originate:
				return "Originate";
			case Received:
				return "Received";
			case None:
				return "";
			default:
				break;
			}
			return "Received";
		}

		public static Vector<LspLenghtType> getLspLenghtTypes() {
			Vector<LspLenghtType> protocols = new Vector<LspLenghtType>();
			protocols.addElement(None);
			protocols.addElement(Originate);
			protocols.addElement(Received);
			return protocols;
		}
	}

	public enum LspFragmentExtendMode {
		Mode1, Mode2, None;

		public String toString() {
			switch (this) {
			case Mode1:
				return "Mode-1";
			case Mode2:
				return "Mode-2";
			default:
				return "";
			}
		}

		public static Vector<LspFragmentExtendMode> getLspFragmentExtendModes() {
			Vector<LspFragmentExtendMode> protocols = new Vector<LspFragmentExtendMode>();
			protocols.addElement(None);
			protocols.addElement(Mode1);
			protocols.addElement(Mode2);
			return protocols;
		}
	}

	public enum CostType {
		Internal, External, None;

		public String toString() {
			switch (this) {
			case Internal:
				return "Internal";
			case External:
				return "External";
			default:
				return "";
			}
		}

		public static Vector<CostType> getCostTypes() {
			Vector<CostType> protocols = new Vector<CostType>();
			protocols.addElement(None);
			protocols.addElement(Internal);
			protocols.addElement(External);
			return protocols;
		}
	}

	public enum OverLoadAllow {
		InterLevel, External, None;

		public String toString() {
			switch (this) {
			case InterLevel:
				return "InterLevel";
			case External:
				return "External";
			default:
				return "";
			}
		}

		public static Vector<OverLoadAllow> getOverLoadAllows() {
			Vector<OverLoadAllow> protocols = new Vector<OverLoadAllow>();
			protocols.addElement(None);
			protocols.addElement(InterLevel);
			protocols.addElement(External);
			return protocols;
		}
	}

	public enum FilterPolicyProtocol {
		Direct, BGP, UNR, RIP, Static, OSPF, None;

		public String toString() {
			switch (this) {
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
			case OSPF:
				return "OSPF";
			default:
				return "";
			}
		}

		public static Vector<FilterPolicyProtocol> getFilterPolicyProtocols() {
			Vector<FilterPolicyProtocol> protocols = new Vector<FilterPolicyProtocol>();
			protocols.addElement(None);
			protocols.addElement(BGP);
			protocols.addElement(Direct);
			protocols.addElement(UNR);
			protocols.addElement(RIP);
			protocols.addElement(Static);
			protocols.addElement(OSPF);
			return protocols;
		}
	}

	public enum DefaultRouteAdvMethod {
		Always, MatchDefault, RoutePolicy, None;

		public String toString() {
			switch (this) {
			case Always:
				return "Always";
			case MatchDefault:
				return "Match Default";
			case RoutePolicy:
				return "Route-Policy";
			default:
				return "";
			}
		}

		public static Vector<DefaultRouteAdvMethod> getDefaultRouteAdvMethods() {
			Vector<DefaultRouteAdvMethod> protocols = new Vector<DefaultRouteAdvMethod>();
			protocols.addElement(None);
			protocols.addElement(Always);
			protocols.addElement(MatchDefault);
			protocols.addElement(RoutePolicy);
			return protocols;
		}
	}

	public enum AuthenticationPasswordType {
		IP, OSI, None;

		public String toString() {
			switch (this) {
			case IP:
				return "IP";
			case OSI:
				return "OSI";
			default:
				return "";
			}
		}

		public static Vector<AuthenticationPasswordType> getAuthenticationPasswordTypes() {
			Vector<AuthenticationPasswordType> protocols = new Vector<AuthenticationPasswordType>();
			protocols.addElement(None);
			protocols.addElement(IP);
			protocols.addElement(OSI);
			return protocols;
		}
	}

	public enum AuthenticationPacket {
		SNPPacketAuthenticationAvoid, SNPPacketSendOnly, ALLSendOnly, None;

		public String toString() {
			switch (this) {
			case SNPPacketAuthenticationAvoid:
				return "SNP-Packet-Authentication-Avoid";
			case SNPPacketSendOnly:
				return "SNP-Packet-Send-Only";
			case ALLSendOnly:
				return "ALLSendOnly";
			default:
				return "";
			}
		}

		public static Vector<AuthenticationPacket> getAuthenticationPackets() {
			Vector<AuthenticationPacket> protocols = new Vector<AuthenticationPacket>();
			protocols.addElement(None);
			protocols.addElement(SNPPacketAuthenticationAvoid);
			protocols.addElement(SNPPacketSendOnly);
			protocols.addElement(ALLSendOnly);
			return protocols;
		}
	}

	public enum PasswordType {
		Simple, MD5, KeyChain, Cipher, Plain, None;

		public String toString() {
			switch (this) {
			case Simple:
				return "Simple";
			case MD5:
				return "MD5";
			case KeyChain:
				return "KeyChain";
			case Cipher:
				return "Cipher";
			case Plain:
				return "Plain";
			default:
				return "";
			}
		}

		public static Vector<PasswordType> getPasswordTypes() {
			Vector<PasswordType> protocols = new Vector<PasswordType>();
			protocols.addElement(None);
			protocols.addElement(Simple);
			protocols.addElement(MD5);
			protocols.addElement(KeyChain);
			protocols.addElement(Cipher);
			protocols.addElement(Plain);
			return protocols;
		}
	}

	public enum CostStyle {
		Narrow, Wide, WideCompatible, Compatible, NarrowCompatible, None;

		public String toString() {
			switch (this) {
			case Narrow:
				return "Narrow";
			case Wide:
				return "Wide";
			case WideCompatible:
				return "Wide-Compatible";
			case Compatible:
				return "Compatible";
			case NarrowCompatible:
				return "Narrow-Compatible";
			default:
				return "";

			}
		}

		public static Vector<CostStyle> getCostStyles() {
			Vector<CostStyle> protocols = new Vector<CostStyle>();
			protocols.addElement(None);
			protocols.addElement(Narrow);
			protocols.addElement(Wide);
			protocols.addElement(WideCompatible);
			protocols.addElement(Compatible);
			protocols.addElement(NarrowCompatible);
			return protocols;
		}
	}

	/** Default Constructor */
	public IsisRoutingProtocol() {
		super();
	}

	/** Minimal Constructor */
	public IsisRoutingProtocol(String id) {
		super(id);
	}

	public IsisRoutingProtocol(Integer processId, String nodeId, PossibleNodeType nodeType, Set<IsisCommand> commands,
			Set<IsisNextHop> nextHops, Set<IsisPreference> isisPreferences) {
		super(nodeId, nodeType);
		this.processId = processId;
		this.commands = commands;
		this.nextHops = nextHops;
		this.isisPreferences = isisPreferences;
	}

	public IsisRoutingProtocol(Boolean anyIs, String nsap, Boolean isNetUsed, String subDomain,
			UserTypes.PossibleIsisLevel possibleLevel, String versionId) {
		super();
		this.anyIs = anyIs;
		this.nsap = nsap;
		this.isNetUsed = isNetUsed;
		this.subDomain = subDomain;
		this.possibleLevel = possibleLevel;
		this.versionId = versionId;
	}

	@Id
	@Column(name = "IsisId", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "ProcessId")
	public Integer getProcessId() {
		return processId;
	}

	public void setProcessId(Integer processId) {
		this.processId = processId;
	}

	@Column(name = "AnyIs")
	public Boolean getAnyIs() {
		return anyIs;
	}

	public void setAnyIs(Boolean anyIs) {
		this.anyIs = anyIs;
	}

	@Column(name = "Nsap")
	public String getNsap() {
		return nsap;
	}

	public void setNsap(String nsap) {
		this.nsap = nsap;
	}

	@Column(name = "IsNetUsed")
	public Boolean getIsNetUsed() {
		return isNetUsed;
	}

	public void setIsNetUsed(Boolean isNetUsed) {
		this.isNetUsed = isNetUsed;
	}

	@Column(name = "SubDomain")
	public String getSubDomain() {
		return subDomain;
	}

	public void setSubDomain(String subDomain) {
		this.subDomain = subDomain;
	}

	@Column(name = "PossibleLevel")
	public UserTypes.PossibleIsisLevel getPossibleLevel() {
		return possibleLevel;
	}

	public void setPossibleLevel(UserTypes.PossibleIsisLevel possibleLevel) {
		this.possibleLevel = possibleLevel;
	}

	@Column(name = "VersionId", nullable = true)
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NodeType", nullable = true)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "NodeId", nullable = true)
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "CommandLine", nullable = true)
	@Lob
	public String getCommandLine() {
		return commandLine;
	}

	public void setCommandLine(String text) {
		this.commandLine = text;
	}

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "IsisId", insertable = true, updatable = true)
	public Set<IsisNextHop> getNextHops() {
		return nextHops;
	}

	public void setNextHops(Set<IsisNextHop> nextHops) {
		this.nextHops = nextHops;
	}

	@Column(name = "GracefulRestartEnable", nullable = true)
	public Boolean getGracefulRestartEnable() {
		return gracefulRestartEnable;
	}

	public void setGracefulRestartEnable(Boolean gracefulRestartEnable) {
		this.gracefulRestartEnable = gracefulRestartEnable;
	}

	@Column(name = "GracefulRestartInternalValue", nullable = true)
	public Integer getGracefulRestartInternalValue() {
		return gracefulRestartInternalValue;
	}

	public void setGracefulRestartInternalValue(Integer gracefulRestartInternalValue) {
		this.gracefulRestartInternalValue = gracefulRestartInternalValue;
	}

	@Column(name = "GracefulRestartSuppressSa", nullable = true)
	public Boolean getGracefulRestartSuppressSa() {
		return gracefulRestartSuppressSa;
	}

	public void setGracefulRestartSuppressSa(Boolean gracefulRestartSuppressSa) {
		this.gracefulRestartSuppressSa = gracefulRestartSuppressSa;
	}

	@Column(name = "CostStyle", nullable = true)
	@Enumerated(EnumType.STRING)
	public CostStyle getCostStyle() {
		return costStyle;
	}

	public void setCostStyle(CostStyle costStyle) {
		this.costStyle = costStyle;
	}

	@Column(name = "CodeStyleRelaxSpfLimit", nullable = true)
	public Boolean getCodeStyleRelaxSpfLimit() {
		return codeStyleRelaxSpfLimit;
	}

	public void setCodeStyleRelaxSpfLimit(Boolean codeStyleRelaxSpfLimit) {
		this.codeStyleRelaxSpfLimit = codeStyleRelaxSpfLimit;
	}

	@Column(name = "TimerLspGenerationMaxInterval", nullable = true)
	public Integer getTimerLspGenerationMaxInterval() {
		return timerLspGenerationMaxInterval;
	}

	public void setTimerLspGenerationMaxInterval(Integer timerLspGenerationMaxInterval) {
		this.timerLspGenerationMaxInterval = timerLspGenerationMaxInterval;
	}

	@Column(name = "TimerLspGenerationInitInterval", nullable = true)
	public Long getTimerLspGenerationInitInterval() {
		return timerLspGenerationInitInterval;
	}

	public void setTimerLspGenerationInitInterval(Long timerLspGenerationInitInterval) {
		this.timerLspGenerationInitInterval = timerLspGenerationInitInterval;
	}

	@Column(name = "TimerLspGenerationIncrInterval", nullable = true)
	public Long getTimerLspGenerationIncrInterval() {
		return timerLspGenerationIncrInterval;
	}

	public void setTimerLspGenerationIncrInterval(Long timerLspGenerationIncrInterval) {
		this.timerLspGenerationIncrInterval = timerLspGenerationIncrInterval;
	}

	@Column(name = "TimerLspGenerationLevel", nullable = true)
	public PossibleIsisLevel getTimerLspGenerationLevel() {
		return timerLspGenerationLevel;
	}

	public void setTimerLspGenerationLevel(PossibleIsisLevel timerLspGenerationLevel) {
		this.timerLspGenerationLevel = timerLspGenerationLevel;
	}

	@Column(name = "FlashFloodLspCount", nullable = true)
	public Integer getFlashFloodLspCount() {
		return flashFloodLspCount;
	}

	public void setFlashFloodLspCount(Integer flashFloodLspCount) {
		this.flashFloodLspCount = flashFloodLspCount;
	}

	@Column(name = "FlashFloodInterval", nullable = true)
	public Integer getFlashFloodInterval() {
		return flashFloodInterval;
	}

	public void setFlashFloodInterval(Integer flashFloodInterval) {
		this.flashFloodInterval = flashFloodInterval;
	}

	@Column(name = "FlashFloodLevel", nullable = true)
	public PossibleIsisLevel getFlashFloodLevel() {
		return flashFloodLevel;
	}

	public void setFlashFloodLevel(PossibleIsisLevel flashFloodLevel) {
		this.flashFloodLevel = flashFloodLevel;
	}

	@Column(name = "BfdAllInterfaceEnabled", nullable = true)
	public Boolean getBfdAllInterfaceEnabled() {
		return bfdAllInterfaceEnabled;
	}

	public void setBfdAllInterfaceEnabled(Boolean bfdAllInterfaceEnabled) {
		this.bfdAllInterfaceEnabled = bfdAllInterfaceEnabled;
	}

	@Column(name = "BfdAllInterfaceMinRxInterval", nullable = true)
	public Integer getBfdAllInterfaceMinRxInterval() {
		return bfdAllInterfaceMinRxInterval;
	}

	public void setBfdAllInterfaceMinRxInterval(Integer bfdAllInterfaceMinRxInterval) {
		this.bfdAllInterfaceMinRxInterval = bfdAllInterfaceMinRxInterval;
	}

	@Column(name = "BfdAllInterfaceMinTxInterval", nullable = true)
	public Integer getBfdAllInterfaceMinTxInterval() {
		return bfdAllInterfaceMinTxInterval;
	}

	public void setBfdAllInterfaceMinTxInterval(Integer bfdAllInterfaceMinTxInterval) {
		this.bfdAllInterfaceMinTxInterval = bfdAllInterfaceMinTxInterval;
	}

	@Column(name = "BfdAllInterfaceDetectMultip", nullable = true)
	public Integer getBfdAllInterfaceDetectMultip() {
		return bfdAllInterfaceDetectMultip;
	}

	public void setBfdAllInterfaceDetectMultip(Integer bfdAllInterfaceDetectMultiplier) {
		this.bfdAllInterfaceDetectMultip = bfdAllInterfaceDetectMultiplier;
	}

	@Column(name = "BfdAllInterfaceFrrBinding", nullable = true)
	public Boolean getBfdAllInterfaceFrrBinding() {
		return bfdAllInterfaceFrrBinding;
	}

	public void setBfdAllInterfaceFrrBinding(Boolean bfdAllInterfaceFrrBinding) {
		this.bfdAllInterfaceFrrBinding = bfdAllInterfaceFrrBinding;
	}

	@Column(name = "IsName", nullable = true)
	public String getIsName() {
		return isName;
	}

	public void setIsName(String isName) {
		this.isName = isName;
	}

	@Column(name = "TimerSpfMaxInterval", nullable = true)
	public Integer getTimerSpfMaxInterval() {
		return timerSpfMaxInterval;
	}

	public void setTimerSpfMaxInterval(Integer timerSpfMaxInterval) {
		this.timerSpfMaxInterval = timerSpfMaxInterval;
	}

	@Column(name = "TimerSpfInitInterval", nullable = true)
	public Integer getTimerSpfInitInterval() {
		return timerSpfInitInterval;
	}

	public void setTimerSpfInitInterval(Integer timerSpfInitInterval) {
		this.timerSpfInitInterval = timerSpfInitInterval;
	}

	@Column(name = "TimerSpfIncrInterval", nullable = true)
	public Integer getTimerSpfIncrInterval() {
		return timerSpfIncrInterval;
	}

	public void setTimerSpfIncrInterval(Integer timerSpfIncrInterval) {
		this.timerSpfIncrInterval = timerSpfIncrInterval;
	}

	@Column(name = "TrafficEngLevel", nullable = true)
	public PossibleIsisLevel getTrafficEngLevel() {
		return trafficEngLevel;
	}

	public void setTrafficEngLevel(PossibleIsisLevel trafficEngLevel) {
		this.trafficEngLevel = trafficEngLevel;
	}

	@Column(name = "areaAthModePWType", nullable = true)
	@Enumerated(EnumType.STRING)
	public PasswordType getAreaAthModePWType() {
		return areaAthModePWType;
	}

	public void setAreaAthModePWType(PasswordType areaAuthenticationModePWType) {
		this.areaAthModePWType = areaAuthenticationModePWType;
	}

	@Column(name = "AreaAthModePassword", nullable = true)
	public String getAreaAthModePassword() {
		return areaAthModePassword;
	}

	public void setAreaAthModePassword(String areaAuthenticationModePassword) {
		this.areaAthModePassword = areaAuthenticationModePassword;
	}

	@Column(name = "AreaAthModeAthPWType", nullable = true)
	@Enumerated(EnumType.STRING)
	public AuthenticationPasswordType getAreaAthModeAthPWType() {
		return areaAthModeAthPWType;
	}

	public void setAreaAthModeAthPWType(AuthenticationPasswordType areaAuthenticationModeAthPWType) {
		this.areaAthModeAthPWType = areaAuthenticationModeAthPWType;
	}

	@Column(name = "AreaAthModeAthPackets", nullable = true)
	@Enumerated(EnumType.STRING)
	public AuthenticationPacket getAreaAthModeAthPackets() {
		return areaAthModeAthPackets;
	}

	public void setAreaAthModeAthPackets(AuthenticationPacket areaAuthenticationModeAthPackets) {
		this.areaAthModeAthPackets = areaAuthenticationModeAthPackets;
	}

	@Column(name = "AutoCostEnabled", nullable = true)
	public Boolean getAutoCostEnabled() {
		return autoCostEnabled;
	}

	public void setAutoCostEnabled(Boolean autoCostEnabled) {
		this.autoCostEnabled = autoCostEnabled;
	}

	@Column(name = "BandwidthReference", nullable = true)
	public Long getBandwidthReference() {
		return bandwidthReference;
	}

	public void setBandwidthReference(Long bandwidthReference) {
		this.bandwidthReference = bandwidthReference;
	}

	@Column(name = "CircuitCost", nullable = true)
	public Integer getCircuitCost() {
		return circuitCost;
	}

	public void setCircuitCost(Integer circuitCost) {
		this.circuitCost = circuitCost;
	}

	@Column(name = "CircuitLevel", nullable = true)
	public PossibleIsisLevel getCircuitLevel() {
		return circuitLevel;
	}

	public void setCircuitLevel(PossibleIsisLevel circuitLevel) {
		this.circuitLevel = circuitLevel;
	}

	@Column(name = "CircuitDefaultTag", nullable = true)
	public Long getCircuitDefaultTag() {
		return circuitDefaultTag;
	}

	public void setCircuitDefaultTag(Long circuitDefaultTag) {
		this.circuitDefaultTag = circuitDefaultTag;
	}

	@Column(name = "CircuitDefaultLevel", nullable = true)
	public PossibleIsisLevel getCircuitDefaultLevel() {
		return circuitDefaultLevel;
	}

	public void setCircuitDefaultLevel(PossibleIsisLevel circuitDefaultLevel) {
		this.circuitDefaultLevel = circuitDefaultLevel;
	}

	@Column(name = "DefaultRouteAdvMethod", nullable = true)
	@Enumerated(EnumType.STRING)
	public DefaultRouteAdvMethod getDefaultRouteAdvMethod() {
		return defaultRouteAdvMethod;
	}

	public void setDefaultRouteAdvMethod(DefaultRouteAdvMethod defaultRouteAdvMethod) {
		this.defaultRouteAdvMethod = defaultRouteAdvMethod;
	}

	@Column(name = "DefaultRouteAdvPolicy", nullable = true)
	public String getDefaultRouteAdvPolicy() {
		return defaultRouteAdvPolicy;
	}

	public void setDefaultRouteAdvPolicy(String defaultRouteAdvPolicy) {
		this.defaultRouteAdvPolicy = defaultRouteAdvPolicy;
	}

	@Column(name = "DefaultRouteAdvCost", nullable = true)
	public Long getDefaultRouteAdvCost() {
		return defaultRouteAdvCost;
	}

	public void setDefaultRouteAdvCost(Long defaultRouteAdvCost) {
		this.defaultRouteAdvCost = defaultRouteAdvCost;
	}

	@Column(name = "DefaultRouteAdvTag", nullable = true)
	public Long getDefaultRouteAdvTag() {
		return defaultRouteAdvTag;
	}

	public void setDefaultRouteAdvTag(Long defaultRouteAdvTag) {
		this.defaultRouteAdvTag = defaultRouteAdvTag;
	}

	@Column(name = "DefaultRouteAdvLevel", nullable = true)
	public PossibleIsisLevel getDefaultRouteAdvLevel() {
		return defaultRouteAdvLevel;
	}

	public void setDefaultRouteAdvLevel(PossibleIsisLevel defaultRouteAdvLevel) {
		this.defaultRouteAdvLevel = defaultRouteAdvLevel;
	}

	@Column(name = "DefaultRouteAdvLearning", nullable = true)
	public Boolean getDefaultRouteAdvLearning() {
		return defaultRouteAdvLearning;
	}

	public void setDefaultRouteAdvLearning(Boolean defaultRouteAdvLearning) {
		this.defaultRouteAdvLearning = defaultRouteAdvLearning;
	}

	@Column(name = "Description", nullable = true)
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "DomainAthModePasswordType", nullable = true)
	@Enumerated(EnumType.STRING)
	public PasswordType getDomainAthModePasswordType() {
		return domainAthModePasswordType;
	}

	public void setDomainAthModePasswordType(PasswordType domainAthModePasswordType) {
		this.domainAthModePasswordType = domainAthModePasswordType;
	}

	@Column(name = "DomainAthModePassword", nullable = true)
	public String getDomainAthModePassword() {
		return domainAthModePassword;
	}

	public void setDomainAthModePassword(String domainAthModePassword) {
		this.domainAthModePassword = domainAthModePassword;
	}

	@Column(name = "DomainAthModeAthPasswordType", nullable = true)
	@Enumerated(EnumType.STRING)
	public AuthenticationPasswordType getDomainAthModeAthPasswordType() {
		return domainAthModeAthPasswordType;
	}

	public void setDomainAthModeAthPasswordType(AuthenticationPasswordType domainAthModeAthPasswordType) {
		this.domainAthModeAthPasswordType = domainAthModeAthPasswordType;
	}

	@Column(name = "DomainAthModeAthPackets", nullable = true)
	@Enumerated(EnumType.STRING)
	public AuthenticationPacket getDomainAthModeAthPackets() {
		return domainAthModeAthPackets;
	}

	public void setDomainAthModeAthPackets(AuthenticationPacket domainAthModeAthPackets) {
		this.domainAthModeAthPackets = domainAthModeAthPackets;
	}

	@Column(name = "FilterPolicyEXAclNumber", nullable = true)
	public Integer getFilterPolicyEXAclNumber() {
		return filterPolicyEXAclNumber;
	}

	public void setFilterPolicyEXAclNumber(Integer filterPolicyEXAclNumber) {
		this.filterPolicyEXAclNumber = filterPolicyEXAclNumber;
	}

	@Column(name = "FilterPolicyEXAclName", nullable = true)
	public String getFilterPolicyEXAclName() {
		return filterPolicyEXAclName;
	}

	public void setFilterPolicyEXAclName(String filterPolicyEXAclName) {
		this.filterPolicyEXAclName = filterPolicyEXAclName;
	}

	@Column(name = "FilterPolicyEXIpPrefixName", nullable = true)
	public String getFilterPolicyEXIpPrefixName() {
		return filterPolicyEXIpPrefixName;
	}

	public void setFilterPolicyEXIpPrefixName(String filterPolicyEXIpPrefixName) {
		this.filterPolicyEXIpPrefixName = filterPolicyEXIpPrefixName;
	}

	@Column(name = "FilterPolicyEXRoutePolicy", nullable = true)
	public String getFilterPolicyEXRoutePolicy() {
		return filterPolicyEXRoutePolicy;
	}

	public void setFilterPolicyEXRoutePolicy(String filterPolicyRoutePolicy) {
		this.filterPolicyEXRoutePolicy = filterPolicyRoutePolicy;
	}

	@Column(name = "FilterPolicyEXProtocol", nullable = true)
	@Enumerated(EnumType.STRING)
	public FilterPolicyProtocol getFilterPolicyEXProtocol() {
		return filterPolicyEXProtocol;
	}

	public void setFilterPolicyEXProtocol(FilterPolicyProtocol filterPolicyProtocol) {
		this.filterPolicyEXProtocol = filterPolicyProtocol;
	}

	@Column(name = "FilterPolicyEXProcessId", nullable = true)
	public Integer getFilterPolicyEXProcessId() {
		return filterPolicyEXProcessId;
	}

	public void setFilterPolicyEXProcessId(Integer filterPolicyProcessId) {
		this.filterPolicyEXProcessId = filterPolicyProcessId;
	}

	@Column(name = "FrrEnable", nullable = true)
	public Boolean getFrrEnable() {
		return frrEnable;
	}

	public void setFrrEnable(Boolean frrEnable) {
		this.frrEnable = frrEnable;
	}

	@Column(name = "FrrRoutePolicy", nullable = true)
	public String getFrrRoutePolicy() {
		return frrRoutePolicy;
	}

	public void setFrrRoutePolicy(String frrRoutePolicy) {
		this.frrRoutePolicy = frrRoutePolicy;
	}

	@Column(name = "ImportRouteProtocol", nullable = true)
	@Enumerated(EnumType.STRING)
	public FilterPolicyProtocol getImportRouteProtocol() {
		return importRouteProtocol;
	}

	public void setImportRouteProtocol(FilterPolicyProtocol importRouteProtocol) {
		this.importRouteProtocol = importRouteProtocol;
	}

	@Column(name = "ImportRouteProcessId", nullable = true)
	public Integer getImportRouteProcessId() {
		return importRouteProcessId;
	}

	public void setImportRouteProcessId(Integer importRouteProcessId) {
		this.importRouteProcessId = importRouteProcessId;
	}

	@Column(name = "ImportRouteInheritCost", nullable = true)
	public Boolean getImportRouteInheritCost() {
		return importRouteInheritCost;
	}

	public void setImportRouteInheritCost(Boolean importRouteInheritCost) {
		this.importRouteInheritCost = importRouteInheritCost;
	}

	@Column(name = "ImportRouteCostType", nullable = true)
	@Enumerated(EnumType.STRING)
	public CostType getImportRouteCostType() {
		return importRouteCostType;
	}

	public void setImportRouteCostType(CostType importRouteCostType) {
		this.importRouteCostType = importRouteCostType;
	}

	@Column(name = "ImportRouteTag", nullable = true)
	public Long getImportRouteTag() {
		return importRouteTag;
	}

	public void setImportRouteTag(Long importRouteTag) {
		this.importRouteTag = importRouteTag;
	}

	@Column(name = "ImportRoutePolicy", nullable = true)
	public String getImportRoutePolicy() {
		return importRoutePolicy;
	}

	public void setImportRoutePolicy(String importRoutePolicy) {
		this.importRoutePolicy = importRoutePolicy;
	}

	@Column(name = "ImportRouteLevel", nullable = true)
	public PossibleIsisLevel getImportRouteLevel() {
		return importRouteLevel;
	}

	public void setImportRouteLevel(PossibleIsisLevel importRouteLevel) {
		this.importRouteLevel = importRouteLevel;
	}

	@Column(name = "LocalMtEnabled", nullable = true)
	public Boolean getLocalMtEnabled() {
		return localMtEnabled;
	}

	public void setLocalMtEnabled(Boolean localMtEnabled) {
		this.localMtEnabled = localMtEnabled;
	}

	@Column(name = "LocalMtFilterAclNumber", nullable = true)
	public Integer getLocalMtFilterAclNumber() {
		return localMtFilterAclNumber;
	}

	public void setLocalMtFilterAclNumber(Integer localMtFilterAclNumber) {
		this.localMtFilterAclNumber = localMtFilterAclNumber;
	}

	@Column(name = "LocalMtFilterAclName", nullable = true)
	public String getLocalMtFilterAclName() {
		return localMtFilterAclName;
	}

	public void setLocalMtFilterAclName(String localMtFilterAclName) {
		this.localMtFilterAclName = localMtFilterAclName;
	}

	@Column(name = "LocalMtFilterAclIpName", nullable = true)
	public String getLocalMtFilterAclIpName() {
		return localMtFilterAclIpName;
	}

	public void setLocalMtFilterAclIpName(String localMtFilterAclIpName) {
		this.localMtFilterAclIpName = localMtFilterAclIpName;
	}

	@Column(name = "LoopFreeAlternateLevel", nullable = true)
	public PossibleIsisLevel getLoopFreeAlternateLevel() {
		return loopFreeAlternateLevel;
	}

	public void setLoopFreeAlternateLevel(PossibleIsisLevel loopFreeAlternateLevel) {
		this.loopFreeAlternateLevel = loopFreeAlternateLevel;
	}

	@Column(name = "LspFragmentExtendLevel", nullable = true)
	public PossibleIsisLevel getLspFragmentExtendLevel() {
		return lspFragmentExtendLevel;
	}

	public void setLspFragmentExtendLevel(PossibleIsisLevel lspFragmentExtendLevel) {
		this.lspFragmentExtendLevel = lspFragmentExtendLevel;
	}

	@Column(name = "LspFragmentExtendMode", nullable = true)
	public LspFragmentExtendMode getLspFragmentExtendMode() {
		return lspFragmentExtendMode;
	}

	public void setLspFragmentExtendMode(LspFragmentExtendMode lspFragmentExtendMode) {
		this.lspFragmentExtendMode = lspFragmentExtendMode;
	}

	@Column(name = "LspLenghtType", nullable = true)
	@Enumerated(EnumType.STRING)
	public LspLenghtType getLspLenghtType() {
		return lspLenghtType;
	}

	public void setLspLenghtType(LspLenghtType lspLenghtType) {
		this.lspLenghtType = lspLenghtType;
	}

	@Column(name = "LspLenghtMaxSize", nullable = true)
	public Integer getLspLenghtMaxSize() {
		return lspLenghtMaxSize;
	}

	public void setLspLenghtMaxSize(Integer lspLenghtMaxSize) {
		this.lspLenghtMaxSize = lspLenghtMaxSize;
	}

	@Column(name = "MaximumLoadBalancingNumber", nullable = true)
	public Integer getMaximumLoadBalancingNumber() {
		return maximumLoadBalancingNumber;
	}

	public void setMaximumLoadBalancingNumber(Integer maximumLoadBalancingNumber) {
		this.maximumLoadBalancingNumber = maximumLoadBalancingNumber;
	}

	@Column(name = "PrefixPriorityLevel", nullable = true)
	public PossibleIsisLevel getPrefixPriorityLevel() {
		return prefixPriorityLevel;
	}

	public void setPrefixPriorityLevel(PossibleIsisLevel prefixPriorityLevel) {
		this.prefixPriorityLevel = prefixPriorityLevel;
	}

	@Column(name = "PrefixPriority", nullable = true)
	@Enumerated(EnumType.STRING)
	public PrefixPriority getPrefixPriority() {
		return prefixPriority;
	}

	public void setPrefixPriority(PrefixPriority prefixPriority) {
		this.prefixPriority = prefixPriority;
	}

	@Column(name = "PrefixPriorityName", nullable = true)
	public String getPrefixPriorityName() {
		return prefixPriorityName;
	}

	public void setPrefixPriorityName(String prefixPriorityName) {
		this.prefixPriorityName = prefixPriorityName;
	}

	@Column(name = "PrefixPriorityTag", nullable = true)
	public Long getPrefixPriorityTag() {
		return prefixPriorityTag;
	}

	public void setPrefixPriorityTag(Long prefixPriorityTag) {
		this.prefixPriorityTag = prefixPriorityTag;
	}

	@Column(name = "SetOverLoadStartUp", nullable = true)
	public Boolean getSetOverLoadStartUp() {
		return setOverLoadStartUp;
	}

	public void setSetOverLoadStartUp(Boolean setOverLoadStartUp) {
		this.setOverLoadStartUp = setOverLoadStartUp;
	}

	@Column(name = "SetOverLoadTimeOut1", nullable = true)
	public Integer getSetOverLoadTimeOut1() {
		return setOverLoadTimeOut1;
	}

	public void setSetOverLoadTimeOut1(Integer setOverLoadTimeOut1) {
		this.setOverLoadTimeOut1 = setOverLoadTimeOut1;
	}

	@Column(name = "SetOverLoadNbrSysId", nullable = true)
	public Integer getSetOverLoadNbrSysId() {
		return setOverLoadNbrSysId;
	}

	public void setSetOverLoadNbrSysId(Integer setOverLoadNbrSysId) {
		this.setOverLoadNbrSysId = setOverLoadNbrSysId;
	}

	@Column(name = "SetOverLoadTimeOut2", nullable = true)
	public Integer getSetOverLoadTimeOut2() {
		return setOverLoadTimeOut2;
	}

	public void setSetOverLoadTimeOut2(Integer setOverLoadTimeOut2) {
		this.setOverLoadTimeOut2 = setOverLoadTimeOut2;
	}

	@Column(name = "SetOverLoadWaitForBgp", nullable = true)
	public Boolean getSetOverLoadWaitForBgp() {
		return setOverLoadWaitForBgp;
	}

	public void setSetOverLoadWaitForBgp(Boolean setOverLoadWaitForBgp) {
		this.setOverLoadWaitForBgp = setOverLoadWaitForBgp;
	}

	@Column(name = "SetOverLoadAllow", nullable = true)
	@Enumerated(EnumType.STRING)
	public OverLoadAllow getSetOverLoadAllow() {
		return setOverLoadAllow;
	}

	public void setSetOverLoadAllow(OverLoadAllow setOverLoadAllow) {
		this.setOverLoadAllow = setOverLoadAllow;
	}

	@Column(name = "SnpAgentEnabled", nullable = true)
	public Boolean getSnpAgentEnabled() {
		return snpAgentEnabled;
	}

	public void setSnpAgentEnabled(Boolean snpAgentEnabled) {
		this.snpAgentEnabled = snpAgentEnabled;
	}

	@Column(name = "SnpAgentTrapName", nullable = true)
	public String getSnpAgentTrapName() {
		return snpAgentTrapName;
	}

	public void setSnpAgentTrapName(String snpAgentTrapName) {
		this.snpAgentTrapName = snpAgentTrapName;
	}

	@Column(name = "SnpAgentIsisChang", nullable = true)
	public Boolean getSnpAgentIsisChang() {
		return snpAgentIsisChang;
	}

	public void setSnpAgentIsisChang(Boolean snpAgentIsisChang) {
		this.snpAgentIsisChang = snpAgentIsisChang;
	}

	@Column(name = "SnpAgentIsisMisMatch", nullable = true)
	public Boolean getSnpAgentIsisMisMatch() {
		return snpAgentIsisMisMatch;
	}

	public void setSnpAgentIsisMisMatch(Boolean snpAgentIsisMisMatch) {
		this.snpAgentIsisMisMatch = snpAgentIsisMisMatch;
	}

	@Column(name = "SnpAgentIsisAttempt", nullable = true)
	public Boolean getSnpAgentIsisAttempt() {
		return snpAgentIsisAttempt;
	}

	public void setSnpAgentIsisAttempt(Boolean snpAgentIsisAttempt) {
		this.snpAgentIsisAttempt = snpAgentIsisAttempt;
	}

	@Column(name = "SnpAgentIsisAthFailure", nullable = true)
	public Boolean getSnpAgentIsisAthFailure() {
		return snpAgentIsisAthFailure;
	}

	public void setSnpAgentIsisAthFailure(Boolean snpAgentIsisAthFailure) {
		this.snpAgentIsisAthFailure = snpAgentIsisAthFailure;
	}

	@Column(name = "SnpAgentIsisCorrupted", nullable = true)
	public Boolean getSnpAgentIsisCorrupted() {
		return snpAgentIsisCorrupted;
	}

	public void setSnpAgentIsisCorrupted(Boolean snpAgentIsisCorrupted) {
		this.snpAgentIsisCorrupted = snpAgentIsisCorrupted;
	}

	@Column(name = "SnpAgentIsisDBOverLoad", nullable = true)
	public Boolean getSnpAgentIsisDBOverLoad() {
		return snpAgentIsisDBOverLoad;
	}

	public void setSnpAgentIsisDBOverLoad(Boolean snpAgentIsisDBOverLoad) {
		this.snpAgentIsisDBOverLoad = snpAgentIsisDBOverLoad;
	}

	@Column(name = "SnpAgentIsisDlenMismatch", nullable = true)
	public Boolean getSnpAgentIsisDlenMismatch() {
		return snpAgentIsisDlenMismatch;
	}

	public void setSnpAgentIsisDlenMismatch(Boolean snpAgentIsisDlenMismatch) {
		this.snpAgentIsisDlenMismatch = snpAgentIsisDlenMismatch;
	}

	@Column(name = "SnpAgentIsisLspTool", nullable = true)
	public Boolean getSnpAgentIsisLspTool() {
		return snpAgentIsisLspTool;
	}

	public void setSnpAgentIsisLspTool(Boolean snpAgentIsisLspTool) {
		this.snpAgentIsisLspTool = snpAgentIsisLspTool;
	}

	@Column(name = "SnpAgentIsisManualAddress", nullable = true)
	public Boolean getSnpAgentIsisManualAddress() {
		return snpAgentIsisManualAddress;
	}

	public void setSnpAgentIsisManualAddress(Boolean snpAgentIsisManualAddress) {
		this.snpAgentIsisManualAddress = snpAgentIsisManualAddress;
	}

	@Column(name = "SnpAgentIsisMaxAddress", nullable = true)
	public Boolean getSnpAgentIsisMaxAddress() {
		return snpAgentIsisMaxAddress;
	}

	public void setSnpAgentIsisMaxAddress(Boolean snpAgentIsisMaxAddress) {
		this.snpAgentIsisMaxAddress = snpAgentIsisMaxAddress;
	}

	@Column(name = "SnpAgentIsisOrigLsp", nullable = true)
	public Boolean getSnpAgentIsisOrigLsp() {
		return snpAgentIsisOrigLsp;
	}

	public void setSnpAgentIsisOrigLsp(Boolean snpAgentIsisOrigLsp) {
		this.snpAgentIsisOrigLsp = snpAgentIsisOrigLsp;
	}

	@Column(name = "SnpAgentIsisOwnLsp", nullable = true)
	public Boolean getSnpAgentIsisOwnLsp() {
		return snpAgentIsisOwnLsp;
	}

	public void setSnpAgentIsisOwnLsp(Boolean snpAgentIsisOwnLsp) {
		this.snpAgentIsisOwnLsp = snpAgentIsisOwnLsp;
	}

	@Column(name = "SnpAgentIsisProtocolSupport", nullable = true)
	public Boolean getSnpAgentIsisProtocolSupport() {
		return snpAgentIsisProtocolSupport;
	}

	public void setSnpAgentIsisProtocolSupport(Boolean snpAgentIsisProtocolSupport) {
		this.snpAgentIsisProtocolSupport = snpAgentIsisProtocolSupport;
	}

	@Column(name = "SnpAgentIsisRegected", nullable = true)
	public Boolean getSnpAgentIsisRegected() {
		return snpAgentIsisRegected;
	}

	public void setSnpAgentIsisRegected(Boolean snpAgentIsisRegected) {
		this.snpAgentIsisRegected = snpAgentIsisRegected;
	}

	@Column(name = "SnpAgentIsisSequenceNumber", nullable = true)
	public Boolean getSnpAgentIsisSequenceNumber() {
		return snpAgentIsisSequenceNumber;
	}

	public void setSnpAgentIsisSequenceNumber(Boolean snpAgentIsisSequenceNumber) {
		this.snpAgentIsisSequenceNumber = snpAgentIsisSequenceNumber;
	}

	@Column(name = "SnpAgentIsisVersionSkew", nullable = true)
	public Boolean getSnpAgentIsisVersionSkew() {
		return snpAgentIsisVersionSkew;
	}

	public void setSnpAgentIsisVersionSkew(Boolean snpAgentIsisVersionSkew) {
		this.snpAgentIsisVersionSkew = snpAgentIsisVersionSkew;
	}

	@Column(name = "SpfPriority", nullable = true)
	public Integer getSpfPriority() {
		return spfPriority;
	}

	public void setSpfPriority(Integer spfPriority) {
		this.spfPriority = spfPriority;
	}

	@Column(name = "SpfDurationTime", nullable = true)
	public Integer getSpfDurationTime() {
		return spfDurationTime;
	}

	public void setSpfDurationTime(Integer spfDurationTime) {
		this.spfDurationTime = spfDurationTime;
	}

	@Column(name = "SummaryIpAddress", nullable = true)
	public String getSummaryIpAddress() {
		return summaryIpAddress;
	}

	public void setSummaryIpAddress(String summaryIpAddress) {
		this.summaryIpAddress = summaryIpAddress;
	}

	@Column(name = "SummaryMask", nullable = true)
	public String getSummaryMask() {
		return summaryMask;
	}

	public void setSummaryMask(String summaryMask) {
		this.summaryMask = summaryMask;
	}

	@Column(name = "SummaryAvoidFeedBack", nullable = true)
	public Boolean getSummaryAvoidFeedBack() {
		return summaryAvoidFeedBack;
	}

	public void setSummaryAvoidFeedBack(Boolean summaryAvoidFeedBack) {
		this.summaryAvoidFeedBack = summaryAvoidFeedBack;
	}

	@Column(name = "SummaryGenerateNullRoute", nullable = true)
	public Boolean getSummaryGenerateNullRoute() {
		return summaryGenerateNullRoute;
	}

	public void setSummaryGenerateNullRoute(Boolean summaryGenerateNullRoute) {
		this.summaryGenerateNullRoute = summaryGenerateNullRoute;
	}

	@Column(name = "SummaryTag", nullable = true)
	public Long getSummaryTag() {
		return summaryTag;
	}

	public void setSummaryTag(Long summaryTag) {
		this.summaryTag = summaryTag;
	}

	@Column(name = "SummaryLevel", nullable = true)
	public PossibleIsisLevel getSummaryLevel() {
		return summaryLevel;
	}

	public void setSummaryLevel(PossibleIsisLevel summaryLevel) {
		this.summaryLevel = summaryLevel;
	}

	@Column(name = "TimerLspMaxAge", nullable = true)
	public Integer getTimerLspMaxAge() {
		return timerLspMaxAge;
	}

	public void setTimerLspMaxAge(Integer timerLspMaxAge) {
		this.timerLspMaxAge = timerLspMaxAge;
	}

	@Column(name = "TimerLspRefresh", nullable = true)
	public Integer getTimerLspRefresh() {
		return timerLspRefresh;
	}

	public void setTimerLspRefresh(Integer timerLspRefresh) {
		this.timerLspRefresh = timerLspRefresh;
	}

	@Column(name = "VirtualSystem", nullable = true)
	public String getVirtualSystem() {
		return virtualSystem;
	}

	public void setVirtualSystem(String virtualSystem) {
		this.virtualSystem = virtualSystem;
	}

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "IsisId", insertable = true, updatable = true)
	public Set<IsisCommand> getCommands() {
		return commands;
	}

	public void setCommands(Set<IsisCommand> commands) {
		this.commands = commands;
	}

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "IsisId", insertable = true, updatable = true)
	public Set<IsisPreference> getIsisPreferences() {
		return isisPreferences;
	}

	public void setIsisPreferences(Set<IsisPreference> isisPreferences) {
		this.isisPreferences = isisPreferences;
	}

	@Column(name = "ImportRouteCost", nullable = true)
	public Long getImportRouteCost() {
		return importRouteCost;
	}

	public void setImportRouteCost(Long importRouteCost) {
		this.importRouteCost = importRouteCost;
	}

	@Column(name = "FilterPolicyIMAclNumber", nullable = true)
	public Integer getFilterPolicyIMAclNumber() {
		return filterPolicyIMAclNumber;
	}

	public void setFilterPolicyIMAclNumber(Integer filterPolicyIMAclNumber) {
		this.filterPolicyIMAclNumber = filterPolicyIMAclNumber;
	}

	@Column(name = "FilterPolicyIMAclName", nullable = true)
	public String getFilterPolicyIMAclName() {
		return filterPolicyIMAclName;
	}

	public void setFilterPolicyIMAclName(String filterPolicyIMAclName) {
		this.filterPolicyIMAclName = filterPolicyIMAclName;
	}

	@Column(name = "FilterPolicyIMIpPrefixName", nullable = true)
	public String getFilterPolicyIMIpPrefixName() {
		return filterPolicyIMIpPrefixName;
	}

	public void setFilterPolicyIMIpPrefixName(String filterPolicyIMIpPrefixName) {
		this.filterPolicyIMIpPrefixName = filterPolicyIMIpPrefixName;
	}

	@Column(name = "FilterPolicyIMRoutePolicy", nullable = true)
	public String getFilterPolicyIMRoutePolicy() {
		return filterPolicyIMRoutePolicy;
	}

	public void setFilterPolicyIMRoutePolicy(String filterPolicyIMRoutePolicy) {
		this.filterPolicyIMRoutePolicy = filterPolicyIMRoutePolicy;
	}

	@Column(name = "ImportRouteIsisLevel", nullable = true)
	public IsisLevelIntoLevel getImportRouteIsisLevel() {
		return importRouteIsisLevel;
	}

	public void setImportRouteIsisLevel(IsisLevelIntoLevel importRouteIsisLevel) {
		this.importRouteIsisLevel = importRouteIsisLevel;
	}

	@Column(name = "ImportRouteIsisAclNumber", nullable = true)
	public Integer getImportRouteIsisAclNumber() {
		return importRouteIsisAclNumber;
	}

	public void setImportRouteIsisAclNumber(Integer importRouteIsisAclNumber) {
		this.importRouteIsisAclNumber = importRouteIsisAclNumber;
	}

	@Column(name = "ImportRouteIsisAclName", nullable = true)
	public String getImportRouteIsisAclName() {
		return importRouteIsisAclName;
	}

	public void setImportRouteIsisAclName(String importRouteIsisAclName) {
		this.importRouteIsisAclName = importRouteIsisAclName;
	}

	@Column(name = "ImportRouteIsisIpPrefixName", nullable = true)
	public String getImportRouteIsisIpPrefixName() {
		return importRouteIsisIpPrefixName;
	}

	public void setImportRouteIsisIpPrefixName(String importRouteIsisIpPrefixName) {
		this.importRouteIsisIpPrefixName = importRouteIsisIpPrefixName;
	}

	@Column(name = "ImportRouteIsisPolicy", nullable = true)
	public String getImportRouteIsisPolicy() {
		return importRouteIsisPolicy;
	}

	public void setImportRouteIsisPolicy(String importRouteIsisPolicy) {
		this.importRouteIsisPolicy = importRouteIsisPolicy;
	}

	@Column(name = "ImportRouteIsisTag", nullable = true)
	public Long getImportRouteIsisTag() {
		return importRouteIsisTag;
	}

	public void setImportRouteIsisTag(Long importRouteIsisTag) {
		this.importRouteIsisTag = importRouteIsisTag;
	}

	@Transient
	public void copy(IsisRoutingProtocol protocol) {
		setId(protocol.getId());
		setProcessId(protocol.getProcessId());
		setAnyIs(protocol.getAnyIs());
		setNsap(protocol.getNsap());
		setIsNetUsed(protocol.getIsNetUsed());
		setSubDomain(protocol.getSubDomain());
		setPossibleLevel(protocol.getPossibleLevel());
		setVersionId(protocol.getVersionId());
		setNodeType(protocol.getNodeType());
		setNodeId(protocol.getNodeId());
		setCommandLine(protocol.getCommandLine());
		setNextHops(protocol.getNextHops());
		setGracefulRestartEnable(protocol.getGracefulRestartEnable());
		setGracefulRestartInternalValue(protocol.getGracefulRestartInternalValue());
		setGracefulRestartSuppressSa(protocol.getGracefulRestartSuppressSa());
		setCostStyle(protocol.getCostStyle());
		setCodeStyleRelaxSpfLimit(protocol.getCodeStyleRelaxSpfLimit());
		setTimerLspGenerationMaxInterval(protocol.getTimerLspGenerationMaxInterval());
		setTimerLspGenerationInitInterval(protocol.getTimerLspGenerationInitInterval());
		setTimerLspGenerationIncrInterval(protocol.getTimerLspGenerationIncrInterval());
		setTimerLspGenerationLevel(protocol.getTimerLspGenerationLevel());
		setFlashFloodLspCount(protocol.getFlashFloodLspCount());
		setFlashFloodInterval(protocol.getFlashFloodInterval());
		setFlashFloodLevel(protocol.getFlashFloodLevel());
		setBfdAllInterfaceEnabled(protocol.getBfdAllInterfaceEnabled());
		setBfdAllInterfaceMinRxInterval(protocol.getBfdAllInterfaceMinRxInterval());
		setBfdAllInterfaceMinTxInterval(protocol.getBfdAllInterfaceMinTxInterval());
		setBfdAllInterfaceDetectMultip(protocol.getBfdAllInterfaceDetectMultip());
		setBfdAllInterfaceFrrBinding(protocol.getBfdAllInterfaceFrrBinding());
		setIsName(protocol.getIsName());
		setTimerSpfMaxInterval(protocol.getTimerSpfMaxInterval());
		setTimerSpfInitInterval(protocol.getTimerSpfInitInterval());
		setTimerSpfIncrInterval(protocol.getTimerSpfIncrInterval());
		setTrafficEngLevel(protocol.getTrafficEngLevel());
		setAreaAthModePWType(protocol.getAreaAthModePWType());
		setAreaAthModePassword(protocol.getAreaAthModePassword());
		setAreaAthModeAthPWType(protocol.getAreaAthModeAthPWType());
		setAreaAthModeAthPackets(protocol.getAreaAthModeAthPackets());
		setAutoCostEnabled(protocol.getAutoCostEnabled());
		setBandwidthReference(protocol.getBandwidthReference());
		setCircuitCost(protocol.getCircuitCost());
		setCircuitLevel(protocol.getCircuitLevel());
		setCircuitDefaultTag(protocol.getCircuitDefaultTag());
		setCircuitDefaultLevel(protocol.getCircuitDefaultLevel());
		setDefaultRouteAdvMethod(protocol.getDefaultRouteAdvMethod());
		setDefaultRouteAdvPolicy(protocol.getDefaultRouteAdvPolicy());
		setDefaultRouteAdvCost(protocol.getDefaultRouteAdvCost());
		setDefaultRouteAdvTag(protocol.getDefaultRouteAdvTag());
		setDefaultRouteAdvLevel(protocol.getDefaultRouteAdvLevel());
		setDefaultRouteAdvLearning(protocol.getDefaultRouteAdvLearning());
		setDescription(protocol.getDescription());
		setDomainAthModePasswordType(protocol.getDomainAthModePasswordType());
		setDomainAthModePassword(protocol.getDomainAthModePassword());
		setDomainAthModeAthPasswordType(protocol.getDomainAthModeAthPasswordType());
		setDomainAthModeAthPackets(protocol.getDomainAthModeAthPackets());
		setFilterPolicyIMAclNumber(protocol.getFilterPolicyIMAclNumber());
		setFilterPolicyIMAclName(protocol.getFilterPolicyIMAclName());
		setFilterPolicyIMIpPrefixName(protocol.getFilterPolicyIMIpPrefixName());
		setFilterPolicyIMRoutePolicy(protocol.getFilterPolicyIMRoutePolicy());
		setFrrEnable(protocol.getFrrEnable());
		setFrrRoutePolicy(protocol.getFrrRoutePolicy());
		setImportRouteProtocol(protocol.getImportRouteProtocol());
		setImportRouteProcessId(protocol.getImportRouteProcessId());
		setImportRouteInheritCost(protocol.getImportRouteInheritCost());
		setImportRouteCost(protocol.getImportRouteCost());
		setImportRouteCostType(protocol.getImportRouteCostType());
		setImportRouteTag(protocol.getImportRouteTag());
		setImportRoutePolicy(protocol.getImportRoutePolicy());
		setImportRouteLevel(protocol.getImportRouteLevel());
		setLocalMtEnabled(protocol.getLocalMtEnabled());
		setLocalMtFilterAclNumber(protocol.getLocalMtFilterAclNumber());
		setLocalMtFilterAclName(protocol.getLocalMtFilterAclName());
		setLocalMtFilterAclIpName(protocol.getLocalMtFilterAclIpName());
		setLoopFreeAlternateLevel(protocol.getLoopFreeAlternateLevel());
		setLspFragmentExtendLevel(protocol.getLspFragmentExtendLevel());
		setLspFragmentExtendMode(protocol.getLspFragmentExtendMode());
		setLspLenghtType(protocol.getLspLenghtType());
		setLspLenghtMaxSize(protocol.getLspLenghtMaxSize());
		setMaximumLoadBalancingNumber(protocol.getMaximumLoadBalancingNumber());
		setPrefixPriorityLevel(protocol.getPrefixPriorityLevel());
		setPrefixPriority(protocol.getPrefixPriority());
		setPrefixPriorityName(protocol.getPrefixPriorityName());
		setPrefixPriorityTag(protocol.getPrefixPriorityTag());
		setSetOverLoadStartUp(protocol.getSetOverLoadStartUp());
		setSetOverLoadTimeOut1(protocol.getSetOverLoadTimeOut1());
		setSetOverLoadNbrSysId(protocol.getSetOverLoadNbrSysId());
		setSetOverLoadTimeOut2(protocol.getSetOverLoadTimeOut2());
		setSetOverLoadWaitForBgp(protocol.getSetOverLoadWaitForBgp());
		setSetOverLoadAllow(protocol.getSetOverLoadAllow());
		setSnpAgentEnabled(protocol.getSnpAgentEnabled());
		setSnpAgentTrapName(protocol.getSnpAgentTrapName());
		setSnpAgentIsisChang(protocol.getSnpAgentIsisChang());
		setSnpAgentIsisMisMatch(protocol.getSnpAgentIsisMisMatch());
		setSnpAgentIsisAttempt(protocol.getSnpAgentIsisAttempt());
		setSnpAgentIsisAthFailure(protocol.getSnpAgentIsisAthFailure());
		setSnpAgentIsisAthTypeFailure(protocol.getSnpAgentIsisAthTypeFailure());
		setSnpAgentIsisCorrupted(protocol.getSnpAgentIsisCorrupted());
		setSnpAgentIsisDBOverLoad(protocol.getSnpAgentIsisDBOverLoad());
		setSnpAgentIsisDlenMismatch(protocol.getSnpAgentIsisDlenMismatch());
		setSnpAgentIsisLspTool(protocol.getSnpAgentIsisLspTool());
		setSnpAgentIsisManualAddress(protocol.getSnpAgentIsisManualAddress());
		setSnpAgentIsisMaxAddress(protocol.getSnpAgentIsisMaxAddress());
		setSnpAgentIsisOrigLsp(protocol.getSnpAgentIsisOrigLsp());
		setSnpAgentIsisOwnLsp(protocol.getSnpAgentIsisOwnLsp());
		setSnpAgentIsisProtocolSupport(protocol.getSnpAgentIsisProtocolSupport());
		setSnpAgentIsisRegected(protocol.getSnpAgentIsisRegected());
		setSnpAgentIsisSequenceNumber(protocol.getSnpAgentIsisSequenceNumber());
		setSnpAgentIsisVersionSkew(protocol.getSnpAgentIsisVersionSkew());
		setSpfPriority(protocol.getSpfPriority());
		setSpfDurationTime(protocol.getSpfDurationTime());
		setSummaryIpAddress(protocol.getSummaryIpAddress());
		setSummaryMask(protocol.getSummaryMask());
		setSummaryAvoidFeedBack(protocol.getSummaryAvoidFeedBack());
		setSummaryGenerateNullRoute(protocol.getSummaryGenerateNullRoute());
		setSummaryTag(protocol.getSummaryTag());
		setSummaryLevel(protocol.getSummaryLevel());
		setTimerLspMaxAge(protocol.getTimerLspMaxAge());
		setTimerLspRefresh(protocol.getTimerLspRefresh());
		setVirtualSystem(protocol.getVirtualSystem());
		setCommands(protocol.getCommands());
		setIsisPreferences(protocol.getIsisPreferences());
		setFilterPolicyEXAclNumber(protocol.getFilterPolicyEXAclNumber());
		setFilterPolicyEXAclName(protocol.getFilterPolicyEXAclName());
		setFilterPolicyEXIpPrefixName(protocol.getFilterPolicyEXIpPrefixName());
		setFilterPolicyEXRoutePolicy(protocol.getFilterPolicyEXRoutePolicy());
		setFilterPolicyEXProtocol(protocol.getFilterPolicyEXProtocol());
		setFilterPolicyEXProcessId(protocol.getFilterPolicyEXProcessId());
		setImportRouteIsisLevel(protocol.getImportRouteIsisLevel());
		setImportRouteIsisAclNumber(protocol.getImportRouteIsisAclNumber());
		setImportRouteIsisAclName(protocol.getImportRouteIsisAclName());
		setImportRouteIsisIpPrefixName(protocol.getImportRouteIsisIpPrefixName());
		setImportRouteIsisPolicy(protocol.getImportRouteIsisPolicy());
		setImportRouteIsisTag(protocol.getImportRouteIsisTag());
		setVpn(protocol.getVpn());
		setRouterId(protocol.getRouterId());
		setLogPeerChange(protocol.getLogPeerChange());
		setLogPeerChangeEnabled(protocol.getLogPeerChangeEnabled());
		setLogPeerChangeTopology(protocol.getLogPeerChangeTopology());
		setDumpsScript(protocol.getDumpsScript());

	}

	@Column(name = "Vpn", nullable = true)
	public String getVpn() {
		return vpn;
	}

	public void setVpn(String vpn) {
		this.vpn = vpn;
	}

	@Column(name = "RouterId", nullable = true)
	public String getRouterId() {
		return routerId;
	}

	public void setRouterId(String routerId) {
		this.routerId = routerId;
	}

	@Column(name = "SnpAgentIsisAthTypeFailure", nullable = true)
	public Boolean getSnpAgentIsisAthTypeFailure() {
		return snpAgentIsisAthTypeFailure;
	}

	public void setSnpAgentIsisAthTypeFailure(Boolean snpAgentIsisAthTypeFailure) {
		this.snpAgentIsisAthTypeFailure = snpAgentIsisAthTypeFailure;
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

	@Column(name = "LogPeerChangeEnabled", nullable = true)
	public Boolean getLogPeerChangeEnabled() {
		return logPeerChangeEnabled;
	}

	public void setLogPeerChangeEnabled(Boolean logPeerChangeEnabled) {
		this.logPeerChangeEnabled = logPeerChangeEnabled;
	}

	@Column(name = "LogPeerChange", nullable = true)
	public String getLogPeerChange() {
		return logPeerChange;
	}

	public void setLogPeerChange(String logPeerChange) {
		this.logPeerChange = logPeerChange;
	}

	@Column(name = "LogPeerChangeTopology", nullable = true)
	public Boolean getLogPeerChangeTopology() {
		return logPeerChangeTopology;
	}

	public void setLogPeerChangeTopology(Boolean logPeerChangeTopology) {
		this.logPeerChangeTopology = logPeerChangeTopology;
	}

}
