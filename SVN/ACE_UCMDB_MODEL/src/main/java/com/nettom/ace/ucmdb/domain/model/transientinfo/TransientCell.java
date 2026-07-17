package com.nettom.ace.ucmdb.domain.model.transientinfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import com.nettom.ace.ucmdb.domain.model.LightNptObject;
import com.nettom.ace.ucmdb.domain.model.network.InventoryNeighbor;
import com.nettom.ace.ucmdb.domain.model.network.RFAccessory;
import com.nettom.ace.ucmdb.domain.model.network.RadioAntenna;

public class TransientCell extends TransientBean {
	
	private static final long serialVersionUID = -7513633791605057215L;
	
	private TreeMap<String, LightNptObject> neighborCell2Gs = new TreeMap<String, LightNptObject>();
	private TreeMap<String, LightNptObject> neighborCell3Gs = new TreeMap<String, LightNptObject>();
	private TreeMap<String, LightNptObject> neighborCell4Gs = new TreeMap<String, LightNptObject>();
	private Set<String> cellNeighborIds = new HashSet<String>();
	
	private transient Collection<InventoryNeighbor> cellNeighbors = new ArrayList<InventoryNeighbor>();
	private transient Map<String, RadioAntenna> connectedAntennas = new HashMap<String, RadioAntenna>();
	private transient HashMap<String,Set<String>> neConnections = new HashMap<String, Set<String>>();
	private transient Map<String,LinkedHashMap<String, RFAccessory<?>>> connectedAccessories = new HashMap<String,LinkedHashMap<String, RFAccessory<?>>>();

	public TransientCell() {
		
	}

	public TreeMap<String, LightNptObject> getNeighborCell2Gs() {
		return neighborCell2Gs;
	}

	public void setNeighborCell2Gs(TreeMap<String, LightNptObject> neighborCell2Gs) {
		this.neighborCell2Gs = neighborCell2Gs;
	}

	public TreeMap<String, LightNptObject> getNeighborCell3Gs() {
		return neighborCell3Gs;
	}

	public void setNeighborCell3Gs(TreeMap<String, LightNptObject> neighborCell3Gs) {
		this.neighborCell3Gs = neighborCell3Gs;
	}

	public TreeMap<String, LightNptObject> getNeighborCell4Gs() {
		return neighborCell4Gs;
	}

	public void setNeighborCell4Gs(TreeMap<String, LightNptObject> neighborCell4Gs) {
		this.neighborCell4Gs = neighborCell4Gs;
	}

	public Set<String> getCellNeighborIds() {
		return cellNeighborIds;
	}

	public void setCellNeighborIds(Set<String> cellNeighborIds) {
		this.cellNeighborIds = cellNeighborIds;
	}

	public Collection<InventoryNeighbor> getCellNeighbors() {
		return cellNeighbors;
	}

	public void setCellNeighbors(Collection<InventoryNeighbor> cellNeighbors) {
		this.cellNeighbors = cellNeighbors;
	}

	public Map<String, RadioAntenna> getConnectedAntennas() {
		return connectedAntennas;
	}

	public void setConnectedAntennas(Map<String, RadioAntenna> connectedAntennas) {
		this.connectedAntennas = connectedAntennas;
	}

	public HashMap<String, Set<String>> getNeConnections() {
		return neConnections;
	}

	public void setNeConnections(HashMap<String, Set<String>> neConnections) {
		this.neConnections = neConnections;
	}

	public Map<String, LinkedHashMap<String, RFAccessory<?>>> getConnectedAccessories() {
		return connectedAccessories;
	}

	public void setConnectedAccessories(Map<String, LinkedHashMap<String, RFAccessory<?>>> connectedAccessories) {
		this.connectedAccessories = connectedAccessories;
	}
}