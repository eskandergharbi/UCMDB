package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvRadioAntenna;

@Entity
@Table(name = "BTS_VW")
public class InvBts extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;	
	private Long maxNbTrx;
	private Long maxNbCells;
	private Long maxNbTrx4eachCell;
	private Long maxNbAssignedPdchDownlink;
	private Integer maxNbAssignedPdchUplink;
	private Integer maxNbAssignedPdchPerCellUplink;
	private Float maxNbErlangs;
	private Float maxNbErlangs4eachCell;
	private Float maxGprsDLTrput;
	private Float maxGprsDLTrput4eachCell;
	private Float maxULThroughput;
	private Float maxULThroughput4eachCell;
	private Long maxNbAssignedPdch4eachCellDownlink;
	private Integer nbPcmChanPerTrx;
	private Integer nbPcmChan4Bts;
	private Long maxNbOutgoingPorts;
	private String roleContainer;
	private String dType;
	private Boolean dynamicAbisSupported;
	private Set<InvRadioAntenna> radioAntennas=new HashSet<InvRadioAntenna>();
	

	@Id
	@Column(name = "BTSID")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "Object ID", order = 0)
	@Column(name = "OBJECTID", length = 100)
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId=objectId;
	}

	@PropertyUI(displayName = "BTS Name", order = 1)
	public String getName() {
		return name;
	}
	
	@PropertyUI(displayName = "Site ID", order = 2)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	@PropertyUI(displayName = "Latitude", order = 3)
	@Column(name = "LATITUDE")
	public Double getSiteLat() {
		return siteLat;
	}

	@PropertyUI(displayName = "Longitude", order = 4)
	@Column(name = "LONGITUDE")
	public Double getSiteLong() {
		return siteLong;
	}

	
	@PropertyUI(displayName = "BTS Type", order = 5)
	@Column(name = "TYPE_NAME", length = 100)
	public String getTypeName() {
		return this.typeName;
	}
	
	@Override
	@Column(name = "INSERTDATE")
	public LocalDateTime getInsertdate() {

		return insertdate;
	}
	
	@Column(name = "OPERATORID")
	@Override
	public String getOperatorId() {
 		return operatorId;
	}
	
	public void setOperatorId(String operatorId) {
 		 this.operatorId=operatorId;
	}
	
	@PropertyUI(displayName = "Operator", order = 6)
	@Column(name = "OPERATOR_NAME")
	@Override
	public String getOperatorName() {
		return operatorName;
	}
 
	@Transient
	public String getBscObjectId() {
		return getParentNodeObjectId();
	}

	public void setBscObjectId(String bscObjectId) {
	 setParentNodeObjectId(bscObjectId);
	}

	@Transient
	public String getBscId() {
		return getParentNodeId();
	}

	public void setBscId(String bscId) {
		setParentNodeId(bscId);
	}
	
	@Override
	@Column(name = "CHANGEDATE")
	public LocalDateTime getChangedate() {
		return changedate;
	}
	
	@PropertyUI(displayName = "Site Name", order = 8)
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@PropertyUI(displayName = "Status", order = 9)
	@Column(name = "STATUS_NAME")
	public String getStatusName() {
		return netStatusName;
	}
	
	public void setStatusName(String netStatusName) {
 		this.netStatusName=netStatusName;
	}
	@Column(name = "BTSTYPEID")
	@Override
	public String getTypeId() {
 		return this.typeId;
	}
	
	@Column(name = "PROVISIONEDDATE")
	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}
	
	@Column(name="SITEID")
	@Override
	public String getSiteId() {
 		return super.getSiteId();
	}

	public void setName(String name) {
		super.setName(name);
	}
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "BSCID")
	@Override
	public String getParentNodeId() {
		return parentNodeId;
	}
	@PropertyUI(displayName = "Parent BSC", order = 7)
	@Column(name = "BSC_OBJECTID")
	@Override
	public String getParentNodeObjectId() {
		return parentNodeObjectId;
	}
	@Transient
	public InvBsc getParentNode() {
		InvBsc parentNode = new InvBsc();
		parentNode.setId(getParentNodeId());
		parentNode.setObjectId(getParentNodeObjectId());
		return parentNode;
	}

	public void setParentNode(InvBsc invNode) {
		if(invNode!=null) {
			setParentNodeId(invNode.getId());
			setParentNodeObjectId(invNode.getObjectId());
		}

	}

	@Column(name = "MAXNBTRX")
	public Long getMaxNbTrx() {
		return maxNbTrx;
	}

	public void setMaxNbTrx(Long maxNbTrx) {
		this.maxNbTrx = maxNbTrx;
	}

	@Column(name = "ROLE_CONTAINER")
	public String getRoleContainer() {
		return roleContainer;
	}

	public void setRoleContainer(String roleContainer) {
		this.roleContainer = roleContainer;
	}

	@Column(name = "MAXNBCELLS")
	public Long getMaxNbCells() {
		return maxNbCells;
	}

	public void setMaxNbCells(Long maxNbCells) {
		this.maxNbCells = maxNbCells;
	}

	@Column(name = "MAXNBTRX4EACHCELL")
	public Long getMaxNbTrx4eachCell() {
		return maxNbTrx4eachCell;
	}

	public void setMaxNbTrx4eachCell(Long maxNbTrx4eachCell) {
		this.maxNbTrx4eachCell = maxNbTrx4eachCell;
	}


	@Column(name = "MAXNBASSIGNEDPDCH")
	public Long getMaxNbAssignedPdchDownlink() {
		return maxNbAssignedPdchDownlink;
	}

	public void setMaxNbAssignedPdchDownlink(Long maxNbAssignedPdchDownlink) {
		this.maxNbAssignedPdchDownlink = maxNbAssignedPdchDownlink;
	}


	@Column(name = "MAXNBASSIGNEDPDCHUPLINK")
	public Integer getMaxNbAssignedPdchUplink() {
		return maxNbAssignedPdchUplink;
	}

	public void setMaxNbAssignedPdchUplink(Integer maxNbAssignedPdchUplink) {
		this.maxNbAssignedPdchUplink = maxNbAssignedPdchUplink;
	}

	@Column(name = "MAXNBASSIGNEDPDCHPERCELLUPLINK")
	public Integer getMaxNbAssignedPdchPerCellUplink() {
		return maxNbAssignedPdchPerCellUplink;
	}

	public void setMaxNbAssignedPdchPerCellUplink(Integer maxNbAssignedPdchPerCellUplink) {
		this.maxNbAssignedPdchPerCellUplink = maxNbAssignedPdchPerCellUplink;
	}

	@Column(name = "MAXNBERLANGS")
	public Float getMaxNbErlangs() {
		return maxNbErlangs;
	}

	public void setMaxNbErlangs(Float maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
	}

	@Column(name = "MAXNBERLANGS4EACHCELL")
	public Float getMaxNbErlangs4eachCell() {
		return maxNbErlangs4eachCell;
	}

	public void setMaxNbErlangs4eachCell(Float maxNbErlangs4eachCell) {
		this.maxNbErlangs4eachCell = maxNbErlangs4eachCell;
	}

	@Column(name = "MAXGPRSDLTRPUT")
	public Float getMaxGprsDLTrput() {
		return maxGprsDLTrput;
	}

	public void setMaxGprsDLTrput(Float maxGprsDLTrput) {
		this.maxGprsDLTrput = maxGprsDLTrput;
	}

	@Column(name = "MAXGPRSDLTRPUT4EACHCELL")
	public Float getMaxGprsDLTrput4eachCell() {
		return maxGprsDLTrput4eachCell;
	}

	public void setMaxGprsDLTrput4eachCell(Float maxGprsDLTrput4eachCell) {
		this.maxGprsDLTrput4eachCell = maxGprsDLTrput4eachCell;
	}

	@Column(name = "MAXULTHROUGHPUT")
	public Float getMaxULThroughput() {
		return maxULThroughput;
	}

	public void setMaxULThroughput(Float maxULThroughput) {
		this.maxULThroughput = maxULThroughput;
	}

	@Column(name = "MAXULTHROUGHPUT4EACHCELL")
	public Float getMaxULThroughput4eachCell() {
		return maxULThroughput4eachCell;
	}

	public void setMaxULThroughput4eachCell(Float maxULThroughput4eachCell) {
		this.maxULThroughput4eachCell = maxULThroughput4eachCell;
	}

	@Column(name = "NBPCMCHANPERTRX")
	public Integer getNbPcmChanPerTrx() {
		return nbPcmChanPerTrx;
	}

	public void setNbPcmChanPerTrx(Integer nbPcmChanPerTrx) {
		this.nbPcmChanPerTrx = nbPcmChanPerTrx;
	}

	@Column(name = "NBPCMCHAN4BTS")
	public Integer getNbPcmChan4Bts() {
		return nbPcmChan4Bts;
	}

	public void setNbPcmChan4Bts(Integer nbPcmChan4Bts) {
		this.nbPcmChan4Bts = nbPcmChan4Bts;
	}

	@Column(name = "MAXNBOUTGOINGPORTS")
	public Long getMaxNbOutgoingPorts() {
		return maxNbOutgoingPorts;
	}

	public void setMaxNbOutgoingPorts(Long maxNbOutgoingPorts) {
		this.maxNbOutgoingPorts = maxNbOutgoingPorts;
	}

	@Column(name = "DTYPE")
	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	@Column(name = "MAXNBASSIGNEDPDCH4EACHCELLDOWNLINK")
	public Long getMaxNbAssignedPdch4eachCellDownlink() {
		return maxNbAssignedPdch4eachCellDownlink;
	}

	public void setMaxNbAssignedPdch4eachCellDownlink(Long maxNbAssignedPdch4eachCellDownlink) {
		this.maxNbAssignedPdch4eachCellDownlink = maxNbAssignedPdch4eachCellDownlink;
	}
	@Transient
	@Override
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.BTS;
	}
	@Column(name = "MANUFACTUER_NAME")
	@Override
	public String getManufacturerName() {
 		return super.getManufacturerName();
	}
	
	@Transient
	public Set<InvRadioAntenna> getRadioAntennas() {
		return radioAntennas;
	}
	public void setRadioAntennas(Set<InvRadioAntenna> radioAntennas) {
		this.radioAntennas = radioAntennas;
	}

	@Column(name = "DYNAMICABISSUPPORTED")
	public Boolean getDynamicAbisSupported() {
		return dynamicAbisSupported;
	}

	public void setDynamicAbisSupported(Boolean dynamicAbisSupported) {
		this.dynamicAbisSupported = dynamicAbisSupported;
	}
	
	
}