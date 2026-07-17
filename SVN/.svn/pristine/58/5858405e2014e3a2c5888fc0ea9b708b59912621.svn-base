package com.nettom.ace.ucmdb.domain.model.network.gsm;

import java.time.LocalDateTime;
import java.util.ArrayList;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;
import org.hibernate.annotations.DiscriminatorOptions;

@Entity
@Table(name = "BTS")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "Role2G")
@DiscriminatorOptions(force = true)
public class Role2G extends Bts {

	/**
	 * @author msati
	 */
	private static final long serialVersionUID = 259268531900650411L;

	private String roleContainer;

	@Column(name = "role_Container")
	public String getRoleContainer() {
		return roleContainer;
	}

	public void setRoleContainer(String roleContainer) {
		this.roleContainer = roleContainer;
	}

	@Transient
	@XmlTransient
	public String getBtsname() {
		return super.getName();
	}

	public void setBtsname(String name) {
		super.setName(name);
	}

	@Override
	public void setName(String name) {
		super.setName(name);
	}

	public void setBtsobjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Transient
	@XmlTransient
	public String getBtsobjectId() {
		return super.getObjectId();
	}

	@Override
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Override

	@Transient
	public String getOamIp() {
		return super.getOamIp();
	}

	@Override
	public void setBtsType(String btsType) {
		super.setBtsType(btsType);
	}

	@Override
	public void setSite(String siteBean) {
		super.setSite(siteBean);
	}

	public void setBtsmaxNbAssignedPdchUplink(Integer maxNbAssignedPdchUplink) {
		super.setMaxNbAssignedPdchUplink(maxNbAssignedPdchUplink);
	}

	@Transient
	@XmlTransient
	public Integer getBtsmaxNbAssignedPdchUplink() {
		return super.getMaxNbAssignedPdchUplink();
	}

	@Override
	public void setMaxNbAssignedPdchUplink(Integer maxNbAssignedPdchUplink) {
		super.setMaxNbAssignedPdchUplink(maxNbAssignedPdchUplink);
	}

	public void setBtsmaxNbAssignedPdchPerCellUplink(Integer maxNbAssignedPdchPerCellUplink) {
		super.setMaxNbAssignedPdchPerCellUplink(maxNbAssignedPdchPerCellUplink);
	}

	@Transient
	@XmlTransient
	public Integer getBtsmaxNbAssignedPdchPerCellUplink() {
		return super.getMaxNbAssignedPdchPerCellUplink();
	}

	@Override
	public void setMaxNbAssignedPdchPerCellUplink(Integer maxNbAssignedPdchPerCellUplink) {
		super.setMaxNbAssignedPdchPerCellUplink(maxNbAssignedPdchPerCellUplink);
	}

	public void setBtsparentTelecomComponent(String parentTelecomComponent) {
		super.setParentTelecomComponent(parentTelecomComponent);
	}

	@Transient
	@XmlTransient
	public String getBtsparentTelecomComponent() {
		return super.getParentTelecomComponent();
	}

	@Override
	public void setParentTelecomComponent(String parentTelecomComponent) {
		super.setParentTelecomComponent(parentTelecomComponent);
	}

	public void setBtsnbPcmChan4Bts(Integer nbPcmChan4Bts) {
		super.setNbPcmChan4Bts(nbPcmChan4Bts);
	}

	@Transient
	@XmlTransient
	public Integer getBtsnbPcmChan4Bts() {
		return super.getNbPcmChan4Bts();
	}

	@Override
	public void setNbPcmChan4Bts(Integer nbPcmChan4Bts) {
		super.setNbPcmChan4Bts(nbPcmChan4Bts);
	}

	public void setBtsnbPcmChanPerTrx(Integer nbPcmChanPerTrx) {
		super.setNbPcmChanPerTrx(nbPcmChanPerTrx);
	}

	@Transient
	@XmlTransient
	public Integer getBtsnbPcmChanPerTrx() {
		return super.getNbPcmChanPerTrx();
	}

	@Override
	public void setNbPcmChanPerTrx(Integer nbPcmChanPerTrx) {
		super.setNbPcmChanPerTrx(nbPcmChanPerTrx);
	}

	public void setBtsmaxGprsDLTrput(Float maxGprsDLTrput) {
		super.setMaxGprsDLTrput(maxGprsDLTrput);
	}

	@Transient
	@XmlTransient
	public Float getBtsmaxGprsDLTrput() {
		return super.getMaxGprsDLTrput();
	}

