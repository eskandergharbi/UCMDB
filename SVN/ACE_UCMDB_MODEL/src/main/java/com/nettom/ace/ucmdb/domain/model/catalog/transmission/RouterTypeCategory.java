package com.nettom.ace.ucmdb.domain.model.catalog.transmission;


public enum RouterTypeCategory {


	ROUTER("Router"), FIREWALL("Firewall"), NAS("NAS"), LOAD_BALANCER("Load Balancer"), BRAS_BNG("BRAS/BNG") ,PS_SWITCH("PS Switch"), IMS("IMS"),BLADE_SERVER("Blad Server") ;

	private String stringValue;
	
	private RouterTypeCategory(String stringValue){
		this.stringValue = stringValue;
	}
	
	public static RouterTypeCategory fromString(String stringValue) {
		if(stringValue == null)
			return null;
		if(ROUTER.toString().equalsIgnoreCase(stringValue))
			return ROUTER;
		if(FIREWALL.toString().equalsIgnoreCase(stringValue))
			return FIREWALL;
		if(NAS.toString().equalsIgnoreCase(stringValue))
			return NAS;
		if(LOAD_BALANCER.toString().equalsIgnoreCase(stringValue))
			return LOAD_BALANCER;		
		if(BRAS_BNG.toString().equalsIgnoreCase(stringValue))
			return BRAS_BNG;
		if(PS_SWITCH.toString().equalsIgnoreCase(stringValue))
			return PS_SWITCH;
		if(IMS.toString().equalsIgnoreCase(stringValue))
			return IMS;
		
			if(BLADE_SERVER.toString().equalsIgnoreCase(stringValue))
				return BLADE_SERVER;
			else
			
			return null;
	}
	
	@Override
	public String toString() {
		return stringValue;
	}
}
