package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashSet;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionDirection;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.XmlSerialNumberAdapter;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "NODEBOARD")
public class NodeBoard extends Followed implements IElementWithAdditionalInfo {

	private static final long serialVersionUID = 1L;

	private String description;
	private String informationSource;
	private Integer boardIndexOnSlot;
	private String boardTypeCode;
	private LocalDateTime manufacturingDate;
	private Integer issueNumber;
	private String version;
	private String relatedNodeBoard;
	private String manufacturerName;
	private Collection<NodeInterface> nodeInterfaces = new HashSet<NodeInterface>();
	private TransmissionDirection transmissionDirection;
	private String slotId;
	private String boardSerialNumber;
	private Boolean isProtection;
	private String protectionBoardId;
	private String mergedBoardId;
	private String caption;
	private String terminalId;
	private String farEndId;
	private String model;
	private String partNumber;
	private Float powerConsumption;
	private String dimensionsAndWeight; // (HxWxD) in cm, Weight in Kg
	private String additionalInformation;
	private Boolean isOdukProtection = false;
	private Boolean isTransponderProtection = false;
	private Float attenuation, zeroDispersionSlope, chromaticDispersionSlope, bandwidth, noseFigure, outputPower,
			maxRxSensitivity, minRxSensitivity, receiverSensitivity, osnrTolerance, waveLength, amplifierGain;
	private String usedTechnology, interfaceType;
	private boolean supportPmp = false;
	// XPIC fields
	private boolean xpicSupport = false;
	private Boolean isXpicBoard;
	private String xpicBoardId;
	private Float maximumCapacity;

	private String ranInterfaceTransmissionTechnology;
	private String dumpsSerialNumber;
	private String protectionTo;
	private TelecomNodeBean<?> telecomNode ;

	public NodeBoard() {
		super();
	}

	public NodeBoard(String id) {
		super();
		this.id = id;
	}

	public NodeBoard(InvNode node, int cabinet, int shelf, int slot, int indexOnSlot, BoardType boardType,
			TransmissionDirection direction, String relatedBoardType) {

		this();
		setBoardIndexOnSlot(indexOnSlot);

		setBoardTypeCode(boardType.getBoardTypeCode());
		setRelatedNodeBoard(relatedBoardType);
		setTransmissionDirection(direction);

		if (boardType != null) {
			setSupportPmp(boardType.isSupportPmp());
			setXpicSupport(boardType.isXpicSupport());
			setPowerConsumption(boardType.getPower());
		}
	}

	public NodeBoard(InvNode node, int cabinet, int shelf, Integer indexOnCartRidge, int slot,
			int indexOnSlot, BoardType boardType, TransmissionDirection direction, String relatedBoardType) {
		this();
		setBoardIndexOnSlot(indexOnSlot);

		setBoardTypeCode(boardType.getBoardTypeCode());
		setRelatedNodeBoard(relatedBoardType);
		setTransmissionDirection(direction);

		if (boardType != null) {
			setSupportPmp(boardType.isSupportPmp());
			setXpicSupport(boardType.isXpicSupport());
			setPowerConsumption(boardType.getPower());
		}
	}

	@Id
	@Column(name = "NodeBoardId", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String desciprion) {
		this.description = desciprion;
	}

	@Column(name = "boardindexonslot")
	public Integer getBoardIndexOnSlot() {
		return boardIndexOnSlot;
	}

	public void setBoardIndexOnSlot(Integer boardIndexOnSlot) {
		this.boardIndexOnSlot = boardIndexOnSlot;
	}

	@Column(name = "manufacturingdate")
	public LocalDateTime getManufacturingDate() {
		return manufacturingDate;
	}

	public void setManufacturingDate(LocalDateTime manufacturingDate) {
		this.manufacturingDate = manufacturingDate;
	}

	@Column(name = "issuenumber")
	public Integer getIssueNumber() {
		return issueNumber;
	}

	public void setIssueNumber(Integer issueNumber) {
		this.issueNumber = issueNumber;
	}

	@Column(name = "version")
	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	@Column(name = "boardtypecode")
	public String getBoardTypeCode() {
		return boardTypeCode;
	}

	public void setBoardTypeCode(String boardTypeCode) {
		this.boardTypeCode = boardTypeCode;
	}

	@Column(name = "relatednodeboard")
	public String getRelatedNodeBoard() {
		return relatedNodeBoard;
	}

	public void setRelatedNodeBoard(String relatedNodeBoard) {
		this.relatedNodeBoard = relatedNodeBoard;
	}

	@Column(name = "transmissiondirection")
	public TransmissionDirection getTransmissionDirection() {
		return transmissionDirection;
	}

