package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRouteHop;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.renderer.ComponentRenderer;

public class LambdaRouteHopsDetailsComponent extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	private final List<InvLambdaRouteHop> routeHops;

	public LambdaRouteHopsDetailsComponent(List<InvLambdaRouteHop> routeHops) {
		this.routeHops = routeHops;
		initializeLayout();
		buildGrid();
		buildDiagram();
	}

	private void initializeLayout() {
		setPadding(false);
		setSpacing(false);
		setWidthFull();
		setHeightFull();
		getStyle().set("background-color", "var(--lumo-base-color)").set("overflow-x", "hidden");

		injectRedCellStyles();
	}

	private void injectRedCellStyles() {
		UI.getCurrent().getPage().executeJs(
			"const style = document.createElement('style');" +
			"style.textContent = '.red-cell { background-color: #ffcccc !important; padding: 8px; }';" +
			"if (!document.head.querySelector('style[data-red-cell-style]')) {" +
			"  style.setAttribute('data-red-cell-style', 'true');" +
			"  document.head.appendChild(style);" +
			"}"
		);
	}

	private void buildGrid() {
		add(createSectionTitle(getTranslation("lambda.route.hops.details")));

		Grid<InvLambdaRouteHop> grid = new Grid<>(InvLambdaRouteHop.class, false);
		grid.setWidthFull();
		grid.setHeight("400px");

		grid.addColumn(hop -> getValueOrEmpty(hop.getLinkId())).setHeader(getTranslation("lambda.route.hop.link.id"))
				.setAutoWidth(true);

		grid.addColumn(new ComponentRenderer<>(hop -> {
			Span span = new Span(hop.getNode1() != null ? hop.getNode1() : "");
			if (routeHops.indexOf(hop) == 0) {
				span.addClassName("red-cell");
			}
			return span;
		})).setHeader(getTranslation("lambda.route.hop.node1"))
				.setAutoWidth(true);

		grid.addColumn(new ComponentRenderer<>(hop -> {
			Span span = new Span(hop.getNode2() != null ? hop.getNode2() : "");
			if (!routeHops.isEmpty() && routeHops.indexOf(hop) == routeHops.size() - 1) {
				span.addClassName("red-cell");
			}
			return span;
		})).setHeader(getTranslation("lambda.route.hop.node2"))
				.setAutoWidth(true);

		grid.addColumn(InvLambdaRouteHop::getStartSiteName).setHeader(getTranslation("lambda.route.hop.site1"))
				.setAutoWidth(true);

		grid.addColumn(InvLambdaRouteHop::getEndSiteName).setHeader(getTranslation("lambda.route.hop.site2"))
				.setAutoWidth(true);

		grid.addColumn(hop -> getValueOrEmpty(hop.getLinkName()))
				.setHeader(getTranslation("lambda.route.hop.link.name")).setAutoWidth(true);

		grid.addColumn(hop -> getValueOrEmpty(hop.getSlot1())).setHeader(getTranslation("lambda.route.hop.slot1"))
				.setAutoWidth(true).setFlexGrow(0);

		grid.addColumn(hop -> getValueOrEmpty(hop.getSlot2())).setHeader(getTranslation("lambda.route.hop.slot2"))
				.setAutoWidth(true).setFlexGrow(0);

		grid.addColumn(hop -> getValueOrEmpty(hop.getBoard1())).setHeader(getTranslation("lambda.route.hop.board1"))
				.setAutoWidth(true);

		grid.addColumn(hop -> getValueOrEmpty(hop.getBoard2())).setHeader(getTranslation("lambda.route.hop.board2"))
				.setAutoWidth(true);

		grid.addColumn(hop -> getValueOrEmpty(hop.getNodeInterface1()))
				.setHeader(getTranslation("lambda.route.hop.interface1")).setAutoWidth(true);

		grid.addColumn(hop -> getValueOrEmpty(hop.getNodeInterface2()))
				.setHeader(getTranslation("lambda.route.hop.interface2")).setAutoWidth(true);

		grid.addColumn(hop -> Boolean.TRUE.equals(hop.getIsHopDefected()) ? getTranslation("common.yes")
				: getTranslation("common.no")).setHeader(getTranslation("lambda.route.hop.defected")).setAutoWidth(true)
				.setFlexGrow(0);

		grid.setItems(routeHops);
		grid.getStyle().set("margin", "0 1rem 1rem 1rem");

		add(grid);
	}

	private H4 createSectionTitle(String text) {
		H4 title = new H4(text);
		title.getStyle().set("margin", "1rem 1rem 0.5rem 1rem").set("padding", "0").set("color",
				"var(--lumo-primary-text-color)");
		return title;
	}

	private String getValueOrEmpty(Object value) {
		return value != null ? value.toString() : "";
	}

	private void buildDiagram() {
		add(createSectionTitle(getTranslation("lambda.route.path.visualization")));

		LambdaRouteDiagramComponent diagramPanel = new LambdaRouteDiagramComponent(routeHops);
		diagramPanel.setHeight("250px");
		diagramPanel.getStyle().set("margin", "0 0 1rem 0").set("border-top", "1px solid var(--lumo-contrast-10pct)")
				.set("border-bottom", "1px solid var(--lumo-contrast-10pct)").set("background-color", "white");
		add(diagramPanel);
	}

	private String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation("ucmdb.view." + key, UI.getCurrent().getLocale());
	}
}
