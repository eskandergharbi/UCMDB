package com.nettom.ace.ucmdb.domain.utils;

import java.util.HashMap;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;

public final class VersionUtil {

	
	
	public static Map<String, SubInterface> toSubInterfaceMap(Iterable<SubInterface> subInterfaces){
		Map<String, SubInterface> result = new HashMap<>();
		for(SubInterface si: subInterfaces){
			result.put(si.getId(), si);
		}
		return result;
	}
	
	public static void toLinkedMap(Iterable<OspConnection> ospConnectionList,Map<String, OspConnection> result){
		for(OspConnection c: ospConnectionList){
			result.put(c.getId(), c);
		}
	}
}