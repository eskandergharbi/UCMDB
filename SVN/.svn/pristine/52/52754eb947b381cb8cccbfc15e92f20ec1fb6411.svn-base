package com.nettom.ace.ucmdb.domain.model.gis.LayerInfo;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;


public class GisLayerInfoMapItems implements Serializable {



	/**
	 * 
	 */
	private static final long serialVersionUID = -1271092527901001655L;
	private String layerType;
	private Map<String,GisLayerInfoMapValues> layerInfoMapValues = new HashMap<String,GisLayerInfoMapValues>();
	
	public GisLayerInfoMapItems() {
		
	}
	
	public GisLayerInfoMapItems(String name) {
		this.layerType = name;
	}

	public String getLayerType() {
		return layerType;
	}


	public void setLayerType(String name) {
		this.layerType = name;
	}


	public Map<String,GisLayerInfoMapValues> getLayerInfoMapValues() {
		return layerInfoMapValues;
	}

	public void setLayerInfoMapValues(Map<String,GisLayerInfoMapValues> layerInfoMapValues) {
		this.layerInfoMapValues = layerInfoMapValues;
	}

}
