package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import java.util.HashMap;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.RadioAntennaTypeBand;

@Entity
@Table(name = "RadioAntennaType")
public class RadioAntennaType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3848450989779709007L;
	
	private Float height;
	private Float weight;
	private Float width;
	private Float depth;
	
	private String model;
	private String warehousecode;
	private Directionality directionality;
	
	/** Mechanical Specifications 10 attributes */
	private String connectorType;
	private ConnectorPosition connectorPosition;
	
	private Integer portNumber;
	
	private Integer windSurvRating;// Wind survival rating (km/h)
	private Integer wLoadFrontal;// Wind load frontal (Newton)
	private Integer wLoadLateral;// Wind load lateral (Newton)
	
	private Float flatEqArea;// Flat plane equivalent area (m2)
	private Float minOperatingTemp;// Min Operating temperature [ï¿½];
	private Float maxOperatingTemp;// Max Operating temperature [ï¿½];
	
	/** --------Electrical Specifications 6 attributes---------- */
	private Polarization polarization;// enum
	
	private Float frontBackRatio;// Front to back ratio [dB]
	private Float portToPortIso;// Port to port isolation [dB]
	private Float vswr;// Only positive values accepted
	private Float ratedPower;// Rated power [W]
	private Float impedance;// Impedance (Ohm) Only positive values accepted
	
	private Float minElectDownTilt;
	private Float maxElectDownTilt;
	private Float minMecanDownTilt;
	private Float maxMecanDownTilt;
	
	//private Set<RadioAntennaTypeBand> radioAntennaBands = new HashSet<RadioAntennaTypeBand>();
	
	/** default constructor */
	public RadioAntennaType() {
		super();
	}

	/** minimal constructor */
	/*public RadioAntennaType(String id) {
		super(id);
	}*/

	// Property accessors
	@Id
	@Column(name = "RadioAntennaTypeID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Height")
	public Float getHeight() {
		return height;
	}

	public void setHeight(Float height) {
		this.height = height;
	}

	@Column(name = "Weight")
	public Float getWeight() {
		return weight;
	}

	public void setWeight(Float weight) {
		this.weight = weight;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "CatalogID")
