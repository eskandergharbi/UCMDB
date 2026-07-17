package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;
import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;

/**
 * @author ttalib
 */

/**
 * This model has been using to add special case to selected type e.g:String=> we need to create a combo box populated by String to force user choose a specific attribute Therfore we need to create a
 * list of ElementCustomizedProperty related to ElementCustomizedAttribute and has a description "Combo" and value item that display in combobobox
 * 
 * @author ttalib
 */
@Entity
@Table(name = "ELEMENTCUSTCONFCONSTRAINT")
public class ElementCustConfConstraint extends NepObject {
	private static final long serialVersionUID = 1L;
	
	public enum CustomizedProperyElement {
		FLOAT_MIN, FLOAT_MAX, INTEGER_MIN, INTEGER_MAX, STRING_COMBO;
	}
	
	// Unique
	private CustomizedProperyElement customizedProperyElement;// As Min or Max a constant used to identify each
	// value related to what.
	private String value;
	private String label;
	
	private String customizedAttribute;// Customized Configuration Attribute Id
	
	public ElementCustConfConstraint() {
		super();
		this.id = UUID.randomUUID().toString().replaceAll("-", "").toUpperCase();
	}
	
	public ElementCustConfConstraint(String id) {
		this.id = id;
	}
	
	public ElementCustConfConstraint(CustomizedProperyElement customizedProperyElement, String value) {
		this();
		this.customizedProperyElement = customizedProperyElement;
		this.value = value;
	}
	
	@Id
	@Column(name = "PROPERTY_ID")
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "DESCRIPTION")
	@Enumerated(EnumType.STRING)
	public CustomizedProperyElement getCustomizedProperyElement() {
		return customizedProperyElement;
	}
	
	public void setCustomizedProperyElement(CustomizedProperyElement customizedProperyElement) {
		this.customizedProperyElement = customizedProperyElement;
	}
	
	@Column(name = "VALUE")
	public String getValue() {
		
		return value;
	}
	
	public void setValue(String value) {
		this.value = value;
	}
	
	@Column(name = "CUSTOMIZEDATTRIBUTE")
	public String getCustomizedAttribute() {
		return customizedAttribute;
	}
	
	public void setCustomizedAttribute(String customizedAttribute) {
		this.customizedAttribute = customizedAttribute;
	}
	
	
	@Column(name ="label")
	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public void copy(ElementCustConfConstraint updatedCustomizedProperty) {
		
		if(updatedCustomizedProperty == null)
			return;
		
		this.customizedProperyElement = updatedCustomizedProperty.getCustomizedProperyElement();
		this.value = updatedCustomizedProperty.getValue();
		this.label = updatedCustomizedProperty.getLabel();
	}
	
	public String toString() {
		return value;
	}
	
}