package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.network.CramerCircuitDetails;
import com.nettom.ace.ucmdb.domain.model.network.Route;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.ericsonidus.EricssonIduIntermediateLink;
import com.nettom.ace.ucmdb.domain.model.network.ericsonidus.EricssonIduLogicalSiteParam;
import com.nettom.ace.ucmdb.domain.model.npt.ReportTableModel;
import com.nettom.ace.ucmdb.domain.model.service.model.DetailTrLink;

public class DetailRouteModel implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private Route route;
	private ReportTableModel reportTableModel;
	private Float actualDemand;
	private Float plannedDemand;
	private String intDdfPorts;
	private String outDdfPorts;
	
	private Map<Integer, List<DetailTrLink>> trLinksDetails = new HashMap<Integer, List<DetailTrLink>>();
	private Map<String, Site> routeSites = new HashMap<String, Site>();
	
	private Map<String, CircuitCabling> inCircuitCabling = new HashMap<String, CircuitCabling>();
	private Map<String, CircuitCabling> outCircuitCabling = new HashMap<String, CircuitCabling>();
	private Map<String, List<EricssonIduIntermediateLink>> intermediateLinksByIduId = new HashMap<String, List<EricssonIduIntermediateLink>>();
	private List<CramerCircuitDetails> circuitDetails = new ArrayList<CramerCircuitDetails>();
	
	private EricssonIduLogicalSiteParam terminationSiteParam;
	private EricssonIduLogicalSiteParam collectionSiteParam;
	
	public DetailRouteModel(Route route, ReportTableModel reportTableModel) {
		this.route = route;
		this.reportTableModel = reportTableModel;
	}
	
	public Route getRoute() {
		return route;
	}
	
	public void setRoute(Route route) {
		this.route = route;
	}
	
	public ReportTableModel getReportTableModel() {
		return reportTableModel;
	}
	
	public void setReportTableModel(ReportTableModel reportTableModel) {
		this.reportTableModel = reportTableModel;
	}
	
	public String getIntDdfPorts() {
		return intDdfPorts;
	}
	
	public void setIntDdfPorts(String intDdfPorts) {
		this.intDdfPorts = intDdfPorts;
	}
	
	public String getOutDdfPorts() {
		return outDdfPorts;
	}
	
	public void setOutDdfPorts(String outDdfPorts) {
		this.outDdfPorts = outDdfPorts;
	}
	
	public Map<Integer, List<DetailTrLink>> getTrLinksDetails() {
		return trLinksDetails;
	}
	
	public void setTrLinksDetails(Map<Integer, List<DetailTrLink>> trLinksDetails) {
		this.trLinksDetails = trLinksDetails;
	}
	
	public Map<String, Site> getRouteSites() {
		return routeSites;
	}
	
	public void setRouteSites(Map<String, Site> routeSites) {
		this.routeSites = routeSites;
	}
	
	public Map<String, CircuitCabling> getInCircuitCabling() {
		return inCircuitCabling;
	}
	
	public void setInCircuitCabling(Map<String, CircuitCabling> inCircuitCabling) {
		this.inCircuitCabling = inCircuitCabling;
	}
	
	public Map<String, CircuitCabling> getOutCircuitCabling() {
		return outCircuitCabling;
	}
	
	public void setOutCircuitCabling(Map<String, CircuitCabling> outCircuitCabling) {
		this.outCircuitCabling = outCircuitCabling;
	}
	
	public Map<String, List<EricssonIduIntermediateLink>> getIntermediateLinksByIduId() {
		return intermediateLinksByIduId;
	}
	
	public void setIntermediateLinksByIduId(Map<String, List<EricssonIduIntermediateLink>> intermediateLinksByIduId) {
		this.intermediateLinksByIduId = intermediateLinksByIduId;
	}
	
	public EricssonIduLogicalSiteParam getTerminationSiteParam() {
		return terminationSiteParam;
	}
	
	public void setTerminationSiteParam(EricssonIduLogicalSiteParam terminationSiteParam) {
		this.terminationSiteParam = terminationSiteParam;
	}
	
	public EricssonIduLogicalSiteParam getCollectionSiteParam() {
		return collectionSiteParam;
	}
	
	public void setCollectionSiteParam(EricssonIduLogicalSiteParam collectionSiteParam) {
		this.collectionSiteParam = collectionSiteParam;
	}

	public Float getActualDemand() {
	    return actualDemand;
    }

	public void setActualDemand(Float actualDemand) {
	    this.actualDemand = actualDemand;
    }

	public Float getPlannedDemand() {
	    return plannedDemand;
    }

	public void setPlannedDemand(Float plannedDemand) {
	    this.plannedDemand = plannedDemand;
    }
	
	public List<CramerCircuitDetails> getCircuitDetails() {
	    return circuitDetails;
    }

	public void setCircuitDetails(List<CramerCircuitDetails> circuitDetails) {
	    this.circuitDetails = circuitDetails;
    }
}