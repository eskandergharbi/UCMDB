package com.nettom.ace.ucmdb.ui.page;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.nettom.ace.gis.support.types.LatLng;
import com.nettom.ace.gis.ui.googlemap.vaadin.components.GMapPolyline;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.service.DashboardService;
import com.nettom.ace.ucmdb.ui.MainLayout;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.form.DataService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.router.Route;

@Route(value =AppRouteConstant.DASHBOARD, layout = MainLayout.class)
public class DashboardPage extends VerticalLayout {

	private static final long serialVersionUID = 1381004898141921567L;

	private static final String WIDTH_50 = "50%";

	VerticalLayout mainLayout;
	private DashboardService dashboardService;
	private GMapOverlay googleMapOverlay;
	private HorizontalLayout routingPanelLayout;
	GMapPolyline polyline;

	public DashboardPage(GMapOverlay googleMapOverlay, DashboardService dashboardService) {
		this.dashboardService = dashboardService;
		this.mainLayout = new VerticalLayout();
		this.googleMapOverlay = googleMapOverlay;
		googleMapOverlay.selectLayers("Site");
		mainLayout.setSizeFull();
		add(mainLayout);
		HorizontalLayout siteCharts = new HorizontalLayout();
		siteCharts.setWidthFull();
		VerticalLayout chartsLayout = buildChartsLayout();
		chartsLayout.setWidth(WIDTH_50);

		VerticalLayout mapLayout = getMapComponent(googleMapOverlay);
		mapLayout.setWidth(WIDTH_50);
		siteCharts.add(chartsLayout, mapLayout);

		siteCharts.setHeight("80%");
		mainLayout.add(siteCharts, createRoutingPanel());
		setPadding(false);
		setSpacing(false);
		setSizeFull();
	}

