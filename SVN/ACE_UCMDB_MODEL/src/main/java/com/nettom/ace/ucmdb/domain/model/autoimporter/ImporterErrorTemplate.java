package com.nettom.ace.ucmdb.domain.model.autoimporter;

import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;

public class ImporterErrorTemplate {
	
	public static String getMissingSiteMessage(String site, String ne, NeTypes type) {
		if(site == null)
			site = "";
		if(ne == null)
			ne = "";
		return "Missing site : [ " + site + " ] for NE : [ " + ne + " ] of type [ " + type + " ].";
	}
	
	public static String getMissingTypeMessage(String ne, String type, NeTypes neType) {
		if(type == null)
			type = "";
		if(ne == null)
			ne = "";
		return "Missing type : [ " + type + " ] for NE [ " + ne + " ] of type [ " + neType + " ].";
	}
	
	public static String getIpAlreadyUsedeMessage(String neNodeType, String neName, String interfaceName, String ipAddress, String conflectingNeNodeType, String conflectingNeName,
	        String conflectingInterfaceName) {
		//		if(type == null)
		//			type = "";
		//		if(ne == null)
		//			ne = "";
		return "IP already in used : [ " + ipAddress + " ] for NE [ " + neName + " ] of type [ " + neNodeType + " ] on Interface [ " + interfaceName + "] by Conflict NE [ " + conflectingNeName
		        + " ] of Conflict type [ " + conflectingNeNodeType + " ] on Conflict Interface [ " + conflectingInterfaceName + " ]";
	}
}
