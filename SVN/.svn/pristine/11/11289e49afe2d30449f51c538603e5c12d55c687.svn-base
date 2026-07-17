package com.nettom.ace.ucmdb.domain.model.network.mpls;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.BfdSessions;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MplsLspTriggerPolicy;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MplsTeMetricType;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.CommandLineProtocol;

@Entity
public class EquipmentMplsConfiguration extends NepObject implements CommandLineProtocol {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	private static final String IS_LDP = "isLdp";
	private static final String IS_EXPPLICIT_PATH = "isExplicitPath";
	private static final String IS_MPLS = "isMpls";

	private String nodeId;
	private PossibleNodeType nodeType;

	private String versionId;

	// MPLS
	private Boolean enableMpls = false;
	private Boolean enableMplsL2Vpn = false;
	private String vpnInstance;
	private String remotePeerName;
	private String mplsLsrId;
	private Boolean mplsPassive = false;
	private Long ct4 = 0L;
	private Long ct5 = 0L;
	private Long ct6 = 0L;
	private Long ct7 = 0L;
	private MplsLspTriggerPolicy lspTriggerType;
	private String lspTriggeIpPrefixName;
	private Integer mplsBfdMinTxInterval = 100;
	private Integer mplsBfdMinRxInterval = 100;
	private Integer mplsBfdDetectMltiplier = 3;
	private BfdSessions bfdSessions;
	private String nextHopAddress;
	private String outgoingInterface;
	private String listName;
	private Boolean enableMplsTe = false;
	private Boolean mplsTeAutoFrr = false;
	private Integer mplsTeBfdMinTxInterval = 100;
	private Integer mplsTeBfdMinRxInterval = 100;
	private Integer mplsTeBfdDetectMltiplier = 3;
	private Boolean mplsTeCspf = false;
	private MplsTeMetricType metric;
	private Boolean mplsTePathSelectionPverload = false;
	private Boolean enableMplsBfd = false;
	private Boolean enableMplsTeBfd = false;
	private Boolean enableBandwidth = false;
	private Boolean enableMplsLdp = false;

	// LDP
	private MplsLspTriggerPolicy autoFrrLspTriggerType;
	private String autoFrrLspTriggeIpPrefixName;
	private Boolean enableGracefulRestart = false;
	private Integer timeNeighborLiveness = 3;
	private Integer timerReconnect = 3;
	private Integer timerRecovery = 3;
	private String ldpLsrId;
	private Integer timerHelloHoldInterval = 3;

	// RSVP-TE
	private Boolean mplsRsvpTe;
	private Boolean mplsRsvpTeHello;
	private Integer basicRestartTime;
	private Boolean mplsRsvpTeHelloFullGr;
	private Integer mplsRsvpTeKeepMultiplier;
	private Integer mplsRsvpTeTimerHello;

	// Explicit-Path
	private String dumpsScript;
	private String commandLine;

	// Constructors
	/** default constructor */
	public EquipmentMplsConfiguration() {
	}

	/** minimal constructor */
	public EquipmentMplsConfiguration(String id) {
		this.id = id;
	}

	public EquipmentMplsConfiguration(String nodeId, PossibleNodeType nodeType) {
		this.nodeId = nodeId;
		this.nodeType = nodeType;
	}

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column
	public Boolean getEnableMpls() {
		return enableMpls;
	}

	public void setEnableMpls(Boolean enableMpls) {
		this.enableMpls = enableMpls;
	}

	@Column
	public Boolean getEnableMplsL2Vpn() {
		return enableMplsL2Vpn;
	}

	public void setEnableMplsL2Vpn(Boolean enableMplsL2Vpn) {
		this.enableMplsL2Vpn = enableMplsL2Vpn;
	}

	@Column
	public String getVpnInstance() {
		return vpnInstance;
	}

	public void setVpnInstance(String vpnInstance) {
		this.vpnInstance = vpnInstance;
	}

	@Column
	public String getRemotePeerName() {
		return remotePeerName;
	}

	public void setRemotePeerName(String remotePeerName) {
		this.remotePeerName = remotePeerName;
	}

	@Column
	public String getMplsLsrId() {
		return mplsLsrId;
	}

	public void setMplsLsrId(String mplsLsrId) {
		this.mplsLsrId = mplsLsrId;
	}

	@Column
	public Boolean getMplsPassive() {
		return mplsPassive;
	}

	public void setMplsPassive(Boolean mplsPassive) {
		this.mplsPassive = mplsPassive;
	}

	@Column
	public Long getCt4() {
		return ct4;
	}

	public void setCt4(Long ct4) {
		this.ct4 = ct4;
	}

	@Column
	public Long getCt5() {
		return ct5;
	}

	public void setCt5(Long ct5) {
		this.ct5 = ct5;
	}

	@Column
	public Long getCt6() {
		return ct6;
	}

	public void setCt6(Long ct6) {
		this.ct6 = ct6;
	}

	@Column
	public Long getCt7() {
		return ct7;
	}

	public void setCt7(Long ct7) {
		this.ct7 = ct7;
	}

