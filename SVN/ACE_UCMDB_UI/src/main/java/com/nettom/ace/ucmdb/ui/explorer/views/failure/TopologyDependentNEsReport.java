package com.nettom.ace.ucmdb.ui.explorer.views.failure;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.failure.TopologyDependentNEsDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class TopologyDependentNEsReport extends GenericView<TopologyDependentNEsDto> {
	/**
	 * 
	 */
	private static final long serialVersionUID = 256595151192587483L;
	private List<TopologyDependentNEsDto> topologyDependentNEs;

	public TopologyDependentNEsReport(Collection<TopologyDependentNEsDto> topologyDependentNEs) {
		this.topologyDependentNEs = new ArrayList<TopologyDependentNEsDto>();
		this.topologyDependentNEs.addAll(topologyDependentNEs);
		setSizeFull();
	}

	@Override
	protected List<Expression<?>> getExpression() {
		return Collections.emptyList();
	}

	@Override
	public long count(Predicate... filters) {
		return topologyDependentNEs.size();
	}

	@Override
	public List<TopologyDependentNEsDto> fetch(List<Expression<?>> projection, Pageable pageable,
			Predicate... filters) {
		int start = Math.min((int) pageable.getOffset(), topologyDependentNEs.size());
		int end = Math.min(start + pageable.getPageSize(), topologyDependentNEs.size());
		return topologyDependentNEs.subList(start, end);
	}

	@Override
	public void setupGrid() {
		if (getGrid().getColumns().isEmpty()) {
			addColumn(TopologyDependentNEsDto::getResource, "resource", "Resource Type", null);
			addColumn(TopologyDependentNEsDto::getResourceName, "resourceName", "Resource Name", null);
			addColumn(TopologyDependentNEsDto::getNeType, "neType", "NE Type", null);
			addColumn(TopologyDependentNEsDto::getNeModel, "neModel", "NE Model", null);
			addColumn(TopologyDependentNEsDto::getNeName, "neName", "NE Name", null);
			addColumn(TopologyDependentNEsDto::getSiteName, "siteName", "Site Name", null);
			addColumn(TopologyDependentNEsDto::getStatus, "status", "Status", null);

			super.setupGrid();
		}
	}
}
