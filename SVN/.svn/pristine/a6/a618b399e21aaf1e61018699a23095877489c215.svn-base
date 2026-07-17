package com.nettom.ace.ucmdb.ui.explorer.views.failure;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.failure.ServiceDependentNEsDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class ServiceDependentNEsReport extends GenericView<ServiceDependentNEsDto> {
	/**
	 * 
	 */
	private static final long serialVersionUID = -2871193537278545084L;
	private List<ServiceDependentNEsDto> serviceDependentNEs;

	public ServiceDependentNEsReport(Collection<ServiceDependentNEsDto> serviceDependentNEs) {
		this.serviceDependentNEs = new ArrayList<ServiceDependentNEsDto>();
		this.serviceDependentNEs.addAll(serviceDependentNEs);
		setSizeFull();
	}

	@Override
	protected List<Expression<?>> getExpression() {
		return Collections.emptyList();
	}

	@Override
	public long count(Predicate... filters) {
		return serviceDependentNEs.size();
	}

	@Override
	public List<ServiceDependentNEsDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		int start = Math.min((int) pageable.getOffset(), serviceDependentNEs.size());
		int end = Math.min(start + pageable.getPageSize(), serviceDependentNEs.size());
		return serviceDependentNEs.subList(start, end);
	}

	@Override
	public void setupGrid() {
		if (getGrid().getColumns().isEmpty()) {
			addColumn(ServiceDependentNEsDto::getNeType, "neType", "NE Type", null);
			addColumn(ServiceDependentNEsDto::getNeModel, "neModel", "NE Model", null);
			addColumn(ServiceDependentNEsDto::getNeName, "neName", "NE Name", null);
			addColumn(ServiceDependentNEsDto::getSiteName, "siteName", "Site Name", null);

			super.setupGrid();
		}
	}
}
