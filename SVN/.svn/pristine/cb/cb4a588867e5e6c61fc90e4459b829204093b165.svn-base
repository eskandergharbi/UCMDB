package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleCableType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeCableType;

@Entity
@Table(name = "COAX_CABLE_TYPE")
public class CoaxCableType extends NodeCableType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 320683026632811595L;
	
	// Miscellaneous
		private String name;
		private String manufacturer;
		private String standardType;

		// Construction
		private DielectricType dielectricType;
		private Double dielectricVelocityFactor;
		private Double dielectricDiameter; // in inch
		private ShieldType shieldType;
		private Double refMaxAttenuationFrequency;
		private Double attenuation; // in dB/100
		private Double capacitance; // in pF/ft
		private Double shieldDiameter; // in inch
		private InnerConductor innerConductor;
		private Double coreDiameter; // in mm
		private Integer numberOfCores;
		private Integer noOfQuads;
		private Integer noOfCoaxTubes;

		// Mechanical Characteristics
		private Integer overallDiameter; // in inch
		private Integer cableWeight; // in kg
		private Integer minTemperature; // in ï¿½C
		private Integer maxTemperature; // in ï¿½C
		private Double cableReel;// in Km

		// Electrical Characteristics
		private Double impedance;// in Ohm
	   
	    //standardType
		private Boolean isStandardType;
		//Cable group type for coloring issue
		//private Set<CableGroupType> cableGroupTypes = new HashSet<CableGroupType>();

		public CoaxCableType() {

		}

		@Id
		@Column(name = "COAX_CABLE_TYPE_ID")
		public String getId() {
			return id;
		}

		public void setId(String id) {
			this.id = id;
		}

		@Column(name = "NAME")
		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		@Column(name = "MANUFACTURER")
		public String getManufacturer() {
			return manufacturer;
		}

		public void setManufacturer(String manufacturer) {
			this.manufacturer = manufacturer;
		}

		@Column(name = "STANDARD_TYPE")
		public String getStandardType() {
			return standardType;
		}

		public void setStandardType(String standardType) {
			this.standardType = standardType;
		}

		@Column(name = "DIELECTRIC_TYPE")
		@Enumerated(EnumType.STRING)
		public DielectricType getDielectricType() {
			return dielectricType;
		}

		public void setDielectricType(DielectricType dielectricType) {
			this.dielectricType = dielectricType;
		}

		@Column(name = "DIELECTRIC_VELOCITY_FACTOR")
		public Double getDielectricVelocityFactor() {
			return dielectricVelocityFactor;
		}

		public void setDielectricVelocityFactor(Double dielectricVelocityFactor) {
			this.dielectricVelocityFactor = dielectricVelocityFactor;
		}

		@Column(name = "DIELECTRIC_DIAMETER")
		public Double getDielectricDiameter() {
			return dielectricDiameter;
		}

		public void setDielectricDiameter(Double dielectricDiameter) {
			this.dielectricDiameter = dielectricDiameter;
		}

		@Column(name = "SHIELD_TYPE")
		@Enumerated(EnumType.STRING)
		public ShieldType getShieldType() {
			return shieldType;
		}

		public void setShieldType(ShieldType shieldType) {
			this.shieldType = shieldType;
		}

		@Column(name = "REF_MAX_ATTENUATION_FREQUENCY")
		public Double getRefMaxAttenuationFrequency() {
			return refMaxAttenuationFrequency;
		}

		public void setRefMaxAttenuationFrequency(Double refMaxAttenuationFrequency) {
			this.refMaxAttenuationFrequency = refMaxAttenuationFrequency;
		}

		@Column(name = "ATTENUATION")
		public Double getAttenuation() {
			return attenuation;
		}

		public void setAttenuation(Double attenuation) {
			this.attenuation = attenuation;
		}

		@Column(name = "CAPACITANCE")
		public Double getCapacitance() {
			return capacitance;
		}

		public void setCapacitance(Double capacitance) {
			this.capacitance = capacitance;
		}

		@Column(name = "SHIELD_DIAMETER")
		public Double getShieldDiameter() {
			return shieldDiameter;
		}

		public void setShieldDiameter(Double shieldDiameter) {
			this.shieldDiameter = shieldDiameter;
		}

		@Column(name = "INNER_CONDUCTOR")
		@Enumerated(EnumType.STRING)
		public InnerConductor getInnerConductor() {
			return innerConductor;
		}

		public void setInnerConductor(InnerConductor innerConductor) {
			this.innerConductor = innerConductor;
		}

		@Column(name = "CORE_DIAMETER")
		public Double getCoreDiameter() {
			return coreDiameter;
		}

		public void setCoreDiameter(Double coreDiameter) {
			this.coreDiameter = coreDiameter;
		}

		@Column(name = "NUMBER_OF_CORES")
		public Integer getNumberOfCores() {
			return numberOfCores;
		}

		public void setNumberOfCores(Integer numberOfCores) {
			this.numberOfCores = numberOfCores;
		}

		@Column(name = "NO_OF_QUADS")
		public Integer getNoOfQuads() {
			return noOfQuads;
		}

		public void setNoOfQuads(Integer noOfQuads) {
			this.noOfQuads = noOfQuads;
		}

		@Column(name = "NO_OF_COAX_TUBES")
		public Integer getNoOfCoaxTubes() {
			return noOfCoaxTubes;
		}

		public void setNoOfCoaxTubes(Integer noOfCoaxTubes) {
			this.noOfCoaxTubes = noOfCoaxTubes;
		}

		@Column(name = "OVERALL_DIAMETER")
		public Integer getOverallDiameter() {
			return overallDiameter;
		}

		public void setOverallDiameter(Integer overallDiameter) {
			this.overallDiameter = overallDiameter;
		}

		@Column(name = "CABLE_WEIGHT")
		public Integer getCableWeight() {
			return cableWeight;
		}

		public void setCableWeight(Integer cableWeight) {
			this.cableWeight = cableWeight;
		}

		@Column(name = "MIN_TEMPERATURE")
		public Integer getMinTemperature() {
			return minTemperature;
		}

		public void setMinTemperature(Integer minTemperature) {
			this.minTemperature = minTemperature;
		}

		@Column(name = "MAX_TEMPERATURE")
		public Integer getMaxTemperature() {
			return maxTemperature;
		}

		public void setMaxTemperature(Integer maxTemperature) {
			this.maxTemperature = maxTemperature;
		}

		@Column(name = "CABLE_REEL")
		public Double getCableReel() {
			return cableReel;
		}

		public void setCableReel(Double cableReel) {
			this.cableReel = cableReel;
		}

		@Column(name = "IMPEDANCE")
		public Double getImpedance() {
			return impedance;
		}

		public void setImpedance(Double impedance) {
			this.impedance = impedance;
		}

		@Column(name = "IS_STANDARD_TYPE")
		public Boolean getIsStandardType() {
			return isStandardType;
		}

		public void setIsStandardType(Boolean isStandardType) {
			this.isStandardType = isStandardType;
		}

		/*@OneToMany(fetch = FetchType.LAZY)
		@JoinColumn(name = "coaxCableTypeId", insertable = false, updatable = false)
		public Set<CableGroupType> getCableGroupTypes() {
			return cableGroupTypes;
		}
		
		public void setCableGroupTypes(Set<CableGroupType> cableGroupTypes) {
			this.cableGroupTypes = cableGroupTypes;
		}
		*/
		
		@Transient
		public PossibleCableType getPossibleCableType() {
			
			return PossibleCableType.COAX_PAIR_CABLE;
		}
		@Transient
		@XmlTransient
		private void getElementName() {

		}
		@Transient
		@XmlTransient
		public String getElementId() {
			return getId();
		}
		@Transient
		@XmlTransient
		public String getID_NPT() {
			return getId();
		}
		

}
