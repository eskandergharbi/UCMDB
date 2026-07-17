package com.nettom.ace.ucmdb.domain.model.reporting;

import java.io.Serializable;
import java.util.Collection;

import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;


public class AdditionalInfoReportingElement implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -1777879094367869038L;
	private Collection<ElementAdditionalInfo> additionalInfos;
	private Collection<ElementAdditionalInfoFixed> fixedAdditionalInfos;
	private String elementId;
	private String versionId;
	private boolean isImporter = false;
	
	public AdditionalInfoReportingElement(String elementId, String versionId) {
		this.elementId = elementId;
		this.versionId = versionId;
	}
	
	public AdditionalInfoReportingElement(String elementId, String versionId,Collection<ElementAdditionalInfo> additionalInfos,Collection<ElementAdditionalInfoFixed> fixedAdditionalInfos) {
		this.elementId = elementId;
		this.versionId = versionId;
		this.additionalInfos=additionalInfos;
		this.fixedAdditionalInfos=fixedAdditionalInfos;
	}	
	
	public AdditionalInfoReportingElement() {
		
	}
	
	public Collection<ElementAdditionalInfo> getAdditionalInfos() {
		return additionalInfos;
	}
	
	public Collection<ElementAdditionalInfoFixed> getFixedAdditionalInfos() {
		return fixedAdditionalInfos;
	}
	
	public void setAdditionalInfos(Collection<ElementAdditionalInfo> additionalInfos) {
		this.additionalInfos = additionalInfos;
	}
	
	public void setFixedAdditionalInfos(Collection<ElementAdditionalInfoFixed> fixedAdditionalInfos) {
		this.fixedAdditionalInfos = fixedAdditionalInfos;
	}
	
	public String getElementId() {
		return elementId;
	}
	
	public String getVersionId() {
		return versionId;
	}
	
	public void setElementId(String elementId) {
		this.elementId = elementId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	public boolean isImporter() {
		return isImporter;
	}
	
	public void setImporter(boolean isImporter) {
		this.isImporter = isImporter;
	}
}