package com.nettom.ace.ucmdb.domain.model.dto;

import java.util.HashSet;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 *
 * @author tarbass :)
 *
 */

public class NepStatusAttributeSubNetDto {

	private String nepStatusAttributeId;
	private NetStatus nepStatus;
	private Boolean hasDate;
	private Boolean defaultAutoImporter;
	private Boolean defaultManual;
	private Boolean isActive;
	private Boolean isMandatory;
	private Boolean isFinal;
	private Set<SubNetStatus> subNetStatuses;
	private PointElementType selectedType;

	public NepStatusAttributeSubNetDto() {
	}

	public NepStatusAttributeSubNetDto(String nepStatusAttributeId, NetStatus nepStatus, Boolean hasDate,
			Boolean defaultAutoImporter, Boolean defaultManual, Boolean isActive, Boolean isMandatory, Boolean isFinal,
			Set<SubNetStatus> subNetStatuses, PointElementType selectedType) {
		super();
		this.nepStatusAttributeId = nepStatusAttributeId;
		this.nepStatus = nepStatus;
		this.hasDate = hasDate;
		this.defaultAutoImporter = defaultAutoImporter;
		this.defaultManual = defaultManual;
		this.isActive = isActive;
		this.isMandatory = isMandatory;
		this.isFinal = isFinal;
		this.subNetStatuses = subNetStatuses;
		this.selectedType = selectedType;
	}

	public NetStatus getNepStatus() {
		return nepStatus;
	}

	public void setNepStatus(NetStatus nepStatus) {
		this.nepStatus = nepStatus;
	}

	public Boolean getHasDate() {
		return hasDate;
	}

	public void setHasDate(Boolean hasDate) {
		this.hasDate = hasDate;
	}

	public Boolean getDefaultAutoImporter() {
		return defaultAutoImporter;
	}

	public void setDefaultAutoImporter(Boolean defaultAutoImporter) {
		this.defaultAutoImporter = defaultAutoImporter;
	}

	public Boolean getDefaultManual() {
		return defaultManual;
	}

	public void setDefaultManual(Boolean defaultManual) {
		this.defaultManual = defaultManual;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public Boolean getIsMandatory() {
		return isMandatory;
	}

	public void setIsMandatory(Boolean isMandatory) {
		this.isMandatory = isMandatory;
	}

	public Boolean getIsFinal() {
		return isFinal;
	}

	public void setIsFinal(Boolean isFinal) {
		this.isFinal = isFinal;
	}

	public Set<SubNetStatus> getSubNetStatuses() {
		return subNetStatuses;
	}

	public void setSubNetStatuses(Set<SubNetStatus> subNetStatuses) {
		this.subNetStatuses = subNetStatuses;
	}

	public String getNepStatusAttributeId() {
		return nepStatusAttributeId;
	}

	public void setNepStatusAttributeId(String nepStatusAttributeId) {
		this.nepStatusAttributeId = nepStatusAttributeId;
	}

	public PointElementType getSelectedType() {
		return selectedType;
	}

	public void setSelectedType(PointElementType selectedType) {
		this.selectedType = selectedType;
	}
	
	public NepStatusAttributeSubNetDto copy() {
		NepStatusAttributeSubNetDto clone = new NepStatusAttributeSubNetDto();

		clone.setNepStatusAttributeId(this.nepStatusAttributeId);
		clone.setNepStatus(new NetStatus(this.nepStatus));
		clone.setHasDate(this.hasDate);
		clone.setDefaultAutoImporter(this.defaultAutoImporter);
		clone.setDefaultManual(this.defaultManual);
		clone.setIsActive(this.isActive);
		clone.setIsMandatory(this.isMandatory);
		clone.setIsFinal(this.isFinal);
		clone.setSelectedType(this.selectedType);

		// Copy the set defensively if not null
		if (this.subNetStatuses != null) {
			clone.setSubNetStatuses(new HashSet<SubNetStatus>(this.getSubNetStatuses()));
		}

		return clone;
	}

}
