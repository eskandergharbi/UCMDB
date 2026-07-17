package com.nettom.ace.ucmdb.domain.model.dwdm;

public enum InnerConductor {
	
	SILVER_PLATED_COPPER_CLAD_SOFT_STEEL("Silver-Plated Copper-Clad Soft Steel"),
	SILVER_PLATED_COPPER_CLAD_HARD_STEEL("Silver-Plated Copper-Clad Hard Steel"),
	SILVER_PLATED_COPPER("Silver-Plated Copper"),
	UNSPECIFIED("Unspecified");
	
	private String name;

	private InnerConductor(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return name;
	}

	public static InnerConductor fromString(String string) {
		if (string == null)
			return null;
		if (string.equalsIgnoreCase("Silver-Plated Copper-Clad Soft Steel"))
			return SILVER_PLATED_COPPER_CLAD_SOFT_STEEL;
		if (string.equalsIgnoreCase("Silver-Plated Copper-Clad Hard Steel"))
			return SILVER_PLATED_COPPER_CLAD_HARD_STEEL;
		if (string.equalsIgnoreCase("Silver-Plated Copper"))
			return SILVER_PLATED_COPPER;
		if (string.equalsIgnoreCase("Unspecified"))
			return UNSPECIFIED;
		else
			return null;

	}

}
