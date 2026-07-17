package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "CIRCUITTRAFFICDESTINATION")
public class CircuitTrafficDestination extends TrafficDestination<CircuitTrafficDestination>{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	private String nodeId;
	private PossibleNodeType nodeType;
	
	/** default constructor */
	public CircuitTrafficDestination() {
		setNeType(PossibleNodeType.CircuitTrafficDestination);
		setOnSiteNumber(0);
		setSelectedOnGis(false);
	}
	
	/** minimal constructor */
	public CircuitTrafficDestination(String id) {
		this();
		this.id = id;
	}
	
//	public CircuitTrafficDestination(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}
//	
//	public CircuitTrafficDestination(String versionId, String id, Site site) {
//		this(versionId, id);
//		setSite(site);		
//	}

	
	@Id
	@Column(name = "TrafficDestinationID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	@Column(name = "NodeId", length = 100)
	public String getNodeId() {
		return nodeId;
	}
	
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	@Column(name = "NodeType")
	public PossibleNodeType getNodeType() {
		return nodeType;
	}
	
	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
	
	//****************** Functions From Bean
	
	@Override
	public CircuitTrafficDestination copy() {

		CircuitTrafficDestination newInstance = new CircuitTrafficDestination(getId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());
		newInstance.setVersionId(getVersionId());
		newInstance.setNodeId(getNodeId());
		newInstance.setNodeType(getNodeType());
		newInstance.setOnSiteNumber(getOnSiteNumber());
		newInstance.setRouteL1LinkIDsSeparatedwithColon(getRouteL1LinkIDsSeparatedwithColon());
		newInstance.setSite(getSite());
		newInstance.setOnSiteNumber(getOnSiteNumber());
		return newInstance;
	}
	
	
	
	@Override
	public Boolean hasGenericModel() {
		return null;
	}
		
	
	@Override
	public Boolean hasBloackBoxModel() {
		return false;
	}
	
	@Override
	@Transient
	public String getCatalogType() {		
		return null;
	}

	@Override
	@Transient
	public CircuitTrafficDestination getNptView() {		
		return this;
	}


	
	
	
	
}
