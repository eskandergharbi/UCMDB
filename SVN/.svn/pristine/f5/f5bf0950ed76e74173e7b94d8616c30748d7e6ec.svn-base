package com.nettom.ace.ucmdb.domain.model.catalog;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.model.NepObject;
/**
 * Equipment entity. @author radhami
 */
@Entity
@Table(name = "UCMDB_EQUIPMENT_VW")
public class InvEquipment extends NepObject implements java.io.Serializable {

	// Fields

	private static final Log log = LogFactory.getLog(InvEquipment.class);

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	// private String devidx;
	//	private Chanplan chanplan;
	private String bandwidth;
	private String capacity;
	// private Date changedate;
	// private String changedby;
	private String comment1;
	// private Date d1;
	// private Date d2;
	// private Date d3;
	// private Date d4;
	// private Date d5;
	// private String dataset;
	private String degradation;
	// private String devname;
	private String devtype;
	private String failbranchingeqp;
	private String failpowersupply;
	private String failrxdemodulator;
	private String failrxsidedupl;
	private String failrxsideunprot;
	private String failtxmodulator;
	private String failtxsidedupl;
	private String failtxsideunprot;
	private String failunprotectedunits;
	private String frequband;
	// private Date insertdate;
	private String modulation;
	private String notchdepthhigh;
	private String notchdepthlow;
	private String objectivecir;
	// private String owner;
	private String parentdevidx;
	private String rber;
	private String referencedelay;
	private String rxcirhigh;
	private String rxcirlow;
	private String rxthrhigh;
	private String rxthrlow;
	private Boolean adaptivemodulation;
	private String atpc;
	private String signaturewidthRBER;
	private String notchdepthRBER;
	private String rxcirRBER;
	private String rberThreshold;
	private String signaturewidthhigh;
	private String signaturewidthlow;
	private String subtype;
	private String thermalnoise;
	private String txmaxpower;
	private String txminpower;
	private String txsteppower;
	// private MwCatalog catalog;
	// private Set<Sectorcfg> sectorcfgs = new HashSet<Sectorcfg>(0);
	// private String version;
	private String mcsset;
	// Constructors

	private String normBandwidth;
	private String normModulation;
	private String xpif;
	private String spectrumbBW;
	private String capacitytype;
	private String emissioncode;

	private String xpd;

	private boolean isConfigured;
	private double freqmin;
	private double freqmax;
	private Long idNumber;

	/**
	 * @author nzeidan
	 * Adding only for the synchronization between MW and NPS
	 */
	private String revision;


	public InvEquipment() {
		// Constructeur vide requis par Spring
	}

	/** minimal constructor */
	public InvEquipment(String devidx) {
		this.id = devidx;
	}



	// Property accessors
	@Id
	@Column(name = "DEVIDX", unique = true, nullable = false, length = 32)
	public String getDevidx() {
		return this.id;
	}

	public void setDevidx(String devidx) {
		this.id = devidx;
	}

	@Column(name = "ID_NUMBER", nullable = false, unique = true)
	public Long getIdNumber() {
		return idNumber;
	}

	public void setIdNumber(Long idNumber) {
		this.idNumber = idNumber;
	}

	//	@ManyToOne(fetch = FetchType.LAZY)
	//	@JoinColumn(name = "CHPLANIDX")
	//	public Chanplan getChanplan() {
	//		return this.chanplan;
	//	}
	//
	//	public void setChanplan(Chanplan chanplan) {
	//		this.chanplan = chanplan;
	//	}

	@Column(name = "BANDWIDTH", length = 24)
	public String getBandwidth() {
		return this.bandwidth;
	}

	public void setBandwidth(String bandwidth) {
		this.bandwidth = bandwidth;
	}

