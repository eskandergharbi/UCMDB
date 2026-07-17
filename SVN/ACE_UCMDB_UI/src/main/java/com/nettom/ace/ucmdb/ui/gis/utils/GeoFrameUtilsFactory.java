package com.nettom.ace.ucmdb.ui.gis.utils;
/**
 * Methods to access classes providing utility GIS functions in Geokit.
 */
public class GeoFrameUtilsFactory implements GisUtilsFactory
{
	public static final String CVSID = "@(#) $Id: GeoFrameUtilsFactory.java,v 1.3 2005-03-02 15:50:25 schenery Exp $ INFOSTRING";

	private static GeoFrameUtilsFactory s_pInstance = new GeoFrameUtilsFactory();
	public static GeoFrameUtilsFactory instance() 
	{
		return s_pInstance;
	}

	public GisCoordinateTransformation getCoordinateTransformation()
	{
		return new GeoFrameCoordinateTransformation();
	}
	

}
