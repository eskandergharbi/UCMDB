package com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance;

import java.util.Collection;

public interface IShelfAndCartRidgeShelfCommon extends INodeShelfCommon{
	public String getShelfType();

	public String getID_NPT();
	
	public String getKey();

	public <T extends INodeBoard> Collection<T> getBoardBeanList();
	
	public Integer getIndexOnCartRidge();
}
