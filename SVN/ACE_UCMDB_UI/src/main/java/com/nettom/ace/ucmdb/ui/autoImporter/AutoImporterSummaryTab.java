package com.nettom.ace.ucmdb.ui.autoImporter;

import java.util.Collection;

import com.nettom.ace.ucmdb.domain.dto.ErrorSummaryRow;
import com.nettom.ace.ucmdb.domain.model.autoimporter.AutoImporterReport;
import com.nettom.ace.ucmdb.domain.service.autoImporter.ErrorAlarmService;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.provider.ListDataProvider;

public class AutoImporterSummaryTab extends AutoImporterBaseTab {

	private static final long serialVersionUID = 6094746769312381743L;

	private final AutoImporterSummaryGrid summaryGrid;

	private final Span totalAddedCard = new Span();
	private final Span totalMismatchedCard = new Span();
	private final Span totalErrorsCard = new Span();
	private final Span totalWarningsCard = new Span();

	private final FlexLayout cardsLayout = new FlexLayout();

	public AutoImporterSummaryTab(ErrorAlarmService errorAlarmService) {
		summaryGrid = new AutoImporterSummaryGrid(errorAlarmService);
		setSizeFull();

		setupCards();

		VerticalLayout layout = new VerticalLayout();
		layout.setSizeFull();
		layout.setPadding(false);
		layout.setSpacing(true);

		layout.add(cardsLayout, summaryGrid);
		add(layout);
	}

	private void setupCards() {
		cardsLayout.setWidthFull();
		cardsLayout.setFlexWrap(FlexLayout.FlexWrap.WRAP);

		cardsLayout.getStyle().set("gap", "16px");

		cardsLayout.add(
				createCard(getTranslation("ucmdb.view.auto-importer-summary-tab.total-errors"), totalErrorsCard, "red"),
				createCard(getTranslation("ucmdb.view.auto-importer-summary-tab.total-warnings"), totalWarningsCard,
						"orange"),
				createCard(getTranslation("ucmdb.view.auto-importer-summary-tab.total-added"), totalAddedCard, "green"),
				createCard(getTranslation("ucmdb.view.auto-importer-summary-tab.total-mismatched"), totalMismatchedCard,
						"black"));
	}

	private Div createCard(String title, Span valueSpan, String color) {
		Div card = new Div();
		card.getStyle().set("border", "1px solid #ccc");
		card.getStyle().set("border-radius", "8px");
		card.getStyle().set("padding", "16px");
		card.getStyle().set("margin-right", "16px");
		card.getStyle().set("flex", "1 1 150px");
		card.getStyle().set("background-color", "#f9f9f9");

		H3 h3 = new H3(title);
		valueSpan.getStyle().set("color", color);
		valueSpan.getStyle().set("font-size", "20px");
		valueSpan.getStyle().set("font-weight", "bold");

		card.add(h3, valueSpan);
		return card;
	}

	@Override
	protected void refresh() {
		if (report == null)
			return;

		summaryGrid.setReportId(report.getId());
		@SuppressWarnings("unchecked")
		ListDataProvider<ErrorSummaryRow> dataProvider = (ListDataProvider<ErrorSummaryRow>) summaryGrid.getGrid()
				.getDataProvider();

		Collection<ErrorSummaryRow> items = dataProvider.getItems();

		int totalAdded = (int) items.stream().mapToLong(r -> r.getTotalAdded()).sum();

		int totalMismatched = (int) items.stream().mapToLong(r -> r.getTotalMismatching()).sum();

		int totalErrors = (int) items.stream().mapToLong(r -> r.getTotalErrors()).sum();

		int totalWarnings = (int) items.stream().mapToLong(r -> r.getTotalWarnings()).sum();

		totalAddedCard.setText(String.valueOf(totalAdded));
		totalMismatchedCard.setText(String.valueOf(totalMismatched));
		totalErrorsCard.setText(String.valueOf(totalErrors));
		totalWarningsCard.setText(String.valueOf(totalWarnings));
	}

	@Override
	public void setReport(AutoImporterReport report) {
		super.setReport(report);
		refresh();
	}
}
