package com.nettom.ace.ucmdb.ui.autoImporter;

import com.nettom.ace.ucmdb.domain.model.autoimporter.AutoImporterReport;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public abstract class AutoImporterBaseTab extends VerticalLayout {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6614420911790981134L;
	protected AutoImporterReport report;

	public void setReport(AutoImporterReport report) {
		this.report = report;
		refresh();
	}

	protected abstract void refresh();
}