package com.nettom.ace.ucmdb.domain.model.logicalview;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.network.view.NetworkView.NetworkViewType;

public class LVData implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private NetworkViewType networkViewType;
	private Map<String, LVNode> nodes = new HashMap<String, LVNode>();
	private Map<String, LVLink> links = new HashMap<String, LVLink>();
	private Map<String, Set<String>> telecomNodeLinks;
	private Map<String, LVLink> l3Links = new HashMap<String, LVLink>();
	
	public LVData(NetworkViewType networkViewType, Map<String, LVNode> nodes, Map<String, LVLink> links, Map<String, Set<String>> telecomNodeLinks) {
		super();
		this.networkViewType = networkViewType;
		this.nodes = nodes;
		this.links = links;
		this.telecomNodeLinks = telecomNodeLinks;
	}
	
	public NetworkViewType getNetworkViewType() {
		return networkViewType;
	}
	
	public void setNetworkViewType(NetworkViewType networkViewType) {
		this.networkViewType = networkViewType;
	}
	
	public Map<String, LVNode> getNodes() {
		return nodes;
	}
	
	public void setNodes(Map<String, LVNode> nodes) {
		this.nodes = nodes;
	}
	
	public Map<String, LVLink> getLinks() {
		return links;
	}
	
	public void setLinks(Map<String, LVLink> links) {
		this.links = links;
	}
	
	public Map<String, Set<String>> getTelecomNodeLinks() {
		return telecomNodeLinks;
	}
	
	public void setTelecomNodeLinks(Map<String, Set<String>> telecomNodeLinks) {
		this.telecomNodeLinks = telecomNodeLinks;
	}

	public Map<String, LVLink> getL3Links() {
	    return l3Links;
    }

	public void setL3Links(Map<String, LVLink> l3Links) {
	    this.l3Links = l3Links;
    }
}
