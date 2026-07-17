package com.nettom.ace.ucmdb.domain.model.catalog;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

import com.mobinets.nep.client.model.common.PersistentEntity;


public class NodeCableType implements PersistentEntity<String>,Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4677781770117143813L;
	protected String id;
	protected String name;
	protected String manufacturerId;
	//protected String manufacturerName;
	//protected String eqModelfamily;
	//protected String typeCategory;
	
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Column(name = "MANUFACTURERID")
	public String getManufacturerId() {
		return manufacturerId;
	}
	public void setManufacturerId(String manufacturerId) {
		this.manufacturerId = manufacturerId;
	}
	
	/*@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return manufacturerName;
	}
	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}
	
	@Column(name = "EQ_MODEL_FAMILY")
	public String getEqModelfamily() {
		return eqModelfamily;
	}
	public void setEqModelfamily(String eqModelfamily) {
		this.eqModelfamily = eqModelfamily;
	}
	@Transient
	public String getTypeCategory() {
		return typeCategory;
	}
	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}
	*/
	@Override
	public String toString() {
 		return name;
	}
}
	