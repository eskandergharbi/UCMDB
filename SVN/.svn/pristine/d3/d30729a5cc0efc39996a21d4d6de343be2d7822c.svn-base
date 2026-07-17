package com.nettom.ace.ucmdb.domain.model.gis.LayerInfo;

import java.io.Serializable;

import javax.persistence.Column;

public class GisLayerInfoMapPK implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String userId;
	private String layerType;
	private String layerName;
	
	public GisLayerInfoMapPK()
	{
		super();
	}
	
	public GisLayerInfoMapPK(String userId, String layerType, String filename) {
		super();
		this.userId = userId;
		this.layerType = layerType;
		this.layerName = filename;
	}

	@Column(name = "UserID", nullable = false)
	public String getUserId() {
		return userId;
	}
	
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	@Column(name = "layerType", nullable = false)
	public String getLayerType() {
		return layerType;
	}
	
	public void setLayerType(String layerType) {
		this.layerType = layerType;
	}
	
	@Column(name = "layerName", nullable = false)
	public String getLayerName() {
		return layerName;
	}
	
	public void setLayerName(String layername) {
		this.layerName = layername;
	}
	
	@Override
	public int hashCode() {
		final int prime = 97;
		int result = 7;
		result = prime * result
				+ ((userId == null) ? 0 : userId.hashCode());
		result = prime * result + ((layerType == null) ? 0 : layerType.hashCode());
		result = prime * result + ((layerName == null) ? 0 : layerName.hashCode());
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
		GisLayerInfoMapPK other = (GisLayerInfoMapPK) obj;
		if (userId == null) {
			if (other.getUserId() != null)
				return false;
		} else if (!userId.equals(other.getUserId()))
			return false;
		if (layerType == null) {
			if (other.getLayerType() != null)
				return false;
		} else if (!layerType.equals(other.getLayerType()))
			return false;
		if (layerName == null) {
			if (other.getLayerName() != null)
				return false;
		} else if (!layerName.equals(other.getLayerName()))
			return false;
		return true;
	}
}
