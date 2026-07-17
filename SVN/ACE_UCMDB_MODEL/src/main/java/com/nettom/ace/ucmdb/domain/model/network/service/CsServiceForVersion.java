package com.nettom.ace.ucmdb.domain.model.network.service;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NptObject;

@Entity(name = "CsServiceForVersion")
public class CsServiceForVersion extends ServiceForVersion implements NptObject<CsServiceForVersion> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private Boolean halfRateSupported;
	private String mobileType;
	private String trafficMapFile1800Mhz;
	private String trafficMapFile900Mhz;
	private String trafficMapFile3G;
	private String id;
	private String name;
	private String versionId;
	private Float trafficScaleFactor;
	private Float zBearerType;
	private String service4Network;
	
	// Constructors
	
	/** Default Constructor */
	public CsServiceForVersion() {
		super();
	}
	
	// Property accessors
	@Id
	@Column(name = "Service4VersionID", nullable = false)
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
//		if(name == null && getService4Network() != null && getService4Network().getService() != null)
//			return "/" + getService4Network().getService().getName();	
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "HalfRateSupported")
	public Boolean isHalfRateSupported() {
		return halfRateSupported;
	}
	
	public void setHalfRateSupported(Boolean halfRateSupported) {
		this.halfRateSupported = halfRateSupported;
	}
	
	@Column(name = "MobileType")
	public String getMobileType() {
		return mobileType;
	}
	
	public void setMobileType(String mobileType) {
		this.mobileType = mobileType;
	}
	
	@Column(name = "TrafficMapFile1800Mhz")
	public String getTrafficMapFile1800Mhz() {
		return trafficMapFile1800Mhz;
	}
	
	public void setTrafficMapFile1800Mhz(String trafficMapFile1800Mhz) {
		this.trafficMapFile1800Mhz = trafficMapFile1800Mhz;
	}
	
	@Column(name = "TrafficMapFile900Mhz")
	public String getTrafficMapFile900Mhz() {
		return trafficMapFile900Mhz;
	}
	
	public void setTrafficMapFile900Mhz(String trafficMapFile900Mhz) {
		this.trafficMapFile900Mhz = trafficMapFile900Mhz;
	}
	
	@Column(name = "TrafficMapFile3G")
	public String getTrafficMapFile3G() {
		return trafficMapFile3G;
	}
	
	public void setTrafficMapFile3G(String trafficMapFile3G) {
		this.trafficMapFile3G = trafficMapFile3G;
	}
	
	@Column(name = "TrafficScaleFactor")
	public Float getTrafficScaleFactor() {
		if(trafficScaleFactor != null)
			return trafficScaleFactor;		
		return 1f;
	}
	
	public void setTrafficScaleFactor(Float trafficScaleFactor) {
		this.trafficScaleFactor = trafficScaleFactor;
	}
	
	@Column(name = "zBearerType")
	public Float getzBearerType() {
		return zBearerType;
	}
	
	public void setzBearerType(Float zBearerType) {
		this.zBearerType = zBearerType;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "Service4NetworkID")
	@XmlIDREF
	public String getService4Network() {
		return service4Network;
	}
	
	public void setService4Network(String service4Network) {
		this.service4Network = service4Network;
	}
	
	@Override
	@Transient
	@XmlTransient
	public CsServiceForVersion getNptView() {
		return this;
	}
	
	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {		
		return getId();
	}
	
	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}
	
	@Override
	public String toString() {
		return getName();
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}
	
	@Override
	@Transient
	public String getNptName() {
		return getName();
	}
}