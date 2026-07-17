package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpPrefixList;

@Entity
@Table(name = "UCMDB_IPPREFIXLIST_VW")
public class InvIPPrefixRecord extends NepObject{

	private static final long serialVersionUID = -3657907061350851511L;
	private String name;
	private String nodeId;
	private String versionId;
	private Integer sequence;
	private String description;
	private String networkIp;
	private String mask;
	private DataStatus status;
	private IpAction action;
	private ComparisonTool comparisonTool;
	private Integer cidr1;
	private Integer cidr2;
	
	@Id
	@Column(name = "IPPREFIXLISTID")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@Override
	public void setId(String id) {
		// TODO Auto-generated method stub
		super.setId(id);
	}
	@PropertyUI(displayName = "Name", order = 0)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	@PropertyUI(displayName = "Sequence", order = 1)
	@Column(name = "SEQUENCE")
	public Integer getSequence() {
		return sequence;
	}

	public void setSequence(Integer sequence) {
		this.sequence = sequence;
	}

	@PropertyUI(displayName = "Description", order = 2)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	@PropertyUI(displayName = "Network IP", order = 3)
	@Column(name = "NETWORKIP")
	public String getNetworkIp() {
		return networkIp;
	}

	public void setNetworkIp(String networkIp) {
		this.networkIp = networkIp;
	}

	@PropertyUI(displayName = "IP Mask", order = 4)
	@Column(name = "MASK")
	public String getMask() {
		return mask;
	}

	public void setMask(String mask) {
		this.mask = mask;
	}

	@PropertyUI(displayName = "Action", order = 5)
	@Column(name = "ACTION")
	@Enumerated(EnumType.STRING)
	public IpAction getAction() {
		return action;
	}
	
	public void setAction(IpAction action) {
		this.action = action;
	}
	
	@PropertyUI(displayName = "Status", order = 6)
	@Column(name = "STATUS")
	@Enumerated(EnumType.STRING)
	public DataStatus getStatus() {
		return status;
	}
	
	public void setStatus(DataStatus status) {
		this.status = status;
	}

	@PropertyUI(displayName = "Compare Tool", order = 7)
	@Column(name = "COMPARISONTOOL")
	@Enumerated(EnumType.STRING)
	public ComparisonTool getComparisonTool() {
		return comparisonTool;
	}
	
	public void setComparisonTool(ComparisonTool comparisonTool) {
		this.comparisonTool = comparisonTool;
	}
	
	@PropertyUI(displayName = "Cidr1", order = 8)
	@Column(name = "CIDR1")
	public Integer getCidr1() {
		return cidr1;
	}

	public void setCidr1(Integer cidr1) {
		this.cidr1 = cidr1;
	}

	@PropertyUI(displayName = "Cidr2", order = 9)
	@Column(name = "CIDR2")
	public Integer getCidr2() {
		return cidr2;
	}

	public void setCidr2(Integer cidr2) {
		this.cidr2 = cidr2;
	}
	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	public IpPrefixList toIpPrefixList(){
		IpPrefixList ipPrefixList = new IpPrefixList();
		ipPrefixList.setId(getId());
		ipPrefixList.setNodeId(getNodeId());
		ipPrefixList.setVersionId(getVersionId());
		ipPrefixList.setAction(getAction());
		ipPrefixList.setDesciption(getDescription());
		ipPrefixList.setName(getName());
		ipPrefixList.setSequence(getSequence());
		ipPrefixList.setNetworkIp(getNetworkIp());
		ipPrefixList.setMask(getMask());
		ipPrefixList.setStatus(getStatus());
		ipPrefixList.setComparisonTool(getComparisonTool());
		ipPrefixList.setCidr1(getCidr1());
		ipPrefixList.setCidr2(getCidr2());
		return ipPrefixList;
	}
}
