package com.nettom.ace.ucmdb.domain.model.view.network.gsm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_LOCAL_INTERFACE_VW")
public class UcmdbInvNodeInterface extends InvNepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1248292739916080315L;
	
	private String versionId;
	private String nodeName;
	private String nodeId;
	
	
	@Id
	@Column(name = "NODEINTERFACEID", nullable = false)
	@Override
	public String getId() {
		return super.getId();
	}

	
	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	@Column(name = "PORT_CAPTION")
	public String getNodeName() {
		return nodeName;
	}
	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	@Column(name = "NODE_ID")
	public String getNodeId() {
		return nodeId;
	}


	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	
}
