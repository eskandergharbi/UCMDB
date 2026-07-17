package com.nettom.ace.ucmdb.domain.model.logicalCircuit;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "TUNNEL_TRAFFIC")
public class TunnelTraffic extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String tunnelId;
	private String nodeId;
	private PossibleNodeType nodeType;
	private String versionId;
	
	public TunnelTraffic() {
	}
	
	public TunnelTraffic(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name = "TUNNELTRAFFICID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "TUNNELID")
	public String getTunnelId() {
		return tunnelId;
	}
	
	public void setTunnelId(String tunnelId) {
		this.tunnelId = tunnelId;
	}
	
	@Column(name = "NODEID")
	public String getNodeId() {
		return nodeId;
	}
	
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	@Column(name = "NODETYPE")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}
	
	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
	
	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
}

