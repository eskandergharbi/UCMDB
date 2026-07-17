package com.nettom.ace.ucmdb.domain.model;

/**
 * Netversion entity. @author radhami
 */
public abstract class Network extends Versioned {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

//	protected Root root;
	protected String rootId;
//	protected List<NpsArea> areas = new ArrayList<NpsArea>();
//	protected Set<NpsZone> zones = new HashSet<NpsZone>(0);

	protected String name;

	// MW fields
	protected String comment1;
	protected String equipnetidx;
	protected String status;
	protected String accessmode;
	protected String bsused;
	protected String netadmin;

	// Capacity Fields
	protected String systemType;
	protected Long acknowledgementDelay;
	protected String codingScheme;
	protected Boolean forcePreemptionFor2G;
	protected Boolean forcePreemptionFor3G;
	protected String gsmFrequencyBand;
	protected Float simulationTime = 1F;
	protected Boolean supportsHspda;
	protected String transmissionStandard;

	// Constructors
	/** default constructor */
	public Network() {

	}

	public Network(String id) {
		this.id = id;

	}

//	public Root getRoot() {
//		return root;
//	}
//
//	public void setRoot(Root root) {
//		this.root = root;
//	}

	public String getRootId() {
		return this.rootId;
	}

	public void setRootId(String root) {
		this.rootId = root;
	}

//	public List<NpsArea> getAreas() {
//		return areas;
//	}
//
//	public void setAreas(List<NpsArea> areas) {
//		this.areas = areas;
//	}
//
//	public Set<NpsZone> getZones() {
//		return zones;
//	}
//
//	public void setZones(Set<NpsZone> zones) {
//		this.zones = zones;
//	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getComment1() {
		return comment1;
	}

	public void setComment1(String comment1) {
		this.comment1 = comment1;
	}

	public String getEquipnetidx() {
		return equipnetidx;
	}

	public void setEquipnetidx(String equipnetidx) {
		this.equipnetidx = equipnetidx;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAccessmode() {
		return accessmode;
	}

	public void setAccessmode(String accessmode) {
		this.accessmode = accessmode;
	}

	public String getBsused() {
		return bsused;
	}

	public void setBsused(String bsused) {
		this.bsused = bsused;
	}

	public String getNetadmin() {
		return netadmin;
	}

	public void setNetadmin(String netadmin) {
		this.netadmin = netadmin;
	}

	public String getSystemType() {
		return systemType;
	}

	public void setSystemType(String systemType) {
		this.systemType = systemType;
	}

	public Long getAcknowledgementDelay() {
		return acknowledgementDelay;
	}

	public void setAcknowledgementDelay(Long acknowledgementDelay) {
		this.acknowledgementDelay = acknowledgementDelay;
	}

	public String getCodingScheme() {
		return codingScheme;
	}

	public void setCodingScheme(String codingScheme) {
		this.codingScheme = codingScheme;
	}

	public Boolean getForcePreemptionFor2G() {
		return forcePreemptionFor2G;
	}

	public void setForcePreemptionFor2G(Boolean forcePreemptionFor2G) {
		this.forcePreemptionFor2G = forcePreemptionFor2G;
	}

	public Boolean getForcePreemptionFor3G() {
		return forcePreemptionFor3G;
	}

	public void setForcePreemptionFor3G(Boolean forcePreemptionFor3G) {
		this.forcePreemptionFor3G = forcePreemptionFor3G;
	}

	public String getGsmFrequencyBand() {
		return gsmFrequencyBand;
	}

	public void setGsmFrequencyBand(String gsmFrequencyBand) {
		this.gsmFrequencyBand = gsmFrequencyBand;
	}

	public Float getSimulationTime() {
		return simulationTime;
	}

	public void setSimulationTime(Float simulationTime) {
		this.simulationTime = simulationTime;
	}

	public Boolean getSupportsHspda() {
		return supportsHspda;
	}

	public void setSupportsHspda(Boolean supportsHspda) {
		this.supportsHspda = supportsHspda;
	}

	public String getTransmissionStandard() {
		return transmissionStandard;
	}

	public void setTransmissionStandard(String transmissionStandard) {
		this.transmissionStandard = transmissionStandard;
	}

	// Property accessors

}