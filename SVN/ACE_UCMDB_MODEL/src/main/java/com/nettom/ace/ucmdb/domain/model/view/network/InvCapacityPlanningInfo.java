package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "CAPACITY_PLANNING_INFO_VW")
public class InvCapacityPlanningInfo extends InvNepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7778909843251029268L;
	private String versionId;
	private String netStatusName;
	private Long maxe1Vc12CrossConnection;
	private Long maxVc3CrossConnection;
	private Long maxMbpsSwitching;
	
	@Id
	@PropertyUI(displayName = "Object Id",order = 0)
	@Column(name = "OBJECTID")
 	 @Override
 	public String getId() {
 		return super.getId();
 	}
	
	@PropertyUI(displayName = "Max E1/VC12 Cross Connection",order = 2)
	public Long getMaxe1Vc12CrossConnection() {  
		return maxe1Vc12CrossConnection;
	}

	@PropertyUI(displayName = "Max VC3 Cross Connection",order = 3)
	public Long getMaxVc3CrossConnection() {
		return maxVc3CrossConnection;
	}

	@PropertyUI(displayName = "Max Mbps Switching",order = 4)
	public Long getMaxMbpsSwitching() {
		return maxMbpsSwitching;
	}


	public void setMaxMbpsSwitching(Long maxMbpsSwitching) {
		this.maxMbpsSwitching = maxMbpsSwitching;
	}


	public void setMaxVc3CrossConnection(Long maxVc3CrossConnection) {
		this.maxVc3CrossConnection = maxVc3CrossConnection;
	}


	public void setMaxe1Vc12CrossConnection(Long maxe1Vc12CrossConnection) {
		this.maxe1Vc12CrossConnection = maxe1Vc12CrossConnection;
	}


	@PropertyUI(displayName = "Status Name",order = 12)
	@Column(name = "NET_STATUS")
	public String getNetStatusName() {
		return netStatusName;
	}


	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}


	public String getVersionId() {
		return versionId;
	}


	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}



}
