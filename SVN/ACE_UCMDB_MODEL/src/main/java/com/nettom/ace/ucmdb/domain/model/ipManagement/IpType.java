package com.nettom.ace.ucmdb.domain.model.ipManagement;

public enum IpType {

	Dynamic,Static;
	
	
	public static IpType valueOfString(String value){
		if(value==null)
			return null;
		if(value.equalsIgnoreCase(Dynamic.toString()))
			return Dynamic;
		if(value.equalsIgnoreCase(Static.toString()))
			return Static;
		return null;
	}
}
