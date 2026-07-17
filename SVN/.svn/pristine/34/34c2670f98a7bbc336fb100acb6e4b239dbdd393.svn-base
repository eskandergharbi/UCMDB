package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.catalog.Manufacturer;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;

@Entity
@Table(name = "AntennaArmType")
public class AntennaArmType extends NodeType implements TypeWithManufacturer{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1670655405447987412L;

private String model;
    
    
    /** default constructor */
	public AntennaArmType() {
		super();
	}

	/** minimal constructor */
	/*public AntennaArmType(String id) {
		super(id);
	}*/

	// Property accessors
	@Id
	@Column(name = "AntennaArmTypeID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "model")
	public String getModel() {
		return model;
	}
	
	public void setModel(String model) {
		this.model = model;
	}
	
	
	/**
	 * Copy only native type as integer,String.etc...
	 * @param clientType
	 */
	public void copyData(AntennaArmType clientType) {
		
		setName(clientType.getName());
		setModel(clientType.getModel());
		setManufacturer(clientType.getManufacturer());
	}
 
	@Override
	public Manufacturer getManufacturer() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setManufacturer(Manufacturer manufacturer) {
		// TODO Auto-generated method stub
		
	}

}
