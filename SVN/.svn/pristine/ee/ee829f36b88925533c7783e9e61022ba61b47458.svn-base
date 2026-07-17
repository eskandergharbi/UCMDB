package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

public enum IduTypeCategory {

	MW_IDU("MW-IDU"), VSAT_IDU("VSAT-IDU"), REPEATER("REPEATER");
	private String name;

	private IduTypeCategory(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return name;
	}

	public static IduTypeCategory fromString(String value) {
		if(value == null)
			return null;
		if(MW_IDU.toString().equalsIgnoreCase(value))
			return MW_IDU;
		if(VSAT_IDU.toString().equalsIgnoreCase(value))
			return VSAT_IDU;
		if(REPEATER.toString().equalsIgnoreCase(value))
			return REPEATER;
		else
			return null;

	}
}
