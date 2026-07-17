package com.nettom.ace.ucmdb.domain.model.network.gsm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.BscTrafficType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.network.BscOrRncPiece;

@Entity
@Table(name = "BSCPIECE")
public class BscPiece extends BscOrRncPiece<BscPiece> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String mfsPiece;
	private Long aterPsGbReqNbPcmChanBSFAlloc;
	private String bsc;
	private BscTrafficType trafficType;
	private String protectedPieceId;

//	private final TransientBscPiece transientBscPiece = new TransientBscPiece();
	// Constructors

	/** default constructor */
	public BscPiece() {
		setNeType(PossibleNodeType.BSC);
		setOnSiteNumber(0);
		setSelectedOnGis(false);
	}

	/** minimal constructor */
	public BscPiece(String id) {
		this();
		this.id = id;
	}

	// Property accessors
	@Id
	@Column(name = "BscPieceID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "MfsPieceID")
	@XmlIDREF
	public String getMfsPiece() {
		return this.mfsPiece;
	}

	public void setMfsPiece(String mfs) {
		this.setParentTelecomComponent(mfs);
		this.mfsPiece = mfs;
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

	@Column(name = "AterPsGbReqNbPcmChanBSFAlloc")
	public Long getAterPsGbReqNbPcmChanBSFAlloc() {
		return aterPsGbReqNbPcmChanBSFAlloc;
	}

	public void setAterPsGbReqNbPcmChanBSFAlloc(Long aterPsGbReqNbPcmChanBSFAlloc) {
		this.aterPsGbReqNbPcmChanBSFAlloc = aterPsGbReqNbPcmChanBSFAlloc;
	}

	@Column(name = "BscID")
	@XmlIDREF
	public String getBsc() {
		return bsc;
	}

	public void setBsc(String bsc) {
		this.bsc = bsc;
	}

	@Column(name = "TrafficType")
	public BscTrafficType getTrafficType() {
		return trafficType;
	}

	public void setTrafficType(BscTrafficType trafficType) {
		this.trafficType = trafficType;
	}

	@Column(name = "ProtectedPieceId")
	public String getProtectedPieceId() {
		return protectedPieceId;
	}

	public void setProtectedPieceId(String protectedPieceId) {
		this.protectedPieceId = protectedPieceId;
	}

	@Transient
	public String getSite() {
		if (getBsc() != null)
			return getBsc();
		return null;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.BSC;
	}

	@Transient
	public String getCatalogType() {
		return "";
	}
	
	@Override
	@Transient
	public BscPiece getNptView() {
		return this;
	}

	// ************ Functions from Bean

	@Override
	public BscPiece copy() {

		BscPiece newInstance = new BscPiece(getId());
		newInstance.setVersionId(getVersionId());
//		if (getMfsPiece() != null)
//			newInstance.setMfsPiece(new MfsPiece(getMfsPiece().getId()));
		newInstance.setBsc(getBsc());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());
		newInstance.setRoute(getRoute());
		newInstance.setTrafficType(getTrafficType());
		newInstance.setAterPsGbReqNbPcmChanBSFAlloc(getAterPsGbReqNbPcmChanBSFAlloc());
		newInstance.setProtectedPieceId(getProtectedPieceId());
		newInstance.setSite(getSite());
		newInstance.setParentTelecomComponent(getParentTelecomComponent());
		newInstance.setOnSiteNumber(getOnSiteNumber());
//		newInstance.setPcuCardTreeMap(getPcuCardTreeMap());
		newInstance.setRouteL1LinkIDsSeparatedwithColon(getRouteL1LinkIDsSeparatedwithColon());

		return newInstance;
	}

//	@Transient
//	public String getOperator() {
//		Bsc bsc = getBsc();
//		if (bsc != null)
//			return bsc.getOperator();
//		return null;
//	}

	@Transient
	@XmlTransient
	public String getRouteL1LinkIDsSeparatedwithColon() {
		return getRoute();
	}

	public void setRouteL1LinkIDsSeparatedwithColon(String routeL1LinkIDsSeparatedwithColon) {
		setRoute(routeL1LinkIDsSeparatedwithColon);
	}

//	public void addTrauBoard(TrauBoard trauBoard) {
//		transientBscPiece.addTrauBoard(trauBoard);
//	}
//
//	public void removeTrauBoard(TrauBoard trauBoard) {
//		transientBscPiece.removeTrauBoard(trauBoard);
//	}
//
//	@Transient
//	public List<TrauBoard> getTrauBoard() {
//		return transientBscPiece.getTrauBoard();
//	}
//
//	@Transient
//	@XmlTransient
//	public TreeMap<String, PcuCard> getPcuCardTreeMap() {
//		return transientBscPiece.getPcuCardTreeMap();
//	}
//
//	public void setPcuCardTreeMap(TreeMap<String, PcuCard> pcuCardTreeMap) {
//		transientBscPiece.setPcuCardTreeMap(pcuCardTreeMap);
//	}
}