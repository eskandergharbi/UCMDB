package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "UCMDB_LAMBDASERVICE_VW")
public class InvLambdaService extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4578414925540212206L;

	private String versionId;
	private String name;
	private String lambda;
	private Float congestionThreshold;
	private String startNodeName;
	private String endNodeName;

	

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

	@PropertyUI(displayName = "Service Name", order = 0)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
 

	@PropertyUI(displayName = "Lambda", order = 2)
	@Column(name = "LAMBDA")
	public String getLambda() {
		return lambda;
	}

	public void setLambda(String lambda) {
		this.lambda = lambda;
	}

	@PropertyUI(displayName = "First NE", order = 3)
	@Column(name = "START_NODE_NAME")
	public String getStartNodeName() {
		return startNodeName;
	}

	public void setStartNodeName(String startNodeName) {
		this.startNodeName = startNodeName;
	}

	@PropertyUI(displayName = "Last NE", order = 4)
	@Column(name = "END_NODE_NAME")
	public String getEndNodeName() {
		return endNodeName;
	}

	public void setEndNodeName(String endNodeName) {
		this.endNodeName = endNodeName;
	}


	@PropertyUI(displayName = "Congestion Threshold", order = 7)
	@Column(name = "CONGESTIONTHRESHOLD")
	public Float getCongestionThreshold() {
		return congestionThreshold;
	}

	public void setCongestionThreshold(Float congestionThreshold) {
		this.congestionThreshold = congestionThreshold;
	}
}
