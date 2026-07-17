package com.nettom.ace.ucmdb.domain.model.network;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author amallat
 */

@Entity
@Table(name = "CELLRADIOBANDWIDTH")
public class CellRadioBandwidth extends Followed{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	private String cell;
	private String channelBandwidth;
	public enum RadioBandType {DOWNLINK, UPLINK};
	private RadioBandType bandType;
	
	/** Default Constructor */
	public CellRadioBandwidth(){
		
	}
	
	// Property accessories
	@Id
	@Column(name = "cellRadioBandId", nullable = false)
	public String getId() {
		return this.id;
	}	

	@Column(name = "cellid", nullable = false)
	@XmlIDREF
	public String getCell() {
		return cell;
	}

	public void setCell(String cell) {
		this.cell = cell;
	}

	@Column(name = "bandwidthid", nullable = false)
	@XmlIDREF
	public String getRadioChannelBandwidth() {
		return channelBandwidth;
	}

	public void setRadioChannelBandwidth(String channelBandwidth) {
		this.channelBandwidth = channelBandwidth;
	}

	@Column(name = "BANDTYPE", nullable = false)
	@Enumerated(EnumType.STRING)
	public RadioBandType getBandType() {
		return bandType;
	}

	public void setBandType(RadioBandType type) {
		this.bandType = type;
	}
	
}
