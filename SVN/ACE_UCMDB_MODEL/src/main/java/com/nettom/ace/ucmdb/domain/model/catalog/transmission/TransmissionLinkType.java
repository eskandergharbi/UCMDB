package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Equipment;
import com.nettom.ace.ucmdb.domain.model.InstanceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OduConnectionType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OduType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.dimension.DimLinkType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity(name = "TransmissionLinkType")
public class TransmissionLinkType extends InstanceType implements DimLinkType, Comparable<Object> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// Fields
	protected Long nbLinkPieces = 0L;
	
	protected Boolean hasAdmFunctionality = false;
	protected String manufacturer;
	protected String linkTypeModel;
	protected Integer nbLanPort = 1;
	
	protected TransmissionTechnology transmissionTechnology = TransmissionTechnology.PDH;
	protected TransmissionMode transmissionMode = TransmissionMode.E1;
	protected Float capacity = 0f;
	protected Boolean isChannelized = false;
	protected LinkType linkType = LinkType.Electrical;
	protected Float congestionThreshold;
	private Long maxE1Capacity = 0L;
	protected OduType oduType;
	protected OduConnectionType oduConnectionType;
	protected Integer endOfLife = 0;
	protected Boolean ethToMLppp = false;
	private Equipment equipment;
	protected Float upStreamCapacity = 0f;
	protected String alias;
	
	// Constructors
	
	/** Default constructor */
	public TransmissionLinkType() {
		super();
	}
	
	/** Minimal constructor */
	public TransmissionLinkType(String id) {
		super(id);
	}
	
	// Property accessors
	@Id
	@Column(name = "TrLinkTypeID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "NbLinkPieces")
	public Long getNbLinkPieces() {
		return nbLinkPieces;
	}
	
	public void setNbLinkPieces(Long nbLinkPieces) {
		this.nbLinkPieces = nbLinkPieces;
	}
	
	@Column(name = "HasAdmFunctionality")
	public Boolean getHasAdmFunctionality() {
		if(hasAdmFunctionality != null)
			return hasAdmFunctionality;
		return false;
	}
	
	public void setHasAdmFunctionality(Boolean hasAdmFunctionality) {
		this.hasAdmFunctionality = hasAdmFunctionality;
	}
	
	@Column(name = "TransmissionTechnology")
	public TransmissionTechnology getTransmissionTechnology() {
		return transmissionTechnology;
	}
	
	public void setTransmissionTechnology(TransmissionTechnology transmissionTechnology) {
		this.transmissionTechnology = transmissionTechnology;
	}
	
	@Column(name = "TransmissionMode")
	public TransmissionMode getTransmissionMode() {
		if(transmissionMode == null)
			return TransmissionMode.UNKNOWN;
		return transmissionMode;
	}
	
	public void setTransmissionMode(TransmissionMode transmissionMode) {
		this.transmissionMode = transmissionMode;
	}
	
	@Column(name = "Capacity")
	public Float getCapacity() {
		return capacity;
	}
	

	public void setCapacity(Float capacity) {
		this.capacity = capacity;
	}
	
	@Column(name = "MaxE1Capacity")
	public Long getMaxE1Capacity() {
		if(maxE1Capacity != null)
			return maxE1Capacity;
		return 0l;
	}

	public void setMaxE1Capacity(Long maxE1Capacity) {
		this.maxE1Capacity = maxE1Capacity;
	}
	
	@Column(name = "IsChannelized")
	public Boolean getIsChannelized() {
		return isChannelized == null ? false : isChannelized;
	}
	
	public void setIsChannelized(Boolean isChannelized) {
		this.isChannelized = isChannelized;
	}
	
	@Column(name = "LinkType")
	public LinkType getLinkType() {
		return linkType;
	}
	
	public void setLinkType(LinkType linkType) {
		this.linkType = linkType;
	}

	@Column(name = "ManufacturerID")
	@XmlIDREF
	public String getManufacturer() {
		return this.manufacturer;
	}
	
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	
	@Column(name = "CatalogID")
	public String getCatalogId() {
		return catalogId;
	}
	
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	
	@Column(name = "Model")
	public String getLinkTypeModel() {
		return linkTypeModel;
	}
	

	public void setLinkTypeModel(String linkTypeModel) {
		this.linkTypeModel = linkTypeModel;
	}
	
	@Column(name = "CongestionThreshold")
	public Float getCongestionThreshold() {
		return congestionThreshold;
	}
	
	public void setCongestionThreshold(Float congestionThreshold) {
		this.congestionThreshold = congestionThreshold;
	}
	
	@Column(name = "OduType")
	public OduType getOduType() {
		return oduType;
	}
	
	public void setOduType(OduType oduType) {
		this.oduType = oduType;
	}
	
	@Column(name = "OduConnectionType")
	public OduConnectionType getOduConnectionType() {
		return oduConnectionType;
	}
	
	public void setOduConnectionType(OduConnectionType oduConnectionType) {
		this.oduConnectionType = oduConnectionType;
	}
	
	@Column(name = "EndOfLife")
	public Integer getEndOfLife() {
		if(endOfLife != null)
			return endOfLife;
		return 0;
	}
	
	public void setEndOfLife(Integer endOfLife) {
		this.endOfLife = endOfLife;
	}
	
	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@PrimaryKeyJoinColumn
	public Equipment getEquipment() {
		return equipment;
	}
	
	public void setEquipment(Equipment equipment) {
		this.equipment = equipment;
	}
	
	@Column(name = "ethtomlppp")
	public Boolean getEthToMLppp() {
		if(ethToMLppp != null)
			return ethToMLppp;
		return false;
	}
	
	public void setEthToMLppp(Boolean ethToMLppp) {
		this.ethToMLppp = ethToMLppp;
	}
	
	@Column(name = "upstreamcapacity")
	public Float getUpStreamCapacity() {
		return upStreamCapacity;
	}
	
	public void setUpStreamCapacity(Float upStreamCapacity) {
		this.upStreamCapacity = upStreamCapacity;
	}

	@Column(name = "alias")
	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}
	
	@Transient
	public String getID_NPT() {		
		return getId();
	}
	
	@Transient
	public boolean isEthernetLink() {		
		if(getTransmissionMode() != null)
			if(getTransmissionMode() == TransmissionMode.ETHERNET || getTransmissionMode() == TransmissionMode.FETH
			        || getTransmissionMode() == TransmissionMode.GETH || getTransmissionMode() == TransmissionMode.TENGETH
			        || getTransmissionMode() == TransmissionMode.ETHERNET_E1 || getTransmissionMode() == TransmissionMode.FortyGETH
			        || getTransmissionMode() == TransmissionMode.HundredGETH)
				return true;
		return false;
	}
	
	@Transient
	public boolean isFCLink() {
		if(getTransmissionMode() != null)
			if(getTransmissionMode().isFC())
				return true;
		return false;
	}
	
	@Transient
	public boolean hasEthernetAndE1Mode() {
		if(getTransmissionMode() != null)
			if(getTransmissionMode() == TransmissionMode.ETHERNET_E1)
				return true;
		return false;
	}
	
	@Transient
	public boolean isDWDMLink() {
		if(getTransmissionTechnology() != null)
			if(getTransmissionTechnology().equals(TransmissionTechnology.CWDM) || getTransmissionTechnology().equals(TransmissionTechnology.DWDM))
				return true;
		return false;
	}
	
	@Transient
	public boolean isXDSLLink() {
		if(getTransmissionTechnology() != null)
			if(getTransmissionTechnology().equals(TransmissionTechnology.xDSL))
				return true;
		return false;
	}
	
	@Transient
	public Long getMbCapacity() {
		if(getCapacity() != null)
			return getCapacity().longValue();
		return 0l;
	}
	
	public String toString() {
		return getName();
	}
	
	@Transient
	public UserTypes.LinkType getMediumType() {
		return getLinkType();
	}
	

	@Transient
	public boolean isInternalLink() {
		return false;
	}
	

	@Transient
	public boolean isLeasedLineLink() {
		return false;
	}
	
	
	public <T extends TransmissionLinkType> T copy(Class<T> clazz) {
		
		T newInstance = clazz.cast(this.clone());
		newInstance.setName(getName());
		newInstance.setNbLinkPieces(getNbLinkPieces());
		if(getCatalogId() != null)
			newInstance.setCatalogId(getCatalogId());
		newInstance.setLinkTypeModel(getLinkTypeModel());
		if(getManufacturer() != null)
			newInstance.setManufacturer(getManufacturer());
		newInstance.setHasAdmFunctionality(getHasAdmFunctionality());
		newInstance.setCapacity(getCapacity());
		newInstance.setMaxE1Capacity(getMaxE1Capacity());
		newInstance.setTransmissionMode(getTransmissionMode());
		newInstance.setTransmissionTechnology(getTransmissionTechnology());
		newInstance.setIsChannelized(getIsChannelized());
		newInstance.setLinkType(getLinkType());
		newInstance.setEndOfLife(getEndOfLife());
		newInstance.setEthToMLppp(getEthToMLppp());
		
		return newInstance;
	}
	
	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Transient
	public boolean hasEthToMlppp() {
		if(getEthToMLppp() != null)
			return getEthToMLppp();
		return false;
	}

	@Transient
	public boolean isChannelized() {
		return getIsChannelized() == null ? false : getIsChannelized();
	}


	@Transient
	public String getManufacturerName() {
		return manufacturer==null ? null:manufacturer;
	}

}