	private VerticalLayout buildChartsLayout() {
		VerticalLayout chartsLayout = new VerticalLayout();
		chartsLayout.getStyle().set("border", "2px solid #E6EAEE");
		Component gridStatus = gridStatus();
		chartsLayout.add(gridStatus);
		return chartsLayout;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private VerticalLayout getMapComponent(GMapOverlay googleMapOverlay) {
		VerticalLayout mapLayout = new VerticalLayout();
		mapLayout.getStyle().set("border", "2px solid #E6EAEE");
		googleMapOverlay.setHeightFull();
		applyThemeFromLocalStorage();
		//new GetGoogleMapDiv(googleMapOverlay);
		googleMapOverlay.getStyle().set("margin", "10px");
		LatLng centerLocation = new LatLng(-33.8688, 151.2093);
		googleMapOverlay.setCenter(centerLocation);
		mapLayout.add(googleMapOverlay);
		googleMapOverlay.setZoom(12);
		return mapLayout;
	    }

	private void applyThemeFromLocalStorage() {
	    UI.getCurrent().getPage().executeJs("return localStorage.getItem('darkMode') === 'true'")
	        .then(result -> {
	            boolean isDarkMode = result.asBoolean();
	            this.googleMapOverlay.setDarkMode(isDarkMode);
	        });
	}

	public Component gridStatus() {
	    Grid<Map.Entry<String, String[]>> grid = new Grid<>();
	    grid.addColumn(entry -> entry.getKey()).setHeader(createStyledHeader("Link")).setAutoWidth(true).setFlexGrow(1);
	    grid.addColumn(new ComponentRenderer<>(entry -> {
	        String[] entryValue = entry.getValue();
	        String status = entryValue[0];
	        if (status.equals("Active")) {
	            return createStatusComponent(status, "rgba(0, 255, 0, 0.1)", "green");
	        } else {
	            return createStatusComponent(status, "rgba(255, 0, 0, 0.1)", "red");
	        }
	    })).setAutoWidth(true).setFlexGrow(1).setHeader(createStyledHeader("Status"));
	    grid.addColumn(new ComponentRenderer<>(entry -> {
	        Button showSubscribersButton = new Button("Show Customers");
	        showSubscribersButton.addClickListener(e -> {
	            String link = entry.getKey();
	            Dialog subscribersDialog = createSubscribersDialog(link);
	            subscribersDialog.open();
	        });
	        return showSubscribersButton;
	    })).setHeader(createStyledHeader("Actions")).setAutoWidth(true).setFlexGrow(1);

	    grid.setWidthFull();
	    grid.setHeightFull();
	    grid.setItems(DataService.getLinks().entrySet());
	    grid.getStyle().set("font-size", "14px");

	    grid.addSelectionListener(event -> {
	        event.getFirstSelectedItem().ifPresent(this::updateRoutingPanel);
	    });

	    VerticalLayout layout = new VerticalLayout();
	    layout.add(grid);
	    layout.setSizeFull();
	    return layout;
	}



	
	private Dialog createSubscribersDialog(String link) {
	    Dialog dialog = new Dialog();
	    dialog.setWidth("700px");
	    dialog.setHeight("600px");

	    VerticalLayout dialogLayout = new VerticalLayout();
	    dialogLayout.setSizeFull();

	    Label title = new Label("List of Subscribers");
	    title.getStyle().set("font-weight", "bold");
	    title.getStyle().set("font-size", "16px");
	    dialogLayout.add(title);

	    Grid<Map.Entry<String, String[]>> subscribersGrid = new Grid<>();
	    subscribersGrid.addColumn(Map.Entry::getKey).setHeader("Name");
        subscribersGrid.addColumn(entry -> entry.getValue()[0]).setHeader("Contact");
        subscribersGrid.addColumn(entry -> entry.getValue()[1]).setHeader("Address");

	    Map<String, String[]> subscribers = DataService.getSubscribers(link);
	    subscribersGrid.setItems(subscribers.entrySet());
	    Button closeButton = new Button("Close", event1 -> dialog.close());
	    dialogLayout.add(subscribersGrid,closeButton);
	    dialog.add(dialogLayout);

	    return dialog;
	}



	private Component createStatusComponent(String status, String backgroundColor, String fontColor) {
		HorizontalLayout statusLayout = new HorizontalLayout();
		statusLayout.setWidthFull();

		Span statusSpan = new Span(status);
		statusSpan.getStyle().set("background-color", backgroundColor).set("color", fontColor).set("padding", "5px");

		statusLayout.add(statusSpan);
		return statusLayout;
	}

	private Component createStyledHeader(String text) {
		HorizontalLayout layout = new HorizontalLayout();
		layout.setWidthFull();
		Span headerSpan = new Span(text);
		headerSpan.getStyle().set("font-size", "16px").set("font-weight", "bold");

		layout.add(headerSpan);
		return layout;
	}

	private HorizontalLayout createRoutingPanel() {
		routingPanelLayout = new HorizontalLayout();
		routingPanelLayout.getStyle().set("border", "2px solid #E6EAEE");
		routingPanelLayout.setAlignItems(Alignment.CENTER);
		routingPanelLayout.setJustifyContentMode(JustifyContentMode.CENTER);
		routingPanelLayout.setHeight("40%");

		updateRoutingPanel(null);

		routingPanelLayout.setSpacing(false);
		routingPanelLayout.setWidthFull();

		return routingPanelLayout;
	}

	private VerticalLayout createArrow(String imageUrl, String altText, String arrowText) {
	    VerticalLayout arrowLayout = new VerticalLayout();
	    Image arrow = new Image(imageUrl, altText);
	    arrow.getStyle().set("width", "100px");  
	    Span textSpan = new Span(arrowText);
	    textSpan.getStyle().set("font-size", "12px")
	                  .set("font-style", "italic");
	    textSpan.getStyle().set("white-space", "nowrap");
	    arrowLayout.getStyle().set("display", "inline-block");
	    arrowLayout.setAlignItems(FlexComponent.Alignment.CENTER);
	    arrowLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER); 
	    arrowLayout.add(arrow, textSpan);
	    
	    return arrowLayout;
	}


