package com.nettom.ace.ucmdb.domain.model.network.view;



import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.logicalview.LVLink;
import com.nettom.ace.ucmdb.domain.model.logicalview.LVNode;
import com.nettom.ace.ucmdb.domain.model.network.view.LogicalViewLayer.LayerType;



public class LogicalViewLayerBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1418905487445698455L;

	private LogicalViewLayer layerView;
	
	private Map<String, LVNode> vertexes = new HashMap<String, LVNode>();
	private Map<String, LVLink> edges = new HashMap<String, LVLink>() {
		/**
		 * 
		 */
		private static final long serialVersionUID = 7251992696257859223L;

		public LVLink remove(Object key) {
			return super.remove(key);
		};
	};
	private Map<String, List<String>> vertexEdges = new HashMap<String, List<String>>();
	private Map<String, LogicalViewLayerBean> layers = new LinkedHashMap<String, LogicalViewLayerBean>(); 
	private boolean hidable = true;
	private boolean hided = false; 
	
	public LogicalViewLayerBean(String name) {
		layerView = new LogicalViewLayer();
		layerView.setName(name);
	}

	public boolean equals(Object layer) {
		if (layer instanceof LogicalViewLayerBean) {
			LogicalViewLayerBean logicalViewLayer = (LogicalViewLayerBean) layer;
			return this.layerView.equals(logicalViewLayer.getLayerView());
		}
		else
			return false;
	}

	public Map<String, LVNode> getVertexes() {
		return vertexes;
	}

	public void setVertexEdges(Map<String, List<String>> vertexEdges) {
		this.vertexEdges = vertexEdges;
	}

	public Map<String, LVLink> getEdges() {
		return edges;
	}

	public void addVertexEdge(String vertexId, String edgeId) {
		List<String> vertexEdges = this.vertexEdges.get(vertexId);
		if (vertexEdges == null) {
			this.vertexEdges.put(vertexId, new ArrayList<String>());
			vertexEdges = this.vertexEdges.get(vertexId);
		}

		if (!vertexEdges.contains(edgeId))
			vertexEdges.add(edgeId);
	}

	public List<String> getVertexEdges(String vertexId) {
		return this.vertexEdges.get(vertexId);
	}

	public Map<String, String> getPortsIds() {
		Map<String, String> portsIds = new HashMap<String, String>();
		for (String linkId : edges.keySet()) {
			LVLink link = edges.get(linkId);
			portsIds.put(buildPortCellId(linkId, link.getInterface1(), 1), linkId);
			portsIds.put(buildPortCellId(linkId, link.getInterface2(), 2), linkId);
		}

		return portsIds;
	}

	private String buildPortCellId(String linkId, String interface1, int childIndex) {
		return linkId + "_" + interface1 + "_" + childIndex;
	}
	
	public void addLogicalViewLayer(String layerKey, LogicalViewLayerBean layer) {
		this.layers.put(layerKey, layer); 
	}
	
	public Map<String, LogicalViewLayerBean> getLayers() {
		return layers;
	}
	
	@Override
	public String toString() {
		return layerView.getName();  
	}

	public LogicalViewLayer getLayerView() {
		return layerView;
	}

	public void setLayerView(LogicalViewLayer layerView) {
		this.layerView = layerView;
	}

	public void setLayerType(LayerType layerType){
		this.layerView.setLayerType(layerType);
	}
	
	public LayerType getLayerType(){
		return this.layerView.getLayerType();
	}
	
	public String getName(){
		return this.layerView.getName();
	}
	
	public void setHidable(boolean hidable){
		this.hidable = hidable;;
	}
	
	public boolean isHidable(){
		return this.hidable;
	}
	
	public void setVisible(boolean visible){
		this.layerView.setVisible(visible);
	}
	
	public boolean isVisible(){
		return this.layerView.isVisible();
	}

	public boolean isHided() {
		return hided;
	}

	public void setHided(boolean hided) {
		this.hided = hided;
	}
}

