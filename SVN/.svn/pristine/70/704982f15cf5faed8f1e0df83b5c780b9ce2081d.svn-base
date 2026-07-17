package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;

@Entity
@Table(name = "UCMDB_ELEMENT_ADDITIONAL_INFORMATION_VW")
public class InvElementAdditionalInformation extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String versionId;
	private String attribute;
	private String category;
	private String dType;
	private String elementId;
	private ElementType elementType;
	private String note;
	private String value;
	private String elementCategory;
	private String eaiId;

	@Id
	@Column(name = "ADDITIONALINFOID")
	@Override
	public String getId() {
		return super.getId();
	}

	@Column(name = "ELEMENTTYPE")
	@Enumerated(EnumType.STRING)
	public ElementType getElementType() {
		return elementType;
	}

	@Column(name = "ELEMENT_CATGEORY")
	public String getElementCategory() {
		return elementCategory;
	}

	public void setElementCategory(String elementCategory) {
		this.elementCategory = elementCategory;
	}

	@PropertyUI(displayName = "Attribute", order = 3)
	@Column(name = "ATTRIBUTE")
	public String getAttribute() {
		return attribute;
	}

	public void setAttribute(String attribute) {
		this.attribute = attribute;
	}

	@PropertyUI(displayName = "Value", order = 4)
	@Column(name = "VALUE")
	public String getValue() {
		return value;
	}

	@PropertyUI(displayName = "Category", order = 5)
	@Column(name = "CATEGORY")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@PropertyUI(displayName = "Note", order = 6)
	@Column(name = "NOTE")
	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	@Column(name = "DTYPE")
	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	@Column(name = "ELEMENTID")
	public String getElementId() {
		return elementId;
	}
 	public void setElementId(String elementId) {
		this.elementId = elementId;
	}

	public void setElementType(ElementType elementType) {
		this.elementType = elementType;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	@Column(name = "ID")
	public String getEaiId() {
		return eaiId;
	}
	public void setEaiId(String eaiId) {
		this.eaiId = eaiId;
	}
	
	public void setValue(String value) {
		this.value = value;
	}
	@Override
	public void setId(String id) {
 		super.setId(id);
	}
	
	
	

}