	@Override
	public void setMaxGprsDLTrput(Float maxGprsDLTrput) {
		super.setMaxGprsDLTrput(maxGprsDLTrput);
	}

	public void setBtsmaxGprsDLTrput4eachCell(Float maxGprsDLTrput4eachCell) {
		super.setMaxGprsDLTrput4eachCell(maxGprsDLTrput4eachCell);
	}

	@Transient
	@XmlTransient
	public Float getBtsmaxGprsDLTrput4eachCell() {
		return super.getMaxGprsDLTrput4eachCell();
	}

	@Override
	public void setMaxGprsDLTrput4eachCell(Float maxGprsDLTrput4eachCell) {
		super.setMaxGprsDLTrput4eachCell(maxGprsDLTrput4eachCell);
	}

	public void setBtsmaxULThroughput(Float maxULThroughput) {
		super.setMaxULThroughput(maxULThroughput);
	}

	@Transient
	@XmlTransient
	public Float getBtsmaxULThroughput() {
		return super.getMaxULThroughput();
	}

	@Override
	public void setMaxULThroughput(Float maxULThroughput) {
		super.setMaxULThroughput(maxULThroughput);
	}

	public void setBtsmaxULThroughput4eachCell(Float maxULThroughput4eachCell) {
		super.setMaxULThroughput4eachCell(maxULThroughput4eachCell);
	}

	@Transient
	@XmlTransient
	public Float getBtsmaxULThroughput4eachCell() {
		return super.getMaxULThroughput4eachCell();
	}

	@Override
	public void setMaxULThroughput4eachCell(Float maxULThroughput4eachCell) {
		super.setMaxULThroughput4eachCell(maxULThroughput4eachCell);
	}

	public void setBtsmaxNbErlangsinDownlink(Float maxNbErlangsinDownlink) {
		super.setMaxNbErlangsinDownlink(maxNbErlangsinDownlink);
	}

	@Transient
	@XmlTransient
	public Float getBtsmaxNbErlangsinDownlink() {
		return super.getMaxNbErlangsinDownlink();
	}

	@Override
	public void setMaxNbErlangsinDownlink(Float maxNbErlangsinDownlink) {
		super.setMaxNbErlangsinDownlink(maxNbErlangsinDownlink);
	}

	public void setBtsmaxNbErlangsinDownlink4eachCell(Float maxNbErlangsinDownlink4eachCell) {
		super.setMaxNbErlangsinDownlink4eachCell(maxNbErlangsinDownlink4eachCell);
	}

	@Transient
	@XmlTransient
	public Float getBtsmaxNbErlangsinDownlink4eachCell() {
		return super.getMaxNbErlangsinDownlink4eachCell();
	}

	@Override
	public void setMaxNbErlangsinDownlink4eachCell(Float maxNbErlangsinDownlink4eachCell) {
		super.setMaxNbErlangsinDownlink4eachCell(maxNbErlangsinDownlink4eachCell);
	}

	public void setBtsdynamicAbisSupported(Boolean dynamicAbisSupported) {
		super.setDynamicAbisSupported(dynamicAbisSupported);
	}

	@Transient
	@XmlTransient
	public Boolean getBtsdynamicAbisSupported() {
		return super.getDynamicAbisSupported();
	}

	@Override
	public void setDynamicAbisSupported(Boolean dynamicAbisSupported) {
		super.setDynamicAbisSupported(dynamicAbisSupported);
	}

	public void setBtsmaxNbcells(Long maxNbCells) {
		super.setMaxNbcells(maxNbCells);
	}

	@Transient
	@XmlTransient
	public Long getBtsmaxNbcells() {
		return super.getMaxNbcells();
	}

	@Override
	public void setMaxNbcells(Long maxNbCells) {
		super.setMaxNbcells(maxNbCells);
	}

	public void setBtsmaxnbAssignedPDCH(Long maxnbAssignedPdch) {
		super.setMaxNbAssignedPdchDownlink(maxnbAssignedPdch);
	}

	@Transient
	@XmlTransient
	public Long getBtsmaxnbAssignedPDCH() {
		return super.getMaxNbAssignedPdchDownlink();
	}

	@Override
	public void setMaxNbAssignedPdchDownlink(Long maxnbAssignedPdch) {
		super.setMaxNbAssignedPdchDownlink(maxnbAssignedPdch);
	}

	public void setBtsmaxnbAssignedPdch4eachCell(Long maxnbAssignedPdch4eachCell) {
		super.setMaxNbAssignedPdch4eachCellDownlink(maxnbAssignedPdch4eachCell);
	}

