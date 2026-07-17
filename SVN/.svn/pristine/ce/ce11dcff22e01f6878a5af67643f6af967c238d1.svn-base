package com.nettom.ace.ucmdb.ui.autoImporter;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.autoimporter.AutoImporterReport;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ErrorAlarm;
import com.nettom.ace.ucmdb.domain.model.autoimporter.QErrorAlarm;
import com.nettom.ace.ucmdb.domain.service.autoImporter.ErrorAlarmService;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;

public class AutoImporterAdvancedSearchTab extends GenericView<ErrorAlarm> {

	private static final long serialVersionUID = 1L;
	private final ErrorAlarmService errorAlarmService;
	private AutoImporterReport report;

	public AutoImporterAdvancedSearchTab(ErrorAlarmService errorAlarmService) {
		this.errorAlarmService = errorAlarmService;
		setSizeFull();
	}

	public void setReport(AutoImporterReport report) {
		this.report = report;
		getGrid().getDataProvider().refreshAll();
	}

	@Override
	protected List<Expression<?>> getExpression() {
		QErrorAlarm q = QErrorAlarm.errorAlarm;
		return java.util.Arrays.<Expression<?>>asList(q.elementName, q.type, q.category, q.message, q.manufacturer,
				q.neType, q.occurrenceNb);
	}

	@Override
	public long count(Predicate... filters) {
		if (report == null)
			return 0;

		QErrorAlarm q = QErrorAlarm.errorAlarm;
		BooleanExpression predicate = q.autoImporterReportId.eq(report.getId());

		if (filters != null) {
			for (Predicate f : filters) {
				predicate = predicate.and(f);
			}
		}

		List<ErrorAlarm> alarms = errorAlarmService.findAnyMatching(predicate);
		return alarms.size();
	}

	@Override
	public List<ErrorAlarm> fetch(List<Expression<?>> projection, org.springframework.data.domain.Pageable pageable,
			Predicate... filters) {
		if (report == null)
			return java.util.Collections.emptyList();

		QErrorAlarm q = QErrorAlarm.errorAlarm;
		BooleanExpression predicate = q.autoImporterReportId.eq(report.getId());

		if (filters != null) {
			for (Predicate f : filters) {
				predicate = predicate.and(f);
			}
		}

		int offset = (pageable != null) ? (int) pageable.getOffset() : 0;
		int limit = (pageable != null) ? pageable.getPageSize() : Integer.MAX_VALUE;

		return errorAlarmService.findAnyMatching(offset, limit, org.springframework.data.domain.Sort.unsorted(),
				predicate);
	}

	@Override
	protected void setupGrid() {
		Grid<ErrorAlarm> g = getGrid();

		g.removeAllColumns();

		addColumn(ErrorAlarm::getType, "type", getTranslation("ucmdb.view.auto-importer.error-type"),
				QErrorAlarm.errorAlarm.type);
		addColumn(ErrorAlarm::getElementName, "elementName", getTranslation("ucmdb.view.auto-importer.element-name"),
				QErrorAlarm.errorAlarm.elementName);
		addColumn(ErrorAlarm::getCategory, "category", getTranslation("ucmdb.view.auto-importer.category"),
				QErrorAlarm.errorAlarm.category);
		addColumn(ErrorAlarm::getMessage, "message", getTranslation("ucmdb.view.auto-importer.message"),
				QErrorAlarm.errorAlarm.message);
		addColumn(ErrorAlarm::getManufacturer, "additionalInfo",
				getTranslation("ucmdb.view.auto-importer.additional-info"), QErrorAlarm.errorAlarm.additionalInfo);

		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return true;
	}

	protected void addButtons() {
		Button importCsv = new Button(getTranslation("ucmdb.view.auto-importer.import"));
		addToolbarButton(importCsv);
	}
}