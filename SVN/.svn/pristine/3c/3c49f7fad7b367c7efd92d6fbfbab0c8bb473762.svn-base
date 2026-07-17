package com.nettom.ace.ucmdb.domain.model.dwdm.lambda;

import java.util.LinkedList;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "LAMBDASERVICE")
public class LambdaService extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String name;
	private String lambda;
	private String versionId;
	private String startInterface;
	private String manufacturer;
	private String endInterface;
	private String lambdaRouteIds;
	private String droppedService;
	private Float congestionThreshold = 100F;
	private String startInterClient;
	private String startInterLine;
	private String endInterClient;
	private String endInterLine;
	private String startNodeId;
	private String endNodeId;

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "LAMBDA")
	public String getLambda() {
		return lambda;
	}

	public void setLambda(String lambda) {
		this.lambda = lambda;
	}

	@Column(name = "startInterface")
	public String getStartInterface() {
		return startInterface;
	}

	public void setStartInterface(String startInterface) {
		this.startInterface = startInterface;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "MANUFACTURER")
	public String getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	@Column(name = "endInterface")
	public String getEndInterface() {
		return endInterface;
	}

	public void setEndInterface(String endInterface) {
		this.endInterface = endInterface;
	}

	@Column(name = "LAMBDAROUTEIDS")
	public String getLambdaRouteIds() {
		return lambdaRouteIds;
	}

	public void setLambdaRouteIds(String lambdaRouteIds) {
		this.lambdaRouteIds = lambdaRouteIds;
	}

	public String toString() {
		return name;
	}

	@Column(name = "DroppedLambdaServiceID")
	public String getDroppedService() {
		return droppedService;
	}

	public void setDroppedService(String droppedService) {
		this.droppedService = droppedService;
	}

	@Column(name = "congestionthreshold")
	public Float getCongestionThreshold() {
		return congestionThreshold;
	}

	public void setCongestionThreshold(Float congestionThreshold) {
		this.congestionThreshold = congestionThreshold;
	}
	@Column(name = "StartInterClient")
	public String getStartInterClient() {
		return startInterClient;
	}

	public void setStartInterClient(String startInterClient) {
		this.startInterClient = startInterClient;
	}

	@Column(name = "StartInterLine")
	public String getStartInterLine() {
		return startInterLine;
	}

	public void setStartInterLine(String startInterLine) {
		this.startInterLine = startInterLine;
	}

	@Column(name = "EndInterClient")
	public String getEndInterClient() {
		return endInterClient;
	}

	public void setEndInterClient(String endInterClient) {
		this.endInterClient = endInterClient;
	}

	@Column(name = "EndInterLine")
	public String getEndInterLine() {
		return endInterLine;
	}

	public void setEndInterLine(String endInterLine) {
		this.endInterLine = endInterLine;
	}

	@Transient
	public LinkedList<String> getLambdaRoutes() {
		LinkedList<String> lambdaRoutes = new LinkedList<String>();
		if (lambdaRouteIds != null) {
			String[] lambdas = lambdaRouteIds.split(":");
			for (String id : lambdas)
				if (id.length() > 0)
					lambdaRoutes.add(id);
		}
		return lambdaRoutes;
	}

	@Column(name = "startNodeId")
	public String getStartNodeId() {
		return startNodeId;
	}

	public void setStartNodeId(String startNodeId) {
		this.startNodeId = startNodeId;
	}

	@Column(name = "endNodeId")
	public String getEndNodeId() {
		return endNodeId;
	}

	public void setEndNodeId(String endNodeId) {
		this.endNodeId = endNodeId;
	}
}
