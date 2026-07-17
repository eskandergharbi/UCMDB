package com.nettom.ace.ucmdb.domain.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "NEPSTATUSATTRIBUTE")
public class NepStatusAttribute extends NepObject {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String nepStatus;
	
	private PointElementType elementType;/* Nep Type */
	
	private Boolean defaultAutoImporter = false;/* default ï¿½auto importer statusï¿½ */
	private Boolean defaultManual = false;/* ï¿½default manualï¿½ will be the status we save when we do manual user action */
	private Boolean hasDate = false;/* enable/disable status date */
	
	private Boolean isActive = false;
	
	private Boolean isMandatory = false;
		
	private Boolean isFinal = false;
	
	public NepStatusAttribute() {
		
	}
	
	/**
	 * mini constructor with id only
	 * 
	 * @param id
	 */
	public NepStatusAttribute(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name = "id", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "nepStatus")
	@XmlIDREF
	public String getNepStatus() {
		return nepStatus;
	}
	
	public void setNepStatus(String nepStatus) {
		this.nepStatus = nepStatus;
	}
	
	@Column(name = "elementtype")
	@Enumerated(EnumType.ORDINAL)
	public PointElementType getElementType() {
		return elementType;
	}
	
	public void setElementType(PointElementType elementType) {
		this.elementType = elementType;
	}
	
	@Column(name = "DefaultAutoImporter")
	public Boolean getDefaultAutoImporter() {
		return defaultAutoImporter;
	}
	
	public void setDefaultAutoImporter(Boolean defaultAutoImporter) {
		this.defaultAutoImporter = defaultAutoImporter;
	}
	
	@Column(name = "DefaultManual")
	public Boolean getDefaultManual() {
		return defaultManual;
	}
	
	public void setDefaultManual(Boolean defaultManual) {
		this.defaultManual = defaultManual;
	}
	
	@Column(name = "HasDate")
	public Boolean getHasDate() {
		return hasDate;
	}
	
	public void setHasDate(Boolean hasDate) {
		this.hasDate = hasDate;
	}
	
	@Column(name = "IsActive")
	public Boolean getIsActive() {
		return isActive;
	}
	
	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}
	
	@Column(name = "IsMandatory")
	public Boolean getIsMandatory() {
		return isMandatory;
	}
		
	public void setIsMandatory(Boolean isMandatory) {
			this.isMandatory = isMandatory;
	}
	
	@Override
	public String toString() {
		if(nepStatus != null)
			return nepStatus.toString();
		if(elementType != null)
			return elementType.toString();
		return "";
	}
	
	/**
	 * Use only to copy data as native(String,Boolean ...) because it doesn't need a server instance
	 * @param nepStatusAttribute
	 */
	public void copy(NepStatusAttribute nepStatusAttribute) {
		this.hasDate = nepStatusAttribute.getHasDate();
		this.defaultAutoImporter = nepStatusAttribute.getDefaultAutoImporter();
		this.defaultManual = nepStatusAttribute.getDefaultManual();
		this.elementType = nepStatusAttribute.getElementType();
		this.isActive = nepStatusAttribute.getIsActive();
		this.isMandatory = nepStatusAttribute.getIsMandatory();
		this.isFinal = nepStatusAttribute.getIsFinal();
	}

	public Boolean getIsFinal() {
		return isFinal;
	}

	public void setIsFinal(Boolean isFinal) {
		this.isFinal = isFinal;
	}
}