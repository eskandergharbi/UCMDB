package com.nettom.ace.ucmdb.api.config;

/**
 * 
 */

import java.util.Enumeration;
import java.util.LinkedList;
import java.util.List;
import java.util.Properties;

import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * @author Administrator
 */
public class XMLThing {
	
	// private HashMap<String, String> parameters = new HashMap<String, String>();
	private Properties parameters = new Properties();
	
	List<XMLThing> childs = null;
	private String name = "";
	
	/**
	 * 
	 */
	public XMLThing(Element _element) {
		name = _element.getNodeName();
		buildContents(_element);
	}
	
	
	
	protected void buildContents(Element _element) {
		// before child node , look if there is attribute for this node and add it to the parameters.
		NamedNodeMap map = _element.getAttributes();
		int mapLength = map.getLength();
		for (int i = 0; i < mapLength; i++)
		{
			Node n = map.item(i);
			String name = n.getNodeName();
			String value = n.getNodeValue();
			parameters.put(name, value);
		}
		
		// look at childs node.
		NodeList list = _element.getChildNodes();
		int size = list.getLength();
		
		for (int i = 0; i < size; i++)
		{
			Node node = list.item(i);
			if(node instanceof Element)
			{
				if("parameter".equals(node.getNodeName()))
				{
					String name = XMLHelper.getElementAtt((Element) node, "name");
					String value = XMLHelper.getElementAtt((Element) node, "value");
					parameters.put(name, value);
				}
				else if("property-placeholder".equals(node.getNodeName())){
					String propertiesFileName = XMLHelper.getElementAtt((Element) node, "location");
					Properties subProperties = XMLHelper.loadPropertiesFile(propertiesFileName);
					parameters.putAll(subProperties);
					
				}
				else
				{
					if(childs == null)
					{
						childs = new LinkedList<XMLThing>();
					}
					XMLThing thing = new XMLThing((Element) node);
					add(thing);
					
				}
			}
		}
	}
	
	public String getName() {
		return name;
	}
	
	protected void add(XMLThing _thing) {
		childs.add(_thing);
	}
	
	public String getParam(String _pName) {
		return (String) parameters.get(_pName);
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.mobinets.nps.npt.test.parameters.ISetOfObjects#findObject(java.lang.String)
	 */
	/*
	 * public XMLThing findNode(String _label) { XMLThing node = null; for(int i=0; i < nodes.size() && node == null; i++){ if(nodes.get(i).getLabel().equals(_label)){ node = nodes.get(i); } } return
	 * node; }
	 */
	
	public XMLThing firstChildByName(String _name) {
		XMLThing node = null;
		for (int i = 0; i < childs.size() && node == null; i++)
		{
			if(childs.get(i).getName().equals(_name))
			{
				node = childs.get(i);
			}
		}
		return node;
	}
	
	public List<XMLThing> getChildrens() {
		return childs;
	}
	
	public boolean isLeaf() {
		return childs == null;
	}
	
	public List<String> toChildsXml() {
		LinkedList<String> l = new LinkedList<String>();
		for (int i = 0; childs != null && i < childs.size(); i++)
		{
			l.addAll(childs.get(i).toXml());
		}
		return l;
	}
	
	public String toString() {
		StringBuffer sb = new StringBuffer();
		List<String> list = toXml();
		for (int i = 0; i < list.size(); i++)
		{
			sb.append(list.get(i));
			sb.append(System.getProperty("line.separator"));
		}
		return sb.toString();
	}
	
	public List<String> toParametersXml() {
		LinkedList<String> list = new LinkedList<String>();
		
		for (Enumeration<Object> keys = parameters.keys(); keys.hasMoreElements();)
		{
			String name = (String) keys.nextElement();
			String value = parameters.getProperty(name);
			
			StringBuffer sb = new StringBuffer("<").append("parameter").append(" ");
			sb.append("name=\"");
			sb.append(name);
			sb.append("\"");
			sb.append(" ");
			sb.append("value=\"");
			sb.append(value);
			sb.append("\"");
			sb.append("/>");
			list.add(sb.toString());
		}
		
		return list;
	}
	
	public List<String> toXml() {
		LinkedList<String> list = new LinkedList<String>();
		StringBuffer begin = new StringBuffer("<").append(name).append(">");
		list.add(begin.toString());
		list.addAll(toParametersXml());
		if(!isLeaf())
			list.addAll(toChildsXml());
		StringBuffer end = new StringBuffer("</").append(name).append(">").append(System.getProperty("line.separator"));
		list.add(end.toString());
		return list;
	}
	
	public void loadAllProperties(Properties p) {
		
		for (Enumeration<Object> keys = parameters.keys(); keys.hasMoreElements();)
		{
			String name = (String) keys.nextElement();
			String value = parameters.getProperty(name);
			
			String systemProperty = System.getProperty(name);
			
			//to not override -Dname=value system property and give priority of -Dname=value 
			//instead of the one predefined in the configuration file
			if(systemProperty != null && !systemProperty.isEmpty())
			{
				p.setProperty(name, systemProperty);
			}
			else
			{
				p.setProperty(name, value);
				System.setProperty(name, value);
			}
		}
		
		if(childs != null)
		{
			for (XMLThing child : childs)
				child.loadAllProperties(p);
		}
		
	}
	
	public Properties getParameters() {
		return parameters;
	}
}

