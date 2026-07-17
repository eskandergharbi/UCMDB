package com.nettom.ace.ucmdb.ui.explorer.views.failure;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.failure.NodeImpactDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class NodeImpactReport extends GenericView<NodeImpactDto> {
	/**
	 * 
	 */
	private static final long serialVersionUID = -6712213748927710951L;
	private List<NodeImpactDto> nodeImpactList;

	public NodeImpactReport(Collection<NodeImpactDto> nodeImpactList) {
		this.nodeImpactList = new ArrayList<NodeImpactDto>();
		this.nodeImpactList.addAll(nodeImpactList);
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
		return nodeImpactList.size();
	}

	@Override
	public List<NodeImpactDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		int start = Math.min((int) pageable.getOffset(), nodeImpactList.size());
		int end = Math.min(start + pageable.getPageSize(), nodeImpactList.size());
		return nodeImpactList.subList(start, end);
	}

	@Override
	public void setupGrid() {
		if (getGrid().getColumns().isEmpty()) {
			addColumn(NodeImpactDto::getNodeName, "nodeName", "Traffic Node Name", null);
			addColumn(NodeImpactDto::getNodeType, "nodeType", "Traffic Type", null);
			addColumn(NodeImpactDto::getNodeSite, "nodeSite", "Traffic Node Site", null);

			super.setupGrid();
		}
	}
}
