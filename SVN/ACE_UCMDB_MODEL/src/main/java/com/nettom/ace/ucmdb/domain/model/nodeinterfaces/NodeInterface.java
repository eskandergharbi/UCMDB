package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Lob;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PortDirection;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TranceiverMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionDirection;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.PortChannelMode;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType;

@Entity
public class NodeInterface extends AbstractInterface implements IElementWithName {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	protected NodeInterfaceType interfaceType;
	protected Integer interfaceIndex = 0;
	protected String trLinkId;
	protected Long linkPiece;
	protected String trafficSource;
	protected String level1LinkId;
	protected TransmissionDirection transmissionDirection;
	protected String nodeBoardId;
	protected String externalStateDescription;
	protected String lambdaName;
	protected PortDirection portDirection;
	protected String ipOspfCost;
	protected String capacity;
	protected String sfpDescription;
	private String lastSfpdescription;

	protected AdminStatus adminStatus = AdminStatus.NOSHUTDOWN;
	private String nodeInterfaceStatus;
	protected String nodeId;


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

	protected String maxModulation;

	protected String logicalPortName;

	private String stationName;
	private Integer logicalInterface;
	private RingInterfaceConfiguration physicalInterface;
    private String index;
    private String dumpsSerialNumber;
	//--End ---

	public NodeInterface() {

	}

	public NodeInterface(String id) {
		super();
		this.id = id;
	}

	public NodeInterface( int indexOnBoard, NodeInterfaceType nodeInterfaceType,String portCaption) {


		this();
		setInterfaceIndex(indexOnBoard);
		setInterfaceType(nodeInterfaceType);
		setInterfaceName(portCaption);
		setIndex(portCaption);
		setNodeState(InterfaceState.UP);
		//setHasFunctionnality(true);
	}

	@Column(name = "InterfaceType")
	@Enumerated(value = EnumType.STRING)
	public NodeInterfaceType getInterfaceType() {
		if(interfaceType == null)
			return NodeInterfaceType.UNKNOWN;
		return interfaceType;
	}

	public void setInterfaceType(NodeInterfaceType interfaceType) {
		this.interfaceType = interfaceType;
	}

	@Column(name = "interfaceindex")
	public Integer getInterfaceIndex() {
		return interfaceIndex;
	}

