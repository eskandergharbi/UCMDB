package com.nettom.ace.ucmdb.domain.model.gis.LayerInfo;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class UserLayerInfoMapComponents implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String userId;
	private Map<String,GisLayerInfoMapItems> layerInfoMapItems = new HashMap<String,GisLayerInfoMapItems>();
	
	public UserLayerInfoMapComponents()
	{
		
	}
	
	public UserLayerInfoMapComponents(String userId) {
		this.userId = userId;
	}
	
	public String getUserId() {
		return userId;
	}
	
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	public Map<String,GisLayerInfoMapItems> getLayerInfoMapItems() {
		return layerInfoMapItems;
	}
	
	public void setLayerInfoMapItems(Map<String,GisLayerInfoMapItems> layerSettings) {
		this.layerInfoMapItems = layerSettings;
	}
}
