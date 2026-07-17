package com.nettom.ace.ucmdb.domain.model.npt;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;

public class ExportRouteModel {
	TreeMap<Integer, TreeMap<Integer, Level1Link>> l1LinksForRouteMap = new TreeMap<Integer, TreeMap<Integer, Level1Link>>();
	Map<String, List<TrafficUnit>> trafficsForLevel1Link = new HashMap<String, List<TrafficUnit>>();
	Map<String, List<TransmissionLink>> trLinksForLevel1Link = new HashMap<String, List<TransmissionLink>>();
	
	public ExportRouteModel() {
    }
	
	public TreeMap<Integer, TreeMap<Integer, Level1Link>> getL1LinksForRouteMap() {
		return l1LinksForRouteMap;
    }
	
	public void setL1LinksForRouteMap(TreeMap<Integer, TreeMap<Integer, Level1Link>> l1LinksForRouteMap) {
		this.l1LinksForRouteMap = l1LinksForRouteMap;
    }
	public Map<String, List<TrafficUnit>> getTrafficsForLevel1Link() {
    	return trafficsForLevel1Link;
    }
	public void setTrafficsForLevel1Link(Map<String, List<TrafficUnit>> trafficsForLevel1Link) {
    	this.trafficsForLevel1Link = trafficsForLevel1Link;
    }
	
	public Map<String, List<TransmissionLink>> getTrLinksForLevel1Link() {
		return trLinksForLevel1Link;
	}
	
	public void setTrLinksForLevel1Link(Map<String, List<TransmissionLink>> trLinksForLevel1Link) {
		this.trLinksForLevel1Link = trLinksForLevel1Link;
	}
	
}