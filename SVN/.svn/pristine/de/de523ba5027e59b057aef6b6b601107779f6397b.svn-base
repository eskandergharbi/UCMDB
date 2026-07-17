package com.nettom.ace.ucmdb.domain.dto;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PortDirection;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleIsisLevel;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TranceiverMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionDirection;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.AuthenticationType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CPOSChannelType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface.RingInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType;

public class NodeInterfaceDTO {
	private String id;
	private NodeInterfaceType interfaceType;
	private Integer interfaceIndex = 0;
	private String trLinkId;
	private Long linkPiece;
	private String trafficSource;
	private String level1LinkId;
	private TransmissionDirection transmissionDirection;
	private String externalStateDescription;
	private String lambdaName;
	private PortDirection portDirection;
	private String ipOspfCost;
	private String capacity;
	private String sfpDescription;
	private String lastSfpdescription;
	private AdminStatus adminStatus;
	private String nodeInterfaceStatus;


	//-----Start Transceiver Attributes----

	private TranceiverMode mode;
	private Float loss, osnrTolerance;
	private Float chromaticDispersion;
	private Float frequency;
	private Integer lambda;
	private Float distance;

	private String acronym;
	private String partnumber;
	private String softwareVersion;
	private String transceiverDesc;
	private String serial;

	private Integer channel;

	private Float dispersionTolerance;
	private Float maxOpPwrOutput;
	private Float maxOptRecSensibility;
	private Float maxOutExtinction;
	private Float maxPwrConsumption;
	private Float minOptRecSensibility;
	private Float minOptPwrOutput;
	private Float minOutExtinction;
	private Float minPwrConsumption;
	private ConnectorType connector;
	private String maxModulation;
	private String logicalPortName;
	private String stationName;
	private Integer logicalInterface;
	private RingInterfaceConfiguration physicalInterface;
    private String index;
    private String interfaceName;
    private String ipData;
    private String ipDataV6;
    private String linkLocalAddress;
    private InterfaceState nodeState = InterfaceState.UP;
    private String description;
    private String routeMap;
    private Boolean hasSubInterface;
    private String vlanId;
    private String cVlanId;
    private String vlanSetTrunk;
    private PossibleIsisLevel possibleLevel;
    private Float actualDemandsMbps;
    private String  realPortName;
	
	// MPLS attribtues
    private Boolean enableMplsConfiguration;
    private Boolean enableMplsLdp;
    private Integer delay;
    private Integer enableMtu;
    private Boolean mplsTsvpTe;
    private AuthenticationType authentication;
    private String authenticationKey;
    private String keychainName;
    private Boolean enableHello;
    private Boolean enableMplsTe;
    private String mplsL2vcIp;
    private Integer mplsl2vcId;

	private String dumpsScript;
	private String commandLine;
	private CPOSChannelType cposChannelType;
	private String physicalAddress;//MAC
	
