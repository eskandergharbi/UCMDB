package com.nettom.ace.ucmdb.domain.model;


public enum ActivationStatus {
	ACTIVE,INACTIVE;
	
	public String toString() {
		
		switch (this)
		{
			case ACTIVE:
				return "ACTIVE";
			case INACTIVE:
				return "INACTIVE";				
			default:
				return "INACTIVE";
		}
	}
	
	public static ActivationStatus valueOfString(String value){
		if(value==null || value.isEmpty())
			return null;
		if(ACTIVE.toString().equalsIgnoreCase(value))
			return ACTIVE;
		if(INACTIVE.toString().equalsIgnoreCase(value))
			return INACTIVE;
		return null;
	}
}
