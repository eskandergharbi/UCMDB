package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.LogicalConnection;

@Entity
@Table(name = "MSS_VW")
public class InvMss extends InvNode {
	

	private static final long serialVersionUID = 5009003515423985139L;
	private String softwareVersion;
	private String mssRange;
	private Integer countryCode;
	private Integer networkCode;
	private Integer iPrefix;
	private Integer nPrefix;
	private Integer subscribers;
	private Float maxerLangs;
	private Integer maxSubscribers;
	private Integer maxBscs;
	private Integer maxRncs;
	private Integer maxLinksInterfaceBoard;
	private Integer maxLinksSignalingBoard;
	private Integer maxPagingCap;
	private Integer maxSignalingCards;
	private Integer maxInterfaceCards;
	private Integer maxe1PerBoard;
	private Integer maxsTmperBoard;
	private Integer maxSignalLinksPerBoard;
	private Integer mssBhCa;
	private String ElementNodeId;
	private Double max2GErlangs;
	private Integer max2GCells;
	private Integer max2GSubscribers;
	private Integer maxBcChSDcCh;
	private Integer maxTrxs;
	private Integer max2GErlangs4EachLocarea;
	private Integer max2GCells4EachLocarea;
	private Integer max2GSubscribers4EachLocarea;
	private Integer maxBcChsDcch4EachLocarea;
	private Integer maxTrxs4EachLocarea;
	private Double max3GErlangs;
	private Integer max3GCells;
	private Integer max3GSubscribers;
	private Double max3GErlangs4EachLocarea;
	private Integer max3GCells4EachLocarea;
	private Integer max3GSubscribers4EachLocarea;
	private List<LogicalConnection> logicalConnections;

	private Set<InvNode> connectedSgsn = new HashSet<InvNode>();
	private Set<InvNode> connectedMme = new HashSet<InvNode>();
	private Set<InvNode> connectedMscMss = new HashSet<InvNode>();
	private Set<InvNode> servedBsc = new HashSet<InvNode>();
	private Set<InvNode> servingMgw = new HashSet<InvNode>();
	private Set<InvNode> servedRnc = new HashSet<InvNode>();
	private Set<InvNode> servingHlrHss = new HashSet<InvNode>();
	private Set<InvLocationArea> serving2GLac = new HashSet<InvLocationArea>();
	private Set<InvLocationArea> serving3GLac = new HashSet<InvLocationArea>();
	

	
	public InvMss() {
		setNodeType(PossibleNodeType.MSS);
	}

