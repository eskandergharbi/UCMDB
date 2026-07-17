/**
 * 
 */
package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.site.QInvSite;
import com.nettom.ace.ucmdb.domain.service.DashboardService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.MainLayout;
import com.nettom.ace.ucmdb.ui.explorer.preferences.PassiveElementsPreferencesHomeView;
import com.nettom.ace.ucmdb.ui.gis.layers.SiteLayerService;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.board.Board;
import com.vaadin.flow.component.charts.Chart;
import com.vaadin.flow.component.charts.model.ChartType;
import com.vaadin.flow.component.charts.model.Configuration;
import com.vaadin.flow.component.charts.model.Cursor;
import com.vaadin.flow.component.charts.model.DataLabels;
import com.vaadin.flow.component.charts.model.DataSeries;
import com.vaadin.flow.component.charts.model.DataSeriesItem;
import com.vaadin.flow.component.charts.model.PlotOptionsColumn;
import com.vaadin.flow.component.charts.model.PlotOptionsPie;
import com.vaadin.flow.component.charts.model.Tooltip;
import com.vaadin.flow.component.charts.model.XAxis;
import com.vaadin.flow.component.charts.model.YAxis;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route(value = AppConst.PAGE_HOME, layout = MainLayout.class)
public class HomeExplorerView extends VerticalLayout {

	private static final long serialVersionUID = 1381004898141921567L;

	private DashboardService  dashboardService;
	VerticalLayout mainLayout;
	
	public HomeExplorerView(GMapOverlay googleMapOverlay, DashboardService dashboardService) {
         this.dashboardService=dashboardService ;
         this.mainLayout=new VerticalLayout();
         
        
        
         //MAJ 20/05/2024: simplify googlemap selectLayers by specifying only layer names to select. 
        googleMapOverlay.selectLayers(SiteLayerService.SITE_LAYERID);
        
 		mainLayout.setSizeFull();
 		add(mainLayout);
		HorizontalLayout siteCharts=new HorizontalLayout();
		siteCharts.setWidthFull();
		VerticalLayout chartsLayout=buildChartsLayout();
		chartsLayout.setWidth("50%");
		
   		HorizontalLayout neKpiComponent=kpiCount() ;
   		siteCharts.setHeight("70%");
 		mainLayout.add(siteCharts,neKpiComponent);
		setPadding(false);
		setSpacing(false);
		setSizeFull();
	}

	private VerticalLayout buildChartsLayout() {
		VerticalLayout chartsLayout=new VerticalLayout();
		chartsLayout.getStyle().set("border", "2px solid #E6EAEE");
		HorizontalLayout siteKpi=buildSiteKpiComponent();
 		Component siteStatus=sitesByStatus();
 		chartsLayout.add(siteKpi,siteStatus);
 		return chartsLayout;
	}

	private HorizontalLayout buildSiteKpiComponent() {
	    HorizontalLayout layout = new HorizontalLayout();
 		layout.setAlignItems(Alignment.CENTER);
		layout.setJustifyContentMode(JustifyContentMode.START);
		layout.setWidthFull();
		Board board = new Board();
 		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
 		VerticalLayout totalSites=createRow("images/Total_Sites_48_48.png ", "sites",
				dashboardService.countSite(QInvSite.invSite.versionId.eq(selectedVersion.getIdVersion())).toString(), "Total Sites ") ;
        totalSites.getStyle().set("border", "2px solid #E6EAEE");
        totalSites.setHeightFull();
        VerticalLayout activeSites=createRow("images/active_sites_48_48.png", "sites",
				dashboardService.countSite(QInvSite.invSite.versionId.eq(selectedVersion.getIdVersion()).and(QInvSite.invSite.statusName.eq("Active"))).toString(), "Active Sites")  ;
         activeSites.getStyle().set("border", "2px solid #E6EAEE");
        activeSites.setHeightFull();
 		board.addRow(totalSites	,activeSites);
 		layout.add(board);
 		return layout;
	}

	private VerticalLayout getMapComponent(GMapOverlay googleMapOverlay) {
		VerticalLayout mapLayout=new VerticalLayout();
		mapLayout.getStyle().set("border", "2px solid #E6EAEE");
		googleMapOverlay.setHeightFull();
		googleMapOverlay.getStyle().set("margin", "10px");
		mapLayout.add(googleMapOverlay);
 		return mapLayout;
	}

