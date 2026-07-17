package com.nettom.ace.ucmdb.domain.model.service.model;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.DemandType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;

/**
 * Planning bandwidth result object
 * 
 * @author habdine
 */
public class PBLinkResultObject implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String trLinkId;
	private String trLinkObjectId;
	private String trLinkMediumType;
	private String site1;
	private String site2;
	private String node1;
	private String node2;
	private String port1;
	private String port2;
	private float initialCapacity;
	private float remainingCapacity;
	private float realTime;
	private float bestEffort;
	private float priority;
	private float interactive;
	private float control;
	
	
	private Long initialE1Capacity;
	private Long remainingE1Capacity;
	
	private TransmissionTechnology transmissionTechnology;
	
	private Map<String, PossibleNodeType> traffics = new LinkedHashMap<String, PossibleNodeType>();
	private DemandType demandType = DemandType.PLANNED;
	
	private float totalCapacity;
	
	public PBLinkResultObject(String trLinkId, String trLinkObjectId, String trLinkMediumType, String site1, String site2, String node1, String node2, String port1, String port2,
	        float initialCapacity, float remainingCapacity, float totalCapacity) {
		super();
		this.trLinkId = trLinkId;
		this.trLinkObjectId = trLinkObjectId;
		this.trLinkMediumType = trLinkMediumType;
		this.site1 = site1;
		this.site2 = site2;
		this.node1 = node1;
		this.node2 = node2;
		this.port1 = port1;
		this.port2 = port2;
		this.initialCapacity = initialCapacity;
		this.remainingCapacity = remainingCapacity;
		this.totalCapacity = totalCapacity;
	}
	
	public PBLinkResultObject(String trLinkId, String trLinkObjectId, String site1, String site2) {
		super();
		this.trLinkId = trLinkId;
		this.trLinkObjectId = trLinkObjectId;
		this.site1 = site1;
		this.site2 = site2;
	}
	
	public String getTrLinkId() {
		return trLinkId;
	}
	
	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}
	
	public String getTrLinkObjectId() {
		return trLinkObjectId;
	}
	
	public void setTrLinkObjectId(String trLinkObjectId) {
		this.trLinkObjectId = trLinkObjectId;
	}
	
	public String getSite1() {
		return site1;
	}
	
	public void setSite1(String site1) {
		this.site1 = site1;
	}
	
	public String getSite2() {
		return site2;
	}
	
	public void setSite2(String site2) {
		this.site2 = site2;
	}
	
	public float getRemainingCapacity() {
		return remainingCapacity;
	}
	
	public void setRemainingCapacity(float remainingCapacity) {
		this.remainingCapacity = remainingCapacity;
	}
	
	public String toString() {
		return trLinkObjectId;
	}
	
	public float getInitialCapacity() {
		return initialCapacity;
	}
	
	public void setInitialCapacity(float initialCapacity) {
		this.initialCapacity = initialCapacity;
	}
	
	public Map<String, PossibleNodeType> getTraffics() {
	    return traffics;
    }
	
	public void setTraffics(Map<String, PossibleNodeType> traffics) {
	    this.traffics = traffics;
    }
	
	public Long getInitialE1Capacity() {
	    return initialE1Capacity;
    }
	
	public void setInitialE1Capacity(Long initialE1Capacity) {
	    this.initialE1Capacity = initialE1Capacity;
    }
	
	public Long getRemainingE1Capacity() {
	    return remainingE1Capacity;
    }
	
	public void setRemainingE1Capacity(Long remainingE1Capacity) {
	    this.remainingE1Capacity = remainingE1Capacity;
    }
	
	public TransmissionTechnology getTransmissionTechnology() {
	    return transmissionTechnology;
    }
	
	public void setTransmissionTechnology(TransmissionTechnology transmissionTechnology) {
	    this.transmissionTechnology = transmissionTechnology;
    }
	
	public String getTrLinkMediumType() {
		return trLinkMediumType;
	}
	
	public void setTrLinkMediumType(String trLinkMediumType) {
		this.trLinkMediumType = trLinkMediumType;
	}
	
	public String getNode1() {
		return node1;
	}
	
	public void setNode1(String node1) {
		this.node1 = node1;
	}
	
	public String getNode2() {
		return node2;
	}
	
	public void setNode2(String node2) {
		this.node2 = node2;
	}
	
	public String getPort1() {
		return port1;
	}
	
	public void setPort1(String port1) {
		this.port1 = port1;
	}
	
	public String getPort2() {
		return port2;
	}
	
	public void setPort2(String port2) {
		this.port2 = port2;
	}

	public DemandType getDemandType() {
	    return demandType;
    }

	public void setDemandType(DemandType demandType) {
	    this.demandType = demandType;
    }
	
	public float getTotalCapacity() {
		return totalCapacity;
	}

	public void setTotalCapacity(float totalCapacity) {
		this.totalCapacity = totalCapacity;
	}

	public float getRealTime() {
		return realTime;
	}

	public void setRealTime(float realTime) {
		this.realTime = realTime;
	}

	public float getBestEffort() {
		return bestEffort;
	}

	public void setBestEffort(float bestEffort) {
		this.bestEffort = bestEffort;
	}

	public float getPriority() {
		return priority;
	}

	public void setPriority(float priority) {
		this.priority = priority;
	}

	public float getInteractive() {
		return interactive;
	}

	public void setInteractive(float interactive) {
		this.interactive = interactive;
	}

	public float getControl() {
		return control;
	}

	public void setControl(float control) {
		this.control = control;
	}
	
	
}
