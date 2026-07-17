package com.nettom.ace.ucmdb.domain.model.catalog;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;

@MappedSuperclass
public class NodeType implements PersistentEntity<String>,Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4677781770117143813L;
	protected String id;
	protected String name;
	protected String manufacturerId;
	protected String manufacturerName;
	protected String eqModelfamily;
	protected String typeCategory;
	protected String typeModel;
	protected String defaultBoardType;
	
	@Column(name = "TYPE_ID")
	@Id
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "TYPE_NAME")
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
	
	@Column(name = "MANUFACTURER_NAME")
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

	
	@Column(name = "TYPE_MODEL")
	public String getTypeModel() {
		return typeModel;
	}
	public void setTypeModel(String model) {
		this.typeModel = model;
	}
	
	
	@Column(name = "DEFAULTBOARDTYPE")
	public String getDefaultBoardType() {
		return defaultBoardType;
	}
	
	public void setDefaultBoardType(String defaultBoardType) {
		this.defaultBoardType = defaultBoardType;
	}
	@Override
	public String toString() {
 		return name;
	}
	@Transient
	public String getModel() {
        return typeModel;
    }
	@Transient
	public ManufacturerValue getManufacturerValue(){
		if(manufacturerId!=null && manufacturerName!=null){
			return ManufacturerValue.valueOfManufacturer(manufacturerName);
		}
		return null;
	}
	
}
