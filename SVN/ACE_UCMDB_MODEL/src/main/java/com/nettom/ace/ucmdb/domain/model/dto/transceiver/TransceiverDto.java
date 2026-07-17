package com.nettom.ace.ucmdb.domain.model.dto.transceiver;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.TranceiverMode;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortMeduimType;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine.ConnectorType;

public class TransceiverDto {

	private String id;
	private String tranceiverCode;
	private String realType;
	private Integer linkBudget;
	private String catalogId;
	private TranceiverMode mode;
	private Float loss, osnrTolerance;
	private Float chromaticDispersion;
	private Float frequency;
	private Integer lambda;
	private Float distance;
	private String acronym;
	private String partnumber;
	private String softwareVersion;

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

	private PortMeduimType transceiverMeduimType;
	private ConnectorType connector;

	private String manufacturer;
	private String internalPartNumber;
	private String elementDescription;
	private String interfaceType;
	private String nodeName;
	private String zoneName;
	private String siteName;
	private NodeInterfaceType modelIdentifier;
	private String netStatus;
	private String transceiverState;

	public TransceiverDto() {
		super();
	}

	public TransceiverDto(String id, String tranceiverCode, String acronym, PortMeduimType transceiverMeduimType,
			TranceiverMode mode, NodeInterface invNodeInterface, String partnumber, String softwareVersion,
			NodeInterfaceType modelIdentifier, String realType, String siteName, String nodeName, String zoneName,
			String netStatus, Float frequency, Integer lambda, Integer channel, ConnectorType connector, Float loss,
			Float osnrTolerance, Float dispersionTolerance, Float minOptPwrOutput, Float maxOpPwrOutput,
			Float minOptRecSensibility, Float maxOptRecSensibility, Float minOutExtinction, Float maxOutExtinction,
			Float minPwrConsumption, Float maxPwrConsumption, Float distance) {
		super();
		this.id = id;
		this.tranceiverCode = tranceiverCode;
		this.acronym = acronym;
		this.transceiverMeduimType = transceiverMeduimType;
		this.mode = mode;
		this.transceiverState = getTransceiverState(invNodeInterface);
		this.partnumber = partnumber;
		this.softwareVersion = softwareVersion;
		this.modelIdentifier = modelIdentifier;
		this.realType = realType;
		this.siteName = siteName;
		this.nodeName = nodeName;
		this.zoneName = zoneName;
		this.netStatus = netStatus;
		this.frequency = frequency;
		this.lambda = lambda;
		this.channel = channel;
		this.connector = connector;
		this.loss = loss;
		this.osnrTolerance = osnrTolerance;
		this.dispersionTolerance = dispersionTolerance;
		this.minOptPwrOutput = minOptPwrOutput;
		this.maxOpPwrOutput = maxOpPwrOutput;
		this.minOptRecSensibility = minOptRecSensibility;
		this.maxOptRecSensibility = maxOptRecSensibility;
		this.minOutExtinction = minOutExtinction;
		this.maxOutExtinction = maxOutExtinction;
		this.minPwrConsumption = minPwrConsumption;
		this.maxPwrConsumption = maxPwrConsumption;
		this.distance = distance;
	}

	public String getId() {
		return id;
	}

	public String getTranceiverCode() {
		return tranceiverCode;
	}

	public void setTranceiverCode(String tranceiverCode) {
		this.tranceiverCode = tranceiverCode;
	}

	public String getRealType() {
		return realType;
	}

	public void setRealType(String realType) {
		this.realType = realType;
	}

	public Integer getLinkBudget() {
		return linkBudget;
	}

	public void setLinkBudget(Integer linkBudget) {
		this.linkBudget = linkBudget;
	}

	public String getCatalogId() {
		return catalogId;
	}

	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}

	@Override
	public String toString() {
		return tranceiverCode;
	}

	public TranceiverMode getMode() {
		return mode;
	}

	public void setMode(TranceiverMode mode) {
		this.mode = mode;
	}

	public List<NodeInterfaceType> getRealTypes() {
		List<NodeInterfaceType> types = new ArrayList<NodeInterfaceType>();
		String typesDesc = getRealType();
		String[] allTypes = (typesDesc != null ? typesDesc : "").split(";");
		for (String type : allTypes) {
			NodeInterfaceType nit = NodeInterfaceType.valueOfNodeInterface(type);
			if (nit != null)
				types.add(nit);
		}
		return types;
	}

	public Float getMinOptPwrOutput() {
		return minOptPwrOutput;
	}

	public void setMinOptPwrOutput(Float minOptPwrOutput) {
		this.minOptPwrOutput = minOptPwrOutput;
	}

	public Float getMinOptRecSensibility() {
		return minOptRecSensibility;
	}

	public void setMinOptRecSensibility(Float minOptRecSensibility) {
		this.minOptRecSensibility = minOptRecSensibility;
	}

	public Float getLoss() {
		return loss;
	}

	public void setLoss(Float loss) {
		this.loss = loss;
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

	public Float getOsnrTolerance() {
		return osnrTolerance;
	}

	public void setOsnrTolerance(Float osnrTolerance) {
		this.osnrTolerance = osnrTolerance;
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

	public String getPartNumber() {
		return partnumber;
	}

	public void setPartNumber(String partnumber) {
		this.partnumber = partnumber;
	}

	public String getSoftwareVersion() {
		return softwareVersion;
	}

	public void setSoftwareVersion(String softwareVersion) {
		this.softwareVersion = softwareVersion;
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

	public PortMeduimType getTransceiverMeduimType() {
		return transceiverMeduimType;
	}

	public void setTransceiverMeduimType(PortMeduimType transceiverMeduimType) {
		this.transceiverMeduimType = transceiverMeduimType;
	}

	public ConnectorType getConnector() {
		return connector;
	}

	public void setConnector(ConnectorType connector) {
		this.connector = connector;
	}

	public List<NodeInterfaceType> getListNodeInterfaceType() {
		List<NodeInterfaceType> types = new ArrayList<NodeInterfaceType>();
		if (getRealType() == null)
			return types;

		String[] allTypes = getRealType().split(";");
		for (String type : allTypes) {
			NodeInterfaceType nodeInterfaceType = NodeInterfaceType.valueOfNodeInterface(type);
			if (nodeInterfaceType != null)
				types.add(nodeInterfaceType);
		}
		return types;
	}

	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public String getElementDescription() {
		return elementDescription;
	}

	public void setElementDescription(String elementDescription) {
		this.elementDescription = elementDescription;
	}

	public String getInternalPartNumber() {
		return internalPartNumber;
	}

	public void setInternalPartNumber(String internalPartNumber) {
		this.internalPartNumber = internalPartNumber;
	}

	public String getInterfaceType() {
		return interfaceType;
	}

	public void setInterfaceType(String interfaceType) {
		this.interfaceType = interfaceType;
	}

	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public NodeInterfaceType getModelIdentifier() {
		return modelIdentifier;
	}

	public void setModelIdentifier(NodeInterfaceType modelIdentifier) {
		this.modelIdentifier = modelIdentifier;
	}

	public String getNetStatus() {
		return netStatus;
	}

	public void setNetStatus(String netStatus) {
		this.netStatus = netStatus;
	}

	public String getTransceiverState() {
		return transceiverState;
	}

	public void setTransceiverState(String transceiverState) {
		this.transceiverState = transceiverState;
	}

	private String getTransceiverState(NodeInterface nodeInterface) {
		if (nodeInterface == null)
			return "Free";

		if (nodeInterface.getTrLinkId() != null && nodeInterface.getTrLinkId().length() > 0)
			return "Linked";
		return "Occupied";
	}
}