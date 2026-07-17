package com.nettom.ace.ucmdb.domain.model.dto.btsDemands;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;

public class BtsAggregatedDemandsDto {

    private String btsId;
    private Float e1Traffic = 0F;
    private Float mbpsCapacity = 0F;
    private String rblt;
    private String versionId;

    private UserDemandsTrafficTypes trafficType;

    public BtsAggregatedDemandsDto() {}

    public BtsAggregatedDemandsDto(
            String btsId,
            Float e1Traffic,
            Float mbpsCapacity,
            String rblt,
            String versionId
    ) {
        this.btsId = btsId;
        this.e1Traffic = e1Traffic != null ? e1Traffic : 0F;
        this.mbpsCapacity = mbpsCapacity != null ? mbpsCapacity : 0F;
        this.rblt = rblt;
        this.versionId = versionId;
    }

    public String getBtsId() {
        return btsId;
    }

    public void setBtsId(String btsId) {
        this.btsId = btsId;
    }

    public Float getE1Traffic() {
        return e1Traffic;
    }

    public void setE1Traffic(Float e1Traffic) {
        this.e1Traffic = e1Traffic != null ? e1Traffic : 0F;
    }

    public Float getMbpsCapacity() {
        return mbpsCapacity;
    }

    public void setMbpsCapacity(Float mbpsCapacity) {
        this.mbpsCapacity = mbpsCapacity != null ? mbpsCapacity : 0F;
    }

    public String getRblt() {
        return rblt;
    }

    public void setRblt(String rblt) {
        this.rblt = rblt;
    }

    public String getVersionId() {
        return versionId;
    }

    public void setVersionId(String versionId) {
        this.versionId = versionId;
    }

    public UserDemandsTrafficTypes getTrafficType() {
        return trafficType;
    }

    public void setTrafficType(UserDemandsTrafficTypes trafficType) {
        this.trafficType = trafficType;
    }
}