//	@XmlIDREF
//	public NpsCatalog getCatalog() {
//		return this.catalog;
//	}
//	
//	public void setCatalog(NpsCatalog catalog) {
//		this.catalog = catalog;
//	}
	
	@Column(name = "model")
	public String getModel() {
		return model;
	}
	
	@Column(name = "warehousecode")
	public String getWarehousecode() {
		return warehousecode;
	}
	
	@Column(name = "directionality")
	@Enumerated(EnumType.STRING)
	public Directionality getDirectionality() {
		return directionality;
	}
	
	@Column(name = "connectorType")
	public String getConnectorType() {
		return connectorType;
	}
	
	@Column(name = "connectorPosition")
	@Enumerated(EnumType.STRING)
	public ConnectorPosition getConnectorPosition() {
		return connectorPosition;
	}
	
	@Column(name = "portNumber")
	public Integer getPortNumber() {
		return portNumber;
	}

	@Column(name = "windSurvRating")
	public Integer getWindSurvRating() {
		return windSurvRating;
	}
	
	@Column(name = "WLoadFrontal")
	public Integer getWLoadFrontal() {
		return wLoadFrontal;
	}
	
	@Column(name = "WLoadLateral")
	public Integer getWLoadLateral() {
		return wLoadLateral;
	}
	
	@Column(name = "FlatEqArea")
	public Float getFlatEqArea() {
		return flatEqArea;
	}
	
	@Column(name = "minOperatingTemp")
	public Float getMinOperatingTemp() {
		return minOperatingTemp;
	}
	
	@Column(name = "maxOperatingTemp")
	public Float getMaxOperatingTemp() {
		return maxOperatingTemp;
	}
	
	@Column(name = "polarization")
	@Enumerated(EnumType.STRING)
	public Polarization getPolarization() {
		return polarization;
	}
	
	@Column(name = "frontBackRatio")
	public Float getFrontBackRatio() {
		return frontBackRatio;
	}
	
	@Column(name = "portToPortIso")
	public Float getPortToPortIso() {
		return portToPortIso;
	}
	
	@Column(name = "vswr")
	public Float getVswr() {
		return vswr;
	}
	
	@Column(name = "ratedPower")
	public Float getRatedPower() {
		return ratedPower;
	}
	
	@Column(name = "impedance")
	public Float getImpedance() {
		return impedance;
	}
	
	public void setModel(String model) {
		this.model = model;
	}
	
	public void setWarehousecode(String warehousecode) {
		this.warehousecode = warehousecode;
	}
	
	public void setDirectionality(Directionality directionality) {
		this.directionality = directionality;
	}
	
	public void setConnectorType(String connectorType) {
		this.connectorType = connectorType;
	}
	
	public void setConnectorPosition(ConnectorPosition connectorPosition) {
		this.connectorPosition = connectorPosition;
	}
	
	public void setPortNumber(Integer portNumber) {
		this.portNumber = portNumber;
	}
	
	public void setWindSurvRating(Integer windSurvRating) {
		this.windSurvRating = windSurvRating;
	}
	
	public void setWLoadFrontal(Integer wLoadFrontal) {
		this.wLoadFrontal = wLoadFrontal;
	}
	
	public void setWLoadLateral(Integer wLoadLateral) {
		this.wLoadLateral = wLoadLateral;
	}
	
	public void setFlatEqArea(Float flatEqArea) {
		this.flatEqArea = flatEqArea;
	}
	
	public void setMinOperatingTemp(Float minOperatingTemp) {
		this.minOperatingTemp = minOperatingTemp;
	}
	
	public void setMaxOperatingTemp(Float maxOperatingTemp) {
		this.maxOperatingTemp = maxOperatingTemp;
	}
	
	public void setPolarization(Polarization polarization) {
		this.polarization = polarization;
	}
	
	public void setFrontBackRatio(Float frontBackRatio) {
		this.frontBackRatio = frontBackRatio;
	}
	
	public void setPortToPortIso(Float portToPortIso) {
		this.portToPortIso = portToPortIso;
	}
	
	public void setVswr(Float vswr) {
		this.vswr = vswr;
	}
	
	public void setRatedPower(Float ratedPower) {
		this.ratedPower = ratedPower;
	}
	
	public void setImpedance(Float impedance) {
		this.impedance = impedance;
	}
	
	@Column(name = "Width")
	public Float getWidth() {
		return width;
	}

	public void setWidth(Float width) {
		this.width = width;
	}

	@Column(name = "Depth")
	public Float getDepth() {
		return depth;
	}

	public void setDepth(Float depth) {
		this.depth = depth;
	}

	/*(fetch = FetchType.EAGER, mappedBy = "radioAntennaType",orphanRemoval=true)
	@Cascade({CascadeType.ALL})
	public Set<RadioAntennaTypeBand> getRadioAntennaBands() {
		return radioAntennaBands;
	}
	
	public void setRadioAntennaBands(Set<RadioAntennaTypeBand> radioAntennaBands) {
		this.radioAntennaBands = radioAntennaBands;
	}*/
	
	@Column(name = "minElectDownTilt")
	public Float getMinElectDownTilt() {
		return minElectDownTilt;
	}

	public void setMinElectDownTilt(Float minElectDownTitl) {
		this.minElectDownTilt = minElectDownTitl;
	}

	@Column(name = "maxElectDownTilt")
	public Float getMaxElectDownTilt() {
		return maxElectDownTilt;
	}

	public void setMaxElectDownTilt(Float maxElectDownTilt) {
		this.maxElectDownTilt = maxElectDownTilt;
	}

	@Column(name = "minMecaDownTilt")
	public Float getMinMecanDownTilt() {
		return minMecanDownTilt;
	}

	public void setMinMecanDownTilt(Float minMecanDownTilt) {
		this.minMecanDownTilt = minMecanDownTilt;
	}

	@Column(name = "maxMecaDownTilt")
	public Float getMaxMecanDownTilt() {
		return maxMecanDownTilt;
	}

	public void setMaxMecanDownTilt(Float maxMecanDownTilt) {
		this.maxMecanDownTilt = maxMecanDownTilt;
	}

	public String toString() {
		return getName();
	}
	
	public enum Directionality {
		Omnidirectional, Directional;
		
		public String toString() {
			switch (this)
			{
				case Directional:
					
					return "Directional";
				case Omnidirectional:
					return "Omni Directional";
				default:
					break;
			}
			return super.toString();
		}
	}
	
	public enum ConnectorPosition {
		Top, Bottom, Front, Rear, Side
	}
	
	public enum Polarization {
		Horizontal, Vertical, CrossPolar;
		public String toString() {
			switch (this)
			{
				case CrossPolar:
					return "Cross Polar";
				default:
					break;
			}
			return super.toString();
		}
	}
	
	
	
	/**
	 * Used when copy(Class) is called and replace the old copyView of the bean class
	 */
	@Override
	public Object clone() {
		
		/*RadioAntennaType antenna = (RadioAntennaType)super.clone();
		Set<RadioAntennaTypeBand> bands = new HashSet<RadioAntennaTypeBand>();
		for(RadioAntennaTypeBand band : getRadioAntennaBands())
		{
			RadioAntennaTypeBand newBand = (RadioAntennaTypeBand)band.clone();
			newBand.setRadioAntennaType(antenna);
			bands.add(newBand);
		}
		antenna.setRadioAntennaBands(bands);
		return antenna;*/
		return null;
	}
	
	/**
	 * Copy only native type as integer,String.etc...
	 * @param clientType
	 */
	public void copyData(RadioAntennaType clientType) {
		
		setName(clientType.getName());
		setHeight(clientType.getHeight());
		setWeight(clientType.getWeight());
		setWidth(clientType.getWidth());
		setDepth(clientType.getDepth());
		
		setModel(clientType.getModel());
		setWarehousecode(clientType.getWarehousecode());
		setDirectionality(clientType.getDirectionality());
		
		setPortNumber(clientType.getPortNumber());
//		setHeiWiDe(clientType.getHeiWiDe());
		setConnectorType(clientType.getConnectorType());
		setConnectorPosition(clientType.getConnectorPosition());
		setWindSurvRating(clientType.getWindSurvRating());
		setWLoadFrontal(clientType.getWLoadFrontal());
		setWLoadLateral(clientType.getWLoadLateral());
		setFlatEqArea(clientType.getFlatEqArea());
		setMinOperatingTemp(clientType.getMinOperatingTemp());
		setMaxOperatingTemp(clientType.getMaxOperatingTemp());
		setMinMecanDownTilt(clientType.getMinMecanDownTilt());
		setMaxMecanDownTilt(clientType.getMaxMecanDownTilt());
		
		setPolarization(clientType.getPolarization());
		setFrontBackRatio(clientType.getFrontBackRatio());
		setPortToPortIso(clientType.getPortToPortIso());
		setVswr(clientType.getVswr());
		setRatedPower(clientType.getRatedPower());
		setImpedance(clientType.getImpedance());
		setMinElectDownTilt(clientType.getMinElectDownTilt());
		setMaxElectDownTilt(clientType.getMaxElectDownTilt());
		Map<String, RadioAntennaTypeBand> bands = new HashMap<String, RadioAntennaTypeBand>();
		/*for(RadioAntennaTypeBand band : getRadioAntennaBands())
		{
			bands.put(band.getId(), band);
		}
		Set<RadioAntennaTypeBand> newBands = new HashSet<RadioAntennaTypeBand>();
		for(RadioAntennaTypeBand band : clientType.getRadioAntennaBands())
		{
			RadioAntennaTypeBand newBand = bands.get(band.getId());
			if(newBand == null)
			{
				newBand = band;
			}
			else
			{
				// already exists
				newBand.setSupportElecTilt(band.isSupportElecTilt());
				newBand.setMinFrequencyRange(band.getMinFrequencyRange());
				newBand.setMaxFrequencyRange(band.getMaxFrequencyRange());
				newBand.setFirstSideLobe(band.getFirstSideLobe());
				newBand.setHBeamWidth(band.getHBeamWidth());
				newBand.setVBeamWidth(band.getVBeamWidth());
				newBand.setGain(band.getGain());
				newBand.setRadioFreqChannelNum(band.getRadioFreqChannelNum());
			}
			newBand.setRadioAntennaType(this);
			newBands.add(newBand);
		}
        setRadioAntennaBands(newBands);
        */
	}
	

}
