package com.nettom.ace.ucmdb.domain.model.dto.nodeinterface;

import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute.ElementCustomizedAttributeType;

public class ElementCustomizedAttributeDto {

	private String id;
	private String name;
	private boolean autoImported;
	private boolean defaultImportedAndExported = true;
	private ElementCustomizedAttributeType type = ElementCustomizedAttributeType.String;
	private String documentExtensions;
	private String defaultValue;
	private String defaultCategory;
	private String role;
	private Set<PossibleNodeType> nodeTypes;

	public ElementCustomizedAttributeDto() {

	}

	public ElementCustomizedAttributeDto(String id) {

	}

	public ElementCustomizedAttributeDto(String id, String name, boolean autoImported,
			boolean defaultImportedAndExported, ElementCustomizedAttributeType type, String documentExtensions,
			String defaultValue, String defaultCategory, Set<PossibleNodeType> nodeTypes, String role) {
		super();
		this.id = id;
		this.name = name;
		this.autoImported = autoImported;
		this.defaultImportedAndExported = defaultImportedAndExported;
		this.type = type;
		this.documentExtensions = documentExtensions;
		this.defaultValue = defaultValue;
		this.defaultCategory = defaultCategory;
		this.nodeTypes = nodeTypes;
		this.role = role;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isAutoImported() {
		return autoImported;
	}

	public void setAutoImported(boolean autoImported) {
		this.autoImported = autoImported;
	}

	public boolean isDefaultImportedAndExported() {
		return defaultImportedAndExported;
	}

	public void setDefaultImportedAndExported(boolean defaultImportedAndExported) {
		this.defaultImportedAndExported = defaultImportedAndExported;
	}

	public ElementCustomizedAttributeType getType() {
		return type;
	}

	public void setType(ElementCustomizedAttributeType type) {
		this.type = type;
	}

	public String getDocumentExtensions() {
		return documentExtensions;
	}

	public void setDocumentExtensions(String documentExtensions) {
		this.documentExtensions = documentExtensions;
	}

	public String getDefaultValue() {
		return defaultValue;
	}

	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}

	public String getDefaultCategory() {
		return defaultCategory;
	}

	public void setDefaultCategory(String defaultCategory) {
		this.defaultCategory = defaultCategory;
	}

	public Set<PossibleNodeType> getNodeTypes() {
		return nodeTypes;
	}

	public void setNodeTypes(Set<PossibleNodeType> nodeTypes) {
		this.nodeTypes = nodeTypes;
	}
	
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
}
