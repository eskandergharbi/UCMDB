package com.nettom.ace.ucmdb.domain.model.network;

import java.util.concurrent.locks.ReentrantLock;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.VersionType;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "VERSION")
public class Version extends Followed implements NptObject<Version> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public static final String AWN_LAMBDA_PREFIX = "\u03BB";
	
	@Transient
	private transient ReentrantLock versionLock = new ReentrantLock(true);
	
	@Transient
	private transient String lockingUser = null;

	
	// Fields
	/** serialVersionUID */
	
	protected String network;
	protected String name;
	
	private String objectId;
	private String twoGBestServerDataFile1800Mhz;
	private String twoGBestServerDataFile900Mhz;
	private String threeGBestServerDataFile;
	private String threeGCOverIDataFile;
	
	private Float allocPoolScaleFactorA;
	private Float allocPoolScaleFactorAbis;
	private Float allocPoolScaleFactorAterCs;
	private Float allocPoolScaleFactorAterPsGb;
	private Float allocPoolScaleFactorGb;
	private Float allocPoolScaleFactorIuCs;
	private Float allocPoolScaleFactorIu;
	private Float allocPoolScaleFactorIuPs;
	private Float allocPoolScaleFactorIub;
	
	private String twoGCOverIDataFile1800Mhz;
	private String twoGCOverIDataFile900Mhz;
	private String codingSchemeDistDataFile1800;
	private String codingSchemeDistDataFile900;
	private String cqiDistDataFile;
	private String cqi2TBSMappingTableFile;
	private String dimQoSTarget4ThreeGCells;
	private String dimQoSTarget4Bscs;
	private String dimQoSTarget4Btss;
	private String dimQoSTarget4Mfss;
	private String dimQoSTarget4NodeBs;
	private String dimQoSTarget4Rncs;
	private String dimQoSTarget4Traus;
	
	private Float maxNbCsSubscribersFor3GCells;
	private Float maxNbCsSubscribersFor3GLA;
	private Float maxNbCsSubscribersFor3GMsc;
	private Float maxNbCsSubscribersForBsc;
	private Float maxNbCsSubscribersForBts;
	private Float maxNbCsSubscribersForGsmCells;
	private Float maxNbCsSubscribersForGsmLA;
	private Float maxNbCsSubscribersForGsmMsc;
	private Float maxNbCsSubscribersForNodeB;
	private Float maxNbCsSubscribersForRnc;
	private Float maxNbPsSubscribersFor3GCells;
	private Float maxNbPsSubscribersFor3GGgsn;
	private Float maxNbPsSubscribersFor3GRA;
	private Float maxNbPsSubscribersFor3GSgsn;
	private Float maxNbPsSubscribersForBsc;
	private Float maxNbPsSubscribersForBts;
	private Float maxNbPsSubscribersForGsmCells;
	private Float maxNbPsSubscribersForGsmGgsn;
	private Float maxNbPsSubscribersForGsmRA;
	private Float maxNbPsSubscribersForGsmSgsn;
	private Float maxNbPsSubscribersForNodeB;
	private Float maxNbPsSubscribersForRnc;
	private Float maxAcceptCongDurationA;
	private Float maxAcceptCongDurationAbis;
	private Float maxAcceptCongDurationAterCs;
	private Float maxAcceptCongDurationAterPsGb;
	private Float maxAcceptCongDurationGb;
	private Float maxAcceptCongDurationIuCs;
	private Float maxAcceptCongDurationIu;
	private Float maxAcceptCongDurationIuPs;
	private Float maxAcceptCongDurationIub;
	private Float mobilityThresholdFor3GCell;
	private Float mobilityThresholdForGgsn;
	private Float mobilityThresholdFor3GLA;
	private Float mobilityThresholdForMsc;
	private Float mobilityThresholdFor3GRA;
	private Float mobilityThresholdForBsc;
	private Float mobilityThresholdForBts;
	private Float mobilityThresholdForGsmCell;
	private Float mobilityThresholdForGsmLA;
	private Float mobilityThresholdForGsmRA;
	private Float mobilityThresholdForSgsn;
	private Float mobilityThresholdForMfs;
	private Float mobilityThresholdForNodeB;
	private Float mobilityThresholdForRnc;
	private Float mobilityThresholdForTrau;
	private String performanceCurves4Edge1800Mhz;
	private String performanceCurves4Edge900Mhz;
	private String performanceCurves4Gprs1800Mhz;
	private String performanceCurves4Gprs900Mhz;
	private Boolean show_95_98_100_Values;
	private Long spareNbPcmChanDIThreshold;
	private Float spareTrputDIThreshold;
	private String versionTech;
	
	private String handoverMatrix4GsmCells;
	private String handoverMatrix4ThreeGCells;
	private String gsmNationalRoamingArea;
	private String threeGNationalRoamingArea;
	private String gsmKeepTogetherCellClusters;
	private String threeGKeepTogetherCellClusters;
	private String lockedBscs4OptimiseBscSas;
	private String lockedBtss4OptimiseBscSas;
	private String lockedNbs4OptimiseRncSas;
	private String lockedRncs4OptimiseRncSas;
	
	
	private Float dispersionMargin;
	private Float opticalSafetyAndRepairMargin;
	
	private String dimQoSTarget4Ggsns;
	private String dimQoSTarget4Sgsns;
	private String lastCsSimulationDate;
	
	private Long btsVlanLowerBound = null, btsVlanHigherBound = null;
	private Long nodeBVlanLowerBound = null, nodeBVlanHigherBound = null;
	private Long eNodeBVlanLowerBound = null, eNodeBVlanHigherBound = null;
	
	private boolean initialized = false;
	private boolean mainVersion = false;
	private boolean updatableByImporter = false;
	private boolean readOnly = false;
	private ActivationStatus activationStatus = ActivationStatus.ACTIVE;
	private VersionType versionType;
	
	private boolean emptyBeforeUpdate = false;
	
	private boolean defaultVersion = false;

	private boolean applyCircuit = false;
	
	private String mcc;
	
	private String mnc;

	private String routingTableSource = DataStatus.VALID.toString();
	
	private Long idNumber;
	
	// Constructors
	
	/** default constructor */
	public Version() {
		super();
	}
	
	/** minimal constructor */
	public Version(String versionid, String network) {
		super(versionid);
		this.network = network;
	}
	
	/** minimal constructor */
	public Version(String id) {
		this.id = id;
	}
	
	// Property accessors
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	@Column(name = "twoGBestServerDataFile1800Mhz")
	public String getTwoGBestServerDataFile1800Mhz() {
		return twoGBestServerDataFile1800Mhz;
	}
	
	public void setTwoGBestServerDataFile1800Mhz(String twoGBestServerDataFile1800Mhz) {
		this.twoGBestServerDataFile1800Mhz = twoGBestServerDataFile1800Mhz;
	}
	
	@Column(name = "twoGBestServerDataFile900Mhz")
	public String getTwoGBestServerDataFile900Mhz() {
		return twoGBestServerDataFile900Mhz;
	}
	
	public void setTwoGBestServerDataFile900Mhz(String twoGBestServerDataFile900Mhz) {
		this.twoGBestServerDataFile900Mhz = twoGBestServerDataFile900Mhz;
	}
	
	@Column(name = "threeGBestServerDataFile")
	public String getThreeGBestServerDataFile() {
		return threeGBestServerDataFile;
	}
	
	public void setThreeGBestServerDataFile(String threeGBestServerDataFile) {
		this.threeGBestServerDataFile = threeGBestServerDataFile;
	}
	
	@Column(name = "threeGCOverIDataFile")
	public String getThreeGCOverIDataFile() {
		return threeGCOverIDataFile;
	}
	
	public void setThreeGCOverIDataFile(String threeGCOverIDataFile) {
		this.threeGCOverIDataFile = threeGCOverIDataFile;
	}
	
	@Column(name = "allocPoolScaleFactorA")
	public Float getAllocPoolScaleFactorA() {
		if(allocPoolScaleFactorA != null)
			return allocPoolScaleFactorA;
		return 1f;
	}
	
	public void setAllocPoolScaleFactorA(Float allocPoolScaleFactorA) {
		this.allocPoolScaleFactorA = allocPoolScaleFactorA;
	}
	
	@Column(name = "allocPoolScaleFactorAbis")
	public Float getAllocPoolScaleFactorAbis() {
		if(allocPoolScaleFactorAbis != null)
			return allocPoolScaleFactorAbis;
		return 1f;
	}
	
	public void setAllocPoolScaleFactorAbis(Float allocPoolScaleFactorAbis) {
		this.allocPoolScaleFactorAbis = allocPoolScaleFactorAbis;
	}
	
	@Column(name = "allocPoolScaleFactorAterCs")
	public Float getAllocPoolScaleFactorAterCs() {
		if(allocPoolScaleFactorAterCs != null)
			return allocPoolScaleFactorAterCs;
		return 1f;
	}
	
	public void setAllocPoolScaleFactorAterCs(Float allocPoolScaleFactorAterCs) {
		this.allocPoolScaleFactorAterCs = allocPoolScaleFactorAterCs;
	}
	
	@Column(name = "allocPoolScaleFactorAterPsGb")
	public Float getAllocPoolScaleFactorAterPsGb() {
		if(allocPoolScaleFactorAterPsGb != null)
			return allocPoolScaleFactorAterPsGb;
		return 1f;
	}
	
	public void setAllocPoolScaleFactorAterPsGb(Float allocPoolScaleFactorAterPsGb) {
		this.allocPoolScaleFactorAterPsGb = allocPoolScaleFactorAterPsGb;
	}
	
	@Column(name = "allocPoolScaleFactorGb")
	public Float getAllocPoolScaleFactorGb() {
		if(allocPoolScaleFactorGb != null)
			return allocPoolScaleFactorGb;
		return 1f;
	}
	
	public void setAllocPoolScaleFactorGb(Float allocPoolScaleFactorGb) {
		this.allocPoolScaleFactorGb = allocPoolScaleFactorGb;
	}
	
	@Column(name = "allocPoolScaleFactorIuCs")
	public Float getAllocPoolScaleFactorIuCs() {
		if(allocPoolScaleFactorIuCs != null)
			return allocPoolScaleFactorIuCs;
		return 1f;
	}
	
	public void setAllocPoolScaleFactorIuCs(Float allocPoolScaleFactorIuCs) {
		this.allocPoolScaleFactorIuCs = allocPoolScaleFactorIuCs;
	}
	
	@Column(name = "allocPoolScaleFactorIu")
	public Float getAllocPoolScaleFactorIu() {
		if(allocPoolScaleFactorIu != null)
			return allocPoolScaleFactorIu;
		return 1f;
	}
	
	public void setAllocPoolScaleFactorIu(Float allocPoolScaleFactorIu) {
		this.allocPoolScaleFactorIu = allocPoolScaleFactorIu;
	}
	
	@Column(name = "allocPoolScaleFactorIuPs")
	public Float getAllocPoolScaleFactorIuPs() {
		if(allocPoolScaleFactorIuPs != null)
			return allocPoolScaleFactorIuPs;
		return 1f;
	}
	
	public void setAllocPoolScaleFactorIuPs(Float allocPoolScaleFactorIuPs) {
		this.allocPoolScaleFactorIuPs = allocPoolScaleFactorIuPs;
	}
	
	@Column(name = "allocPoolScaleFactorIub")
	public Float getAllocPoolScaleFactorIub() {
		if(allocPoolScaleFactorIub != null)
			return allocPoolScaleFactorIub;
		return 1f;
	}
	
	public void setAllocPoolScaleFactorIub(Float allocPoolScaleFactorIub) {
		this.allocPoolScaleFactorIub = allocPoolScaleFactorIub;
	}
	
	@Column(name = "twoGCOverIDataFile1800Mhz")
	public String getTwoGCOverIDataFile1800Mhz() {
		return twoGCOverIDataFile1800Mhz;
	}
	
	public void setTwoGCOverIDataFile1800Mhz(String twoGCOverIDataFile1800Mhz) {
		this.twoGCOverIDataFile1800Mhz = twoGCOverIDataFile1800Mhz;
	}
	
	@Column(name = "twoGCOverIDataFile900Mhz")
	public String getTwoGCOverIDataFile900Mhz() {
		return twoGCOverIDataFile900Mhz;
	}
	
	public void setTwoGCOverIDataFile900Mhz(String twoGCOverIDataFile900Mhz) {
		this.twoGCOverIDataFile900Mhz = twoGCOverIDataFile900Mhz;
	}
	
	@Column(name = "codingSchemeDistDataFile1800")
	public String getCodingSchemeDistDataFile1800() {
		return codingSchemeDistDataFile1800;
	}
	
	public void setCodingSchemeDistDataFile1800(String codingSchemeDistDataFile1800) {
		this.codingSchemeDistDataFile1800 = codingSchemeDistDataFile1800;
	}
	
	@Column(name = "codingSchemeDistDataFile900")
	public String getCodingSchemeDistDataFile900() {
		return codingSchemeDistDataFile900;
	}
	
	public void setCodingSchemeDistDataFile900(String codingSchemeDistDataFile900) {
		this.codingSchemeDistDataFile900 = codingSchemeDistDataFile900;
	}
	
	@Column(name = "cqiDistDataFile")
	public String getCqiDistDataFile() {
		return cqiDistDataFile;
	}
	
	public void setCqiDistDataFile(String cqiDistDataFile) {
		this.cqiDistDataFile = cqiDistDataFile;
	}
	
	@Column(name = "cqi2TBSMappingTableFile")
	public String getCqi2TBSMappingTableFile() {
		return cqi2TBSMappingTableFile;
	}
	
	public void setCqi2TBSMappingTableFile(String cqi2tbsMappingTableFile) {
		cqi2TBSMappingTableFile = cqi2tbsMappingTableFile;
	}
	
	@Column(name = "dimQoSTarget4ThreeGCells")
	public String getDimQoSTarget4ThreeGCells() {
		return dimQoSTarget4ThreeGCells;
	}
	
	public void setDimQoSTarget4ThreeGCells(String dimQoSTarget4ThreeGCells) {
		this.dimQoSTarget4ThreeGCells = dimQoSTarget4ThreeGCells;
	}
	
	@Column(name = "dimQoSTarget4Bscs")
	public String getDimQoSTarget4Bscs() {
		if(dimQoSTarget4Bscs != null)
			return dimQoSTarget4Bscs;
		else
			return "100%";
	}
	
	public void setDimQoSTarget4Bscs(String dimQoSTarget4Bscs) {
		this.dimQoSTarget4Bscs = dimQoSTarget4Bscs;
	}
	
	@Column(name = "dimQoSTarget4Btss")
	public String getDimQoSTarget4Btss() {
		if(dimQoSTarget4Btss != null)
			return dimQoSTarget4Btss;
		else
			return "100%";
	}
	
	public void setDimQoSTarget4Btss(String dimQoSTarget4Btss) {
		this.dimQoSTarget4Btss = dimQoSTarget4Btss;
	}
	
	@Column(name = "dimQoSTarget4Mfss")
	public String getDimQoSTarget4Mfss() {
		if(dimQoSTarget4Mfss != null)
			return dimQoSTarget4Mfss;
		else
			return "100%";
	}
	
	public void setDimQoSTarget4Mfss(String dimQoSTarget4Mfss) {
		this.dimQoSTarget4Mfss = dimQoSTarget4Mfss;
	}
	
	@Column(name = "dimQoSTarget4NodeBs")
	public String getDimQoSTarget4NodeBs() {
		if(dimQoSTarget4NodeBs != null)
			return dimQoSTarget4NodeBs;
		else
			return "100%";
	}
	
	public void setDimQoSTarget4NodeBs(String dimQoSTarget4NodeBs) {
		this.dimQoSTarget4NodeBs = dimQoSTarget4NodeBs;
	}
	
	@Column(name = "dimQoSTarget4Rncs")
	public String getDimQoSTarget4Rncs() {
		if(dimQoSTarget4Rncs != null)
			return dimQoSTarget4Rncs;
		else
			return "100%";
	}
	
	public void setDimQoSTarget4Rncs(String dimQoSTarget4Rncs) {
		this.dimQoSTarget4Rncs = dimQoSTarget4Rncs;
	}
	
	@Column(name = "dimQoSTarget4Traus")
	public String getDimQoSTarget4Traus() {
		if(dimQoSTarget4Traus != null)
			return dimQoSTarget4Traus;
		else
			return "100%";
	}
	
	public void setDimQoSTarget4Traus(String dimQoSTarget4Traus) {
		this.dimQoSTarget4Traus = dimQoSTarget4Traus;
	}
	
	@Column(name = "maxNbCsSubscribersFor3GCells")
	public Float getMaxNbCsSubscribersFor3GCells() {
		return maxNbCsSubscribersFor3GCells;
	}
	
	public void setMaxNbCsSubscribersFor3GCells(Float maxNbCsSubscribersFor3GCells) {
		this.maxNbCsSubscribersFor3GCells = maxNbCsSubscribersFor3GCells;
	}
	
	@Column(name = "maxNbCsSubscribersFor3GLA")
	public Float getMaxNbCsSubscribersFor3GLA() {
		return maxNbCsSubscribersFor3GLA;
	}
	
	public void setMaxNbCsSubscribersFor3GLA(Float maxNbCsSubscribersFor3GLA) {
		this.maxNbCsSubscribersFor3GLA = maxNbCsSubscribersFor3GLA;
	}
	
	@Column(name = "maxNbCsSubscribersFor3GMsc")
	public Float getMaxNbCsSubscribersFor3GMsc() {
		return maxNbCsSubscribersFor3GMsc;
	}
	
	public void setMaxNbCsSubscribersFor3GMsc(Float maxNbCsSubscribersFor3GMsc) {
		this.maxNbCsSubscribersFor3GMsc = maxNbCsSubscribersFor3GMsc;
	}
	
	@Column(name = "maxNbCsSubscribersForBsc")
	public Float getMaxNbCsSubscribersForBsc() {
		return maxNbCsSubscribersForBsc;
	}
	
	public void setMaxNbCsSubscribersForBsc(Float maxNbCsSubscribersForBsc) {
		this.maxNbCsSubscribersForBsc = maxNbCsSubscribersForBsc;
	}
	
	@Column(name = "maxNbCsSubscribersForBts")
	public Float getMaxNbCsSubscribersForBts() {
		return maxNbCsSubscribersForBts;
	}
	
	public void setMaxNbCsSubscribersForBts(Float maxNbCsSubscribersForBts) {
		this.maxNbCsSubscribersForBts = maxNbCsSubscribersForBts;
	}
	
	@Column(name = "maxNbCsSubscribersForGsmCells")
	public Float getMaxNbCsSubscribersForGsmCells() {
		return maxNbCsSubscribersForGsmCells;
	}
	
	public void setMaxNbCsSubscribersForGsmCells(Float maxNbCsSubscribersForGsmCells) {
		this.maxNbCsSubscribersForGsmCells = maxNbCsSubscribersForGsmCells;
	}
	
	@Column(name = "maxNbCsSubscribersForGsmLA")
	public Float getMaxNbCsSubscribersForGsmLA() {
		return maxNbCsSubscribersForGsmLA;
	}
	
	public void setMaxNbCsSubscribersForGsmLA(Float maxNbCsSubscribersForGsmLA) {
		this.maxNbCsSubscribersForGsmLA = maxNbCsSubscribersForGsmLA;
	}
	
	@Column(name = "maxNbCsSubscribersForGsmMsc")
	public Float getMaxNbCsSubscribersForGsmMsc() {
		return maxNbCsSubscribersForGsmMsc;
	}
	
	public void setMaxNbCsSubscribersForGsmMsc(Float maxNbCsSubscribersForGsmMsc) {
		this.maxNbCsSubscribersForGsmMsc = maxNbCsSubscribersForGsmMsc;
	}
	
	@Column(name = "maxNbCsSubscribersForNodeB")
	public Float getMaxNbCsSubscribersForNodeB() {
		return maxNbCsSubscribersForNodeB;
	}
	
	public void setMaxNbCsSubscribersForNodeB(Float maxNbCsSubscribersForNodeB) {
		this.maxNbCsSubscribersForNodeB = maxNbCsSubscribersForNodeB;
	}
	
	@Column(name = "maxNbCsSubscribersForRnc")
	public Float getMaxNbCsSubscribersForRnc() {
		return maxNbCsSubscribersForRnc;
	}
	
	public void setMaxNbCsSubscribersForRnc(Float maxNbCsSubscribersForRnc) {
		this.maxNbCsSubscribersForRnc = maxNbCsSubscribersForRnc;
	}
	
	@Column(name = "maxNbPsSubscribersFor3GCells")
	public Float getMaxNbPsSubscribersFor3GCells() {
		return maxNbPsSubscribersFor3GCells;
	}
	
	public void setMaxNbPsSubscribersFor3GCells(Float maxNbPsSubscribersFor3GCells) {
		this.maxNbPsSubscribersFor3GCells = maxNbPsSubscribersFor3GCells;
	}
	
	@Column(name = "maxNbPsSubscribersFor3GGgsn")
	public Float getMaxNbPsSubscribersFor3GGgsn() {
		return maxNbPsSubscribersFor3GGgsn;
	}
	
	public void setMaxNbPsSubscribersFor3GGgsn(Float maxNbPsSubscribersFor3GGgsn) {
		this.maxNbPsSubscribersFor3GGgsn = maxNbPsSubscribersFor3GGgsn;
	}
	
	@Column(name = "maxNbPsSubscribersFor3GRA")
	public Float getMaxNbPsSubscribersFor3GRA() {
		return maxNbPsSubscribersFor3GRA;
	}
	
	public void setMaxNbPsSubscribersFor3GRA(Float maxNbPsSubscribersFor3GRA) {
		this.maxNbPsSubscribersFor3GRA = maxNbPsSubscribersFor3GRA;
	}
	
	@Column(name = "maxNbPsSubscribersFor3GSgsn")
	public Float getMaxNbPsSubscribersFor3GSgsn() {
		return maxNbPsSubscribersFor3GSgsn;
	}
	
	public void setMaxNbPsSubscribersFor3GSgsn(Float maxNbPsSubscribersFor3GSgsn) {
		this.maxNbPsSubscribersFor3GSgsn = maxNbPsSubscribersFor3GSgsn;
	}
	
	@Column(name = "maxNbPsSubscribersForBsc")
	public Float getMaxNbPsSubscribersForBsc() {
		return maxNbPsSubscribersForBsc;
	}
	
	public void setMaxNbPsSubscribersForBsc(Float maxNbPsSubscribersForBsc) {
		this.maxNbPsSubscribersForBsc = maxNbPsSubscribersForBsc;
	}
	
	@Column(name = "maxNbPsSubscribersForBts")
	public Float getMaxNbPsSubscribersForBts() {
		return maxNbPsSubscribersForBts;
	}
	
	public void setMaxNbPsSubscribersForBts(Float maxNbPsSubscribersForBts) {
		this.maxNbPsSubscribersForBts = maxNbPsSubscribersForBts;
	}
	
	@Column(name = "maxNbPsSubscribersForGsmCells")
	public Float getMaxNbPsSubscribersForGsmCells() {
		return maxNbPsSubscribersForGsmCells;
	}
	
	public void setMaxNbPsSubscribersForGsmCells(Float maxNbPsSubscribersForGsmCells) {
		this.maxNbPsSubscribersForGsmCells = maxNbPsSubscribersForGsmCells;
	}
	
	@Column(name = "maxNbPsSubscribersForGsmGgsn")
	public Float getMaxNbPsSubscribersForGsmGgsn() {
		return maxNbPsSubscribersForGsmGgsn;
	}
	
	public void setMaxNbPsSubscribersForGsmGgsn(Float maxNbPsSubscribersForGsmGgsn) {
		this.maxNbPsSubscribersForGsmGgsn = maxNbPsSubscribersForGsmGgsn;
	}
	
	@Column(name = "maxNbPsSubscribersForGsmRA")
	public Float getMaxNbPsSubscribersForGsmRA() {
		return maxNbPsSubscribersForGsmRA;
	}
	
	public void setMaxNbPsSubscribersForGsmRA(Float maxNbPsSubscribersForGsmRA) {
		this.maxNbPsSubscribersForGsmRA = maxNbPsSubscribersForGsmRA;
	}
	
	@Column(name = "maxNbPsSubscribersForGsmSgsn")
	public Float getMaxNbPsSubscribersForGsmSgsn() {
		return maxNbPsSubscribersForGsmSgsn;
	}
	
	public void setMaxNbPsSubscribersForGsmSgsn(Float maxNbPsSubscribersForGsmSgsn) {
		this.maxNbPsSubscribersForGsmSgsn = maxNbPsSubscribersForGsmSgsn;
	}
	
	@Column(name = "maxNbPsSubscribersForNodeB")
	public Float getMaxNbPsSubscribersForNodeB() {
		return maxNbPsSubscribersForNodeB;
	}
	
	public void setMaxNbPsSubscribersForNodeB(Float maxNbPsSubscribersForNodeB) {
		this.maxNbPsSubscribersForNodeB = maxNbPsSubscribersForNodeB;
	}
	
	@Column(name = "maxNbPsSubscribersForRnc")
	public Float getMaxNbPsSubscribersForRnc() {
		return maxNbPsSubscribersForRnc;
	}
	
	public void setMaxNbPsSubscribersForRnc(Float maxNbPsSubscribersForRnc) {
		this.maxNbPsSubscribersForRnc = maxNbPsSubscribersForRnc;
	}
	
	@Column(name = "maxAcceptCongDurationA")
	public Float getMaxAcceptCongDurationA() {
		return maxAcceptCongDurationA;
	}
	
	public void setMaxAcceptCongDurationA(Float maxAcceptCongDurationA) {
		this.maxAcceptCongDurationA = maxAcceptCongDurationA;
	}
	
	@Column(name = "maxAcceptCongDurationAbis")
	public Float getMaxAcceptCongDurationAbis() {
		return maxAcceptCongDurationAbis;
	}
	
	public void setMaxAcceptCongDurationAbis(Float maxAcceptCongDurationAbis) {
		this.maxAcceptCongDurationAbis = maxAcceptCongDurationAbis;
	}
	
	@Column(name = "maxAcceptCongDurationAterCs")
	public Float getMaxAcceptCongDurationAterCs() {
		return maxAcceptCongDurationAterCs;
	}
	
	public void setMaxAcceptCongDurationAterCs(Float maxAcceptCongDurationAterCs) {
		this.maxAcceptCongDurationAterCs = maxAcceptCongDurationAterCs;
	}
	
	@Column(name = "maxAcceptCongDurationAterPsGb")
	public Float getMaxAcceptCongDurationAterPsGb() {
		return maxAcceptCongDurationAterPsGb;
	}
	
	public void setMaxAcceptCongDurationAterPsGb(Float maxAcceptCongDurationAterPsGb) {
		this.maxAcceptCongDurationAterPsGb = maxAcceptCongDurationAterPsGb;
	}
	
	@Column(name = "maxAcceptCongDurationGb")
	public Float getMaxAcceptCongDurationGb() {
		return maxAcceptCongDurationGb;
	}
	
	public void setMaxAcceptCongDurationGb(Float maxAcceptCongDurationGb) {
		this.maxAcceptCongDurationGb = maxAcceptCongDurationGb;
	}
	
	@Column(name = "maxAcceptCongDurationIuCs")
	public Float getMaxAcceptCongDurationIuCs() {
		return maxAcceptCongDurationIuCs;
	}
	
	public void setMaxAcceptCongDurationIuCs(Float maxAcceptCongDurationIuCs) {
		this.maxAcceptCongDurationIuCs = maxAcceptCongDurationIuCs;
	}
	
	@Column(name = "maxAcceptCongDurationIu")
	public Float getMaxAcceptCongDurationIu() {
		return maxAcceptCongDurationIu;
	}
	
	public void setMaxAcceptCongDurationIu(Float maxAcceptCongDurationIu) {
		this.maxAcceptCongDurationIu = maxAcceptCongDurationIu;
	}
	
	@Column(name = "maxAcceptCongDurationIuPs")
	public Float getMaxAcceptCongDurationIuPs() {
		return maxAcceptCongDurationIuPs;
	}
	
	public void setMaxAcceptCongDurationIuPs(Float maxAcceptCongDurationIuPs) {
		this.maxAcceptCongDurationIuPs = maxAcceptCongDurationIuPs;
	}
	
	@Column(name = "maxAcceptCongDurationIub")
	public Float getMaxAcceptCongDurationIub() {
		return maxAcceptCongDurationIub;
	}
	
	public void setMaxAcceptCongDurationIub(Float maxAcceptCongDurationIub) {
		this.maxAcceptCongDurationIub = maxAcceptCongDurationIub;
	}
	
	@Column(name = "mobilityThresholdFor3GCell")
	public Float getMobilityThresholdFor3GCell() {
		if(mobilityThresholdFor3GCell != null)
			return mobilityThresholdFor3GCell;
		else
			return 0f;
	}
	
	public void setMobilityThresholdFor3GCell(Float mobilityThresholdFor3GCell) {
		this.mobilityThresholdFor3GCell = mobilityThresholdFor3GCell;
	}
	
	@Column(name = "mobilityThresholdFor3GLA")
	public Float getMobilityThresholdFor3GLA() {
		if(mobilityThresholdFor3GLA != null)
			return mobilityThresholdFor3GLA;
		else
			return 0f;
	}
	
	public void setMobilityThresholdFor3GLA(Float mobilityThresholdFor3GLA) {
		this.mobilityThresholdFor3GLA = mobilityThresholdFor3GLA;
	}
	
	@Column(name = "mobilityThresholdFor3GRA")
	public Float getMobilityThresholdFor3GRA() {
		if(mobilityThresholdFor3GRA != null)
			return mobilityThresholdFor3GRA;
		else
			return 0f;
	}
	
	public void setMobilityThresholdFor3GRA(Float mobilityThresholdFor3GRA) {
		this.mobilityThresholdFor3GRA = mobilityThresholdFor3GRA;
	}
	
	@Column(name = "mobilityThresholdForBsc")
	public Float getMobilityThresholdForBsc() {
		if(mobilityThresholdForBsc != null)
			return mobilityThresholdForBsc;
		else
			return 0f;
	}
	
	public void setMobilityThresholdForBsc(Float mobilityThresholdForBsc) {
		this.mobilityThresholdForBsc = mobilityThresholdForBsc;
	}
	
	@Column(name = "mobilityThresholdForBts")
	public Float getMobilityThresholdForBts() {
		if(mobilityThresholdForBts != null)
			return mobilityThresholdForBts;
		else
			return 0f;
	}
	
	public void setMobilityThresholdForBts(Float mobilityThresholdForBts) {
		this.mobilityThresholdForBts = mobilityThresholdForBts;
	}
	
	@Column(name = "mobilityThresholdForGsmCell")
	public Float getMobilityThresholdForGsmCell() {
		if(mobilityThresholdForGsmCell != null)
			return mobilityThresholdForGsmCell;
		else
			return 0f;
	}
	
	public void setMobilityThresholdForGsmCell(Float mobilityThresholdForGsmCell) {
		this.mobilityThresholdForGsmCell = mobilityThresholdForGsmCell;
	}
	
	@Column(name = "mobilityThresholdForGsmLA")
	public Float getMobilityThresholdForGsmLA() {
		if(mobilityThresholdForGsmLA != null)
			return mobilityThresholdForGsmLA;
		else
			return 0f;
	}
	
	public void setMobilityThresholdForGsmLA(Float mobilityThresholdForGsmLA) {
		this.mobilityThresholdForGsmLA = mobilityThresholdForGsmLA;
	}
	
	@Column(name = "mobilityThresholdForGsmRA")
	public Float getMobilityThresholdForGsmRA() {
		if(mobilityThresholdForGsmRA != null)
			return mobilityThresholdForGsmRA;
		else
			return 0f;
	}
	
	public void setMobilityThresholdForGsmRA(Float mobilityThresholdForGsmRA) {
		this.mobilityThresholdForGsmRA = mobilityThresholdForGsmRA;
	}
	
	@Column(name = "mobilityThresholdForMfs")
	public Float getMobilityThresholdForMfs() {
		return mobilityThresholdForMfs;
	}
	
	public void setMobilityThresholdForMfs(Float mobilityThresholdForMfs) {
		this.mobilityThresholdForMfs = mobilityThresholdForMfs;
	}
	
	@Column(name = "mobilityThresholdForNodeB")
	public Float getMobilityThresholdForNodeB() {
		if(mobilityThresholdForNodeB != null)
			return mobilityThresholdForNodeB;
		else
			return 0f;
	}
	
	public void setMobilityThresholdForNodeB(Float mobilityThresholdForNodeB) {
		this.mobilityThresholdForNodeB = mobilityThresholdForNodeB;
	}
	
	@Column(name = "mobilityThresholdForRnc")
	public Float getMobilityThresholdForRnc() {
		if(mobilityThresholdForRnc != null)
			return mobilityThresholdForRnc;
		else
			return 0f;
	}
	
	public void setMobilityThresholdForRnc(Float mobilityThresholdForRnc) {
		this.mobilityThresholdForRnc = mobilityThresholdForRnc;
	}
	
	@Column(name = "mobilityThresholdForTrau")
	public Float getMobilityThresholdForTrau() {
		return mobilityThresholdForTrau;
	}
	
	public void setMobilityThresholdForTrau(Float mobilityThresholdForTrau) {
		this.mobilityThresholdForTrau = mobilityThresholdForTrau;
	}
	
	@Column(name = "performanceCurves4Edge1800Mhz")
	public String getPerformanceCurves4Edge1800Mhz() {
		return performanceCurves4Edge1800Mhz;
	}
	
	public void setPerformanceCurves4Edge1800Mhz(String performanceCurves4Edge1800Mhz) {
		this.performanceCurves4Edge1800Mhz = performanceCurves4Edge1800Mhz;
	}
	
	@Column(name = "performanceCurves4Edge900Mhz")
	public String getPerformanceCurves4Edge900Mhz() {
		return performanceCurves4Edge900Mhz;
	}
	
	public void setPerformanceCurves4Edge900Mhz(String performanceCurves4Edge900Mhz) {
		this.performanceCurves4Edge900Mhz = performanceCurves4Edge900Mhz;
	}
	
	@Column(name = "performanceCurves4Gprs1800Mhz")
	public String getPerformanceCurves4Gprs1800Mhz() {
		return performanceCurves4Gprs1800Mhz;
	}
	
	public void setPerformanceCurves4Gprs1800Mhz(String performanceCurves4Gprs1800Mhz) {
		this.performanceCurves4Gprs1800Mhz = performanceCurves4Gprs1800Mhz;
	}
	
	@Column(name = "performanceCurves4Gprs900Mhz")
	public String getPerformanceCurves4Gprs900Mhz() {
		return performanceCurves4Gprs900Mhz;
	}
	
	public void setPerformanceCurves4Gprs900Mhz(String performanceCurves4Gprs900Mhz) {
		this.performanceCurves4Gprs900Mhz = performanceCurves4Gprs900Mhz;
	}
	
	@Column(name = "show_95_98_100_Values")
	public Boolean getShow_95_98_100_Values() {
		return show_95_98_100_Values;
	}
	
	public void setShow_95_98_100_Values(Boolean show_95_98_100Values) {
		show_95_98_100_Values = show_95_98_100Values;
	}
	
	@Column(name = "spareNbPcmChanDIThreshold")
	public Long getSpareNbPcmChanDIThreshold() {
		return spareNbPcmChanDIThreshold;
	}
	
	public void setSpareNbPcmChanDIThreshold(Long spareNbPcmChanDIThreshold) {
		this.spareNbPcmChanDIThreshold = spareNbPcmChanDIThreshold;
	}
	
	@Column(name = "spareTrputDIThreshold")
	public Float getSpareTrputDIThreshold() {
		return spareTrputDIThreshold;
	}
	
	public void setSpareTrputDIThreshold(Float spareTrputDIThreshold) {
		this.spareTrputDIThreshold = spareTrputDIThreshold;
	}
	
	@Column(name = "RegionTech")
	public String getVersionTech() {
		return versionTech;
	}
	
	public void setVersionTech(String versionTech) {
		this.versionTech = versionTech;
	}
	
	@Column(name = "HandoverMatrix4GsmCells")
	public String getHandoverMatrix4GsmCells() {
		return handoverMatrix4GsmCells;
	}
	
	public void setHandoverMatrix4GsmCells(String handoverMatrix4GsmCells) {
		this.handoverMatrix4GsmCells = handoverMatrix4GsmCells;
	}
	
	@Column(name = "handoverMatrix4ThreeGCells")
	public String getHandoverMatrix4ThreeGCells() {
		return handoverMatrix4ThreeGCells;
	}
	
	public void setHandoverMatrix4ThreeGCells(String handoverMatrix4ThreeGCells) {
		this.handoverMatrix4ThreeGCells = handoverMatrix4ThreeGCells;
	}
	
	@Column(name = "gsmNationalRoamingArea")
	public String getGsmNationalRoamingArea() {
		return gsmNationalRoamingArea;
	}
	
	public void setGsmNationalRoamingArea(String gsmNationalRoamingArea) {
		this.gsmNationalRoamingArea = gsmNationalRoamingArea;
	}
	
	@Column(name = "threeGNationalRoamingArea")
	public String getThreeGNationalRoamingArea() {
		return threeGNationalRoamingArea;
	}
	
	public void setThreeGNationalRoamingArea(String threeGNationalRoamingArea) {
		this.threeGNationalRoamingArea = threeGNationalRoamingArea;
	}
	
	@Column(name = "gsmKeepTogetherCellClusters")
	public String getGsmKeepTogetherCellClusters() {
		return gsmKeepTogetherCellClusters;
	}
	
	public void setGsmKeepTogetherCellClusters(String gsmKeepTogetherCellClusters) {
		this.gsmKeepTogetherCellClusters = gsmKeepTogetherCellClusters;
	}
	
	@Column(name = "threeGKeepTogetherCellClusters")
	public String getThreeGKeepTogetherCellClusters() {
		return threeGKeepTogetherCellClusters;
	}
	
	public void setThreeGKeepTogetherCellClusters(String threeGKeepTogetherCellClusters) {
		this.threeGKeepTogetherCellClusters = threeGKeepTogetherCellClusters;
	}
	
	@Column(name = "lockedBscs4OptimiseBscSas")
	public String getLockedBscs4OptimiseBscSas() {
		return lockedBscs4OptimiseBscSas;
	}
	
	public void setLockedBscs4OptimiseBscSas(String lockedBscs4OptimiseBscSas) {
		this.lockedBscs4OptimiseBscSas = lockedBscs4OptimiseBscSas;
	}
	
	@Column(name = "lockedBtss4OptimiseBscSas")
	public String getLockedBtss4OptimiseBscSas() {
		return lockedBtss4OptimiseBscSas;
	}
	
	public void setLockedBtss4OptimiseBscSas(String lockedBtss4OptimiseBscSas) {
		this.lockedBtss4OptimiseBscSas = lockedBtss4OptimiseBscSas;
	}
	
	@Column(name = "lockedNbs4OptimiseRncSas")
	public String getLockedNbs4OptimiseRncSas() {
		return lockedNbs4OptimiseRncSas;
	}
	
	public void setLockedNbs4OptimiseRncSas(String lockedNbs4OptimiseRncSas) {
		this.lockedNbs4OptimiseRncSas = lockedNbs4OptimiseRncSas;
	}
	
	@Column(name = "lockedRncs4OptimiseRncSas")
	public String getLockedRncs4OptimiseRncSas() {
		return lockedRncs4OptimiseRncSas;
	}
	
	public void setLockedRncs4OptimiseRncSas(String lockedRncs4OptimiseRncSas) {
		this.lockedRncs4OptimiseRncSas = lockedRncs4OptimiseRncSas;
	}
	
	@Override
	public String toString() {
		
		return getName();
	}
	
	@Column(name = "OPTICALSAFETYANDREPAIRMARGIN")
	public Float getOpticalSafetyAndRepairMargin() {
		return opticalSafetyAndRepairMargin;
	}
	
	public void setOpticalSafetyAndRepairMargin(Float opticalSafetyAndRepairMargin) {
		this.opticalSafetyAndRepairMargin = opticalSafetyAndRepairMargin;
	}
	
	@Column(name = "DISPERSIONMARGIN")
	public Float getDispersionMargin() {
		return dispersionMargin;
	}
	
	public void setDispersionMargin(Float dispersionMargin) {
		this.dispersionMargin = dispersionMargin;
	}
	
	@Column(name = "dimQoSTarget4Ggsns")
	public String getDimQoSTarget4Ggsns() {
		if(dimQoSTarget4Ggsns != null)
			return dimQoSTarget4Ggsns;
		else
			return "100%";
	}
	
	public void setDimQoSTarget4Ggsns(String dimQoSTarget4Ggsns) {
		this.dimQoSTarget4Ggsns = dimQoSTarget4Ggsns;
	}
	
	@Column(name = "dimQoSTarget4Sgsns")
	public String getDimQoSTarget4Sgsns() {
		if(dimQoSTarget4Sgsns != null)
			return dimQoSTarget4Sgsns;
		else
			return "100%";
	}
	
	public void setDimQoSTarget4Sgsns(String dimQoSTarget4Sgsns) {
		this.dimQoSTarget4Sgsns = dimQoSTarget4Sgsns;
	}
	
	@Column(name = "LastCsSimulationDate")
	public String getLastCsSimulationDate() {
		return lastCsSimulationDate;
	}
	
	public void setLastCsSimulationDate(String lastCsSimulationDate) {
		this.lastCsSimulationDate = lastCsSimulationDate;
		
	}
	
	@Column(name = "mobilityThresholdForGgsn")
	public Float getMobilityThresholdForGgsn() {
		if(mobilityThresholdForGgsn != null)
			return mobilityThresholdForGgsn;
		else
			return 0f;
	}
	
	public void setMobilityThresholdForGgsn(Float mobilityThresholdForGgsn) {
		this.mobilityThresholdForGgsn = mobilityThresholdForGgsn;
	}
	
	@Column(name = "mobilityThresholdForMsc")
	public Float getMobilityThresholdForMsc() {
		if(mobilityThresholdForMsc != null)
			return mobilityThresholdForMsc;
		else
			return 0f;
	}
	
	public void setMobilityThresholdForMsc(Float mobilityThresholdForMsc) {
		this.mobilityThresholdForMsc = mobilityThresholdForMsc;
	}
	
	@Column(name = "mobilityThresholdForSgsn")
	public Float getMobilityThresholdForSgsn() {
		if(mobilityThresholdForSgsn != null)
			return mobilityThresholdForSgsn;
		else
			return 0f;
	}
	
	public void setMobilityThresholdForSgsn(Float mobilityThresholdForSgsn) {
		this.mobilityThresholdForSgsn = mobilityThresholdForSgsn;
	}
	
	@Column(name = "NodeBVlanLowerBound")
	public Long getNodeBVlanLowerBound() {
		if(nodeBVlanLowerBound != null)
			return nodeBVlanLowerBound;
		return Long.valueOf(NptConstants.minVlanIdValue);
	}
	
	public void setNodeBVlanLowerBound(Long nodeBVlanLowerBound) {
		this.nodeBVlanLowerBound = nodeBVlanLowerBound;
	}
	
	@Column(name = "NodeBVlanHigherBound")
	public Long getNodeBVlanHigherBound() {
		if(nodeBVlanHigherBound != null)
			return nodeBVlanHigherBound;
		return Long.valueOf(NptConstants.maxVlanIdValue);
	}
	
	public void setNodeBVlanHigherBound(Long nodeBVlanHigherBound) {
		this.nodeBVlanHigherBound = nodeBVlanHigherBound;
	}
	
	@Column(name = "BtsVlanLowerBound")
	public Long getBtsVlanLowerBound() {
		if(btsVlanLowerBound != null)
			return btsVlanLowerBound;
		return Long.valueOf(NptConstants.minVlanIdValue);
	}
	
	public void setBtsVlanLowerBound(Long btsVlanLowerBound) {
		this.btsVlanLowerBound = btsVlanLowerBound;
	}
	
	@Column(name = "BtsVlanHigherBound")
	public Long getBtsVlanHigherBound() {
		if(btsVlanHigherBound != null)
			return btsVlanHigherBound;
		return Long.valueOf(NptConstants.maxVlanIdValue);

	}
	
	public void setBtsVlanHigherBound(Long btsVlanHigherBound) {
		this.btsVlanHigherBound = btsVlanHigherBound;
	}
	
	@Column(name = "ENodeBVlanLowerBound")
	public Long getENodeBVlanLowerBound() {
		if(eNodeBVlanLowerBound != null)
			return eNodeBVlanLowerBound;
		return Long.valueOf(NptConstants.minVlanIdValue);
	}
	
	public void setENodeBVlanLowerBound(Long eNodeBVlanLowerBound) {
		this.eNodeBVlanLowerBound = eNodeBVlanLowerBound;
	}
	
	@Column(name = "ENodeBVlanHigherBound")
	public Long getENodeBVlanHigherBound() {
		if(eNodeBVlanHigherBound != null)
			return eNodeBVlanHigherBound;
		return Long.valueOf(NptConstants.maxVlanIdValue);
	}
	
	public void setENodeBVlanHigherBound(Long eNodeBVlanHigherBound) {
		this.eNodeBVlanHigherBound = eNodeBVlanHigherBound;
	}
	
	@Column(name = "network_id", nullable = false)
	@XmlIDREF
	public String getNetwork() {

		return network;
	}
	
	@Id
	@Column(name = "versionid", unique = true, nullable = false, scale = 0)
	public String getId() {
		return this.id;
	}
	
	public void setVersionid(String versionid) {
		this.id = versionid;
	}
	
	public void setNetwork(String network) {
		this.network = network;
	}
	
	@Column(name = "name", length = 100)
	@PropertyUI(displayName = "Name", order = 0)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "INITIALIZED")
	public boolean isInitialized() {
		return initialized;
	}
	
	public void setInitialized(boolean initialized) {
		this.initialized = initialized;
	}
	
	@Column(name = "MAINVERSION")
	public boolean isMainVersion() {
		return mainVersion;
	}
	
	public void setMainVersion(boolean mainVersion) {
		this.mainVersion = mainVersion;
	}
	
	@Column(name = "UPDATEBALEBYIMPORTER")
	@PropertyUI(displayName = "Updated By Importer", order = 3)
	public boolean isUpdatableByImporter() {
		return updatableByImporter;
	}
	
	public void setUpdatableByImporter(boolean updatableByImporter) {
		this.updatableByImporter = updatableByImporter;
	}
	
	@Column(name = "READONLY")
	@PropertyUI(displayName = "Read Only", order = 1)
	public boolean isReadOnly() {
		return readOnly;
	}
	
	public void setReadOnly(boolean readOnly) {
		this.readOnly = readOnly;
	}
	
	@Column(name = "ACTIVATIONSTATUS", length = 16)
	@Enumerated(value = EnumType.STRING)
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}
	
	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}
	
	@Column(name = "VERSIONTYPE", length = 45)
	@Enumerated(value = EnumType.STRING)
	public VersionType getVersionType() {
		return versionType;
	}
	
	public void setVersionType(VersionType versionType) {
		this.versionType = versionType;
	}
	
	@Column(name = "EmptyBeforeUpdate")
	@PropertyUI(displayName = "Empty Before Update", order = 4)
	public boolean isEmptyBeforeUpdate() {
		return emptyBeforeUpdate;
	}
	
	public void setEmptyBeforeUpdate(boolean emptyBeforeUpdate) {
		this.emptyBeforeUpdate = emptyBeforeUpdate;
	}
	
	@Column(name = "DEFAULTVERSION")
	@PropertyUI(displayName = "Default Version", order = 2)
	public boolean isDefaultVersion() {
		return defaultVersion;
	}
	
	public void setDefaultVersion(boolean defaultVersion) {
		this.defaultVersion = defaultVersion;
	}
	
	@Column(name = "apply_circuit")
	@PropertyUI(displayName = "Apply Circuit", order = 5)
	public boolean isApplyCircuit() {
		return applyCircuit;
	}
	
	public void setApplyCircuit(boolean applyCircuit) {
		this.applyCircuit = applyCircuit;
	}

 	@Column(name = "MCC")
	public String getMcc() {
	    return mcc;
    }

	public void setMcc(String mcc) {
	    this.mcc = mcc;
    }
	
 	@Column(name = "MNC")
	public String getMnc() {
	    return mnc;
    }

	public void setMnc(String mnc) {
	    this.mnc = mnc;
    }

	public String getRoutingTableSource() {
	    return routingTableSource;
    }

	@Column(name = "RoutingTableSource")
	public void setRoutingTableSource(String routingTableSource) {
	    this.routingTableSource = routingTableSource;
    }
 
	
	
	public void unlockVersion() {
		versionLock.unlock();
		lockingUser = null;
	}
	
	@Transient
	@XmlTransient
	public boolean isLocked(){
		return versionLock.isLocked();
	}
 
	
	@Transient
	@XmlTransient
	public String getLockingUser() {
		return lockingUser;
	}
	
	@Transient
	@XmlTransient
	public String getIdVersion() {
		return getId();
	}
	
	@Transient
	@XmlTransient
	public String getID_NPT() {		
		return getId();
	}
 
	@Override
	@Transient
	@XmlTransient
	public Version getNptView() {
		return this;
	}
	
	@Override
	public int compareTo(Object o) {		
		return toString().compareTo(o.toString());
	}

	
	@Column(name="ID_NUMBER")
	public Long getIdNumber() {
		return idNumber;
	}

	public void setIdNumber(Long idNumber) {
		this.idNumber = idNumber;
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