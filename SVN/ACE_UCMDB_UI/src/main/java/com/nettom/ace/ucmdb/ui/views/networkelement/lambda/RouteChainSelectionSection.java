package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class RouteChainSelectionSection extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	private final String versionId;
	private final String nodeName;

	private ComboBox<InvLambdaRoute> startRouteCombo;
	private Grid<InvLambdaRoute> selectedRoutesGrid;
	private ComboBox<InvLambdaRoute> nextRouteCombo;
	
	private Button addNextButton;
	private Button removeLastButton;
	private Button finishButton;
	private Div chainFlowIndicator;
	private Span statusMessage;

	private final List<InvLambdaRoute> chainedRoutes = new ArrayList<>();
	private String chainEndNodeName;
	private String chainStartNodeName;
	private boolean chainFinished = false;

	private Consumer<RouteChainResult> onChainComplete;

	public RouteChainSelectionSection(String versionId, String nodeName) {
		this.versionId = versionId;
		this.nodeName = nodeName;

		addClassName("route-chain-section");
		setPadding(true);
		setSpacing(true);
		setWidthFull();
		getStyle().set("background", "var(--lumo-contrast-5pct)");
		getStyle().set("border-radius", "var(--lumo-border-radius-m)");

		buildLayout();
		loadStartRoutes();
	}

	private void buildLayout() {
		add(createSectionHeader());
		add(createStartRouteSection());
		add(createChainedRoutesSection());
		add(createChainActions());
	}

	private HorizontalLayout createSectionHeader() {
		HorizontalLayout header = new HorizontalLayout();
		header.setWidthFull();
		header.setAlignItems(FlexComponent.Alignment.CENTER);
		header.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);

		HorizontalLayout titleSection = new HorizontalLayout();
		titleSection.setAlignItems(FlexComponent.Alignment.CENTER);
		titleSection.setSpacing(true);

		Icon routeIcon = VaadinIcon.CONNECT.create();
		routeIcon.setSize("24px");
		routeIcon.setColor("var(--lumo-primary-color)");

		Span title = new Span(getTranslation("ucmdb.view.route.chain.title"));
		title.getStyle().set("font-weight", "600");
		title.getStyle().set("font-size", "var(--lumo-font-size-l)");

		titleSection.add(routeIcon, title);

		statusMessage = new Span();
		statusMessage.getStyle().set("font-size", "var(--lumo-font-size-s)");

		header.add(titleSection, statusMessage);
		return header;
	}

	private VerticalLayout createStartRouteSection() {
		VerticalLayout section = new VerticalLayout();
		section.setPadding(false);
		section.setSpacing(false);

		startRouteCombo = new ComboBox<>(getTranslation("ucmdb.view.route.chain.start"));
		startRouteCombo.setWidthFull();
		startRouteCombo.setPlaceholder(getTranslation("ucmdb.view.route.chain.select.placeholder"));
		startRouteCombo.setItemLabelGenerator(this::formatRouteLabel);
		startRouteCombo.setClearButtonVisible(true);
		startRouteCombo.addValueChangeListener(e -> {
			if (e.isFromClient()) {
				onStartRouteChanged(e.getValue());
			}
		});

		section.add(startRouteCombo);
		return section;
	}

	private VerticalLayout createChainedRoutesSection() {
		VerticalLayout section = new VerticalLayout();
		section.setPadding(false);
		section.setSpacing(true);

		chainFlowIndicator = new Div();
		chainFlowIndicator.setWidthFull();
		chainFlowIndicator.getStyle().set("padding", "var(--lumo-space-s)");
		chainFlowIndicator.getStyle().set("background", "var(--lumo-base-color)");
		chainFlowIndicator.getStyle().set("border-radius", "var(--lumo-border-radius-s)");
		chainFlowIndicator.getStyle().set("min-height", "40px");
		chainFlowIndicator.setVisible(false);

		selectedRoutesGrid = createRoutesGrid();

		section.add(chainFlowIndicator, selectedRoutesGrid);
		return section;
	}

	private Grid<InvLambdaRoute> createRoutesGrid() {
		Grid<InvLambdaRoute> grid = new Grid<>(InvLambdaRoute.class, false);
		grid.setWidthFull();
		grid.setHeight("180px");
		grid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES, GridVariant.LUMO_COMPACT);

		grid.addColumn(new ComponentRenderer<>(route -> {
			int index = chainedRoutes.indexOf(route) + 1;
			Span badge = new Span(String.valueOf(index));
			badge.getStyle()
					.set("background", "var(--lumo-primary-color)")
					.set("color", "white")
					.set("border-radius", "50%")
					.set("width", "24px")
					.set("height", "24px")
					.set("display", "inline-flex")
					.set("align-items", "center")
					.set("justify-content", "center")
					.set("font-size", "var(--lumo-font-size-xs)")
					.set("font-weight", "600");
			return badge;
		})).setHeader("#").setWidth("50px").setFlexGrow(0);

		grid.addColumn(InvLambdaRoute::getName)
				.setHeader(getTranslation("ucmdb.view.route.name"))
				.setFlexGrow(2);

		grid.addColumn(InvLambdaRoute::getStartNodeName)
				.setHeader(getTranslation("ucmdb.view.start.node"))
				.setFlexGrow(1);

		grid.addColumn(InvLambdaRoute::getEndNodeName)
				.setHeader(getTranslation("ucmdb.view.end.node"))
				.setFlexGrow(1);

		grid.addColumn(new ComponentRenderer<>(route -> {
			String direction = getRouteDirection(route);
			Icon icon = direction.equals("forward") ? VaadinIcon.ARROW_RIGHT.create() : VaadinIcon.ARROW_LEFT.create();
			icon.setSize("16px");
			icon.setColor("var(--lumo-secondary-text-color)");
			return icon;
		})).setHeader("").setWidth("50px").setFlexGrow(0);

		return grid;
	}

	private String getRouteDirection(InvLambdaRoute route) {
		int index = chainedRoutes.indexOf(route);
		if (index == 0) {
			return nodeName.equals(route.getEndNodeName()) ? "backward" : "forward";
		}
		String prevEnd = getEffectiveEndNode(index - 1);
		return route.getStartNodeName().equals(prevEnd) ? "forward" : "backward";
	}

	private HorizontalLayout createChainActions() {
		HorizontalLayout layout = new HorizontalLayout();
		layout.setWidthFull();
		layout.setSpacing(true);
		layout.setAlignItems(FlexComponent.Alignment.END);

		nextRouteCombo = new ComboBox<>(getTranslation("ucmdb.view.route.chain.next"));
		nextRouteCombo.setItemLabelGenerator(this::formatRouteLabel);
		nextRouteCombo.setPlaceholder(getTranslation("ucmdb.view.route.chain.next.placeholder"));
		nextRouteCombo.setWidth("350px");
		nextRouteCombo.setEnabled(false);
		nextRouteCombo.setClearButtonVisible(true);
		nextRouteCombo.addValueChangeListener(e -> updateAddButtonState());

		addNextButton = new Button(getTranslation("ucmdb.view.route.chain.add"), VaadinIcon.PLUS.create());
		addNextButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_SMALL);
		addNextButton.setEnabled(false);
		addNextButton.addClickListener(e -> onAddNextRoute());

		removeLastButton = new Button(getTranslation("ucmdb.view.route.chain.remove"), VaadinIcon.MINUS.create());
		removeLastButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
		removeLastButton.setEnabled(false);
		removeLastButton.addClickListener(e -> onRemoveLast());

		finishButton = new Button(getTranslation("ucmdb.view.route.chain.finish"), VaadinIcon.CHECK.create());
		finishButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_SMALL);
		finishButton.setEnabled(false);
		finishButton.addClickListener(e -> onFinishSelection());

		Div spacer = new Div();
		spacer.getStyle().set("flex-grow", "1");

		layout.add(nextRouteCombo, addNextButton, spacer, removeLastButton, finishButton);
		return layout;
	}

	private void loadStartRoutes() {
		if (nodeName == null || versionId == null) {
			return;
		}

		List<InvLambdaRoute> routes = UcmdbServices.getInstance()
				.getInvLambdaRouteService()
				.findByNodeNameAndVersionId(nodeName, versionId);

		startRouteCombo.setItems(routes);

		if (routes.isEmpty()) {
			setStatusMessage(getTranslation("ucmdb.view.route.chain.no.routes"), "warning");
		}
	}

	private void onStartRouteChanged(InvLambdaRoute route) {
		chainedRoutes.clear();
		chainFinished = false;
		clearStatusMessage();

		if (route == null) {
			chainStartNodeName = null;
			chainEndNodeName = null;
			updateUIState();
			return;
		}

		chainedRoutes.add(route);
		updateChainEndpoints(route);
		updateUIState();
		loadNextRoutes();
	}

	private void updateChainEndpoints(InvLambdaRoute firstRoute) {
		if (nodeName.equals(firstRoute.getEndNodeName())) {
			chainStartNodeName = firstRoute.getEndNodeName();
			chainEndNodeName = firstRoute.getStartNodeName();
		} else {
			chainStartNodeName = firstRoute.getStartNodeName();
			chainEndNodeName = firstRoute.getEndNodeName();
		}
	}

	private void loadNextRoutes() {
		if (chainEndNodeName == null) {
			nextRouteCombo.setItems();
			return;
		}

		List<String> excludeIds = chainedRoutes.stream()
				.map(InvLambdaRoute::getId)
				.collect(Collectors.toList());

		List<InvLambdaRoute> connectableRoutes = UcmdbServices.getInstance()
				.getInvLambdaRouteService()
				.findConnectableRoutes(chainEndNodeName, versionId, new java.util.HashSet<>(excludeIds));

		nextRouteCombo.setItems(connectableRoutes);

		if (connectableRoutes.isEmpty() && !chainFinished) {
			setStatusMessage(getTranslation("ucmdb.view.route.chain.no.connectable"), "info");
		}
	}

	private void onAddNextRoute() {
		InvLambdaRoute nextRoute = nextRouteCombo.getValue();
		if (nextRoute == null) {
			return;
		}

		chainedRoutes.add(nextRoute);
		chainEndNodeName = nextRoute.getStartNodeName().equals(chainEndNodeName)
				? nextRoute.getEndNodeName()
				: nextRoute.getStartNodeName();

		nextRouteCombo.clear();
		clearStatusMessage();
		updateUIState();
		loadNextRoutes();
	}

	private void onRemoveLast() {
		if (chainedRoutes.size() <= 1) {
			return;
		}

		chainedRoutes.remove(chainedRoutes.size() - 1);
		chainEndNodeName = getEffectiveEndNode(chainedRoutes.size() - 1);

		clearStatusMessage();
		updateUIState();
		loadNextRoutes();
	}

	private String getEffectiveEndNode(int index) {
		if (index < 0 || index >= chainedRoutes.size()) {
			return null;
		}

		InvLambdaRoute route = chainedRoutes.get(index);

		if (index == 0) {
			return nodeName.equals(route.getEndNodeName())
					? route.getStartNodeName()
					: route.getEndNodeName();
		}

		String prevEnd = getEffectiveEndNode(index - 1);
		return route.getStartNodeName().equals(prevEnd)
				? route.getEndNodeName()
				: route.getStartNodeName();
	}

	private void onFinishSelection() {
		chainFinished = true;
		updateUIState();
		setStatusMessage(getTranslation("ucmdb.view.route.chain.completed"), "success");

		if (onChainComplete != null) {
			onChainComplete.accept(buildChainResult());
		}
	}

	private void updateUIState() {
		selectedRoutesGrid.setItems(chainedRoutes);
		updateChainFlowIndicator();
		updateButtonStates();
	}

	private void updateChainFlowIndicator() {
		chainFlowIndicator.removeAll();

		if (chainedRoutes.isEmpty()) {
			chainFlowIndicator.setVisible(false);
			return;
		}

		chainFlowIndicator.setVisible(true);

		HorizontalLayout flow = new HorizontalLayout();
		flow.setAlignItems(FlexComponent.Alignment.CENTER);
		flow.setSpacing(false);
		flow.getStyle().set("flex-wrap", "wrap");
		flow.getStyle().set("gap", "var(--lumo-space-xs)");

		Span startNode = createNodeBadge(chainStartNodeName, true);
		flow.add(startNode);

		for (int i = 0; i < chainedRoutes.size(); i++) {
			InvLambdaRoute route = chainedRoutes.get(i);

			Icon arrow = VaadinIcon.ARROW_RIGHT.create();
			arrow.setSize("14px");
			arrow.setColor("var(--lumo-secondary-text-color)");
			flow.add(arrow);

			Span routeBadge = createRouteBadge(route.getName());
			flow.add(routeBadge);

			arrow = VaadinIcon.ARROW_RIGHT.create();
			arrow.setSize("14px");
			arrow.setColor("var(--lumo-secondary-text-color)");
			flow.add(arrow);

			String nextNode = (i == chainedRoutes.size() - 1) ? chainEndNodeName : getEffectiveEndNode(i);
			boolean isEnd = (i == chainedRoutes.size() - 1);
			Span nodeBadge = createNodeBadge(nextNode, isEnd);
			flow.add(nodeBadge);
		}

		chainFlowIndicator.add(flow);
	}

	private Span createNodeBadge(String nodeName, boolean isEndpoint) {
		Span badge = new Span(nodeName);
		badge.getStyle()
				.set("padding", "2px 8px")
				.set("border-radius", "var(--lumo-border-radius-s)")
				.set("font-size", "var(--lumo-font-size-xs)")
				.set("font-weight", "500");

		if (isEndpoint) {
			badge.getStyle()
					.set("background", "var(--lumo-primary-color-10pct)")
					.set("color", "var(--lumo-primary-text-color)")
					.set("border", "1px solid var(--lumo-primary-color)");
		} else {
			badge.getStyle()
					.set("background", "var(--lumo-contrast-10pct)")
					.set("color", "var(--lumo-secondary-text-color)");
		}
		return badge;
	}

	private Span createRouteBadge(String routeName) {
		Span badge = new Span(routeName);
		badge.getStyle()
				.set("padding", "2px 8px")
				.set("border-radius", "var(--lumo-border-radius-s)")
				.set("font-size", "var(--lumo-font-size-xs)")
				.set("background", "var(--lumo-success-color-10pct)")
				.set("color", "var(--lumo-success-text-color)");
		return badge;
	}

	private void updateButtonStates() {
		boolean hasRoutes = !chainedRoutes.isEmpty();
		boolean canModify = hasRoutes && !chainFinished;

		startRouteCombo.setEnabled(!chainFinished);
		nextRouteCombo.setEnabled(canModify);
		removeLastButton.setEnabled(chainedRoutes.size() > 1 && !chainFinished);
		finishButton.setEnabled(hasRoutes && !chainFinished);
		updateAddButtonState();
	}

	private void updateAddButtonState() {
		boolean canAdd = !chainedRoutes.isEmpty() && !chainFinished && nextRouteCombo.getValue() != null;
		addNextButton.setEnabled(canAdd);
	}

	private void setStatusMessage(String message, String type) {
		statusMessage.setText(message);
		statusMessage.getStyle().remove("color");

		switch (type) {
			case "success":
				statusMessage.getStyle().set("color", "var(--lumo-success-text-color)");
				break;
			case "warning":
				statusMessage.getStyle().set("color", "var(--lumo-warning-text-color)");
				break;
			case "error":
				statusMessage.getStyle().set("color", "var(--lumo-error-text-color)");
				break;
			default:
				statusMessage.getStyle().set("color", "var(--lumo-secondary-text-color)");
		}
	}

	private void clearStatusMessage() {
		statusMessage.setText("");
	}

	public void setOnChainComplete(Consumer<RouteChainResult> callback) {
		this.onChainComplete = callback;
	}

	public RouteChainResult getChainResult() {
		return chainedRoutes.isEmpty() ? null : buildChainResult();
	}

	private RouteChainResult buildChainResult() {
		return new RouteChainResult(chainedRoutes, chainStartNodeName, chainEndNodeName);
	}

    public void clear() {
		chainedRoutes.clear();
		chainStartNodeName = null;
		chainEndNodeName = null;
		chainFinished = false;
		startRouteCombo.clear();
		nextRouteCombo.clear();
		selectedRoutesGrid.setItems();
		chainFlowIndicator.removeAll();
		chainFlowIndicator.setVisible(false);
		clearStatusMessage();
		updateButtonStates();
	}

	public void setRoutesFromIds(String colonSeparatedIds) {
		if (colonSeparatedIds == null || colonSeparatedIds.isEmpty()) {
			return;
		}

		chainedRoutes.clear();

		for (String id : colonSeparatedIds.split(":")) {
			String trimmedId = id.trim();
			if (trimmedId.isEmpty()) {
				continue;
			}

			InvLambdaRoute route = UcmdbServices.getInstance()
					.getInvLambdaRouteService()
					.findByIdAndVersionId(trimmedId, versionId);

			if (route != null) {
				chainedRoutes.add(route);
			}
		}

		if (chainedRoutes.isEmpty()) {
			return;
		}

		InvLambdaRoute firstRoute = chainedRoutes.get(0);
		chainStartNodeName = nodeName.equals(firstRoute.getEndNodeName())
				? firstRoute.getEndNodeName()
				: firstRoute.getStartNodeName();
		chainEndNodeName = getEffectiveEndNode(chainedRoutes.size() - 1);

		startRouteCombo.setValue(firstRoute);
		chainFinished = true;
		updateUIState();
		loadNextRoutes();
	}

	private String formatRouteLabel(InvLambdaRoute route) {
		if (route == null) {
			return "";
		}
		return String.format("%s (%s → %s)", route.getName(), route.getStartNodeName(), route.getEndNodeName());
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
}
