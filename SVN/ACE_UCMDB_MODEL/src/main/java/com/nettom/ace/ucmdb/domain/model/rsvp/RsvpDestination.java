package com.nettom.ace.ucmdb.domain.model.rsvp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.network.TrafficDestination;

@Entity
@Table(name = "RSVPDESTINATION")
public class RsvpDestination extends TrafficDestination<RsvpDestination> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	private String router;
	
	// Constructors
	/** default constructor */
	public RsvpDestination() {
		setNeType(PossibleNodeType.RsvpTraffic);
	 
	}
	
	/** minimal constructor */
	public RsvpDestination(String id) {
		this();
		this.id = id;
	}
	
//	public RsvpDestination(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}
//	
//	public RsvpDestination(String versionId, String id, Site site) {
//		this(id, versionId);
//		setSite(site);
//	}


	
	// Property accessors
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
	
	@Column(name = "ParentNode")
	public TrafficNode getParentNode() {
		return parentNode;
	}
	
	public void setParentNode(TrafficNode parentNode) {
		this.parentNode = parentNode;
	}
	
	/*
	 * @Column(name = "RouterId", length = 100) public String getRouterId() { return routerId; } public void setRouterId(String routerId) { this.routerId = routerId; }
	 */
	
	
	@Column(name = "RouterId")
	@XmlIDREF
	public String getRouter() {
		return router;
	}
	
	public void setRouter(String router) {
		this.router = router;
	}
	//**************** Functions from Bean
	
	@Override
	public RsvpDestination copy() {
		

		RsvpDestination newInstance = new RsvpDestination(getId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());
		newInstance.setVersionId(getVersionId());
		// newInstance.setSite(getSite());
		newInstance.setParentNode(getParentNode());
		newInstance.setRouter(getRouter());
		
		return newInstance;
	}
	
 	@Transient
	@XmlTransient	
	public long getTypeID() {
		return 0;
	}
	

	@Override
	@Transient
	public String getCatalogType() {		
		return null;
	}
	

	@Override
	@Transient
	public RsvpDestination  getNptView() {		
		return this;
	}


	
}