package com.nettom.ace.ucmdb.domain.model.gis.LayerInfo;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class GisLayerInfoMapValues implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String layerName;
	
	private Map<String, GisLayerInfoMap> layerInfoMaps = new HashMap<String, GisLayerInfoMap>();
	
	public GisLayerInfoMapValues(String layerName)
	{
		this.layerName = layerName;
	}

	
	public String getLayerName() {
		return layerName;
	}


	public void setLayerName(String layerName) {
		this.layerName = layerName;
	}


	public Map<String, GisLayerInfoMap> getLayerInfoMaps() {
		return layerInfoMaps;
	}

	public void setLayerInfoMaps(Map<String, GisLayerInfoMap> layerInfoMapValues) {
		this.layerInfoMaps = layerInfoMapValues;
	}
	
	
}