	private String portChannelId; // reference for portChannelInterface
	private PortChannelMode portChannelMode;
	private String versionId;
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public NodeInterfaceType getInterfaceType() {
		return interfaceType;
	}
	public void setInterfaceType(NodeInterfaceType interfaceType) {
		this.interfaceType = interfaceType;
	}
	public Integer getInterfaceIndex() {
		return interfaceIndex;
	}
	public void setInterfaceIndex(Integer interfaceIndex) {
		this.interfaceIndex = interfaceIndex;
	}
	public String getTrLinkId() {
		return trLinkId;
	}
	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}
	public Long getLinkPiece() {
		return linkPiece;
	}
	public void setLinkPiece(Long linkPiece) {
		this.linkPiece = linkPiece;
	}
	public String getTrafficSource() {
		return trafficSource;
	}
	public void setTrafficSource(String trafficSource) {
		this.trafficSource = trafficSource;
	}
	public String getLevel1LinkId() {
		return level1LinkId;
	}
	public void setLevel1LinkId(String level1LinkId) {
		this.level1LinkId = level1LinkId;
	}
	public TransmissionDirection getTransmissionDirection() {
		return transmissionDirection;
	}
	public void setTransmissionDirection(TransmissionDirection transmissionDirection) {
		this.transmissionDirection = transmissionDirection;
	}
	public String getExternalStateDescription() {
		return externalStateDescription;
	}
	public void setExternalStateDescription(String externalStateDescription) {
		this.externalStateDescription = externalStateDescription;
	}
	public String getLambdaName() {
		return lambdaName;
	}
	public void setLambdaName(String lambdaName) {
		this.lambdaName = lambdaName;
	}
	public PortDirection getPortDirection() {
		return portDirection;
	}
	public void setPortDirection(PortDirection portDirection) {
		this.portDirection = portDirection;
	}
	public String getIpOspfCost() {
		return ipOspfCost;
	}
	public void setIpOspfCost(String ipOspfCost) {
		this.ipOspfCost = ipOspfCost;
	}
	public String getCapacity() {
		return capacity;
	}
	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}
	public String getSfpDescription() {
		return sfpDescription;
	}
	public void setSfpDescription(String sfpDescription) {
		this.sfpDescription = sfpDescription;
	}
	public String getLastSfpdescription() {
		return lastSfpdescription;
	}
	public void setLastSfpdescription(String lastSfpdescription) {
		this.lastSfpdescription = lastSfpdescription;
	}
	public AdminStatus getAdminStatus() {
		return adminStatus;
	}
	public void setAdminStatus(AdminStatus adminStatus) {
		this.adminStatus = adminStatus;
	}
	public String getNodeInterfaceStatus() {
		return nodeInterfaceStatus;
	}
	public void setNodeInterfaceStatus(String nodeInterfaceStatus) {
		this.nodeInterfaceStatus = nodeInterfaceStatus;
	}
	public TranceiverMode getMode() {
		return mode;
	}
	public void setMode(TranceiverMode mode) {
		this.mode = mode;
	}
	public Float getLoss() {
		return loss;
	}
	public void setLoss(Float loss) {
		this.loss = loss;
	}
	public Float getOsnrTolerance() {
		return osnrTolerance;
	}
	public void setOsnrTolerance(Float osnrTolerance) {
		this.osnrTolerance = osnrTolerance;
	}
	public Float getChromaticDispersion() {
		return chromaticDispersion;
	}
	public void setChromaticDispersion(Float chromaticDispersion) {
		this.chromaticDispersion = chromaticDispersion;
	}
	public Float getFrequency() {
		return frequency;
	}
	public void setFrequency(Float frequency) {
		this.frequency = frequency;
	}
	public Integer getLambda() {
		return lambda;
	}
	public void setLambda(Integer lambda) {
		this.lambda = lambda;
	}
	public Float getDistance() {
		return distance;
	}
	public void setDistance(Float distance) {
		this.distance = distance;
	}
	public String getAcronym() {
		return acronym;
	}
	public void setAcronym(String acronym) {
		this.acronym = acronym;
	}
	public String getPartnumber() {
		return partnumber;
	}
	public void setPartnumber(String partnumber) {
		this.partnumber = partnumber;
	}
	public String getSoftwareVersion() {
		return softwareVersion;
	}
	public void setSoftwareVersion(String softwareVersion) {
		this.softwareVersion = softwareVersion;
	}
	public String getTransceiverDesc() {
		return transceiverDesc;
	}
	public void setTransceiverDesc(String transceiverDesc) {
		this.transceiverDesc = transceiverDesc;
	}
	public String getSerial() {
		return serial;
	}
	public void setSerial(String serial) {
		this.serial = serial;
	}
	public Integer getChannel() {
		return channel;
	}
	public void setChannel(Integer channel) {
		this.channel = channel;
	}
	public Float getDispersionTolerance() {
		return dispersionTolerance;
	}
	public void setDispersionTolerance(Float dispersionTolerance) {
		this.dispersionTolerance = dispersionTolerance;
	}
	public Float getMaxOpPwrOutput() {
		return maxOpPwrOutput;
	}
	public void setMaxOpPwrOutput(Float maxOpPwrOutput) {
		this.maxOpPwrOutput = maxOpPwrOutput;
	}
	public Float getMaxOptRecSensibility() {
		return maxOptRecSensibility;
	}
	public void setMaxOptRecSensibility(Float maxOptRecSensibility) {
		this.maxOptRecSensibility = maxOptRecSensibility;
	}
	public Float getMaxOutExtinction() {
		return maxOutExtinction;
	}
	public void setMaxOutExtinction(Float maxOutExtinction) {
		this.maxOutExtinction = maxOutExtinction;
	}
	public Float getMaxPwrConsumption() {
		return maxPwrConsumption;
	}
	public void setMaxPwrConsumption(Float maxPwrConsumption) {
		this.maxPwrConsumption = maxPwrConsumption;
	}
	public Float getMinOptRecSensibility() {
		return minOptRecSensibility;
	}
	public void setMinOptRecSensibility(Float minOptRecSensibility) {
		this.minOptRecSensibility = minOptRecSensibility;
	}
	public Float getMinOptPwrOutput() {
		return minOptPwrOutput;
	}
	public void setMinOptPwrOutput(Float minOptPwrOutput) {
		this.minOptPwrOutput = minOptPwrOutput;
	}
	public Float getMinOutExtinction() {
		return minOutExtinction;
	}
	public void setMinOutExtinction(Float minOutExtinction) {
		this.minOutExtinction = minOutExtinction;
	}
	public Float getMinPwrConsumption() {
		return minPwrConsumption;
	}
	public void setMinPwrConsumption(Float minPwrConsumption) {
		this.minPwrConsumption = minPwrConsumption;
	}
	public ConnectorType getConnector() {
		return connector;
	}
	public void setConnector(ConnectorType connector) {
		this.connector = connector;
	}
	public String getMaxModulation() {
		return maxModulation;
	}
	public void setMaxModulation(String maxModulation) {
		this.maxModulation = maxModulation;
	}
	public String getLogicalPortName() {
		return logicalPortName;
	}
	public void setLogicalPortName(String logicalPortName) {
		this.logicalPortName = logicalPortName;
	}
	public String getStationName() {
		return stationName;
	}
	public void setStationName(String stationName) {
		this.stationName = stationName;
	}
	public Integer getLogicalInterface() {
		return logicalInterface;
	}
	public void setLogicalInterface(Integer logicalInterface) {
		this.logicalInterface = logicalInterface;
	}
	public RingInterfaceConfiguration getPhysicalInterface() {
		return physicalInterface;
	}
	public void setPhysicalInterface(RingInterfaceConfiguration physicalInterface) {
		this.physicalInterface = physicalInterface;
	}
	public String getIndex() {
		return index;
	}
	public void setIndex(String index) {
		this.index = index;
	}
	public String getInterfaceName() {
		return interfaceName;
	}
	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}
	public String getIpData() {
		return ipData;
	}
	public void setIpData(String ipData) {
		this.ipData = ipData;
	}
	public String getIpDataV6() {
		return ipDataV6;
	}
	public void setIpDataV6(String ipDataV6) {
		this.ipDataV6 = ipDataV6;
	}
	public String getLinkLocalAddress() {
		return linkLocalAddress;
	}
	public void setLinkLocalAddress(String linkLocalAddress) {
		this.linkLocalAddress = linkLocalAddress;
	}
	public InterfaceState getNodeState() {
		return nodeState;
	}
	public void setNodeState(InterfaceState nodeState) {
		this.nodeState = nodeState;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getRouteMap() {
		return routeMap;
	}
	public void setRouteMap(String routeMap) {
		this.routeMap = routeMap;
	}
	public Boolean getHasSubInterface() {
		return hasSubInterface;
	}
	public void setHasSubInterface(Boolean hasSubInterface) {
		this.hasSubInterface = hasSubInterface;
	}
	public String getVlanId() {
		return vlanId;
	}
	public void setVlanId(String vlanId) {
		this.vlanId = vlanId;
	}
	public String getcVlanId() {
		return cVlanId;
	}
	public void setcVlanId(String cVlanId) {
		this.cVlanId = cVlanId;
	}
	public String getVlanSetTrunk() {
		return vlanSetTrunk;
	}
	public void setVlanSetTrunk(String vlanSetTrunk) {
		this.vlanSetTrunk = vlanSetTrunk;
	}
	public PossibleIsisLevel getPossibleLevel() {
		return possibleLevel;
	}
	public void setPossibleLevel(PossibleIsisLevel possibleLevel) {
		this.possibleLevel = possibleLevel;
	}
	public Float getActualDemandsMbps() {
		return actualDemandsMbps;
	}
	public void setActualDemandsMbps(Float actualDemandsMbps) {
		this.actualDemandsMbps = actualDemandsMbps;
	}
	public String getRealPortName() {
		return realPortName;
	}
	public void setRealPortName(String realPortName) {
		this.realPortName = realPortName;
	}
	public Boolean getEnableMplsConfiguration() {
		return enableMplsConfiguration;
	}
	public void setEnableMplsConfiguration(Boolean enableMplsConfiguration) {
		this.enableMplsConfiguration = enableMplsConfiguration;
	}
	public Boolean getEnableMplsLdp() {
		return enableMplsLdp;
	}
	public void setEnableMplsLdp(Boolean enableMplsLdp) {
		this.enableMplsLdp = enableMplsLdp;
	}
	public Integer getDelay() {
		return delay;
	}
	public void setDelay(Integer delay) {
		this.delay = delay;
	}
	public Integer getEnableMtu() {
		return enableMtu;
	}
	public void setEnableMtu(Integer enableMtu) {
		this.enableMtu = enableMtu;
	}
	public Boolean getMplsTsvpTe() {
		return mplsTsvpTe;
	}
	public void setMplsTsvpTe(Boolean mplsTsvpTe) {
		this.mplsTsvpTe = mplsTsvpTe;
	}
	public AuthenticationType getAuthentication() {
		return authentication;
	}
	public void setAuthentication(AuthenticationType authentication) {
		this.authentication = authentication;
	}
	public String getAuthenticationKey() {
		return authenticationKey;
	}
	public void setAuthenticationKey(String authenticationKey) {
		this.authenticationKey = authenticationKey;
	}
	public String getKeychainName() {
		return keychainName;
	}
	public void setKeychainName(String keychainName) {
		this.keychainName = keychainName;
	}
	public Boolean getEnableHello() {
		return enableHello;
	}
	public void setEnableHello(Boolean enableHello) {
		this.enableHello = enableHello;
	}
	public Boolean getEnableMplsTe() {
		return enableMplsTe;
	}
	public void setEnableMplsTe(Boolean enableMplsTe) {
		this.enableMplsTe = enableMplsTe;
	}
	public String getMplsL2vcIp() {
		return mplsL2vcIp;
	}
	public void setMplsL2vcIp(String mplsL2vcIp) {
		this.mplsL2vcIp = mplsL2vcIp;
	}
	public Integer getMplsl2vcId() {
		return mplsl2vcId;
	}
	public void setMplsl2vcId(Integer mplsl2vcId) {
		this.mplsl2vcId = mplsl2vcId;
	}
	public String getDumpsScript() {
		return dumpsScript;
	}
	public void setDumpsScript(String dumpsScript) {
		this.dumpsScript = dumpsScript;
	}
	public String getCommandLine() {
		return commandLine;
	}
	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;
	}
	public CPOSChannelType getCposChannelType() {
		return cposChannelType;
	}
	public void setCposChannelType(CPOSChannelType cposChannelType) {
		this.cposChannelType = cposChannelType;
	}
	public String getPhysicalAddress() {
		return physicalAddress;
	}
	public void setPhysicalAddress(String physicalAddress) {
		this.physicalAddress = physicalAddress;
	}
	public String getPortChannelId() {
		return portChannelId;
	}
	public void setPortChannelId(String portChannelId) {
		this.portChannelId = portChannelId;
	}
	public PortChannelMode getPortChannelMode() {
		return portChannelMode;
	}
	public void setPortChannelMode(PortChannelMode portChannelMode) {
		this.portChannelMode = portChannelMode;
	}
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
}
