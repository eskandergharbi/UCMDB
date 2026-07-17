package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;

public enum CustomerServiceNeRelationStatus {
	allocated,reserved;

	@Override
	public String toString() {
		switch (this){
		case allocated:
			return "Allocated";
		case reserved:
			return "Reserved";
		default:
			return "";
		}
	}
	
	public static CustomerServiceNeRelationStatus valueOfString(String value){
		if(value==null || value.isEmpty())
			return null;
		if(allocated.toString().equalsIgnoreCase(value))
			return allocated;
		if(reserved.toString().equalsIgnoreCase(value))
			return reserved;
		return null;
	}
	
	public  String getPairStatus()
	{

		switch (this){
		case allocated:
			return OspConnection.WORKING;
		case reserved:
			return OspConnection.RESERVED;
		default:
			return "";
		}
	
	}
	
}
