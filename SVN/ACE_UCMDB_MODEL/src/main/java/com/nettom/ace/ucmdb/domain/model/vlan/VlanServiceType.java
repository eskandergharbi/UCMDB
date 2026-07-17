package com.nettom.ace.ucmdb.domain.model.vlan;

import java.util.HashMap;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.utils.Pair;

/**
 * 
 * @author nsamman
 *
 */
public enum VlanServiceType {
	
	MPLS("MPLS"),LOCAL_CONN("LOCAL CONN"),P2P("P2P"),ILL("ILL");

	
	public static final String SERVICE_TYPE_SEPERATOR=";";
	public static final String SERVICE_TYPE_RANGE_SEPERATOR=":";
	public static final String RANGE_VALUE_SEPERATOR=",";
	
	private String value;
	
	private VlanServiceType(String value) {
		this.value = value;
	}
	
	public static VlanServiceType valueOfString(String value){
		if(value==null || value.isEmpty())
			return null;
		if(MPLS.toString().equalsIgnoreCase(value))
			return MPLS;
		if(LOCAL_CONN.toString().equalsIgnoreCase(value))
			return LOCAL_CONN;
		if(P2P.toString().equalsIgnoreCase(value))
			return P2P;
		if(ILL.toString().equalsIgnoreCase(value))
			return ILL;
		return null;
	}
	
	@Override
	public String toString() {
		return value;
	}
	
	public static Map<VlanServiceType,Pair<Integer, Integer>> getVlanServiceTypesRanges(String formattedValue){
		Map<VlanServiceType,Pair<Integer, Integer>> res = new HashMap<>();
		if(formattedValue!=null && formattedValue.contains(SERVICE_TYPE_SEPERATOR)){
			String[] serviceTypeRanges=formattedValue.split(SERVICE_TYPE_SEPERATOR);
			
			String serviceType="";
			String startValue="";
			String endValue="";
			
			for (String serviceTypeRange : serviceTypeRanges) {
				if(serviceTypeRange.contains(SERVICE_TYPE_RANGE_SEPERATOR) &&  
						serviceTypeRange.contains(RANGE_VALUE_SEPERATOR)){
					serviceType=serviceTypeRange.substring(0,serviceTypeRange.indexOf(SERVICE_TYPE_RANGE_SEPERATOR));
					startValue=serviceTypeRange.substring(serviceTypeRange.indexOf(SERVICE_TYPE_RANGE_SEPERATOR)+1,serviceTypeRange.indexOf(RANGE_VALUE_SEPERATOR));
					endValue=serviceTypeRange.substring(serviceTypeRange.indexOf(RANGE_VALUE_SEPERATOR)+1,serviceTypeRange.length());
					res.put(VlanServiceType.valueOf(serviceType), new Pair<>(NptUtils.parseInt(startValue), NptUtils.parseInt(endValue)));
				}
			}
		}
		return res;
	}
	
	public static void validateVlanServiceTypeRange(Map<VlanServiceType,Pair<Integer, Integer>> serviceTypesRanges,VlanServiceType serviceType,Integer value)throws UcmdbException{
		if(serviceTypesRanges!=null && serviceType!=null && value!=null && serviceTypesRanges.containsKey(serviceType)){
			Integer startValue=serviceTypesRanges.get(serviceType).fst;
			Integer endValue=serviceTypesRanges.get(serviceType).snd;
			if(startValue!=null && endValue!=null && value>=startValue && value<=endValue){
				return ;
			}else{
				throw new UcmdbException("Value should be between"+startValue+" and "+endValue);
			}
		}
		throw new UcmdbException("Missing configuration in NepGeneralPreferences");
	}
	
}
