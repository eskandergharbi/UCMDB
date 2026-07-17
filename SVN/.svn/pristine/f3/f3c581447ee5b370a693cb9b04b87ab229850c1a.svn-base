package com.nettom.ace.ucmdb.domain.model.common.subscriber;


public enum OperationalStatus {
	
	Under_Installation("Under Installation"),Active("Active"),Discontinue("Discontinue"), PEND("Pending");
	
	private String value;
	
	private OperationalStatus(String value) {
		this.value = value;
	}
	
	public String toString() {
		return value;
	}
	
	public static OperationalStatus getDefaultOperationalStatus() {
		return Under_Installation;
	}
	
	public static OperationalStatus valueOfString(String value){
		if(value==null ||value.isEmpty())
			return null;
		if(Under_Installation.toString().equalsIgnoreCase(value))
			return Under_Installation;

		if(Active.toString().equalsIgnoreCase(value))
			return Active;
		
		if(Discontinue.toString().equalsIgnoreCase(value))
			return Discontinue;
		
		if(PEND.toString().equalsIgnoreCase(value))
			return PEND;
		
		return null;
		
	}
}
