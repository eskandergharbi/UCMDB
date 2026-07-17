package com.nettom.ace.ucmdb.ui.autoImporter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.autoimporter.ErrorAlarm;
import com.nettom.ace.ucmdb.domain.model.autoimporter.QErrorAlarm;
import com.nettom.ace.ucmdb.domain.service.autoImporter.ErrorAlarmService;
import com.vaadin.flow.component.charts.Chart;
import com.vaadin.flow.component.charts.model.ChartType;
import com.vaadin.flow.component.charts.model.Configuration;
import com.vaadin.flow.component.charts.model.DataSeries;
import com.vaadin.flow.component.charts.model.DataSeriesItem;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class AutoImporterErrorsPieChartTab extends AutoImporterBaseTab {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4066366822214351689L;
	private final ErrorAlarmService errorAlarmService;
	private final Chart pieChart = new Chart(ChartType.PIE);

	public AutoImporterErrorsPieChartTab(ErrorAlarmService errorAlarmService) {
		this.errorAlarmService = errorAlarmService;

		setSizeFull();

		VerticalLayout layout = new VerticalLayout();
		layout.setSizeFull();
		layout.setPadding(false);
		layout.setSpacing(false);

		H3 title = new H3(getTranslation("ucmdb.view.auto-importer-errors-pie-chart-tab.title"));
		HorizontalLayout titleLayout = new HorizontalLayout(title);
		titleLayout.setWidthFull();
		titleLayout.setJustifyContentMode(JustifyContentMode.CENTER);
		layout.add(titleLayout, pieChart);

		pieChart.setSizeFull();
		add(layout);
	}

	@Override
	protected void refresh() {
		if (report == null) {
			pieChart.setVisible(false);
			return;
		} else {
			pieChart.setVisible(true);
		}

		List<ErrorAlarm> alarms = errorAlarmService
				.findAnyMatching(QErrorAlarm.errorAlarm.autoImporterReportId.eq(report.getId()));

		Map<String, Integer> counts = new LinkedHashMap<>();
		for (ErrorAlarm alarm : alarms) {
			String neType = alarm.getNeType() != null ? alarm.getNeType()
					: getTranslation("ucmdb.view.auto-importer-errors-pie-chart-tab.unknown-ne-type");

			counts.merge(neType, 1, Integer::sum);
		}

		DataSeries series = new DataSeries();
		series.setName("Errors");

		for (Map.Entry<String, Integer> entry : counts.entrySet()) {
			int count = entry.getValue();

			DataSeriesItem item = new DataSeriesItem(entry.getKey(), count);
			series.add(item);
		}

		Configuration config = pieChart.getConfiguration();
		config.setSeries(series);

		// Custom label for the chart
		config.getTooltip().setFormatter(
				"function() { " + "  return this.key + ' (' + this.y + ') ' + this.percentage.toFixed(2) + '%';" + "}");
	}

}
