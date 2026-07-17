package com.nettom.ace.ucmdb.domain.dto;


import java.io.Serializable;
import java.util.List;

public class LightTelecomNodeBeanContextHolder implements Serializable{

	private static final long serialVersionUID = 1879195271010197753L;
	protected List<String> catalogueAdditionalInfoColumns;
	protected List<String> neAdditionalInfoColumns;
	protected List<LightTelecomNodeBeanExtended> lightTelecomNodeBeanExtendeds;
	
	public LightTelecomNodeBeanContextHolder() {
		super();
	}

	public LightTelecomNodeBeanContextHolder(List<String> catalogueAdditionalInfoColumns,List<String> neAdditionalInfoColumns,List<LightTelecomNodeBeanExtended> lightTelecomNodeBeanExtendeds) {
		super();
		this.catalogueAdditionalInfoColumns = catalogueAdditionalInfoColumns;
		this.neAdditionalInfoColumns = neAdditionalInfoColumns;
		this.lightTelecomNodeBeanExtendeds = lightTelecomNodeBeanExtendeds;
	}

	public List<String> getCatalogueAdditionalInfoColumns() {
		return catalogueAdditionalInfoColumns;
	}

	public void setCatalogueAdditionalInfoColumns(List<String> catalogueAdditionalInfoColumns) {
		this.catalogueAdditionalInfoColumns = catalogueAdditionalInfoColumns;
	}

	public List<String> getNeAdditionalInfoColumns() {
		return neAdditionalInfoColumns;
	}

	public void setNeAdditionalInfoColumns(List<String> nodeBeanAdditionalInfoColumns) {
		this.neAdditionalInfoColumns = nodeBeanAdditionalInfoColumns;
	}

	public List<LightTelecomNodeBeanExtended> getLightTelecomNodeBeanExtendeds() {
		return lightTelecomNodeBeanExtendeds;
	}

	public void setLightTelecomNodeBeanExtendeds(List<LightTelecomNodeBeanExtended> lightTelecomNodeBeanExtendeds) {
		this.lightTelecomNodeBeanExtendeds = lightTelecomNodeBeanExtendeds;
	}
	
	
	

}
