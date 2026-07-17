package com.nettom.ace.ucmdb.ui.views;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapEmbededToolbarView;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.dashboard.NeByStatus;
import com.nettom.ace.ucmdb.domain.model.view.site.QInvSite;
import com.nettom.ace.ucmdb.domain.service.DashboardService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.MainLayout;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.gis.layers.SiteLayerService;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.board.Board;
import com.vaadin.flow.component.charts.Chart;
import com.vaadin.flow.component.charts.model.AxisTitle;
import com.vaadin.flow.component.charts.model.ChartType;
import com.vaadin.flow.component.charts.model.Configuration;
import com.vaadin.flow.component.charts.model.Cursor;
import com.vaadin.flow.component.charts.model.DataLabels;
import com.vaadin.flow.component.charts.model.DataSeries;
import com.vaadin.flow.component.charts.model.DataSeriesItem;
import com.vaadin.flow.component.charts.model.Legend;
import com.vaadin.flow.component.charts.model.PlotOptionsColumn;
import com.vaadin.flow.component.charts.model.PlotOptionsPie;
import com.vaadin.flow.component.charts.model.Title;
import com.vaadin.flow.component.charts.model.Tooltip;
import com.vaadin.flow.component.charts.model.XAxis;
import com.vaadin.flow.component.charts.model.YAxis;
import com.vaadin.flow.component.charts.model.style.SolidColor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouteAlias;

@Route(value = AppConst.PAGE_INVENTORY, layout = InventoryLayout.class)
@RouteAlias(value = "", layout = MainLayout.class, absolute = true)
public class InventoryHomeView extends VerticalLayout {

		private static final long serialVersionUID = 1381004898141921567L;

		private static final String RAN = getTranslation("ucmdb.view.netwrok.category.ran");
		private static final String IP = getTranslation("ucmdb.view.netwrok.category.ip");
		private static final String SDH = getTranslation("ucmdb.view.netwrok.category.sdh");
		private static final String MW = getTranslation("ucmdb.view.netwrok.category.mw");
	 	private static final String FIXED = getTranslation("ucmdb.view.netwrok.category.fixed");
		private static final String CORE = getTranslation("ucmdb.view.netwrok.category.core");
		private static final String WDM = getTranslation("ucmdb.view.netwrok.category.wdm");

		private static final String SITE_BY_STATUS_CHART_TITLE = getTranslation("ucmdb.view.dashboard.site.by.status");

		private static final String SITE_COUNT = getTranslation("ucmdb.view.dashboard.site.count");

		private static final String WIDTH_50 = "50%";
		
		private static final SolidColor BLUE_BAR = new SolidColor("#8ab4f8");

		
		private DashboardService  dashboardService;
		VerticalLayout mainLayout;
		private GMapOverlay googleMapOverlay;
		
		public InventoryHomeView(GMapOverlay googleMapOverlay, DashboardService dashboardService) {
	         this.dashboardService=dashboardService ;
	         this.mainLayout=new VerticalLayout();
	         
	         this.googleMapOverlay=googleMapOverlay;
	         
	 		getStyle().set("background-color", "var(--lumo-contrast-10pct)");
	 		add(mainLayout);
			HorizontalLayout siteCharts=new HorizontalLayout();
			siteCharts.setWidthFull();
			HorizontalLayout siteKpi=buildSiteKpiComponent();
			mainLayout.add(siteKpi);
			VerticalLayout chartsLayout=buildChartsLayout();
			chartsLayout.setWidth(WIDTH_50);
			chartsLayout.addClassName("border-resize");
			
			
			VerticalLayout mapLayout =getMapComponent(googleMapOverlay);
			mapLayout.setWidth(WIDTH_50); 
			mapLayout.setHeight("400px");
			mapLayout.addClassName("border-resize");
			siteCharts.add(chartsLayout,mapLayout);
			 
	   		VerticalLayout neKpiComponent=kpiCount();
	   		neKpiComponent.addClassName("border-resize");
	   		siteCharts.setHeight("75%");
	   		mainLayout.add(siteCharts, neKpiComponent);
			setPadding(false);
			setSpacing(false);
		}

		private VerticalLayout buildChartsLayout() {
 			VerticalLayout chartsLayout=new VerticalLayout();
			chartsLayout.addClassName("border-resize");
	 		Component siteStatus=sitesByStatus();
	 		chartsLayout.add(siteStatus);	 		
	 		return chartsLayout;
		}

