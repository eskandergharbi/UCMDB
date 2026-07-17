package com.nettom.ace.ucmdb.domain.dto;

import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.network.Route;
import com.nettom.ace.ucmdb.domain.model.service.model.DetailTrLink;

public class CircuitTrafficDetailsPageDto {
	private List<CircuitTrafficDetailsDto> trafficDetails;
	private Route route;
	private Map<Integer, List<DetailTrLink>> trLinkDetails;
	private Float plannedDemand;
	private Float actualDemand;
	private String inDdfPort;
	private String outDdfPort;
	public List<CircuitTrafficDetailsDto> getTrafficDetails() {
		return trafficDetails;
	}
	public void setTrafficDetails(List<CircuitTrafficDetailsDto> trafficDetails) {
		this.trafficDetails = trafficDetails;
	}
	public Route getRoute() {
		return route;
	}
	public void setRoute(Route route) {
		this.route = route;
	}
	public Map<Integer, List<DetailTrLink>> getTrLinkDetails() {
		return trLinkDetails;
	}
	public void setTrLinkDetails(Map<Integer, List<DetailTrLink>> trLinkDetails) {
		this.trLinkDetails = trLinkDetails;
	}
	public float getPlannedDemand() {
		return plannedDemand;
	}
	public void setPlannedDemand(Float plannedDemand) {
		this.plannedDemand = plannedDemand;
	}
	public String getInDdfPort() {
		return inDdfPort;
	}
	public void setInDdfPort(String inDdfPort) {
		this.inDdfPort = inDdfPort;
	}
	public String getOutDdfPort() {
		return outDdfPort;
	}
	public void setOutDdfPort(String outDdfPort) {
		this.outDdfPort = outDdfPort;
	}
	public float getActualDemand() {
		return actualDemand;
	}
	public void setActualDemand(Float actualDemand) {
		this.actualDemand = actualDemand;
	}
	
	
	
	
	
	
	
}
