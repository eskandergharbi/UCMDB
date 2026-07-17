package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute.ElementCustomizedAttributeType;

@Entity
@Table(name = "UCMDB_ELEMENT_ADDITIONAL_INFORMATION_VW")
public class InvAdditionalInformation extends InvNepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8470514817183733822L;
	private String versionId;
	private String attribute;
	private String category;
	private LocalDateTime changeDate;
	private String changedBy;
	private String documentId;
	private String dType;
	private String elementId;
	private String elementType;
	private String externalCode;
	private String fixedRef;
	private LocalDateTime insertDate;
	private String insertedBy;
	private String netStatus;
	private String note;
 	private String subnetStatus;
	private String value;
	private byte[] document;
	private ElementCustomizedAttributeType fixedType;
	
	private String additionalInfoId ;

	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	 

	@Column(name = "ELEMENTTYPE")
 	public String getElementType() {
		return elementType;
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

	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangeDate() {
		return changeDate;
	}

	public void setChangeDate(LocalDateTime changeDate) {
		this.changeDate = changeDate;
	}

	@Column(name = "CHANGEDBY")
	public String getChangedBy() {
		return changedBy;
	}

	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}

	@Column(name = "DOCUMENTID")
	public String getDocumentId() {
		return documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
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

	public void setElementType(String elementType) {
		this.elementType = elementType;
	}

	@Column(name = "EXTERNAL_CODE")
	public String getExternalCode() {
		return externalCode;
	}

	public void setExternalCode(String externalCode) {
		this.externalCode = externalCode;
	}

	@Column(name = "FIXEDREF")
	public String getFixedRef() {
		return fixedRef;
	}

	public void setFixedRef(String fixedRef) {
		this.fixedRef = fixedRef;
	}

	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertDate() {
		return insertDate;
	}

	public void setInsertDate(LocalDateTime insertDate) {
		this.insertDate = insertDate;
	}

	@Column(name = "INSERTEDBY")
	public String getInsertedBy() {
		return insertedBy;
	}

	public void setInsertedBy(String insertedBy) {
		this.insertedBy = insertedBy;
	}

	@Column(name = "NET_STATUS")
	public String getNetStatus() {
		return netStatus;
	}

	public void setNetStatus(String netStatus) {
		this.netStatus = netStatus;
	}

	@Column(name = "SUBNETSTATUS")
	public String getSubnetStatus() {
		return subnetStatus;
	}

	public void setSubnetStatus(String subnetStatus) {
		this.subnetStatus = subnetStatus;
	}

	public void setValue(String value) {
		this.value = value;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

 
	
	@Transient
	public byte[] getDocument() {
		return document;
	}

	public void setDocument(byte[] document) {
		this.document = document;
	}

	@Transient
	public ElementCustomizedAttributeType getFixedType() {
		return fixedType;
	}

	public void setFixedType(ElementCustomizedAttributeType fixedType) {
		this.fixedType = fixedType;
	}
	
	@Column(name = "ADDITIONALINFOID")
	public String getAdditionalInfoId() {
		return additionalInfoId;
	}
	public void setAdditionalInfoId(String additionalInfoId) {
		this.additionalInfoId = additionalInfoId;
	}
	
	@Transient
	public ElementAdditionalInfo toElementAdditionalInfo() {

		ElementAdditionalInfo elementAdditionalInfo = new ElementAdditionalInfo();
		elementAdditionalInfo.setId(getAdditionalInfoId());
		elementAdditionalInfo.setAttribute(getAttribute());
		elementAdditionalInfo.setCategory(getCategory());
		elementAdditionalInfo.setElementId(getElementId());
		elementAdditionalInfo.setElementType(ElementType.valueOf(getElementType()));
		elementAdditionalInfo.setExternalCode(getExternalCode());
		elementAdditionalInfo.setNetStatus(getNetStatus());
		elementAdditionalInfo.setNote(getNote());
		elementAdditionalInfo.setValue(getValue());
		elementAdditionalInfo.setVersionId(getVersionId());
		return elementAdditionalInfo;
	}

	@Transient
	public ElementAdditionalInfoFixed toElementAdditionalInfoFixed() {

		ElementAdditionalInfoFixed elementAdditionalInfoFixed = new ElementAdditionalInfoFixed();
		elementAdditionalInfoFixed.setId(getAdditionalInfoId());
		elementAdditionalInfoFixed.setAttribute(getAttribute());
		elementAdditionalInfoFixed.setCategory(getCategory());
		elementAdditionalInfoFixed.setElementId(getElementId());
		elementAdditionalInfoFixed.setElementType(ElementType.valueOf(getElementType()));
		elementAdditionalInfoFixed.setExternalCode(getExternalCode());
		elementAdditionalInfoFixed.setNetStatus(getNetStatus());
		elementAdditionalInfoFixed.setNote(getNote());
		elementAdditionalInfoFixed.setValue(getValue());
		elementAdditionalInfoFixed.setVersionId(getVersionId());
		elementAdditionalInfoFixed.setFixedRef(getFixedRef());
		elementAdditionalInfoFixed.setDocument(getDocumentId());
		return elementAdditionalInfoFixed;
	}
	@Transient
	public ElementType toElementType() {
		return ElementType.valueOf(getElementType()) ;
	}
}
