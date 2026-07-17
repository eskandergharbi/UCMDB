package com.nettom.ace.ucmdb.domain.model.catalog.transmission;


public enum OntTypeCategory {
	SBU, CBU, SFU, MDU, BONT, ONT;
	public String toString() {
		switch (this)
		{
			case SBU:
				return "SBU";
			case CBU:
				return "CBU";
			case SFU:
				return "SFU";
			case MDU:
				return "MDU";
			case BONT:
				return "BONT";
			case ONT:
				return "ONT";
			default:
				break;
		}
		return "";
	}
	
	public static OntTypeCategory fromString(String value) {
		if(value != null)
		{
			if(value.equalsIgnoreCase(SBU.toString()))
				return SBU;
			else if(value.equalsIgnoreCase(CBU.toString()))
				return CBU;
			else if(value.equalsIgnoreCase(MDU.toString()))
				return MDU;
			else if(value.equalsIgnoreCase(SFU.toString()))
				return SFU;
			else if(value.equalsIgnoreCase(BONT.toString()))
				return BONT;
			else if(value.equalsIgnoreCase(ONT.toString()))
				return ONT;
		}
		return null;
	}
}
