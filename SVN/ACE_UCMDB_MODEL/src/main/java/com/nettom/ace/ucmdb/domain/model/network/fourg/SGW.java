package com.nettom.ace.ucmdb.domain.model.network.fourg;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.network.BscOrRnc;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "SGW")
public class SGW extends BscOrRnc<SGW> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public final static String SGW = "sgw";
	private VCMapping ethVCMapping;

	private String elementNodeId;
	// Dimensioning
	private Integer maxNbThroughput;
	
	/** default constructor */
	public SGW() {
		setNeType(PossibleNodeType.SGW);
		setSelectedOnGis(false);
		setOnSiteNumber(0);// will be filled when adding new components to
							// site(filling the treemaps);
	}

	/** minimal constructor */
	public SGW(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "SGWID", nullable = false)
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

	@Column(name = "OperatorID")
	@XmlIDREF
	public String getOperator() {
		return this.operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "SGWTypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String sgwType) {
		this.instanceType = sgwType;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
	}

	@Column(name = "ETH_VC_Mapping")
	public VCMapping getEthVCMapping() {
		return ethVCMapping;
	}

	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.SGW;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.SGW;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Column(name = "maxNbThroughput")
	public Integer getMaxNbThroughput() {
		return maxNbThroughput;
	}

	public void setMaxNbThroughput(Integer maxNbThroughput) {
		this.maxNbThroughput = maxNbThroughput;
	}

 
	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public SGW getNptView() {
		return this;
	}

	// ************* Functions from Bean
	@Override
	public SGW copy() {
		SGW newInstance = new SGW();
		copyNodeProperties(newInstance);
		newInstance.setId(getId());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
		newInstance.setType(getType());
		newInstance.setSelectedOnGis(false);
		newInstance.setOnSiteNumber(getOnSiteNumber());
		newInstance.setEthVCMapping(getEthVCMapping());
		newInstance.setElementNodeId(getElementNodeId());

		return newInstance;
	}

	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setSubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	@Transient
	public String getMcc() {
		return "";
	}

	@Transient
	public String getMnc() {
		return "";
	}

	@Transient
	public String getOamIp() {
		return "";
	}

	@Transient
	@XmlTransient
	public String getSgwType() {
		return getType();
	}

	public void setSgwType(String sgwType) {
		setType(sgwType);
	}
}
