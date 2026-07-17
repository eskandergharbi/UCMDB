package com.nettom.ace.ucmdb.ui.gis.utils;

import java.math.BigDecimal;
import java.util.List;

import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;
import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;
import com.bilgi.geokit.kernel.feature.geom.model.GKCoordinate;
import com.bilgi.geokit.kernel.transform.GKCoordinateTransformFactory;
import com.bilgi.geokit.kernel.transform.GKICoordinateTransformFactory;
import com.bilgi.geokit.kernel.transform.GKIMathTransform;
import com.nettom.ace.ucmdb.ui.gis.transform.GisCoordinate;

/**
 * A transformation between two Geokit coordinate systems, using
 * Geokit transformation functions.
 */
public class GeoFrameCoordinateTransformation  extends GisCoordinateTransformation{
  public static final String CVSID = "@(#) $Id: GeoFrameCoordinateTransformation.java,v 1.14 2005-10-13 17:26:29 schneid Exp $ INFOSTRING";

  GKIMathTransform m_trafo = null;
  GKCoordinate m_coord = new GKCoordinate(0, 0);

  public GeoFrameCoordinateTransformation() {};
  
  /**
   * Instanitates the object
   * @param source name of source coordinate system
   * @param dest name of destination coordinate system
   * @throws Exception is thrown if the given coordinate systems are not supported
   */
  public GeoFrameCoordinateTransformation(String source, String dest)
    throws Exception {

    setCoordSys(source, dest);
  }

  public void setCoordSys(String source, String dest) throws Exception {

    GKICoordinateSystem s =
      GKCoordSysWarehouse.getGeographicCoordinateSystem(source);

    if (s == null) {
      s = GKCoordSysWarehouse.getProjectedCoordinateSystem(source);
    }

    if (s == null)
      throw new Exception("Unknown source coordinate system: <" + source + ">");

    GKICoordinateSystem d =
      GKCoordSysWarehouse.getGeographicCoordinateSystem(dest);

    if (d == null) {
      d = GKCoordSysWarehouse.getProjectedCoordinateSystem(dest);
    }
    if (d == null)
      throw new Exception(
        "Unknown destination coordinate system: <" + dest + ">");

    // get transformation
    m_trafo =
      GKCoordinateTransformFactory
        .defaultFactory
        .createFromCoordinateSystems(s, d)
        .getMathTransform();
  }

  public void setCoordSys(GisCoordinateSystem source, GisCoordinateSystem dest) throws Exception {
  	GKICoordinateSystem cs1 = ((GeoFrameCoordinateSystem)source).getCoordinateSystem();
	GKICoordinateSystem cs2 = ((GeoFrameCoordinateSystem)dest).getCoordinateSystem();
	GKICoordinateTransformFactory factory = GKCoordinateTransformFactory.defaultFactory;
	m_trafo = factory.createFromCoordinateSystems(cs1, cs2).getMathTransform();
  }
  
  public double[] transform(double[] coordinates) {
    m_coord.x = coordinates[0];
    m_coord.y = coordinates[1];
    m_coord.z = 0; 
    m_coord = m_trafo.transform(m_coord);
    coordinates[0] = m_coord.x;
    coordinates[1] = m_coord.y;
    return coordinates;
  }
  

  /* (non-Javadoc)
   * @see de.cosiro.gis.utils.GiscoordinateTransformation#getCoordSysNames()
   */
  public String[] getCoordSysNames() {
    
    GKICoordinateSystem [] g = GKCoordSysWarehouse.getProjectedCoordinateSystems();
    String [] proj = new String[g.length];
  
    GKICoordinateSystem [] p = GKCoordSysWarehouse.getGeographicCoordinateSystems();
    String [] geo = new String[p.length];
    
    String [] result = new String[proj.length + geo.length];
      
    for (int i=0; i<proj.length; i++) result[i] = g[i].getName();
    
    for (int i=0; i<geo.length; i++) result[i+proj.length] = p[i].getName();
    
    return result;
  }
  
  public GisCoordinateSystem getCoordinateSystem(String name) {
  	GisCoordinateSystem retval = null;
	GKICoordinateSystem cs = GKCoordSysWarehouse.getGeographicCoordinateSystem(name);
	if (cs == null)
	  cs = GKCoordSysWarehouse.getProjectedCoordinateSystem(name);
	if (cs != null)
	  retval = new GeoFrameCoordinateSystem(cs);
	return(retval);
  }
  
