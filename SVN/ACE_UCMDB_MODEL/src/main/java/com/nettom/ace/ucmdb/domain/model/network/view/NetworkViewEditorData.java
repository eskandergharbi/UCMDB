package com.nettom.ace.ucmdb.domain.model.network.view;


import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.logicalview.LVData;
import com.nettom.ace.ucmdb.domain.model.logicalview.LVLink;
import com.nettom.ace.ucmdb.domain.model.logicalview.LVNode;



public class NetworkViewEditorData implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private NetworkView networkView;
	private LVData lvData;
	
	private Map<String, LVNode> sites = new HashMap<String, LVNode>();
	private Map<String, Set<String>> siteNodes = new HashMap<String, Set<String>>();
	private Map<String, LVNode> treeNodes = new HashMap<String, LVNode>();
	
	public NetworkViewEditorData() {
	    
    }
	
	public NetworkViewEditorData(NetworkView networkView, LVData lvData) {
		super();
		this.networkView = networkView;
		this.lvData = lvData;
	}
	
	public NetworkView getNetworkView() {
		return networkView;
	}
	
	public void setNetworkView(NetworkView networkView) {
		this.networkView = networkView;
	}
	
	public LVData getLvData() {
		return lvData;
	}
	
	public void setLvData(LVData lvData) {
		this.lvData = lvData;
	}
	
	public Map<String, LVNode> getNodes() {
		return lvData.getNodes();
	}
	
	public Map<String, LVLink> getLinks() {
		return lvData.getLinks();
	}
	
	public Map<String, LVLink> getL3Links() {
		return lvData.getL3Links();
	}
	
	public Map<String, Set<String>> getTelecomNodeLinks() {
		return lvData.getTelecomNodeLinks();
	}
	
	public Map<String, LVNode> getSites() {
	    return sites;
    }

	public void setSites(Map<String, LVNode> sites) {
	    this.sites = sites;
    }

	public Map<String, Set<String>> getSiteNodes() {
	    return siteNodes;
    }

	public void setSiteNodes(Map<String, Set<String>> siteNodes) {
	    this.siteNodes = siteNodes;
    }

	public Map<String, LVNode> getTreeNodes() {
	    return treeNodes;
    }

	public void setTreeNodes(Map<String, LVNode> treeNodes) {
	    this.treeNodes = treeNodes;
    }
	
}

