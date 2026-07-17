package com.nettom.ace.ucmdb.domain.model.network.fiveg;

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
@Table(name = "GNODEB")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value = "Role5G")
@DiscriminatorOptions(force = true)
public class Role5G extends GNodeB {

	private static final long serialVersionUID = 1L;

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

	public void setGnodebname(String name) {
		super.setName(name);
	}

	@Transient
	@XmlTransient
	public String getGnodebname() {
		return super.getName();
	}

	@Override
	public void setName(String name) {
		super.setName(name);
	}

	public void setGnodebobjectId(String objectId) {
		super.setObjectId(objectId);
	}

	@Transient
	@XmlTransient
	public String getGnodebobjectId() {
		return super.getObjectId();
	}

	@Override
	public void setObjectId(String objectId) {
		super.setObjectId(objectId);
	}

	public void setGnodeboperator(Operator operator) {
		super.setOperator(operator);
	}

	@Transient
	@XmlTransient
	public String getGnodeboperator() {
		return super.getOperator();
	}

	@Override
	public void setOperator(String operator) {
		super.setOperator(operator);
	}

	@Override
	public void setMaxnbofcells(Long maxnbofcells) {
		super.setMaxnbofcells(maxnbofcells);
	}

	public void setGnodebmaxnbOutgoingsPorts(Long maxnbOutgoingsPorts) {
		super.setMaxnbOutgoingsPorts(maxnbOutgoingsPorts);
	}

	@Override
	public void setMaxnbOutgoingsPorts(Long maxnbOutgoingsPorts) {
		super.setMaxnbOutgoingsPorts(maxnbOutgoingsPorts);
	}

	public void setGnodebmaxnbofusersSupp(Long maxnbofusersSupp) {
		super.setMaxnbofusersSupp(maxnbofusersSupp);
	}

	@Override
	public void setMaxnbofusersSupp(Long maxnbofusersSupp) {
		super.setMaxnbofusersSupp(maxnbofusersSupp);
	}

	public void setGnodebuplinkPeakThroughput(Float uplinkPeakThroughput) {
		super.setUplinkPeakThroughput(uplinkPeakThroughput);
	}

	@Transient
	@XmlTransient
	public Float getGnodebuplinkPeakThroughput() {
		return super.getUplinkPeakThroughput();
	}

	@Override
	public void setUplinkPeakThroughput(Float uplinkPeakThroughput) {
		super.setUplinkPeakThroughput(uplinkPeakThroughput);
	}

	public void setGnodebdownlinkPeakThroughput(Float downlinkPeakThroughput) {
		super.setDownlinkPeakThroughput(downlinkPeakThroughput);
	}

	@Transient
	@XmlTransient
	public Float getGnodebdownlinkPeakThroughput() {
		return super.getDownlinkPeakThroughput();
	}

	@Override
	public void setDownlinkPeakThroughput(Float downlinkPeakThroughput) {
		super.setDownlinkPeakThroughput(downlinkPeakThroughput);
	}

	public void setGnodebmaxPowerInDownlink(Float maxPowerinDownlink) {
		super.setMaxPowerInDownlink(maxPowerinDownlink);
	}

	@Transient
	@XmlTransient
	public Float getGnodebmaxPowerInDownlink() {
		return super.getMaxPowerInDownlink();
	}

	@Override
	public void setMaxPowerInDownlink(Float maxPowerinDownlink) {
		super.setMaxPowerInDownlink(maxPowerinDownlink);
	}

	public void setGnodebelementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

	@Transient
	@XmlTransient
	public String getGnodebelementNodeId() {
		return super.getElementNodeId();
	}

	public void setGnodebnetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setGnodebprovisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	public void setGnodebsubNetStatus(String subNetStatus) {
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
	public String getGnodebnetStatus() {
		return super.getNetStatus();
	}

	@Transient
	@XmlTransient
	public LocalDateTime getGnodebprovisionedDate() {
		return super.getProvisionedDate();
	}

	@Transient
	@XmlTransient
	public String getGnodebsubNetStatus() {
		return super.getSubNetStatus();
	}

	@Override
	public void setElementNodeId(String elementNodeId) {
		super.setElementNodeId(elementNodeId);
	}

}