	@Id
	@Column(name = "mssid")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Object ID", order = 0)
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}

	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@PropertyUI(displayName = "MSS Name", order = 1)
	@Column(name = "Name", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}

	@Override
 	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}

	@Override
	@PropertyUI(displayName = "MSS Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return super.getTypeName();
	}

	@PropertyUI(displayName = "Software Version", order = 4)
	@Column(name = "SOFTWAREVERSION", length = 100)
	public String getSoftwareVersion() {
		return softwareVersion;
	}

	public void setSoftwareVersion(String softwareVersion) {
		this.softwareVersion = softwareVersion;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@PropertyUI(displayName = "Number Range", order = 5)
	@Column(name = "MssRange", length = 100)
	public String getMssRange() {
		return mssRange;
	}

	@PropertyUI(displayName = "Country Code", order = 6)
	@Column(name = "CountryCode")
	public Integer getCountryCode() {
		return countryCode;
	}

	@PropertyUI(displayName = "Network Code", order = 7)
	@Column(name = "NetworkCode")
	public Integer getNetworkCode() {
		return networkCode;
	}

	@PropertyUI(displayName = "International Prefix", order = 8)
	@Column(name = "IPrefix")
	public Integer getiPrefix() {
		return iPrefix;
	}

	@PropertyUI(displayName = "National Prefix", order = 9)
	@Column(name = "NPrefix")
	public Integer getnPrefix() {
		return nPrefix;
	}

	@PropertyUI(displayName = "Number Of Subscribers", order = 10)
	@Column(name = "Subscribers")
	public Integer getSubscribers() {
		return subscribers;
	}

	@PropertyUI(displayName = "Max # of Erlangs", order = 11)
	@Column(name = "MaxerLangs")
	public Float getMaxerLangs() {
		return maxerLangs;
	}

	@PropertyUI(displayName = "Max # of Subscribers", order = 12)
	@Column(name = "MaxSubscribers")
	public Integer getMaxSubscribers() {
		return maxSubscribers;
	}

	@PropertyUI(displayName = "Max # of BSCs", order = 13)
	@Column(name = "MaxBscs")
	public Integer getMaxBscs() {
		return maxBscs;
	}

	@PropertyUI(displayName = "Max # of RNCs", order = 14)
	@Column(name = "MaxRncs")
	public Integer getMaxRncs() {
		return maxRncs;
	}

	@PropertyUI(displayName = "Max links per interface board", order = 15)
	@Column(name = "MaxLinksInterfaceBoard")
	public Integer getMaxLinksInterfaceBoard() {
		return maxLinksInterfaceBoard;
	}

	@PropertyUI(displayName = "Max links per signaling board", order = 16)
	@Column(name = "MaxLinksSignalingBoard")
	public Integer getMaxLinksSignalingBoard() {
		return maxLinksSignalingBoard;
	}

	@PropertyUI(displayName = "Max paging capacity", order = 17)
	@Column(name = "MaxPagingCap")
	public Integer getMaxPagingCap() {
		return maxPagingCap;
	}

	@PropertyUI(displayName = "Max # of signaling cards", order = 18)
	@Column(name = "MaxSignalingCards")
	public Integer getMaxSignalingCards() {
		return maxSignalingCards;
	}

	@PropertyUI(displayName = "Max # of Interface cards", order = 19)
	@Column(name = "MaxInterfaceCards")
	public Integer getMaxInterfaceCards() {
		return maxInterfaceCards;
	}

	@PropertyUI(displayName = "Max # E1 per board", order = 20)
	@Column(name = "Maxe1PerBoard")
	public Integer getMaxe1PerBoard() {
		return maxe1PerBoard;
	}

	@PropertyUI(displayName = "Max # STM per board", order = 21)
	@Column(name = "MaxsTmperBoard")
	public Integer getMaxsTmperBoard() {
		return maxsTmperBoard;
	}

	@PropertyUI(displayName = "Max # Signaling links per board", order = 22)
	@Column(name = "MaxSignalLinksPerBoard")
	public Integer getMaxSignalLinksPerBoard() {
		return maxSignalLinksPerBoard;
	}

	@PropertyUI(displayName = "MSS BHCA", order = 23)
	@Column(name = "MssBhCa")
	public Integer getMssBhCa() {
		return mssBhCa;
	}

	@PropertyUI(displayName = "Max 2G Erlangs", order = 24)
	public Double getMax2GErlangs() {
		return max2GErlangs;
	}

	@PropertyUI(displayName = "Max 2G Cells", order = 25)
	public Integer getMax2GCells() {
		return max2GCells;
	}

	@PropertyUI(displayName = "Max 2G Subscribers", order = 26)
	public Integer getMax2GSubscribers() {
		return max2GSubscribers;
	}

	@PropertyUI(displayName = "Max Bcch/Sdcch", order = 27)
	public Integer getMaxBcChSDcCh() {
		return maxBcChSDcCh;
	}

	@PropertyUI(displayName = "Max \\# of Trxs", order = 28)
	public Integer getMaxTrxs() {
		return maxTrxs;
	}

	@PropertyUI(displayName = "Max 2G Erlangs for Each Location Area ", order = 29)
	public Integer getMax2GErlangs4EachLocarea() {
		return max2GErlangs4EachLocarea;
	}

	@PropertyUI(displayName = "Max 2G Cells for Each Location Area ", order = 30)
	public Integer getMax2GCells4EachLocarea() {
		return max2GCells4EachLocarea;
	}

	@PropertyUI(displayName = "Max 2G Subscribers for Each Location Area", order = 31)
	public Integer getMax2GSubscribers4EachLocarea() {
		return max2GSubscribers4EachLocarea;
	}

	@PropertyUI(displayName = "Max Bcch/Sdcch for Each Location Area", order = 32)
	public Integer getMaxBcChsDcch4EachLocarea() {
		return maxBcChsDcch4EachLocarea;
	}

	@PropertyUI(displayName = "Max Trxs for Each Location Area", order = 33)
	public Integer getMaxTrxs4EachLocarea() {
		return maxTrxs4EachLocarea;
	}

	@PropertyUI(displayName = "Max 3G Erlangs", order = 34)
	public Double getMax3GErlangs() {
		return max3GErlangs;
	}

	@PropertyUI(displayName = "Max 3G Cells", order = 35)
	public Integer getMax3GCells() {
		return max3GCells;
	}

	@PropertyUI(displayName = "Max 3G Subscribers", order = 36)
	public Integer getMax3GSubscribers() {
		return max3GSubscribers;
	}

	@PropertyUI(displayName = "Max 3G Erlangs for Each Location Area", order = 37)
	public Double getMax3GErlangs4EachLocarea() {
		return max3GErlangs4EachLocarea;
	}

	@PropertyUI(displayName = "Max 3G Cells for Each Location Area", order = 38)
	public Integer getMax3GCells4EachLocarea() {
		return max3GCells4EachLocarea;
	}

	@PropertyUI(displayName = "Max 3G Subscribers for Each Location Area", order = 39)
	public Integer getMax3GSubscribers4EachLocarea() {
		return max3GSubscribers4EachLocarea;
	}

	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return super.getInsertdate();
	}

	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Override
	@PropertyUI(displayName = "Status", order = 42)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	public void setMssRange(String mssRange) {
		this.mssRange = mssRange;
	}

	@Column(name = "SITE_NAME", length = 100)
	public String getSiteName() {
		return super.getSiteName();
	}
	@Override
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECT_ID", length = 100)
	public String getSiteObjectId() {
		return super.getSiteObjectId();
	}

	@Column(name = "latitude", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@Column(name = "longitude", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}

	@Override
	@Column(name = "INSERTEDBY")
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	@Column(name = "CHANGEDBY")
	public String getChangedby() {
		return super.getChangedby();
	}

	public void setCountryCode(Integer countryCode) {
		this.countryCode = countryCode;
	}

	public void setNetworkCode(Integer networkCode) {
		this.networkCode = networkCode;
	}

	public void setiPrefix(Integer iPrefix) {
		this.iPrefix = iPrefix;
	}

	public void setnPrefix(Integer nPrefix) {
		this.nPrefix = nPrefix;
	}

	public void setSubscribers(Integer subscribers) {
		this.subscribers = subscribers;
	}

	public void setMaxerLangs(Float maxerLangs) {
		this.maxerLangs = maxerLangs;
	}

	public void setMaxSubscribers(Integer maxSubscribers) {
		this.maxSubscribers = maxSubscribers;
	}

	public void setMaxBscs(Integer maxBscs) {
		this.maxBscs = maxBscs;
	}

	public void setMaxRncs(Integer maxRncs) {
		this.maxRncs = maxRncs;
	}

	public void setMaxLinksInterfaceBoard(Integer maxLinksInterfaceBoard) {
		this.maxLinksInterfaceBoard = maxLinksInterfaceBoard;
	}

	public void setMaxLinksSignalingBoard(Integer maxLinksSignalingBoard) {
		this.maxLinksSignalingBoard = maxLinksSignalingBoard;
	}

	public void setMaxPagingCap(Integer maxPagingCap) {
		this.maxPagingCap = maxPagingCap;
	}

	public void setMaxSignalingCards(Integer maxSignalingCards) {
		this.maxSignalingCards = maxSignalingCards;
	}

	public void setMaxInterfaceCards(Integer maxInterfaceCards) {
		this.maxInterfaceCards = maxInterfaceCards;
	}

	public void setMaxe1PerBoard(Integer maxe1PerBoard) {
		this.maxe1PerBoard = maxe1PerBoard;
	}

	public void setMaxsTmperBoard(Integer maxsTmperBoard) {
		this.maxsTmperBoard = maxsTmperBoard;
	}

	public void setMaxSignalLinksPerBoard(Integer maxSignalLinksPerBoard) {
		this.maxSignalLinksPerBoard = maxSignalLinksPerBoard;
	}

	public void setMssBhCa(Integer mssBhCa) {
		this.mssBhCa = mssBhCa;
	}

	public String getElementNodeId() {
		return ElementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		ElementNodeId = elementNodeId;
	}

	public void setMax2GErlangs(Double max2gErlangs) {
		max2GErlangs = max2gErlangs;
	}

	public void setMax2GCells(Integer max2gCells) {
		max2GCells = max2gCells;
	}

	public void setMax2GSubscribers(Integer max2gSubscribers) {
		max2GSubscribers = max2gSubscribers;
	}

	public void setMaxBcChSDcCh(Integer maxBcChSDcCh) {
		this.maxBcChSDcCh = maxBcChSDcCh;
	}

	public void setMaxTrxs(Integer maxTrxs) {
		this.maxTrxs = maxTrxs;
	}

	public void setMax2GErlangs4EachLocarea(Integer max2gErlangs4EachLocarea) {
		max2GErlangs4EachLocarea = max2gErlangs4EachLocarea;
	}

	public void setMax2GCells4EachLocarea(Integer max2gCells4EachLocarea) {
		max2GCells4EachLocarea = max2gCells4EachLocarea;
	}

	public void setMax2GSubscribers4EachLocarea(Integer max2gSubscribers4EachLocarea) {
		max2GSubscribers4EachLocarea = max2gSubscribers4EachLocarea;
	}

	public void setMaxBcChsDcch4EachLocarea(Integer maxBcChsDcch4EachLocarea) {
		this.maxBcChsDcch4EachLocarea = maxBcChsDcch4EachLocarea;
	}

	public void setMaxTrxs4EachLocarea(Integer maxTrxs4EachLocarea) {
		this.maxTrxs4EachLocarea = maxTrxs4EachLocarea;
	}

	public void setMax3GErlangs(Double max3gErlangs) {
		max3GErlangs = max3gErlangs;
	}

	public void setMax3GCells(Integer max3gCells) {
		max3GCells = max3gCells;
	}

	public void setMax3GSubscribers(Integer max3gSubscribers) {
		max3GSubscribers = max3gSubscribers;
	}

	public void setMax3GErlangs4EachLocarea(Double max3gErlangs4EachLocarea) {
		max3GErlangs4EachLocarea = max3gErlangs4EachLocarea;
	}

	public void setMax3GCells4EachLocarea(Integer max3gCells4EachLocarea) {
		max3GCells4EachLocarea = max3gCells4EachLocarea;
	}

	public void setMax3GSubscribers4EachLocarea(Integer max3gSubscribers4EachLocarea) {
		max3GSubscribers4EachLocarea = max3gSubscribers4EachLocarea;
	}

	@Transient
	public List<LogicalConnection> getLogicalConnections() {
		return logicalConnections;
	}

	public void setLogicalConnections(List<LogicalConnection> logicalConnections) {
		this.logicalConnections = logicalConnections;
	}

	@Transient
	public Set<InvNode> getConnectedSgsn() {
		return connectedSgsn;
	}

	public void setConnectedSgsn(Set<InvNode> connectedSgsn) {
		this.connectedSgsn = connectedSgsn;
	}

	@Transient
	public Set<InvNode> getConnectedMme() {
		return connectedMme;
	}

	public void setConnectedMme(Set<InvNode> connectedMme) {
		this.connectedMme = connectedMme;
	}

	@Transient
	public Set<InvNode> getConnectedMscMss() {
		return connectedMscMss;
	}

	public void setConnectedMscMss(Set<InvNode> connectedMscMss) {
		this.connectedMscMss = connectedMscMss;
	}

	@Transient
	public Set<InvNode> getServedBsc() {
		return servedBsc;
	}

	public void setServedBsc(Set<InvNode> servedBsc) {
		this.servedBsc = servedBsc;
	}

	@Transient
	public Set<InvNode> getServingMgw() {
		return servingMgw;
	}

	public void setServingMgw(Set<InvNode> servingMgw) {
		this.servingMgw = servingMgw;
	}

	@Transient
	public Set<InvNode> getServedRnc() {
		return servedRnc;
	}

	public void setServedRnc(Set<InvNode> servedRnc) {
		this.servedRnc = servedRnc;
	}

	@Transient
	public Set<InvNode> getServingHlrHss() {
		return servingHlrHss;
	}

	public void setServingHlrHss(Set<InvNode> servingHlrHss) {
		this.servingHlrHss = servingHlrHss;
	}
	
	@Transient
	public Set<InvLocationArea> getServing2GLac() {
		return serving2GLac;
	}

	public void setServing2GLac(Set<InvLocationArea> serving2GLac) {
		this.serving2GLac = serving2GLac;
	}
	
	@Transient
	public Set<InvLocationArea> getServing3GLac() {
		return serving3GLac;
	}

	public void setServing3GLac(Set<InvLocationArea> serving3GLac) {
		this.serving3GLac = serving3GLac;
	}
	@Override
	@Column(name = "MSSTYPEID", length = 100)
	public String getTypeId() {
		return typeId;
	}
	
	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}

}