		private HorizontalLayout buildSiteKpiComponent() {
		    HorizontalLayout layout = new HorizontalLayout();
	 		layout.setAlignItems(Alignment.CENTER);
			layout.setJustifyContentMode(JustifyContentMode.START);
			layout.setWidthFull();
			Board board = new Board();
	 		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
	 		VerticalLayout totalSites=createRow(
					dashboardService.countSite(QInvSite.invSite.versionId.eq(selectedVersion.getIdVersion())).toString(), "Total Sites ", "Network Locations", false)  ;
	        totalSites.addClassName("border-resize");
	        totalSites.setHeightFull();
	        VerticalLayout activeSites=createRow(
					dashboardService.countSite(QInvSite.invSite.versionId.eq(selectedVersion.getIdVersion()).and(QInvSite.invSite.statusName.eq("Active"))).toString(), "Active Sites", "Currently Operational",true)  ;
	         activeSites.addClassName("border-resize");
	        activeSites.setHeightFull();
	        
//	        
	        
	        Div totalSitesWrapper = new Div(totalSites);
	        Div activeSitesWrapper = new Div(activeSites);
	        totalSites.addClassName("stat-card");
	        activeSites.addClassName("stat-card");

	        totalSitesWrapper.getStyle().set("padding-right", "0.5rem");
	        activeSitesWrapper.getStyle().set("padding-left", "0.5rem");
	        
	 		board.addRow(totalSitesWrapper	,activeSitesWrapper);
	 		
	 		layout.add(board);
	 		return layout;
		}
		private VerticalLayout kpiCount() {
			VerticalLayout kpiLayout = new VerticalLayout();
			kpiLayout.addClassName("border-resize");
			 HorizontalLayout TilteLayout = new HorizontalLayout();
			 Span kpiTitle = new Span("Network Technology Overview");
			    kpiTitle.getStyle()
			        .set("font-size", "2em")
			        .set("font-weight", "bold")
			        .set("color", "var(--lumo-secondary-text-color)");
			TilteLayout.add(kpiTitle);
		    HorizontalLayout layout = new HorizontalLayout();
		    layout.setAlignItems(Alignment.START);
		    layout.setJustifyContentMode(JustifyContentMode.START);
		    layout.setWidthFull();
		    layout.getStyle().set("background-color", "var(--lumo-base-color)");

			Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
			layout.addClassName("dashboard-row-container");
			layout.add(
				    createRow("fa-broadcast-tower", RAN,
				            dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getRANTypes()).toString(),
				            RAN),
				    createRow("fa-network-wired", IP,
				            dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getIPTypes()).toString(),
				            IP),
				    createRow("fa-layer-group", SDH,
				            dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getSDHTypes()).toString(),
				            SDH),
				    createRow("fa-server", CORE,
				            dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getCoreTypes()).toString(),
				            CORE)
				);

			layout.add(
			        createRow("fa-home", FIXED,
			                dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getFixedTypes()).toString(),
			                FIXED),
			        createRow("fa-wifi", MW,
			                dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getMWTypes()).toString(),
			                MW),
			        createRow("fa-wave-square", WDM,
			                dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getWDMTypes()).toString(),
			                WDM)) ;
			
			layout.setSpacing(false);
			layout.setPadding(false);
			kpiLayout.add(TilteLayout,layout);
			return kpiLayout;
		}

		
		private VerticalLayout createRow(String valueText, String title, String subtitle, boolean isActiveSite) {
		    Div iconWrapper = new Div();
		    iconWrapper.addClassName("kpi-icon-wrapper");
		    if (isActiveSite) {
		        iconWrapper.addClassName("active");
		    }

		    Span icon = new Span();
		    icon.addClassNames("fas", "fa-map-pin", "kpi-icon");
		    if (isActiveSite) {
		        icon.addClassName("green");
		    } else {
		        icon.addClassName("grey");
		    }
		    iconWrapper.add(icon);

		    Span valueSpan = new Span(valueText);
		    valueSpan.addClassName("kpi-value");
		    if (isActiveSite) {
		        valueSpan.addClassName("active");
		    }

		    Span titleSpan = new Span(title);
		    titleSpan.addClassName("kpi-title");

		    HorizontalLayout rowLayout = new HorizontalLayout(valueSpan, iconWrapper);
		    rowLayout.addClassName("kpi-row-layout");
		    rowLayout.setPadding(false);
		    rowLayout.setSpacing(false);
		    rowLayout.setWidthFull();

		    Span subtitleSpan = new Span(subtitle);
		    subtitleSpan.addClassName("kpi-subtitle");

		    VerticalLayout layout = new VerticalLayout(titleSpan, rowLayout, subtitleSpan);
		    layout.addClassName("kpi-layout");
		    layout.setSpacing(false);
		    layout.setPadding(true);

		    return layout;
		}

		
		private VerticalLayout createRow(String faIcon, String altText, String valueText, String type) {
		    // Icon
		    Span icon = new Span();
		    icon.addClassNames("fas", faIcon, "dashboard-row-icon");

		    // Icon wrapper with type class
		    Div iconWrapper = new Div(icon);
		    iconWrapper.addClassName("dashboard-row-icon-wrapper");
		    iconWrapper.addClassName(type.toLowerCase());

		    // Value and title spans
		    Span valueSpan = new Span(valueText);
		    valueSpan.addClassName("dashboard-row-value");

		    Span titleSpan = new Span(altText);
		    titleSpan.addClassName("dashboard-row-title");

		    // Vertical layout
		    VerticalLayout layout = new VerticalLayout(iconWrapper, valueSpan, titleSpan);
		    layout.addClassName("dashboard-row-card");
		    layout.setSpacing(false);
		    layout.setPadding(false);
		    layout.setMargin(false);
		    layout.setAlignItems(Alignment.CENTER);
		    layout.setJustifyContentMode(JustifyContentMode.CENTER);

		    return layout;
		}

		private Component sitesByStatus() {
		    Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		    List<NeByStatus> neByStatus = UcmdbServices.getInstance().getDashboardService().getSiteByStatus(selectedVersion.getIdVersion());
		    List<String> STATES = new ArrayList<String>();
		    Number[] NETWORK_DATA = new Number[neByStatus.size()];
		    for (int i = 0; i < neByStatus.size(); i++) {
		        STATES.add(neByStatus.get(i).getStatus());
		        NETWORK_DATA[i] = neByStatus.get(i).getCount();
		    }
		    Chart chart = new Chart(ChartType.COLUMN);
		    chart.setHeightFull();
		    Configuration conf = chart.getConfiguration();
		    conf.setTitle(SITE_BY_STATUS_CHART_TITLE);
		    Tooltip tooltip = new Tooltip();
		    tooltip.setValueDecimals(1);
		    tooltip.getStyle().setColor(SolidColor.GRAY);
		    conf.setTooltip(tooltip);

		    PlotOptionsPie plotOptions = new PlotOptionsPie();
		    plotOptions.setAllowPointSelect(true);
		    plotOptions.setCursor(Cursor.POINTER);
		    plotOptions.setShowInLegend(true);
		    PlotOptionsColumn plotOptionsColumn = new PlotOptionsColumn();
		    plotOptionsColumn.setDataLabels(new DataLabels(true));
		    conf.setPlotOptions(plotOptionsColumn, plotOptions);
		    XAxis xAxis = new XAxis();
		    xAxis.setCategories(STATES.toArray(new String[0]));
		    conf.addxAxis(xAxis);

		    YAxis yAxis = new YAxis();
		    AxisTitle yTitle = new AxisTitle(SITE_COUNT);
		    yTitle.getStyle().setColor(BLUE_BAR);
		    yAxis.setTitle(yTitle);
		    conf.addyAxis(yAxis);

		    SolidColor GREEN_BAR = new SolidColor("#4caf50");

		    for (int i = 0; i < neByStatus.size(); i++) {
		        NeByStatus neItem = neByStatus.get(i);
		        DataSeries series = new DataSeries();
		        DataSeriesItem item = new DataSeriesItem(neItem.getStatus(), neItem.getCount());

		        SolidColor seriesColor = null;
		        if (i == 0) {
		            seriesColor = GREEN_BAR;        // first -> green
		        } else if (i == 1) {
		            seriesColor = SolidColor.GRAY;  // second -> grey
		        } else if (i == 2) {
		            seriesColor = BLUE_BAR;         // third -> blue
		        }

		        if (seriesColor != null) {
		            // Apply color to the point (column)
		            item.setColor(seriesColor);
		            // Apply color to the series via PlotOptionsColumn so legend marker and a11y proxy match
		            PlotOptionsColumn seriesPlot = new PlotOptionsColumn();
		            seriesPlot.setColor(seriesColor);
		            series.setPlotOptions(seriesPlot);
		        }

		        series.add(item);
		        series.setName(neItem.getStatus());
		        conf.addSeries(series);
		    }
		    chart.getElement().getStyle().set("background-color", "transparent");
		    chart.getConfiguration().getChart().setBackgroundColor(new SolidColor("transparent"));

		    Legend legend = conf.getLegend();
		    Title title = conf.getTitle();
		    legend.getItemStyle().setColor(SolidColor.GRAY);
		    title.getStyle().setColor(BLUE_BAR);

		    chart.setVisibilityTogglingDisabled(true);
		    return chart;
		}

		
		
		public static String getTranslation(String key) {
			return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
		}
		private VerticalLayout getMapComponent(GMapOverlay googleMapOverlay) {
			GMapEmbededToolbarView mapLayout = new GMapEmbededToolbarView(googleMapOverlay);
			mapLayout.setupSearchPlacesControl();
			mapLayout.setupLayerSelectionControl();
			mapLayout.setupLabelFilterControl();
 			mapLayout.addClassName("border-resize");
			googleMapOverlay.setHeightFull();
			applyThemeFromLocalStorage();
			
			googleMapOverlay.addAttachListener(e -> {
				googleMapOverlay.selectLayers(SiteLayerService.SITE_LAYERID);
				googleMapOverlay.fitToLayerBounds(SiteLayerService.SITE_LAYERID);
			});
	 		return mapLayout;
		}

		private void applyThemeFromLocalStorage() {
		    UI.getCurrent().getPage().executeJs("return localStorage.getItem('darkMode') === 'true'")
		        .then(result -> {
		            boolean isDarkMode = result.asBoolean();
		            this.googleMapOverlay.setDarkMode(isDarkMode);
		        });
		}
	 }
