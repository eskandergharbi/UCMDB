package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public class LightServiceTypeEquipmentType implements Serializable{
	private static final long serialVersionUID = -1971876127332777866L;
	private PossibleNodeType nodeType;
	private String typeCategory;
	
	
	public LightServiceTypeEquipmentType() {
		super();
	}

	public LightServiceTypeEquipmentType(PossibleNodeType nodeType, String typeCategory) {
		super();
		this.nodeType = nodeType;
		this.typeCategory = typeCategory;
	}

	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((nodeType == null) ? 0 : nodeType.hashCode());
		result = prime * result + ((typeCategory == null) ? 0 : typeCategory.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		LightServiceTypeEquipmentType other = (LightServiceTypeEquipmentType) obj;
		if (nodeType != other.nodeType)
			return false;
		if (typeCategory == null) {
			if (other.typeCategory != null)
				return false;
		} else if (!typeCategory.equals(other.typeCategory))
			return false;
		return true;
	}

	@Override
	public String toString() {
		if(this.typeCategory !=null){
			return typeCategory;
		}
		if(nodeType != null)
			return nodeType.name();
		return "";
	}
	
	public static String getEquipmentTypeAsString(Enum<?>typeCategory,PossibleNodeType nodeType) {
		if(typeCategory !=null){
			return typeCategory.name();
		}
		if(nodeType != null)
			return nodeType.name();
		return "";
	}
	
	
	public LightServiceTypeEquipmentType clone(){
		return new LightServiceTypeEquipmentType(nodeType,typeCategory);
	}
}
