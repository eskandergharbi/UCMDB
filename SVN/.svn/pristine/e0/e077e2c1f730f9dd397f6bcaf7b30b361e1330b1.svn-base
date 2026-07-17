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
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.ExtendedAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpExtendedAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.IpStandardAccessList;
import com.nettom.ace.ucmdb.domain.model.mpls.route.map.StandardAccessList;

@Entity
@Table(name = "UCMDB_ACCESSLIST_VW")
public class InvAccessListRecord extends NepObject {

	private static final long serialVersionUID = 7578759466313793862L;

	private String nodeId;
	private String identifier;
	private Integer sequence;
	private String description;
	private DataStatus status;
	private IpAction action;
	private String versionId;
	private String srcIp;
	private String srcMask;
	private Boolean isAny;
	private String protocol;
	private String srcCompareTool;
	private String srcPort;
	private String destIp;
	private String destMask;
	private String destCompareTool;
	private String destPort;
	private String options;
	private String log;
	private String dType;
	private Boolean isDestAny;

	@Id
	@Column(name = "ACCESSLISTID")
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

	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@PropertyUI(displayName = "Identifier", order = 0)
	@Column(name = "IDENTIFIER")
	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}

	@PropertyUI(displayName = "Sequence", order = 1)
	@Column(name = "SEQUENCE")
	public Integer getSequence() {
		return sequence;
	}

	public void setSequence(Integer sequence) {
		this.sequence = sequence;
	}

	@PropertyUI(displayName = "Is Any", order = 2)
	@Column(name = "ISANY")
	public Boolean getIsAny() {
		return isAny;
	}

	public void setIsAny(Boolean isAny) {
		this.isAny = isAny;
	}

	@PropertyUI(displayName = "Source IP", order = 3)
	@Column(name = "SRCIP")
	public String getSrcIp() {
		return srcIp;
	}

	public void setSrcIp(String srcIp) {
		this.srcIp = srcIp;
	}

	@PropertyUI(displayName = "Source Mask", order = 4)
	@Column(name = "SRCMASK")
	public String getSrcMask() {
		return srcMask;
	}

	public void setSrcMask(String srcMask) {
		this.srcMask = srcMask;
	}

	@PropertyUI(displayName = "Description", order = 5)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@PropertyUI(displayName = "Action", order = 6)
	@Column(name = "ACTION")
	@Enumerated(EnumType.STRING)
	public IpAction getAction() {
		return action;
	}

	public void setAction(IpAction action) {
		this.action = action;
	}

	@PropertyUI(displayName = "Status", order = 7)
	@Column(name = "STATUS")
	@Enumerated(EnumType.STRING)
	public DataStatus getStatus() {
		return status;
	}

	public void setStatus(DataStatus status) {
		this.status = status;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "PROTOCOL")
	public String getProtocol() {
		return protocol;
	}

	public void setProtocol(String protocol) {
		this.protocol = protocol;
	}

	@Column(name = "SRCCOMPARETOOL")
	public String getSrcCompareTool() {
		return srcCompareTool;
	}

	public void setSrcCompareTool(String srcCompareTool) {
		this.srcCompareTool = srcCompareTool;
	}

	@Column(name = "SRCPORT")
	public String getSrcPort() {
		return srcPort;
	}

	public void setSrcPort(String srcPort) {
		this.srcPort = srcPort;
	}

	@Column(name = "DESTIP")
	public String getDestIp() {
		return destIp;
	}

	public void setDestIp(String destIp) {
		this.destIp = destIp;
	}

	@Column(name = "DESTMASK")
	public String getDestMask() {
		return destMask;
	}

	public void setDestMask(String destMask) {
		this.destMask = destMask;
	}

	@Column(name = "DESTCOMPARETOOL")
	public String getDestCompareTool() {
		return destCompareTool;
	}

	public void setDestCompareTool(String destCompareTool) {
		this.destCompareTool = destCompareTool;
	}

	@Column(name = "DESTPORT")
	public String getDestPort() {
		return destPort;
	}

	public void setDestPort(String destPort) {
		this.destPort = destPort;
	}

	@Column(name = "OPTIONS")
	public String getOptions() {
		return options;
	}

	public void setOptions(String options) {
		this.options = options;
	}

	@Column(name = "LOG")
	public String getLog() {
		return log;
	}

	public void setLog(String log) {
		this.log = log;
	}

	@Column(name = "DTYPE")
	public String getdType() {
		return dType;
	}

	public void setdType(String dType) {
		this.dType = dType;
	}

	@Column(name = "ISDESTANY")
	public Boolean getIsDestAny() {
		return isDestAny;
	}

	public void setIsDestAny(Boolean isDestAny) {
		this.isDestAny = isDestAny;
	}

	@Transient
	public StandardAccessList toStandardAccessList() {
		StandardAccessList standardAccessList = new StandardAccessList();
		standardAccessList.setId(getId());
		standardAccessList.setNodeId(getNodeId());
		standardAccessList.setVersionId(getVersionId());
		standardAccessList.setAction(getAction());
		standardAccessList.setAny(getIsAny());
		standardAccessList.setDescription(getDescription());
		standardAccessList.setIdentifier(getIdentifier());
		standardAccessList.setSequence(getSequence());
		standardAccessList.setSrcIp(getSrcIp());
		standardAccessList.setSrcMask(getSrcMask());
		standardAccessList.setStatus(getStatus());
		return standardAccessList;
	}

	@Transient
	public IpStandardAccessList toIpStandardAccessList() {
		IpStandardAccessList ipStandardAccessList = new IpStandardAccessList();
		ipStandardAccessList.setId(getId());
		ipStandardAccessList.setNodeId(getNodeId());
		ipStandardAccessList.setVersionId(getVersionId());
		ipStandardAccessList.setAction(getAction());
		ipStandardAccessList.setAny(getIsAny());
		ipStandardAccessList.setDescription(getDescription());
		ipStandardAccessList.setIdentifier(getIdentifier());
		ipStandardAccessList.setSequence(getSequence());
		ipStandardAccessList.setSrcIp(getSrcIp());
		ipStandardAccessList.setSrcMask(getSrcMask());
		ipStandardAccessList.setStatus(getStatus());
		return ipStandardAccessList;
	}

	@Transient
	public ExtendedAccessList toExtendedAccessList() {
		ExtendedAccessList extendedAccessList = new ExtendedAccessList();
		extendedAccessList.setId(getId());
		extendedAccessList.setNodeId(getNodeId());
		extendedAccessList.setVersionId(getVersionId());
		extendedAccessList.setAction(getAction());
		extendedAccessList.setAny(getIsAny());
		extendedAccessList.setDescription(getDescription());
		extendedAccessList.setIdentifier(getIdentifier());
		extendedAccessList.setSequence(getSequence());
		extendedAccessList.setSrcIp(getSrcIp());
		extendedAccessList.setSrcMask(getSrcMask());
		extendedAccessList.setStatus(getStatus());
		extendedAccessList.setProtocol(getProtocol());
		extendedAccessList.setSrcCompareTool(ComparisonTool.valueOf(getSrcCompareTool()));
		extendedAccessList.setDestAny(getIsDestAny());
		extendedAccessList.setDestIp(getDestIp());
		extendedAccessList.setDestMask(getDestMask());
		extendedAccessList.setDestCompareTool(ComparisonTool.valueOf(getDestCompareTool()));
		extendedAccessList.setSrcPort(getSrcPort());
		extendedAccessList.setDestPort(getDestPort());
		extendedAccessList.setOptions(getOptions());
		extendedAccessList.setLog(getLog());
		return extendedAccessList;
	}

	@Transient
	public IpExtendedAccessList toIpExtendedAccessList() {
		IpExtendedAccessList opExtendedAccessList = new IpExtendedAccessList();
		opExtendedAccessList.setId(getId());
		opExtendedAccessList.setNodeId(getNodeId());
		opExtendedAccessList.setVersionId(getVersionId());
		opExtendedAccessList.setAction(getAction());
		opExtendedAccessList.setAny(getIsAny());
		opExtendedAccessList.setDescription(getDescription());
		opExtendedAccessList.setIdentifier(getIdentifier());
		opExtendedAccessList.setSequence(getSequence());
		opExtendedAccessList.setSrcIp(getSrcIp());
		opExtendedAccessList.setSrcMask(getSrcMask());
		opExtendedAccessList.setStatus(getStatus());
		opExtendedAccessList.setProtocol(getProtocol());
		opExtendedAccessList.setSrcCompareTool(ComparisonTool.valueOf(getSrcCompareTool()));
		opExtendedAccessList.setDestAny(getIsDestAny());
		opExtendedAccessList.setDestIp(getDestIp());
		opExtendedAccessList.setDestMask(getDestMask());
		opExtendedAccessList.setDestCompareTool(ComparisonTool.valueOf(getDestCompareTool()));
		opExtendedAccessList.setSrcPort(getSrcPort());
		opExtendedAccessList.setDestPort(getDestPort());
		opExtendedAccessList.setOptions(getOptions());
		opExtendedAccessList.setLog(getLog());
		return opExtendedAccessList;
	}
}
