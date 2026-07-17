package com.nettom.ace.ucmdb.domain.model.common.sla;

public enum SlaCategory {
	Bronze,Silver,Gold,BM_BC;

	public static  SlaCategory valueOfString(String value){
		if(value==null ||value.isEmpty())
			return null;
		if(Bronze.toString().equalsIgnoreCase(value))
			return Bronze;

		if(Silver.toString().equalsIgnoreCase(value))
			return Silver;

		if(Gold.toString().equalsIgnoreCase(value))
			return Gold;

		if(BM_BC.toString().equalsIgnoreCase(value))
			return BM_BC;
		return null;

	}
}
