package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.UserTypes.Cabling;
import com.nettom.ace.ucmdb.domain.model.UserTypes.Conductors;
import com.nettom.ace.ucmdb.domain.model.catalog.Manufacturer;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeCableType;

@Entity
@Table(name = "COPPERCABLETYPE")
public class CopperCableType extends NodeCableType{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8004871934551681737L;
	
	private Manufacturer manufacturer;// string
	
	// Construction
	private Conductors conductor;
	private Float conductorDiameter;// between 0.1 and 2.0 (mm)
	private Integer pairsNumber;// readonly calculated from (number of sub unit) x (number of pairs per unit)
	private Integer subUnitNumber;// 10 sub-unit each of 10 pairs. Between 1 and 50
	private Integer pairsNumberPerUnit;// Between 1 and 100;
	private Cabling cablingElement;
	
	// Mechanical Characteristics
	private Float outerDiameter;// Between 1 and 99 (mm)
	private Float cableWeight;// Between 1 and 999 (Kg/Km)
	private Float minTemperature;// (range will be standard temperature range for celcius) between -50 and 80, min less than max (ï¿½C)
	private Float maxTemperature;// (range will be standard temperature range for celcius) between -50 and 80, min less than max (ï¿½C)
	private Float cableLength;// between 1 and 1000 (m.)
	
	// Electrical Characteristics
	private Float impedance;// between 10 and 200 (Ohm)
	
	private String partNumber;
	private String internalPartNumber;
	private String elementDescription;
	
	//private Set<CableGroupType> cableGroupTypes = new HashSet<CableGroupType>();
	
	@Id
	@Column(name = "Id", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name")
	@Override
	public String getName() {
		return super.getName();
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
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ManufacturerID")
	@XmlIDREF
	public Manufacturer getManufacturer() {
		return manufacturer;
	}
	
	public void setManufacturer(Manufacturer manufacturer) {
		this.manufacturer = manufacturer;
	}
	
	@Column(name = "Conductor")
	public Conductors getConductor() {
		return conductor;
	}
	
	public void setConductor(Conductors conductor) {
		this.conductor = conductor;
	}
	
	@Column(name = "ConductorDiameter")
	public Float getConductorDiameter() {
		return conductorDiameter;
	}
	
	public void setConductorDiameter(Float conductorDiameter) {
		this.conductorDiameter = conductorDiameter;
	}
	
	@Column(name = "PairsNumber")
	public Integer getPairsNumber() {
		return pairsNumber;
	}
	
	public void setPairsNumber(Integer pairsNumber) {
		this.pairsNumber = pairsNumber;
	}
	
	@Column(name = "SubUnitNumber")
	public Integer getSubUnitNumber() {
		return subUnitNumber;
	}
	
	public void setSubUnitNumber(Integer subUnitNumber) {
		this.subUnitNumber = subUnitNumber;
	}
	
	@Column(name = "PairsNumberPerUnit")
	public Integer getPairsNumberPerUnit() {
		return pairsNumberPerUnit;
	}
	
	public void setPairsNumberPerUnit(Integer pairsNumberPerUnit) {
		this.pairsNumberPerUnit = pairsNumberPerUnit;
	}
	
	@Column(name = "CablingElement")
	public Cabling getCablingElement() {
		return cablingElement;
	}
	
	public void setCablingElement(Cabling cablingElement) {
		this.cablingElement = cablingElement;
	}
	
	@Column(name = "OuterDiameter")
	public Float getOuterDiameter() {
		return outerDiameter;
	}
	
	public void setOuterDiameter(Float outerDiameter) {
		this.outerDiameter = outerDiameter;
	}
	
	@Column(name = "CableWeight")
	public Float getCableWeight() {
		return cableWeight;
	}
	
	public void setCableWeight(Float cableWeight) {
		this.cableWeight = cableWeight;
	}
	
	@Column(name = "MinTemperature")
	public Float getMinTemperature() {
		return minTemperature;
	}
	
	public void setMinTemperature(Float minTemperature) {
		this.minTemperature = minTemperature;
	}
	
	@Column(name = "MaxTemperature")
	public Float getMaxTemperature() {
		return maxTemperature;
	}
	
	public void setMaxTemperature(Float maxTemperature) {
		this.maxTemperature = maxTemperature;
	}
	
	@Column(name = "CableLength")
	public Float getCableLength() {
		return cableLength;
	}
	
	public void setCableLength(Float cableLength) {
		this.cableLength = cableLength;
	}
	
	@Column(name = "Impedance")
	public Float getImpedance() {
		return impedance;
	}
	
	public void setImpedance(Float impedance) {
		this.impedance = impedance;
	}
	
	/*@Override
	@Transient
	public PossibleCableType getPossibleCableType() {
		
		return PossibleCableType.COPPER_PAIR_CABLE;
	}
	
	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "copperCableTypeId", insertable = false, updatable = false)
	public Set<CableGroupType> getCableGroupTypes() {
		return cableGroupTypes;
	}
	
	public void setCableGroupTypes(Set<CableGroupType> cableGroupTypes) {
		this.cableGroupTypes = cableGroupTypes;
	}
	@Transient
	@Override
	@XmlTransient
	public String getElementName() {
		return getName();
	}
	@Transient
	@Override
	@XmlTransient
	public String getElementId() {
		return getId();
	}
	@Transient
	@Override
	@XmlTransient
	public String getID_NPT() {
		return getId();
	}
	*/
	@Column(name = "PART_NUMBER")
	public String getPartNumber() {
		return partNumber;
	}
	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}
	
	@Column(name = "ELEMENT_DESCRIPTION")
	public String getElementDescription() {
		return elementDescription;
	}
	public void setElementDescription(String elementDescription) {
		this.elementDescription = elementDescription;
	}
	
	@Column(name = "INTERNAL_PART_NUMBER")
	public String getInternalPartNumber() {
		return internalPartNumber;
	}
	public void setInternalPartNumber(String internalPartNumber) {
		this.internalPartNumber = internalPartNumber;
	}

}