	@Transient
	@XmlTransient
	public Long getBtsmaxnbAssignedPdch4eachCell() {
		return super.getMaxNbAssignedPdch4eachCellDownlink();
	}

	@Override
	public void setMaxNbAssignedPdch4eachCellDownlink(Long maxnbAssignedPdch4eachCell) {
		super.setMaxNbAssignedPdch4eachCellDownlink(maxnbAssignedPdch4eachCell);
	}

	public void setBtsmaxNbTrx(Long maxNbTrx) {
		super.setMaxNbTrx(maxNbTrx);
	}

	@Transient
	@XmlTransient
	public Long getBtsmaxNbTrx() {
		return super.getMaxNbTrx();
	}

	@Override
	public void setMaxNbTrx(Long maxNbTrx) {
		super.setMaxNbTrx(maxNbTrx);
	}

	public void setBtsmaxNbOutgoingPorts(Long maxNbOutgoingPorts) {
		super.setMaxNbOutgoingPorts(maxNbOutgoingPorts);
	}

	@Transient
	@XmlTransient
	public Long getBtsmaxNbOutgoingPorts() {
		return super.getMaxNbOutgoingPorts();
	}

	@Override
	public void setMaxNbOutgoingPorts(Long maxNbOutgoingPorts) {
		super.setMaxNbOutgoingPorts(maxNbOutgoingPorts);
	}

	public void setBtsmaxNbTrx4eachCell(Long maxnbTrx4eachCell) {
		super.setMaxNbTrx4eachCell(maxnbTrx4eachCell);
	}

	@Transient
	@XmlTransient
	public Long getBtsmaxNbTrx4eachCell() {
		return super.getMaxNbTrx4eachCell();
	}

	@Override
	public void setMaxNbTrx4eachCell(Long maxnbTrx4eachCell) {
		super.setMaxNbTrx4eachCell(maxnbTrx4eachCell);
	}

	public void setBtsdynamicAbisScope(String dynamicAbisScope) {
		super.setDynamicAbisScope(dynamicAbisScope);
	}

	@Transient
	@XmlTransient
	public String getBtsdynamicAbisScope() {
		return super.getDynamicAbisScope();
	}

	@Override
	public void setDynamicAbisScope(String dynamicAbisScope) {
		super.setDynamicAbisScope(dynamicAbisScope);
	}

	public void setBtsoperator(String operator) {
		super.setOperator(operator);
	}

	@Transient
	@XmlTransient
	public String getBtsoperator() {
		return super.getOperator();
	}

	@Override
	public void setOperator(String operator) {
		super.setOperator(operator);
	}

	@Override
	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	@Override
	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	@Override
	@Transient
	public long getNbPDCH_Assigned() {
		return super.getNbPDCH_Assigned();
	}

	@Override
	@Transient
	public long getNbBCCH_SDCH() {
		return super.getNbBCCH_SDCH();
	}

	@Override
	@Transient
	public int getNbTRX() {
		return super.getNbTRX();
	}

	public void setBtselementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

	@Transient
	@XmlTransient
	public String getBtselementNodeId() {
		return super.getElementNodeId();
	}

	@Override
	public void setElementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

	@Override
	public Role2G copy() {

		Role2G newInstance = new Role2G();
		newInstance.setId(getId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());
		newInstance.setElementNodeId(getElementNodeId());
		if (getNetStatus() != null)
			newInstance.setNetStatus( getNetStatus());
		if (getSubNetStatus() != null)
			newInstance.setSubNetStatus( getSubNetStatus());
		if (getProvisionedDate() != null)
			newInstance.setProvisionedDate((LocalDateTime) getProvisionedDate());

		newInstance.setTransmissionArchitectureMode(getTransmissionArchitectureMode());
		newInstance.setRoleContainer(getRoleContainer());

		ArrayList<String> groups = this.getGroupLabels();
		newInstance.setGroupLabels(groups);
		newInstance.setOnSiteNumber(getOnSiteNumber());

		return newInstance;
	}

	@Override
	@Transient
	public String getRealObject() {
		return super.getRealObject();
	}

	@Transient
	@XmlTransient
	public String getBtsnetStatus() {
		return super.getNetStatus();
	}

	public void setBtsnetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setBtsprovisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Transient
	@XmlTransient
	public LocalDateTime getBtsprovisionedDate() {
		return super.getProvisionedDate();
	}

	@Transient
	@XmlTransient
	public String getBtssubNetStatus() {
		return super.getSubNetStatus();
	}

	public void setBtssubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	@Override
	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	@Override
	public void setSubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	@Override
	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

}
