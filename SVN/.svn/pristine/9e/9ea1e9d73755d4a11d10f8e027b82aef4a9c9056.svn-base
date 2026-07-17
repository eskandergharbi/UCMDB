package com.nettom.ace.ucmdb.domain.model.network.threeg;

import java.time.LocalDateTime;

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
import com.nettom.ace.ucmdb.domain.model.Operator;

@Entity
@Table(name = "NODEB")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "Role3G")
@DiscriminatorOptions(force = true)
public class Role3G extends NodeB {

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

	@Override
	public void setNodeBType(String NodeBType) {
		super.setNodeBType(NodeBType);
	}

	@Override
	public void setSite(String siteBean) {
		super.setSite(siteBean);
	}

	public void setNodebname(String name) {
		super.setName(name);
	}

	@Transient
	@XmlTransient
	public String getNodebname() {
		return super.getName();
	}

	@Override
	public void setName(String name) {
		super.setName(name);
	}

	public void setNodebobjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Transient
	@XmlTransient
	public String getNodebobjectId() {
		return super.getObjectId();
	}

	@Override
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	public void setNodeboperator(Operator operator) {
		super.setOperator(operator);
	}

	@Transient
	@XmlTransient
	public String getNodeboperator() {
		return super.getOperator();
	}

	@Override
	public void setOperator(String operator) {
		super.setOperator(operator);
	}

	public void setNodebmaxNbCsUsersSupp(Integer maxNbCsUsersSupp) {
		super.setMaxNbCsUsersSupp(maxNbCsUsersSupp);
	}

	@Transient
	@XmlTransient
	public Integer getNodebmaxNbCsUsersSupp() {
		return super.getMaxNbCsUsersSupp();
	}

	@Override
	public void setMaxNbCsUsersSupp(Integer maxNbCsUsersSupp) {
		super.setMaxNbCsUsersSupp(maxNbCsUsersSupp);
	}

	public void setNodebmaxDLTrput(Float maxDLTrput) {
		super.setMaxDLTrput(maxDLTrput);
	}

	@Transient
	@XmlTransient
	public Float getNodebmaxDLTrput() {
		return super.getMaxDLTrput();
	}

	@Override
	public void setMaxDLTrput(Float maxDLTrput) {
		super.setMaxDLTrput(maxDLTrput);
	}

	public void setNodebmaxCsULTrput(Float maxCsULTrput) {
		super.setMaxCsULTrput(maxCsULTrput);
	}

	@Transient
	@XmlTransient
	public Float getNodebmaxCsULTrput() {
		return super.getMaxCsULTrput();
	}

	@Override
	public void setMaxCsULTrput(Float maxCsULTrput) {
		super.setMaxCsULTrput(maxCsULTrput);
	}

	public void setNodebmaxPsULTrput(Float maxPsULTrput) {
		super.setMaxPsULTrput(maxPsULTrput);
	}

	@Transient
	@XmlTransient
	public Float getNodebmaxPsULTrput() {
		return super.getMaxPsULTrput();
	}

	@Override
	public void setMaxPsULTrput(Float maxPsULTrput) {
		super.setMaxPsULTrput(maxPsULTrput);
	}

	public void setNodebmaxAvailableChannelDownlink(Integer maxAvailableChannelDownlink) {
		super.setMaxAvailableChannelDownlink(maxAvailableChannelDownlink);
	}

	@Transient
	@XmlTransient
	public Integer getNodebmaxAvailableChannelDownlink() {
		return super.getMaxAvailableChannelDownlink();
	}

	@Override
	public void setMaxAvailableChannelDownlink(Integer maxAvailableChannelDownlink) {
		super.setMaxAvailableChannelDownlink(maxAvailableChannelDownlink);
	}

	public void setNodebmaxAvailableChannelUplink(Integer maxAvailableChannelUplink) {
		super.setMaxAvailableChannelUplink(maxAvailableChannelUplink);
	}

	@Transient
	@XmlTransient
	public Integer getNodebmaxAvailableChannelUplink() {
		return super.getMaxAvailableChannelUplink();
	}

