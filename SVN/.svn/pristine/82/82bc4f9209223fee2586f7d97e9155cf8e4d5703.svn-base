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


/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author msati
 */
@Entity
@Table(name = "RNC")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorOptions(force = true)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "Role3GController")
public class Role3GController extends Rnc {

	private static final long serialVersionUID = -6991449506445073808L;

	private String roleContainer;

	@Column(name = "role_Container")
	public String getRoleContainer() {
		return roleContainer;
	}

	public void setRoleContainer(String roleContainer) {
		this.roleContainer = roleContainer;
	}

	@Override
	public void setRncType(String rncType) {
		super.setRncType(rncType);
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
	public String getOamIp() {
		return super.getOamIp();
	}

	public void setRncobjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Transient
	@XmlTransient
	public String getRncobjectId() {
		return super.getObjectId();
	}

	@Override
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	public void setRncname(String name) {
		super.setName(name);
	}

	@Transient
	@XmlTransient
	public String getRncname() {
		return super.getName();
	}

	@Override
	public void setName(String name) {
		super.setName(name);
	}

	public void setRncmaxNbofNodebs(Long maxNbNodeb) {
		super.setMaxNbofNodebs(maxNbNodeb);
	}

 
	@Override
	public void setMaxNbofNodebs(Long maxNbNodeb) {
		super.setMaxNbofNodebs(maxNbNodeb);
	}

	public void setRncmaxnbofcells(Long maxNbCells) {
		super.setMaxnbofcells(maxNbCells);
	}

 
	@Override
	public void setMaxnbofcells(Long maxNbCells) {
		super.setMaxnbofcells(maxNbCells);
	}

	public void setRncoperator(String operator) {
		super.setOperator(operator);
	}

	@Transient
	@XmlTransient
	public String getRncoperator() {
		return super.getOperator();
	}

	@Override
	public void setOperator(String operator) {
		super.setOperator(operator);
	}

	public void setRncmaxnbearlangs(Float maxNbErlangs) {
		super.setMaxnbearlangs(maxNbErlangs);
	}
 
	@Override
	public void setMaxnbearlangs(Float maxNbErlangs) {
		super.setMaxnbearlangs(maxNbErlangs);
	}
 
	public void setRncmaxnbusers(Float maxNbSimUser) {
		super.setMaxnbusers(maxNbSimUser);
	}
 
	@Override
	public void setMaxnbusers(Float maxNbSimUser) {
		super.setMaxnbusers(maxNbSimUser);
	}

	public void setRncmaxCsDLTrput(Float maxCsDLTrput) {
		super.setMaxCsDLTrput(maxCsDLTrput);
	}

	@Transient
	@XmlTransient
	public Float getRncmaxCsDLTrput() {
		return super.getMaxCsDLTrput();
	}

	@Override
	public void setMaxCsDLTrput(Float maxCsDLTrput) {
		super.setMaxCsDLTrput(maxCsDLTrput);
	}

	public void setRncmaxPsDLTrput(Float maxPsDLTrput) {
		super.setMaxPsDLTrput(maxPsDLTrput);
	}

	@Transient
	@XmlTransient
	public Float getRncmaxPsDLTrput() {
		return super.getMaxPsDLTrput();
	}

	@Override
	public void setMaxPsDLTrput(Float maxPsDLTrput) {
		super.setMaxPsDLTrput(maxPsDLTrput);
	}

	public void setRncmaxDLTrput(Float maxDLTrput) {
		super.setMaxDLTrput(maxDLTrput);
	}

	@Transient
	@XmlTransient
	public Float getRncmaxDLTrput() {
		return super.getMaxDLTrput();
	}

	@Override
	public void setMaxDLTrput(Float maxDLTrput) {
		super.setMaxDLTrput(maxDLTrput);
	}

	public void setRncmaxCsULTrput(Float maxCsULTrput) {
		super.setMaxCsULTrput(maxCsULTrput);
	}

	@Transient
	@XmlTransient
	public Float getRncmaxCsULTrput() {
		return super.getMaxCsULTrput();
	}

	@Override
	public void setMaxCsULTrput(Float maxCsULTrput) {
		super.setMaxCsULTrput(maxCsULTrput);
	}

	public void setRncmaxPsULTrput(Float maxPsULTrput) {
		super.setMaxPsULTrput(maxPsULTrput);
	}

	@Transient
	@XmlTransient
	public Float getRncmaxPsULTrput() {
		return super.getMaxPsULTrput();
	}

	@Override
	public void setMaxPsULTrput(Float maxPsULTrput) {
		super.setMaxPsULTrput(maxPsULTrput);
	}

	public void setRncmaxULTrput(Float maxULTrput) {
		super.setMaxULTrput(maxULTrput);
	}

	@Transient
	@XmlTransient
	public Float getRncmaxULTrput() {
		return super.getMaxULTrput();
	}

	@Override
	public void setMaxULTrput(Float maxULTrput) {
		super.setMaxULTrput(maxULTrput);
	}

 
	@Override
	public void setAvailablechannelelementsDownlink(Integer availableChannelElementsDownlink) {
		super.setAvailablechannelelementsDownlink(availableChannelElementsDownlink);
	}
 
	public void setRncavailablechannelelementsUplink(Integer availableChannelElementsUplink) {
		super.setAvailablechannelelementsUplink(availableChannelElementsUplink);
	}

	 
	@Override
	public void setAvailablechannelelementsUplink(Integer availableChannelElementsUplink) {
		super.setAvailablechannelelementsUplink(availableChannelElementsUplink);
	}

 
	public void setRncmaxiublicense(Float maxIubPerLicense) {
		super.setMaxiublicense(maxIubPerLicense);
	}
 
	@Override
	public void setMaxiublicense(Float maxIubPerLicense) {
		super.setMaxiublicense(maxIubPerLicense);
	}

	public void setRncmaxIubTrputPerES(Float maxIubTrputPerES) {
		super.setMaxIubTrputPerES(maxIubTrputPerES);
	}

	@Transient
	@XmlTransient
	public Float getRncmaxIubTrputPerES() {
		return super.getMaxIubTrputPerES();
	}

	@Override
	public void setMaxIubTrputPerES(Float maxIubTrputPerES) {
		super.setMaxIubTrputPerES(maxIubTrputPerES);
	}

	public void setRncmaxIubTrputPerMS(Float maxIubTrputPerMS) {
		super.setMaxIubTrputPerMS(maxIubTrputPerMS);
	}

	@Transient
	@XmlTransient
	public Float getRncmaxIubTrputPerMS() {
		return super.getMaxIubTrputPerMS();
	}

	@Override
	public void setMaxIubTrputPerMS(Float maxIubTrputPerMS) {
		super.setMaxIubTrputPerMS(maxIubTrputPerMS);
	}

	public void setRncelementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

	@Transient
	@XmlTransient
	public String getRncelementNodeId() {
		return super.getElementNodeId();
	}

	@Override
	public void setElementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

	public void setRncnetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setRncprovisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	public void setRncsubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	@Transient
	@XmlTransient
	public String getRncnetStatus() {
		return super.getNetStatus();
	}

	@Transient
	@XmlTransient
	public LocalDateTime getRncprovisionedDate() {
		return super.getProvisionedDate();
	}

	@Transient
	@XmlTransient
	public String getRncsubNetStatus() {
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

	/*
	 * @Override public Role3GController copy() {
	 * 
	 * Role3GController newInstance = (Role3GController) clone();
	 * newInstance.setId(getId()); newInstance.setVersionId(getVersionId());
	 * newInstance.setOnSiteNumber(getOnSiteNumber()); if (getType() != null) {
	 * Role3GControllerType role3GType = new Role3GControllerType();
	 * role3GType.setId(getType().getId()); newInstance.setType(role3GType); } if
	 * (getSite() != null) newInstance.setSite(new Site(getSite().getId()));
	 * 
	 * if (getMscBean() != null) newInstance.setMscBean(getMscBean().copy()); if
	 * (getSgsnBean() != null) newInstance.setSgsnBean(getSgsnBean().copy());
	 * newInstance.setOnSiteNumber(getOnSiteNumber());
	 * newInstance.setNodeBBeanList(new ArrayList<NodeB>(getNodeBBeanList()));
	 * newInstance.setRoleContainerBean(getRoleContainerBean());
	 * newInstance.setRncSubracksBeanList(new
	 * ArrayList<RncSubrack>(getRncSubracksBeanList()));
	 * 
	 * copyLogicalConnectedNode(newInstance);
	 * 
	 * return newInstance; }
	 */
}
