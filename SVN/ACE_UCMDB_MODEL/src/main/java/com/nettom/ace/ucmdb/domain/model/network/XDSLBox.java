package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dimension.DimPwNode;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "XDSL_BOX")
public class XDSLBox extends Node<XDSLBox> implements DimPwNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unused")
	private boolean enablePW = true;

	/** default constructor */
	public XDSLBox() {
		setNeType(PossibleNodeType.XDSL_BOX);
	 
	}

	/** minimal constructor */
	public XDSLBox(String id) {
		this();
		this.id = id;
	}

//	public XDSLBox(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);		
//	}
//
//
//	/** full constructor */
	public XDSLBox(String id, String versionId, String xdslBoxType, String site, String name, String objectid) {
		this(id);
		this.versionId = versionId;
		this.instanceType = xdslBoxType;
		this.site = site;
		this.name = name;
		this.objectId = objectid;
	}

	// Property accessors
	@Id
	@Column(name = "id", unique = true, nullable = false, length = 100)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@JoinColumn(name = "VERSIONID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "XDSLBOX_TYPE_ID")
	@XmlIDREF
	public String getType() {
		return this.instanceType;
	}

	public void setType(String ontType) {
		this.instanceType = ontType;
	}

	@Column(name = "SITEID")
	@XmlIDREF
	public String getSite() {

		return this.site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "name")
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "objectid")
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "enablePW")
	public Boolean getEnablePW() {
		return true;
	}

	public void setEnablePW(boolean enablePW) {
		this.enablePW = enablePW;
	}

	@Override
	@Transient
	@XmlTransient
	public String getRouteL1LinkIDsSeparatedwithColon() {
		return "";
	}

	@Override
	public void setRouteL1LinkIDsSeparatedwithColon(String routeL1LinkIDsSeparatedwithColon) {
	}

	@Override
	public Boolean hasBloackBoxModel() {
		return false;
	}
 
	@Override
	@Transient
	@XmlTransient
	public Boolean isPwNode() {
		return true;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return getType();
	}

	@Override
	@Transient
	public XDSLBox getNptView() {
		return this;
	}

	@Override
	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.XDSL_BOX;
	}
}
