/*
 * Created on 29.07.2003
 *
 * To change the template for this generated file go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
package com.nettom.ace.ucmdb.ui.gis.frame;

/**
 * @author bendig
 *
 * To change the template for this generated type comment go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
public class GisFactoryType
{
    public static final String CVSID = "@(#) $Id: GisFactoryType.java,v 1.2 2004-01-31 10:41:27 schenery Exp $ INFOSTRING";

    private int m_nOrder;
    
    private GisFactoryType(int nOrder)
    {
        m_nOrder = nOrder;
    }
    
    public static final GisFactoryType CSRGIS = new GisFactoryType(0);
    public static final GisFactoryType MAPINFO = new GisFactoryType(1);
    public static final GisFactoryType GENAMAP = new GisFactoryType(2);

    /* (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(GisFactoryType pType)
    {
        return m_nOrder == pType.m_nOrder;
    }

}
