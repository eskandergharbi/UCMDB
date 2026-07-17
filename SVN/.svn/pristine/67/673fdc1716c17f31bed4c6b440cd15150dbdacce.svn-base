package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "MSS")
public class Mss extends Node<Mss> {

	// 7 local General Attributes
	private String softwareVersion;
	private String mssRange;// MSS Number Range e.g:Handover : 931005000-931005099
	private String elementNodeId;

	private Integer countryCode;// e.g 961
	private Integer networkCode;// e.g 03
	private Integer iPrefix;// International Prefix
	private Integer nPrefix;// National Prefix
	private Integer subscribers;// # of Subscribers

	// 13 Dimensioning Attributes
	private Float maxErlangs;// Max # of Erlangs
	private Integer maxSubscribers;// Max # of Subscribers
	private Integer maxBscs;// Max # of BSCs
	private Integer maxRncs;// Max # of RNCs
	private Integer maxLinksInterfaceBoard;// Max links per interface board
	private Integer maxLinksSignalingBoard;// Max links per signaling board
	private Integer maxPagingCap;// Maximum paging capacity
	private Integer maxSignalingCards;// Max # of signaling cards
	private Integer maxInterfaceCards;// Max # of Interface cards
	private Integer maxE1PerBoard;// Max # E1 per board
	private Integer maxStmPerBoard;// Max # STM per board
	private Integer maxSignalLinksPerBoard;// Max # Signaling links per board
	private Integer mssBhca;// MSS BHCA

	private Double max2GErlangs;
	private Integer max2GCells;
	private Integer max2GSubscribers;
	private Integer maxBcchSdcch;
	private Integer maxTrxs;
	private Integer max2GErlangs4EachLocArea;
	private Integer max2GCells4EachLocArea;
	private Integer max2GSubscribers4EachLocArea;
	private Integer maxBcchSdcch4EachLocArea;
	private Integer maxTrxs4EachLocArea;

	private Double max3GErlangs;
	private Integer max3GCells;
	private Integer max3GSubscribers;
	private Double max3GErlangs4EachLocArea;
	private Integer max3GCells4EachLocArea;
	private Integer max3GSubscribers4EachLocArea;

	private boolean poolMss;

	public final static String MSS = "mss";

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Contructors
	/** Default Constructor */
	public Mss() {
		super();
		setNeType(PossibleNodeType.MSS);
		setSelectedOnGis(false);
		setOnSiteNumber(0);
	}

	/** Minimal Constructor */
	public Mss(String id) {
		this();
		this.id = id;
	}

	public Mss(String objectId, String neName, String site, String type) {
		super();
		this.objectId = objectId;
		this.name = neName;
		this.site = site;
		this.instanceType = type;
	}

	// Property accessors
	@Id
	@Column(name = "MssID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SiteID")
	@XmlIDREF
	public String getSite() {
		return this.site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "MssTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String mssType) {
		this.instanceType = mssType;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	@Override
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "softwareVersion")
	public String getSoftwareVersion() {
		return softwareVersion;
	}

	public void setSoftwareVersion(String softwareVersion) {
		this.softwareVersion = softwareVersion;
	}

	@Column(name = "mssRange")
	public String getMssRange() {
		return mssRange;
	}

	public void setMssRange(String mssRange) {
		this.mssRange = mssRange;
	}

	@Column(name = "countryCode")
	public Integer getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(Integer countryCode) {
		this.countryCode = countryCode;
	}

	@Column(name = "networkCode")
	public Integer getNetworkCode() {
		return networkCode;
	}

	public void setNetworkCode(Integer networkCode) {
		this.networkCode = networkCode;
	}

	@Column(name = "iPrefix")
	public Integer getIPrefix() {
		return iPrefix;
	}

	public void setIPrefix(Integer iPrefix) {
		this.iPrefix = iPrefix;
	}

	@Column(name = "nPrefix")
	public Integer getNPrefix() {
		return nPrefix;
	}

	public void setNPrefix(Integer nPrefix) {
		this.nPrefix = nPrefix;
	}

	@Column(name = "subscribers")
	public Integer getSubscribers() {
		return subscribers;
	}

