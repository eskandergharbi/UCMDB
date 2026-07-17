package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "MSC_VW")
public class InvMsc extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8719423246475487272L;
 	private String elementNodeId;
	private Double maxNbBcchSdcch4eachLA;
	private Double maxNbTrx4eachLA;
	private Long laOptAvgNbPagingMessagesPerPch;
	private Double maxNbBcchSdcch;
	private Double maxNbTrxs;
	private String priority1APool;
	private String priority2APool;
	private String priority3APool;
	private String priority4APool;

	// Fields for 3G
	private Boolean supportsHsdpa;

	// FOR OPTIMIZATION Attributes
	private Double maxNb2GCells4eachLA;
	private Double maxNb3GCells4eachLA;

	private Double maxNbCsSubscribers4each2GLA;
	private Double maxNbCsSubscribers4each3GLA;
	private Double maxNbErlangs4each2GLA;
	private Double maxNbErlangs4each3GLA;

	private Double maxNb2GCells;
	private Double maxNb3GCells;

	private Double maxNb2GCsSubscribers;
	private Double maxNb3GCsSubscribers;
	private Double max2GNbErlangs;
	private Double max3GNbErlangs;

	private Long laOptReqNb2GLAinsideNRA;
	private Long laOptReqNb3GLAinsideNRA;
	private Long laOptReqNb2GLAoutsideNRA;
	private Long laOptReqNb3GLAoutsideNRA;

	private Long reqNbOf2GLA;
	private Long reqNbOf3GLA;

	private Long msc2GSAOptMaxNbChanges;
	private Long msc3GSAOptMaxNbChanges;
	private Boolean laOptCan2GLAbeCreatedAndDeleted;
	private Boolean laOptCan3GLAbeCreatedAndDeleted;
	private Long laOptMaxNbChanges4each2GLA;
	private Long laOptMaxNbChanges4each3GLA;

	private Long maxNb2GChanges;
	private Long maxNb3GChanges;

	// Attributes
	private Long maxNbCells4eachLA;
	private Long maxNbCsSubscribers4eachLA;
	private Long maxNbErlangs4eachLA;
	private Long maxNbCells;
	private Double maxNbCsSubscribers;
	private Double maxNbErlangs;
	private String laOptPriority;
	private Long laOptReqNbLAinsideNRA;
	private Long laOptReqNbLAoutsideNRA;
	private Long laOptNbRePagingAttempPerMobile;
	private Boolean canBtsOrNodeBCellsHaveDiffLA;
	private Long mscSAOptMaxNbChanges;
	private Boolean laOptCanLAbeCreatedAndDeleted;
	private Long laOptMaxNbChanges4eachLA;
	private Long laOptMaxCellsPerLA2TolerateHPB;

	private Double trafficScaleFactor42GCells;
	private Double trafficScaleFactor43GCells;

	private Integer maxBscs;
	private Integer maxRncs;
	private Integer maxPagingCap;
	private Integer mscBhca;
	private Boolean mscPool;

	private Set<InvNode> connectedMscMss = new HashSet<InvNode>();
	private Set<InvNode> servedMgw = new HashSet<InvNode>();
	private Set<InvNode> servingHlrHss = new HashSet<InvNode>();
	private Set<InvNode> connectedSgsn = new HashSet<InvNode>();
	private Set<InvNode> servedBsc = new HashSet<InvNode>();
	private Set<InvNode> servedRnc = new HashSet<InvNode>();

	
	@Id
	@Column(name = "MSCID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "MSC ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return super.getObjectId();
	}
	
	@PropertyUI(displayName = "MSC Name", order = 1)
	@Column(name = "NAME", length = 100)
	@Override
	public String getName() {
		return super.getName();
	}


	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}
	
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteObjectId() {
		return siteObjectId;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}
 
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	@Override
	@PropertyUI(displayName = "MSC Type", order = 3)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		// TODO Auto-generated method stub
		return super.getTypeName();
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
	@PropertyUI(displayName = "Status", order = 6)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}
	
	@Column(name = "ELEMENTNODEID")
	public String getElementNodeId() {
	    return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
	    this.elementNodeId = elementNodeId;
	}

	@Column(name = "MAXNBBCCHSDCCH4EACHLA")
	public Double getMaxNbBcchSdcch4eachLA() {
	    return maxNbBcchSdcch4eachLA;
	}

	public void setMaxNbBcchSdcch4eachLA(Double maxNbBcchSdcch4eachLA) {
	    this.maxNbBcchSdcch4eachLA = maxNbBcchSdcch4eachLA;
	}

	@Column(name = "MAXNBTRX4EACHLA")
	public Double getMaxNbTrx4eachLA() {
	    return maxNbTrx4eachLA;
	}

	public void setMaxNbTrx4eachLA(Double maxNbTrx4eachLA) {
	    this.maxNbTrx4eachLA = maxNbTrx4eachLA;
	}

	@Column(name = "LAOPTAVGNBPAGINGMESSAGESPERPCH")
	public Long getLaOptAvgNbPagingMessagesPerPch() {
	    return laOptAvgNbPagingMessagesPerPch;
	}

	public void setLaOptAvgNbPagingMessagesPerPch(Long laOptAvgNbPagingMessagesPerPch) {
	    this.laOptAvgNbPagingMessagesPerPch = laOptAvgNbPagingMessagesPerPch;
	}

	@Column(name = "MAXNBBCCHSDCCH")
	public Double getMaxNbBcchSdcch() {
	    return maxNbBcchSdcch;
	}

	public void setMaxNbBcchSdcch(Double maxNbBcchSdcch) {
	    this.maxNbBcchSdcch = maxNbBcchSdcch;
	}

	@Column(name = "MAXNBTRXS")
	public Double getMaxNbTrxs() {
	    return maxNbTrxs;
	}

	public void setMaxNbTrxs(Double maxNbTrxs) {
	    this.maxNbTrxs = maxNbTrxs;
	}

	@Column(name = "PRIORITY1APOOL")
	public String getPriority1APool() {
	    return priority1APool;
	}

	public void setPriority1APool(String priority1aPool) {
	    this.priority1APool = priority1aPool;
	}

	@Column(name = "PRIORITY2APOOL")
	public String getPriority2APool() {
	    return priority2APool;
	}

	public void setPriority2APool(String priority2aPool) {
	    this.priority2APool = priority2aPool;
	}

	@Column(name = "PRIORITY3APOOL")
	public String getPriority3APool() {
	    return priority3APool;
	}

	public void setPriority3APool(String priority3aPool) {
	    this.priority3APool = priority3aPool;
	}

	@Column(name = "PRIORITY4APOOL")
	public String getPriority4APool() {
	    return priority4APool;
	}

	public void setPriority4APool(String priority4aPool) {
	    this.priority4APool = priority4aPool;
	}

	@Column(name = "SUPPORTSHSDPA")
	public Boolean getSupportsHsdpa() {
	    return supportsHsdpa;
	}

	public void setSupportsHsdpa(Boolean supportsHsdpa) {
	    this.supportsHsdpa = supportsHsdpa;
	}

	@Column(name = "MAXNB2GCELLS4EACHLA")
	public Double getMaxNb2GCells4eachLA() {
	    return maxNb2GCells4eachLA;
	}

	public void setMaxNb2GCells4eachLA(Double maxNb2GCells4eachLA) {
	    this.maxNb2GCells4eachLA = maxNb2GCells4eachLA;
	}

	@Column(name = "MAXNB3GCELLS4EACHLA")
	public Double getMaxNb3GCells4eachLA() {
	    return maxNb3GCells4eachLA;
	}

	public void setMaxNb3GCells4eachLA(Double maxNb3GCells4eachLA) {
	    this.maxNb3GCells4eachLA = maxNb3GCells4eachLA;
	}

	@Column(name = "MAXNBCSSUBSCRIBERS4EACH2GLA")
	public Double getMaxNbCsSubscribers4each2GLA() {
	    return maxNbCsSubscribers4each2GLA;
	}

	public void setMaxNbCsSubscribers4each2GLA(Double maxNbCsSubscribers4each2GLA) {
	    this.maxNbCsSubscribers4each2GLA = maxNbCsSubscribers4each2GLA;
	}

	@Column(name = "MAXNBCSSUBSCRIBERS4EACH3GLA")
	public Double getMaxNbCsSubscribers4each3GLA() {
	    return maxNbCsSubscribers4each3GLA;
	}

	public void setMaxNbCsSubscribers4each3GLA(Double maxNbCsSubscribers4each3GLA) {
	    this.maxNbCsSubscribers4each3GLA = maxNbCsSubscribers4each3GLA;
	}

	@Column(name = "MAXNBERLANGS4EACH2GLA")
	public Double getMaxNbErlangs4each2GLA() {
	    return maxNbErlangs4each2GLA;
	}

	public void setMaxNbErlangs4each2GLA(Double maxNbErlangs4each2GLA) {
	    this.maxNbErlangs4each2GLA = maxNbErlangs4each2GLA;
	}

	@Column(name = "MAXNBERLANGS4EACH3GLA")
	public Double getMaxNbErlangs4each3GLA() {
	    return maxNbErlangs4each3GLA;
	}

	public void setMaxNbErlangs4each3GLA(Double maxNbErlangs4each3GLA) {
	    this.maxNbErlangs4each3GLA = maxNbErlangs4each3GLA;
	}

	@Column(name = "MAXNB2GCELLS")
	public Double getMaxNb2GCells() {
	    return maxNb2GCells;
	}

	public void setMaxNb2GCells(Double maxNb2GCells) {
	    this.maxNb2GCells = maxNb2GCells;
	}

	@Column(name = "MAXNB3GCELLS")
	public Double getMaxNb3GCells() {
	    return maxNb3GCells;
	}

	public void setMaxNb3GCells(Double maxNb3GCells) {
	    this.maxNb3GCells = maxNb3GCells;
	}

	@Column(name = "MAXNB2GCSSUBSCRIBERS")
	public Double getMaxNb2GCsSubscribers() {
	    return maxNb2GCsSubscribers;
	}

	public void setMaxNb2GCsSubscribers(Double maxNb2GCsSubscribers) {
	    this.maxNb2GCsSubscribers = maxNb2GCsSubscribers;
	}

	@Column(name = "MAXNB3GCSSUBSCRIBERS")
	public Double getMaxNb3GCsSubscribers() {
	    return maxNb3GCsSubscribers;
	}

	public void setMaxNb3GCsSubscribers(Double maxNb3GCsSubscribers) {
	    this.maxNb3GCsSubscribers = maxNb3GCsSubscribers;
	}

	@Column(name = "MAX2GNBERLANGS")
	public Double getMax2GNbErlangs() {
	    return max2GNbErlangs;
	}

	public void setMax2GNbErlangs(Double max2gNbErlangs) {
	    this.max2GNbErlangs = max2gNbErlangs;
	}

	@Column(name = "MAX3GNBERLANGS")
	public Double getMax3GNbErlangs() {
	    return max3GNbErlangs;
	}

	public void setMax3GNbErlangs(Double max3gNbErlangs) {
	    this.max3GNbErlangs = max3gNbErlangs;
	}
	@Column(name = "LAOPTMAXNBCHANGES4EACH2GLA")
	public Long getLaOptMaxNbChanges4each2GLA() {
	    return laOptMaxNbChanges4each2GLA;
	}

	public void setLaOptMaxNbChanges4each2GLA(Long laOptMaxNbChanges4each2GLA) {
	    this.laOptMaxNbChanges4each2GLA = laOptMaxNbChanges4each2GLA;
	}

	@Column(name = "LAOPTMAXNBCHANGES4EACH3GLA")
	public Long getLaOptMaxNbChanges4each3GLA() {
	    return laOptMaxNbChanges4each3GLA;
	}

	public void setLaOptMaxNbChanges4each3GLA(Long laOptMaxNbChanges4each3GLA) {
	    this.laOptMaxNbChanges4each3GLA = laOptMaxNbChanges4each3GLA;
	}
	
	@Transient
	public Long getMaxNb2GChanges() {
	    return maxNb2GChanges;
	}

	public void setMaxNb2GChanges(Long maxNb2GChanges) {
	    this.maxNb2GChanges = maxNb2GChanges;
	}
	
	@Transient
	public Long getMaxNb3GChanges() {
	    return maxNb3GChanges;
	}

	public void setMaxNb3GChanges(Long maxNb3GChanges) {
	    this.maxNb3GChanges = maxNb3GChanges;
	}

	@Column(name = "MAXNBCELLS4EACHLA")
	public Long getMaxNbCells4eachLA() {
	    return maxNbCells4eachLA;
	}

	public void setMaxNbCells4eachLA(Long maxNbCells4eachLA) {
	    this.maxNbCells4eachLA = maxNbCells4eachLA;
	}

	@Column(name = "MAXNBCSSUBSCRIBERS4EACHLA")
	public Long getMaxNbCsSubscribers4eachLA() {
	    return maxNbCsSubscribers4eachLA;
	}

	public void setMaxNbCsSubscribers4eachLA(Long maxNbCsSubscribers4eachLA) {
	    this.maxNbCsSubscribers4eachLA = maxNbCsSubscribers4eachLA;
	}

	@Column(name = "MAXNBERLANGS4EACHLA")
	public Long getMaxNbErlangs4eachLA() {
	    return maxNbErlangs4eachLA;
	}

	public void setMaxNbErlangs4eachLA(Long maxNbErlangs4eachLA) {
	    this.maxNbErlangs4eachLA = maxNbErlangs4eachLA;
	}

	@Column(name = "MAXNBCELLS")
	public Long getMaxNbCells() {
	    return maxNbCells;
	}

	public void setMaxNbCells(Long maxNbCells) {
	    this.maxNbCells = maxNbCells;
	}

	@Column(name = "MAXNBCSSUBSCRIBERS")
	public Double getMaxNbCsSubscribers() {
	    return maxNbCsSubscribers;
	}

	public void setMaxNbCsSubscribers(Double maxNbCsSubscribers) {
	    this.maxNbCsSubscribers = maxNbCsSubscribers;
	}

	@Column(name = "MAXNBERLANGS")
	public Double getMaxNbErlangs() {
	    return maxNbErlangs;
	}

	public void setMaxNbErlangs(Double maxNbErlangs) {
	    this.maxNbErlangs = maxNbErlangs;
	}

	@Column(name = "LAOPTPRIORITY")
	public String getLaOptPriority() {
	    return laOptPriority;
	}

	public void setLaOptPriority(String laOptPriority) {
	    this.laOptPriority = laOptPriority;
	}

	@Column(name = "LAOPTREQNBLAINSIDENRA")
	public Long getLaOptReqNbLAinsideNRA() {
	    return laOptReqNbLAinsideNRA;
	}

	public void setLaOptReqNbLAinsideNRA(Long laOptReqNbLAinsideNRA) {
	    this.laOptReqNbLAinsideNRA = laOptReqNbLAinsideNRA;
	}

	@Column(name = "LAOPTREQNBLAOUTSIDENRA")
	public Long getLaOptReqNbLAoutsideNRA() {
	    return laOptReqNbLAoutsideNRA;
	}

	public void setLaOptReqNbLAoutsideNRA(Long laOptReqNbLAoutsideNRA) {
	    this.laOptReqNbLAoutsideNRA = laOptReqNbLAoutsideNRA;
	}

	@Column(name = "LAOPTNBREPAGINGATTEMPPERMOBILE")
	public Long getLaOptNbRePagingAttempPerMobile() {
	    return laOptNbRePagingAttempPerMobile;
	}

	public void setLaOptNbRePagingAttempPerMobile(Long laOptNbRePagingAttempPerMobile) {
	    this.laOptNbRePagingAttempPerMobile = laOptNbRePagingAttempPerMobile;
	}

	@Column(name = "CANBTSORNODEBCELLSHAVEDIFFLA")
	public Boolean getCanBtsOrNodeBCellsHaveDiffLA() {
	    return canBtsOrNodeBCellsHaveDiffLA;
	}

	public void setCanBtsOrNodeBCellsHaveDiffLA(Boolean canBtsOrNodeBCellsHaveDiffLA) {
	    this.canBtsOrNodeBCellsHaveDiffLA = canBtsOrNodeBCellsHaveDiffLA;
	}

	@Column(name = "MSCSAOPTMAXNBCHANGES")
	public Long getMscSAOptMaxNbChanges() {
	    return mscSAOptMaxNbChanges;
	}

	public void setMscSAOptMaxNbChanges(Long mscSAOptMaxNbChanges) {
	    this.mscSAOptMaxNbChanges = mscSAOptMaxNbChanges;
	}

	@Column(name = "LAOPTCANLABECREATEDANDDELETED")
	public Boolean getLaOptCanLAbeCreatedAndDeleted() {
	    return laOptCanLAbeCreatedAndDeleted;
	}

	public void setLaOptCanLAbeCreatedAndDeleted(Boolean laOptCanLAbeCreatedAndDeleted) {
	    this.laOptCanLAbeCreatedAndDeleted = laOptCanLAbeCreatedAndDeleted;
	}

	@Column(name = "LAOPTMAXNBCHANGES4EACHLA")
	public Long getLaOptMaxNbChanges4eachLA() {
	    return laOptMaxNbChanges4eachLA;
	}

	public void setLaOptMaxNbChanges4eachLA(Long laOptMaxNbChanges4eachLA) {
	    this.laOptMaxNbChanges4eachLA = laOptMaxNbChanges4eachLA;
	}

	@Column(name = "LAOPTMAXCELLSPERLA2TOLERATEHPB")
	public Long getLaOptMaxCellsPerLA2TolerateHPB() {
	    return laOptMaxCellsPerLA2TolerateHPB;
	}

	public void setLaOptMaxCellsPerLA2TolerateHPB(Long laOptMaxCellsPerLA2TolerateHPB) {
	    this.laOptMaxCellsPerLA2TolerateHPB = laOptMaxCellsPerLA2TolerateHPB;
	}

	@Column(name = "TRAFFICSCALEFACTOR42GCELLS")
	public Double getTrafficScaleFactor42GCells() {
	    return trafficScaleFactor42GCells;
	}

	public void setTrafficScaleFactor42GCells(Double trafficScaleFactor42GCells) {
	    this.trafficScaleFactor42GCells = trafficScaleFactor42GCells;
	}

	@Column(name = "TRAFFICSCALEFACTOR43GCELLS")
	public Double getTrafficScaleFactor43GCells() {
	    return trafficScaleFactor43GCells;
	}

	public void setTrafficScaleFactor43GCells(Double trafficScaleFactor43GCells) {
	    this.trafficScaleFactor43GCells = trafficScaleFactor43GCells;
	}

	@Column(name = "MAXBSCS")
	public Integer getMaxBscs() {
	    return maxBscs;
	}

	public void setMaxBscs(Integer maxBscs) {
	    this.maxBscs = maxBscs;
	}

	@Column(name = "MAXRNCS")
	public Integer getMaxRncs() {
	    return maxRncs;
	}

	public void setMaxRncs(Integer maxRncs) {
	    this.maxRncs = maxRncs;
	}

	@Column(name = "MAXPAGINGCAP")
	public Integer getMaxPagingCap() {
	    return maxPagingCap;
	}

	public void setMaxPagingCap(Integer maxPagingCap) {
	    this.maxPagingCap = maxPagingCap;
	}

	@Column(name = "MSCBHCA")
	public Integer getMscBhca() {
	    return mscBhca;
	}

	public void setMscBhca(Integer mscBhca) {
	    this.mscBhca = mscBhca;
	}

	@Column(name = "MSCPOOL")
	public Boolean getMscPool() {
	    return mscPool;
	}

	public void setMscPool(Boolean mscPool) {
	    this.mscPool = mscPool;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
	    return versionId;
	}

	public void setVersionId(String versionId) {
	    this.versionId = versionId;
	}

	@Column(name = "LAOPTREQNB2GLAINSIDENRA")
	public Long getLaOptReqNb2GLAinsideNRA() {
	    return laOptReqNb2GLAinsideNRA;
	}

	public void setLaOptReqNb2GLAinsideNRA(Long laOptReqNb2GLAinsideNRA) {
	    this.laOptReqNb2GLAinsideNRA = laOptReqNb2GLAinsideNRA;
	}

	@Column(name = "LAOPTREQNB3GLAINSIDENRA")
	public Long getLaOptReqNb3GLAinsideNRA() {
	    return laOptReqNb3GLAinsideNRA;
	}

	public void setLaOptReqNb3GLAinsideNRA(Long laOptReqNb3GLAinsideNRA) {
	    this.laOptReqNb3GLAinsideNRA = laOptReqNb3GLAinsideNRA;
	}

	@Column(name = "LAOPTREQNB2GLAOUTSIDENRA")
	public Long getLaOptReqNb2GLAoutsideNRA() {
	    return laOptReqNb2GLAoutsideNRA;
	}

	public void setLaOptReqNb2GLAoutsideNRA(Long laOptReqNb2GLAoutsideNRA) {
	    this.laOptReqNb2GLAoutsideNRA = laOptReqNb2GLAoutsideNRA;
	}

	@Column(name = "LAOPTREQNB3GLAOUTSIDENRA")
	public Long getLaOptReqNb3GLAoutsideNRA() {
	    return laOptReqNb3GLAoutsideNRA;
	}

	public void setLaOptReqNb3GLAoutsideNRA(Long laOptReqNb3GLAoutsideNRA) {
	    this.laOptReqNb3GLAoutsideNRA = laOptReqNb3GLAoutsideNRA;
	}

	@Column(name = "REQNBOF2GLA")
	public Long getReqNbOf2GLA() {
	    return reqNbOf2GLA;
	}

	public void setReqNbOf2GLA(Long reqNbOf2GLA) {
	    this.reqNbOf2GLA = reqNbOf2GLA;
	}

	@Column(name = "REQNBOF3GLA")
	public Long getReqNbOf3GLA() {
	    return reqNbOf3GLA;
	}

	public void setReqNbOf3GLA(Long reqNbOf3GLA) {
	    this.reqNbOf3GLA = reqNbOf3GLA;
	}

	@Column(name = "MSC2GSAOPTMAXNBCHANGES")
	public Long getMsc2GSAOptMaxNbChanges() {
	    return msc2GSAOptMaxNbChanges;
	}

	public void setMsc2GSAOptMaxNbChanges(Long msc2gsaOptMaxNbChanges) {
	    this.msc2GSAOptMaxNbChanges = msc2gsaOptMaxNbChanges;
	}

	@Column(name = "MSC3GSAOPTMAXNBCHANGES")
	public Long getMsc3GSAOptMaxNbChanges() {
	    return msc3GSAOptMaxNbChanges;
	}

	public void setMsc3GSAOptMaxNbChanges(Long msc3gsaOptMaxNbChanges) {
	    this.msc3GSAOptMaxNbChanges = msc3gsaOptMaxNbChanges;
	}

	@Column(name = "LAOPTCAN2GLABECREATEDDELETED")
	public Boolean getLaOptCan2GLAbeCreatedAndDeleted() {
	    return laOptCan2GLAbeCreatedAndDeleted;
	}

	public void setLaOptCan2GLAbeCreatedAndDeleted(Boolean laOptCan2GLAbeCreatedAndDeleted) {
	    this.laOptCan2GLAbeCreatedAndDeleted = laOptCan2GLAbeCreatedAndDeleted;
	}

	@Column(name = "LAOPTCAN3GLABECREATEDDELETED")
	public Boolean getLaOptCan3GLAbeCreatedAndDeleted() {
	    return laOptCan3GLAbeCreatedAndDeleted;
	}

	public void setLaOptCan3GLAbeCreatedAndDeleted(Boolean laOptCan3GLAbeCreatedAndDeleted) {
	    this.laOptCan3GLAbeCreatedAndDeleted = laOptCan3GLAbeCreatedAndDeleted;
	}
	@Transient
	public Set<InvNode> getConnectedMscMss() {
		return connectedMscMss;
	}

	public void setConnectedMscMss(Set<InvNode> connectedMscMss) {
		this.connectedMscMss = connectedMscMss;
	}
	@Transient
	public Set<InvNode> getServedMgw() {
		return servedMgw;
	}

	public void setServedMgw(Set<InvNode> servedMgw) {
		this.servedMgw = servedMgw;
	}
	@Transient
	public Set<InvNode> getServingHlrHss() {
		return servingHlrHss;
	}

	public void setServingHlrHss(Set<InvNode> servingHlrHss) {
		this.servingHlrHss = servingHlrHss;
	}
	@Transient
	public Set<InvNode> getConnectedSgsn() {
		return connectedSgsn;
	}

	public void setConnectedSgsn(Set<InvNode> connectedSgsn) {
		this.connectedSgsn = connectedSgsn;
	}
	@Transient
	public Set<InvNode> getServedBsc() {
		return servedBsc;
	}

	public void setServedBsc(Set<InvNode> servedBsc) {
		this.servedBsc = servedBsc;
	}
	@Transient
	public Set<InvNode> getServedRnc() {
		return servedRnc;
	}

	public void setServedRnc(Set<InvNode> servedRnc) {
		this.servedRnc = servedRnc;
	}

	@Column(name = "LATITUDE", length = 100)
	public Double getSiteLat() {
		return super.getSiteLat();
	}

	@Column(name = "LONGITUDE", length = 100)
	public Double getSiteLong() {
		return super.getSiteLong();
	}
	@Override
	@Column(name = "MSCTYPEID", length = 100)
	public String getTypeId() {
		return typeId;
	}
	
	@Override
	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return super.getManufacturerName();
	}
}
