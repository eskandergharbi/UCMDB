package com.nettom.ace.ucmdb.domain.model.dwdm;



import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleCableType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeCableType;


@Entity
@Table(name = "FOCABLETYPE")
public class FoCableType extends NodeCableType{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public static final String NATURE_SINGLE_MODE = "Single-mode";
	public static final String NATURE_MULTI_MODE = "Multimode";
	public static final String NATURE_HYBRID = "Hybrid/Composite";
	
	private String name;
	private String cableType;// loose tube or tight buffered
	private String nature;// Single-mode, Multimode or Hybrid/Composite
	private Integer countOfSingleModeFiber;// Enabled only if Type is not Multimode
	private Integer countOfMultiModeFiberOptic;// Enabled only if Type is not Single-mode
	private Integer nbTubes;
	private Integer nbStrandsPerTube;
	// Link Budget stuff
	private Float attenuationFactor;
	private Float connectorLoss;
	private Float chromaticDispersion;
	private Float chromaticDispersionSlope;
	private Float numericalAperture;
	private Float zeroDispersionWaveLenght;
	private Float pmdLinkDesignValue;
	private Float nonLinearRefractiveIndex;
	private Float effectiveCoreArea;
	private Float outerDiameter;
	private Float cableWeight;
	private Float minBend;
	private Float maxBend;
	private Float cableLength;
	private String partNumber;
	private String internalPartNumber;
	private String elementDescription;
	
	//private Set<BufferType> bufferTypes = new HashSet<BufferType>();
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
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
	
	@Override
	public String getManufacturerId() {
		return super.getManufacturerId();
	}
	
	@Column(name = "CABLETYPE")
	public String getCableType() {
		return cableType;
	}
	
	public void setCableType(String cableType) {
		this.cableType = cableType;
	}
	
	@Column(name = "NATURE")
	public String getNature() {
		return nature;
	}
	
	public void setNature(String nature) {
		this.nature = nature;
	}
	
	@Column(name = "COUNTOFSINGLEMODEFIBER")
	public Integer getCountOfSingleModeFiber() {
		return countOfSingleModeFiber;
	}
	
	public void setCountOfSingleModeFiber(Integer countOfSingleModeFiber) {
		this.countOfSingleModeFiber = countOfSingleModeFiber;
	}
	
	@Column(name = "COUNTOFMULTIMODEFIBEROPTIC")
	public Integer getCountOfMultiModeFiberOptic() {
		return countOfMultiModeFiberOptic;
	}
	
	public void setCountOfMultiModeFiberOptic(Integer countOfMultiModeFiberOptic) {
		this.countOfMultiModeFiberOptic = countOfMultiModeFiberOptic;
	}
	
	@Column(name = "NBTUBES")
	public Integer getNbTubes() {
		return nbTubes;
	}
	
	public void setNbTubes(Integer nbTubes) {
		this.nbTubes = nbTubes;
	}
	
	@Column(name = "NBSTRANDSPERTUBE")
	public Integer getNbStrandsPerTube() {
		return nbStrandsPerTube;
	}
	
	public void setNbStrandsPerTube(Integer nbStrandsPerTube) {
		this.nbStrandsPerTube = nbStrandsPerTube;
	}
	
	// Link Budget stuff
	@Column(name = "CONNECTORLOSS")
	public Float getConnectorLoss() {
		return connectorLoss;
	}
	
	public void setConnectorLoss(Float connectorLoss) {
		this.connectorLoss = connectorLoss;
	}
	
	@Column(name = "ZERODISPERSIONWAVELENGHT")
	public Float getZeroDispersionWaveLenght() {
		return zeroDispersionWaveLenght;
	}
	
	public void setZeroDispersionWaveLenght(Float zeroDispersionWaveLenght) {
		this.zeroDispersionWaveLenght = zeroDispersionWaveLenght;
	}
	
	@Column(name = "PMDLINKDESIGNVALUE")
	public Float getPmdLinkDesignValue() {
		return pmdLinkDesignValue;
	}
	
	public void setPmdLinkDesignValue(Float pmdLinkDesignValue) {
		this.pmdLinkDesignValue = pmdLinkDesignValue;
	}
	
	@Column(name = "ATTENUATIONFACTOR")
	public Float getAttenuationFactor() {
		return attenuationFactor;
	}
	
	public void setAttenuationFactor(Float attenuationFactor) {
		this.attenuationFactor = attenuationFactor;
	}
	
	@Column(name = "CHROMATICDISPERSION")
	public Float getChromaticDispersion() {
		return chromaticDispersion;
	}
	
	public void setChromaticDispersion(Float chromaticDispersion) {
		this.chromaticDispersion = chromaticDispersion;
	}
	
	@Column(name = "CHROMATICDISPERSIONSLOPE")
	public Float getChromaticDispersionSlope() {
		return chromaticDispersionSlope;
	}
	
	public void setChromaticDispersionSlope(Float chromaticDispersionSlope) {
		this.chromaticDispersionSlope = chromaticDispersionSlope;
	}
	
	@Column(name = "NUMERICALAPERTURE")
	public Float getNumericalAperture() {
		return numericalAperture;
	}
	
	public void setNumericalAperture(Float numericalAperture) {
		this.numericalAperture = numericalAperture;
	}
	
	@Column(name = "NONLINEARREFRACTIVEINDEX")
	public Float getNonLinearRefractiveIndex() {
		return nonLinearRefractiveIndex;
	}
	
	public void setNonLinearRefractiveIndex(Float nonLinearRefractiveIndex) {
		this.nonLinearRefractiveIndex = nonLinearRefractiveIndex;
	}
	
	@Column(name = "EFFECTIVECOREAREA")
	public Float getEffectiveCoreArea() {
		return effectiveCoreArea;
	}
	
	public void setEffectiveCoreArea(Float effectiveCoreArea) {
		this.effectiveCoreArea = effectiveCoreArea;
	}
	
	@Column(name = "outerdiameter")
	public Float getOuterDiameter() {
		return outerDiameter;
	}
	
	public void setOuterDiameter(Float outerDiameter) {
		this.outerDiameter = outerDiameter;
	}
	
	@Column(name = "cableweight")
	public Float getCableWeight() {
		return cableWeight;
	}
	
	public void setCableWeight(Float cableWeight) {
		this.cableWeight = cableWeight;
	}
	
	@Column(name = "minbend")
	public Float getMinBend() {
		return minBend;
	}
	
	public void setMinBend(Float minBend) {
		this.minBend = minBend;
	}
	
	@Column(name = "maxbend")
	public Float getMaxBend() {
		return maxBend;
	}
	
	public void setMaxBend(Float maxBend) {
		this.maxBend = maxBend;
	}
	
	@Column(name = "cablelength")
	public Float getCableLength() {
		return cableLength;
	}
	
	public void setCableLength(Float cableLength) {
		this.cableLength = cableLength;
	}
	
	@Transient
	public PossibleCableType getPossibleCableType() {
		
		return PossibleCableType.FO_STRAND_CABLE;
	}
	
	/*@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "bufferTypeId",insertable = false,updatable = false)
	public Set<BufferType> getBufferTypes() {
		return bufferTypes;
	}
	
	public void setBufferTypes(Set<BufferType> bufferTypes) {
		this.bufferTypes = bufferTypes;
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