	@Override
	public void setMaxAvailableChannelUplink(Integer maxAvailableChannelUplink) {
		super.setMaxAvailableChannelUplink(maxAvailableChannelUplink);
	}

	public void setNodebmaxPsDLTrput(Float maxPsDLTrput) {
		super.setMaxPsDLTrput(maxPsDLTrput);
	}

	@Transient
	@XmlTransient
	public Float getNodebmaxPsDLTrput() {
		return super.getMaxPsDLTrput();
	}

	@Override
	public void setMaxPsDLTrput(Float maxPsDLTrput) {
		super.setMaxPsDLTrput(maxPsDLTrput);
	}

	public void setNodebmaxCsDLTrput(Float maxCsDLTrput) {
		super.setMaxCsDLTrput(maxCsDLTrput);
	}

	@Transient
	@XmlTransient
	public Float getNodebmaxCsDLTrput() {
		return super.getMaxCsDLTrput();
	}

	@Override
	public void setMaxCsDLTrput(Float maxCsDLTrput) {
		super.setMaxCsDLTrput(maxCsDLTrput);
	}

	public void setNodebmaxNbCells(Long maxNbCells) {
		super.setMaxNbCells(maxNbCells);
	}

	@Transient
	@XmlTransient
	public Long getNodebmaxNbCells() {
		return super.getMaxNbCells();
	}

	@Override
	public void setMaxNbCells(Long maxNbCells) {
		super.setMaxNbCells(maxNbCells);
	}

	public void setNodebmaxULTrput(Float maxULTrput) {
		super.setMaxULTrput(maxULTrput);
	}

	@Transient
	@XmlTransient
	public Float getNodebmaxULTrput() {
		return super.getMaxULTrput();
	}

	@Override
	public void setMaxULTrput(Float maxULTrput) {
		super.setMaxULTrput(maxULTrput);
	}

	public void setNodebmaxNbErlangs(Float maxNbErlangs) {
		super.setMaxNbErlangs(maxNbErlangs);
	}

	@Transient
	@XmlTransient
	public Float getNodebmaxNbErlangs() {
		return super.getMaxNbErlangs();
	}

	@Override
	public void setMaxNbErlangs(Float maxNbErlangs) {
		super.setMaxNbErlangs(maxNbErlangs);
	}

	public void setNodebmaxNbPsUsersSupp(Integer maxNbPsUsersSupp) {
		super.setMaxNbPsUsersSupp(maxNbPsUsersSupp);
	}

	@Transient
	@XmlTransient
	public Integer getNodebmaxNbPsUsersSupp() {
		return super.getMaxNbPsUsersSupp();
	}

