package com.nettom.ace.ucmdb.ui.autoImporter;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.autoimporter.AutoImportCountKQI;
import com.nettom.ace.ucmdb.domain.model.autoimporter.QAutoImportCountKQI;
import com.nettom.ace.ucmdb.domain.service.autoImporter.AutoImportCountKQIService;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.grid.Grid;

public class AutoImporterCountReportTab extends GenericView<AutoImportCountKQI> {

	private static final long serialVersionUID = -129087408019592817L;
	private final AutoImportCountKQIService service;
	private String reportId;

	public AutoImporterCountReportTab(AutoImportCountKQIService service) {
		this.service = service;
		setSizeFull();
	}

	public void setReportId(String reportId) {
		this.reportId = reportId;
		getGrid().getDataProvider().refreshAll();
	}

	@Override
	protected List<Expression<?>> getExpression() {
		QAutoImportCountKQI q = QAutoImportCountKQI.autoImportCountKQI;
		return Arrays.<Expression<?>>asList(q.kqi, q.vendor, q.domain, q.category, q.neType, q.dumpsCount, q.xmlCount,
				q.nepCount);
	}

	@Override
	public long count(Predicate... filters) {
		if (reportId == null)
			return 0;

		BooleanExpression predicate = QAutoImportCountKQI.autoImportCountKQI.autoImporterReportId.eq(reportId);

		if (filters != null) {
			for (Predicate f : filters) {
				if (f instanceof BooleanExpression) {
					predicate = predicate.and((BooleanExpression) f);
				}
			}
		}

		return service.findAnyMatching(predicate).size();
	}

	@Override
	public List<AutoImportCountKQI> fetch(List<Expression<?>> projection,
			org.springframework.data.domain.Pageable pageable, Predicate... filters) {
		if (reportId == null)
			return Collections.emptyList();

		BooleanExpression predicate = QAutoImportCountKQI.autoImportCountKQI.autoImporterReportId.eq(reportId);

		if (filters != null) {
			for (Predicate f : filters) {
				if (f instanceof BooleanExpression) {
					predicate = predicate.and((BooleanExpression) f);
				}
			}
		}

		int offset = (pageable != null) ? (int) pageable.getOffset() : 0;
		int limit = (pageable != null) ? pageable.getPageSize() : Integer.MAX_VALUE;

		return service.findAnyMatching(offset, limit, org.springframework.data.domain.Sort.unsorted(), predicate);
	}

	@Override
	protected void setupGrid() {
		Grid<AutoImportCountKQI> g = getGrid();
		g.removeAllColumns();

		addColumn(AutoImportCountKQI::getKqi, "kqi", getTranslation("ucmdb.view.auto-importer-count-report-tab.kqi"),
				QAutoImportCountKQI.autoImportCountKQI.kqi);
		addColumn(AutoImportCountKQI::getVendor, "vendor",
				getTranslation("ucmdb.view.auto-importer-count-report-tab.vendor"),
				QAutoImportCountKQI.autoImportCountKQI.vendor);
		addColumn(AutoImportCountKQI::getDomain, "domain",
				getTranslation("ucmdb.view.auto-importer-count-report-tab.domain"),
				QAutoImportCountKQI.autoImportCountKQI.domain);
		addColumn(AutoImportCountKQI::getCategory, "category",
				getTranslation("ucmdb.view.auto-importer-count-report-tab.category"),
				QAutoImportCountKQI.autoImportCountKQI.category);
		addColumn(AutoImportCountKQI::getNeType, "neType",
				getTranslation("ucmdb.view.auto-importer-count-report-tab.ne-type"),
				QAutoImportCountKQI.autoImportCountKQI.neType);
		addColumn(AutoImportCountKQI::getDumpsCount, "dumpsCount",
				getTranslation("ucmdb.view.auto-importer-count-report-tab.dumps-count"),
				QAutoImportCountKQI.autoImportCountKQI.dumpsCount);
		addColumn(AutoImportCountKQI::getXmlCount, "xmlCount",
				getTranslation("ucmdb.view.auto-importer-count-report-tab.xml-count"),
				QAutoImportCountKQI.autoImportCountKQI.xmlCount);
		addColumn(AutoImportCountKQI::getNepCount, "nepCount",
				getTranslation("ucmdb.view.auto-importer-count-report-tab.nep-count"),
				QAutoImportCountKQI.autoImportCountKQI.nepCount);

		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return true;
	}
}