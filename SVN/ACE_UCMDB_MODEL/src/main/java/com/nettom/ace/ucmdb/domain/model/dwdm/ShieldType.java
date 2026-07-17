package com.nettom.ace.ucmdb.domain.model.dwdm;

public enum ShieldType {
	
	SINGLE("Single"), 
	SINGLE_SILVER_COVERED_COPPER("Single Silver-Covered Copper"), 
	SINGLE_SILVER_PLATED_COPPER("Single Silver-Plated Copper"), 
	SINGLE_SILVER_PLATED_COPPER_CLAD_STEEL("Single Silver-Plated Copper-Clad Steel"), 
	DOUBLE("Double"), 
	DOUBLE_BRAID("Double Braid"), 
	DUAL_TRIPLE_QUAD("Dual/Triple/Quad"), 
	DUAL_BRAID_SHIELDED_QUAD("Dual Braid Shielded"), 
	UNSPECIFIED("Unspecified");
	private String name;

	private ShieldType(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return name;
	}

	public static ShieldType fromString(String string) {
		if (string == null)
			return null;
		if (string.equalsIgnoreCase("Single"))
			return SINGLE;
		if (string.equalsIgnoreCase("Single Silver-Covered Copper"))
			return SINGLE_SILVER_COVERED_COPPER;
		if (string.equalsIgnoreCase("Single Silver-Plated Copper"))
			return SINGLE_SILVER_PLATED_COPPER;
		if (string.equalsIgnoreCase("Single Silver-Plated Copper-Clad Steel"))
			return SINGLE_SILVER_PLATED_COPPER_CLAD_STEEL;
		if (string.equalsIgnoreCase("Double"))
			return DOUBLE;
		if (string.equalsIgnoreCase("Double Braid"))
			return DOUBLE_BRAID;
		if (string.equalsIgnoreCase("Dual/Triple/Quad"))
			return DUAL_TRIPLE_QUAD;
		if (string.equalsIgnoreCase("Dual Braid Shielded"))
			return DUAL_BRAID_SHIELDED_QUAD;
		if (string.equalsIgnoreCase("Unspecified"))
			return UNSPECIFIED;
		else
			return null;

	}


}
