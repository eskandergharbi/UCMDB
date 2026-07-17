package com.nettom.ace.ucmdb.ui.gis;

import java.util.Arrays;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.Environment;

import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicates;
import com.nettom.ace.gis.spi.spatial.QuerydslSpatialPredicatesFactory;
import com.nettom.ace.gis.ui.googlemap.api.GMapType;
import com.nettom.ace.gis.ui.googlemap.config.GoogleMapConfiguration;
import com.nettom.ace.gis.ui.googlemap.vaadin.data.LayerUIDefinition;
import com.nettom.ace.gis.ui.googlemap.vaadin.data.MapDataProvider;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.model.network.QAdm;
import com.nettom.ace.ucmdb.domain.model.network.QCoreElement;
import com.nettom.ace.ucmdb.domain.model.network.QGgsn;
import com.nettom.ace.ucmdb.domain.model.network.QHlr;
import com.nettom.ace.ucmdb.domain.model.network.QHss;
import com.nettom.ace.ucmdb.domain.model.network.QIdu;
import com.nettom.ace.ucmdb.domain.model.network.QIpclk;
import com.nettom.ace.ucmdb.domain.model.network.QLevelXLink;
import com.nettom.ace.ucmdb.domain.model.network.QMDU;
import com.nettom.ace.ucmdb.domain.model.network.QMdf;
import com.nettom.ace.ucmdb.domain.model.network.QMgw;
import com.nettom.ace.ucmdb.domain.model.network.QMiscTraffic;
import com.nettom.ace.ucmdb.domain.model.network.QMsc;
import com.nettom.ace.ucmdb.domain.model.network.QMss;
import com.nettom.ace.ucmdb.domain.model.network.QMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.QONT;
import com.nettom.ace.ucmdb.domain.model.network.QOdf;
import com.nettom.ace.ucmdb.domain.model.network.QOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QPgw;
import com.nettom.ace.ucmdb.domain.model.network.QRanBsNode;
import com.nettom.ace.ucmdb.domain.model.network.QSgsn;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.QSmartExtension;
import com.nettom.ace.ucmdb.domain.model.network.QWdm;
import com.nettom.ace.ucmdb.domain.model.network.QXDSLBox;
import com.nettom.ace.ucmdb.domain.model.network.QXDSLSplitter;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.fiveg.QGNodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QMME;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QSGW;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QDxx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QMfs;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QTrau;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QNodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRouter;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QSRanController;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDxx;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIpclk;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMfs;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSmartExtension;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrau;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.spatial.MySqlSpatialPredicates;
import com.nettom.ace.ucmdb.spatial.OracleSpatialPredicates;
import com.nettom.ace.ucmdb.ui.explorer.views.AddNetworkElementToSiteView;
import com.nettom.ace.ucmdb.ui.explorer.views.AddTransmissionElementToSiteView;
import com.nettom.ace.ucmdb.ui.gis.layers.AdmLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.AtmSwitchLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.BscLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.BtsLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.CoaxCableLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.CopperCableLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.CopperDistributionFrameLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.CoreElementLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.DxxLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.ENodeBLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.EthernetSwitchLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.FiberDistributionFrameLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.FoCableLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.GNodeBLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.GgsnLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.HlrLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.HssLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.IT_MiscLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.IduLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.IpclkLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.MduLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.MfsLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.MgwLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.MmeLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.MscLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.MssLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.MtaLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.NodeBLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.OntLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.OpticalSplitterLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.OspPathwayLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.PgwLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.RanBsLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.RncLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.RouterLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.SRanControllerLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.SgsnLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.SgwLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.SiteLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.SmartExtensionLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.TransmissionLinkLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.TrauLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.WdmLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.XdslBoxLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.XdslSplitterLayerService;
import com.nettom.ace.ucmdb.ui.gis.layers.ZoneLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Label;

