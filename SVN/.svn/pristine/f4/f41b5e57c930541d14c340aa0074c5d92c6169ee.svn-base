package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "UCMDB_INTERFACEASSOCIATION_VW")
public class InvInterfaceAssociation {

	private String id;
	private String versionId;
	private String nodeId;
	private String mainInterfaceKey;
	private String associatedInterfaceKey;
	private String nodeType;
	private boolean allowTr;
	
	private String dtype;
	@Id
	@Column(name="INTERFACEASSOCIATIONID")
	public String getId()
	{
		return id;
	}
	
	public void setId(String id)
	{
		this.id = id;
	}
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	@Column(name = "MAININTERFACEKEY")
	public String getMainInterfaceKey() {
		return mainInterfaceKey;
	}
	public void setMainInterfaceKey(String mainInterfaceKey) {
		this.mainInterfaceKey = mainInterfaceKey;
	}
	@Column(name = "ASSOCIATEDINTERFACEKEY")
	public String getAssociatedInterfaceKey() {
		return associatedInterfaceKey;
	}
	public void setAssociatedInterfaceKey(String associatedInterfaceKey) {
		this.associatedInterfaceKey = associatedInterfaceKey;
	}
	@Column(name = "NODETYPE")
	public String getNodeType() {
		return nodeType;
	}
	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}
	@Column(name = "ALLOWTRLINKONASSOCIATEDPORT")
	public boolean isAllowTr() {
		return allowTr;
	}
	public void setAllowTr(boolean allowTr) {
		this.allowTr = allowTr;
	}
	@Column(name = "DTYPE")
	public String getDtype() {
		return dtype;
	}

	public void setDtype(String dtype) {
		this.dtype = dtype;
	}
	
	
	
}
