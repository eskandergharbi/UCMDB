package com.nettom.ace.ucmdb.domain.model.dwdm.lambda;

import java.io.Serializable;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility.LambdaDirection;

public class GisLambdaHop implements Serializable {

	private static final long serialVersionUID = 1L;


	private String id;
	private String LambdaName;
	private Long indexOnABSites;
	private String trlinkId;
	private String lambdaRouteId;
	private String operationalStatus;
	private String info;
	private Float lambdaFrequency;

	private String node1Id;
	private String node2Id;
	private LambdaDirection direction = LambdaDirection.Main;
	
	private LambdaPoint startPoint;
	private LambdaPoint endPoint;

	private boolean isUseLess;
	private boolean isLambdaUse;
	
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getLambdaName() {
		return LambdaName;
	}
	
	public void setLambdaName(String lambdaName) {
		LambdaName = lambdaName;
	}
	
	public String getTrlinkId() {
		return trlinkId;
	}
	
	public void setTrlinkId(String trlinkId) {
		this.trlinkId = trlinkId;
	}
	
	public GisLambdaHop copy() {
		
		GisLambdaHop entry = new GisLambdaHop();
		entry.setId(id);
		entry.setLambdaName(LambdaName);
		entry.setTrlinkId(trlinkId);
		if(trlinkId != null)
			entry.setIndexOnABSites(indexOnABSites);
		entry.setOperationalStatus(operationalStatus);
		entry.setLambdaFrequency(lambdaFrequency);
		entry.setInfo(info);
		entry.setLambdaRouteId(lambdaRouteId);
		entry.setDirection(direction);
		return entry;
	}
	
	public Long getIndexOnABSites() {
		return indexOnABSites;
	}
	
	public void setIndexOnABSites(Long indexOnABSites) {
		this.indexOnABSites = indexOnABSites;
	}
	
	public String getOperationalStatus() {
		return operationalStatus;
	}
	
	public void setOperationalStatus(String operationalStatus) {
		this.operationalStatus = operationalStatus;
	}
	
	public String getInfo() {
		return info;
	}
	
	public void setInfo(String info) {
		this.info = info;
	}
	
	public String getLambdaRouteId() {
		return lambdaRouteId;
	}
	
	public void setLambdaRouteId(String lambdaRouteId) {
		this.lambdaRouteId = lambdaRouteId;
	}
	
	public String getNode1Id() {
		return node1Id;
	}
	
	public void setNode1Id(String node1Id) {
		this.node1Id = node1Id;
	}
	
	public String getNode2Id() {
		return node2Id;
	}
	
	public void setNode2Id(String node2Id) {
		this.node2Id = node2Id;
	}
	
	public Float getLambdaFrequency() {
		return lambdaFrequency;
	}

	public void setLambdaFrequency(Float lambdaFrequency) {
		this.lambdaFrequency = lambdaFrequency;
	}
	
	public String toString() {
		return this.LambdaName;
	}

	public LambdaDirection getDirection() {
		return direction;
	}

	public void setDirection(LambdaDirection direction) {
		this.direction = direction;
	}


	public boolean isUseLess() {
		return isUseLess;
	}

	public void setUseLess(boolean isUseLess) {
		this.isUseLess = isUseLess;
	}

	public boolean isLambdaUse() {
		return isLambdaUse;
	}

	public void setLambdaUse(boolean isLambdaUse) {
		this.isLambdaUse = isLambdaUse;
	}

	public LambdaPoint getStartPoint() {
		return startPoint;
	}

	public void setStartPoint(LambdaPoint startPoint) {
		this.startPoint = startPoint;
	}

	public LambdaPoint getEndPoint() {
		return endPoint;
	}

	public void setEndPoint(LambdaPoint endPoint) {
		this.endPoint = endPoint;
	}

	public GisLambdaHop(String routeId, String routeName, String routeLambda, Float routeFrequency, String hopId,
			LambdaDirection direction, String node1Id, String node2Id, Double site1Lat, Double site1Lng,
			Double site2Lat, Double site2Lng) {
		this.lambdaRouteId = routeId;
		this.LambdaName = routeLambda != null ? routeLambda : routeName;
		this.lambdaFrequency = routeFrequency;
		this.id = hopId;
		this.direction = direction != null ? direction : LambdaDirection.Main;
		this.node1Id = node1Id;
		this.node2Id = node2Id;

		if (site1Lat != null && site1Lng != null) {
			this.startPoint = new LambdaPoint(site1Lng, site1Lat);
		}
		if (site2Lat != null && site2Lng != null) {
			this.endPoint = new LambdaPoint(site2Lng, site2Lat);
		}

		boolean hasCoordinates = (site1Lat != null && site1Lng != null) || (site2Lat != null && site2Lng != null);
		this.isLambdaUse = hasCoordinates;
		this.isUseLess = !hasCoordinates;
	}

	public GisLambdaHop() {
	}

}