	public void setSubscribers(Integer subscribers) {
		this.subscribers = subscribers;
	}

	@Column(name = "maxErlangs")
	public Float getMaxErlangs() {
		return maxErlangs;
	}

	public void setMaxErlangs(Float maxErlangs) {
		this.maxErlangs = maxErlangs;
	}

	@Column(name = "maxSubscribers")
	public Integer getMaxSubscribers() {
		return maxSubscribers;
	}

	public void setMaxSubscribers(Integer maxSubscribers) {
		this.maxSubscribers = maxSubscribers;
	}

	@Column(name = "maxBscs")
	public Integer getMaxBscs() {
		return maxBscs;
	}

	public void setMaxBscs(Integer maxBscs) {
		this.maxBscs = maxBscs;
	}

	@Column(name = "maxRncs")
	public Integer getMaxRncs() {
		return maxRncs;
	}

	public void setMaxRncs(Integer maxRncs) {
		this.maxRncs = maxRncs;
	}

	@Column(name = "maxLinksInterfaceBoard")
	public Integer getMaxLinksInterfaceBoard() {
		return maxLinksInterfaceBoard;
	}

	public void setMaxLinksInterfaceBoard(Integer maxLinksInterfaceBoard) {
		this.maxLinksInterfaceBoard = maxLinksInterfaceBoard;
	}

	@Column(name = "maxLinksSignalingBoard")
	public Integer getMaxLinksSignalingBoard() {
		return maxLinksSignalingBoard;
	}

	public void setMaxLinksSignalingBoard(Integer maxLinksSignalingBoard) {
		this.maxLinksSignalingBoard = maxLinksSignalingBoard;
	}

	@Column(name = "maxPagingCap")
	public Integer getMaxPagingCap() {
		return maxPagingCap;
	}

	public void setMaxPagingCap(Integer maxPagingCap) {
		this.maxPagingCap = maxPagingCap;
	}

	@Column(name = "maxSignalingCards")
	public Integer getMaxSignalingCards() {
		return maxSignalingCards;
	}

	public void setMaxSignalingCards(Integer maxSignalingCards) {
		this.maxSignalingCards = maxSignalingCards;
	}

	@Column(name = "maxInterfaceCards")
	public Integer getMaxInterfaceCards() {
		return maxInterfaceCards;
	}

	public void setMaxInterfaceCards(Integer maxInterfaceCards) {
		this.maxInterfaceCards = maxInterfaceCards;
	}

	@Column(name = "maxE1PerBoard")
	public Integer getMaxE1PerBoard() {
		return maxE1PerBoard;
	}

	public void setMaxE1PerBoard(Integer maxE1PerBoard) {
		this.maxE1PerBoard = maxE1PerBoard;
	}

	@Column(name = "maxStmPerBoard")
	public Integer getMaxStmPerBoard() {
		return maxStmPerBoard;
	}

	public void setMaxStmPerBoard(Integer maxStmPerBoard) {
		this.maxStmPerBoard = maxStmPerBoard;
	}

	@Column(name = "maxSignalLinksPerBoard")
	public Integer getMaxSignalLinksPerBoard() {
		return maxSignalLinksPerBoard;
	}

	public void setMaxSignalLinksPerBoard(Integer maxSignalLinksPerBoard) {
		this.maxSignalLinksPerBoard = maxSignalLinksPerBoard;
	}

	@Column(name = "mssBhca")
	public Integer getMssBhca() {
		return mssBhca;
	}

	public void setMssBhca(Integer mssBhca) {
		this.mssBhca = mssBhca;
	}

	@Column(name = "POOLMSS")
	public boolean isPoolMss() {
		return poolMss;
	}

