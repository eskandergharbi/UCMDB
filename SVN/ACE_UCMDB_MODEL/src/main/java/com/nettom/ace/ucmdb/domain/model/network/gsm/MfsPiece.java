package com.nettom.ace.ucmdb.domain.model.network.gsm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dimension.DimTrafficNode;
import com.nettom.ace.ucmdb.domain.model.network.Sgsn;
import com.nettom.ace.ucmdb.domain.model.network.TrafficSourceNode;


@Entity
@Table(name = "MfsPiece")
public class MfsPiece extends TrafficSourceNode<MfsPiece> implements DimTrafficNode {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long gbReqNbPcmChanBeforeSFAlloc;
	private String protectedPieceId;
	private String mfs;
	private String sgsn;
	
	// Constructors
	/** default constructor */
	public MfsPiece() {
//		setNeType(PossibleNodeType.MFS);
//		setOnSiteNumber(0);
//		setSelectedOnGis(false);
	}
	
	/** minimal constructor */
	public MfsPiece(String id) {
		this();
		this.id = id;
	}
	
//	public MfsPiece(String versionId, String id) {
//		this(id);
//		this.versionId = versionId;
//	}

	
	
	// Property accessors
	@Id
	@Column(name = "MfsPieceID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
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
	
	@Column(name = "Route", length = 4000)
	public String getRoute() {
		return route;
	}
	
	public void setRoute(String route) {
		this.route = route;
	}
	
	@Column(name = "GbReqNbPcmChanBeforeSFAlloc")
	public Long getGbReqNbPcmChanBeforeSFAlloc() {
		return gbReqNbPcmChanBeforeSFAlloc;
	}
	
	public void setGbReqNbPcmChanBeforeSFAlloc(Long gbReqNbPcmChanBeforeSFAlloc) {
		this.gbReqNbPcmChanBeforeSFAlloc = gbReqNbPcmChanBeforeSFAlloc;
	}
	
	
	@Column(name = "MfsID")
	public String getMfs() {
		return mfs;
	}
	
	public void setMfs(String mfs) {
		this.mfs = mfs;
	}
	
	@Column(name = "SgsnID")
	public String getSgsn() {
		return sgsn;
	}
	
	public void setSgsn(String sgsn) {
		this.sgsn = sgsn;
	}
	
	@Column(name = "ProtectedPieceId")
	public String getProtectedPieceId() {
		return protectedPieceId;
	}
	
	public void setProtectedPieceId(String protectedPieceId) {
		this.protectedPieceId = protectedPieceId;
	}
	

	//**************** Functions from Bean
	
//	public MfsPiece copy() {
//		MfsPiece newInstance = new MfsPiece(getId());
//		newInstance.setVersionId(getVersionId());
//		newInstance.setName(getName());
//		newInstance.setExternalCode(getExternalCode());
//		if(getObjectId() != null)
//			newInstance.setObjectId(getObjectId());
//		if(getMfs() != null)
//			newInstance.setMfs(new Mfs(getMfs().getId()));
//		newInstance.setRoute(getRoute());
//		if(getSgsn() != null)
//			newInstance.setSgsn(new Sgsn(getSgsn().getId()));
//		newInstance.setProtectedPieceId(getProtectedPieceId());
//		newInstance.setGbReqNbPcmChanBeforeSFAlloc(getGbReqNbPcmChanBeforeSFAlloc());
//		newInstance.setParentTelecomComponent(getParentTelecomComponent());
//		newInstance.setOnSiteNumber(getOnSiteNumber());
//		newInstance.setRouteL1LinkIDsSeparatedwithColon(getRouteL1LinkIDsSeparatedwithColon());
//		newInstance.setSite(getSite());
//		return newInstance;
//	}
//	
	@Override
	@Transient
	@XmlTransient
	public String getRouteL1LinkIDsSeparatedwithColon() {
		return getRoute();
	}
	
	@Override
	public void setRouteL1LinkIDsSeparatedwithColon(String routeL1LinkIDsSeparatedwithColon) {
		setRoute(routeL1LinkIDsSeparatedwithColon);
	}
	
	@Override
	@Transient
	public MfsPiece  getNptView() {		
		return this;
	}

	@Override
	@Transient
	public String getCatalogType() {
		return null;
	}

}