@Configuration
public class GisLayerConfiguration {
	
	
	@Bean
	public QuerydslSpatialPredicates querydslSpatialPredicates(DataSource dataSource, Environment env) {
		return new QuerydslSpatialPredicatesFactory(dataSource, env,
				Arrays.asList(new OracleSpatialPredicates(), new MySqlSpatialPredicates())).create();

	}
	
	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisBts(BtsLayerService  btsLayerService) {
		
		
		LayerUIDefinition bts = new LayerUIDefinition(btsLayerService);
		
		bts.setDataLayerOptions(dataLayer -> {
			
			dataLayer.setContextMenu((gmap, menu, feature) -> {
				
				InvBts node = UcmdbServiceProvider.getInstance().getInvBtsService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Bts Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_BTS_PAGE);
				});
			});
		});
		
		StringPath versionId = QBts.bts.versionId;
		setQMarkerFilter(bts, versionId);
		bts.addFixedFilter(QBts.bts.dtype, QBts.bts.dtype.ne("Role3G"));
		return bts;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisNodeB(NodeBLayerService nodeBLayerService) {
		LayerUIDefinition marker = new LayerUIDefinition(nodeBLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {
			
			dataLayer.setContextMenu((gmap, menu, feature) -> {
				
				InvNodeB node = UcmdbServiceProvider.getInstance().getInvNodeBService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show NodeB Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_NODEB);
				});
			});
		});
		
		StringPath versionId = QNodeB.nodeB.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisENodeB(ENodeBLayerService eNodeBLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(eNodeBLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {
			dataLayer.setContextMenu((gmap, menu, feature) -> {			
				InvENodeB node = UcmdbServiceProvider.getInstance().getInvENodeBService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show ENodeB Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_ENODEB);
				});
			});
		});

		StringPath versionId = QENodeB.eNodeB.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisRanBs(RanBsLayerService ranBsLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(ranBsLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {
			
			dataLayer.setContextMenu((gmap, menu, feature) -> {	
				InvRanBsNode node = UcmdbServiceProvider.getInstance().getInvRanBsNodeService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Ran Bs Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_RANBS);
				});
			});
		});
		
		StringPath versionId = QRanBsNode.ranBsNode.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisBsc(BscLayerService bscLayerService) {
		
		LayerUIDefinition bsc = new LayerUIDefinition(bscLayerService);
		
		bsc.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvBsc node = UcmdbServiceProvider.getInstance().getInvBscService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Bsc Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_BSC_PAGE);
				});
			});
		});

		StringPath versionId = QBsc.bsc.versionId;
		setQMarkerFilter(bsc, versionId);
		return bsc;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisRnc(RncLayerService rncLayerService) {
		
		LayerUIDefinition rnc = new LayerUIDefinition(rncLayerService);
		
		rnc.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvRnc node = UcmdbServiceProvider.getInstance().getInvRncService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Rnc Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_RNC);
				});
			});
		});
		
		
		StringPath versionId = QRnc.rnc.versionId;
		setQMarkerFilter(rnc, versionId);
		return rnc;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisSRanController(SRanControllerLayerService sRanControllerLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(sRanControllerLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvSRanController node = UcmdbServiceProvider.getInstance().getInvSRanControllerService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show SRan Controller Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_RANCONTROLLER);
				});
			});
		});
		
		
		StringPath versionId = QSRanController.sRanController.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisIdu(IduLayerService iduLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(iduLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvIdu node = UcmdbServiceProvider.getInstance().getInvIduService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Idu Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_IDU_PAGE);
				});
			});
		});
		
		
		StringPath versionId = QIdu.idu.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisRouter(RouterLayerService routerLayerService) {
		
		LayerUIDefinition node = new LayerUIDefinition(routerLayerService);
		
		node.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvRouter invNode = UcmdbServiceProvider.getInstance().getInvRouterService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Router Details", e -> {
					UcmdbUIUtils.navigateToEditForm(invNode.getObjectId(), AppRouteConstant.INV_ROUTER);
				});
			});
		});
		
		
		StringPath versionId = QRouter.router.versionId;
		setQMarkerFilter(node, versionId);
		return node;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisEthernetSwitch(EthernetSwitchLayerService ethernetSwitchLayerService) {
		
		LayerUIDefinition node = new LayerUIDefinition(ethernetSwitchLayerService);
		
		node.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvEthernetSwitch invNode = UcmdbServiceProvider.getInstance().getInvEthernetSwitchService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Ethernet Switch Details", e -> {
					UcmdbUIUtils.navigateToEditForm(invNode.getObjectId(), AppRouteConstant.INV_ETHERNET_SWITCH);
				});
			});
		});
		
	
		StringPath versionId = QEthernetSwitch.ethernetSwitch.versionId;
		setQMarkerFilter(node, versionId);
		return node;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisAdm(AdmLayerService admLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(admLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvAdm node = UcmdbServiceProvider.getInstance().getInvAdmService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Adm Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_ADM);
				});
			});
		});
		
		
		StringPath versionId = QAdm.adm.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisDxx(DxxLayerService dxxLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(dxxLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvDxx node = UcmdbServiceProvider.getInstance().getInvDxxService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Dxx Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_DXX_PAGE);
				});
			});
		});
		
		
		StringPath versionId = QDxx.dxx.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisSmartExtension(SmartExtensionLayerService smartExtensionLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(smartExtensionLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvSmartExtension node = UcmdbServiceProvider.getInstance().getInvSmartExtensionService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Smart Extension Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_SMART_EXTENSION_PAGE);
				});
			});
		});
		
		
		StringPath versionId =  QSmartExtension.smartExtension.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisAtmSwitch(AtmSwitchLayerService atmSwitchLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(atmSwitchLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvAtmSwitch node = UcmdbServiceProvider.getInstance().getInvAtmSwitchService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Atm Switch Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_ATM_SWITCH);
				});
			});
		});
		
		
		StringPath versionId = QAtmSwitch.atmSwitch.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisOpticalSplitter(OpticalSplitterLayerService opticalSplitterLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(opticalSplitterLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvOpticalSplitter node = UcmdbServiceProvider.getInstance().getInvOpticalSplitterService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Optical Splitter Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_OPTICAL_SPLITTER_PAGE);
				});
			});
		});
		
	
		StringPath versionId = QOpticalSplitter.opticalSplitter.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisOnt(OntLayerService ontLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(ontLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvOnt node = UcmdbServiceProvider.getInstance().getInvOntService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show ONT Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_ONT_PAGE);
				});	
			});
		});
		
	
		StringPath versionId = QONT.oNT.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisXdslSplitter(XdslSplitterLayerService xdslSplitterLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(xdslSplitterLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvXDSLSplitter node = UcmdbServiceProvider.getInstance().getInvXdslSplitterService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Xdsl splitter Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_XDSL_SPLITTER_PAGE);
				});
			});
		});
		
		
		StringPath versionId = QXDSLSplitter.xDSLSplitter.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisXdslBox(XdslBoxLayerService xdslBoxLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(xdslBoxLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvXDSLBox node = UcmdbServiceProvider.getInstance().getInvXDSLBoxService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Xdsl Box Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_XDSL_BOX_PAGE);
				});	
			});
		});
		
		
		StringPath versionId = QXDSLBox.xDSLBox.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisFiberDistributionFrameNodeB(FiberDistributionFrameLayerService fiberDistributionFrameLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(fiberDistributionFrameLayerService);
		
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvFiberDistributionFrame node = UcmdbServiceProvider.getInstance().getInvOdfService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Fiber Distribution Frame Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_FIBER_DISTRIBUTION_FRAME);
				});
			});
		});
		
		
		StringPath versionId = QOdf.odf.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisMsc(MscLayerService mscLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(mscLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvMsc node = UcmdbServiceProvider.getInstance().getInvMscService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Msc Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_MSC);
				});
			});
		});
		
		
		StringPath versionId = QMsc.msc.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisTrau(TrauLayerService trauLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(trauLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvTrau node = UcmdbServiceProvider.getInstance().getInvTrauService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Trau Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_TRAU_PAGE);
				});
			});
		});
		
		
		StringPath versionId = QTrau.trau.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisMfs(MfsLayerService mfsLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(mfsLayerService);
		
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvMfs node = UcmdbServiceProvider.getInstance().getInvMfsService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Mfs Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_MFS_PAGE);
				});
			});
		});
		
		
		StringPath versionId = QMfs.mfs.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisSGSN(SgsnLayerService sgsnLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(sgsnLayerService);
		
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvSgsn node = UcmdbServiceProvider.getInstance().getInvSgsnService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Sgsn Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_SGSN);
				});
			});
		});
		
		
		StringPath versionId = QSgsn.sgsn.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisGGSN(GgsnLayerService ggsnLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(ggsnLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvGgsn node = UcmdbServiceProvider.getInstance().getInvGgsnService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Ggsn Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_GGSN);
				});
			});
		});
		
		
		StringPath versionId = QGgsn.ggsn.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisITMiscTraffic(IT_MiscLayerService it_MiscLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(it_MiscLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvMiscTraffic node = UcmdbServiceProvider.getInstance().getInvMiscTrafficService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show It Misc Traffic Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_MISC_TRAFFIC);
				});
			});
		});
		
		
		StringPath versionId = QMiscTraffic.miscTraffic.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisWdm(WdmLayerService wdmLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(wdmLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvWdm node = UcmdbServiceProvider.getInstance().getInvWdmService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Wdm Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_WDM_PAGE);
				});
			});
		});
		
	
		StringPath versionId = QWdm.wdm.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisMss(MssLayerService mssLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(mssLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvMss node = UcmdbServiceProvider.getInstance().getInvMssService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Mss Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_MSS);
				});
			});
		});
		
		
		StringPath versionId = QMss.mss.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisMgw(MgwLayerService mgwLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(mgwLayerService);
		

		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvMgw node = UcmdbServiceProvider.getInstance().getInvMgwService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Mgw Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_MGW);
				});
			});
		});
		
		
		StringPath versionId = QMgw.mgw.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisMultiTechnologyAccess(MtaLayerService mtaLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(mtaLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvMultiTechnologyAccess node = UcmdbServiceProvider.getInstance().getInvMultiTechnologyAccessService()
						.loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Multi Technology Access Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_MTA);
				});
			});
		});
		
	
		StringPath versionId = QMultiTechnologyAccess.multiTechnologyAccess.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisMdu(MduLayerService mduLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(mduLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvMdu node = UcmdbServiceProvider.getInstance().getInvMduService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show MDU Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_MDU_PAGE);
				});
			});
		});
		
		
		StringPath versionId = QMDU.mDU.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisMME(MmeLayerService mmeLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(mmeLayerService);
		

		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvMme node = UcmdbServiceProvider.getInstance().getInvMmeService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show MME Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_MME);
				});
			});
		});
		
		
		StringPath versionId =QMME.mME.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisSgw(SgwLayerService sgwLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(sgwLayerService);
		

		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvSgw node = UcmdbServiceProvider.getInstance().getInvSgwService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Sgw Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_SGW);
				});
			});
		});
		
		
		StringPath versionId = QSGW.sGW.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisHlr(HlrLayerService hlrLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(hlrLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvHlr node = UcmdbServiceProvider.getInstance().getInvHlrService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Hlr Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_HLR);
				});
			});
		});
		
		
		StringPath versionId = QHlr.hlr.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisHss(HssLayerService hssLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(hssLayerService);
		

		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvHss node = UcmdbServiceProvider.getInstance().getInvHssService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Hss Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_HSS_PAGE);
				});
			});
		});
		
		
		StringPath versionId = QHss.hss.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisPgw(PgwLayerService pgwLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(pgwLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvPgw node = UcmdbServiceProvider.getInstance().getInvPgwService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Pgw Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_PGW);
				});
			});
		});
		
		
		StringPath versionId = QPgw.pgw.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisCoreElement(CoreElementLayerService coreElementLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(coreElementLayerService);
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvCoreElement node = UcmdbServiceProvider.getInstance().getInvCoreElementService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show CoreElement Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_CORE_ELEMENT);
				});
			});
		});
		
		
		StringPath versionId = QCoreElement.coreElement.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisIpclk(IpclkLayerService ipclkLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(ipclkLayerService);
		

		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvIpclk node = UcmdbServiceProvider.getInstance().getInvIpclkService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Ipclk Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_IP_CLOCKS);
				});
			});
		});
		
	
		StringPath versionId = QIpclk.ipclk.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisCopperDistributionFrame(CopperDistributionFrameLayerService copperDistributionFrameLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(copperDistributionFrameLayerService);
		

		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvCopperDistributionFrame node = UcmdbServiceProvider.getInstance().getInvCopperDistributionFrameService()
						.loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Copper Distribution Frame Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_COPPER_DISTRIBUTION);
				});
			});
		});
		
		
		StringPath versionId = QMdf.mdf.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisGNodeB(GNodeBLayerService gNodeBLayerService) {
		
		LayerUIDefinition marker = new LayerUIDefinition(gNodeBLayerService);
		
		
		marker.setDataLayerOptions(dataLayer -> {	
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				InvGNodeB node = UcmdbServiceProvider.getInstance().getInvGNodeBService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show GNodeB Details", e -> {
					UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_GNODEB);
				});
			});
		});
		
		
		StringPath versionId = QGNodeB.gNodeB.versionId;
		setQMarkerFilter(marker, versionId);
		return marker;
	}

	@Primary
	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisSite(SiteLayerService siteLayerService) {
		
		LayerUIDefinition site = new LayerUIDefinition(siteLayerService);
		
		
		site.setDataLayerOptions(dataLayer -> {	
			 
			dataLayer.setContextMenu((gmap, menu, feature) -> {		
				Site siteBean = UcmdbServiceProvider.getInstance().getSiteService().loadById(feature.getId());
				menu.add(new Label());
				menu.addItem("Show Site Details", e -> {
					UcmdbUIUtils.navigateToEditForm(siteBean.getObjectId(), AppRouteConstant.SITE_PAGE);
				});
				menu.addItem(
						"Create New Passive Node",
		                e -> UcmdbUIUtils.navigateToCreatePassiveNode(siteBean.getObjectId())
	            );
				
				AddTransmissionElementToSiteView addToSiteView = new AddTransmissionElementToSiteView();
				addToSiteView.addTo(menu, siteBean);
				
				AddNetworkElementToSiteView addNetworkToSiteView = new AddNetworkElementToSiteView();
				addNetworkToSiteView.addTo(menu, siteBean);
			});
		});
		
	
		StringPath versionId = QSite.site.versionId;
		setQMarkerFilter(site, versionId);
		return site;
	}

	

	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisTransmissionLinkFrame(TransmissionLinkLayerService transmissionLinkLayerService) {
	    LayerUIDefinition marker = new LayerUIDefinition(transmissionLinkLayerService);

	    marker.setDataLayerOptions(dataLayer -> {
	        dataLayer.setTooltipEnabled(true);
	        dataLayer.setContextMenu((gmap, menu, feature) -> {
	            InvTransmissionLink node = UcmdbServiceProvider.getInstance()
	                    .getInvTransmissionLinkService().loadById(feature.getId());
	            menu.add(new Label());
	            menu.addItem("Show Transmission Link Details", e -> {
	            	UcmdbUIUtils.navigateToEditForm(node.getObjectId(), AppRouteConstant.INV_TRANSMISSION_LINK);
	            });
	        });
	    });

	    StringPath versionId = QLevelXLink.levelXLink.versionId;
	    setQMarkerFilter(marker, versionId);
	    return marker;
	}



	
	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisZone(ZoneLayerService zoneLayerService) {
	    LayerUIDefinition marker = new LayerUIDefinition(zoneLayerService);
	    return marker;
	}
	
	
	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisOspPathway(OspPathwayLayerService ospPathwayLayerService) {
	    LayerUIDefinition marker = new LayerUIDefinition(ospPathwayLayerService);
	    
	    StringPath versionId = QOspPathway.ospPathway.versionId;
	    setQMarkerFilter(marker, versionId);
	    return marker;
	}
	
	
	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisFoCable(FoCableLayerService  foCableLayerService) {
	    LayerUIDefinition marker = new LayerUIDefinition(foCableLayerService);
	    
	    StringPath versionId = QFoCable.foCable.versionId;
	    setQMarkerFilter(marker, versionId);
	    return marker;
	}
	
	
	
	private void setQMarkerFilter(LayerUIDefinition layerUIDefinition, StringPath versionId) {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);

		if (selectedVersion != null)
			layerUIDefinition.addFixedFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
	}


	@Bean
	@Scope(scopeName = "prototype")
	public GMapOverlay googleMapOverlay(GoogleMapConfiguration googleMapConfiguration,
			List<LayerUIDefinition>  layerDefinitionList) {
		MapDataProvider mapDataProvider = new MapDataProvider(layerDefinitionList);
		GMapOverlay gm = new GMapOverlay(googleMapConfiguration, mapDataProvider);
		gm.setWorkingAreaLayer(SiteLayerService.SITE_LAYERID);
		gm.setLayerfilterControl(true);// hide layer elements filter.
		gm.setLayerselectionControl(true);// hide layers selection control
		gm.setFitboundsControl(true);// hide fitbounds button		
		return gm;
	}

	@Bean(name = "googleMapOverlayForInv")
	@Scope(scopeName = "prototype")
	public GMapOverlay googleMapOverlayForInv(GoogleMapConfiguration googleMapConfiguration,
			List<LayerUIDefinition> layerDefinitionList) {
		MapDataProvider mapDataProvider = new MapDataProvider(layerDefinitionList);
		GMapOverlay gmap = new GMapOverlay(googleMapConfiguration, mapDataProvider);
		gmap.setMapType(GMapType.HYBRID);
		return gmap;
	}
	
	@Bean(name = "GMAP_EXPLORE")
	@Scope(scopeName="prototype")
	public GMapOverlay gmapExplore(GoogleMapConfiguration googleMapConfiguration,List<LayerUIDefinition> layers) {
		MapDataProvider mapDataProvider = new MapDataProvider(layers);
		GMapOverlay gmap = new GMapOverlay(googleMapConfiguration, mapDataProvider);
		gmap.setWorkingAreaLayer(SiteLayerService.SITE_LAYERID);
		gmap.setLatlngControl(true);
		gmap.setMapType(GMapType.HYBRID);
		gmap.setMaxZoom(22);
		
//		gmap.setMapContextMenu((map, contextMenu) -> {
//			String text = "Hello Map";
//			H5 title = new H5(text);
//			title.getStyle().set("margin", "0.5em"); // Removes margin
//			contextMenu.add(title);
//
//		
//			contextMenu.addItem("menu 1", e -> {
//				Notification.show("menu 1 from root map");
//			});
//		});
		
		return gmap;
	}
	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisCoaxCable(CoaxCableLayerService  coaxCableLayerService) {
	    LayerUIDefinition marker = new LayerUIDefinition(coaxCableLayerService);
	    
	    StringPath versionId = QCoaxCable.coaxCable.versionId;
	    setQMarkerFilter(marker, versionId);
	    return marker;
	}
	
	@Bean
	@Scope(scopeName = "prototype")
	public LayerUIDefinition gisCopperCable(CopperCableLayerService  copperCableLayerService) {
	    LayerUIDefinition marker = new LayerUIDefinition(copperCableLayerService);
	    
	    StringPath versionId = QCopperCable.copperCable.versionId;
	    setQMarkerFilter(marker, versionId);
	    return marker;
	}

	
	@Bean
	@Scope(scopeName = "prototype")
	public GisContext gisContext(ObjectProvider<GoogleMapConfiguration> googleMapConfigurationProvider,
			ObjectProvider<List<LayerUIDefinition>> layersProvider) {
		return new GisContext(googleMapConfigurationProvider, layersProvider);
	}

 
}
