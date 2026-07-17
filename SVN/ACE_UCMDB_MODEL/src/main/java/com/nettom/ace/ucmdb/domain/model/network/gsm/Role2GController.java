package com.nettom.ace.ucmdb.domain.model.network.gsm;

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
@Table(name = "BSC")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorOptions(force = true)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "Role2GController")
public class Role2GController extends Bsc {

	private static final long serialVersionUID = -6991449506445073808L;

	private String roleContainer;

	public Role2GController() {
		super();
	}

	public Role2GController(String id) {
		super(id);
	}

	@Column(name = "role_Container")
	public String getRoleContainer() {
		return roleContainer;
	}

	public void setRoleContainer(String roleContainer) {
		this.roleContainer = roleContainer;
	}

	@Override
	@Transient
	public String getOamIp() {
		return super.getOamIp();
	}

	 public void setBscobjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Transient
	@XmlTransient
	public String getBscobjectId() {
		return super.getObjectId();
	}

	@Override
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	public void setBscname(String name) {
		super.setName(name);
	}

	@Transient
	@XmlTransient
	public String getBscname() {
		return super.getName();
	}

	@Override
	public void setName(String name) {
		super.setName(name);
	}

	public void setBscoperator(Operator operator) {
		super.setOperator(operator);
	}

	@Transient
	@XmlTransient
	public String getBscoperator() {
		return super.getOperator();
	}

	@Override
	public void setOperator(String operator) {
		super.setOperator(operator);
	}

	public void setBscmsc(String msc) {
		super.setMsc(msc);
	}

	@Transient
	@XmlTransient
	public String getBscmsc() {
		return super.getMsc();
	}

	public void setBscsgsn(String sgsn) {
		super.setSgsn(sgsn);
	}

	@Transient
	@XmlTransient
	public String getBscsgsn() {
		return super.getSgsn();
	}

	 
	public void setBscmaxNbBts(Long maxNbBts) {
		super.setMaxNbBts(maxNbBts);
	}

	@Transient
	@XmlTransient
	public Long getBscmaxNbBts() {
		return super.getMaxNbBts();
	}

	@Override
	public void setMaxNbBts(Long maxNbBts) {
		super.setMaxNbBts(maxNbBts);
	}

	public void setBscmaxNbCells(Long maxNbCells) {
		super.setMaxNbCells(maxNbCells);
	}

	@Transient
	@XmlTransient
	public Long getBscmaxNbCells() {
		return super.getMaxNbCells();
	}

	@Override
	public void setMaxNbCells(Long maxNbCells) {
		super.setMaxNbCells(maxNbCells);
	}

	public void setBscmaxNbTrxs(Long maxNbTrxs) {
		super.setMaxNbTrxs(maxNbTrxs);
	}

	@Transient
	@XmlTransient
	public Long getBscmaxNbTrxs() {
		return super.getMaxNbTrxs();
	}

	@Override
	public void setMaxNbTrxs(Long maxNbTrxs) {
		super.setMaxNbTrxs(maxNbTrxs);
	}

 	public void setBscmaxErlangs(Float maxNbErlangs) {
		super.setMaxErlangs(maxNbErlangs);
	}

	@Transient
	@XmlTransient
	public Float getBscmaxErlangs() {
		return super.getMaxErlangs();
	}

	@Override
	public void setMaxErlangs(Float maxNbErlangs) {
		super.setMaxErlangs(maxNbErlangs);
	}

 	public void setBscmaxNbAbisPorts(Integer maxNbAbisPorts) {
		super.setMaxNbAbisPorts(maxNbAbisPorts);
	}

	@Transient
	@XmlTransient
	public Integer getBscmaxNbAbisPorts() {
		return super.getMaxNbAbisPorts();
	}

	@Override
	public void setMaxNbAbisPorts(Integer maxNbAbisPorts) {
		super.setMaxNbAbisPorts(maxNbAbisPorts);
	}

//	Trau Boards,Pcu Card Location no need to change it

 	public void setBscmaxNbAterCSports(Integer maxNbAterCsPorts) {
		super.setMaxNbAterCSports(maxNbAterCsPorts);
	}

	@Transient
	@XmlTransient
	public Integer getBscmaxNbAterCSports() {
		return super.getMaxNbAterCSports();
	}

	@Override
	public void setMaxNbAterCSports(Integer maxNbAterCsPorts) {
		super.setMaxNbAterCSports(maxNbAterCsPorts);
	}

 	public void setBscmaxNbAterPsGbPorts(Long maxNbAterPsGbPorts) {
		super.setMaxNbAterPsGbPorts(maxNbAterPsGbPorts);
	}

	@Transient
	@XmlTransient
	public Long getBscmaxNbAterPsGbPorts() {
		return super.getMaxNbAterPsGbPorts();
	}

