package com.nettom.ace.ucmdb.ui.gis.utils;

import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;


/**
 * A coordinate system, as used in Geokit.
 */
public class GeoFrameCoordinateSystem extends GisCoordinateSystem
{
	public static final String CVSID = "@(#) $Id: GeoFrameCoordinateSystem.java,v 1.2 2004-12-15 15:11:42 schenery Exp $ INFOSTRING";

	private GKICoordinateSystem mCoordinateSystem;
	
	public GeoFrameCoordinateSystem(GKICoordinateSystem coordinateSystem)
	{
		mCoordinateSystem = coordinateSystem;
	}
	
	public GKICoordinateSystem getCoordinateSystem()
	{
		return(mCoordinateSystem);
	}
	
	public String toString()
	{
		return(mCoordinateSystem.toString());
	}
	
	public boolean equals(Object o)
	{
		return(mCoordinateSystem.equals(o));
	}
}
