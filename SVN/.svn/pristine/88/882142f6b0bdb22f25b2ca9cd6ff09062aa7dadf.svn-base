package com.nettom.ace.ucmdb.domain.model.routingprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "GLOBALSTATICPROTOCOL")
public class GlobalStaticRoutingProtocol extends RoutingProtocol implements CommandLineProtocol {

	private static final long serialVersionUID = 1L;

	private String commandLine;
	private String versionId;

	/** Default Constructor */
	public GlobalStaticRoutingProtocol() {
		super();
	}

	/** Minimal Constructor */

	public GlobalStaticRoutingProtocol(String id) {
		super(id);
	}

	public GlobalStaticRoutingProtocol(String nodeId, PossibleNodeType nodeType, String versionId) {
		super(nodeId, nodeType);
		this.versionId = versionId;
	}

	@Id
	@Column(name = "GlobalStaticProtocolid")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "nodeId")
	public String getNodeId() {
		return this.nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "nodeType")
	public PossibleNodeType getNodeType() {
		return this.nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "CommandLine")
	public String getCommandLine() {
		return this.commandLine;
	}

	public void setCommandLine(String commandLine) {
		this.commandLine = commandLine;

	}

	@Column(name = "VersionId", nullable = false)
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Transient
	public void copy(GlobalStaticRoutingProtocol gsrp) {
		setId(gsrp.getId());
		setChangedate(gsrp.getChangedate());
		setChangedby(gsrp.getChangedby());
		setCommandLine(gsrp.getCommandLine());
		setExternalCode(gsrp.getExternalCode());
		setInsertBy(gsrp.getInsertBy());
		setInsertdate(gsrp.getInsertdate());
		setNetStatus(gsrp.getNetStatus());
		setNodeId(gsrp.getNodeId());
		setNodeType(gsrp.getNodeType());
		setVersionId(gsrp.getVersionId());
		setDumpsScript(gsrp.getDumpsScript());
	}
}
