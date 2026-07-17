package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute.LambdaMode;

@Entity
@Table(name = "UCMDB_LAMBDA_VW")
public class InvLambdaRoute extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1653503110180787959L;
	private String versionId;
	private String name;
	private Float frequency;
	private String startNodeName;
	private String endNodeName;
	private LambdaMode lambdaMode;
	private Float congestionThreshold;

	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}

	@Override
	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@PropertyUI(displayName = "Name", order = 0)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@PropertyUI(displayName = "Frequency", order = 1)
	@Column(name = "FREQUENCY")
	public Float getFrequency() {
		return frequency;
	}

	public void setFrequency(Float frequency) {
		this.frequency = frequency;
	}

	@PropertyUI(displayName = "Start Node", order = 2)
	@Column(name = "START_NODE_NAME")
	public String getStartNodeName() {
		return startNodeName;
	}

	public void setStartNodeName(String startNodeName) {
		this.startNodeName = startNodeName;
	}

	@PropertyUI(displayName = "End Node", order = 3)
	@Column(name = "END_NODE_NAME")
	public String getEndNodeName() {
		return endNodeName;
	}

	public void setEndNodeName(String endNodeName) {
		this.endNodeName = endNodeName;
	}
	
	@PropertyUI(displayName = "Lambda Mode", order = 4)
	@Column(name = "LAMBDAMODE")
	@Enumerated(EnumType.STRING)
	public LambdaMode getLambdaMode() {
		return lambdaMode;
	}

	public void setLambdaMode(LambdaMode lambdaMode) {
		this.lambdaMode = lambdaMode;
	}

	@PropertyUI(displayName = "Congestion Threshold", order = 5)
	@Column(name = "CONGESTIONTHRESHOLD")
	public Float getCongestionThreshold() {
		return congestionThreshold;
	}

	public void setCongestionThreshold(Float congestionThreshold) {
		this.congestionThreshold = congestionThreshold;
	}
	

}
