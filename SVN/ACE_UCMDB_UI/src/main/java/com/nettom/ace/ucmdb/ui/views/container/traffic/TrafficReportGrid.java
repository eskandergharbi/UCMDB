package com.nettom.ace.ucmdb.ui.views.container.traffic;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.dto.CircuitTrafficDetailsDto;
import com.nettom.ace.ucmdb.domain.dto.TrafficReportDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class TrafficReportGrid extends GenericView<TrafficReportDto>{
	
	private static final long serialVersionUID = 1L;
	
	List<TrafficReportDto> data;

	public TrafficReportGrid(List<TrafficReportDto> data) {
		this.data = data;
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
	public List<TrafficReportDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		return data;
	}
	
	@Override
	protected void setupGrid() {
		addColumn(TrafficReportDto::getTunnelName, "tunnelName", "Tunnel Name", null);
		addColumn(TrafficReportDto::getIdentifier, "identifier", "Identifier", null);
		addColumn(TrafficReportDto::getNodeName, "nodeName", "Node Name", null);
		addColumn(TrafficReportDto::getNodeType, "nodeType", "Node Type", null);
		addColumn(TrafficReportDto::getCapacity, "capacity", "Capacity", null);
		addColumn(TrafficReportDto::getStartNode, "startNode", "Start Node", null);
		addColumn(TrafficReportDto::getEndNode, "endNode", "End Node", null);
		addColumn(TrafficReportDto::getStartPort, "startPort", "Start Port", null);
		addColumn(TrafficReportDto::getEndPort, "endPort", "End Port", null);
		addColumn(TrafficReportDto::getStartSite, "startSite", "Start Site", null);
		addColumn(TrafficReportDto::getEndSite, "endSite", "End Site", null);
		addColumn(TrafficReportDto::getAffinityId, "affinityId", "Affinity Id", null);
		addColumn(TrafficReportDto::getAffinityName, "affinityName", "Affinity Name", null);
		addColumn(TrafficReportDto::getCustomer, "customer", "Customer", null);
		addColumn(TrafficReportDto::getServiceType, "serviceType", "Service Type", null);
		addColumn(TrafficReportDto::getSiteComment, "siteComment", "Site Comment", null);

		super.setupGrid();
	}

}
