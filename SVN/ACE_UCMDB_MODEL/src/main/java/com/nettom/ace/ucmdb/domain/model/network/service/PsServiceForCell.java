package com.nettom.ace.ucmdb.domain.model.network.service;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

@Entity
@Table(name = "PSSERVICEFORCELL")
public class PsServiceForCell extends ServiceForCell {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private Float trafficBpsAverage;
	private Float unscaledTraffic;
	
	// Constructors
	
	/** Default Constructor */
	public PsServiceForCell() {
		super();
	}
	
	/** Minimal Constructor */
	public PsServiceForCell(String id) {
		super(id);
	}
	
	// Property accessors
	@Id
	@Column(name = "PsServiceID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "TrafficBpsAverage")
	public Float getTrafficBpsAverage() {
		return trafficBpsAverage;
	}
	
	public void setTrafficBpsAverage(Float trafficBpsAverage) {
		this.trafficBpsAverage = trafficBpsAverage;
	}
	
	@Column(name = "UnscaledTraffic")
	public Float getUnscaledTraffic() {
		return unscaledTraffic;
	}
	
	public void setUnscaledTraffic(Float unscaledTraffic) {
		this.unscaledTraffic = unscaledTraffic;
	}
	
	@JoinColumn(name = "Service4VersionID")
	@XmlIDREF
	public String getService4Version() {
		return service4Version;
	}
	
	public void setService4Version(String service4Version) {
		this.service4Version = service4Version;
	}
	
	@JoinColumn(name = "GsmCellID")
	@XmlIDREF
	public String getGsmCell() {
		return gsmCell;
	}
	
	public void setGsmCell(String gsmCell) {
		this.gsmCell = gsmCell;
	}
	
	@JoinColumn(name = "ThreeGCellID")
	@XmlIDREF
	public String getThreeGCell() {
		return threeGCell;
	}
	
	public void setThreeGCell(String threeGCell) {
		this.threeGCell = threeGCell;
	}

//	@Transient
//	@XmlTransient
//	public Cell getCell() {
//		Cell result = getGsmCell();
//		if(result == null)
//			result = getThreeGCell();
//		return result;
//	}
//	
//	@Transient
//	@XmlTransient
//	public String getDisplayName() {
//		return getCell().getName() + "/" + getService4Version().getService4Network().getService().getName();
//	}
//
//	
//	@Transient
//	@XmlTransient
//	public float getCalcUnscaledTraffic() {
//		return NullableNumberUtils.getFloat(getUnscaledTraffic(), 0f);
//	}
//	
//	@Transient
//	@XmlTransient
//	public float getCalcTrafficBpsAverage() {
//		return getCalcUnscaledTraffic() * getService4Version().getTrafficScaleFactor() * getCell().getScaleFactor();
//	}
//	
//	@Override
//	public String toString() {
//		return getDisplayName();
//	}

}
