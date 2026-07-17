package com.nettom.ace.ucmdb.domain.model;


public enum NeIdType {
	NAME,OBJECT_ID,ALIAS_NAME;
	
	public static NeIdType valueOfString(String neIdType){
		if(neIdType==null || neIdType.isEmpty())
			return null;
		if(neIdType.equalsIgnoreCase(NAME.toString()))
			return NAME;
		if(neIdType.equalsIgnoreCase(OBJECT_ID.toString()))
			return OBJECT_ID;
		if(neIdType.equalsIgnoreCase(ALIAS_NAME.toString()))
			return ALIAS_NAME;
	
		return null;
	}
	
	
	public static NeIdType fromStringForImpactAnalysis(String neIdType){
		if(neIdType==null || neIdType.isEmpty())
			return OBJECT_ID;
		if(neIdType.equalsIgnoreCase(NAME.toString()))
			return NAME;
		if(neIdType.equalsIgnoreCase(OBJECT_ID.toString()))
			return OBJECT_ID;
		return OBJECT_ID;
	}

}
