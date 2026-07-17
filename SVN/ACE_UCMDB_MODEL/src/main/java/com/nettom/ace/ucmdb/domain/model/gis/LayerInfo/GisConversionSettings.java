package com.nettom.ace.ucmdb.domain.model.gis.LayerInfo;

import java.io.Serializable;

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
@Table(name = "GISCONVERSIONSETTINGS")
public class GisConversionSettings implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private byte[] conversionSettingsData;
	private GisConversionSettingsPK id;
	
	
	// Constructors
	/** Default Constructor */
	public GisConversionSettings() {
		this.id = new GisConversionSettingsPK();
	}

	/** Minimal Constructor */
	public GisConversionSettings(GisConversionSettingsPK id) {
		this.id = id;
	}

	// Property accessors
	@EmbeddedId
	public GisConversionSettingsPK getId() {
		return this.id;
	}

	public void setId(GisConversionSettingsPK id) {
		this.id = id;
	}

	@Column(name = "conversionSettingsData")
	public byte[] getConversionSettingsData() {
		return conversionSettingsData;
	}

	public void setConversionSettingsData(byte[] conversionSettingsData) {
		this.conversionSettingsData = conversionSettingsData;
	}
		
}
