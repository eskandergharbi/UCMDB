package com.nettom.ace.ucmdb.ui.views.container.nodesroutescontainer;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.dto.MfsRouteExportDto;
import com.nettom.ace.ucmdb.domain.dto.RouteExportBtsDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class NodeRouteMfsGrid  extends GenericView<MfsRouteExportDto>{
	private static final long serialVersionUID = 1L;
	private List<MfsRouteExportDto> data;
	private boolean tributaries;
	private boolean phyConf;
	
	public NodeRouteMfsGrid(List<MfsRouteExportDto> data, boolean tributaries, boolean phyConf) {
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
	public List<MfsRouteExportDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		return data;
	}
	
	@Override
	protected void setupGrid() {
		addColumn(MfsRouteExportDto::getMfsObjectId, "mfsObjectId", "MFS Object Id", null);
		addColumn(MfsRouteExportDto::getPieceObjectId, "pieceObjectId", "Piece Object Id", null);

		addColumn(MfsRouteExportDto::getNode1Type, "node1Type", "Node 1 Type", null);
		addColumn(MfsRouteExportDto::getNode1, "node1", "Node 1", null);

		addColumn(MfsRouteExportDto::getNode2Type, "node2Type", "Node 2 Type", null);
		addColumn(MfsRouteExportDto::getNode2, "node2", "Node 2", null);

		addColumn(MfsRouteExportDto::getTrLinks, "trLinks", "TR Links", null);

		addColumn(MfsRouteExportDto::getParentSgsnObjectId, "parentSgsnObjectId", "Parent SGSN", null);
		addColumn(MfsRouteExportDto::getNbPcmBeforeSfAlloc, "nbPcmBeforeSfAlloc", "PCM Before SF Alloc", null);
		addColumn(MfsRouteExportDto::getRouteType, "routeType", "Route Type", null);

		if (this.tributaries) {
		    addColumn(MfsRouteExportDto::getTributariesDisplay, "tributariesDisplay", "Tributaries", null);
		}

		if (this.phyConf) {  // match your `withConfiguration`
		    addColumn(MfsRouteExportDto::getNodeInterface1, "nodeInterface1", "Interface 1", null);
		    addColumn(MfsRouteExportDto::getNodeInterface2, "nodeInterface2", "Interface 2", null);
		}

		super.setupGrid();
	}
}
