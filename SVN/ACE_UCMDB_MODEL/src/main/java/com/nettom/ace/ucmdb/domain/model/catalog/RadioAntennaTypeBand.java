package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.network.RadioFreqChannelNum;

@Entity
@Table(name = "RADIOANTENNATYPEBAND")
public class RadioAntennaTypeBand extends NepObject {
	private static final long serialVersionUID = -6190989230650084678L;
	
	private RadioFreqChannelNum radioFreqChannelNum;// Band
	
	private boolean supportElecTilt = false;// support of electrical tilt
//	private boolean supportElecDownTitl = false;// support of electrical down tilt
	
//	private Integer electricalDownTitl;// between 0 and 90 if supportElecTilt is true
	
	private Float minFrequencyRange;
	private Float maxFrequencyRange;
	private Float firstSideLobe;
	private Float hBeamWidth;
	private Float VBeamWidth;
	private Float gain;
	
	private BandTechnology bandTechnology;
	
	private String radioAntennaType;
	
	/**
	 * Default constructor
	 */
	public RadioAntennaTypeBand() {
		
	}
	
	/**
	 * Constructor with id
	 * 
	 * @param id
	 */
	public RadioAntennaTypeBand(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name = "AntennaBand_id", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "minFrequencyRange")
	public Float getMinFrequencyRange() {
		return minFrequencyRange;
	}
	
	@Column(name = "maxFrequencyRange")
	public Float getMaxFrequencyRange() {
		return maxFrequencyRange;
	}
	
	@Column(name = "supportElecTilt")
	public boolean isSupportElecTilt() {
		return supportElecTilt;
	}
	
//	@Column(name = "supportElecDownTitl")
//	public boolean isSupportElecDownTitl() {
//		return supportElecDownTitl;
//	}
	
	@Column(name = "FirstSideLobe")
	public Float getFirstSideLobe() {
		return firstSideLobe;
	}
	
//	@Column(name = "electricalDownTitl")
//	public Integer getElectricalDownTitl() {
//		return electricalDownTitl;
//	}
	
	@Column(name = "hBeamWidth")
	public Float getHBeamWidth() {
		return hBeamWidth;
	}
	
	@Column(name = "VBeamWidth")
	public Float getVBeamWidth() {
		return VBeamWidth;
	}
	
	@Column(name = "gain")
	public Float getGain() {
		return gain;
	}
	
	public void setMinFrequencyRange(Float minFrequencyRange) {
		this.minFrequencyRange = minFrequencyRange;
	}
	
	public void setMaxFrequencyRange(Float maxFrequencyRange) {
		this.maxFrequencyRange = maxFrequencyRange;
	}
	
	public void setSupportElecTilt(boolean supportElecTilt) {
		this.supportElecTilt = supportElecTilt;
	}
	
//	public void setSupportElecDownTitl(boolean supportElecDownTitl) {
//		this.supportElecDownTitl = supportElecDownTitl;
//	}
	
	public void setFirstSideLobe(Float firstSideLobe) {
		this.firstSideLobe = firstSideLobe;
	}
	
//	public void setElectricalDownTitl(Integer electricalDownTitl) {
//		this.electricalDownTitl = electricalDownTitl;
//	}
	
	public void setHBeamWidth(Float hBeamWidth) {
		this.hBeamWidth = hBeamWidth;
	}
	
	public void setVBeamWidth(Float vBeamWidth) {
		VBeamWidth = vBeamWidth;
	}
	
	public void setGain(Float gain) {
		this.gain = gain;
	}
	
	@Transient
	@JoinColumn(name = "radioantennatype_id", nullable = false)
	public String getRadioAntennaType() {
		return radioAntennaType;
	}
	
	@Transient
	public void setRadioAntennaType(String radioAntennaType) {
		this.radioAntennaType = radioAntennaType;
	}
	
	
	@Column(name = "bandTechnology")
	@Enumerated(EnumType.STRING)
	public BandTechnology getBandTechnology() {
		return bandTechnology;
	}

	public void setBandTechnology(BandTechnology bandTechnology) {
		this.bandTechnology = bandTechnology;
	}
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "radioFreqChannelNum")
	public RadioFreqChannelNum getRadioFreqChannelNum() {
		return radioFreqChannelNum;
	}

	public void setRadioFreqChannelNum(RadioFreqChannelNum radioFreqChannelNum) {
		this.radioFreqChannelNum = radioFreqChannelNum;
	}
	
	public enum BandTechnology {
		TwoGBand, ThreeGBand, FourGBand;
		
		public String toString() {
			switch (this)
			{
				case TwoGBand:
					return "2G Bands";
				case ThreeGBand:
					return "3G Bands";
				case FourGBand:
					return "4G Bands";
				default:
					break;
			}
			return super.toString();
			
		}
	
		public static BandTechnology valueOfBand(String value)
		{
			if(value != null)
			{
				if(value.equalsIgnoreCase(TwoGBand.toString()))
					return TwoGBand;
				else if(value.equalsIgnoreCase(ThreeGBand.toString()))
					return ThreeGBand;
				else if(value.equalsIgnoreCase(FourGBand.toString()))
					return FourGBand;
			}
			return null;
		}
	}

	
}