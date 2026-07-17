package com.nettom.ace.ucmdb.api.config;


import java.awt.Color;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;


public class DwdmConfigurationManager extends XMLThing {
	
	// Logger
	private static final Log LOG = LogFactory.getLog(DwdmConfigurationManager.class);
	private final static String SOURCE_FILE = "/dwdmConfig.xml";
	private TreeMap<String, Color> dwdmColorsTreeMap = new TreeMap<String, Color>();
	
	private static DwdmConfigurationManager instance;
	
	public static synchronized DwdmConfigurationManager getInstance() {
		
		if(instance == null)
		{
			Document document = null;

			try
			{
				URL url = DwdmConfigurationManager.class.getClass().getResource(SOURCE_FILE);
				if(url == null) {
					 LOG.warn("Configuration file " + SOURCE_FILE + " not found. Using default configuration.");
		             instance = new DwdmConfigurationManager(null); 
				}else {
					LOG.info("Loading configuration file from: "+url.getPath());
					document = XMLHelper.getDocument(url.toURI());
					instance = new DwdmConfigurationManager(document.getDocumentElement());
					instance.configure();
				}
				
			}
			
			catch(Exception e)
			{
				String error=UcmdbI18nManager.getTextParam("ucmdb.exception.dwd.load.xml.sourcefile", SOURCE_FILE);
				LOG.error(error, e);
				throw new RuntimeException(e);
			}
		}
		return instance;
	}
	
	private DwdmConfigurationManager(Element _element) {
		super(_element);
	}
	
	// Read the NPT Configuration from the config file!
	private void configure() {
		
		LOG.debug(UcmdbI18nManager.getText("ucmdb.exception.dwd.load.xml.sourcefile"));
		
		try
		{
			dwdmColorsTreeMap.clear();
			XMLThing colorsXml = firstChildByName("colors");
			Iterator iter = colorsXml.getParameters().entrySet().iterator();
			while (iter.hasNext())
			{
				Map.Entry me = (Map.Entry) iter.next();
				
				dwdmColorsTreeMap.put(me.getKey().toString(), Color.decode(me.getValue().toString()));
			}
		}
		catch(Exception e)
		{
			LOG.error(UcmdbI18nManager.getText("ucmdb.exception.problem.configuration.file"), e);
		}
	}
	
	public TreeMap<String, Color> getDwdmColorsTreeMap() {
		return dwdmColorsTreeMap;
	}
	
}

