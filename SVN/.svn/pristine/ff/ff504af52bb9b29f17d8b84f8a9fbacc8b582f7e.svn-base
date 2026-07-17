package com.nettom.ace.ucmdb.domain.model.network;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCapacityPlanningInfo;

public class CapacityPlanningInfo implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private Long maxE1Vc12CrossConnection;
	private Long maxVc3CrossConnection;
	private Long maxVc4CrossConnection;
	private Float maxMbpsSwitching;
	
	public CapacityPlanningInfo() {
		
	}
	
	public CapacityPlanningInfo(Long maxE1Vc12CrossConnection, Long maxVc3CrossConnection, Long maxVc4CrossConnection, Float maxMbpsSwitching) {
		super();
		this.maxE1Vc12CrossConnection = maxE1Vc12CrossConnection;
		this.maxVc3CrossConnection = maxVc3CrossConnection;
		this.maxVc4CrossConnection = maxVc4CrossConnection;
		this.maxMbpsSwitching = maxMbpsSwitching;
	}
	
	public CapacityPlanningInfo(String maxE1Vc12CrossConnection, String maxVc3CrossConnection, String maxVc4CrossConnection, String maxMbpsSwitching) {
		super();
		if(maxE1Vc12CrossConnection == null || maxE1Vc12CrossConnection.isEmpty())
			this.maxE1Vc12CrossConnection = 0l;
		else
			this.maxE1Vc12CrossConnection = Long.valueOf(maxE1Vc12CrossConnection);
		if(maxVc3CrossConnection == null || maxVc3CrossConnection.isEmpty())
			this.maxVc3CrossConnection = 0l;
		else
			this.maxVc3CrossConnection = Long.valueOf(maxVc3CrossConnection);
		if(maxVc4CrossConnection == null || maxVc4CrossConnection.isEmpty())
			this.maxVc4CrossConnection = 0l;
		else
			this.maxVc4CrossConnection = Long.valueOf(maxVc4CrossConnection);
		if(maxMbpsSwitching == null || maxMbpsSwitching.isEmpty())
			this.maxMbpsSwitching = 0f;
		else
			this.maxMbpsSwitching = Float.valueOf(maxMbpsSwitching);
	}
	
	public Long getMaxE1Vc12CrossConnection() {
		return maxE1Vc12CrossConnection;
	}
	
	public void setMaxE1Vc12CrossConnection(Long maxE1Vc12CrossConnection) {
		this.maxE1Vc12CrossConnection = maxE1Vc12CrossConnection;
	}
	
	public Long getMaxVc3CrossConnection() {
		return maxVc3CrossConnection;
	}
	
	public void setMaxVc3CrossConnection(Long maxVc3CrossConnection) {
		this.maxVc3CrossConnection = maxVc3CrossConnection;
	}
	
	public Long getMaxVc4CrossConnection() {
		return maxVc4CrossConnection;
	}
	
	public void setMaxVc4CrossConnection(Long maxVc4CrossConnection) {
		this.maxVc4CrossConnection = maxVc4CrossConnection;
	}
	
	public Float getMaxMbpsSwitching() {
		return maxMbpsSwitching;
	}
	
	public void setMaxMbpsSwitching(Float maxMbpsSwitching) {
		this.maxMbpsSwitching = maxMbpsSwitching;
	}
	
	public InvCapacityPlanningInfo toInvCapacityPlanningInfo() {
		InvCapacityPlanningInfo invCapacityPlanningInfo = new InvCapacityPlanningInfo();
		
		invCapacityPlanningInfo.setMaxe1Vc12CrossConnection(getMaxE1Vc12CrossConnection());
		invCapacityPlanningInfo.setMaxMbpsSwitching(getMaxMbpsSwitching().longValue());
		invCapacityPlanningInfo.setMaxVc3CrossConnection(getMaxVc3CrossConnection());
//		info.setMaxVc4CrossConnection(getMaxVc4CrossConnection());
		
		return invCapacityPlanningInfo;
	}
}
