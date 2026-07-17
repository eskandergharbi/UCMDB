package com.nettom.ace.ucmdb.ui.views.container.nodesroutescontainer;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.dto.RouteExportBtsDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class NodeRoutesBtsGrid extends GenericView<RouteExportBtsDto>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<RouteExportBtsDto> data;
	private boolean tributaries;
	private boolean phyConf;
	
	public NodeRoutesBtsGrid(List<RouteExportBtsDto> data, boolean tributaries, boolean phyConf) {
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
		System.out.println("DATA: " + data);
		return data.size();
	}

	@Override
	public List<RouteExportBtsDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		return data;
	}

	@Override
	protected void setupGrid() {
		addColumn(RouteExportBtsDto::getBtsObjectId, "btsObjectId", "BTS Object Id", null);
		addColumn(RouteExportBtsDto::getRouteObjectId, "routeObjectId", "Route Object Id", null);
		addColumn(RouteExportBtsDto::getNodeFromDefType, "nodeFromDefType", "Node From Type", null);
		addColumn(RouteExportBtsDto::getNodeFromObjectId, "nodeFromObjectId", "Node From Object Id", null);
		addColumn(RouteExportBtsDto::getNodeFromName, "nodeFromName", "Node From Name", null);
		addColumn(RouteExportBtsDto::getNodeToDefType, "nodeToDefType", "Node To Type", null);
		addColumn(RouteExportBtsDto::getNodeToObjectId, "nodeToObjectId", "Node To Object Id", null);
		addColumn(RouteExportBtsDto::getNodeToName, "nodeToName", "Node To Name", null);
		addColumn(RouteExportBtsDto::getSiteFromName, "siteFromName", "Site From Name", null);
		addColumn(RouteExportBtsDto::getSiteFromObjectId, "siteFromObjectId", "Site From Object Id", null);
		addColumn(RouteExportBtsDto::getSiteToName, "siteToName", "Site To Name", null);
		addColumn(RouteExportBtsDto::getSiteToObjectId, "siteToObjectId", "Site To Object Id", null);
		addColumn(RouteExportBtsDto::getTrLinkObjectId, "trLinkObjectId", "TR Link Object Id", null);
		addColumn(RouteExportBtsDto::getTrafficType, "trafficType", "Traffic Type", null);
		addColumn(RouteExportBtsDto::getAllocatedPool, "allocatedPool", "Allocated Pool", null);
		addColumn(RouteExportBtsDto::getRouteSpec, "routeSpec", "Route Spec", null);
		addColumn(RouteExportBtsDto::getValn, "valn", "VLAN", null);
		addColumn(RouteExportBtsDto::getHopType, "hopType", "Hop Type", null);
		
		if (this.tributaries)
			addColumn(RouteExportBtsDto::getTributary, "tributary", "Tributary", null);
		
		if (this.phyConf) {
			addColumn(RouteExportBtsDto::getInterface1, "interface1", "Interface 1", null);
			addColumn(RouteExportBtsDto::getInterface2, "interface2", "Interface 2", null);
			addColumn(RouteExportBtsDto::getDdfPort1, "ddfPort1", "DDF Port 1", null);
			addColumn(RouteExportBtsDto::getDdfPort2, "ddfPort2", "DDF Port 2", null);
		}
		
		addColumn(RouteExportBtsDto::getFromNodeDn, "fromNodeDn", "From Node DN", null);
		addColumn(RouteExportBtsDto::getToNodeDn, "toNodeDn", "To Node DN", null);
		
		addColumn(RouteExportBtsDto::getActualDemand, "actualDemand", "Actual Demand", null);
		
		super.setupGrid();
	}
	
	

}
