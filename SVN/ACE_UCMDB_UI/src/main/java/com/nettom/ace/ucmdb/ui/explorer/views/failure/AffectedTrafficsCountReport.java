package com.nettom.ace.ucmdb.ui.explorer.views.failure;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.failure.SummaryReportDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

// this is the summary report that counts affected traffics for each type
public class AffectedTrafficsCountReport extends GenericView<SummaryReportDto> {
	/**
	 * 
	 */
	private static final long serialVersionUID = 9114409582916950650L;
	private static final String ELEMENT_TYPE = "Element Type";
	private static final String COUNTER = "Counter";
	private List<SummaryReportDto> summaryReport;

	public AffectedTrafficsCountReport(Collection<SummaryReportDto> summaryReport) {
		this.summaryReport = new ArrayList<SummaryReportDto>();
		this.summaryReport.addAll(summaryReport);
		setSizeFull();
	}

	@Override
	protected List<Expression<?>> getExpression() {
		return Collections.emptyList();
	}

	@Override
	public long count(Predicate... filters) {
		return summaryReport.size();
	}

	@Override
	public List<SummaryReportDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		int start = Math.min((int) pageable.getOffset(), summaryReport.size());
		int end = Math.min(start + pageable.getPageSize(), summaryReport.size());
		return summaryReport.subList(start, end);
	}

	@Override
	public void setupGrid() {
		if (getGrid().getColumns().isEmpty()) {
			addColumn(SummaryReportDto::getNodeType, "nodeType", ELEMENT_TYPE, null);
			addColumn(SummaryReportDto::getAffectedTrafficsCount, "affectedTrafficsCount", COUNTER, null);

			super.setupGrid();
		}
	}
}
