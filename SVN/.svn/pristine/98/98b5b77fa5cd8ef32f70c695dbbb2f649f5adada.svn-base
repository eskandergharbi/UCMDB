package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.common.sla.SlaCategory;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaConfiguration;

public class LightSlaConfiguration implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8739641773287209726L;
	
	private String id;
	private SlaCategory category;
	
	public LightSlaConfiguration(){
		this(null, null);
	}
	
	public LightSlaConfiguration(String id, SlaCategory category) {
		super();
		this.id = id;
		this.category = category;
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public SlaCategory getCategory() {
		return category;
	}
	public void setCategory(SlaCategory category) {
		this.category = category;
	}

	@Override
	public String toString() {
		if(category!=null)
			return category.toString();
		return "";
	}
	public static  LightSlaConfiguration getDefaultValue(List<LightSlaConfiguration> lightSlaConfigurationList){
		if(lightSlaConfigurationList==null)
			return null;
		for (LightSlaConfiguration lightSlaConfiguration : lightSlaConfigurationList) {
			if( lightSlaConfiguration.getCategory()!=null && SlaCategory.Bronze.toString().equalsIgnoreCase(lightSlaConfiguration.getCategory().name())){
				return lightSlaConfiguration;
			}
		}
		return null;	
	}
	
	
	public SlaConfiguration toSlaConfiguration(){
		return new SlaConfiguration(id, category);
	}
	
	

}
