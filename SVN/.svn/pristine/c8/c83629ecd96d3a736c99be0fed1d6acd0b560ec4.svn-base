package com.nettom.ace.ucmdb.domain.model.dto;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public class CreateNodeInput implements Serializable{

	private static final long serialVersionUID = 5907717828495626850L;
	
	private String id;
	private String neObjectId;
	private String neName;
	private String siteObjectId;
	private PossibleNodeType neType;
	private Integer categoryId;
	private String description;
	private String neModel;
	
	public CreateNodeInput(){
		
	}
	public CreateNodeInput(String neObjectId, String neName, String siteObjectId, PossibleNodeType neType,Integer categoryId,String description) {
		super();
		this.neObjectId = neObjectId;
		this.neName = neName;
		this.siteObjectId = siteObjectId;
		this.neType = neType;
		this.categoryId=categoryId;
		this.description=description;
	}

	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getNeObjectId() {
		return neObjectId;
	}

	public void setNeObjectId(String neObjectId) {
		this.neObjectId = neObjectId;
	}

	public String getNeName() {
		return neName;
	}

	public void setNeName(String neName) {
		this.neName = neName;
	}

	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	public PossibleNodeType getNeType() {
		return neType;
	}

	public void setNeType(PossibleNodeType neType) {
		this.neType = neType;
	}	
	
	public Integer getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getNeModel() {
		return neModel;
	}
	
	public void setNeModel(String neModel) {
		this.neModel = neModel;
	}
}