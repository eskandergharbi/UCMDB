package com.nettom.ace.ucmdb.domain.model.common;


public enum NeInterfaceType {
	logical,physical,subInterface,management1,management2,unknown;

	public static  NeInterfaceType valueOfString(String value){
		if(value==null ||value.isEmpty())
			return null;
		if(logical.toString().equalsIgnoreCase(value))
			return logical;

		if(physical.toString().equalsIgnoreCase(value))
			return physical;

		if(subInterface.toString().equalsIgnoreCase(value))
			return subInterface;

		if(management1.toString().equalsIgnoreCase(value))
			return management1;

		if(management2.toString().equalsIgnoreCase(value))
			return management2;

		if(unknown.toString().equalsIgnoreCase(value))
			return unknown;

		return null;
	}
}
