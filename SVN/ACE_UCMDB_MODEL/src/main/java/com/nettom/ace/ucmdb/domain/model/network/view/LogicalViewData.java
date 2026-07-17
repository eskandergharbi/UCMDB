package com.nettom.ace.ucmdb.domain.model.network.view;



import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.logicalview.LVLink;
import com.nettom.ace.ucmdb.domain.model.logicalview.LVNode;


public class LogicalViewData implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private NetworkView networkView;
	private Map<String, LogicalViewLayerBean> layers;
	
	private Map<String, LVNode> sites = new HashMap<String, LVNode>();
	private Map<String, Set<String>> siteNodes = new HashMap<String, Set<String>>();
	private Map<String, LVNode> treeNodes = new HashMap<String, LVNode>();
	private String sourceId = "";
	
	public LogicalViewData() {
	    
    }
	
	public LogicalViewData(NetworkView networkView, Map<String, LogicalViewLayerBean> layers) {
		super();
		this.networkView = networkView;
		this.layers = layers;
	}
	
	public NetworkView getNetworkView() {
		return networkView;
	}
	
	public void setNetworkView(NetworkView networkView) {
		this.networkView = networkView;
	}
	
	public Map<String, LVNode> getNodes() {
		//TODO change fixed name
		return layers.get("Telecom Nodes").getVertexes();
	}
	
	public Map<String, LVLink> getLinks() {
		//TODO change fixed name
		LogicalViewLayerBean s = layers.get("Transmission Links") ;
		return (s != null? s.getEdges(): new HashMap<String, LVLink>()); 
	}
	
	public Map<String, LVLink> getL3Links() {
		//TODO change fixed name
		LogicalViewLayerBean s = layers.get("Level 3 Links") ;
		return (s != null? s.getEdges(): new HashMap<String, LVLink>()); 
	}
	
	public Map<String, LVLink> getLayerByName(String layerName){
		return layers.get(layerName).getEdges();
	}
	
	public Map<String, Set<String>> getTelecomNodeLinks() {
		//TODO should be removed
		return null;//lvData.getTelecomNodeLinks();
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

	public Map<String, LogicalViewLayerBean> getLayers() {
		return layers;
	}

	public void setLayers(Map<String, LogicalViewLayerBean> layers) {
		this.layers = layers;
	}

	public LVLink getLink(String cellId) {
	    for(LogicalViewLayerBean layer : layers.values())
	    {
	    	if(layer.getEdges().get(cellId) != null)
				return layer.getEdges().get(cellId);
	    	if(layer.getLayers() != null)
	    	{
	    		for(LogicalViewLayerBean layer1 : layer.getLayers().values())
	    		{
	    			if(layer1.getEdges().get(cellId) != null)
	    				return layer1.getEdges().get(cellId);
	    		}
	    	}
	    }
	    return null;
    }

	public String getSourceId() {
		return sourceId;
	}

	public void setSourceId(String routeId) {
		this.sourceId = routeId;
	}
	
	/*public Map<String, LVNode> getAllNodes(){
		Map<String, LVNode> links = new HashMap<String, LVNode>();
		for (LogicalViewLayer layer: getLayers().values()){
			links.putAll(layer.getVertexes());
		}
		return links;
	}
	
	public Map<String, LVLink> getAllLinks(){
		Map<String, LVLink> links = new HashMap<String, LVLink>();
		for (LogicalViewLayer layer: getLayers().values()){
			links.putAll(layer.getEdges());
		}
		return links;
	}*/
	
	public List<String> getLinkObjectIds() {
		List<String> res = new ArrayList<>();
		Map<String, LVLink> lvLinks = getLinks();
		for(LVLink lvLink : lvLinks.values()) {
			res.add(lvLink.getObjectId());
		}
		return res;
	}
}

