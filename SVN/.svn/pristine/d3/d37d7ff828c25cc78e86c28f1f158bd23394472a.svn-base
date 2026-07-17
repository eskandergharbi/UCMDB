package com.nettom.ace.ucmdb.ui.views.container.nodesroutescontainer;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.dto.RouteExportCircuitDto;
import com.nettom.ace.ucmdb.domain.dto.RouteExportCircuitTrafficDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class NodeRouteCircuitGrid  extends GenericView<RouteExportCircuitDto>{
	 
		private static final long serialVersionUID = 1L;
		private List<RouteExportCircuitDto> data;
		private boolean tributaries;
		private boolean phyConf;
		
		public NodeRouteCircuitGrid(List<RouteExportCircuitDto> data, boolean tributaries, boolean phyConf) {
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
		public List<RouteExportCircuitDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
			return data;
		}

		@Override
		protected void setupGrid() {
			addColumn(RouteExportCircuitDto::getTrafficObjectId, "trafficObjectId", "Traffic Object Id", null);
			addColumn(RouteExportCircuitDto::getNodeFromDefType, "nodeFromDefType", "Node From Def Type", null);
			addColumn(RouteExportCircuitDto::getNodeFromObjectId, "nodeFromObjectId", "Node From Object Id", null);
			addColumn(RouteExportCircuitDto::getNodeFromName, "nodeFromName", "Node From Name", null);
			addColumn(RouteExportCircuitDto::getNodeToDefType, "nodeToDefType", "Node To Def Type", null);
			addColumn(RouteExportCircuitDto::getNodeToObjectId, "nodeToObjectId", "Node To Object Id", null);
			addColumn(RouteExportCircuitDto::getNodeToName, "nodeToName", "Node To Name", null);
			addColumn(RouteExportCircuitDto::getSiteFromName, "siteFromName", "Site From Name", null);
			addColumn(RouteExportCircuitDto::getSiteFromObjectId, "siteFromObjectId", "Site From Object Id", null);
			addColumn(RouteExportCircuitDto::getSiteToName, "siteToName", "Site To Name", null);
			addColumn(RouteExportCircuitDto::getSiteToObjectId, "siteToObjectId", "Site To Object Id", null);
			addColumn(RouteExportCircuitDto::getTrLinkObjectId, "trLinkObjectId", "TR Link Object Id", null);
			addColumn(RouteExportCircuitDto::getRouteSpecification, "routeSpecification", "Route Specification", null);
			addColumn(RouteExportCircuitDto::getGroupName, "groupName", "Group Name", null);
			addColumn(RouteExportCircuitDto::getRouteId, "routeId", "Route Id", null);
			addColumn(RouteExportCircuitDto::getAllocatedPool, "allocatedPool", "Allocated Pool", null);
			addColumn(RouteExportCircuitDto::getTrafficType, "trafficType", "Traffic Type", null);
			addColumn(RouteExportCircuitDto::getNodeObjectId, "nodeObjectId", "Node Object Id", null);
			addColumn(RouteExportCircuitDto::getBackToBack, "backToBack", "Back To Back", null);
			addColumn(RouteExportCircuitDto::getHopType, "hopType", "Hop Type", null);
		
			if (tributaries)
				addColumn(RouteExportCircuitDto::getTributary, "tributary", "Tributary", null);
			
			if (phyConf) {
				addColumn(RouteExportCircuitDto::getInterface1, "interface1", "Interface 1", null);
				addColumn(RouteExportCircuitDto::getInterface2, "interface2", "Interface 2", null);
			}

			addColumn(RouteExportCircuitDto::getFromNodeDn, "fromNodeDn", "From Node DN", null);
			addColumn(RouteExportCircuitDto::getToNodeDn, "toNodeDn", "To Node DN", null);


			super.setupGrid();
		}
}
