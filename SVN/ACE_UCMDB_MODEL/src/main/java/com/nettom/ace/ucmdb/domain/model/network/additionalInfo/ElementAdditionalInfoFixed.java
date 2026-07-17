package com.nettom.ace.ucmdb.domain.model.network.additionalInfo;

import javax.persistence.Column;
import javax.persistence.Entity;

import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;

@Entity
public class ElementAdditionalInfoFixed extends ElementAdditionalInfo {
	private static final long serialVersionUID = 1L;

	public static final String SERIAL_NUMBER_ATTRIBUTE_NAME = "SerialNumber";
	public static final String RFID_ATTRIBUTE_NAME = "RFID";
	public static final String TAG_ATTRIBUTE_NAME = "Tag";
	public static final String DN_NAME = "DN Name";
	public static final String DEFAULT_NAME_ATTRIBUTE = "Name";

	private String fixedRef;
	private String document;

	/** default constructor */
	public ElementAdditionalInfoFixed() {

	}

	/** custom constructor */
	public ElementAdditionalInfoFixed(ElementAdditionalInfo info, String fixedRef) {
		setId(info.getId());
		setFixedRef(fixedRef);
		setElementId(info.getElementId());
		setElementType(info.getElementType());
		setAttribute(info.getAttribute());
		setValue(info.getValue());
		setCategory(info.getCategory());
		setNote(info.getNote());
		setVersionId(info.getVersionId());
	}
	@Column(name = "fixedref")
	public String getFixedRef() {
		return fixedRef;
	}

	public void setFixedRef(String fixedRef) {
		this.fixedRef = fixedRef;
	}

	@Column(name = "documentId")
	public String getDocument() {
		return document;
	}

	public void setDocument(String document) {
		this.document = document;
	}

	@Column(name = "Attribute",insertable = false, updatable = false)
	public String getAttribute()
	{
		return super.getAttribute();
	}

	@Column(name = "Value", insertable = false, updatable = false)
	public String getValue() {
		return super.getValue();
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof ElementAdditionalInfoFixed) {
			ElementAdditionalInfoFixed info = (ElementAdditionalInfoFixed) obj;
			return this.getFixedRef().equals(info.getFixedRef());
		}
		return super.equals(obj);
	}
}