	@Column(name = "CAPACITY", length = 24)
	public String getCapacity() {
		return this.capacity;
	}

	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}

	@Column(name = "COMMENT1")
	public String getComment1() {
		return this.comment1;
	}

	public void setComment1(String comment1) {
		this.comment1 = comment1;
	}


	@Column(name = "DEGRADATION", length = 24)
	public String getDegradation() {
		return this.degradation;
	}

	public void setDegradation(String degradation) {
		this.degradation = degradation;
	}



	@Column(name = "DEVTYPE", length = 16)
	public String getDevtype() {
		return this.devtype;
	}

	public void setDevtype(String devtype) {
		this.devtype = devtype;
	}

	@Column(name = "FAILBRANCHINGEQP", length = 24)
	public String getFailbranchingeqp() {
		return this.failbranchingeqp;
	}

	public void setFailbranchingeqp(String failbranchingeqp) {
		this.failbranchingeqp = failbranchingeqp;
	}

	@Column(name = "FAILPOWERSUPPLY", length = 24)
	public String getFailpowersupply() {
		return this.failpowersupply;
	}

	public void setFailpowersupply(String failpowersupply) {
		this.failpowersupply = failpowersupply;
	}

	@Column(name = "FAILRXDEMODULATOR", length = 24)
	public String getFailrxdemodulator() {
		return this.failrxdemodulator;
	}

	public void setFailrxdemodulator(String failrxdemodulator) {
		this.failrxdemodulator = failrxdemodulator;
	}

	@Column(name = "FAILRXSIDEDUPL", length = 24)
	public String getFailrxsidedupl() {
		return this.failrxsidedupl;
	}

	public void setFailrxsidedupl(String failrxsidedupl) {
		this.failrxsidedupl = failrxsidedupl;
	}

	@Column(name = "FAILRXSIDEUNPROT", length = 24)
	public String getFailrxsideunprot() {
		return this.failrxsideunprot;
	}

	public void setFailrxsideunprot(String failrxsideunprot) {
		this.failrxsideunprot = failrxsideunprot;
	}

	@Column(name = "FAILTXMODULATOR", length = 24)
	public String getFailtxmodulator() {
		return this.failtxmodulator;
	}

	public void setFailtxmodulator(String failtxmodulator) {
		this.failtxmodulator = failtxmodulator;
	}

	@Column(name = "FAILTXSIDEDUPL", length = 24)
	public String getFailtxsidedupl() {
		return this.failtxsidedupl;
	}

	public void setFailtxsidedupl(String failtxsidedupl) {
		this.failtxsidedupl = failtxsidedupl;
	}

	@Column(name = "FAILTXSIDEUNPROT", length = 24)
	public String getFailtxsideunprot() {
		return this.failtxsideunprot;
	}

	public void setFailtxsideunprot(String failtxsideunprot) {
		this.failtxsideunprot = failtxsideunprot;
	}

	@Column(name = "FAILUNPROTECTEDUNITS", length = 24)
	public String getFailunprotectedunits() {
		return this.failunprotectedunits;
	}

	public void setFailunprotectedunits(String failunprotectedunits) {
		this.failunprotectedunits = failunprotectedunits;
	}

	@Column(name = "FREQUBAND", length = 24)
	public String getFrequband() {
		return this.frequband;
	}

	public void setFrequband(String frequband) {
		this.frequband = frequband;
	}



	@Column(name = "MODULATION", length = 24)
	public String getModulation() {
		return this.modulation;
	}

	public void setModulation(String modulation) {
		this.modulation = modulation;
	}

	@Column(name = "NOTCHDEPTHHIGH", length = 24)
	public String getNotchdepthhigh() {
		return this.notchdepthhigh;
	}

	public void setNotchdepthhigh(String notchdepthhigh) {
		this.notchdepthhigh = notchdepthhigh;
	}

	@Column(name = "NOTCHDEPTHLOW", length = 24)
	public String getNotchdepthlow() {
		return this.notchdepthlow;
	}

	public void setNotchdepthlow(String notchdepthlow) {
		this.notchdepthlow = notchdepthlow;
	}

	@Column(name = "OBJECTIVECIR", length = 24)
	public String getObjectivecir() {
		return this.objectivecir;
	}

	public void setObjectivecir(String objectivecir) {
		this.objectivecir = objectivecir;
	}

	@Column(name = "PARENTDEVIDX", length = 32)
	public String getParentdevidx() {
		return this.parentdevidx;
	}

	public void setParentdevidx(String parentdevidx) {
		this.parentdevidx = parentdevidx;
	}

	@Column(name = "RBER", length = 24)
	public String getRber() {
		return this.rber;
	}

	public void setRber(String rber) {
		this.rber = rber;
	}

	@Column(name = "REFERENCEDELAY", length = 24)
	public String getReferencedelay() {
		return this.referencedelay;
	}

	public void setReferencedelay(String referencedelay) {
		this.referencedelay = referencedelay;
	}

	@Column(name = "RXCIRHIGH", length = 24)
	public String getRxcirhigh() {
		return this.rxcirhigh;
	}

	public void setRxcirhigh(String rxcirhigh) {
		this.rxcirhigh = rxcirhigh;
	}

	@Column(name = "RXCIRLOW", length = 24)
	public String getRxcirlow() {
		return this.rxcirlow;
	}

	public void setRxcirlow(String rxcirlow) {
		this.rxcirlow = rxcirlow;
	}

	@Column(name = "RXTHRHIGH", length = 24)
	public String getRxthrhigh() {
		return this.rxthrhigh;
	}

	public void setRxthrhigh(String rxthrhigh) {
		this.rxthrhigh = rxthrhigh;
	}

	@Column(name = "RXTHRLOW", length = 24)
	public String getRxthrlow() {
		return this.rxthrlow;
	}

	public void setRxthrlow(String rxthrlow) {
		this.rxthrlow = rxthrlow;
	}


	@Column(name = "atpc", length = 24)
	public String getAtpc() {
		return atpc;
	}

	public void setAtpc(String atpc) {
		this.atpc = atpc;
	}

	@Column(name = "Adaptivemodulation", length = 24)
	public Boolean getAdaptivemodulation() {
		return this.adaptivemodulation;
	}

	public void setAdaptivemodulation(Boolean adaptivemodulation) {
		this.adaptivemodulation = adaptivemodulation;
	}

	@Column(name = "SignaturewidthRBER", length = 24)
	public String getSignaturewidthRBER() {
		return this.signaturewidthRBER;
	}

	public void setSignaturewidthRBER(String signaturewidthRBER) {
		this.signaturewidthRBER = signaturewidthRBER;
	}

	@Column(name = "NotchdepthRBER", length = 24)
	public String getNotchdepthRBER() {
		return this.notchdepthRBER;
	}

	public void setNotchdepthRBER(String notchdepthRBER) {
		this.notchdepthRBER = notchdepthRBER;
	}

	@Column(name = "RxcirRBER", length = 24)
	public String getRxcirRBER() {
		return this.rxcirRBER;
	}

	public void setRxcirRBER(String rxcirRBER) {
		this.rxcirRBER = rxcirRBER;
	}

	@Column(name = "RberThreshold", length = 24)
	public String getRberThreshold() {
		return this.rberThreshold;
	}

	public void setRberThreshold(String rberThreshold) {
		this.rberThreshold = rberThreshold;
	}

	@Column(name = "SIGNATUREWIDTHHIGH", length = 24)
	public String getSignaturewidthhigh() {
		return this.signaturewidthhigh;
	}

	public void setSignaturewidthhigh(String signaturewidthhigh) {
		this.signaturewidthhigh = signaturewidthhigh;
	}

	@Column(name = "SIGNATUREWIDTHLOW", length = 24)
	public String getSignaturewidthlow() {
		return this.signaturewidthlow;
	}

	public void setSignaturewidthlow(String signaturewidthlow) {
		this.signaturewidthlow = signaturewidthlow;
	}

	@Column(name = "SUBTYPE", length = 16)
	public String getSubtype() {
		return this.subtype;
	}

	public void setSubtype(String subtype) {
		this.subtype = subtype;
	}

	@Column(name = "THERMALNOISE", length = 24)
	public String getThermalnoise() {
		return this.thermalnoise;
	}

	public void setThermalnoise(String thermalnoise) {
		this.thermalnoise = thermalnoise;
	}

	@Column(name = "TXMAXPOWER", length = 24)
	public String getTxmaxpower() {
		return this.txmaxpower;
	}

	public void setTxmaxpower(String txmaxpower) {
		this.txmaxpower = txmaxpower;
	}

	@Column(name = "TXMINPOWER", length = 24)
	public String getTxminpower() {
		return this.txminpower;
	}

	public void setTxminpower(String txminpower) {
		this.txminpower = txminpower;
	}

	@Column(name = "TXSTEPPOWER", length = 24)
	public String getTxsteppower() {
		return this.txsteppower;
	}

	public void setTxsteppower(String txsteppower) {
		this.txsteppower = txsteppower;
	}

	@Column(name = "MCSSETIDX", nullable = true)
	public String getMcsset() {
		return this.mcsset;
	}

	public void setMcsset(String mcsset) {
		this.mcsset = mcsset;
	}

	@Transient
	public String getNormBandwidth() {
		return normBandwidth;
	}

	public void setNormBandwidth(String normBandwidth) {
		this.normBandwidth = normBandwidth;
	}

	@Transient
	public String getNormModulation() {
		return normModulation;
	}

	public void setNormModulation(String normModulation) {
		this.normModulation = normModulation;
	}





	@Column(name = "XPIF", length = 24)
	public String getXpif() {
		return this.xpif;
	}

	public void setXpif(String xpif) {
		this.xpif = xpif;
	}

	@Column(name = "SPECTRUMBW", length = 24)
	public String getSpectrumBW() {
		return this.spectrumbBW;
	}

	public void setSpectrumBW(String _spectrumBW) {
		this.spectrumbBW = _spectrumBW;
	}


	@Column(name = "CAPACITYTYPE", length = 24)
	public String getCapacitytype() {
		return this.capacitytype;
	}

	public void setCapacitytype(String capacitytype) {
		this.capacitytype = capacitytype;
	}

	@Column(name = "EMISSIONCODE", length = 24)
	public String getEmissioncode() {
		return this.emissioncode;
	}

	public void setEmissioncode(String emissioncode) {
		this.emissioncode = emissioncode;
	}

	@Column(name = "XPD_XPI")
	public String getXpd() {
		return xpd;
	}

	public void setXpd(String xpd) {
		this.xpd = xpd;
	}
	@Column(name = "isconfigured", nullable = true)
	public boolean getIsConfigured() {
		return isConfigured;
	}

	public void setIsConfigured(boolean isConfigured) {
		this.isConfigured = isConfigured;
	}

	@Column(name = "REVISION", length = 32)
	public String getRevision() {
		return revision;
	}

	public void setRevision(String revision) {
		this.revision = revision;
	}

	@Column(name = "FREQMIN", nullable = false, precision = 22, scale = 0)
	public double getFreqmin() {
		return freqmin;
	}

	public void setFreqmin(double freqmin) {
		this.freqmin = freqmin;
	}

	@Column(name = "FREQMAX", nullable = false, precision = 22, scale = 0)
	public double getFreqmax() {
		return freqmax;
	}

	public void setFreqmax(double freqmax) {
		this.freqmax = freqmax;
	}




}
