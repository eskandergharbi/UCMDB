package com.nettom.ace.ucmdb.domain.model.dwdm;

public enum DielectricType {

	SOLID_POLYETHYLENE("Solid Polyethylene (PE)"), 
	FOAM_POLYETHYLENE("Foam Polyethylene (FE)"), 
	FOAM_POLYSTERENE("Foam Polystyrene (FS)"), 
	POLYETHYLENE_FOAM("Polyethylene Foam (PF)"), 
	POLY_TETRA_FLUOROETHYLENE("PolyTetraFluoroethylene (PTFE)"), 
	AIR_SPACE_POLYETHYLENE("Air Space Polyethylene (ASP)"), 
	UNSPECIFIED("Unspecified");

	private String name;

	private DielectricType(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return name;
	}
	
	public static DielectricType fromString(String string) {
		if (string == null)
			return null;
		if (string.equalsIgnoreCase("Solid Polyethylene (PE)"))
			return SOLID_POLYETHYLENE;
		if (string.equalsIgnoreCase("Foam Polyethylene (FE)"))
			return FOAM_POLYETHYLENE;
		if (string.equalsIgnoreCase("Foam Polystyrene (FS)"))
			return FOAM_POLYSTERENE;
		if (string.equalsIgnoreCase("Polyethylene Foam (PF)"))
			return POLYETHYLENE_FOAM;
		if (string.equalsIgnoreCase("PolyTetraFluoroethylene (PTFE)"))
			return POLY_TETRA_FLUOROETHYLENE;
		if (string.equalsIgnoreCase("Air Space Polyethylene (ASP)"))
			return AIR_SPACE_POLYETHYLENE;
		if (string.equalsIgnoreCase("Unspecified"))
			return UNSPECIFIED;
		else
			return null;

	}

}
