package com.nettom.ace.ucmdb.ui.views.container.nodesroutescontainer;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.dto.RouteExportBtsDto;
import com.nettom.ace.ucmdb.domain.dto.RouteExportCircuitTrafficDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class NodeRoutesCircuitTrafficGrid extends GenericView<RouteExportCircuitTrafficDto>{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<RouteExportCircuitTrafficDto> data;
	private boolean tributaries;
	private boolean phyConf;
	
	public NodeRoutesCircuitTrafficGrid(List<RouteExportCircuitTrafficDto> data, boolean tributaries, boolean phyConf) {
		this.data = data;
		this.tributaries = tributaries;
		this.phyConf = phyConf;
	}
	
	@Override
	protected List<Expression<?>> getExpression() {
		return new ArrayList<Expression<?>>();
	}

	@Override
	public long count(Predicate... filters) {
		return data.size();
	}

	@Override
	public List<RouteExportCircuitTrafficDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		return data;
	}

	@Override
	protected void setupGrid() {

		addColumn(RouteExportCircuitTrafficDto::getCircuitName, "circuitName", "Circuit Name", null);
		addColumn(RouteExportCircuitTrafficDto::getInInterface, "inInterface", "In Interface", null);
		addColumn(RouteExportCircuitTrafficDto::getOutInterface, "outInterface", "Out Interface", null);
		addColumn(RouteExportCircuitTrafficDto::getDescription, "description", "Description", null);
		addColumn(RouteExportCircuitTrafficDto::getInTrib, "inTrib", "In Trib", null);
		addColumn(RouteExportCircuitTrafficDto::getOutTrib, "outTrib", "Out Trib", null);
		addColumn(RouteExportCircuitTrafficDto::getType, "type", "Type", null);
		addColumn(RouteExportCircuitTrafficDto::getTrafficType, "trafficType", "Traffic Type", null);
		addColumn(RouteExportCircuitTrafficDto::getCapacity, "capacity", "Capacity", null);
		addColumn(RouteExportCircuitTrafficDto::getNodeFromDefType, "nodeFromDefType", "Node From Def Type", null);
		addColumn(RouteExportCircuitTrafficDto::getNodeFromObjectId, "nodeFromObjectId", "Node From Object Id", null);
		addColumn(RouteExportCircuitTrafficDto::getNodeFromName, "nodeFromName", "Node From Name", null);
		addColumn(RouteExportCircuitTrafficDto::getNodeToDefType, "nodeToDefType", "Node To Def Type", null);
		addColumn(RouteExportCircuitTrafficDto::getNodeToObjectId, "nodeToObjectId", "Node To Object Id", null);
		addColumn(RouteExportCircuitTrafficDto::getNodeToName, "nodeToName", "Node To Name", null);
		addColumn(RouteExportCircuitTrafficDto::getSiteFromName, "siteFromName", "Site From Name", null);
		addColumn(RouteExportCircuitTrafficDto::getSiteFromObjectId, "siteFromObjectId", "Site From Object Id", null);
		addColumn(RouteExportCircuitTrafficDto::getSiteToName, "siteToName", "Site To Name", null);
		addColumn(RouteExportCircuitTrafficDto::getSiteToObjectId, "siteToObjectId", "Site To Object Id", null);
		addColumn(RouteExportCircuitTrafficDto::getTrLinkObjectId, "trLinkObjectId", "TR Link Object Id", null);
		addColumn(RouteExportCircuitTrafficDto::getRouteSpec, "routeSpec", "Route Spec", null);
		addColumn(RouteExportCircuitTrafficDto::getHopType, "hopType", "Hop Type", null);
		
		if(tributaries)
			addColumn(RouteExportCircuitTrafficDto::getTributary, "tributary", "Tributary", null);
		if(phyConf) {
			addColumn(RouteExportCircuitTrafficDto::getInterface1, "interface1", "Interface 1", null);
			addColumn(RouteExportCircuitTrafficDto::getInterface2, "interface2", "Interface 2", null);
		}
		
		addColumn(RouteExportCircuitTrafficDto::getFromNodeDn, "fromNodeDn", "From Node DN", null);
		addColumn(RouteExportCircuitTrafficDto::getToNodeDn, "toNodeDn", "To Node DN", null);
		addColumn(RouteExportCircuitTrafficDto::getActualDemand, "actualDemand", "Actual Demand", null);

		super.setupGrid();
	}
}
