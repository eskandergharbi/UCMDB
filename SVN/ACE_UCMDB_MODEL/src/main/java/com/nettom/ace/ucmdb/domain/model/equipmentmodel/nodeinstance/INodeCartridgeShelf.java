package com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCartRidgeShelf;

public interface INodeCartridgeShelf extends IShelfAndCartRidgeShelfCommon {

	NodeCartRidgeShelf getShelfView();
	
	public Integer getIndexOnCartRidge();
	
}

