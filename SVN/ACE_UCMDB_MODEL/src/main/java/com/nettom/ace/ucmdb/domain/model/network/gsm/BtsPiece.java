package com.nettom.ace.ucmdb.domain.model.network.gsm;

import java.util.ArrayList;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.network.IpRoute;
import com.sun.xml.txw2.annotation.XmlElement;

@Entity
@Table(name = "BTSPIECE")
public class BtsPiece extends BtsOrNodeBPiece<BtsPiece> implements IpRoute {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private String bscPortId;
	private Long reqNbPcmChan4thisNodeBSFAlloc;
	private String bts;
	private String protectedPieceId;
	private UserDemandsTrafficTypes trafficType = UserDemandsTrafficTypes.BTS_TRAFFIC;
	private Float mbpsCapacity;
	private Float actualDemandsMbps;
	private String startNodeIP;
	private String endNodeIP;
	private Integer vlan;
	// Constructors
	
	/** default constructor */
	public BtsPiece() {
		setNeType(PossibleNodeType.BTS);
		setOnSiteNumber(0);
		setSelectedOnGis(false);
	}
	
	/** minimal constructor */
	public BtsPiece(String id) {
		this();
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "BtsPieceID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "BscPieceID")
	@XmlIDREF
	public String getBscPiece() {
		return this.bscOrRncPiece;
	}
	
	public void setBscPiece(String bsc) {
		this.setParentTelecomComponent(bsc);
		this.bscOrRncPiece = bsc;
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
	
	@Column(name = "BscPortID", length = 100)
	public String getBscPortId() {
		return bscPortId;
	}
	
	public void setBscPortId(String bscPortId) {
		this.bscPortId = bscPortId;
	}
	
	@Column(name = "Route")
	@Lob
	@XmlElement
	public String getRoute() {
		return route;
	}
	
	public void setRoute(String route) {
		this.route = route;
	}
	
	@Column(name = "ReqNbPcmChan4thisNodeBSFAlloc")
	public Long getReqNbPcmChan4thisNodeBSFAlloc() {
		return reqNbPcmChan4thisNodeBSFAlloc;
	}
	
	public void setReqNbPcmChan4thisNodeBSFAlloc(Long reqNbPcmChan4thisNodeBSFAlloc) {
		this.reqNbPcmChan4thisNodeBSFAlloc = reqNbPcmChan4thisNodeBSFAlloc;
	}
	
	@Column(name = "BtsID")
	@XmlIDREF
	public String getBts() {
		return bts;
	}
	
	public void setBts(String bts) {
		this.bts = bts;
	}
	
	@Column(name = "ProtectedPieceId")
	public String getProtectedPieceId() {
		return protectedPieceId;
	}
	
	public void setProtectedPieceId(String protectedPieceId) {
		this.protectedPieceId = protectedPieceId;
	}
	
//	public boolean hasDropInsertCapabilty() {
//		boolean dic = false;
//		
//		if(getBts() != null)
//			if(getBts().getType() != null)
//				if(getBts().getType().getDropInsertCapability() != null)
//					dic = getBts().getType().getDropInsertCapability();
//		
//		return dic;
//	}
//	
//	@Transient
//	public boolean isLocked() {
//		if(getBts() != null)
//			if(getBts().getLockChain4thisLeafBtsNB() != null)
//				return getBts().getLockChain4thisLeafBtsNB();
//		
//		return false;
//	}
//	
//	@Transient
//	public Site getSite() {
//		
//		if(getBts() != null)
//			return getBts().getSite();
//		
//		return null;
//	}
//	
//	@Transient
//	public TransmissionArchitecture getTransmissionArchitectureMode() {
//		TransmissionArchitecture trMode = TransmissionArchitecture.ALL_OVER_MPLS;
//		if(getBts() != null)
//			if(getBts().getTransmissionArchitectureMode() != null)
//				trMode = getBts().getTransmissionArchitectureMode();
//		return trMode;
//	}
	
	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.BTS;
	}

	
	@Column(name = "traffictype")
	public UserDemandsTrafficTypes getTrafficType() {
		return trafficType != null ? trafficType : UserDemandsTrafficTypes.BTS_TRAFFIC;
	}
	
	public void setTrafficType(UserDemandsTrafficTypes trafficType) {
		this.trafficType = trafficType;
	}
	
	@Column(name = "demandsmbps")
	public Float getMbpsCapacity() {
    	return mbpsCapacity;
    }

	public void setMbpsCapacity(Float mbpsCapacity) {
    	this.mbpsCapacity = mbpsCapacity;
    }
	
	@Transient
	public boolean isTdm() {
		return getTrafficType() != UserDemandsTrafficTypes.REALTIME;
	}
	
	@Transient
	public boolean isEthernet() {
		return getTrafficType() == UserDemandsTrafficTypes.REALTIME;
	}
	
	@Column(name = "startnodeip")
	public String getStartNodeIP() {
		return startNodeIP;
	}
	
	public void setStartNodeIP(String startNodeIP) {
		this.startNodeIP = startNodeIP;
	}
	
	@Column(name = "endnodeip")
	public String getEndNodeIP() {
		return endNodeIP;
	}
	
	public void setEndNodeIP(String endNodeIP) {
		this.endNodeIP = endNodeIP;
	}
	
	@Column(name = "ActualDemandsMbps")
	public Float getActualDemandsMbps() {
	    return actualDemandsMbps;
    }

	public void setActualDemandsMbps(Float actualDemandsMbps) {
	    this.actualDemandsMbps = actualDemandsMbps;
    }

	@Column(name = "Vlan")
	public Integer getVlan() {
	    return vlan;
    }

	public void setVlan(Integer vlan) {
	    this.vlan = vlan;
    }
	
	@Override
	@Transient
	public String getCatalogType() {		
		return null;
	}

	@Override
	@Transient
	public BtsPiece getNptView() {		
		return this;
	}

	@Override
	public BtsPiece copy() {
		BtsPiece newInstance = new BtsPiece(getId());
		newInstance.setVersionId(getVersionId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setBts(getBts());
//		if(getBscPiece() != null)
//		{
//			newInstance.setBscPiece(new BscPiece(getBscPiece().getId()));
//			newInstance.getBscPiece().setName(getBscPiece().getName());
//		}
		if(getBscPortId() != null)
			newInstance.setBscPortId(getBscPortId());
		newInstance.setRoute(getRoute());
		newInstance.setObjectId(getObjectId());
		newInstance.setReqNbPcmChan4thisNodeBSFAlloc(getReqNbPcmChan4thisNodeBSFAlloc());
		newInstance.setProtectedPieceId(getProtectedPieceId());
		newInstance.setTrafficType(getTrafficType());
		newInstance.setMbpsCapacity(getMbpsCapacity());
		newInstance.setActualDemandsMbps(getActualDemandsMbps());
		newInstance.setVlan(getVlan());
		newInstance.setStartNodeIP(getStartNodeIP());
		newInstance.setEndNodeIP(getEndNodeIP());
		
		newInstance.setParentTelecomComponent(getParentTelecomComponent());
		ArrayList<String> groups = this.getGroupLabels();
		newInstance.setGroupLabels(groups);
		newInstance.setSite(getSite());
		newInstance.setOnSiteNumber(getOnSiteNumber());
		newInstance.setRouteL1LinkIDsSeparatedwithColon(getRouteL1LinkIDsSeparatedwithColon());
		
		return newInstance;
	}
	
	@Transient
	@XmlTransient
	public String getRouteL1LinkIDsSeparatedwithColon() {
		return getRoute();
	}
	
	public void setRouteL1LinkIDsSeparatedwithColon(String routeL1LinkIDsSeparatedwithColon) {
		setRoute(routeL1LinkIDsSeparatedwithColon);
	}
	
	@Transient
	public float getCapacity() {
		float result = 0f;
		
		if(getTrafficType() == null || getTrafficType() == UserDemandsTrafficTypes.BTS_TRAFFIC)
			if(getReqNbPcmChan4thisNodeBSFAlloc() != null)
				return getReqNbPcmChan4thisNodeBSFAlloc();

		else if(getTrafficType() == UserDemandsTrafficTypes.REALTIME)
			if(getMbpsCapacity() != null)
				return getMbpsCapacity();
		
		return result;
	}
	
//	@Transient
//	public String getOperator() {
//		Bts bts = getBts();
//		
//		if(bts != null)
//			return bts.getOperator();
//		
//		return null;
//	}
}