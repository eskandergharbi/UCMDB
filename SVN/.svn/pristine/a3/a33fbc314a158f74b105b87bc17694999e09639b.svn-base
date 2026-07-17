package com.nettom.ace.ucmdb.domain.model.catalog;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.InstanceType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.network.EntryWithName;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "MANUFACTURER")
public class Manufacturer extends InstanceType implements EntryWithName{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
		
	protected boolean isDefault;
	private String shortName;
	private String address;
	private String email;
	private String phone;
	private String vendorTypeId;
	private ActivationStatus activationStatus;
	
	
	// Constructors
	
	/** default constructor */
	public Manufacturer() {
	}
	
	
	public Manufacturer(String name ,boolean isDefault, String shortName, String address, String email, String phone,String vendorTypeId,ActivationStatus activationStatus) {
		this.name =name;
		this.isDefault = isDefault;
		this.shortName = shortName;
		this.address = address;
		this.email = email;
		this.phone = phone;
		this.vendorTypeId = vendorTypeId;
		this.activationStatus=activationStatus;
	}


	/** minimal constructor */
	public Manufacturer(String id) {
		this.id = id;
	}
	
	
	// Property accessors
	@Id
	@Column(name = "ManufacturerID", nullable = false)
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
	
	@Column(name = "CatalogID")
	public String getCatalogId() {
		return catalogId;
	}
	
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	} 
	
	@Column(name = "isDefault")
	public boolean isDefault() {
		return isDefault;
	}

	public void setDefault(boolean isDefault) {
		this.isDefault = isDefault;
	}
	@Column(name = "SHORT_NAME")
	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}
	@Column(name = "ADDRESS")
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	@Column(name = "EMAIL")
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	@Column(name = "VENDOR_TYPE_ID")
	public String getVendorTypeId() {
		return vendorTypeId;
	}

	public void setVendorTypeId(String vendorTypeId) {
		this.vendorTypeId = vendorTypeId;
	}

	@Column(name = "PHONE")
	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	@Column(name = "ACTIVATION_STATUS")
	@Enumerated(EnumType.STRING)
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}

	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}


	public String toString() {
		return getName();
	}
	
	public static Manufacturer resolveManufacturer(List<Manufacturer> manufacturers, 
			String manufacturerName, String newId, Catalog _catalog, String username){
		Iterator<Manufacturer> iterator = manufacturers.iterator();
		while (iterator.hasNext()) {
			String forTest;
			Manufacturer manufacturer = (Manufacturer) iterator.next();
			if(manufacturerName.equalsIgnoreCase(manufacturer.getName())){
				return manufacturer;
			}
			if(manufacturerName.indexOf(" ")!=-1){
			forTest = manufacturerName.substring(0, manufacturerName.indexOf(" ")-1);
				if(forTest.equalsIgnoreCase(manufacturer.getName())){
					return manufacturer;
				}
			}
		}
		Manufacturer manufacturer = new Manufacturer(newId);
		manufacturer.setName(manufacturerName);
		manufacturer.setCatalogId( _catalog.getId());
//		manufacturer.setChangedate(new Date());
//		manufacturer.setInsertdate(new Date());
		return manufacturer;
	}
	
	
	
	@Transient
	@XmlTransient
	public ManufacturerValue getManufacturerValue(){
		return getManufacturer();
	}
	
	@Transient
	@XmlTransient
	public ManufacturerValue getManufacturer(){
		ManufacturerValue res =null;
		if(getName()!=null){
			try
			{
				res= ManufacturerValue.valueOf(getName());
			}catch(Exception e)
			{
				res=ManufacturerValue.UNKNOWN;
			}
		}
		return res;
	}
	
	
	@Transient
	public static Map<String,Manufacturer> getManufacturersById(Collection<Manufacturer> manufacturers){
		Map<String,Manufacturer> res= new HashMap<>();
		if(manufacturers!=null){
			for (Manufacturer manufacturer : manufacturers) {
				if(manufacturer.getId()!=null && !manufacturer.getId().isEmpty()){
					res.put(manufacturer.getId(), manufacturer);
				}
			}
		}
		return res;
	}
	@Transient
	public static Map<String, Manufacturer> getManufacturersByUpperName(Collection<Manufacturer> manufacturers){
		Map<String,Manufacturer> res = new HashMap<String,Manufacturer>();
	
		if(manufacturers==null)
			return res;
		
		for (Manufacturer manufacturer : manufacturers) {
			if(manufacturer.getName()!=null){
				res.put(manufacturer.getName().toUpperCase(), manufacturer);
			}
		}

		return res;
	}
	@Transient
	public static Map<String, Manufacturer> getManufacturersByUpperEmail(Collection<Manufacturer> manufacturers){
		Map<String,Manufacturer> res = new HashMap<String,Manufacturer>();
	
		if(manufacturers==null)
			return res;
		
		for (Manufacturer manufacturer : manufacturers) {
			if(manufacturer.getEmail()!=null){
				res.put(manufacturer.getEmail().toUpperCase(), manufacturer);
			}
		}

		return res;
	}
	@Transient
	public static Map<String, Manufacturer> getManufacturersByUpperPhone(Collection<Manufacturer> manufacturers){
		Map<String,Manufacturer> res = new HashMap<String,Manufacturer>();
	
		if(manufacturers==null)
			return res;
		
		for (Manufacturer manufacturer : manufacturers) {
			if(manufacturer.getPhone()!=null){
				res.put(manufacturer.getPhone().toUpperCase(), manufacturer);
			}
		}

		return res;
	}
}
