package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "ELEMENTCUSTOMIZEDATTRIBUTE")
public class ElementCustomizedAttribute extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String name;
	private Boolean mandatory;
	private boolean autoImported;
	private boolean defaultImportedAndExported = true;
	private ElementCustomizedAttributeType type = ElementCustomizedAttributeType.String;
	private String role;
//	private Set<AdditionalInfoAttributeType> additionalInfoAttributeTypes;
//	private Set<ElementCustConfConstraint> elementCustConfConstraints = new HashSet<ElementCustConfConstraint>(0);
	private String documentExtensions;
	private Boolean editable = true;
	private Boolean editableValue = true;
	private Boolean assetConsiderable;
	private Boolean historyConsiderable;

	private String defaultValue;
	private String defaultCategory;

	public ElementCustomizedAttribute() {

	}

	@Id
	@Column(name = "attributeid", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "name")
	@PropertyUI(displayName = "Name", order = 0)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "mandatory")
	public Boolean getMandatory() {
		return mandatory;
	}

	@Column(name = "type")
	public ElementCustomizedAttributeType getType() {
		if (type == null)
			type = ElementCustomizedAttributeType.String;
		return type;
	}

	public void setType(ElementCustomizedAttributeType type) {
		this.type = type;
	}

	public void setMandatory(Boolean mandatory) {
		this.mandatory = mandatory;
	}

	@Column(name = "AUTOIMPORTED")
	public boolean isAutoImported() {
		return autoImported;
	}

	public void setAutoImported(boolean autoImported) {
		this.autoImported = autoImported;
	}

	@Column(name = "DefaultImportedAndExported")
	public boolean isDefaultImportedAndExported() {
		return defaultImportedAndExported;
	}

	public void setDefaultImportedAndExported(boolean defaultImportedAndExported) {
		this.defaultImportedAndExported = defaultImportedAndExported;
	}

	@Column(name = "ASSET_CONSIDERABLE")
	public Boolean isAssetConsiderable() {
		return assetConsiderable;
	}

	public void setAssetConsiderable(Boolean assetConsiderable) {
		this.assetConsiderable = assetConsiderable;
	}

	@Column(name = "HISTORY_CONSIDERABLE")
	public Boolean isHistoryConsiderable() {
		return historyConsiderable;
	}

	public void setHistoryConsiderable(Boolean historyConsiderable) {
		this.historyConsiderable = historyConsiderable;
	}

//	@OneToMany(fetch = FetchType.LAZY, mappedBy = "attribute")
//	public Set<AdditionalInfoAttributeType> getAdditionalInfoAttributeTypes() {
//		if(additionalInfoAttributeTypes == null) 
//			return new HashSet<AdditionalInfoAttributeType>();
//		return additionalInfoAttributeTypes;
//	}
//	
//	public void setAdditionalInfoAttributeTypes(Set<AdditionalInfoAttributeType> additionalInfoAttributeTypes) {
//		this.additionalInfoAttributeTypes= additionalInfoAttributeTypes;
//	}

//	@Transient
//	public Set<PossibleNodeType> getAttachedElements() {
//		Set<PossibleNodeType> elementTypes = new HashSet<PossibleNodeType>();
//		for(AdditionalInfoAttributeType t : getAdditionalInfoAttributeTypes()) {
//			elementTypes.add(t.getElementType());
//			elementTypes.addAll(t.getElementType().getEquivalents());
//		}
//		return elementTypes;
//	}
	public enum ElementCustomizedAttributeType {
		Real, Integer, String, Date, Boolean, Document
	}

//	@OneToMany(fetch = FetchType.EAGER, mappedBy = "customizedAttribute",orphanRemoval=true,cascade=CascadeType.ALL)
//	public Set<ElementCustConfConstraint> getElementCustConfConstraints() {
//		if(elementCustConfConstraints == null)
//			elementCustConfConstraints = new HashSet<ElementCustConfConstraint>();
//		return elementCustConfConstraints;
//	}
//	
//	public void setElementCustConfConstraints(Set<ElementCustConfConstraint> elementCustomizedProperties) {
//		this.elementCustConfConstraints = elementCustomizedProperties;
//	}

	public void copy(ElementCustomizedAttribute client) {
		this.id = client.getId();
		this.name = client.getName();
		this.type = client.getType();
		this.autoImported = client.isAutoImported();
		this.defaultImportedAndExported = client.isDefaultImportedAndExported();
		this.mandatory = client.getMandatory();
//		this.additionalInfoAttributeTypes = client.getAdditionalInfoAttributeTypes();
		this.documentExtensions = client.getDocumentExtensions();
		this.role = client.getRole();
		this.defaultValue = client.getDefaultValue();
		this.editable = client.editable;
		this.editableValue = client.editableValue;
		this.defaultCategory = client.getDefaultCategory();
	}

	public String toString() {
		return name;
	}

	@Column(name = "ROLE_ID")
	@XmlTransient
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Column(name = "docExtensions")
	public String getDocumentExtensions() {
		return documentExtensions;
	}

	public void setDocumentExtensions(String documentExtensions) {
		this.documentExtensions = documentExtensions;
	}

	@Column(name = "DEFAULT_VALUE")
	public String getDefaultValue() {
		return defaultValue;
	}

	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}

	@Column(name = "editable")
	public Boolean isEditable() {
		if (editable != null)
			return editable;
		return true;
	}

	public void setEditable(Boolean editable) {
		this.editable = editable;
	}

	@Column(name = "EDITABLE_VALUE")
	public Boolean isEditableValue() {
		if (editableValue != null)
			return editableValue;
		return true;
	}

	public void setEditableValue(Boolean editableValue) {
		this.editableValue = editableValue;
	}

	@Column(name = "DEFAULT_CATEGORY")
	@PropertyUI(displayName = "Category", order = 1)
	public String getDefaultCategory() {
		return defaultCategory;
	}

	public void setDefaultCategory(String defaultCategory) {
		this.defaultCategory = defaultCategory;
	}

//	@Transient
//	public Set<PossibleNodeType> getAvailableNodeTypes(){
//		Set<PossibleNodeType> nodeTypes = new HashSet<PossibleNodeType>();
//		if(additionalInfoAttributeTypes!=null){
//			for (AdditionalInfoAttributeType infoAttributeType : additionalInfoAttributeTypes) {
//				if(infoAttributeType.getElementType()!=null)
//					nodeTypes.add(infoAttributeType.getElementType());
//			}
//		}
//		return nodeTypes;
//	}

	@Transient
	public static Map<String, ElementCustomizedAttribute> getElementCustomizedAttributeByName(
			Collection<ElementCustomizedAttribute> customizedAttributes) {
		Map<String, ElementCustomizedAttribute> res = new HashMap<>();
		for (ElementCustomizedAttribute elementCustomizedAttribute : customizedAttributes) {
			res.put(elementCustomizedAttribute.getName(), elementCustomizedAttribute);
		}
		return res;
	}

}