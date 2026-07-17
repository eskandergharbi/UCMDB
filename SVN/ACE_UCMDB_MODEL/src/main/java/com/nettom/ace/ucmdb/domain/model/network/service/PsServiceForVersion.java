package com.nettom.ace.ucmdb.domain.model.network.service;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NptObject;

@Entity(name = "PsServiceForVersion")
public class PsServiceForVersion extends ServiceForVersion implements NptObject<PsServiceForVersion> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private String twoGMobileType;
	private String threeGMobileType;
	private Float bitRateToGuarantee;
	private Float category1and2TrafficPercentage;
	private Float category3and4TrafficPercentage;
	private Float category5and6TrafficPercentage;
	private Float category7and8TrafficPercentage;
	private Float category9TrafficPercentage;
	private Float category10TrafficPercentage;
	private Float category11TrafficPercentage;
	private Float category12TrafficPercentage;
	private Float category13TrafficPercentage;
	private Boolean guaranteedBitRate;
	private Long multiSlotCapability;
	private Float targetFER;
	private String trafficMapFile1800Mhz;
	private String trafficMapFile3G;
	private String trafficMapFile900Mhz;
	private Float trafficScaleFactor;
	private Long zBearerType;
	private Long servicePriority;
	private Float trafficMapTotalTrafficBps;
	
	private Float category14TrafficPercentage;
	
	private String id;
	private String name;
	private String versionId;
	private String service4Network;
	
	// Constructors
	
	/** Default Constructor */
	public PsServiceForVersion() {
		super();
	}
	
	// Property accessors
	@Id
	@Column(name = "Service4VersionID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
//		if(name == null && getService4Network() != null && getService4Network().getService() != null)
//			return "/" + getService4Network().getService().getName();	
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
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
	
	@Column(name = "TwoGMobileType")
	public String getTwoGMobileType() {
		return twoGMobileType;
	}
	
	public void setTwoGMobileType(String twoGMobileType) {
		this.twoGMobileType = twoGMobileType;
	}
	
	@Column(name = "ThreeGMobileType")
	public String getThreeGMobileType() {
		return threeGMobileType;
	}
	
	public void setThreeGMobileType(String threeGMobileType) {
		this.threeGMobileType = threeGMobileType;
	}
	
	@Column(name = "BitRateToGuarantee")
	public Float getBitRateToGuarantee() {
		return bitRateToGuarantee;
	}
	
	public void setBitRateToGuarantee(Float bitRateToGuarantee) {
		this.bitRateToGuarantee = bitRateToGuarantee;
	}
	
	@Column(name = "Category1and2TrafficPercentage")
	public Float getCategory1and2TrafficPercentage() {
		return category1and2TrafficPercentage;
	}
	
	public void setCategory1and2TrafficPercentage(Float category1and2TrafficPercentage) {
		this.category1and2TrafficPercentage = category1and2TrafficPercentage;
	}
	
	@Column(name = "Category3and4TrafficPercentage")
	public Float getCategory3and4TrafficPercentage() {
		return category3and4TrafficPercentage;
	}
	
	public void setCategory3and4TrafficPercentage(Float category3and4TrafficPercentage) {
		this.category3and4TrafficPercentage = category3and4TrafficPercentage;
	}
	
	@Column(name = "Category5and6TrafficPercentage")
	public Float getCategory5and6TrafficPercentage() {
		return category5and6TrafficPercentage;
	}
	
	public void setCategory5and6TrafficPercentage(Float category5and6TrafficPercentage) {
		this.category5and6TrafficPercentage = category5and6TrafficPercentage;
	}
	
	@Column(name = "Category7and8TrafficPercentage")
	public Float getCategory7and8TrafficPercentage() {
		return category7and8TrafficPercentage;
	}
	
	public void setCategory7and8TrafficPercentage(Float category7and8TrafficPercentage) {
		this.category7and8TrafficPercentage = category7and8TrafficPercentage;
	}
	
	@Column(name = "Category9TrafficPercentage")
	public Float getCategory9TrafficPercentage() {
		return category9TrafficPercentage;
	}
	
	public void setCategory9TrafficPercentage(Float category9TrafficPercentage) {
		this.category9TrafficPercentage = category9TrafficPercentage;
	}
	
	@Column(name = "Category10TrafficPercentage")
	public Float getCategory10TrafficPercentage() {
		return category10TrafficPercentage;
	}
	
	public void setCategory10TrafficPercentage(Float category10TrafficPercentage) {
		this.category10TrafficPercentage = category10TrafficPercentage;
	}
	
	@Column(name = "Category11TrafficPercentage")
	public Float getCategory11TrafficPercentage() {
		return category11TrafficPercentage;
	}
	
	public void setCategory11TrafficPercentage(Float category11TrafficPercentage) {
		this.category11TrafficPercentage = category11TrafficPercentage;
	}
	
	@Column(name = "Category12TrafficPercentage")
	public Float getCategory12TrafficPercentage() {
		return category12TrafficPercentage;
	}
	
	public void setCategory12TrafficPercentage(Float category12TrafficPercentage) {
		this.category12TrafficPercentage = category12TrafficPercentage;
	}
	
	@Column(name = "Category13TrafficPercentage")
	public Float getCategory13TrafficPercentage() {
		return category13TrafficPercentage;
	}
	
	public void setCategory13TrafficPercentage(Float category13TrafficPercentage) {
		this.category13TrafficPercentage = category13TrafficPercentage;
	}
	
	@Column(name = "GuaranteedBitRate")
	public Boolean isGuaranteedBitRate() {
		if(guaranteedBitRate == null)
			return false;
		return guaranteedBitRate;
	}
	
	public void setGuaranteedBitRate(Boolean guaranteedBitRate) {
		this.guaranteedBitRate = guaranteedBitRate;
	}
	
	@Column(name = "MultiSlotCapability")
	public Long getMultiSlotCapability() {
		return multiSlotCapability;
	}
	
	public void setMultiSlotCapability(Long multiSlotCapability) {
		this.multiSlotCapability = multiSlotCapability;
	}
	
	@Column(name = "TargetFER")
	public Float getTargetFER() {
		if(targetFER == null)
			return 0.1F;
		return targetFER;
	}
	
	public void setTargetFER(Float targetFER) {
		this.targetFER = targetFER;
	}
	
	@Column(name = "TrafficMapFile1800Mhz")
	public String getTrafficMapFile1800Mhz() {
		return trafficMapFile1800Mhz;
	}
	
	public void setTrafficMapFile1800Mhz(String trafficMapFile1800Mhz) {
		this.trafficMapFile1800Mhz = trafficMapFile1800Mhz;
	}
	
	@Column(name = "TrafficMapFile3G")
	public String getTrafficMapFile3G() {
		return trafficMapFile3G;
	}
	
	public void setTrafficMapFile3G(String trafficMapFile3G) {
		this.trafficMapFile3G = trafficMapFile3G;
	}
	
	@Column(name = "TrafficMapFile900Mhz")
	public String getTrafficMapFile900Mhz() {
		return trafficMapFile900Mhz;
	}
	
	public void setTrafficMapFile900Mhz(String trafficMapFile900Mhz) {
		this.trafficMapFile900Mhz = trafficMapFile900Mhz;
	}
	
	@Column(name = "TrafficScaleFactor")
	public Float getTrafficScaleFactor() {
		if(trafficScaleFactor != null)
			return trafficScaleFactor;
		// Default values based on Service type
		if(getName().toLowerCase().contains("email"))
			return 0.05f;
		else if(getName().toLowerCase().contains("mms"))
			return 0.08f;
		else if(getName().toLowerCase().contains("sms"))
			return 0.08f;
		else if(getName().toLowerCase().contains("wap"))
			return 0.47f;
		else if(getName().toLowerCase().contains("web"))
			return 0.31f;
		else if(getName().toLowerCase().contains("poc"))
			return 0.01f;
		else
			return 1f;
		
	}
	
	public void setTrafficScaleFactor(Float trafficScaleFactor) {
		this.trafficScaleFactor = trafficScaleFactor;
	}
	
	@Column(name = "zBearerType")
	public Long getzBearerType() {
		return zBearerType;
	}
	
	public void setzBearerType(Long zBearerType) {
		this.zBearerType = zBearerType;
	}
	
	/**
	 * @Column(name = "servicePriority")
	 **/
	public Long getServicePriority() {
		return servicePriority;
	}
	
	public void setServicePriority(Long servicePriority) {
		this.servicePriority = servicePriority;
	}
	
	@Column(name = "trafficMapTotalTrafficBps")
	public Float getTrafficMapTotalTrafficBps() {
		return trafficMapTotalTrafficBps;
	}
	
	public void setTrafficMapTotalTrafficBps(Float trafficMapTotalTrafficBps) {
		this.trafficMapTotalTrafficBps = trafficMapTotalTrafficBps;
	}
	
	@Column(name = "Category14TrafficPercentage")
	public Float getCategory14TrafficPercentage() {
		return category14TrafficPercentage;
	}
	
	public void setCategory14TrafficPercentage(Float category14TrafficPercentage) {
		this.category14TrafficPercentage = category14TrafficPercentage;
	}
	
	@Override
	@Transient
	@XmlTransient
	public PsServiceForVersion getNptView() {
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