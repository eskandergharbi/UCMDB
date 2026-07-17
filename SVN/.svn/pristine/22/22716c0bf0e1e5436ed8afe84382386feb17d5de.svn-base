package com.nettom.ace.ucmdb.ui.autoImporter;

import java.util.HashMap;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.autoimporter.AutoImporterReport;
import com.nettom.ace.ucmdb.domain.model.autoimporter.QAutoImporterReport;
import com.nettom.ace.ucmdb.domain.service.autoImporter.AutoImportCountKQIService;
import com.nettom.ace.ucmdb.domain.service.autoImporter.AutoImporterReportService;
import com.nettom.ace.ucmdb.domain.service.autoImporter.ErrorAlarmService;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.AfterNavigationObserver;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.AUTO_IMPORTER_REPORT_PAGE + "/:reportId", layout = InventoryLayout.class)
public class AutoImporterReportDetailsView extends VerticalLayout implements AfterNavigationObserver {

	private static final long serialVersionUID = 1L;

	private final AutoImporterReportService reportService;
	private final ErrorAlarmService errorAlarmService;
	private final AutoImportCountKQIService autoImportCountKQIService;

	private AutoImporterReport report;

	private final Tabs tabs = new Tabs();
	private final VerticalLayout content = new VerticalLayout();

	private final Map<Tab, Component> tabInstances = new HashMap<>();

	public AutoImporterReportDetailsView(AutoImporterReportService reportService, ErrorAlarmService errorAlarmService,
			AutoImportCountKQIService autoImportCountKQIService) {
		this.reportService = reportService;
		this.errorAlarmService = errorAlarmService;
		this.autoImportCountKQIService = autoImportCountKQIService;
		setSizeFull();
		buildLayout();
	}

	@Override
	public void afterNavigation(AfterNavigationEvent event) {

		String reportId = event.getLocation().getSegments().get(event.getLocation().getSegments().size() - 1);

		report = reportService.findAnyMatching(QAutoImporterReport.autoImporterReport.id.eq(reportId)).stream()
				.findFirst().orElse(null);

		if (report == null)
			return;

		AutoImporterSummaryTab summaryTab = (AutoImporterSummaryTab) tabInstances.get(tabs.getComponentAt(0));
		summaryTab.setReport(report);
		tabs.setSelectedIndex(0);
		showTabContent(tabs.getSelectedTab());
	}

	private void buildLayout() {

		Tab summary = new Tab("Summary");
		Tab advancedSearch = new Tab("Advanced Search");
		Tab errorsDatamining = new Tab("Errors Datamining");
		Tab errorsPieChart = new Tab("Errors PieChart");
		Tab countReport = new Tab("Count Report");

		tabs.add(summary, advancedSearch, errorsDatamining, errorsPieChart, countReport);

		AutoImporterSummaryTab summaryTab = new AutoImporterSummaryTab(errorAlarmService);
		tabInstances.put(summary, summaryTab);

		tabInstances.put(errorsDatamining, new AutoImporterErrorsDataminingTab(errorAlarmService));
		tabInstances.put(errorsPieChart, new AutoImporterErrorsPieChartTab(errorAlarmService));
		tabInstances.put(countReport, null);
		tabInstances.put(advancedSearch, null);

		tabs.addSelectedChangeListener(event -> showTabContent(event.getSelectedTab()));

		content.setSizeFull();
		add(tabs, content);
	}

	private void showTabContent(Tab tab) {

		content.removeAll();
		Component component = tabInstances.get(tab);

		if (component == null && "Advanced Search".equals(tab.getLabel())) {
			AutoImporterAdvancedSearchTab advancedTab = new AutoImporterAdvancedSearchTab(errorAlarmService);
			advancedTab.setReport(report);
			tabInstances.put(tab, advancedTab);
			component = advancedTab;
		}

		if (component instanceof AutoImporterBaseTab) {
			((AutoImporterBaseTab) component).setReport(report);
		}

		if (component == null && "Count Report".equals(tab.getLabel())) {
			AutoImporterCountReportTab countTab = new AutoImporterCountReportTab(autoImportCountKQIService);
			if (report != null && report.getId() != null) {
				countTab.setReportId(report.getId());
			}
			tabInstances.put(tab, countTab);
			component = countTab;
		}

		content.add(component);
	}
}
