package com.nettom.ace.ucmdb.ui.autoImporter;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.dto.CategoryNode;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ErrorAlarm;
import com.nettom.ace.ucmdb.domain.model.autoimporter.QErrorAlarm;
import com.nettom.ace.ucmdb.domain.service.autoImporter.ErrorAlarmService;
import com.vaadin.flow.component.treegrid.TreeGrid;

public class AutoImporterErrorsDataminingTab extends AutoImporterBaseTab {

	private static final long serialVersionUID = 6803805543409201318L;

	private final TreeGrid<CategoryNode> treeGrid = new TreeGrid<>();
	private final ErrorAlarmService errorAlarmService;

	public AutoImporterErrorsDataminingTab(ErrorAlarmService errorAlarmService) {
		this.errorAlarmService = errorAlarmService;

		setSizeFull();
		setupGrid();
		add(treeGrid);
	}

	private void setupGrid() {
		treeGrid.addHierarchyColumn(CategoryNode::getName)
				.setHeader(getTranslation("ucmdb.view.auto-importer-errors-datamining-tab.category"));

		treeGrid.addColumn(CategoryNode::getCount)
				.setHeader(getTranslation("ucmdb.view.auto-importer-errors-datamining-tab.count-of-category"));

		treeGrid.setSizeFull();
	}

	@Override
	protected void refresh() {
		if (report == null) {
			treeGrid.setItems();
			return;
		}

		List<ErrorAlarm> alarms = errorAlarmService
				.findAnyMatching(QErrorAlarm.errorAlarm.autoImporterReportId.eq(report.getId()));

		Map<String, CategoryNode> tree = new LinkedHashMap<>();

		for (ErrorAlarm alarm : alarms) {

			final String neType = alarm.getNeType() != null ? alarm.getNeType()
					: getTranslation("ucmdb.view.auto-importer-errors-datamining-tab.unknown-ne-type");

			final String category = alarm.getCategory() != null ? alarm.getCategory()
					: getTranslation("ucmdb.view.auto-importer-errors-datamining-tab.unknown-category");

			CategoryNode parentNode = tree.computeIfAbsent(neType, k -> new CategoryNode(k, 0));

			parentNode.incrementCount(1);

			CategoryNode childNode = parentNode.getChildren().stream().filter(c -> c.getName().equals(category))
					.findFirst().orElse(null);

			if (childNode == null) {
				childNode = new CategoryNode(category, 1);
				parentNode.addChild(childNode);
			} else {
				childNode.incrementCount(1);
			}
		}

		treeGrid.setItems(tree.values(), CategoryNode::getChildren);
	}
}