	public void setInterfaceIndex(Integer interfaceIndex) {
		this.interfaceIndex = interfaceIndex;
	}
	@Lob
	@Column(name = "TR_LINK_ID")
	public String getTrLinkId() {
		return trLinkId;
	}

	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}

	@Column(name = "TransmissionDirection")
	public TransmissionDirection getTransmissionDirection() {
		return transmissionDirection;
	}

	public void setTransmissionDirection(TransmissionDirection transmissionDirection) {
		this.transmissionDirection = transmissionDirection;
	}

	@Column(name = "NodeBoardId")
	public String getNodeBoardId() {
		return nodeBoardId;
	}

	public void setNodeBoardId(String nodeBoardId) {
		this.nodeBoardId = nodeBoardId;
	}

	@Column(name = "EXTERNALSTATEDESCRIPTION")
	public String getExternalStateDescription() {
		return externalStateDescription;
	}

	public void setExternalStateDescription(String externalStateDescription) {
		this.externalStateDescription = externalStateDescription;
	}

	@Override
	@Transient
	public boolean isLoopBack() {
		return false;
	}

	@Column(name = "lambdaname")
	public String getLambdaName() {
		return lambdaName;
	}

	public void setLambdaName(String lambdaName) {
		this.lambdaName = lambdaName;
	}

	@Column(name = "portDirection")
	public PortDirection getPortDirection() {
		return portDirection;
	}

	public void setPortDirection(PortDirection portDirection) {
		this.portDirection = portDirection;
	}

	@Column(name = "ipOspfCost")
	public String getIpOspfCost() {
		return ipOspfCost;
	}

	public void setIpOspfCost(String ipOspfCost) {
		this.ipOspfCost = ipOspfCost;
	}

	@Column(name = "capacity")
	public String getCapacity() {
		return capacity;
	}

	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}

	@Column(name = "sfpDescription")
	public String getSfpDescription() {
		return sfpDescription;
	}

	public void setSfpDescription(String sfpdescription) {
		/**
		 * This logic has been added to ensure correct saving for Asset Tracking.
		 */
		String localVar = (this.sfpDescription==null?"": this.sfpDescription);
		String inputVar = (sfpdescription==null?"": sfpdescription);

		if(!localVar.equals(inputVar))
			this.lastSfpdescription = this.sfpDescription;
		this.sfpDescription = sfpdescription;
	}

	/**
	 * This function is used for asset tracking just to know once removing Tranceiver.
	 * @return
	 */
	@Transient
	public String getLastSfpdescription() {
		return lastSfpdescription;
	}

	@Transient
	public boolean isTransceiver(){
		String sfpDesc = getSfpDescription();
		if(sfpDesc!=null && !sfpDesc.isEmpty()){
			return true;
		}
		return false;
	}

	@Column(name = "adminstatus")
	public AdminStatus getAdminStatus() {
		return adminStatus;
	}

	public void setAdminStatus(UserTypes.AdminStatus adminStatus) {
		this.adminStatus = adminStatus;
	}

	@Column(name = "nodeInterfaceStatusId")
	public String getNodeInterfaceStatus() {
		return nodeInterfaceStatus;
	}

	public void setNodeInterfaceStatus(String nodeInterfaceStatus) {
		this.nodeInterfaceStatus = nodeInterfaceStatus;
	}

	@Transient
	public Set<String> getTrlinkIds() {

		Set<String> trLinkIds = new HashSet<>();

		if(trLinkId != null)
			for (String id : trLinkId.split(":"))
				if(!id.isEmpty() && !id.equals("null"))
                    trLinkIds.add(id);

		return trLinkIds;
	}

	public void addTrlink(String id) {

		Set<String> trlinkIds = getTrlinkIds();
		trlinkIds.add(id);
		setTrlinks(trlinkIds);
	}

	public void removeTrlink(String id) {
		Set<String> trlinkIds = getTrlinkIds();
		trlinkIds.remove(id);
		setTrlinks(trlinkIds);
	}

	public void setTrlinks(Set<String> trlinkIds) {
		StringBuffer buffer = new StringBuffer();
		if(trlinkIds != null)
			for (String trlinkId : trlinkIds)
			{
				buffer.append(trlinkId);
				buffer.append(":");
			}

		String trlinkId = buffer.length() > 1 ? buffer.substring(0, buffer.length() - 1) : null;

		setTrLinkId(trlinkId);
	}

	public boolean hasConnection() {
		Set<String> trlinkIds = getTrlinkIds();
		return trlinkIds != null && trlinkIds.size() > 0;
	}

	@Transient
	public String getCommonLink(Set<String> linkIds) {
		Set<String> trlinkIds = getTrlinkIds();
		for (String linkId : linkIds)
			if(trlinkIds.contains(linkId))
				return linkId;
		return null;
	}
	
	@Transient
	public String getFirstLinkId() {
		if(hasConnection())
			return getTrlinkIds().iterator().next();
		return "";
	}

	@Column(name = "minOptPwrOutput")
	public Float getMinOptPwrOutput() {
		return minOptPwrOutput;
	}

	public void setMinOptPwrOutput(Float minOptPwrOutput) {
		this.minOptPwrOutput = minOptPwrOutput;
	}

	@Column(name = "minOptRecSensibility")
	public Float getMinOptRecSensibility() {
		return minOptRecSensibility;
	}

	public void setMinOptRecSensibility(Float minOptRecSensibility) {
		this.minOptRecSensibility = minOptRecSensibility;
	}

	@Column(name="acronym")
	public String getAcronym() {
		return acronym;
	}

	public void setAcronym(String acronym) {
		this.acronym = acronym;
	}

	@Column(name="partnumber")
	public String getPartnumber() {
		return partnumber;
	}

	public void setPartnumber(String partnumber) {
		this.partnumber = partnumber;
	}

	@Column(name="softwareVersion")
	public String getSoftwareVersion() {
		return softwareVersion;
	}

	public void setSoftwareVersion(String softwareVersion) {
		this.softwareVersion = softwareVersion;
	}

	@Column(name="transceiverDesc")
	public String getTransceiverDesc() {
		return transceiverDesc;
	}

	public void setTransceiverDesc(String transceiverDesc) {
		this.transceiverDesc = transceiverDesc;
	}

	@Column(name="serial")
	public String getSerial() {
		return serial;
	}

	public void setSerial(String serial) {
		this.serial = serial;
	}

	@Column(name="channel")
	public Integer getChannel() {
		return channel;
	}

	public void setChannel(Integer channel) {
		this.channel = channel;
	}

	@Column(name="dispersionTolerance")
	public Float getDispersionTolerance() {
		return dispersionTolerance;
	}

	public void setDispersionTolerance(Float dispersionTolerance) {
		this.dispersionTolerance = dispersionTolerance;
	}

	@Column(name="maxOpPwrOutput")
	public Float getMaxOpPwrOutput() {
		return maxOpPwrOutput;
	}

	public void setMaxOpPwrOutput(Float maxOpPwrOutput) {
		this.maxOpPwrOutput = maxOpPwrOutput;
	}

	@Column(name="maxOptRecSensibility")
	public Float getMaxOptRecSensibility() {
		return maxOptRecSensibility;
	}

	public void setMaxOptRecSensibility(Float maxOptRecSensibility) {
		this.maxOptRecSensibility = maxOptRecSensibility;
	}

	@Column(name="maxOutExtinction")
	public Float getMaxOutExtinction() {
		return maxOutExtinction;
	}

	public void setMaxOutExtinction(Float maxOutExtinction) {
		this.maxOutExtinction = maxOutExtinction;
	}

	@Column(name="maxPwrConsumption")
	public Float getMaxPwrConsumption() {
		return maxPwrConsumption;
	}

	public void setMaxPwrConsumption(Float maxPwrConsumption) {
		this.maxPwrConsumption = maxPwrConsumption;
	}

	@Column(name="minOutExtinction")
	public Float getMinOutExtinction() {
		return minOutExtinction;
	}

	public void setMinOutExtinction(Float minOutExtinction) {
		this.minOutExtinction = minOutExtinction;
	}

	@Column(name="minPwrConsumption")
	public Float getMinPwrConsumption() {
		return minPwrConsumption;
	}

	public void setMinPwrConsumption(Float minPwrConsumption) {
		this.minPwrConsumption = minPwrConsumption;
	}

	@Column(name="connector")
	@Enumerated(EnumType.STRING)
	public ConnectorType getConnector() {
		return connector;
	}

	public void setConnector(ConnectorType connector) {
		this.connector = connector;
	}

	@Column(name="transceivermode")
	@Enumerated(EnumType.STRING)
	public TranceiverMode getMode() {
		return mode;
	}

	public void setMode(TranceiverMode mode) {
		this.mode = mode;
	}

	@Column(name="loss")
	public Float getLoss() {
		return loss;
	}

	public void setLoss(Float loss) {
		this.loss = loss;
	}

	@Column(name="osnrtolerance")
	public Float getOsnrTolerance() {
		return osnrTolerance;
	}

	public void setOsnrTolerance(Float osnrTolerance) {
		this.osnrTolerance = osnrTolerance;
	}

	@Column(name="chromaticDispersion")
	public Float getChromaticDispersion() {
		return chromaticDispersion;
	}

	public void setChromaticDispersion(Float chromaticDispersion) {
		this.chromaticDispersion = chromaticDispersion;
	}

	@Column(name="frequency")
	public Float getFrequency() {
		return frequency;
	}

	public void setFrequency(Float frequency) {
		this.frequency = frequency;
	}

	@Column(name="lambda")
	public Integer getLambda() {
		return lambda;
	}

	public void setLambda(Integer lambda) {
		this.lambda = lambda;
	}

	@Column(name="distance")
	public Float getDistance() {
		return distance;
	}

	public void setDistance(Float distance) {
		this.distance = distance;
	}

	@Override
	@Column(name = "PORT_CHANNEL_MODE")
	@Enumerated(EnumType.STRING)
	public PortChannelMode getPortChannelMode() {
		return portChannelMode;
	}

	@Override
	public void setPortChannelMode(PortChannelMode portChannelMode) {
		this.portChannelMode = portChannelMode;
	}





	@Column(name = "MAX_MODULATION")
	public String getMaxModulation() {
		return maxModulation;
	}

	public void setMaxModulation(String maxModulation) {
		this.maxModulation = maxModulation;
	}


	@Column(name = "LOGICAL_PORT_NAME")
	public String getLogicalPortName() {
		return logicalPortName;
	}

	public void setLogicalPortName(String logicalPortName) {
		this.logicalPortName = logicalPortName;
	}
	@Transient
	@Override
	public String getElementName() {
		return getInterfaceName();
	}

	@Override
	@Transient
	@XmlTransient
	public String getElementId(){
		return getId();
	}

	@Column(name = "Station_Name")
	public String getStationName() {
		return stationName;
	}

	public void setStationName(String stationName) {
		this.stationName = stationName;
	}

	@Column(name = "Logical_Interface")
	public Integer getLogicalInterface() {
		return logicalInterface;
	}

	public void setLogicalInterface(Integer logicalInterface) {
		this.logicalInterface = logicalInterface;
	}

	@Column(name = "Physical_Interface")
	@Enumerated(EnumType.STRING)
	public RingInterfaceConfiguration getPhysicalInterface() {
		return physicalInterface;
	}

	public void setPhysicalInterface(RingInterfaceConfiguration physicalInterface) {
		this.physicalInterface = physicalInterface;
	}

	@Transient
	public String getIndex() {
 		return index;
	}
	
	public void setIndex(String index) {
		this.index = index;
	}
	
	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "INTERFACENAME")
	public String getInterfaceName() {
		return this.interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}
	
	@Column(name = "DUMPS_SERIAL_NUMBER")
	public String getDumpsSerialNumber() {
		return dumpsSerialNumber;
	}

	public void setDumpsSerialNumber(String dumpsSerialNumber) {
		this.dumpsSerialNumber = dumpsSerialNumber;
	}
}
