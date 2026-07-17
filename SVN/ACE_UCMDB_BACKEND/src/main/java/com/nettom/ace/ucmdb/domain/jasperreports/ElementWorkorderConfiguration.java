package com.nettom.ace.ucmdb.domain.jasperreports;

import javax.xml.bind.annotation.XmlElement;
public abstract class ElementWorkorderConfiguration extends WorkorderConfiguration {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6919924836140502994L;
	protected String elementId;
	protected String elementType;
	protected String elementName;
	protected boolean isDefaultConfigurationLoaded=false;
	
	public ElementWorkorderConfiguration() {
		super();
	}
	
	public ElementWorkorderConfiguration(boolean enableConfiguration, String elementId,String elementName, String elementType) {
		super(enableConfiguration);
		this.elementId = elementId;
		this.elementName = elementName;
		this.elementType = elementType;
	}
	
	@XmlElement()
	public String getElementId() {
		return elementId;
	}
	
	public void setElementId(String elementId) {
		this.elementId = elementId;
	}
	
	@XmlElement()
	public String getElementType() {
		return elementType;
	}
	
	public void setElementType(String elementType) {
		this.elementType = elementType;
	}
	
	@XmlElement()
	public boolean isDefaultConfigurationLoaded() {
		return isDefaultConfigurationLoaded;
	}
	
	@XmlElement
	public String getElementName() {
		return elementName;
	}

	public void setElementName(String elementName) {
		this.elementName = elementName;
	}

	public void setDefaultConfigurationLoaded(boolean isDefaultConfigurationLoaded) {
		this.isDefaultConfigurationLoaded = isDefaultConfigurationLoaded;
	}

	public void reset() {
		super.reset();
		setActive(false);
	}

}
