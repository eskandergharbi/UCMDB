package com.nettom.ace.ucmdb.domain.model.gis.LayerInfo;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;



public class GisConversionSettingsPK implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static enum GisSettingsType{
		SYMBOL,COLOR,SIZE,DISPLAY;
	}
	
	private String userId;
	private PointElementType layerType;
	private GisSettingsType type;
	
	public GisConversionSettingsPK()
	{
		super();
	}

	public GisConversionSettingsPK(String userId, PointElementType layerType, GisSettingsType type) {
		super();
		this.userId = userId;
		this.layerType = layerType;
		this.type = type;
	}
	
	@Column(name = "UserID", nullable = false)
	public String getUserId() {
		return userId;
	}
	
	public void setUserId(String user) {
		this.userId = user;
	}
	
	@Column(name = "layerType", nullable = false)
	@Enumerated(EnumType.STRING)
	public PointElementType getLayerType() {
		return layerType;
	}
	
	public void setLayerType(PointElementType layerType) {
		this.layerType = layerType;
	}
	
	@Column(name = "settingsType", nullable = false)
	@Enumerated(EnumType.STRING)
	public GisSettingsType getGisConversionType() {
		return type;
	}
	
	public void setGisConversionType(GisSettingsType type) {
		this.type = type;
	}

	@Override
	public int hashCode() {
		final int prime = 97;
		int result = 7;
		result = prime * result
				+ ((userId == null) ? 0 : userId.hashCode());
		result = prime * result + ((layerType == null) ? 0 : layerType.hashCode());
		result = prime * result + ((type == null) ? 0 : type.hashCode());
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
		GisConversionSettingsPK other = (GisConversionSettingsPK) obj;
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
		if (type == null) {
			if (other.getGisConversionType() != null)
				return false;
		} else if (!type.equals(other.getGisConversionType()))
			return false;
		return true;
	}
}