	private HorizontalLayout kpiCount() {
		HorizontalLayout layout = new HorizontalLayout();
		layout.getStyle().set("border", "2px solid #E6EAEE");
		layout.setAlignItems(Alignment.CENTER);
		layout.setJustifyContentMode(JustifyContentMode.START);
		layout.setWidthFull();
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);

		layout.add(
				createRow("images/equipments.png", "RAN",
						dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getRANTypes())
								.toString(),
						"RAN"),
				createRow("images/ip-address.png", "IP",
						dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getIPTypes())
								.toString(),
						"IP"),
				createRow("images/sdh_64_43.png", "SDH",
						dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getSDHTypes())
								.toString(),
						"SDH"),
				createRow(
						"images/equipments.png", "SDH", dashboardService
								.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getCoreTypes()).toString(),
						"Core")

		);

		layout.add(
				createRow("images/sdh_24_16.png", "Fixed",
						dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getFixedTypes())
								.toString(),
						"Fixed"),
				createRow("images/mw_32.png", "MW",
						dashboardService.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getMWTypes())
								.toString(),
						"MW"),
				createRow(
						"images/equipments.png", "Wdm", dashboardService
								.countNe(selectedVersion.getIdVersion(), PossibleNodeType.getMWTypes()).toString(),
						"WDM"));
		return layout;
	}

	private VerticalLayout createRow(String imagePath, String altText, String valueText, String title) {
		Image icon = new Image(imagePath, altText);

		Span valueSpan = new Span(valueText);
		valueSpan.getStyle().set("font-size", "4em").set("font-weight", "bold");
		Span titleSpan = new Span(title);
		HorizontalLayout rowLayout = new HorizontalLayout(icon, valueSpan);
		rowLayout.setHeightFull();
		rowLayout.setAlignItems(Alignment.CENTER);
		VerticalLayout layout= new VerticalLayout(rowLayout,titleSpan);
		layout.setAlignItems(Alignment.CENTER);
		layout.setJustifyContentMode(JustifyContentMode.CENTER);
		return layout;
	}

	private Component sitesByStatus() {
		
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		List<com.nettom.ace.ucmdb.domain.model.view.dashboard.NeByStatus> neByStatus=UcmdbServices.getInstance().getDashboardService().getSiteByStatus(selectedVersion.getIdVersion());
		 List<String> STATES =new ArrayList<String>();
		 Number[] NETWORK_DATA = new Number[neByStatus.size()]; 
		 for (int i = 0; i < neByStatus.size(); i++) {
			STATES.add(neByStatus.get(i).getStatus());
			NETWORK_DATA[i]=neByStatus.get(i).getCount() ;
		}
		Chart chart = new Chart(ChartType.COLUMN);
    
		Configuration conf = chart.getConfiguration();
		conf.setTitle("Sites by Status");
		Tooltip tooltip = new Tooltip();
		tooltip.setValueDecimals(1);
		conf.setTooltip(tooltip);

		PlotOptionsPie plotOptions = new PlotOptionsPie();
		plotOptions.setAllowPointSelect(true);
		plotOptions.setCursor(Cursor.POINTER);
		plotOptions.setShowInLegend(true);
		PlotOptionsColumn plotOptionsColumn = new PlotOptionsColumn();
		plotOptionsColumn.setDataLabels(new DataLabels(true));
        conf.setPlotOptions(plotOptionsColumn,plotOptions);
		XAxis xAxis = new XAxis();
		xAxis.setCategories(STATES.toArray(new String[0]));
		conf.addxAxis(xAxis);

		YAxis yAxis = new YAxis();

		conf.addyAxis(yAxis);
		DataSeries series = new DataSeries();
 		for (com.nettom.ace.ucmdb.domain.model.view.dashboard.NeByStatus neItem : neByStatus) {
 			series.add(new DataSeriesItem(neItem.getStatus(),neItem.getCount() ));
		}
 		series.setName("Sites");
 		conf.setSeries(series);
		chart.setVisibilityTogglingDisabled(true);
 		return chart;
	}
	
	public static void showPassiveElementsPreferences() {
		UcmdbUIUtils.navigate(PassiveElementsPreferencesHomeView.class);
	}

 }
