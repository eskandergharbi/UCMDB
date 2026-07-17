package com.nettom.ace.ucmdb.ui.gis.transform;

/**
 * An (X, Y, Z) coordinate.
 */
public class GisCoordinate
{
  public static final String CVSID = "@(#) $Id: GisCoordinate.java,v 1.4 2005-05-20 15:49:27 schenery Exp $ INFOSTRING";

  public double x = 0.0;
  public double y = 0.0;
  public double z = 0.0;

  public GisCoordinate()
  {
  }

  public GisCoordinate(GisCoordinate coord)
  {
  	this(coord.x, coord.y, coord.z);
  }

  public GisCoordinate(double x, double y)
  {
    this(x, y, 0);
  }

  public GisCoordinate(double x, double y, double z)
  {
    this.x = x;
    this.y = y;
    this.z = z;
  }
  
  public String toString()
  {
  	return("(" + x + ", " + y + ", " + z + ")");
  }
}
