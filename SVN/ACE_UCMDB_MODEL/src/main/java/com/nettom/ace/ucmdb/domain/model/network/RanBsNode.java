package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Base Station Node
 * 
 * @author habdine
 */
@Entity
public class RanBsNode extends BsNode<RanBsNode> implements  NodeCapacityProvider{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public final static String RAN_BS = "sran-bs";
	
	// Attributes
	private String softwareVersion;
	private String additionalInformation;
	private String technologySupported;
	private String elementNodeId;
		
	
	// Constructors
	/** default constructor */
	public RanBsNode() {
		setNeType(PossibleNodeType.RanBs);
		setOnSiteNumber(0);
		setSelectedOnGis(false);
	}
	
	/** minimal constructor */
	public RanBsNode(String id) {
		this();
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "RanBsID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "SiteID")
	@XmlIDREF
	public String getSite() {
		return this.site;
	}
	
 	public void setSite(String site) {
		this.site = site;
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
	
	@Column(name = "RanBsTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}
	
	public void setType(String ranBsType) {
		this.instanceType = ranBsType;
	}
	
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}
	
	 public void setObjectId(String objectId) {
		this.objectId = objectId;
	}		
	
	@Column(name = "softwareVersion")
	public String getSoftwareVersion() {
		return softwareVersion;
	}
	
	 public void setSoftwareVersion(String softwareVersion) {
		this.softwareVersion = softwareVersion;
	}
	
	@Column(name = "additionalInformation")
	public String getAdditionalInformation() {
		return additionalInformation;
	}
	 public void setAdditionalInformation(String additionalInformation) {
		this.additionalInformation = additionalInformation;
	}
	
	@Column(name = "technologySupported")
	public String getTechnologySupported() {
		return technologySupported;
	}
	
	 public void setTechnologySupported(String technologySupported) {
		this.technologySupported = technologySupported;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

 	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}
	
	@Column(name = "PROVISIONEDDATE")
	@Override
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}
	
	@Transient
	@Override
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.RanBs;
	}
	

	@Override
	@Transient
	public String getCatalogType() {		
		return getType();
	}

	@Override
	@Transient
	public RanBsNode getNptView() {		
		return this;
	}
	//********************* Functions from Bean
		
	private RanBsNode copyViewPart() {
		
		RanBsNode newInstance = new RanBsNode();
		newInstance.setId(getId());
		newInstance.setVersionId(getVersionId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());
 		newInstance.setElementNodeId(getElementNodeId());
		newInstance.setSoftwareVersion(getSoftwareVersion());
		newInstance.setAdditionalInformation(getAdditionalInformation());
		newInstance.setTechnologySupported(getTechnologySupported());
		if(getNetStatus() != null)
			newInstance.setNetStatus( getNetStatus());
		if(getSubNetStatus() != null)
			newInstance.setSubNetStatus( getSubNetStatus());
		if(getProvisionedDate() != null)
			newInstance.setProvisionedDate(getProvisionedDate());
		return newInstance;
	}
	
	public RanBsNode copy() {
		
		RanBsNode newRanBs = copyViewPart();
		newRanBs.setOnSiteNumber(getOnSiteNumber());
		if(getType() != null)
			newRanBs.setRanBsType( getType());
		if(getSite() != null)
			newRanBs.setSite( getSite());
		 
		return newRanBs;
	}
	
	 
 	public void setRanBsType(String ranBsType) {		
		setType(ranBsType);
	}
	
	@Transient
	@XmlTransient
	public String getRanBsType() {
		return getType();
	}
	
	
 	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}
	
	 public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}
	 
	public void setExternalCode(String externalCode) {
		super.setExternalCode(externalCode);
		
	}
 
 
	@Override
	@Transient	
    public Float getErlangMaxCapacity() {
	    // TODO Auto-generated method stub
	    return null;
    }

	@Override
	@Transient
    public Float getThPtULMaxCapacity() {
	    // TODO Auto-generated method stub
	    return null;
    }

	@Override
	@Transient
    public Float getThPtDLMaxCapacity() {
	    // TODO Auto-generated method stub
	    return null;
    }
	
	 public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}
 
 	@Transient
	public String getOamIp() {
		return "";
	}
	
}