	@Column
	public MplsLspTriggerPolicy getLspTriggerType() {
		return lspTriggerType;
	}

	public void setLspTriggerType(MplsLspTriggerPolicy lspTriggerType) {
		this.lspTriggerType = lspTriggerType;
	}

	@Column
	public String getLspTriggeIpPrefixName() {
		return lspTriggeIpPrefixName;
	}

	public void setLspTriggeIpPrefixName(String lspTriggeIpPrefixName) {
		this.lspTriggeIpPrefixName = lspTriggeIpPrefixName;
	}

	@Column
	public Integer getMplsBfdMinTxInterval() {
		return mplsBfdMinTxInterval;
	}

	public void setMplsBfdMinTxInterval(Integer mplsBfdMinTxInterval) {
		this.mplsBfdMinTxInterval = mplsBfdMinTxInterval;
	}

	@Column
	public Integer getMplsBfdMinRxInterval() {
		return mplsBfdMinRxInterval;
	}

	public void setMplsBfdMinRxInterval(Integer mplsBfdMinRxInterval) {
		this.mplsBfdMinRxInterval = mplsBfdMinRxInterval;
	}

	@Column
	public Integer getMplsBfdDetectMltiplier() {
		return mplsBfdDetectMltiplier;
	}

	public void setMplsBfdDetectMltiplier(Integer mplsBfdDetectMltiplier) {
		this.mplsBfdDetectMltiplier = mplsBfdDetectMltiplier;
	}

	@Column
	public BfdSessions getBfdSessions() {
		return bfdSessions;
	}

	public void setBfdSessions(BfdSessions bfdSessions) {
		this.bfdSessions = bfdSessions;
	}

	@Column
	public String getNextHopAddress() {
		return nextHopAddress;
	}

	public void setNextHopAddress(String nextHopAddress) {
		this.nextHopAddress = nextHopAddress;
	}

	@Column
	public String getOutgoingInterface() {
		return outgoingInterface;
	}

	public void setOutgoingInterface(String outgoingInterface) {
		this.outgoingInterface = outgoingInterface;
	}

	@Column
	public String getListName() {
		return listName;
	}

	public void setListName(String listName) {
		this.listName = listName;
	}

	@Column
	public Boolean getEnableMplsTe() {
		return enableMplsTe;
	}

	public void setEnableMplsTe(Boolean enableMplsTe) {
		this.enableMplsTe = enableMplsTe;
	}

	@Column
	public Boolean getMplsTeAutoFrr() {
		return mplsTeAutoFrr;
	}

	public void setMplsTeAutoFrr(Boolean mplsTeAutoFrr) {
		this.mplsTeAutoFrr = mplsTeAutoFrr;
	}

	@Column
	public Integer getMplsTeBfdMinTxInterval() {
		return mplsTeBfdMinTxInterval;
	}

	public void setMplsTeBfdMinTxInterval(Integer mplsTeBfdMinTxInterval) {
		this.mplsTeBfdMinTxInterval = mplsTeBfdMinTxInterval;
	}

	@Column
	public Integer getMplsTeBfdMinRxInterval() {
		return mplsTeBfdMinRxInterval;
	}

	public void setMplsTeBfdMinRxInterval(Integer mplsTeBfdMinRxInterval) {
		this.mplsTeBfdMinRxInterval = mplsTeBfdMinRxInterval;
	}

	@Column
	public Integer getMplsTeBfdDetectMltiplier() {
		return mplsTeBfdDetectMltiplier;
	}

	public void setMplsTeBfdDetectMltiplier(Integer mplsTeBfdDetectMltiplier) {
		this.mplsTeBfdDetectMltiplier = mplsTeBfdDetectMltiplier;
	}

	@Column
	public Boolean getMplsTeCspf() {
		return mplsTeCspf;
	}

	public void setMplsTeCspf(Boolean mplsTeCspf) {
		this.mplsTeCspf = mplsTeCspf;
	}

	@Column
	public MplsTeMetricType getMetric() {
		return metric;
	}

	public void setMetric(MplsTeMetricType metric) {
		this.metric = metric;
	}

	@Column
	public Boolean getMplsTePathSelectionPverload() {
		return mplsTePathSelectionPverload;
	}

	public void setMplsTePathSelectionPverload(Boolean mplsTePathSelectionPverload) {
		this.mplsTePathSelectionPverload = mplsTePathSelectionPverload;
	}

	@Column
	public Boolean getEnableMplsBfd() {
		return enableMplsBfd;
	}

	public void setEnableMplsBfd(Boolean enableMplsBfd) {
		this.enableMplsBfd = enableMplsBfd;
	}

	@Column
	public Boolean getEnableMplsTeBfd() {
		return enableMplsTeBfd;
	}

	public void setEnableMplsTeBfd(Boolean enableMplsTeBfd) {
		this.enableMplsTeBfd = enableMplsTeBfd;
	}

	@Column
	public Boolean getEnableBandwidth() {
		return enableBandwidth;
	}

