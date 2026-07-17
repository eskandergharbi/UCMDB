package com.nettom.ace.ucmdb.domain.model.network.logical;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import org.hibernate.annotations.DiscriminatorOptions;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "RANLOGICALINTERFACEPORT")
@Inheritance(strategy= InheritanceType.SINGLE_TABLE )
@DiscriminatorOptions(force=true)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue(value="Physical")
//@XmlSeeAlso(value=RanVirtualInterfacePort.class)
public class RanLogicalInterfacePort extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String portKey;//DB Id of LogicalInterface
	private String participant; //DB Id of RanInterfaceParticipant
	private String ip;
	private String subnet;
	private String nextHopIp;
	private Integer vlan;
	private Integer subInterfaceIndex;
	private String additionalInfo;

	// Constructors
	/** Default Constructor */
	public RanLogicalInterfacePort() {
		super();
	}

	/** Minimal Constructor */
	public RanLogicalInterfacePort(String id) {
		super();
		this.id = id;
	}

	@Override
	@Id
	@Column(name = "INTERFACE_PORT_ID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "PORT_KEY")
	public String getPortKey() {
		return portKey;
	}

	public void setPortKey(String portKey) {
		this.portKey = portKey;
	}

	@Column(name = "PARTICIPANT_ID")
	@XmlIDREF
	public String getParticipant() {
		return participant;
	}

	public void setParticipant(String participant) {
		this.participant = participant;
	}

	@Column(name = "IP")
	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	@Column(name = "SUBNET")
	public String getSubnet() {
		return subnet;
	}

	public void setSubnet(String subnet) {
		this.subnet = subnet;
	}

	@Column(name = "NEXTHOPIP")
	public String getNextHopIp() {
		return nextHopIp;
	}

	public void setNextHopIp(String nextHopIp) {
		this.nextHopIp = nextHopIp;
	}

	@Column(name = "Vlan")
	public Integer getVlan() {
		return vlan;
	}

	public void setVlan(Integer vlan) {
		this.vlan = vlan;
	}

	@Override
	public String toString() {
		return getPortKey() + (getSubInterfaceIndex() == null ? "" : "_" + getSubInterfaceIndex());
	}

	@Transient
	public String getDType()
	{
		return getClass().getAnnotation(DiscriminatorValue.class).value();
	}

	@Column(name = "SUBINTERFACEINDEX")
	public Integer getSubInterfaceIndex() {
		return subInterfaceIndex;
	}

	public void setSubInterfaceIndex(Integer subInterfaceIndex) {
		this.subInterfaceIndex = subInterfaceIndex;
	}

	@Column(name = "ADDITIONALINFO")
	public String getAdditionalInfo() {
		return additionalInfo;
	}

	public void setAdditionalInfo(String additionalInfo) {
		this.additionalInfo = additionalInfo;
	}

	@Transient
	public void init(String portKey,String participant,String ip,String subnet,String nextHopIp,Integer vlan,Integer subInterfaceIndex)
	{
		this.portKey=portKey;
		this.participant=participant;
		this.ip=ip;
		this.subnet=subnet;
		this.nextHopIp=nextHopIp;
		this.vlan=vlan;
		this.subInterfaceIndex=subInterfaceIndex;
	}

	@Transient
	public boolean isVirtual() {
		return false;
	}

}
