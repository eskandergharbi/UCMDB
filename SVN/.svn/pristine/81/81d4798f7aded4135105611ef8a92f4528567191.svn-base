package com.nettom.ace.ucmdb.domain.model.gis.LayerInfo;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;


/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author amallat
 */

@Entity
@Table(name = "GISLAYERINFOMAP")
public class GisLayerInfoMap implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private byte[] layerData;
	private GisLayerInfoMapPK id;
	private Date importDate;
	private boolean isVisible = false;
	
	public GisLayerInfoMap()
	{
		
	}
	
	public GisLayerInfoMap(GisLayerInfoMapPK id)
	{
		this.id = id;
	}
	
	
	@EmbeddedId
	public GisLayerInfoMapPK getId() {
		return id;
	}
	
	public void setId(GisLayerInfoMapPK id) {
		this.id = id;
	}
			
	@Column(name = "layerData")
	public byte[] getLayerData() {
		return layerData;
	}
	
	public void setLayerData(byte[] layerData) {
		this.layerData = layerData;
	}

	@Column(name = "ImportDate")
	public Date getImportDate() {
		return importDate;
	}

	public void setImportDate(Date importDate) {
		this.importDate = importDate;
	}

	@Column(name = "IsVisible")
	public boolean getIsVisible() {
		return isVisible;
	}

	public void setIsVisible(boolean isVisible) {
		this.isVisible = isVisible;
	}
}
