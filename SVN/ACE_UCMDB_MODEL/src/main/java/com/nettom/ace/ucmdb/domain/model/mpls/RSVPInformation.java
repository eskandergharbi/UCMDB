package com.nettom.ace.ucmdb.domain.model.mpls;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;

public class RSVPInformation implements Serializable{
	private static final long serialVersionUID = 1L;
	private String sourceId;
	private String objectId;
	private String destinationId;
	private String trafficLoad;
	private UserDemandsTrafficTypes flowType;
	
	public RSVPInformation(String sourceId, String objectId, String destinationId, String trafficLoad, UserDemandsTrafficTypes flowType) {
		this.sourceId = sourceId;
		this.objectId = objectId;
		this.destinationId = destinationId;
		this.trafficLoad = trafficLoad;
		this.flowType = flowType;
	}

	public String getSourceId() {
		return sourceId;
	}

	public void setSourceId(String sourceId) {
		this.sourceId = sourceId;
	}

	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getDestinationId() {
		return destinationId;
	}

	public void setDestinationId(String destinationId) {
		this.destinationId = destinationId;
	}

	public String getTrafficLoad() {
		return trafficLoad;
	}

	public void setTrafficLoad(String trafficLoad) {
		this.trafficLoad = trafficLoad;
	}

	public UserDemandsTrafficTypes getFlowType() {
		return flowType;
	}

	public void setFlowType(UserDemandsTrafficTypes flowType) {
		this.flowType = flowType;
	}

	@Override
    public int hashCode() {
	    final int prime = 31;
	    int result = 1;
	    result = prime * result + ((destinationId == null) ? 0 : destinationId.hashCode());
	    result = prime * result + ((flowType == null) ? 0 : flowType.hashCode());
	    result = prime * result + ((sourceId == null) ? 0 : sourceId.hashCode());
	    return result;
    }

	@Override
    public boolean equals(Object obj) {
	    if(this == obj)
		    return true;
	    if(obj == null)
		    return false;
	    if(getClass() != obj.getClass())
		    return false;
	    RSVPInformation other = (RSVPInformation) obj;
	    if(destinationId == null)
	    {
		    if(other.destinationId != null)
			    return false;
	    }
	    else if(!destinationId.equals(other.destinationId))
		    return false;
	    if(flowType != other.flowType)
		    return false;
	    if(sourceId == null)
	    {
		    if(other.sourceId != null)
			    return false;
	    }
	    else if(!sourceId.equals(other.sourceId))
		    return false;
	    return true;
    }
	
	
}
