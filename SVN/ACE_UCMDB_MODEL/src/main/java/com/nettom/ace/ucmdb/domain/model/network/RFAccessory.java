package com.nettom.ace.ucmdb.domain.model.network;

import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public interface RFAccessory<T extends Followed > {

	String getID_NPT();

	String getObjectId();

	String getName();

	PossibleNodeType getPossibleNodeType();

	void addAntenna(String antennaId, String cellId);

	boolean containCell(String cellId);
	
	int getCellCount();
	
	boolean includeCellAntenna(String cellId, String antennaId);
	
	boolean removeCellAntennaAndCheckBecomeEmpty(String cellId, String antennaId);

	Site getSite();

	void removeCell(String cellId);
	
	Set<String> getCellIds();
	
	Set<String> getAntennaIds();
	
	String getType();
}

