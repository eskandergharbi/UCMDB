package com.nettom.ace.ucmdb.utils;

import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;

public class ManufacturerNamingUtils {
	
public static String getPreferenceTag(String manufacturer) {
		
		if(manufacturer == ManufacturerValue.Huawei.toString())
			return "Preference";
		else if(manufacturer == ManufacturerValue.Cisco.toString())
			return "Distance";
		else
			return "Pref/Dist ";
	}
	
	public static String getVrfLabel(String manufacturer) {
		
		if(manufacturer == ManufacturerValue.Huawei.toString())
			return "VPN-Instance";
		else if( manufacturer == ManufacturerValue.Cisco.toString())
			return "VRF";
		else
			return "VPN";
	}
	
	public static WoConfCategory getRouteMapLabel(ManufacturerValue manufacturer){
		if(manufacturer == ManufacturerValue.Huawei)
			return WoConfCategory.routePolicy;
		else
			return WoConfCategory.routeMap;
	}
	
	public static String getStandardAccessListLabel(ManufacturerValue manufacturer){
		if( ManufacturerValue.Huawei == manufacturer)
			return "Basic";
		else
			return "Standard";
	}
	
	public static WoConfCategory getStandardAccessListFullLabel(ManufacturerValue manufacturer){
		if( ManufacturerValue.Huawei == manufacturer)
			return WoConfCategory.basicAccessList;
		else
			return WoConfCategory.standardAccessList;
	}
	
	public static String getExtendedAccessListLabel(ManufacturerValue manufacturer){
		if( ManufacturerValue.Huawei == manufacturer)
			return "Advanced";
		else
			return "Extended";
	}
	
	public static WoConfCategory getExtendedAccessLisFullLabel(ManufacturerValue manufacturer){
		if( ManufacturerValue.Huawei == manufacturer)
			return WoConfCategory.advancedAccessList;
		else
			return WoConfCategory.extendedAccessList;
	}
	

}
