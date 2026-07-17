package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import java.util.ArrayList;
import java.util.List;

public enum ServiceType {
	FiberCombo,CopperCombo,Voice,Data,IPTV,Data_IPTV,iLL,LL,MPLS,P2P;
	
	public static ServiceType valueOfString(String value){
		if(value==null || value.isEmpty())
			return null;
		if(Voice.toString().equalsIgnoreCase(value))
			return Voice;
		if(Data.toString().equalsIgnoreCase(value))
			return Data;
		if(IPTV.toString().equalsIgnoreCase(value))
			return IPTV;
		if(FiberCombo.toString().equalsIgnoreCase(value))
			return FiberCombo;
		if(iLL.toString().equalsIgnoreCase(value))
			return iLL;
		if(LL.toString().equalsIgnoreCase(value))
			return LL;
		if(MPLS.toString().equalsIgnoreCase(value))
			return MPLS;
		if(P2P.toString().equals(value))
			return P2P;
		if(CopperCombo.toString().equals(value))
			return CopperCombo;
		if(Data_IPTV.toString().equals(value))
			return Data_IPTV;
		return valueOf(value);
	}
	public static List<ServiceType> getserviceTypes(){
		List<ServiceType> list = new ArrayList<ServiceType>();
		list.add(ServiceType.Voice);
		list.add(ServiceType.Data);
		list.add(ServiceType.IPTV);
		list.add(ServiceType.iLL);
		list.add(ServiceType.LL);
		list.add(ServiceType.MPLS);
		list.add(ServiceType.P2P);
		return list;
		
	}

	public boolean isMPLS() {
		return this == MPLS || this == LL || this == iLL || this == P2P;
	}
	
}