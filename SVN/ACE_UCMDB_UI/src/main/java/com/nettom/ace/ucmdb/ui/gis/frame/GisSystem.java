package com.nettom.ace.ucmdb.ui.gis.frame;

import com.nettom.ace.ucmdb.ui.gis.utils.GeoFrameUtilsFactory;
import com.nettom.ace.ucmdb.ui.gis.utils.GisUtilsFactory;


/**
 * @author Wolfgang
 *
 */
public class GisSystem
{
	public static final String CVSID = "@(#) $Id: GisSystem.java,v 1.4 2006-01-19 12:29:46 schenery Exp $ INFOSTRING";


	private static GisSystem s_pInstance = new GisSystem();
	
	public static GisSystem instance()
	{
		return s_pInstance;
	}

	public void initialize(GisFactoryType pType)
	{
	}
	
	
  
  public GisUtilsFactory getUtilsFactory(GisFactoryType pType)
  {
    if (pType.equals(GisFactoryType.CSRGIS))
    {
      return GeoFrameUtilsFactory.instance();
    } 
    return null;
  }
	
	
	
	
}