	public void setTransmissionDirection(TransmissionDirection transmissionDirection) {
		this.transmissionDirection = transmissionDirection;
	}

	@Transient
	public Collection<NodeInterface> getNodeInterfaces() {
		return nodeInterfaces;
	}

	public void setNodeInterfaces(Collection<NodeInterface> nodeInterfaces) {
		this.nodeInterfaces = nodeInterfaces;
	}

	@Column(name = "informationsource")
	public String getInformationSource() {
		return informationSource;
	}

	public void setInformationSource(String informationsource) {
		this.informationSource = informationsource;
	}

	@Column(name = "slotid", nullable = false)
	public String getSlotId() {
		return slotId;
	}

	public void setSlotId(String slotId) {
		this.slotId = slotId;
	}

	@Column(name = "manufacturername")
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	@Column(name = "boardserialnumber")
	@XmlJavaTypeAdapter(XmlSerialNumberAdapter.class)
	public String getBoardSerialNumber() {
		return boardSerialNumber;
	}

	public void setBoardSerialNumber(String boardSerialNumber) {
		this.boardSerialNumber = boardSerialNumber;
	}

	@Column(name = "ISPROTECTION")
	public Boolean isProtection() {
		return isProtection;
	}

	public void setProtection(Boolean isProtection) {
		this.isProtection = isProtection;
	}

	@Column(name = "PROTECTIONBOARDID")
	public String getProtectionBoardId() {
		return protectionBoardId;
	}

	public void setProtectionBoardId(String protectionBoardId) {
		this.protectionBoardId = protectionBoardId;
	}

