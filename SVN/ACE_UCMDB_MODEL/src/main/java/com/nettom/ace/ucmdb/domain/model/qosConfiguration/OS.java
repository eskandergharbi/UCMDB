package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.io.Serializable;

public class OS implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String neType;
	private String neModel;
	private String osType;
	private String manufacturer;
	public static final String ANY = "any";
	
	/** default constructor */
	public OS() {
		
	}
	
	/** full constructor */ 
	public OS(String neType, String neModel, String osType) {
		super();
		this.neType = neType;
		this.neModel = neModel;
		this.osType = osType;
	}
	
	public OS(String neType, String neModel, String osType,String manufacturer) {
		super();
		this.neType = neType;
		this.neModel = neModel;
		this.osType = osType;
		this.manufacturer = manufacturer;
	}

	public String getNeType() {
		return neType;
	}

	public void setNeType(String neType) {
		this.neType = neType;
	}

	public String getNeModel() {
		if(neModel != null && !neModel.isEmpty())
		return neModel;
		return ANY;
	}

	public void setNeModel(String neModel) {
		this.neModel = neModel;
	}

	public String getOsType() {
		if(osType != null && !osType.isEmpty())
		return osType;
		return ANY;
	}

	public void setOsType(String osType) {
		this.osType = osType;
	}
	
	public String getManufacturer() {
		if (manufacturer != null && !manufacturer.isEmpty())
			return manufacturer;
		return ANY;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	@Override
	public boolean equals(Object other) {
		
		if(other == null || !(other instanceof OS))
			return false;
		
		OS otherOS = (OS) other;
		boolean result = true;
		
		if(getNeType() == null && otherOS.getNeType() != null && !otherOS.getNeType().equalsIgnoreCase(ANY))
			return false;
		
		if(getNeType() != null)
			result = result && (getNeType().equalsIgnoreCase(otherOS.getNeType()) || getNeType().equalsIgnoreCase(ANY) || (otherOS.getNeType() != null && otherOS.getNeType().equalsIgnoreCase(ANY)));
		
		if(getNeModel() == null && otherOS.getNeModel() != null)
			return false;
		
		if(getNeModel() != null)
			result = result && (getNeModel().equalsIgnoreCase(otherOS.getNeModel()) || getNeModel().equalsIgnoreCase(ANY) || (otherOS.getNeModel() != null && otherOS.getNeModel().equalsIgnoreCase(ANY)));
		
		if(getOsType() == null && otherOS.getOsType() != null)
			return false;
		
		if(getOsType() != null)
			result = result && (getOsType().equalsIgnoreCase(otherOS.getOsType()) || getOsType().equalsIgnoreCase(ANY) || (otherOS.getOsType() != null && otherOS.getOsType().equalsIgnoreCase(ANY)));
		
		if(getManufacturer() == null && otherOS.getManufacturer() != null)
			return false;
		
		if(getManufacturer() != null)
			result = result && (getManufacturer().equalsIgnoreCase(otherOS.getManufacturer()) || getManufacturer().equalsIgnoreCase(ANY) || (otherOS.getManufacturer() != null && otherOS.getManufacturer().equalsIgnoreCase(ANY)));
		
		return result;
		
	}
	
	public static void main(String[] args) {
		OS os1 = new OS();
		OS os2 = new OS();
		
		System.out.println(os1.equals(os2));
		
		os1.setNeType("neType");
		os2.setNeType("lol");
		System.out.println(os1.equals(os2));

	}

}

