package com.nettom.ace.ucmdb.ui.autoImporter;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.dto.ErrorSummaryRow;
import com.nettom.ace.ucmdb.domain.service.autoImporter.ErrorAlarmService;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class AutoImporterSummaryGrid extends VerticalLayout {

	private static final long serialVersionUID = -4265659985228372581L;
	private final ErrorAlarmService errorAlarmService;
	private final Grid<ErrorSummaryRow> grid = new Grid<>(ErrorSummaryRow.class);

	public AutoImporterSummaryGrid(ErrorAlarmService errorAlarmService) {
		this.errorAlarmService = errorAlarmService;

		setSizeFull();
		grid.setSizeFull();

		grid.removeAllColumns();
		grid.addColumn(ErrorSummaryRow::getNeType)
				.setHeader(getTranslation("ucmdb.view.auto-importer-summary-grid.type")).setSortable(true);

		grid.addColumn(ErrorSummaryRow::getTotalAdded)
				.setHeader(getTranslation("ucmdb.view.auto-importer-summary-grid.total-added"));

		grid.addColumn(ErrorSummaryRow::getTotalMismatching)
				.setHeader(getTranslation("ucmdb.view.auto-importer-summary-grid.total-mismatching"));

		grid.addColumn(ErrorSummaryRow::getTotalErrors)
				.setHeader(getTranslation("ucmdb.view.auto-importer-summary-grid.total-errors"));

		grid.addColumn(ErrorSummaryRow::getTotalWarnings)
				.setHeader(getTranslation("ucmdb.view.auto-importer-summary-grid.total-warnings"));

		add(grid);
	}

	public void setReportId(String reportId) {
		if (reportId == null) {
			grid.setItems(new ArrayList<ErrorSummaryRow>());
			return;
		}

		List<ErrorSummaryRow> summary = errorAlarmService.getSummaryForReport(reportId);
		grid.setItems(summary);
	}

	public Grid<ErrorSummaryRow> getGrid() {
		return grid;
	}
}