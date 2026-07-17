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
@Table(name = "MME")
public class MME extends BscOrRnc<MME> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private VCMapping ethVCMapping;
	private String elementNodeId;
	// Constructors

	public final static String MME = "mme";
 
	/** default constructor */
	public MME() {
		setNeType(PossibleNodeType.MME);
		setSelectedOnGis(false);
		setOnSiteNumber(0);// will be filled when adding new components to
							// site(filling the treemaps);

	}

	/** minimal constructor */
	public MME(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "MMEID", nullable = false)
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

	@Column(name = "MMETypeID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String mmeType) {
		this.instanceType = mmeType;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.MME;
	}

	@Column(name = "ETH_VC_Mapping")
	public VCMapping getEthVCMapping() {
		return ethVCMapping;
	}

	public void setEthVCMapping(VCMapping ethVCMapping) {
		this.ethVCMapping = ethVCMapping;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.MME;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}
	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public MME getNptView() {
		return this;
	}

	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}

	public void setSubNetStatus(String subNetStatus) {
		super.setSubNetStatus(subNetStatus);
	}

	public void setProvisionedDate(LocalDateTime provisionedDate) {
		super.setProvisionedDate(provisionedDate);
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
	public String getMmeType() {
		return getType();
	}

	public void setMmeType(String mmeType) {
		setType(mmeType);
	}

}
