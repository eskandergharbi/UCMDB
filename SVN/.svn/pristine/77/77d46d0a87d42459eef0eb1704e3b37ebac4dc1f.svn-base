package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import static com.nettom.ace.ucmdb.ui.UcmdbConstantUtils.getSelectedVersionId;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.DoubleSummaryStatistics;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.gis.support.types.LatLng;
import com.nettom.ace.gis.ui.googlemap.vaadin.components.GMapMarker;
import com.nettom.ace.gis.ui.googlemap.vaadin.components.GMapPolyline;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapEmbededToolbarView;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.GisLambdaHop;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPoint;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility.LambdaDirection;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class LambdaRouteGisComponent extends VerticalLayout {

	private static final long serialVersionUID = 1L;
	private static final int POLYLINE_STROKE_WEIGHT = 3;
	private static final double POLYLINE_STROKE_OPACITY = 0.8;
	private static final String WDM_MARKER_TEMPLATE = "<b>%s</b><br/>WDM ID: %s<br/>Link: %s";
	private static final String WDM_MARKER_NO_LINK_TEMPLATE = "<b>%s</b><br/>WDM ID: %s";
	private static final String WDM_ICON_URL = "images/wdm_20_16.png";

	private final GMapOverlay googleMapOverlay;
	private final List<GMapMarker> markers = new ArrayList<>();
	private final List<GMapPolyline> polylines = new ArrayList<>();
	private final String elementId;
	private final String versionId;

	private ComboBox<RouteDisplayType> routeTypeSelector;
	private boolean hasSpareRoute;
	private Map<LambdaDirection, List<GisLambdaHop>> hopsByDirection = Collections.emptyMap();

	public LambdaRouteGisComponent(String elementId, GMapOverlay googleMapOverlay) {
		this.elementId = elementId;
		this.googleMapOverlay = googleMapOverlay;
		this.versionId = getSelectedVersionId();
		checkSpareRouteExists();
		loadData(true, true);
		buildMapView();
	}

	private void checkSpareRouteExists() {
		if (versionId == null || elementId == null) {
			hasSpareRoute = false;
			return;
		}
		hasSpareRoute = UcmdbServices.getInstance()
				.getLambdaRouteGisService()
				.hasSpareRoute(versionId, elementId);
	}

	private void loadData(boolean includeMain, boolean includeSpare) {
		if (versionId == null || elementId == null) {
			hopsByDirection = Collections.emptyMap();
			return;
		}

		List<GisLambdaHop> lambdaHops = UcmdbServices.getInstance()
				.getLambdaRouteGisService()
				.getLambdaRouteGisData(versionId, elementId, includeMain, includeSpare);

		hopsByDirection = lambdaHops.stream()
				.filter(hop -> hop.getDirection() != null)
				.collect(Collectors.groupingBy(GisLambdaHop::getDirection));
	}

	private void buildMapView() {
		setSizeFull();
		setPadding(false);
		setSpacing(false);

		HorizontalLayout toolbar = buildToolbar();
		add(toolbar);

		GMapEmbededToolbarView mapLayout = new GMapEmbededToolbarView(googleMapOverlay);
		mapLayout.setSizeFull();
		googleMapOverlay.setHeightFull();
		googleMapOverlay.getStyle().set("margin", "10px");
		mapLayout.add(googleMapOverlay);
		add(mapLayout);
		setFlexGrow(1, mapLayout);

		googleMapOverlay.addAttachListener(e -> initializeMap());
		applyThemeFromLocalStorage();
	}

	private HorizontalLayout buildToolbar() {
		HorizontalLayout toolbar = new HorizontalLayout();
		toolbar.setWidthFull();
		toolbar.setPadding(true);
		toolbar.setSpacing(true);
		toolbar.getStyle().set("background-color", "var(--lumo-contrast-5pct)");

		routeTypeSelector = new ComboBox<>(getTranslation("ucmdb.view.route.type"));
		routeTypeSelector.setItems(hasSpareRoute
				? Arrays.asList(RouteDisplayType.MAIN, RouteDisplayType.SPARE, RouteDisplayType.MAIN_AND_SPARE)
				: Arrays.asList(RouteDisplayType.MAIN));
		routeTypeSelector.setValue(RouteDisplayType.MAIN);
		routeTypeSelector.setItemLabelGenerator(RouteDisplayType::getLabel);
		routeTypeSelector.addValueChangeListener(e -> onRouteTypeChanged(e.getValue()));

		toolbar.add(routeTypeSelector);
		return toolbar;
	}

	private void onRouteTypeChanged(RouteDisplayType routeType) {
		if (routeType == null) {
			return;
		}
		loadData(routeType.isIncludeMain(), routeType.isIncludeSpare());
		initializeMap();
	}

	private void initializeMap() {
		clearMap();
		if (hopsByDirection.isEmpty()) {
			return;
		}
		renderRoutes();
		centerMap();
	}

	private void clearMap() {
		if (!markers.isEmpty()) {
			googleMapOverlay.clearMarkers(markers.stream());
			markers.clear();
		}
		polylines.clear();
	}

	private void renderRoutes() {
		hopsByDirection.forEach((direction, hops) -> {
			String color = DirectionColor.getColor(direction);
			renderDirectionRoute(hops, color);
		});
		googleMapOverlay.addMarkers(markers);
	}

	private void renderDirectionRoute(List<GisLambdaHop> hops, String color) {
		Set<String> addedNodes = new LinkedHashSet<>();
		List<LatLng> routePoints = new ArrayList<>();

		hops.forEach(hop -> {
			addNodeIfValid(hop.getStartPoint(), hop.getNode1Id(), addedNodes, routePoints, hop.getTrlinkId());
			addNodeIfValid(hop.getEndPoint(), hop.getNode2Id(), addedNodes, routePoints, hop.getTrlinkId());
		});

		if (routePoints.size() >= 2) {
			GMapPolyline polyline = createPolyline(routePoints, color);
			googleMapOverlay.addPolyline(polyline);
			polylines.add(polyline);
		}
	}

	private void addNodeIfValid(LambdaPoint point, String nodeId, Set<String> addedNodes, List<LatLng> routePoints,
			String linkId) {
		if (point == null || point.getX() == null || point.getY() == null || nodeId == null) {
			return;
		}
		LatLng latLng = new LatLng(point.getY(), point.getX());
		routePoints.add(latLng);
		if (addedNodes.add(nodeId)) {
			markers.add(createWdmMarker(nodeId, nodeId, linkId, latLng));
		}
	}

	private GMapMarker createWdmMarker(String nodeName, String nodeObjectId, String linkName, LatLng latLng) {
		String description = buildWdmMarkerDescription(nodeName, nodeObjectId, linkName);
		GMapMarker marker = new GMapMarker(nodeName, description, latLng);
		marker.setIconUrl(WDM_ICON_URL);
		marker.addInfoWindow(description);
		return marker;
	}

	private String buildWdmMarkerDescription(String nodeName, String nodeObjectId, String linkName) {
		String displayId = nodeObjectId != null ? nodeObjectId : nodeName;
		if (linkName != null) {
			return String.format(WDM_MARKER_TEMPLATE, nodeName, displayId, linkName);
		}
		return String.format(WDM_MARKER_NO_LINK_TEMPLATE, nodeName, displayId);
	}

	private GMapPolyline createPolyline(List<LatLng> points, String color) {
		GMapPolyline polyline = new GMapPolyline(points);
		polyline.setStrokeColor(color);
		polyline.setStrokeWeight(POLYLINE_STROKE_WEIGHT);
		polyline.setStrokeOpacity(POLYLINE_STROKE_OPACITY);
		return polyline;
	}

	private void centerMap() {
		List<LatLng> allCoordinates = collectAllCoordinates();
		if (allCoordinates.isEmpty()) {
			return;
		}

		DoubleSummaryStatistics latStats = allCoordinates.stream()
				.mapToDouble(LatLng::getLat)
				.summaryStatistics();
		DoubleSummaryStatistics lngStats = allCoordinates.stream()
				.mapToDouble(LatLng::getLng)
				.summaryStatistics();

		double centerLat = (latStats.getMin() + latStats.getMax()) / 2;
		double centerLng = (lngStats.getMin() + lngStats.getMax()) / 2;

		googleMapOverlay.setCenter(new LatLng(centerLat, centerLng));
		googleMapOverlay.zoomToDefault();
	}

	private List<LatLng> collectAllCoordinates() {
		return hopsByDirection.values().stream()
				.flatMap(List::stream)
				.flatMap(this::extractCoordinates)
				.collect(Collectors.toList());
	}

	private java.util.stream.Stream<LatLng> extractCoordinates(GisLambdaHop hop) {
		List<LatLng> coords = new ArrayList<>(2);
		LambdaPoint startPoint = hop.getStartPoint();
		if (startPoint != null && startPoint.getX() != null && startPoint.getY() != null) {
			coords.add(new LatLng(startPoint.getY(), startPoint.getX()));
		}
		LambdaPoint endPoint = hop.getEndPoint();
		if (endPoint != null && endPoint.getX() != null && endPoint.getY() != null) {
			coords.add(new LatLng(endPoint.getY(), endPoint.getX()));
		}
		return coords.stream();
	}

	private void applyThemeFromLocalStorage() {
		UI.getCurrent().getPage()
				.executeJs("return localStorage.getItem('darkMode') === 'true'")
				.then(result -> googleMapOverlay.setDarkMode(result.asBoolean()));
	}

	private enum DirectionColor {
		Main("#2196F3"),
		Reverse("#4CAF50"),
		Main_Spare("#FF9800"),
		Reverse_Spare("#9C27B0");

		private static final String DEFAULT_COLOR = "#2196F3";
		private final String color;

		DirectionColor(String color) {
			this.color = color;
		}

		static String getColor(LambdaDirection direction) {
			if (direction == null) {
				return DEFAULT_COLOR;
			}
			try {
				return DirectionColor.valueOf(direction.name()).color;
			} catch (IllegalArgumentException e) {
				return DEFAULT_COLOR;
			}
		}
	}

	private enum RouteDisplayType {
		MAIN("Main", true, false),
		SPARE("Spare", false, true),
		MAIN_AND_SPARE("Main & Spare", true, true);

		private final String label;
		private final boolean includeMain;
		private final boolean includeSpare;

		RouteDisplayType(String label, boolean includeMain, boolean includeSpare) {
			this.label = label;
			this.includeMain = includeMain;
			this.includeSpare = includeSpare;
		}

		public String getLabel() {
			return label;
		}

		public boolean isIncludeMain() {
			return includeMain;
		}

		public boolean isIncludeSpare() {
			return includeSpare;
		}
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
}
