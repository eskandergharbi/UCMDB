package com.nettom.ace.ucmdb.domain.model.network.zone;

public enum AreaBoundaryTypes {
	COPPER_CABINET("Copper Cabinet"), FIBER_CABINET("Fiber Cabinet"), AP("AP"), DP("DP"),EXCHANGE("Exchange");
	private String name;

	private AreaBoundaryTypes(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return name;
	}

	public static AreaBoundaryTypes fromString(String string) {
		if (string == null)
			return null;             
		if (string.equalsIgnoreCase("Copper Cabinet"))
			return COPPER_CABINET;
		if (string.equalsIgnoreCase("Fiber Cabinet"))
			return FIBER_CABINET;
		if (string.equalsIgnoreCase("AP"))
			return AP;
		if (string.equalsIgnoreCase("DP"))
			return DP;
		if (string.equalsIgnoreCase("Exchange"))
			return EXCHANGE;
		else
			return null;

	}

	public static AreaBoundaryTypes[] getCabinetsType() {
		AreaBoundaryTypes[] cabinetsType = new AreaBoundaryTypes[2];
		cabinetsType[0] = COPPER_CABINET;
		cabinetsType[1] = FIBER_CABINET;
		return cabinetsType;
	}

	public static  AreaBoundaryTypes[] getPointsType() {
		AreaBoundaryTypes[] cabinetsType = new AreaBoundaryTypes[2];
		cabinetsType[1] = DP;
		cabinetsType[0] = AP;
		return cabinetsType;
	}

}

