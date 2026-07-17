package com.nettom.ace.ucmdb.domain.model.ipManagement;


public enum SubnetStatus {
	Free,Used,Temporary,Reserved;
	
	public static SubnetStatus valueOfString(String value){
		if(value==null)
			return null;
		if(value.equalsIgnoreCase(Free.toString()))
			return Free;
		if(value.equalsIgnoreCase(Used.toString()))
			return Used;
		if(value.equalsIgnoreCase(Temporary.toString()))
			return Temporary;
		if(value.equalsIgnoreCase(Reserved.toString()))
			return Reserved;
		return null;
	}
}
