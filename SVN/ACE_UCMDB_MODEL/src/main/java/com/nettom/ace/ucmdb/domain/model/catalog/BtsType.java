package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "BTS_TYPE_VW")
public class BtsType extends NodeType {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1771877935790377816L;
	private String roleTypeContainer;
	private Float maxNbTrx;
    private Float maxNbTrx4eachCell;
    private Float maxGprsDLTrput;
    private Float maxGprsDLTrput4eachCell;
    private Float maxULThroughput;
    private Float maxULThroughput4eachCell;
    private Float maxNbAssignedPdchUplink;
    private Float maxNbAssignedPdchPerCellUplink;
    private Float nbPcmChanPerTrx;
    private Float fraAbisLoadThreshold;
    private Float maxNbErlangs;
    private Float maxNbAssignedPdch;
    private Float maxNbErlangs4eachCell;
    private Float nbPcmChan4Bts;
    private Float maxNbOutgoingPorts;
    private Long maxNbCells;
    private Double maxNbAssignedPdch4eachCellDownlink;
    private String dType;
    
    private String typeModel ;
//    private String defaultBoardType;
    
	public Float getNbPcmChan4Bts() {
		return nbPcmChan4Bts;
	}

	public void setNbPcmChan4Bts(Float nbPcmChan4Bts) {
		this.nbPcmChan4Bts = nbPcmChan4Bts;
	}

	@Column(name = "ROLE_TYPE_CONTAINER")
	public String getRoleTypeContainer() {
		return roleTypeContainer;
	}
	
	@Id
	@Column(name = "TYPE_ID")
	@Override
	public String getId() {
		return super.getId();
	}

	public void setRoleTypeContainer(String roleTypeContainer) {
		this.roleTypeContainer = roleTypeContainer;
	}

	@Column(name = "MaxNbTrx")
	public Float getMaxNbTrx() {
		return maxNbTrx;
	}

	public void setMaxNbTrx(Float maxNbTrx) {
		this.maxNbTrx = maxNbTrx;
	}

	@Column(name = "MaxNbTrx4eachCell")
	public Float getMaxNbTrx4eachCell() {
		return maxNbTrx4eachCell;
	}

	public void setMaxNbTrx4eachCell(Float maxNbTrx4eachCell) {
		this.maxNbTrx4eachCell = maxNbTrx4eachCell;
	}

	@Column(name = "MaxGprsDLTrput")
	public Float getMaxGprsDLTrput() {
		return maxGprsDLTrput;
	}

	public void setMaxGprsDLTrput(Float maxGprsDLTrput) {
		this.maxGprsDLTrput = maxGprsDLTrput;
	}

	@Column(name = "MaxGprsDLTrput4eachCell")
	public Float getMaxGprsDLTrput4eachCell() {
		return maxGprsDLTrput4eachCell;
	}

	public void setMaxGprsDLTrput4eachCell(Float maxGprsDLTrput4eachCell) {
		this.maxGprsDLTrput4eachCell = maxGprsDLTrput4eachCell;
	}

	@Column(name = "MaxULThroughput")
	public Float getMaxULThroughput() {
		return maxULThroughput;
	}

	public void setMaxULThroughput(Float maxULThroughput) {
		this.maxULThroughput = maxULThroughput;
	}

	@Column(name = "MaxULThroughput4eachCell")
	public Float getMaxULThroughput4eachCell() {
		return maxULThroughput4eachCell;
	}

	public void setMaxULThroughput4eachCell(Float maxULThroughput4eachCell) {
		this.maxULThroughput4eachCell = maxULThroughput4eachCell;
	}

	@Column(name = "MaxNbAssignedPdchUplink")
	public Float getMaxNbAssignedPdchUplink() {
		return maxNbAssignedPdchUplink;
	}

	public void setMaxNbAssignedPdchUplink(Float maxNbAssignedPdchUplink) {
		this.maxNbAssignedPdchUplink = maxNbAssignedPdchUplink;
	}

	@Column(name = "MaxNbAssignedPdchPerCellUplink")
	public Float getMaxNbAssignedPdchPerCellUplink() {
		return maxNbAssignedPdchPerCellUplink;
	}

	public void setMaxNbAssignedPdchPerCellUplink(Float maxNbAssignedPdchPerCellUplink) {
		this.maxNbAssignedPdchPerCellUplink = maxNbAssignedPdchPerCellUplink;
	}

	@Column(name = "NbPcmChanPerTrx")
	public Float getNbPcmChanPerTrx() {
		return nbPcmChanPerTrx;
	}

	public void setNbPcmChanPerTrx(Float nbPcmChanPerTrx) {
		this.nbPcmChanPerTrx = nbPcmChanPerTrx;
	}

	@Column(name = "FraAbisLoadThreshold")
	public Float getFraAbisLoadThreshold() {
		return fraAbisLoadThreshold;
	}

	public void setFraAbisLoadThreshold(Float fraAbisLoadThreshold) {
		this.fraAbisLoadThreshold = fraAbisLoadThreshold;
	}

	@Column(name = "MaxNbErlangs")
	public Float getMaxNbErlangs() {
		return maxNbErlangs;
	}

	public void setMaxNbErlangs(Float maxNbErlangs) {
		this.maxNbErlangs = maxNbErlangs;
	}

	@Column(name = "MaxNbAssignedPdch")
	public Float getMaxNbAssignedPdch() {
		return maxNbAssignedPdch;
	}

	public void setMaxNbAssignedPdch(Float maxNbAssignedPdch) {
		this.maxNbAssignedPdch = maxNbAssignedPdch;
	}

	@Column(name = "MaxNbErlangs4eachCell")
	public Float getMaxNbErlangs4eachCell() {
		return maxNbErlangs4eachCell;
	}

	public void setMaxNbErlangs4eachCell(Float maxNbErlangs4eachCell) {
		this.maxNbErlangs4eachCell = maxNbErlangs4eachCell;
	}

	@Column(name = "MaxNbOutgoingPorts")
	public Float getMaxNbOutgoingPorts() {
		return maxNbOutgoingPorts;
	}

	public void setMaxNbOutgoingPorts(Float maxNbOutgoingPorts) {
		this.maxNbOutgoingPorts = maxNbOutgoingPorts;
	}

	@Column(name = "MaxNbCells")
	public Long getMaxNbCells() {
		return maxNbCells;
	}

	public void setMaxNbCells(Long maxNbCells) {
		this.maxNbCells = maxNbCells;
	}
	
	@Column(name = "MaxNbAssignedPdch4eachCellDownlink")
	public Double getMaxNbAssignedPdch4eachCellDownlink() {
		return maxNbAssignedPdch4eachCellDownlink;
	}

	public void setMaxNbAssignedPdch4eachCellDownlink(Double maxNbAssignedPdch4eachCellDownlink) {
		this.maxNbAssignedPdch4eachCellDownlink = maxNbAssignedPdch4eachCellDownlink;
	}
	@Column(name = "DTYPE")
	public String getdType() {
		return dType;
	}
	public void setdType(String dType) {
		this.dType = dType;
	}
	
//	@Column(name = "DEFAULTBOARDTYPE")
//	public String getDefaultBoardType() {
//		return defaultBoardType;
//	}
//	public void setDefaultBoardType(String defaultBoardType) {
//		this.defaultBoardType = defaultBoardType;
//	}
}
