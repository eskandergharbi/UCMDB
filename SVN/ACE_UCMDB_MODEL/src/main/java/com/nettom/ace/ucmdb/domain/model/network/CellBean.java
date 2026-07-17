package com.nettom.ace.ucmdb.domain.model.network;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;

public interface CellBean<T extends Followed> extends NptObject<T>, CellBeanBase, NodeCapacityProvider{

	String getVersionId();
 	String getNodeSite();
	String getTelecomNodeBean();
	String getSiteID();
	String getOperatorName();
	
 

}