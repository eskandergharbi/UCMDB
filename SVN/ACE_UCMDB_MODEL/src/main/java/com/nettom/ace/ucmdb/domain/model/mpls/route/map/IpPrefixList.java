package com.nettom.ace.ucmdb.domain.model.mpls.route.map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterConnector;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.ComparisonTool;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.IpAction;

@Entity
@Table(name = "IPPREFIXLIST")
public class IpPrefixList extends NepObject {

	private static final long serialVersionUID = 1L;

	private String nodeId;
	private String name;
	private IpAction action;
	private Integer sequence;
	private String networkIp;
	private String mask;
	private ComparisonTool comparisonTool;
	private Integer cidr1;
	private Integer cidr2;
	private String desciption;
	private String versionId;
	private DataStatus status;
	protected ImporterConnector importerConnector;

	@Transient
	public ImporterConnector getImporterConnector() {
		return importerConnector;
	}

	public void setImporterConnector(ImporterConnector importerConnector) {
		this.importerConnector = importerConnector;
	}

	@Column(name = "ipprefixlistid")
	@Id
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "nodeid")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "action")
	@Enumerated(EnumType.STRING)
	public IpAction getAction() {
		return action;
	}

	public void setAction(IpAction action) {
		this.action = action;
	}

	@Column(name = "sequence")
	public Integer getSequence() {
		return sequence;
	}

	public void setSequence(Integer sequence) {
		this.sequence = sequence;
	}

	@Column(name = "networkip")
	public String getNetworkIp() {
		return networkIp;
	}

	public void setNetworkIp(String networkIp) {
		this.networkIp = networkIp;
	}

	@Column(name = "mask")
	public String getMask() {
		return mask;
	}

	public void setMask(String mask) {
		this.mask = mask;
	}

	@Column(name = "comparisontool")
	@Enumerated(EnumType.STRING)
	public ComparisonTool getComparisonTool() {
		return comparisonTool;
	}

	public void setComparisonTool(ComparisonTool comparisonTool) {
		this.comparisonTool = comparisonTool;
	}

	@Column(name = "cidr1")
	public Integer getCidr1() {
		return cidr1;
	}

	public void setCidr1(Integer cidr1) {
		this.cidr1 = cidr1;
	}

	@Column(name = "cidr2")
	public Integer getCidr2() {
		return cidr2;
	}

	public void setCidr2(Integer cidr2) {
		this.cidr2 = cidr2;
	}

	@Column(name = "description")
	public String getDesciption() {
		return desciption;
	}

	public void setDesciption(String desciption) {
		this.desciption = desciption;
	}

	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "status")
	@Enumerated(EnumType.STRING)
	public DataStatus getStatus() {
		return status;
	}

	public void setStatus(DataStatus status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return getName();
	}
}