	@Override
	public void setMaxNbPsUsersSupp(Integer maxNbPsUsersSupp) {
		super.setMaxNbPsUsersSupp(maxNbPsUsersSupp);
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
	public Float getIubTrputForNodeB2RncOpt() {
		return super.getIubTrputForNodeB2RncOpt();
	}

	public void setNodebelementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

	@Transient
	@XmlTransient
	public String getNodebelementNodeId() {
		return super.getElementNodeId();
	}

	@Override
	public void setElementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

	@Transient
	@XmlTransient
	public String getNodeBnetStatus() {
		return super.getNetStatus();
	}

	public void setNodeBnetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setNodeBprovisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Transient
	@XmlTransient
	public LocalDateTime getNodeBprovisionedDate() {
		return super.getProvisionedDate();
	}

	@Transient
	@XmlTransient
	public String getNodeBsubNetStatus() {
		return super.getSubNetStatus();
	}

	public void setNodeBsubNetStatus(String subNetStatus) {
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
	/*
	 * @Override public Role3G copy() { Role3G newInstance = new Role3G();
	 * newInstance.setId(getId()); newInstance.setName(getName());
	 * newInstance.setExternalCode(getExternalCode());
	 * newInstance.setObjectId(getObjectId());
	 * newInstance.setElementNodeId(getElementNodeId());
	 * newInstance.setOldRnc(getOldRnc()); newInstance.setNbLanPort(getNbLanPort());
	 * newInstance.setHasDownStreamNode(getHasDownStreamNode());
	 * newInstance.setNbAllocCE(getNbAllocCE());
	 * newInstance.setNbAllocHsdpaCE(getNbAllocHsdpaCE());
	 * newInstance.setNbAllocUmtsCE(getNbAllocUmtsCE());
	 * newInstance.setNbAllocHsdpaCodes(getNbAllocHsdpaCodes());
	 * newInstance.setCsIubTrputKbps(getCsIubTrputKbps());
	 * newInstance.setHsdpaIubTrputKbps(getHsdpaIubTrputKbps());
	 * newInstance.setMaxHsdpaTrputKbps(getMaxHsdpaTrputKbps());
	 * newInstance.setPsIubTrputKbps(getPsIubTrputKbps());
	 * newInstance.setR99HsdpaCEAlloc(getR99HsdpaCEAlloc());
	 * newInstance.setReqIubTrputKbpsSim(getReqIubTrputKbpsSim());
	 * newInstance.setReqTotalTrputKbps(getReqTotalTrputKbps());
	 * newInstance.setSeparateAllocCE(getSeparateAllocCE());
	 * newInstance.setSignalingBandwidthKbps(getSignalingBandwidthKbps());
	 * newInstance.setTrafficKbpsAverage(getTrafficKbpsAverage());
	 * newInstance.setReqTrputKbpsDS(getReqTrputKbpsDS());
	 * newInstance.setReqTrputKbps(getReqTrputKbps());
	 * newInstance.setReqTrputKbpsUsed(getReqTrputKbpsUsed());
	 * newInstance.setReqTrputKbpsUS(getReqTrputKbpsUS());
	 * newInstance.setReqTrputKbps4ThisNodeBSFAlloc(getReqTrputKbps4ThisNodeBSFAlloc
	 * ()); newInstance.setIubOverheadFactor(getIubOverheadFactor());
	 * newInstance.setLoadFactor4Dimensioning(getLoadFactor4Dimensioning());
	 * newInstance.setLoadFactor4OverloadedAlarms(getLoadFactor4OverloadedAlarms());
	 * newInstance.setLockChain4ThisLeafBtsNodeB(getLockChain4ThisLeafBtsNodeB());
	 * newInstance.setSoftHandover(getSoftHandover());
	 * newInstance.setSofterHandover(getSofterHandover());
	 * newInstance.setDesiredMsc(getDesiredMsc());
	 * newInstance.setRncSubrack(getRncSubrack());
	 * newInstance.setNbSimActiveCE100(getNbSimActiveCE100());
	 * newInstance.setNbSimActiveCE95(getNbSimActiveCE95());
	 * newInstance.setNbSimActiveCE98(getNbSimActiveCE98());
	 * newInstance.setNbSimActiveCEAvg(getNbSimActiveCEAvg() );
	 * newInstance.setEthVCMapping(getEthVCMapping());
	 * newInstance.setIubTrputForNodeB2RncOpt(getIubTrputForNodeB2RncOpt());
	 * newInstance.setNbOfCells(getNbOfCells());
	 * newInstance.setOldRncSubrack(getOldRncSubrack());
	 * newInstance.setTransmissionArchitectureMode(getTransmissionArchitectureMode()
	 * ); newInstance.setVlanId(getVlanId());
	 * newInstance.setAf11BwPriority(getAf11BwPriority());
	 * newInstance.setAf12BwPriority(getAf12BwPriority());
	 * newInstance.setBeBwPriority(getBeBwPriority());
	 * newInstance.setMaxNbCells(getMaxNbCells());
	 * newInstance.setMaxNbErlangs(getMaxNbErlangs());
	 * newInstance.setMaxCsULTrput(getMaxCsULTrput());
	 * newInstance.setMaxULTrput(getMaxULTrput());
	 * newInstance.setMaxPsULTrput(getMaxPsULTrput());
	 * newInstance.setMaxNbCsUsersSupp(getMaxNbCsUsersSupp());
	 * newInstance.setMaxNbPsUsersSupp(getMaxNbPsUsersSupp());
	 * newInstance.setMaxAvailableChannelDownlink(getMaxAvailableChannelDownlink());
	 * newInstance.setMaxAvailableChannelUplink(getMaxAvailableChannelUplink());
	 * newInstance.setMaxCsDLTrput(getMaxCsDLTrput());
	 * newInstance.setMaxDLTrput(getMaxDLTrput());
	 * newInstance.setMaxPsDLTrput(getMaxPsDLTrput());
	 * newInstance.setAvailableCesPerCellinDownLink(getAvailableCesPerCellinDownLink
	 * ());
	 * newInstance.setAvailableCesPerCellinUpLink(getAvailableCesPerCellinUpLink());
	 * newInstance.setMaxTransmitPowerPerCell(getMaxTransmitPowerPerCell());
	 * newInstance.setMaxRtwpPerCell(getMaxRtwpPerCell());
	 * newInstance.setMaxTransmitPower(getMaxTransmitPower());
	 * newInstance.setChangedate(getChangedate());
	 * newInstance.setInsertdate(getInsertdate());
	 * newInstance.setExternalCode(getExternalCode()); if(getNetStatus() != null)
	 * newInstance.setNetStatus((NetStatus) getNetStatus().clone());
	 * if(getSubNetStatus() != null) newInstance.setSubNetStatus((SubNetStatus)
	 * getSubNetStatus().clone()); if(getProvisionedDate() != null)
	 * newInstance.setProvisionedDate(getProvisionedDate());
	 * if(getRoleContainerBean() != null)
	 * newInstance.setRoleContainerBean((RanBsNode) getRoleContainerBean());
	 * newInstance.setVersionId(getVersionId()); if(getRnc() != null)
	 * newInstance.setRnc(getRnc().copy()); if(getLacBean() != null)
	 * newInstance.setLacBean((ThreeGLocationArea) getLacBean().clone());
	 * if(getRacBean() != null) newInstance.setRacBean((ThreeGRoutingArea)
	 * getRacBean().clone()); if(getThreegCellMap() != null)
	 * newInstance.setThreegCellMap(new HashMap<>(getThreegCellMap()));
	 * if(getConnectedAntennas() != null) newInstance.setConnectedAntennas(new
	 * HashMap<>(getConnectedAntennas())); if(getNeConnections() != null)
	 * newInstance.setNeConnections(new HashMap<>(getNeConnections()));
	 * if(getRanLogicalInterfaces() != null) newInstance.setRanLogicalInterfaces(new
	 * HashMap<>(getRanLogicalInterfaces())); if(getLogicalConnections() != null)
	 * newInstance.setLogicalConnections(new HashMap<>(getLogicalConnections()));
	 * newInstance.setLAC(getLAC()); newInstance.setOldLac(getOldLac());
	 * ArrayList<String> groups = this.getGroupLabels();
	 * newInstance.setGroupLabels(groups); if(getSite() != null)
	 * newInstance.setSite((Site) getSite().clone());
	 * newInstance.setSelectedOnGis(false);
	 * newInstance.setOnSiteNumber(getOnSiteNumber()); if(getType() != null)
	 * newInstance.setType(new Role3GType(getType()));
	 * newInstance.setNbLanPort(getNbLanPort()); if(getOperator() != null)
	 * newInstance.setOperator((Operator) getOperator().clone());
	 * newInstance.setVlanId(getVlanId());
	 * newInstance.setAf11BwPriority(getAf11BwPriority());
	 * newInstance.setAf12BwPriority(getAf12BwPriority());
	 * newInstance.setBeBwPriority(getBeBwPriority());
	 * newInstance.setTransmissionArchitectureMode(getTransmissionArchitecture());
	 * if(getLac() != null) newInstance.setLac((ThreeGLocationArea)
	 * getLac().clone()); if(getRac() != null)
	 * newInstance.setRac((ThreeGRoutingArea) getRac().clone());
	 * copyConfigurationToNewNode(newInstance);
	 * newInstance.setExternalCode(getExternalCode());
	 * 
	 * return newInstance; }
	 * 
	 * 
	 * @Override
	 * 
	 * @Transient public String getRealObject() { return getRoleContainerBean(); }
	 */

}
