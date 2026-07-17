package com.nettom.ace.ucmdb.domain.dto;


import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;


public class LightTelecomNodeBeanExtended extends LightTelecomNodeBean {
	private static final long serialVersionUID = -4393189214614094353L;
	
	protected List<String>catalogueAdditionalInfo;
	protected List<String>neAdditionalInfo;
	protected String siteName;



	public LightTelecomNodeBeanExtended(String id) {
		super(id);
	}

	public LightTelecomNodeBeanExtended(String id,String objectId, String name, PossibleNodeType nodeType) {
		super(id, name, nodeType);
		this.setObjectId(objectId);
	}
	
	public LightTelecomNodeBeanExtended(String id, String name, String typeId, Operator operator,List<String> groupLabels, PossibleNodeType nodeType,String zone,String region,String siteId,String objId,String typeName,String manufacturer,Enum<?> typeCategory) {
		super(id, name, typeId, operator, groupLabels, nodeType);
		catalogueAdditionalInfo= new ArrayList<String>();
		neAdditionalInfo= new ArrayList<String>();
		this.setZone(zone);
		this.setRegion(region);
		this.setSiteId(siteId);
		this.setObjectId(objId);
		this.setTypeName(typeName);
		this.setManufacturer(manufacturer);
		this.setTypeCategory(typeCategory);
	}
	
	public LightTelecomNodeBeanExtended(String id, String name,String objectId, String typeId, Operator operator,
			List<String> groupLabels, PossibleNodeType nodeType, String parentId,String siteId,
			Enum<?> typeCategory,String typeName, String modelName) {
		super(id,objectId, name, typeId, operator, groupLabels, nodeType, parentId, siteId, typeCategory, typeName, modelName);
	}

	public List<String> getCatalogueAdditionalInfo() {
		return catalogueAdditionalInfo;
	}

	public void setCatalogueAdditionalInfo(List<String> catalogueAdditionalInfo) {
		this.catalogueAdditionalInfo = catalogueAdditionalInfo;
	}

	public List<String> getNeAdditionalInfo() {
		return neAdditionalInfo;
	}

	public void setNeAdditionalInfo(List<String> nodeBeanAdditionalInfo) {
		this.neAdditionalInfo = nodeBeanAdditionalInfo;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	
		
}
