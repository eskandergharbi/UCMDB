package com.nettom.ace.ucmdb.domain.model.ipManagement;


public enum ServiceCategory {
	ADSL,ILL, Static_ADSL,MPLS,Mobile,IGW_SetUp,IGW_Connectivity,CDN,POP;
	
	public String toString() {
		switch (this)
		{
			case ADSL:
				return "ADSL";
			case ILL:
				return "ILL";
			case Static_ADSL:
				return "Static ADSL";
			case MPLS:
				return "MPLS";
			case Mobile: 
				return "Mobile";
			case IGW_SetUp:
				return "IGW SetUp";
			case IGW_Connectivity:
				return "IGW Connectivity";
			case CDN:
				return "CDN";
			case POP:
				return "International POP InterConnect";
		default:
			break;
		}
		return "NONE";
	}
	public static ServiceCategory valueOfString(String value){
		if(value==null)
			return null;
		if(value.equalsIgnoreCase(ADSL.toString()))
			return ADSL;
		if(value.equalsIgnoreCase(ILL.toString()))
			return ILL;
		if(value.equalsIgnoreCase(Static_ADSL.toString()))
			return Static_ADSL;
		if(value.equalsIgnoreCase(MPLS.toString()))
			return MPLS;
		if(value.equalsIgnoreCase(Mobile.toString()))
			return Mobile;
		if(value.equalsIgnoreCase(IGW_SetUp.toString()))
			return IGW_SetUp;
		if(value.equalsIgnoreCase(IGW_Connectivity.toString()))
			return IGW_Connectivity;
		if(value.equalsIgnoreCase(CDN.toString()))
			return CDN;
		if(value.equalsIgnoreCase(POP.toString()))
			return POP;
		
		
		return null;
	}
	
}
