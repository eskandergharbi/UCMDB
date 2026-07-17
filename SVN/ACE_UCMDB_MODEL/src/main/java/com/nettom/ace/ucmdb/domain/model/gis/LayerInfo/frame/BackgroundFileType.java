package com.nettom.ace.ucmdb.domain.model.gis.LayerInfo.frame;

/**
 * Holds list of available map types that can be used for a background layer.
 */
public class BackgroundFileType
{
	public static final String CVSID = "@(#) $Id: BackgroundFileType.java,v 1.6 2006-01-03 13:00:24 schenery Exp $ INFOSTRING";

    private String m_strDescription;
    private String[] m_arrSuffix;

    private BackgroundFileType(String strDescription, String strSuffix)
    {
        m_strDescription = strDescription;
        m_arrSuffix = new String[] { strSuffix };
    }

    private BackgroundFileType(String strDescription, String[] arrSuffix)
    {
        m_strDescription = strDescription;
        m_arrSuffix = arrSuffix;
    }

    public boolean checkFileName(String strFile)
    {
        for (int i = 0; i < m_arrSuffix.length; i++)
        {
            String strSuffix = ("." + m_arrSuffix[i]).toUpperCase();
            if (strFile.toUpperCase().endsWith(strSuffix))
            {
                return true;
            }
        }

        return false;
    }

    public static BackgroundFileType getTypeForName(String strName)
    {
        if (MAPINFO_TAB.checkFileName(strName))
        {
            return MAPINFO_TAB;
        }
        else if (TIFF.checkFileName(strName))
        {
            return TIFF;
        }
        else if (MAPINFO_MIF.checkFileName(strName))
        {
            return MAPINFO_MIF;
        }
		else if (MAPINFO_MIF.checkFileName(strName))
		{
			return MAPINFO_MIF;
		}
		else if (GENAMAP_FH.checkFileName(strName))
		{
			return GENAMAP_FH;
		}
		else if (ESRI_SHAPE.checkFileName(strName))
		{
			return ESRI_SHAPE;
		}
		else if (AUTOCAD_DXF.checkFileName(strName))
		{
			return AUTOCAD_DXF;
		}
        return null;
    }

    public static boolean checkFileName(
        String strFile,
        BackgroundFileType[] arrTypes)
    {
        for (int i = 0; i < arrTypes.length; i++)
        {
            if (arrTypes[i].checkFileName(strFile))
            {
                return true;
            }
        }
        return false;
    }

	public String getDescription()
	{
		return m_strDescription;
	}
	
	public String toString()
	{
		StringBuffer st = new StringBuffer();
		st.append(m_strDescription +" (");
		for ( int i = 0; i < m_arrSuffix.length; i++ ) {
			if ( i == 0 )
				st.append("*."+m_arrSuffix[i]);
			else 
				st.append(", *."+m_arrSuffix[i]);
		}
		return st.toString()+")";
	}

    public static BackgroundFileType MAPINFO_TAB =
        new BackgroundFileType("MapInfo TAB File", "tab");
    public static BackgroundFileType TIFF =
        new BackgroundFileType("TIFF or GeoTIFF File", new String[] { "tif", "tiff" });
    public static BackgroundFileType MAPINFO_MIF =
        new BackgroundFileType("MapInfo MIF File", "mif");
	public static BackgroundFileType GENAMAP_FH =
		new BackgroundFileType("GenaMap Vector File", "fh");
	public static BackgroundFileType ESRI_SHAPE =
		new BackgroundFileType("ESRI Shape File", "shp");
	public static BackgroundFileType AUTOCAD_DXF =
		new BackgroundFileType("AutoCAD DXF File", "dxf");
	public static BackgroundFileType RANDOM_TERRAIN =
		new BackgroundFileType("Random Terrain", "");
	public static BackgroundFileType WMS =
		new BackgroundFileType("WMS", "");
	public static BackgroundFileType STREET_MAPS =
		new BackgroundFileType("STREET_MAPS", "");
	public static BackgroundFileType GOOGLE_MAPS =
			new BackgroundFileType("GOOGLE_MAPS", "");
	public static BackgroundFileType OPEN_WMS_MAPS =
			new BackgroundFileType("OPEN_WMS_MAPS", "");

}
