package com.nettom.ace.ucmdb.domain.model.failure;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FailuresCategory;
import com.nettom.ace.ucmdb.domain.model.dto.failure.AffectedLinksDto;
import com.nettom.ace.ucmdb.domain.model.dto.failure.NodeImpactDto;
import com.nettom.ace.ucmdb.domain.model.dto.failure.ServiceDependentNEsDto;
import com.nettom.ace.ucmdb.domain.model.dto.failure.SiteImpactDto;
import com.nettom.ace.ucmdb.domain.model.dto.failure.SummaryReportDto;
import com.nettom.ace.ucmdb.domain.model.dto.failure.TopologyDependentNEsDto;
import com.nettom.ace.ucmdb.domain.model.dto.failure.TrafficImpactDto;

// this class serves to give the failure impact result of a certain element
public class ElementFailureResult {
	private List<NetStatus> netStatusList = new ArrayList<NetStatus>();
	// element type -> count of impacted traffics
	private Map<String, Integer> impactedTrafficsPerTypeCount = new HashMap<String, Integer>();
	private Set<String> trafficPerNode = new HashSet<String>();
	private Set<String> trafficPerDimNode = new HashSet<String>();

	// element id -> failure category
	private Map<String, FailuresCategory> elementsAffectingTraffic = new HashMap<String, FailuresCategory>();

	// for traffic impact report
	private List<TrafficImpactDto> trafficImpactData = new ArrayList<TrafficImpactDto>();
	// for node impact report
	private List<NodeImpactDto> nodeImpactData = new ArrayList<NodeImpactDto>();
	// for site impact data report
	private List<SiteImpactDto> siteImpactData = new ArrayList<SiteImpactDto>();
	// affected links by the failure
	private List<AffectedLinksDto> affectedLinks = new ArrayList<AffectedLinksDto>();
	// filled by the impacted traffics per count
	private List<SummaryReportDto> summaryReportData = new ArrayList<SummaryReportDto>();
	// for service dependent NEs report (related to routes and so on)
	// ne id -> ne dto
	private Map<String, ServiceDependentNEsDto> serviceDependentNEsData = new HashMap<String, ServiceDependentNEsDto>();
	// ne id -> ne dto
	private Map<String, TopologyDependentNEsDto> topologyDependentNEsData = new HashMap<String, TopologyDependentNEsDto>();

	// service dependent links (related to routes and so on)
	private Set<String> serviceDependentLinks = new HashSet<String>();
	// topology dependent links
	private Set<String> topologyDependentLinks = new HashSet<String>();

	public ElementFailureResult() {
	}

	public List<NetStatus> getNetStatusList() {
		return netStatusList;
	}

	public void setNetStatusList(List<NetStatus> netStatusList) {
		this.netStatusList = netStatusList;
	}

	public List<AffectedLinksDto> getAffectedLinks() {
		return affectedLinks;
	}

	public void setAffectedLinks(List<AffectedLinksDto> affectedLinks) {
		this.affectedLinks = affectedLinks;
	}

	public Map<String, Integer> getImpactedTrafficsPerTypeCount() {
		return impactedTrafficsPerTypeCount;
	}

	public void setImpactedTrafficsPerTypeCount(Map<String, Integer> impactedTrafficsPerTypeCount) {
		this.impactedTrafficsPerTypeCount = impactedTrafficsPerTypeCount;
		fillSummaryReportData();
	}

	public Set<String> getTrafficPerNode() {
		return trafficPerNode;
	}

	public void setTrafficPerNode(Set<String> trafficPerNode) {
		this.trafficPerNode = trafficPerNode;
	}

	public Set<String> getTrafficPerDimNode() {
		return trafficPerDimNode;
	}

	public void setTrafficPerDimNode(Set<String> trafficPerDimNode) {
		this.trafficPerDimNode = trafficPerDimNode;
	}

	public List<SummaryReportDto> getSummaryReportData() {
		return summaryReportData;
	}

	public void setSummaryReportData(List<SummaryReportDto> summaryReportData) {
		this.summaryReportData = summaryReportData;
	}

	private void fillSummaryReportData() {
		if (impactedTrafficsPerTypeCount == null) {
			summaryReportData = new ArrayList<SummaryReportDto>();
			return;
		}

		for (String type : impactedTrafficsPerTypeCount.keySet()) {
			summaryReportData.add(new SummaryReportDto(type, impactedTrafficsPerTypeCount.get(type)));
		}
	}

	public List<TrafficImpactDto> getTrafficImpactData() {
		return trafficImpactData;
	}

	public void setTrafficImpactData(List<TrafficImpactDto> trafficImpactData) {
		this.trafficImpactData = trafficImpactData;
	}

	public List<NodeImpactDto> getNodeImpactData() {
		return nodeImpactData;
	}

	public void setNodeImpactData(List<NodeImpactDto> nodeImpactData) {
		this.nodeImpactData = nodeImpactData;
	}

	public List<SiteImpactDto> getSiteImpactData() {
		return siteImpactData;
	}

	public void setSiteImpactData(List<SiteImpactDto> siteImpactData) {
		this.siteImpactData = siteImpactData;
	}

	public Map<String, ServiceDependentNEsDto> getServiceDependentNEsData() {
		return serviceDependentNEsData;
	}

	public void setServiceDependentNEsData(Map<String, ServiceDependentNEsDto> serviceDependentNEsData) {
		this.serviceDependentNEsData = serviceDependentNEsData;
	}

	public Set<String> getServiceDependentLinks() {
		return serviceDependentLinks;
	}

	public void setServiceDependentLinks(Set<String> serviceDependentLinks) {
		this.serviceDependentLinks = serviceDependentLinks;
	}

	public Map<String, FailuresCategory> getElementsAffectingTraffic() {
		return elementsAffectingTraffic;
	}

	public void setElementsAffectingTraffic(Map<String, FailuresCategory> elementsAffectingTraffic) {
		this.elementsAffectingTraffic = elementsAffectingTraffic;
	}

	public Map<String, TopologyDependentNEsDto> getTopologyDependentNEsData() {
		return topologyDependentNEsData;
	}

	public void setTopologyDependentNEsData(Map<String, TopologyDependentNEsDto> topologyDependentNEsData) {
		this.topologyDependentNEsData = topologyDependentNEsData;
	}

	public Set<String> getTopologyDependentLinks() {
		return topologyDependentLinks;
	}

	public void setTopologyDependentLinks(Set<String> topologyDependentLinks) {
		this.topologyDependentLinks = topologyDependentLinks;
	}
}