	public void setEnableBandwidth(Boolean enableBandwidth) {
		this.enableBandwidth = enableBandwidth;
	}

	@Column
	public Boolean getEnableMplsLdp() {
		return enableMplsLdp;
	}

	public void setEnableMplsLdp(Boolean enableMplsLdp) {
		this.enableMplsLdp = enableMplsLdp;
	}

	@Column
	public MplsLspTriggerPolicy getAutoFrrLspTriggerType() {
		return autoFrrLspTriggerType;
	}

	public void setAutoFrrLspTriggerType(MplsLspTriggerPolicy autoFrrLspTriggerType) {
		this.autoFrrLspTriggerType = autoFrrLspTriggerType;
	}

	@Column
	public String getAutoFrrLspTriggeIpPrefixName() {
		return autoFrrLspTriggeIpPrefixName;
	}

	public void setAutoFrrLspTriggeIpPrefixName(String autoFrrLspTriggeIpPrefixName) {
		this.autoFrrLspTriggeIpPrefixName = autoFrrLspTriggeIpPrefixName;
	}

	@Column
	public Boolean getEnableGracefulRestart() {
		return enableGracefulRestart;
	}

	public void setEnableGracefulRestart(Boolean enableGracefulRestart) {
		this.enableGracefulRestart = enableGracefulRestart;
	}

	@Column
	public Integer getTimeNeighborLiveness() {
		return timeNeighborLiveness;
	}

	public void setTimeNeighborLiveness(Integer timeNeighborLiveness) {
		this.timeNeighborLiveness = timeNeighborLiveness;
	}

	@Column
	public Integer getTimerReconnect() {
		return timerReconnect;
	}

	public void setTimerReconnect(Integer timerReconnect) {
		this.timerReconnect = timerReconnect;
	}

	@Column
	public Integer getTimerRecovery() {
		return timerRecovery;
	}

	public void setTimerRecovery(Integer timerRecovery) {
		this.timerRecovery = timerRecovery;
	}

	@Column
	public String getLdpLsrId() {
		return ldpLsrId;
	}

	public void setLdpLsrId(String ldpLsrId) {
		this.ldpLsrId = ldpLsrId;
	}

	@Column
	public Integer getTimerHelloHoldInterval() {
		return timerHelloHoldInterval;
	}

	public void setTimerHelloHoldInterval(Integer timerHelloHoldInterval) {
		this.timerHelloHoldInterval = timerHelloHoldInterval;
	}

	@Column
	public Boolean getMplsRsvpTe() {
		return mplsRsvpTe;
	}

	public void setMplsRsvpTe(Boolean mplsRsvpTe) {
		this.mplsRsvpTe = mplsRsvpTe;
	}

	@Column
	public Boolean getMplsRsvpTeHello() {
		return mplsRsvpTeHello;
	}

	public void setMplsRsvpTeHello(Boolean mplsRsvpTeHello) {
		this.mplsRsvpTeHello = mplsRsvpTeHello;
	}

	@Column
	public Integer getBasicRestartTime() {
		return basicRestartTime;
	}

	public void setBasicRestartTime(Integer basicRestartTime) {
		this.basicRestartTime = basicRestartTime;
	}

	@Column
	public Boolean getMplsRsvpTeHelloFullGr() {
		return mplsRsvpTeHelloFullGr;
	}

	public void setMplsRsvpTeHelloFullGr(Boolean mplsRsvpTeHelloFullGr) {
		this.mplsRsvpTeHelloFullGr = mplsRsvpTeHelloFullGr;
	}

	@Column
	public Integer getMplsRsvpTeKeepMultiplier() {
		return mplsRsvpTeKeepMultiplier;
	}

	public void setMplsRsvpTeKeepMultiplier(Integer mplsRsvpTeKeepMultiplier) {
		this.mplsRsvpTeKeepMultiplier = mplsRsvpTeKeepMultiplier;
	}

	@Column
	public Integer getMplsRsvpTeTimerHello() {
		return mplsRsvpTeTimerHello;
	}

	public void setMplsRsvpTeTimerHello(Integer mplsRsvpTeTimerHello) {
		this.mplsRsvpTeTimerHello = mplsRsvpTeTimerHello;
	}

	@Column(name = "DUMPS_SCRIPT")
	@Lob
	public String getDumpsScript() {
		return dumpsScript;
	}

	public void setDumpsScript(String dumpsScript) {
		this.dumpsScript = dumpsScript;
	}

	@Column(name = "COMMAND_LINE")
	@Lob
	public String getCommandLine() {
		return commandLine;
	}

	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;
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
		if (mplsLsrId != null) {
			generatedId += mplsLsrId + "_";
		}
		if (nextHopAddress != null) {
			generatedId += nextHopAddress + "_";
		}
		if (autoFrrLspTriggeIpPrefixName != null) {
			generatedId += autoFrrLspTriggeIpPrefixName + "_";
		}
		if (versionId != null) {
			generatedId += versionId + "_";
		}
		if (vpnInstance != null) {
			generatedId += vpnInstance + "_";
		}
		setId(generatedId);
	}
}
