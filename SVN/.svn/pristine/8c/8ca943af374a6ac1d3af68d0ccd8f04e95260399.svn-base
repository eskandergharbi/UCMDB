package com.nettom.ace.ucmdb.ui.gis.utils;

import java.util.List;

import com.nettom.ace.ucmdb.ui.gis.transform.GisCoordinate;


/**
 * A coordinate transformation.  Provides methods to set up a transformation
 * between two coordinate systems and methods to transform (X, Y) coordinates
 * between these two coordinates systems.
 */
public abstract class GisCoordinateTransformation {

  public static final String CVSID = "@(#) $Id: GisCoordinateTransformation.java,v 1.6 2004-12-20 14:30:58 schenery Exp $ INFOSTRING";

  abstract public void setCoordSys(String source, String dest) throws Exception;

  /**
   * Set transformation between two coordinate systems.
   * @param source source coordinate system.
   * @param dest destination coordinate system.
   * @throws Exception
   */
  abstract public void setCoordSys(GisCoordinateSystem source, GisCoordinateSystem dest) throws Exception;
  
  abstract public double[] transform(double[] coordinates);
  
  abstract public GisCoordinate transform(GisCoordinate coordinate);
  
  abstract public GisCoordinate[] transform(GisCoordinate[] coordinates);
  
  abstract public GisCoordinate[] transform(double xCoords[], double yCoords[]);

  abstract public List transform(List arrDOList,
											  int XColumn,
											  int YColumn,
											  int roundScale);

  /**
   * Get list of all named projections provided by GIS.
   * @return list of names.
   */
  abstract public String [] getCoordSysNames();
  
  /**
   * Get the coordinate system definition from a name.
   * @param name name of projection to lookup.
   * @return coordinate system definition, or null if coordinate system unknown.
   */
  abstract public GisCoordinateSystem getCoordinateSystem(String name);
}
