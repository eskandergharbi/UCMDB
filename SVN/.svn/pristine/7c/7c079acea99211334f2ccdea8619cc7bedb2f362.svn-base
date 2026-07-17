package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

    /**
     * amallat
     */
@Entity
@Table(name = "RADIOANTENNABAND")
public class RadioAntennaBand extends Followed {
	

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Float electricalDownTilt;
	private String radioAntenna;
	private String radioBand;
	private String versionId;
	
	// Constructors
	/**
	 * Default constructor
	 */
	public RadioAntennaBand() {
		
	}
	
	/**
	 * Constructor with id
	 * 
	 * @param id
	 */
	public RadioAntennaBand(String id) {
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "RadioAntennaBandId", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "electricalDownTilt")
	public Float getElectricalDownTilt() {
		return electricalDownTilt;
	}
	
	public void setElectricalDownTilt(Float electricalDownTilt) {
		this.electricalDownTilt = electricalDownTilt;
	}
	
	@Column(name = "RadioAntennaId", nullable = false)
	@XmlIDREF
	public String getRadioAntenna() {
		return radioAntenna;
	}
	
	public void setRadioAntenna(String radioAntenna) {
		this.radioAntenna = radioAntenna;
	}

	@Column(name = "RadioBandId", nullable = false)
	@XmlIDREF
	public String getRadioBand() {
		return radioBand;
	}

	public void setRadioBand(String radioBand) {
		this.radioBand = radioBand;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	public boolean equals(Object o){
		
		if(o instanceof RadioAntennaBand){
			RadioAntennaBand object = (RadioAntennaBand) o; 
			if(object.getRadioAntenna().equals(this.radioAntenna) && object.getRadioBand().equals(radioBand) &&  object.getVersionId().equals(versionId))
				return true;
		}
		
		return false;
		
	}
	
	@Override
	public int hashCode() {
	      return this.radioAntenna.hashCode() + this.radioBand.hashCode() ;
	}
	
}
