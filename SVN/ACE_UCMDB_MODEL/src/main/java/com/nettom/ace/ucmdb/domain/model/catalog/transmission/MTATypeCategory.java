package com.nettom.ace.ucmdb.domain.model.catalog.transmission;


public enum MTATypeCategory {
	
	MSAN("MSAN"), 
	OLT("OLT"),
	DSLAM("DSLAM"),
	MTAN("MTAN");
	private String name;

	private MTATypeCategory(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return name;
	}

	public static MTATypeCategory fromString(String string) {
		if (string == null)
			return null;
		if (string.equalsIgnoreCase("MSAN"))
			return MSAN;
		if (string.equalsIgnoreCase("OLT"))
			return 	OLT;
		if (string.equalsIgnoreCase("DSLAM"))
			return 	DSLAM;
		if (string.equalsIgnoreCase("MTAN"))
			return 	MTAN;
		else
			return null;

	}
}