	@Column(name = "Caption")
	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}

	@Column(name = "TerminalId")
	public String getTerminalId() {
		return terminalId;
	}

	public void setTerminalId(String terminalId) {
		this.terminalId = terminalId;
	}

	@Column(name = "FarEndId")
	public String getFarEndId() {
		return farEndId;
	}

	public void setFarEndId(String farEndId) {
		this.farEndId = farEndId;
	}

	@Column(name = "model")
	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	@Column(name = "partNumber")
	public String getPartNumber() {
		return partNumber;
	}

	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}

	@Column(name = "powerConsumption")
	public Float getPowerConsumption() {
		return powerConsumption;
	}

	public void setPowerConsumption(Float powerConsumption) {
		this.powerConsumption = powerConsumption;
	}

	@Column(name = "additionalInformation")
	public String getAdditionalInformation() {
		return additionalInformation;
	}

	public void setAdditionalInformation(String additionalInformation) {
		this.additionalInformation = additionalInformation;
	}

	@Column(name = "dimensionsAndWeight")
	public String getDimensionsAndWeight() {
		return dimensionsAndWeight;
	}

	public void setDimensionsAndWeight(String dimensionsAndWeight) {
		this.dimensionsAndWeight = dimensionsAndWeight;
	}

	@Column(name = "outputPower")
	public Float getOutputPower() {
		return outputPower;
	}

	public void setOutputPower(Float outputPower) {
		this.outputPower = outputPower;
	}

	@Column(name = "maxRxSensitivity")
	public Float getMaxRxSensitivity() {
		return maxRxSensitivity;
	}

	public void setMaxRxSensitivity(Float maxRxSensitivity) {
		this.maxRxSensitivity = maxRxSensitivity;
	}

	@Column(name = "minRxSensitivity")
	public Float getMinRxSensitivity() {
		return minRxSensitivity;
	}

	public void setMinRxSensitivity(Float minRxSensitivity) {
		this.minRxSensitivity = minRxSensitivity;
	}

	@Column(name = "receiverSensitivity")
	public Float getReceiverSensitivity() {
		return receiverSensitivity;
	}

	public void setReceiverSensitivity(Float receiverSensitivity) {
		this.receiverSensitivity = receiverSensitivity;
	}

	@Column(name = "osnrTolerance")
	public Float getOsnrTolerance() {
		return osnrTolerance;
	}

	public void setOsnrTolerance(Float osnrTolerance) {
		this.osnrTolerance = osnrTolerance;
	}

	@Column(name = "chromaticDispersionSlope")
	public Float getChromaticDispersionSlope() {
		return chromaticDispersionSlope;
	}

	public void setChromaticDispersionSlope(Float chromaticDispersionSlope) {
		this.chromaticDispersionSlope = chromaticDispersionSlope;
	}

	@Column(name = "zeroDispersionSlope")
	public Float getZeroDispersionSlope() {
		return zeroDispersionSlope;
	}

	public void setZeroDispersionSlope(Float zeroDispersionSlope) {
		this.zeroDispersionSlope = zeroDispersionSlope;
	}

	@Column(name = "attenuation")
	public Float getAttenuation() {
		return attenuation;
	}

	public void setAttenuation(Float attenuation) {
		this.attenuation = attenuation;
	}

	@Column(name = "noseFigure")
	public Float getNoseFigure() {
		return noseFigure;
	}

	public void setNoseFigure(Float noseFigure) {
		this.noseFigure = noseFigure;
	}

	@Column(name = "bandwidth")
	public Float getBandwidth() {
		return bandwidth;
	}

	public void setBandwidth(Float bandwidth) {
		this.bandwidth = bandwidth;
	}

	@Column(name = "waveLength")
	public Float getWaveLength() {
		return waveLength;
	}

	public void setWaveLength(Float waveLength) {
		this.waveLength = waveLength;
	}

	@Column(name = "mergedBoardId")
	public String getMergedBoardId() {
		return mergedBoardId;
	}

	public void setMergedBoardId(String mergedBoardId) {
		this.mergedBoardId = mergedBoardId;
	}

	@Column(name = "ispmp")
	public boolean isSupportPmp() {
		return supportPmp;
	}

	public void setSupportPmp(boolean isPMP) {
		this.supportPmp = isPMP;
	}

	@Column(name = "amplifierGaindb")
	public Float getAmplifierGain() {
		return amplifierGain;
	}

	public void setAmplifierGain(Float amplifierGain) {
		this.amplifierGain = amplifierGain;
	}

	@Column(name = "hasXpic")
	public boolean isXpicSupport() {
		return xpicSupport;
	}

	public void setXpicSupport(boolean xpicSupport) {
		this.xpicSupport = xpicSupport;
	}

	@Column(name = "isXpicBoard")
	public Boolean isXpicBoard() {
		return isXpicBoard;
	}

	public void setXpicBoard(Boolean isXpicBoard) {
		this.isXpicBoard = isXpicBoard;
	}

	@Column(name = "xpicBoardId")
	public String getXpicBoardId() {
		return xpicBoardId;
	}

	public void setXpicBoardId(String xpicBoardId) {
		this.xpicBoardId = xpicBoardId;
	}

	@Column(name = "maximumCapacity")
	public Float getMaximumCapacity() {
		return maximumCapacity;
	}

	public void setMaximumCapacity(Float maximumCapacity) {
		this.maximumCapacity = maximumCapacity;
	}

	@Column(name = "isOdukProtection", nullable = false)
	public Boolean getIsOdukProtection() {
		return isOdukProtection;
	}

	public void setIsOdukProtection(Boolean isOdukProtection) {
		this.isOdukProtection = isOdukProtection;
	}

	@Column(name = "isTransponderProtection", nullable = false)
	public Boolean getIsTransponderProtection() {
		return isTransponderProtection;
	}

	public void setIsTransponderProtection(Boolean isTransponderProtection) {
		this.isTransponderProtection = isTransponderProtection;
	}

	@Column(name = "usedTechnology")
	public String getUsedTechnology() {
		return usedTechnology;
	}

	public void setUsedTechnology(String usedTechnology) {
		this.usedTechnology = usedTechnology;
	}

	@Column(name = "interfaceType")
	public String getInterfaceType() {
		return interfaceType;
	}

	public void setInterfaceType(String interfaceType) {
		this.interfaceType = interfaceType;
	}

	@Column(name = "RanTransTech")
	public String getRanInterfaceTransmissionTechnology() {
		return ranInterfaceTransmissionTechnology;
	}

	public void setRanInterfaceTransmissionTechnology(String ranInterfaceTransmissionTechnology) {
		this.ranInterfaceTransmissionTechnology = ranInterfaceTransmissionTechnology;
	}

	@Column(name = "DUMPS_SERIAL_NUMBER")
	public String getDumpsSerialNumber() {
		return dumpsSerialNumber;
	}

	public void setDumpsSerialNumber(String dumpsSerialNumber) {
		this.dumpsSerialNumber = dumpsSerialNumber;
	}

	@Transient
	@XmlTransient
	public TelecomNodeBean<?> getNode() {
		return telecomNode;
	}

	public void setNode(TelecomNodeBean<?> node) {
		telecomNode=node ;
	}

	@Override
	@Transient
	public String getElementId() {
		return getId();
	}

	@Transient
	@Override
	public String getElementName() {
		return getDescription();
	}

	@Column(name = "PROTECTIONTO")
	public String getProtectionTo() {
		return protectionTo;
	}

	public void setProtectionTo(String protectionTo) {
		this.protectionTo = protectionTo;
	}
	
}
