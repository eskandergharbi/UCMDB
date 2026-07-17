package com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.Manufacturer;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ProcessingBoardMappingSet;

public interface INodeType extends  Serializable,Comparable<Object>, IElementWithAdditionalInfo {

	String getModel();
	
	String getId();

	String getName();

	void setName(String name);

	Manufacturer getManufacturer();
	
	ManufacturerValue getManufacturerValue();
	
	void setManufacturer(Manufacturer manufacturer);
	
	String getManufacturerName();

	BoardType getDefaultBoardType();

	void setDefaultBoardType(BoardType defaultBoardType);

	String getReleaseNb();

	void setRelaseNb(String releaseNb);

	boolean getMplsSupport();

	default Enum<?> getTypeCategory() {return null;}
	
	default String getPartNumber(){return null;}
	
	void setProcessingBoardsMapping(ProcessingBoardMappingSet processingBoardsMapping);
	
	ProcessingBoardMappingSet getProcessingBoardsMapping();

}