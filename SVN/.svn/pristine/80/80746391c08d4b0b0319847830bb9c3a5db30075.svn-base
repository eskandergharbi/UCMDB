package com.nettom.ace.ucmdb.domain.model.network;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

public interface TelecomNodeBean<T extends Followed> extends NptObject<T>, EntryBeanWithType,EntryOnSite<Site>,IElementWithAdditionalInfo ,IElementWithName {
	
	 
	 
	PossibleNodeType getNeType();
	default String getActualNeType(){
			return getNeType().toString();
	}
	void setNeType(PossibleNodeType nodeType);
	 
	
	String getVersionId();
	String getSite();
	void setSite(String nodeSite);
	String getObjectId();
	void setObjectId(String objectId);
	TelecomNodeBean<?> copy();
	Boolean isPseudoWNode();
	String getExternalCode();
	String getNetStatus();
	void setNetStatus(String netStatus);
	Boolean isRoutingTableEnabled();
	PointElementType getFollowedElmentType();
	String getSubNetStatus();
	void setSubNetStatus(String subNetStatus);
 	Object cloneTelNode();
	String getCatalogType();
	 
	 
	
	 //************* Default implementation 
	 
	default String getElementNodeId() { return null;}
	default void setElementNodeId(String eni) {}
	
	
	default void setRouteL1LinkIDsSeparatedwithColon(String routeL1LinkIDsSeparatedwithColon) {}
	default String getRouteL1LinkIDsSeparatedwithColon() { return "";}
	
	
	default Float getPowerThreshold() { return 0f; }
	default void setPowerThreshold(Float powerThreshold) { }
	
	default Float getTotalPower() { return 0f; }	
	default void setTotalPower(Float totalPower) {}
	
	
	default Boolean getTunnelNode() { return false; }
	default void setTunnelNode(Boolean isTunnelNode){}

	
	@SuppressWarnings("rawtypes")
	default List<? extends Node> getRoutingPieces() { return new ArrayList<>(); }	
	default boolean getLsp_aware() { return false; }
	default boolean getPw_aware() {	return false; }
	default String getRealObject() { return this.getID_NPT(); }
	default String getElementId() { return getID_NPT(); }
	default String getElementName() { return getNptName(); }
	default VCMapping getEthVCMapping() { return null; }
	default ManufacturerValue getManufacturer() {	return ManufacturerValue.UNKNOWN;}
	default Boolean hasGenericModel() { return true; }
	default Boolean hasBloackBoxModel() { return false; }
	default String getOperator() { return null; }
	default void setOperator(Operator operator) { }
	
	
	default boolean hasRoute() {		
		if(getRouteL1LinkIDsSeparatedwithColon() != null && !getRouteL1LinkIDsSeparatedwithColon().isEmpty())
			return true;		
		return false;
	}
	
	default String getNeExchange() {
		
		return "";
	}

	default String getDefaultBoardType() {
	 		return null;
	}
		
}