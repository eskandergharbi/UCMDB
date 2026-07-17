package com.nettom.ace.ucmdb.domain.model.mpls;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MTATypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.OntTypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.RouterTypeCategory;
import com.nettom.ace.ucmdb.domain.model.utils.Pair;

public enum AccessDeviceType {
	SDH("SDH") ,MSAN("MSAN") ,DXX("DXX") ,ROUTER("ROUTER"),GPON("GPON"),MDU("MDU"),BONT("BONT"); 

	private String value;

	private AccessDeviceType(String value){
		this.value = value;
	}
	
	@Override
	public String toString() {
		return value;
	}
	public Pair<PossibleNodeType,Enum<?>> toPossibleNodeType(){
		switch (this) {
		case SDH :
			return new Pair<PossibleNodeType,Enum<?>>(PossibleNodeType.ADM,null);
		case ROUTER:
			return new Pair<PossibleNodeType,Enum<?>>(PossibleNodeType.Router,RouterTypeCategory.ROUTER );
		case MSAN :
			return new Pair<PossibleNodeType,Enum<?>>(PossibleNodeType.MultiTechnologyAccess,MTATypeCategory.MSAN);
		case GPON :
			return new Pair<PossibleNodeType,Enum<?>>(PossibleNodeType.MultiTechnologyAccess,MTATypeCategory.OLT);
		case DXX :
			return new Pair<PossibleNodeType,Enum<?>>(PossibleNodeType.DXX,null);
		case MDU:
			return new Pair<PossibleNodeType,Enum<?>>(PossibleNodeType.MDU,null);
		case BONT:
			return new Pair<PossibleNodeType,Enum<?>>(PossibleNodeType.ONT,OntTypeCategory.BONT);
		default:
			return null;
		}
	} 
	public static  AccessDeviceType valueOfString(String value){
		if(value==null ||value.isEmpty())
			return null;
		if(SDH.toString().equalsIgnoreCase(value))
			return SDH;

		if(MSAN.toString().equalsIgnoreCase(value))
			return MSAN;

		if(DXX.toString().equalsIgnoreCase(value))
			return DXX;

		if(ROUTER.toString().equalsIgnoreCase(value))
			return ROUTER;

		if(GPON.toString().equalsIgnoreCase(value))
			return GPON;
	
		if(MDU.toString().equalsIgnoreCase(value))
			return MDU;
		
		if(BONT.toString().equalsIgnoreCase(value))
			return BONT;
		
			return null;
	}
}
