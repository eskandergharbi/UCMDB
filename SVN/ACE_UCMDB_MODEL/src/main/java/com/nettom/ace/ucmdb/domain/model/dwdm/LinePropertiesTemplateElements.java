package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.NepObject;



@Entity
@Table(name = "LINE_PROPERTIES_ELEMENTS")
public class LinePropertiesTemplateElements extends NepObject {
	
	/*** */
	
	private static final long serialVersionUID = 1L;
	
	public enum ElementType {
		FOCABLE_TYPE, OSPPATHWAY_TYPE, TRLINK_TYPE, COPPERCABLE_TYPE, FOCABLE, OSPPATHWAY, COPPERCABLE, TRLINK,MASK_TYPE,MASK, PlannedLinkTacticalNode, PlannedLinkStrategicNode, LOS, CONFIGURED_PATH,COAX_CABLE_TYPE,COAX_CABLE;
		
		@Override
		public String toString() {
			switch (this)
			{
				case FOCABLE_TYPE:
					return "FO Cable Type";
					
				case OSPPATHWAY_TYPE:
					return "OSP Pathway Type";
				
				case OSPPATHWAY:
					return "OSP Pathway";
					
				case COPPERCABLE_TYPE:
					return "Copper Cable Type";
				case TRLINK_TYPE:
					return "Transmission Link Type";
				case COPPERCABLE:
					return "Copper Cable";
				case TRLINK:
					return "Transmission Link";
				case LOS :
					return "LOS";
				case COAX_CABLE_TYPE:
					return "Coax Cable Type";
				case COAX_CABLE:
					return "Coax Cable";
				default:
					return super.toString();
			}
		};
		
	}
	
	// Fields
	private LinePropertiesTemplate linePropertiesTemplate;
	private String elementId;
	private String elementName;
	private ElementType elementType;
	
	public LinePropertiesTemplateElements(LinePropertiesTemplate linePropertiesTemplate, String elementId, ElementType elementType) {
		super();
		this.linePropertiesTemplate = linePropertiesTemplate;
		this.elementId = elementId;
		this.elementType = elementType;
	}
	
	// Constructors
	
	/** default constructor */
	public LinePropertiesTemplateElements() {
		
	}
	
	@Id
	@Column(name = "id", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "linePropertiesTemplate")
	@XmlIDREF
	public LinePropertiesTemplate getLinePropertiesTemplate() {
		return linePropertiesTemplate;
	}
	
	public void setLinePropertiesTemplate(LinePropertiesTemplate linePropertiesTemplate) {
		this.linePropertiesTemplate = linePropertiesTemplate;
	}
	
	@Column(name = "elementId")
	public String getElementId() {
		return elementId;
	}
	
	public void setElementId(String elementId) {
		this.elementId = elementId;
	}
	
	@Column(name = "elementType", length = 100)
	@Enumerated(EnumType.STRING)
	public ElementType getElementType() {
		return elementType;
	}
	
	public void setElementType(ElementType elementType) {
		this.elementType = elementType;
	}
	
	@Transient
	public String getElementName() {
		return elementName;
	}
	
	public void setElementName(String elementName) {
		this.elementName = elementName;
	}
}
