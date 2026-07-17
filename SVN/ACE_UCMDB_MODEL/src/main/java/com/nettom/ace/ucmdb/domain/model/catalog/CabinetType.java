package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.model.common.PersistentEntity;

@Entity
@Table(name = "UCMDB_CABINETTYPE_VW")
public class CabinetType implements PersistentEntity<String> ,Comparable<CabinetType>{

	private String id;
	private String cabinetTypeCode;
	private String caption;
	private String manufacturer;
	
	
	@Override
	public int compareTo(CabinetType o) {
		if(o != null)
			return toString().compareTo(o.toString());
		return -1;
	}
	@Id
	@Column(name = "cabinettypeid", nullable = false)
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "cabinettypecode", nullable = false)
	public String getCabinetTypeCode() {
		return cabinetTypeCode;
	}
	
	public void setCabinetTypeCode(String cabinetTypeCode) {
		this.cabinetTypeCode = cabinetTypeCode;
	}
	
	@Column(name = "caption")
	public String getCaption() {
		return caption;
	}
	
	public void setCaption(String caption) {
		this.caption = caption;
	}
	
	@Column(name = "MANUFACTURERID")
	public String getManufacturer() {
		return manufacturer;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	
	
}
