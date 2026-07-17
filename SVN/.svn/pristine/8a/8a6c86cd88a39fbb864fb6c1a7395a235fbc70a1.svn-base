package com.nettom.ace.ucmdb.ui.utils;

import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;

public class ImtUtils {
	static final double Distance_Node_Site = 0.00005;
	
	
	
	public static DMS convertToDMS(double coordinate) {
		
		int hour = (int) (coordinate);
		int min = (int) ((coordinate - hour) * 60);
		double sec = (((coordinate - hour) * 60 - min) * 60) ;
		
		double secNum = 0;
		
		try
		{
			secNum = Double.valueOf(sec);
			secNum=(Math.round(secNum * 1000000)) / (double) 1000000;
		}
		catch(Exception e)
		{
		}
		DMS dms = new DMS(hour, min, secNum);
		return dms;
	}
	public static String[] getAllCoordinateSysNames() {
		String[] coordStrings = new String[GKCoordSysWarehouse.getProjectedCoordinateSystems().length + GKCoordSysWarehouse.getGeographicCoordinateSystems().length];
		for (int i = 0; i < GKCoordSysWarehouse.getProjectedCoordinateSystems().length; i++)
		{
			coordStrings[i] = GKCoordSysWarehouse.getProjectedCoordinateSystems()[i].getName();
		}
		for (int i = GKCoordSysWarehouse.getProjectedCoordinateSystems().length; i < GKCoordSysWarehouse.getProjectedCoordinateSystems().length
		        + GKCoordSysWarehouse.getGeographicCoordinateSystems().length; i++)
		{
			coordStrings[i] = GKCoordSysWarehouse.getGeographicCoordinateSystems()[i - GKCoordSysWarehouse.getProjectedCoordinateSystems().length].getName();
		}
		java.util.Arrays.sort(coordStrings, String.CASE_INSENSITIVE_ORDER);
		return coordStrings;
	}
	
}
