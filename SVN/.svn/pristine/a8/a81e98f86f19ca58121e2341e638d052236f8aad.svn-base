package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;

public interface CellBeanBase extends IElementWithAdditionalInfo, IElementWithName{


	String getElementName();

	String getElementId();

	//Collection<CsServiceForCell> getCsServices();

	//Collection<PsServiceForCell> getPsServices();

	//Float getNbErlangAverageAmr();

	//Float getNbErlangAverageNonAmr();

	//Float getNbErlangAverage();

	//Float getTrafficKbpsAverage();

	//Collection<InventoryNeighbor> getCellNeighbors();

	//void setCellNeighbors(Collection<InventoryNeighbor> cellNeighbors);

	//TreeMap<String, LightNptObject> getNeighborCell2Gs();

	//void setNeighborCell2Gs(TreeMap<String, LightNptObject> cell2Gs);

	//void addCell2GNeighbor(GsmCell cell);

	//TreeMap<String, LightNptObject> getNeighborCell4Gs();

	// setNeighborCell4Gs(TreeMap<String, LightNptObject> cell4Gs);

	//void addCell3GNeighbor(ThreeGCell cell);

	//void addCell4GNeighbor(LteCell cell);

	String getObjectId();

	void setObjectId(String objectId);

	CellTechnology getCellTechnology();

	void setCellTechnology(CellTechnology _cellTechnology);

	String getName();

	void setName(String name);

	//TreeMap<String, LightNptObject> getNeighborCell3Gs();

	//void setNeighborCell3Gs(TreeMap<String, LightNptObject> cell3Gs);

	Long getMaxNb2GCells();

	void setMaxNb2GCells(Long maxNb2GCells);

	Long getMaxNb3GCells();

	void setMaxNb3GCells(Long maxNb3GCells);

	Long getMaxNb4GCells();

	void setMaxNb4GCells(Long maxNb4GCells);

	Float getMaxNeighborDist2G();

	void setMaxNeighborDist2G(Float maxNeighborDist2G);

	Float getMaxNeighborDist3G();

	void setMaxNeighborDist3G(Float maxNeighborDist3G);

	Float getMaxNeighborDist4G();

	void setMaxNeighborDist4G(Float maxNeighborDist4G);

	//Set<String> getCellNeighborIds();

	//void setCellNeighborIds(Set<String> cellNeighborIds);

	//Map<String, RadioAntenna> getConnectedAntennas();

	//void setConnectedAntennas(Map<String, RadioAntenna> connectedAntennas);

	HashMap<String, Set<String>> getNeConnections();

	void setNeConnections(HashMap<String, Set<String>> neConnections);

	//Map<String, LinkedHashMap<String, RFAccessory<?>>> getConnectedAccessories();

	//void setConnectedAccessories(Map<String, LinkedHashMap<String, RFAccessory<?>>> connectedAccessories);

	String getReportedCGI();

	String getElementNodeId();

	void setElementNodeId(String elementNodeId);

	String getNetStatus();

	void setNetStatus(String netStatus);

	LocalDateTime getProvisionedDate();

	void setProvisionedDate(LocalDateTime provisionedDate);

	String getSubNetStatus();

	void setSubNetStatus(String subNetStatus);	

	String getMcc();

	String getMnc();

	Double getLongitude();

	Double getLatitude();

	String getManufacturer();
	
	Object cloneCell();

}