package com.nettom.ace.ucmdb.ui.explorer.views.failure;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.failure.TrafficImpactDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class TrafficImpactReport extends GenericView<TrafficImpactDto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1519053073886252033L;
	private List<TrafficImpactDto> affectedTraffics;

	public TrafficImpactReport(Collection<TrafficImpactDto> affectedTraffics) {
		this.affectedTraffics = new ArrayList<TrafficImpactDto>();
		this.affectedTraffics.addAll(affectedTraffics);
		setPadding(false);
		setMargin(false);
		setSizeFull();
	}

	@Override
	protected List<Expression<?>> getExpression() {
		return Collections.emptyList();
	}

	@Override
	public long count(Predicate... filters) {
		return affectedTraffics.size();
	}

	@Override
	public List<TrafficImpactDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		int start = Math.min((int) pageable.getOffset(), affectedTraffics.size());
		int end = Math.min(start + pageable.getPageSize(), affectedTraffics.size());
		return affectedTraffics.subList(start, end);
	}

	@Override
	public void setupGrid() {
		if (getGrid().getColumns().isEmpty()) {
			addColumn(TrafficImpactDto::getFailureCategory, "failureCategory", "Element Type", null);
			addColumn(TrafficImpactDto::getElement, "linkType", "Element", null);
			addColumn(TrafficImpactDto::getNodeType, "nodeType", "Traffic Type", null);
			addColumn(TrafficImpactDto::getNodeSite, "nodeSite", "Traffic Node Site", null);
			addColumn(TrafficImpactDto::getNodeName, "nodeName", "Traffic Node Name", null);
			addColumn(TrafficImpactDto::getTraffic, "traffic", "Traffic", null);
			addColumn(TrafficImpactDto::getFailureLevel, "failureLevel", "Status", null);
			addColumn(TrafficImpactDto::getComments, "comments", "Comments", null);
			super.setupGrid();
		}
	}
}
