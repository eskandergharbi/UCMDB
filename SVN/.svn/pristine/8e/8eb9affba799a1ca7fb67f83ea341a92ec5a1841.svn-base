package com.nettom.ace.ucmdb.domain.model;

import java.io.Serializable;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.YesNoOption;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;



public class CustomNeDetails implements Serializable {
	

	private static final long serialVersionUID = -3436358445827882091L;
	private String name;
	private String id;
	private String objectId;
	private PossibleNodeType type;
	private String vendor;
	private Boolean monitored;
	
	public CustomNeDetails() {
		
	}
	
	public CustomNeDetails(String name){
		this.name=name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getObjectId() {
		return objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	public PossibleNodeType getType() {
		return type;
	}
	
	public void setType(PossibleNodeType type) {
		this.type = type;
	}
	
	public String getVendor() {
		return vendor;
	}
	
	public void setVendor(String vendor) {
		this.vendor = vendor;
	}
	
	public Boolean getMonitored() {
		return monitored;
	}
	
	public void setMonitored(Boolean monitored) {
		this.monitored = monitored;
	}
	
	public String toString() {
		return name;
	}
	
	public String getMonitoredValue(){
		if (monitored!=null && monitored)
			return YesNoOption.Yes.toString();

		else
			return YesNoOption.No.toString();
	}
	
	public static CustomNeDetails convertToCustomNeDetails(InvNode node, String vendor,Map<String, ElementAdditionalInfo> addtionalInfoMap) {
		CustomNeDetails result = new CustomNeDetails();
		result.setName(node.getName());
		result.setId(node.getId());
		result.setObjectId(node.getObjectId());
	//	result.setMonitored(NptUtils.parseBoolean(ElementAdditionalInfo.geElementAdditionalInfoValueByAttributeName(addtionalInfoMap, CustomizableAttributesConstants.NE_ATTIBUTE_MONITORED)));
		result.setVendor(vendor);
		result.setType(node.getNodeType());
		return result;
		
	}
	
	public static CustomNeDetails convertToCustomNeDetails(InvNode node, String vendor) {
		CustomNeDetails result = new CustomNeDetails();
		result.setName(node.getName());
		result.setId(node.getId());
		result.setObjectId(node.getObjectId());
		result.setVendor(vendor);
		result.setType(node.getNodeType());
		return result;
		
	}
	
}