	public void setPoolMss(boolean poolMss) {
		this.poolMss = poolMss;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	public boolean compare(Mss mss) {

		if (mss == null) {
			return false;
		}
		if (id.equals(mss.getId())) {
			return true;
		} else if (mss.getObjectId() != null && objectId != null && objectId.equals(mss.getObjectId())) {
			return true;
		} else if (mss.getName() != null && name != null && name.equals(mss.getName())) {
			return true;
		}
		return false;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.MSS;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Column(name = "max2GErlangs")
	public Double getMax2GErlangs() {
		return max2GErlangs;
	}

	public void setMax2GErlangs(Double max2gErlangs) {
		max2GErlangs = max2gErlangs;
	}

	@Column(name = "max2GCells")
	public Integer getMax2GCells() {
		return max2GCells;
	}

	public void setMax2GCells(Integer max2gCells) {
		max2GCells = max2gCells;
	}

	@Column(name = "max2GSubscribers")
	public Integer getMax2GSubscribers() {
		return max2GSubscribers;
	}

	public void setMax2GSubscribers(Integer max2gSubscribers) {
		max2GSubscribers = max2gSubscribers;
	}

	@Column(name = "maxBcchSdcch")
	public Integer getMaxBcchSdcch() {
		return maxBcchSdcch;
	}

	public void setMaxBcchSdcch(Integer maxBcchSdcch) {
		this.maxBcchSdcch = maxBcchSdcch;
	}

	@Column(name = "maxTrxs")
	public Integer getMaxTrxs() {
		return maxTrxs;
	}

	public void setMaxTrxs(Integer maxTrxs) {
		this.maxTrxs = maxTrxs;
	}

	@Column(name = "max2GErlangs4EachLocArea")
	public Integer getMax2GErlangs4EachLocArea() {
		return max2GErlangs4EachLocArea;
	}

	public void setMax2GErlangs4EachLocArea(Integer max2gErlangs4EachLocArea) {
		max2GErlangs4EachLocArea = max2gErlangs4EachLocArea;
	}

	@Column(name = "max2GCells4EachLocArea")
	public Integer getMax2GCells4EachLocArea() {
		return max2GCells4EachLocArea;
	}

	public void setMax2GCells4EachLocArea(Integer max2gCells4EachLocArea) {
		max2GCells4EachLocArea = max2gCells4EachLocArea;
	}

	@Column(name = "max2GSubscribers4EachLocArea")
	public Integer getMax2GSubscribers4EachLocArea() {
		return max2GSubscribers4EachLocArea;
	}

	public void setMax2GSubscribers4EachLocArea(Integer max2gSubscribers4EachLocArea) {
		max2GSubscribers4EachLocArea = max2gSubscribers4EachLocArea;
	}

	@Column(name = "maxBcchSdcch4EachLocArea")
	public Integer getMaxBcchSdcch4EachLocArea() {
		return maxBcchSdcch4EachLocArea;
	}

	public void setMaxBcchSdcch4EachLocArea(Integer maxBcchSdcch4EachLocArea) {
		this.maxBcchSdcch4EachLocArea = maxBcchSdcch4EachLocArea;
	}

	@Column(name = "maxTrxs4EachLocArea")
	public Integer getMaxTrxs4EachLocArea() {
		return maxTrxs4EachLocArea;
	}

	public void setMaxTrxs4EachLocArea(Integer maxTrxs4EachLocArea) {
		this.maxTrxs4EachLocArea = maxTrxs4EachLocArea;
	}

	@Column(name = "max3GErlangs")
	public Double getMax3GErlangs() {
		return max3GErlangs;
	}

	public void setMax3GErlangs(Double max3gErlangs) {
		max3GErlangs = max3gErlangs;
	}

	@Column(name = "max3GCells")
	public Integer getMax3GCells() {
		return max3GCells;
	}

	public void setMax3GCells(Integer max3gCells) {
		max3GCells = max3gCells;
	}

	@Column(name = "max3GSubscribers")
	public Integer getMax3GSubscribers() {
		return max3GSubscribers;
	}

	public void setMax3GSubscribers(Integer max3gSubscribers) {
		max3GSubscribers = max3gSubscribers;
	}

	@Column(name = "max3GErlangs4EachLocArea")
	public Double getMax3GErlangs4EachLocArea() {
		return max3GErlangs4EachLocArea;
	}

	public void setMax3GErlangs4EachLocArea(Double max3gErlangs4EachLocArea) {
		max3GErlangs4EachLocArea = max3gErlangs4EachLocArea;
	}

	@Column(name = "max3GCells4EachLocArea")
	public Integer getMax3GCells4EachLocArea() {
		return max3GCells4EachLocArea;
	}

	public void setMax3GCells4EachLocArea(Integer max3gCells4EachLocArea) {
		max3GCells4EachLocArea = max3gCells4EachLocArea;
	}

	@Column(name = "max3GSubscribers4EachLocArea")
	public Integer getMax3GSubscribers4EachLocArea() {
		return max3GSubscribers4EachLocArea;
	}

	public void setMax3GSubscribers4EachLocArea(Integer max3gSubscribers4EachLocArea) {
		max3GSubscribers4EachLocArea = max3gSubscribers4EachLocArea;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public Mss getNptView() {
		return this;
	}

	@Override
	public Mss copy() {
		Mss aNewMSS = copyViewPart();

		return aNewMSS;
	}

	private Mss copyViewPart() {
		Mss newInstance = new Mss();
		copyNodeProperties(newInstance);
		newInstance.setId(getId());
		newInstance.setVersionId(getVersionId());
		newInstance.setSoftwareVersion(softwareVersion);
		newInstance.setMssRange(mssRange);
		newInstance.setElementNodeId(elementNodeId);
		newInstance.setCountryCode(countryCode);
		newInstance.setNetworkCode(networkCode);
		newInstance.setIPrefix(iPrefix);
		newInstance.setNPrefix(nPrefix);
		newInstance.setSubscribers(getSubscribers());
		newInstance.setMaxErlangs(maxErlangs);
		newInstance.setMaxSubscribers(maxSubscribers);
		newInstance.setMaxBscs(maxBscs);
		newInstance.setMaxRncs(maxRncs);
		newInstance.setMaxLinksInterfaceBoard(maxLinksInterfaceBoard);
		newInstance.setMaxLinksSignalingBoard(maxLinksSignalingBoard);
		newInstance.setMaxPagingCap(maxPagingCap);
		newInstance.setMaxSignalingCards(maxSignalingCards);
		newInstance.setMaxInterfaceCards(maxInterfaceCards);
		newInstance.setMaxE1PerBoard(maxE1PerBoard);
		newInstance.setMaxStmPerBoard(maxStmPerBoard);
		newInstance.setMaxSignalLinksPerBoard(maxSignalLinksPerBoard);
		newInstance.setMssBhca(mssBhca);
		newInstance.setMax2GErlangs(getMax2GErlangs());
		newInstance.setMax2GCells(getMax2GCells());
		newInstance.setMax2GSubscribers(getMax2GSubscribers());
		newInstance.setMaxBcchSdcch(maxBcchSdcch);
		newInstance.setMaxTrxs(maxTrxs);
		newInstance.setMax2GErlangs4EachLocArea(getMax2GErlangs4EachLocArea());
		newInstance.setMax2GCells4EachLocArea(getMax2GCells4EachLocArea());
		newInstance.setMax2GSubscribers4EachLocArea(getMax2GSubscribers4EachLocArea());
		newInstance.setMaxBcchSdcch4EachLocArea(maxBcchSdcch4EachLocArea);
		newInstance.setMaxTrxs4EachLocArea(maxTrxs4EachLocArea);
		newInstance.setMax3GErlangs(getMax3GErlangs());
		newInstance.setMax3GCells(getMax3GCells());
		newInstance.setMax3GSubscribers(getMax3GSubscribers());
		newInstance.setMax3GErlangs4EachLocArea(getMax3GErlangs4EachLocArea());
		newInstance.setMax3GCells4EachLocArea(getMax3GCells4EachLocArea());
		newInstance.setMax3GSubscribers4EachLocArea(getMax3GSubscribers4EachLocArea());
		newInstance.setPoolMss(poolMss);
		// missing part
		return newInstance;
	}

	@Transient
	public String getSiteid() {
		if (getSite() != null)
			return getSite();
		return "";
	}

	@Transient
	public String getTypeID() {
		if (getType() != null)
			return getType();
		return "";
	}

	@Transient
	@XmlTransient
	public String getMssType() {
		return getType();
	}

	public void setMssType(String mssType) {
		setType(mssType);
	}
 
	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Transient
	public String getMcc() {
		return "";
	}

	@Transient
	public String getMnc() {
		return "";
	}

	@Transient
	public String getOamIp() {
		return "";
	}

}