	@Override
	public void setMaxNbAterPsGbPorts(Long maxNbAterPsGbPorts) {
		super.setMaxNbAterPsGbPorts(maxNbAterPsGbPorts);
	}

	public void setBscmaxNbCsUsersSupp(Integer maxNbCsSubscribers) {
		super.setMaxNbCsUsersSupp(maxNbCsSubscribers);
	}
 

	@Override
	public void setMaxNbCsUsersSupp(Integer maxNbCsSubscribers) {
		super.setMaxNbCsUsersSupp(maxNbCsSubscribers);
	}

	public void setBscmaxNbE1(Integer maxNbE1) {
		super.setMaxNbE1(maxNbE1);
	}

	@Transient
	@XmlTransient
	public Integer getBscmaxNbE1() {
		return super.getMaxNbE1();
	}

	@Override
	public void setMaxNbE1(Integer maxNbE1) {
		super.setMaxNbE1(maxNbE1);
	}

 	public void setBscmaxNbETH(Integer maxNbEth) {
		super.setMaxNbETH(maxNbEth);
	}
 
	@Override
	public void setMaxNbETH(Integer maxNbEth) {
		super.setMaxNbETH(maxNbEth);
	}

 	public void setBscmaxNbLapd16KbpsChannels(Float maxNbLapbd16KpbsChannels) {
		super.setMaxNbLapd16KbpsChannels(maxNbLapbd16KpbsChannels);
	}
 
	@Override
	public void setMaxNbLapd16KbpsChannels(Float maxNbLapbd16KpbsChannels) {
		super.setMaxNbLapd16KbpsChannels(maxNbLapbd16KpbsChannels);
	}

 	public void setBscmaxNbPcuCards(Long maxNbPcuCards) {
		super.setMaxNbPcuCards(maxNbPcuCards);
	}

	@Transient
	@XmlTransient
	public Long getBscmaxNbPcuCards() {
		return super.getMaxNbPcuCards();
	}

	@Override
	public void setMaxNbPcuCards(Long maxNbPcuCards) {
		super.setMaxNbPcuCards(maxNbPcuCards);
	}
	public void setBscmaxNbPsUsersSupp(Integer maxNbPsSubscribers) {
		super.setMaxNbPsUsersSupp(maxNbPsSubscribers);
	}
	@Override
	public void setMaxNbPsUsersSupp(Integer maxNbPsSubscribers) {
		super.setMaxNbPsUsersSupp(maxNbPsSubscribers);
	}

 	public void setBscmaxNbSTM(Integer maxNbStm) {
		super.setMaxNbSTM(maxNbStm);
	}

	@Transient
	@XmlTransient
	public Integer getBscmaxNbSTM() {
		return super.getMaxNbSTM();
	}

	@Override
	public void setMaxNbSTM(Integer maxNbStm) {
		super.setMaxNbSTM(maxNbStm);
	}

 	public void setBscmaxThroughput(Float maxTrput) {
		super.setMaxThroughput(maxTrput);
	}

	@Transient
	@XmlTransient
	public Float getBscmaxThroughput() {
		return super.getMaxThroughput();
	}

	@Override
	public void setMaxThroughput(Float maxTrput) {
		super.setMaxThroughput(maxTrput);
	}

	@Override
	@Transient
	public String getPcuCardList() {
		return super.getPcuCardList();
	}

	public void setBscmaxUplinkThroughput(Float maxUplinkThroughput) {
		super.setMaxUplinkThroughput(maxUplinkThroughput);
	}

	@Transient
	@XmlTransient
	public Float getBscmaxUplinkThroughput() {
		return super.getMaxUplinkThroughput();
	}

	@Override
	public void setMaxUplinkThroughput(Float maxUplinkThroughput) {
		super.setMaxUplinkThroughput(maxUplinkThroughput);
	}

	public void setBscelementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

	@Transient
	@XmlTransient
	public String getBscelementNodeId() {
		return super.getElementNodeId();
	}

	@Override
	public void setElementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

	public void setBscnetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setBscprovisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	public void setBscsubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	@Transient
	@XmlTransient
	public String getBscnetStatus() {
		return super.getNetStatus();
	}

	@Transient
	@XmlTransient
	public LocalDateTime getBscprovisionedDate() {
		return super.getProvisionedDate();
	}

	@Transient
	@XmlTransient
	public String getBscsubNetStatus() {
		return super.getSubNetStatus();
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

	@Override
	@Transient
	public String getRealObject() {
		return getRealObject();
	}

	@Override
	public Role2GController copy() {
		Role2GController newInstance = (Role2GController) clone();
		newInstance.setId(getId());
		 
		newInstance.setOnSiteNumber(getOnSiteNumber());
		 
		 
		return newInstance;
	}

}