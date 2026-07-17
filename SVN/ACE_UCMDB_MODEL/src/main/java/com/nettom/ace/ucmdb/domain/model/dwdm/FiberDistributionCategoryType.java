package com.nettom.ace.ucmdb.domain.model.dwdm;
public enum FiberDistributionCategoryType {
	
	ODF("ODF"), 
	AP("AP"),
	ATB("ATB"),
	FTP("FTP");
	private String name;

	private FiberDistributionCategoryType(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return name;
	}

	public static FiberDistributionCategoryType fromString(String string) {
		if (string == null)
			return null;
		if (string.equalsIgnoreCase("ODF"))
			return ODF;
		if (string.equalsIgnoreCase("AP"))
			return AP;
		if (string.equalsIgnoreCase("ATB"))
			return ATB;
		if (string.equalsIgnoreCase("FTP"))
			return FTP;
		else
			return null;

	}
}