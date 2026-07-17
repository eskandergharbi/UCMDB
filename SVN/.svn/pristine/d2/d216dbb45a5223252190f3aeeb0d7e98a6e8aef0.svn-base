package com.nettom.ace.ucmdb.domain.model.network.fourg;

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

@Entity
@Table(name = "ENODEB")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "Role4G")
@DiscriminatorOptions(force = true)
public class Role4G extends ENodeB {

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
	@Transient
	public String getOamIp() {
		return super.getOamIp();
	}

	@Override
	public void setENodeBType(String NodeBType) {
		super.setENodeBType(NodeBType);
	}

	@Override
	public void setSite(String siteBean) {
		super.setSite(siteBean);
	}

	public void setEnodebname(String name) {
		super.setName(name);
	}

	@Transient
	@XmlTransient
	public String getEnodebname() {
		return super.getName();
	}

	@Override
	public void setName(String name) {
		super.setName(name);
	}

	public void setEnodebobjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Transient
	@XmlTransient
	public String getEnodebobjectId() {
		return super.getObjectId();
	}

	@Override
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	public void setEnodeboperator(String operator) {
		super.setOperator(operator);
	}

	@Transient
	@XmlTransient
	public String getEnodeboperator() {
		return super.getOperator();
	}

	@Override
	public void setOperator(String operator) {
		super.setOperator(operator);
	}

	public void setEnodebmaxnbofcells(Long maxnbofcells) {
		super.setMaxnbofcells(maxnbofcells);
	}

	@Transient
	@XmlTransient
	public Long getEnodebmaxnbofcells() {
		return super.getMaxnbofcells();
	}

	@Override
	public void setMaxnbofcells(Long maxnbofcells) {
		super.setMaxnbofcells(maxnbofcells);
	}

	public void setEnodebmaxnbOutgoingsPorts(Long maxnbOutgoingsPorts) {
		super.setMaxnbOutgoingsPorts(maxnbOutgoingsPorts);
	}

	@Transient
	@XmlTransient
	public Long getEnodebmaxnbOutgoingsPorts() {
		return super.getMaxnbOutgoingsPorts();
	}

	@Override
	public void setMaxnbOutgoingsPorts(Long maxnbOutgoingsPorts) {
		super.setMaxnbOutgoingsPorts(maxnbOutgoingsPorts);
	}

	public void setEnodebmaxnbofusersSupp(Long maxnbofusersSupp) {
		super.setMaxnbofusersSupp(maxnbofusersSupp);
	}

	@Transient
	@XmlTransient
	public Long getEnodebmaxnbofusersSupp() {
		return super.getMaxnbofusersSupp();
	}

	@Override
	public void setMaxnbofusersSupp(Long maxnbofusersSupp) {
		super.setMaxnbofusersSupp(maxnbofusersSupp);
	}

	public void setEnodebuplinkPeakThroughput(Float uplinkPeakThroughput) {
		super.setUplinkPeakThroughput(uplinkPeakThroughput);
	}

	@Transient
	@XmlTransient
	public Float getEnodebuplinkPeakThroughput() {
		return super.getUplinkPeakThroughput();
	}

	@Override
	public void setUplinkPeakThroughput(Float uplinkPeakThroughput) {
		super.setUplinkPeakThroughput(uplinkPeakThroughput);
	}

	public void setEnodebdownlinkPeakThroughput(Float downlinkPeakThroughput) {
		super.setDownlinkPeakThroughput(downlinkPeakThroughput);
	}

	@Transient
	@XmlTransient
	public Float getEnodebdownlinkPeakThroughput() {
		return super.getDownlinkPeakThroughput();
	}

	@Override
	public void setDownlinkPeakThroughput(Float downlinkPeakThroughput) {
		super.setDownlinkPeakThroughput(downlinkPeakThroughput);
	}

	public void setEnodebmaxPowerInDownlink(Float maxPowerinDownlink) {
		super.setMaxPowerInDownlink(maxPowerinDownlink);
	}

	@Transient
	@XmlTransient
	public Float getEnodebmaxPowerInDownlink() {
		return super.getMaxPowerInDownlink();
	}

	@Override
	public void setMaxPowerInDownlink(Float maxPowerinDownlink) {
		super.setMaxPowerInDownlink(maxPowerinDownlink);
	}

	public void setEnodebelementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

	@Transient
	@XmlTransient
	public String getEnodebelementNodeId() {
		return super.getElementNodeId();
	}

	public void setEnodebnetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setEnodebprovisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	public void setEnodebsubNetStatus(String subNetStatus) {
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

	@Transient
	@XmlTransient
	public String getEnodebnetStatus() {
		return super.getNetStatus();
	}

	@Transient
	@XmlTransient
	public LocalDateTime getEnodebprovisionedDate() {
		return super.getProvisionedDate();
	}

	@Transient
	@XmlTransient
	public String getEnodebsubNetStatus() {
		return super.getSubNetStatus();
	}

	@Override
	public void setElementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

}
