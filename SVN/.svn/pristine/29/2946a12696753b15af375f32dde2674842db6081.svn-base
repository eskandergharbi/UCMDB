package com.nettom.ace.ucmdb.domain.model.networkservice.enums;

public enum NetworkServiceTechnology {

	IP("IP"),SDH("SDH"),SDH_HP("SDH HP"),DWDM("DWDM");
	
	private String value;
	
	private NetworkServiceTechnology(String value){
		this.value = value;
	}
	
	public static NetworkServiceTechnology valueOfString(String value){
		if(value==null ||value.isEmpty())
			return null;
		if(IP.toString().equalsIgnoreCase(value))
			return IP;

		if(SDH.toString().equalsIgnoreCase(value))
			return SDH;
		
		if(SDH_HP.toString().equalsIgnoreCase(value))
			return SDH_HP;
		
		if(DWDM.toString().equalsIgnoreCase(value))
			return DWDM;
		
		return null;
		
	}
	@Override
	public String toString() {
		return value;
	}
		
}
