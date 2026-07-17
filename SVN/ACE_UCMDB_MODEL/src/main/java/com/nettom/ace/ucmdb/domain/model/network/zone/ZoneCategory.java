package com.nettom.ace.ucmdb.domain.model.network.zone;

public enum ZoneCategory {
	EXCHANGE_AREA_BOUNDARY("Exchange Area Boundary"), CABINET_AREA_BOUNDARY("Cabinet Area Boundary"), DP_AREA_BOUNDARY("AP/DP Area Boundary");
	
	private String name;

	private ZoneCategory(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return name;
	}
	
	public ZoneCategory getParentZoneCategory() {
		switch (this) {
		case CABINET_AREA_BOUNDARY:
			return EXCHANGE_AREA_BOUNDARY;
		case DP_AREA_BOUNDARY:
			return ZoneCategory.CABINET_AREA_BOUNDARY;
	
		default:
			return null;
		}
	}
	
	public static ZoneCategory fromString(String string){
		if (string == null)
			return null;
		if (string.equalsIgnoreCase("Exchange Area Boundary"))
			return EXCHANGE_AREA_BOUNDARY;
		if(string.equalsIgnoreCase("Cabinet Area Boundary"))
		   return CABINET_AREA_BOUNDARY;
		if (string.equalsIgnoreCase("AP/DP Area Boundary"))
			return DP_AREA_BOUNDARY;
		else
			return null;
		
	}
	/*public NODES getNODES() {
		switch (this) {
		case CABINET_AREA_BOUNDARY:
			return NODES.CABINET_ZONE;
		case DP_AREA_BOUNDARY:
			return NODES.DP_ZONE;
		case EXCHANGE_AREA_BOUNDARY:
			return NODES.EXCHANGE_ZONE;
		}
		return null;
	}

	public static ZoneCategory getZoneCategory(AreaBoundaryTypes boundaryType) {
		if(AreaBoundaryTypes.COPPER_CABINET.equals(boundaryType) || AreaBoundaryTypes.FIBER_CABINET.equals(boundaryType))
			return ZoneCategory.CABINET_AREA_BOUNDARY;
		if(AreaBoundaryTypes.DP.equals(boundaryType) || AreaBoundaryTypes.AP.equals(boundaryType))
			return ZoneCategory.DP_AREA_BOUNDARY;
		if(AreaBoundaryTypes.EXCHANGE.equals(boundaryType))
			return ZoneCategory.EXCHANGE_AREA_BOUNDARY;
		else
			return null;
	}*/

}