	private void updateRoutingPanel(Map.Entry<String, String[]> selectedItem) {
		routingPanelLayout.removeAll();

		if (selectedItem != null) {
			Map<String, String[]> nodeData = DataService.getNodeData(selectedItem.getKey());

			String[] keysOrder = { "Node1", "Arrow1", "Node2", "Arrow2", "Node3", "Arrow3", "Node4", "Arrow4", "Node5",
					"Arrow5", "Node6" };
			List<LatLng> locations = new ArrayList<>();

			for (String key : keysOrder) {
				String[] value = nodeData.get(key);
				if (key.startsWith("Node")) {
					boolean isInactive = selectedItem.getValue()[0].equals("Inactive") && key.equals("Node3");
					routingPanelLayout.add(createNode (value[1], value[2], value[3], isInactive));
					if (value.length > 4) {
						LatLng loc = new LatLng(Double.parseDouble(value[3]), Double.parseDouble(value[4]));
						locations.add(loc);
					}
				} else if (key.startsWith("Arrow")) {
					routingPanelLayout.add(createArrow(value[0], value[1], value[2]));
				}
			}
			Color polylineColor = selectedItem.getValue()[0].equals("Inactive") ? Color.RED : Color.BLACK;
			if (polyline != null) {
				googleMapOverlay.clearPolyObjects(polyline);
			}
			polyline = createStyledPolyline(locations, polylineColor);
			googleMapOverlay.addPolyline(polyline);

			if (!locations.isEmpty()) {
				googleMapOverlay.setCenter(locations.get(locations.size() / 2));
			}
		}
	}

	private GMapPolyline createStyledPolyline(List<LatLng> points, Color color) {
		String hexColor = String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
		GMapPolyline polyline = new GMapPolyline(points);
		polyline.setStrokeColor(hexColor);
		return polyline;
	}

	private VerticalLayout createNode( String imageUrl,String type, String altText, boolean isInactive) {
	    VerticalLayout nodeLayout = new VerticalLayout();
	    Span titleSpan = new Span(type);
	    Image icon = new Image(imageUrl, altText);

	    titleSpan.getStyle().set("font-size", "12px").set("font-weight", "bold");
//	    titleSpan.getStyle().set("white-space", "nowrap");
	    icon.getStyle().set("width", "60px");
	    icon.getStyle().set("height", "60px");
	    nodeLayout.add(titleSpan, icon);

	    if (isInactive) {
	    	 titleSpan.getStyle().set("color", "red");
	    	 titleSpan.getElement().getStyle().set("cursor", "pointer");
	         titleSpan.getElement().setProperty("title", "Click to see details");
	        ContextMenu contextMenu = new ContextMenu(titleSpan);
	        MenuItem showAlarmsItem = contextMenu.addItem("Show Alarms", e -> {
	            Dialog dialog = new Dialog();
	            dialog.setCloseOnOutsideClick(true);
	            Span gridTitle = new Span("Alarms:");
	            gridTitle.getStyle().set("font-size", "20px").set("font-weight", "bold");
	            Grid<String[]> grid = new Grid<>();
	            grid.setItems(
	                    new String[]{"Major", "MPLS LDP Session Down", "RM-ALNAL-80P1", "10.196.0.4",
	                            "source=RM-ALNAL-80P1 location=LDP Id=10.196.0.3 Peer LDP Id=10.196.1.69", "21/09/2015",
	                            "21/09/2015", "1"},
	                    new String[]{"Major", "MPLS LDP Session Down", "RM-ALNAL-80P1", "10.196.0.4",
	                            "source=RM-ALNAL-80P1 location=LDP Id=10.196.0.3 Peer LDP Id=10.196.1.75", "21/09/2015",
	                            "21/09/2015", "2"});
	            grid.addColumn(arr -> arr[0]).setHeader("Severity").setWidth("100px").setFlexGrow(0);
	            grid.addColumn(arr -> arr[1]).setHeader("Issue Type").setWidth("200px").setFlexGrow(0);
	            grid.addColumn(arr -> arr[2]).setHeader("NE Name").setWidth("150px").setFlexGrow(0);
	            grid.addColumn(arr -> arr[3]).setHeader("NE IP").setWidth("100px").setFlexGrow(0);
	            grid.addColumn(arr -> arr[4]).setHeader("Loc Info").setWidth("300px").setFlexGrow(0);
	            grid.addColumn(arr -> arr[5]).setHeader("First Occ").setWidth("150px").setFlexGrow(0);
	            grid.addColumn(arr -> arr[6]).setHeader("Last Occ").setWidth("150px").setFlexGrow(0);
	            grid.addColumn(arr -> arr[7]).setHeader("Occurrence").setWidth("100px").setFlexGrow(0);

	            grid.setWidth("950px");

	            Button closeButton = new Button("Close", event1 -> dialog.close());

	            VerticalLayout dialogLayout = new VerticalLayout();
	            dialogLayout.add(gridTitle, grid, closeButton);
	            dialog.add(dialogLayout);

	            dialog.open();
	        });
	        contextMenu.setOpenOnClick(true);
	    }

	    return nodeLayout;
	}
}