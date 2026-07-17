package com.nettom.ace.ucmdb.domain.model.network.view;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "NETWORKVIEWELEMENT")
public class NetworkViewElement extends Followed {
	
	private static final long serialVersionUID = 1L;
	
	private PossibleNodeType elementType;
	private NetworkView networkView;
	private String nodeId;
	private String versionid;
	private Double x;
	private Double y;
	
	@Id
	@Column(name = "ElementID", nullable = false)
	public String getElementId() {
		return this.id;
	}
	
	public void setElementId(String id) {
		this.id = id;
	}
	
	@Column(name = "nodeId", nullable = false)
	public String getNodeId() {
		return this.nodeId;
	}
	
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	@Column(name = "elementType")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getElementType() {
		return elementType;
	}
	
	public void setElementType(PossibleNodeType nodeType) {
		this.elementType = nodeType;
	}
	
	@ManyToOne
	@JoinColumn(name = "NetworkViewID")
	public NetworkView getNetworkView() {
		return networkView;
	}
	
	public void setNetworkView(NetworkView networkView) {
		this.networkView = networkView;
	}
	
	@Column(name = "versionid")
	public String getVersionId() {
		return versionid;
	}
	
	public void setVersionId(String versionId) {
		this.versionid = versionId;
	}
	
	@Column(name = "x")
	public Double getX() {
		return x;
	}
	
	public void setX(Double x) {
		this.x = x;
	}
	
	@Column(name = "y")
	public Double getY() {
		return y;
	}
	
	public void setY(Double y) {
		this.y = y;
	}
	
	
}


