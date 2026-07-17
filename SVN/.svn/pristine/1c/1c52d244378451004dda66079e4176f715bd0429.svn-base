package com.nettom.ace.ucmdb.api.config;

import java.io.File;
import java.io.InputStream;
import java.net.URI;
import java.util.Properties;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;





/**
 * Helper class that deals with all the XML documents.
 *
 */
public class XMLHelper{
	private static final Log log = LogFactory.getLog(XMLHelper.class);


	
	public static Properties loadPropertiesFile(String placeHolderLocation){
		Properties p = null;
		InputStream in = null;
		try
		{
			

			in = XMLHelper.class.getClassLoader().getResourceAsStream(placeHolderLocation);
			
			if(in != null)
			{
				p = new Properties();
				p.load(in);
				
			}
			else
				log.error("properties : " + placeHolderLocation + " not found!");
		}
		catch(Exception e)
		{
			log.error("properties : " + placeHolderLocation + " could not be loaded!");
			log.error(e);
		}
		finally{
			IOUtils.closeIn(in);
		}
		return p;
	}
	/**
	 * 
	 * @param _fileName
	 * @return
	 * @throws Exception
	 */
	public static Document getDocument(File _fileName) throws Exception
    {
        Document document = null;

        // Setup the DocumentBuilderFactory
        // ================================
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);

        // Do the parsing
        // ==============
        //TODO: should we put here a error handler ?
        
        DocumentBuilder builder = factory.newDocumentBuilder();
        document = builder.parse( _fileName );
        

        return document;
    }
    
	/**
	 * 
	 * @param _baseElt
	 * @param _elmtName
	 * @return
	 * @throws SAXException
	 */
    public static Element getUniqueElement(Element _baseElt,String _elmtName) throws SAXException{
    	
        NodeList list = _baseElt.getElementsByTagName(_elmtName);
        if (list.getLength() != 1)
            throw new SAXException("Expecting just one "+_elmtName);
        return (Element)list.item(0);
    }
    
    public static String getElementValue(Element _baseElt,String _elmtName){
    	Object result = null;
    	try{
    		Element element = getUniqueElement(_baseElt, _elmtName);
    		result = element.getTextContent();
    	}
    	catch(Exception e){
    		log.error(e);
    	}
    	return String.valueOf(result);
    	
    }
    
    public static String getElementAtt(Element _baseElt,String _attName){
    	Object result = null;
    	try{
    		result = _baseElt.getAttribute(_attName);
    	}
    	catch(Exception e){
    		
    	}
    	return String.valueOf(result);
    	
    }

	public static Document getDocument(URI _uri) throws Exception {

        DocumentBuilder builder = getDocumentBuilder();
        Document document = null;

        document = builder.parse( _uri.toString() );


        return document;

	}
	
	private static DocumentBuilder getDocumentBuilder()throws Exception {
        // Setup the DocumentBuilderFactory
        // ================================
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);

        // Do the parsing
        // ==============
        //TODO: should we put here a error handler ?

        DocumentBuilder builder = factory.newDocumentBuilder();

        return builder;
    }


    
}


