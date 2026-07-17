package com.nettom.ace.ucmdb.domain.model.dwdm;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author ochaaban
 *
 */

public interface PhysicalLink {
   
	//public abstract String getTypeName();
	
	public abstract String getName();
	
	public abstract String getId();
	
	public abstract String getSite1Id();
	
	public abstract String getSite2Id();
	
	public abstract  PossibleNodeType getNodeType();  
}
