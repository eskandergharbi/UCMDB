package com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;

public interface INodeCartridge extends INodeShelfCommon {

	public List<Integer> getAvailableUnit() ;

	public String getCartRidgeType();
	
	public <T extends INodeCartridgeShelf> Map<String, T> getCartRidgeShelfBeanMap();

	public int getCabinetIndex();

	public NodeShelf getShelfView();

	public String getKey();
}
