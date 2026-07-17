package com.nettom.ace.ucmdb.domain.model.network.mpls;

public enum ConnectivityType {
	SDH, SHDSL, HDSL, DXX, CX, GPON;
	public static  ConnectivityType valueOfString(String value){
		if(value==null ||value.isEmpty())
			return null;
		if(SDH.toString().equalsIgnoreCase(value))
			return SDH;

		if(SHDSL.toString().equalsIgnoreCase(value))
			return SHDSL;

		if(HDSL.toString().equalsIgnoreCase(value))
			return HDSL;

		if(DXX.toString().equalsIgnoreCase(value))
			return DXX;

		if(CX.toString().equalsIgnoreCase(value))
			return CX;

		if(GPON.toString().equalsIgnoreCase(value))
			return GPON;
		return null;
	}
}
