package com.nettom.ace.ucmdb.domain.model.management.person.contactperson;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity(name = "VENDOR_TYPE")
public class VendorType extends Followed{

	private static final long serialVersionUID = -4537822284088815333L;
	
	public static final String DEFAULT_MANUFACTURER_TYPE_NAME="Manufacturer";

	private String name;
	private Boolean isReadOnly;
	
	public VendorType() {
		
	}
	
	@Id
	@Column(name = "ID")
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

	@Column(name = "IS_READ_ONLY")
	public Boolean getIsReadOnly() {
		return isReadOnly;
	}
	
	public void setIsReadOnly(Boolean isReadOnly) {
		this.isReadOnly = isReadOnly;
	}

	@Transient
	public static Set <String> getNamesByUpperCase(List <VendorType> vendorTypes){
		Set <String> names = new HashSet<String>();
		for(VendorType vendorType:vendorTypes){
			if(vendorType.getName()!= null)
				names.add(vendorType.getName().toUpperCase());
		}
		return names;
	}
	
	@Transient
	public static Map<String, VendorType> getVendorTypeByUpperName(Collection<VendorType> vendorTypes){
		Map<String,VendorType> res = new HashMap<String,VendorType>();
	
		if(vendorTypes==null)
			return res;
		
		for (VendorType vendorType : vendorTypes) {
			if(vendorType.getName()!=null){
				res.put(vendorType.getName().toUpperCase(), vendorType);
			}
		}

		return res;
	}

	@Override
	public String toString() {
		return getName();
	}
	
}
