package com.nettom.ace.ucmdb.domain.model.dwdm;

public enum CopperDistributionCategoryType {
	
	MDF("MDF"), 
	IDF("IDF"),
	DP("DP");
	private String name;

	private CopperDistributionCategoryType(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return name;
	}

	public static CopperDistributionCategoryType fromString(String string) {
		if (string == null)
			return null;
		if (string.equalsIgnoreCase("MDF"))
			return MDF;
		if (string.equalsIgnoreCase("IDF"))
			return IDF;
		if (string.equalsIgnoreCase("DP"))
			return DP;
		else
			return null;

	}
}