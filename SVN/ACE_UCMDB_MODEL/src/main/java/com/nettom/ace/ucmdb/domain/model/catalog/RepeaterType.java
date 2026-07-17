package com.nettom.ace.ucmdb.domain.model.catalog;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlTransient;

import com.mobinets.nep.client.model.common.PersistentEntity;
@Entity
@Table(name = "UCMDB_REPEATERTYPE_VW")
public class RepeaterType implements PersistentEntity<String>,Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1466466747721403484L;
	
	private String model;
	private String lowerFreqRange; // Frequency range (Lower)
	private String upperFreqRange; // Frequency range (Upper)
	private Float outputPower; // Output power [dBm]
	private Float maxInputPower; // Max input power [dBm]
	private Float gain; // Gain [dBi]
	private Float ripple; // Ripple [dB]
	private ConnectorType connectorType; // Type of connector
	private Float powerConsumption; // Power consumption [W]
	private Integer operationalTemperature; // Operational temperature [ï¿½?ï¿½]
	private Float width; // Width in cm
	private Float height; // Height in cm
	private Float weight; // Weight in Kg
	private Float depth; // Depth in cm
	private String name;
	private String id;
	
	
	@Id
	@Column(name = "TYPE_ID")
	@Override
	public String getId() {
		return id;
	}
	
	@Column(name = "TYPE_NAME", length = 100)
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "MODEL")
	public String getModel() {
		return model;
	}

	
	public void setId(String id) {
		this.id = id;
	}

	public void setModel(String model) {
		this.model = model;
	}
	
	@Column(name = "LOWERFREQRANGE")
	public String getLowerFreqRange() {
		return lowerFreqRange;
	}

	public void setLowerFreqRange(String lowerFreqRange) {
		this.lowerFreqRange = lowerFreqRange;
	}
	
	@Column(name = "UPPERFREQRANGE")
	public String getUpperFreqRange() {
		return upperFreqRange;
	}

	public void setUpperFreqRange(String upperFreqRange) {
		this.upperFreqRange = upperFreqRange;
	}
	
	@Column(name = "OUTPUTPOWER")
	public Float getOutputPower() {
		return outputPower;
	}

	public void setOutputPower(Float outputPower) {
		this.outputPower = outputPower;
	}
	
	@Column(name = "MAXINPUTPOWER")
	public Float getMaxInputPower() {
		return maxInputPower;
	}

	public void setMaxInputPower(Float maxInputPower) {
		this.maxInputPower = maxInputPower;
	}
	
	@Column(name = "GAIN")
	public Float getGain() {
		return gain;
	}

	public void setGain(Float gain) {
		this.gain = gain;
	}
	
	@Column(name = "RIPPLE")
	public Float getRipple() {
		return ripple;
	}

	public void setRipple(Float ripple) {
		this.ripple = ripple;
	}
	@XmlTransient
	@Column(name = "CONNECTORTYPE")
	@Enumerated(EnumType.STRING)
	public ConnectorType getConnectorType() {
		return connectorType;
	}
	
	public void setConnectorType(ConnectorType connectorType) {
		this.connectorType = connectorType;
	}

	@Column(name = "POWERCONSUMPTION")
	public Float getPowerConsumption() {
		return powerConsumption;
	}

	public void setPowerConsumption(Float powerConsumption) {
		this.powerConsumption = powerConsumption;
	}
	
	@Column(name = "OPERATIONALTEMP")
	public Integer getOperationalTemperature() {
		return operationalTemperature;
	}

	public void setOperationalTemperature(Integer operationalTemperature) {
		this.operationalTemperature = operationalTemperature;
	}
	
	@Column(name = "WIDTH")
	public Float getWidth() {
		return width;
	}

	public void setWidth(Float width) {
		this.width = width;
	}
	
	@Column(name = "HEIGHT")
	public Float getHeight() {
		return height;
	}

	public void setHeight(Float height) {
		this.height = height;
	}
	
	@Column(name = "WEIGHT")
	public Float getWeight() {
		return weight;
	}

	public void setWeight(Float weight) {
		this.weight = weight;
	}
	
	@Column(name = "DEPTH")
	public Float getDepth() {
		return depth;
	}

	public void setDepth(Float depth) {
		this.depth = depth;
	}
	
	public enum ConnectorType {
		Male, Female
	}

}
