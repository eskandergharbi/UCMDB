package com.nettom.ace.ucmdb.domain.model.dto.btsDemands;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.network.routeutils.TrafficUtils;

public class BtsDemandsDto {
private String btsId;
private String trafficId;
private UserDemandsTrafficTypes trafficType;


private String rblt;
private Long reqNbPcmChan4thisNodeBSFAlloc;
private Float mbpsCapacity;
private String versionId;

public BtsDemandsDto() {
    // empty constructor
}
public BtsDemandsDto(String btsId, String trafficId, UserDemandsTrafficTypes trafficType, String rblt,
		Long reqNbPcmChan4thisNodeBSFAlloc, Float mbpsCapacity, String versionId) {
	super();
	this.btsId = btsId;
	this.trafficId = trafficId;
	this.trafficType = trafficType;
	this.rblt = rblt;
	this.reqNbPcmChan4thisNodeBSFAlloc = reqNbPcmChan4thisNodeBSFAlloc;
	this.mbpsCapacity = mbpsCapacity;
	this.versionId = versionId;
}

public String getBtsId() {
	return btsId;
}
public void setBtsId(String btsId) {
	this.btsId = btsId;
}
public String getTrafficId() {
	return trafficId;
}
public void setTrafficId(String trafficId) {
	this.trafficId = trafficId;
}
public UserDemandsTrafficTypes getTrafficType() {
	return trafficType;
}
public void setTrafficType(UserDemandsTrafficTypes trafficType) {
	this.trafficType = trafficType;
}
public double getDemands() {
    return trafficType == UserDemandsTrafficTypes.BTS_TRAFFIC
            ? Math.round(reqNbPcmChan4thisNodeBSFAlloc / TrafficUtils.tsTrafficForE1)
            : mbpsCapacity;
}

public String getUnit() {
    return trafficType == UserDemandsTrafficTypes.BTS_TRAFFIC ? "E1" : "Mbps";
}


public String getRblt() {
	return rblt;
}
public void setRblt(String rblt) {
	this.rblt = rblt;
}
public Long getReqNbPcmChan4thisNodeBSFAlloc() {
	return reqNbPcmChan4thisNodeBSFAlloc;
}
public void setReqNbPcmChan4thisNodeBSFAlloc(Long reqNbPcmChan4thisNodeBSFAlloc) {
	this.reqNbPcmChan4thisNodeBSFAlloc = reqNbPcmChan4thisNodeBSFAlloc;
}
public Float getMbpsCapacity() {
	return mbpsCapacity;
}
public void setMbpsCapacity(Float mbpsCapacity) {
	this.mbpsCapacity = mbpsCapacity;
}
public String getVersionId() {
	return versionId;
}
public void setVersionId(String versionId) {
	this.versionId = versionId;
}

}
