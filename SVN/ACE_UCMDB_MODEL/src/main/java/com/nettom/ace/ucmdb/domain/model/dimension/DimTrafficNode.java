package com.nettom.ace.ucmdb.domain.model.dimension;

public interface DimTrafficNode extends DimNode {
	
	public abstract String getRoute();
	
	public void addNewMplsNodeRoute();
	
	public void addNewRoute();
	
	public void addToMplsNodeRoute(String nodeID);
	
	public void addToRoute(String l1LinkID);
	
	public String getMplsNodeRoute();
	
	public void setMplsNodeRoute(String mplsNodeRoute);
	
	public void setRoute(String route);
	
	public String getName();
}