  public static void main(String [] args) {
    
    GeoFrameCoordinateTransformation f = new GeoFrameCoordinateTransformation();
    
    String [] names = f.getCoordSysNames();
    
    for (int i=0; i<names.length; i++) System.out.println(names[i]);
    try {
    
    f.setCoordSys("geo_wgs84", "GK3_bessel");
    double a = 11;
    double b = 49;
    double [] c = new double []{a, b};
    //double d = - Double.MAX_VALUE;
    
    f.transform(c);
    a = c[0];
    b = c[1];
    
    System.out.println();
    for (int i=0; i<c.length; i++) System.out.print(c[i] + " ");
    System.out.println();  
    
    f.setCoordSys("GK3_bessel", "geo_wgs84");
    
    f.transform(c);  
    
    System.out.println();
    for (int i=0; i<c.length; i++) System.out.print(c[i] + " ");
    System.out.println(); 
    
    c[0] = 11;
    c[1] = 49;
    GisCoordinateSystem cs1 = f.getCoordinateSystem("geo_wgs84");
	GisCoordinateSystem cs2 = f.getCoordinateSystem("GK3_bessel");
	f.setCoordSys(cs1, cs2);
	f.transform(c); 
	
	System.out.println();
	for (int i=0; i<c.length; i++) System.out.print(c[i] + " ");
	System.out.println(); 
	  
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

	public GisCoordinate transform(GisCoordinate coordinate) {
		m_coord.x = coordinate.x;
		m_coord.y = coordinate.y;
		m_coord.z = 0;
		m_coord = m_trafo.transform(m_coord);
		coordinate.x = m_coord.x;
		coordinate.y = m_coord.y;
		return coordinate;
	}
	
	public GisCoordinate[] transform(GisCoordinate[] coordinates) {
		GKCoordinate[] gkcoords = new GKCoordinate[coordinates.length];
		for ( int i = 0; i < coordinates.length; i++ ) {
			gkcoords[i] = new GKCoordinate(coordinates[i].x,
											coordinates[i].y,
											coordinates[i].z);
		}
		return transform(gkcoords);
	}

	public GisCoordinate[] transform(double[] xCoords, double[] yCoords) {
		GKCoordinate[] gkcoords = new GKCoordinate[xCoords.length];
		for ( int i = 0; i < xCoords.length; i++ ) {
			gkcoords[i] = new GKCoordinate(xCoords[i], yCoords[i]);
		}
		return transform(gkcoords);
	}

	public List transform(List arrDOList, int XColumn, int YColumn, int roundScale) {
		for ( int i = 0; i < arrDOList.size(); i++ ) {
			List pRecord = (List) arrDOList.get(i);
			Object xcoor = pRecord.get(XColumn);
			Object ycoor = pRecord.get(YColumn);
			m_coord.x = -1;
			m_coord.y = -1;
			try {
				if ( xcoor instanceof String ) {
					m_coord.x = new Double((String)xcoor).doubleValue();
				}
				if ( ycoor instanceof String ) {
					m_coord.y = new Double((String)ycoor).doubleValue();
				}
				if ( xcoor instanceof BigDecimal ) {
					m_coord.x = ((BigDecimal)xcoor).doubleValue();
				}
				if ( ycoor instanceof BigDecimal ) {
					m_coord.y = ((BigDecimal)ycoor).doubleValue();
				}
				if ( xcoor instanceof Double ) {
					m_coord.x = ((Double)xcoor).doubleValue();
				}
				if ( ycoor instanceof Double ) {
					m_coord.y = ((Double)ycoor).doubleValue();
				}
			} catch (Exception e) {
				System.err.println("Error in Coordinate Transformation");
			}
			if ( m_coord.x != -1 && m_coord.y != -1 ) {
	//			m_coord.x = ((BigDecimal) pRecord.get(XColumn)).doubleValue();
	//			m_coord.y = ((BigDecimal) pRecord.get(YColumn)).doubleValue();

				m_coord = m_trafo.transform(m_coord);

				BigDecimal trX =  new BigDecimal(m_coord.x);
				BigDecimal trY =  new BigDecimal(m_coord.y);
				if (roundScale>-1){
				pRecord.set(XColumn, trX.setScale(roundScale, BigDecimal.ROUND_HALF_EVEN));
				pRecord.set(YColumn, trY.setScale(roundScale, BigDecimal.ROUND_HALF_EVEN));
				}else{
					pRecord.set(XColumn,trX);
					pRecord.set(YColumn,trY);	
				}
			}
		}

		return arrDOList;
	}

	private GisCoordinate[] transform(GKCoordinate[] gkcoords){
		GKCoordinate[] gktransformedcoords = new GKCoordinate[gkcoords.length];
		gktransformedcoords = m_trafo.transform(gkcoords);
		
		GisCoordinate[] giscoords = new GisCoordinate[gkcoords.length];
		for ( int i = 0; i < gktransformedcoords.length; i++ ) {
			giscoords[i] = new GisCoordinate(gktransformedcoords[i].x,
												gktransformedcoords[i].y,
												gktransformedcoords[i].z);
		}
		return giscoords;
	}
}
