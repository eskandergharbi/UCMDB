package com.nettom.ace.ucmdb.domain.dto;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.LightNptObject;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;

public class LightTelecomNodeBean extends LightNptObject {

	/**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    private String typeId;
	private List<String> groupLabels;
	private Operator operator;
	
	private String zone;
	private String region;
	private String Manufacturer;
	private String typeName;
	private String modelName;
    private Enum<?> typeCategory; 	
    private String exchange;
    private String code;
    private String parentId;
	
    

    
	public LightTelecomNodeBean(String id) {
		super(id);
	}
	
	public LightTelecomNodeBean(String id, String name, PossibleNodeType nodeType) {
		super(id, name, nodeType);
	}
	
	public LightTelecomNodeBean(String id, String name,String typeId,PossibleNodeType nodeType) {
		super(id,name,nodeType);
		this.typeId=typeId;
			
	}
	
	public LightTelecomNodeBean(String id, String name,String typeId,List<String> groupLabels, PossibleNodeType nodeType) {
		this(id,name,typeId,nodeType);
		this.groupLabels=groupLabels;
		
	}
	
	public LightTelecomNodeBean(String id, String name,String typeId,Operator operator, PossibleNodeType nodeType) {
		this(id,name,typeId,nodeType);
		this.operator=operator;
		
	}
	
	public LightTelecomNodeBean(String id, String name,String typeId,Operator operator,List<String> groupLabels, PossibleNodeType nodeType) {
		this(id,name,typeId,nodeType);
		this.operator=operator;
		this.groupLabels=groupLabels;
		
	}
	
	public LightTelecomNodeBean(String id,String objectId, String name, String typeId, Operator operator,
			List<String> groupLabels, PossibleNodeType nodeType, String parentId,String siteId,
			Enum<?> typeCategory,String typeName, String modelName) {
		this(id,name,typeId,nodeType);
		this.setObjectId(objectId);
		this.operator=operator;
		this.groupLabels=groupLabels;
		this.setParentId(parentId);
		this.setSiteId(siteId);
		this.setTypeCategory(typeCategory);
		this.typeName=typeName;
		this.modelName=modelName;
	}

	public String getTypeId() {
    	return typeId;
    }

	public void setTypeId(String typeId) {
    	this.typeId = typeId;
    }

	public List<String> getGroupLabels() {
    	return groupLabels;
    }

	public void setGroupLabels(List<String> groupLabels) {
    	this.groupLabels = groupLabels;
    }


	public Operator getOperator() {
    	return operator;
    }


	public void setOperator(Operator operator) {
    	this.operator = operator;
    }
	
	public String getZone() {
		return zone;
	}

	public String getRegion() {
		return region;
	}

	public String getManufacturer() {
		return Manufacturer;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public void setManufacturer(String manufacturer) {
		Manufacturer = manufacturer;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}
	

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
	}

	public Enum<?> getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(Enum<?> typeCategory) {
		this.typeCategory = typeCategory;
	}
	
	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getActualNeType() {
		if(typeCategory!=null) 
			return typeCategory.toString();
		if(getNodeType()!=null){
			return getNodeType().toString();
		}
		return null;
	}

	@Override
	public boolean equals(Object o) {
		
		if(!(o instanceof LightTelecomNodeBean))
			return false;
		
		LightTelecomNodeBean other = (LightTelecomNodeBean) o;
		return other.getID_NPT().equals(this.getID_NPT());
	}
	
	
	/*public static LightTelecomNodeBean fromTelecomNodeBean(TelecomNodeBean<?> bean){
		String modelName=null;
		String catalogId=null;
		String typeName=null;
		if(bean.getCatalogType()!=null){
			catalogId=bean.getCatalogType().getId();
			modelName=bean.getCatalogType().getModel();
			typeName=bean.getCatalogType().getName();
		}
		return new LightTelecomNodeBean(bean.getID_NPT(),bean.getObjectId(), bean.getElementName(),
				catalogId, bean.getOperator(), bean.getGroupLabels(), bean.getNeType(),
				bean.getSite()!=null?bean.getSite().getId():null,
						bean.getParentTelecomComponent() != null ? bean.getParentTelecomComponent().getID_NPT() : null,
								bean.getTypeCategory(),typeName,modelName);
	}*/

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}
	
	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	@Override
	public String getDisplayName() {
		
		String displayName =  "[name: " + getName() + "] [ID: " + getObjectId() + "]";
		
		if(exchange != null && !exchange.trim().isEmpty())
			displayName += " [Exchange:" + exchange + "]";
		
		return displayName;
	}
}	