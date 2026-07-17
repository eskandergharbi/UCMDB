package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "MANUFACTURER_DEFAULT_LINK_TYPE")
public class ManufacturerDefaultLinkType extends Followed {

	private static final long serialVersionUID = 1L;
	
	protected String manufacturer;
	protected String transmissionLinkType;
	
	public ManufacturerDefaultLinkType() {
		super();
	}
	
	protected ManufacturerDefaultLinkType(String id) {
		this();
		super.id = id;
	}
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Manufacturer")
	@XmlIDREF
	public String getManufacturer() {
		return manufacturer;
	}
	
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	
	@Column(name = "TransmissionLinkType")
	@XmlIDREF
	public String getTransmissionLinkType() {
		return transmissionLinkType;
	}
	
	public void setTransmissionLinkType(String transmissionLinkType) {
		this.transmissionLinkType = transmissionLinkType;
	}
}
