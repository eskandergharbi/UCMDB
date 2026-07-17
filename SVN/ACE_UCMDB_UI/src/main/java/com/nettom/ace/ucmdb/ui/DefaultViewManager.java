/**
 * 
 */
package com.nettom.ace.ucmdb.ui;

import java.io.Serializable;

import org.springframework.beans.factory.annotation.Autowired;

import com.nettom.ace.ucmdb.ui.container.nodeTraffic.NodeTrafficContainer;
import com.nettom.ace.ucmdb.ui.explorer.views.AutoDeducedConfiguredRingView;
import com.nettom.ace.ucmdb.ui.explorer.views.AutoDeducedRingView;
import com.nettom.ace.ucmdb.ui.explorer.views.CapacityPlanningInfoView;
import com.nettom.ace.ucmdb.ui.explorer.views.CoaxCableDetailsView;
import com.nettom.ace.ucmdb.ui.explorer.views.CopperCablesDetailsView;
import com.nettom.ace.ucmdb.ui.explorer.views.CopperDistributionFrameCabinetView;
import com.nettom.ace.ucmdb.ui.explorer.views.CopperDistributionFrameMagazineView;
import com.nettom.ace.ucmdb.ui.explorer.views.CopperDistributionFramePortView;
import com.nettom.ace.ucmdb.ui.explorer.views.DdfConfigurationView;
import com.nettom.ace.ucmdb.ui.explorer.views.DdfConnectivityView;
import com.nettom.ace.ucmdb.ui.explorer.views.DdfView;
import com.nettom.ace.ucmdb.ui.explorer.views.DistributionFrameConnectivityView;
import com.nettom.ace.ucmdb.ui.explorer.views.DxxConfigurationView;
import com.nettom.ace.ucmdb.ui.explorer.views.ExchangeView;
import com.nettom.ace.ucmdb.ui.explorer.views.FOCableDetailsView;
import com.nettom.ace.ucmdb.ui.explorer.views.FiberDistributionFrameCabinetView;
import com.nettom.ace.ucmdb.ui.explorer.views.FiberDistributionFrameMagazineView;
import com.nettom.ace.ucmdb.ui.explorer.views.FiberDistributionFramePortView;
import com.nettom.ace.ucmdb.ui.explorer.views.GisView;
import com.nettom.ace.ucmdb.ui.explorer.views.HomeExplorerView;
import com.nettom.ace.ucmdb.ui.explorer.views.HubSiteView;
import com.nettom.ace.ucmdb.ui.explorer.views.InvELineHistoryView;
import com.nettom.ace.ucmdb.ui.explorer.views.InvIPDatav6AddressView;
import com.nettom.ace.ucmdb.ui.explorer.views.InvIPRangeAddressView;
import com.nettom.ace.ucmdb.ui.explorer.views.InvServiceAccountView;
import com.nettom.ace.ucmdb.ui.explorer.views.InvTrLinkView;
import com.nettom.ace.ucmdb.ui.explorer.views.MatrixResourceUsageView;
import com.nettom.ace.ucmdb.ui.explorer.views.OLTSubscriberView;
import com.nettom.ace.ucmdb.ui.explorer.views.OdfConfigurationView;
import com.nettom.ace.ucmdb.ui.explorer.views.RanBsNodeView;
import com.nettom.ace.ucmdb.ui.explorer.views.SiteMilestoneView;
import com.nettom.ace.ucmdb.ui.explorer.views.SitePowerCoolingView;
import com.nettom.ace.ucmdb.ui.explorer.views.StaticAdslView;
import com.nettom.ace.ucmdb.ui.explorer.views.StaticDhcpIpView;
import com.nettom.ace.ucmdb.ui.explorer.views.StaticIllView;
import com.nettom.ace.ucmdb.ui.explorer.views.StaticIpPrefixView;
import com.nettom.ace.ucmdb.ui.explorer.views.StaticNgoossView;
import com.nettom.ace.ucmdb.ui.explorer.views.TrLinkE1StatusView;
import com.nettom.ace.ucmdb.ui.explorer.views.TrLinkVCStatusView;
import com.nettom.ace.ucmdb.ui.explorer.views.TributariesConfigurationView;
import com.nettom.ace.ucmdb.ui.explorer.views.VsatView;
import com.nettom.ace.ucmdb.ui.page.DashboardPage;
import com.nettom.ace.ucmdb.ui.page.ElementAdditionalInformationPage;
import com.nettom.ace.ucmdb.ui.page.SiteComponentPage;
import com.nettom.ace.ucmdb.ui.security.UserServiceHandler;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.InventoryHomeView;
import com.nettom.ace.ucmdb.ui.views.container.adm.InvAdmViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.atmswitches.InvAtmSwitchViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.bsc.InvBscViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.bts.InvBtsViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ccinformation.InvCCInformationViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.circuittraffic.CircuitTrafficViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.coaxcable.CoaxCableViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.configuredring.InvConfiguredRingViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.coppercable.CopperCableViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe.CopperDistributionFrameAssetHistoryContainer;
import com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe.InvCopperDistributionFrameViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.coreelement.InvCoreElementViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.crlog.CrLogViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.customer.CustomerViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.customizedconfigurationtemplates.CustomizedConfigurationTemplatesViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.dot1q.Dot1QVlanViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.dxx.InvDxxViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.elementsstatus.NepStatusAttributesConfigurationViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.elementsstatus.NetStatusConfigurationViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.enodeb.InvENodeBViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ethernetswitch.InvEthernetSwitchViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe.InvFiberDistributionFrameViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.focable.FoCableViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ggsn.InvGgsnViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.gnodeb.InvGNodeBViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.hlr.InvHlrViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.hss.InvHssViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.idu.InvIduViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.internallinks.InvInternalLinkViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ipclocks.InvIpclkViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.lambda.InvLambdaViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.lambdaroute.LambdaRouteHopViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.lambdaservice.LambdaServiceViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mask.InvMasksViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mdu.InvMduViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mfs.InvMfsViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mgw.InvMgwViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.misctraffic.InvMiscTrafficViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mme.InvMmeViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.msc.InvMscViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mss.InvMssViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mta.InvMtaViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.nepgeneralpreferences.NamingRulesViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.nepgeneralpreferences.VersionManagementViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.nodeb.InvNodeBViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.nodesroutescontainer.NodeRoutesReportContainer;
import com.nettom.ace.ucmdb.ui.views.container.nodesroutescontainer.TrLinkRoutesReportContainer;
import com.nettom.ace.ucmdb.ui.views.container.ont.InvOntViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.opticalsplitter.InvOpticalSplitterViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ospathways.OspPathwaysViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.passivecategory.PassiveCategoryCatalogViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.passivecategory.PassiveCategoryNodeViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.passivecategory.PassiveCategoryStatusConfigurationViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.passivenode.InvPassiveCatalogViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.pgw.InvPgwViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ranbs.RanBsVNodeViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.rancontroller.InvRanControllerViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.repeater.InvRepeaterViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.rnc.InvRncViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.router.InvRouterViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.sgsn.InvSgsnViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.sgw.InvSgwViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.site.InvSiteViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.site.SiteHistoryView;
import com.nettom.ace.ucmdb.ui.views.container.sitehistory.SiteHistoryViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.siteoverlapping.InvSiteOverlappingViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.smartextension.InvSmartExtensionViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.splicemodules.InvSpliceModulesViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.IPDataViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.NetworkServiceProvisioningViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.systempreferences.SystemPreferencesEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.tac.InvTacViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.threeglac.InvThreeGLacViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.threegrac.InvThreeGRacViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.traffic.TrafficReportContainer;
import com.nettom.ace.ucmdb.ui.views.container.transmissionlink.InvTrLinkContainer;
import com.nettom.ace.ucmdb.ui.views.container.trau.InvTrauViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.trauboard.InvTrauBoardViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.twoglac.InvTwoGLacViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.twograc.InvTwoGRacViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.vpn.InvVpnViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.wdm.InvWdmViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.xdslbox.InvXDSLBoxViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.xdslsplitter.InvXDSLSplitterViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.zone.InvZoneViewContainer;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.spring.annotation.VaadinSessionScope;

/**
 * @author majouz
 *
 */
@VaadinSessionScope
@SpringComponent
public class DefaultViewManager implements Serializable {

	private static final long serialVersionUID = 9145134001189035696L;

	@Autowired
	private UserServiceHandler userServiceHandler;

	protected void navigate(Class<? extends Component> targetClass) {
		navigate(targetClass, null);
	}

	protected void navigate(Class<? extends Component> targetClass, String actionKey) {
		if (targetClass != null)
			UcmdbUIUtils.navigate(targetClass);

		if (actionKey != null)
			userServiceHandler.createEvent(actionKey);
	}

	protected void navigate(String targetRoute) {
		navigate(targetRoute, null);
	}

	protected void navigate(String targetRoute, String actionKey) {
		if (targetRoute != null)
			UcmdbUIUtils.navigate(targetRoute);

		if (actionKey != null)
			userServiceHandler.createEvent(actionKey);
	}

	public void showHomePage() {
		navigate(AppConst.PAGE_HOME);
	}

	public void showLogoutPage() {
		userServiceHandler.logout();
	}

	public static void showExplorerPage() {
		UcmdbUIUtils.navigate(InventoryHomeView.class);
	}

	public static void showBtsReport() {
		UcmdbUIUtils.navigate(InvBtsViewContainer.class);
	}

	public static void showNetworkServiceProvisioningReport() {
		UcmdbUIUtils.navigate(NetworkServiceProvisioningViewContainer.class);
	}

	public static void showRepeaterReport() {
		UcmdbUIUtils.navigate(InvRepeaterViewContainer.class);
	}

	public static void showNodeBReport() {
		UcmdbUIUtils.navigate(InvNodeBViewContainer.class);
	}

	public static void showBscReport() {
		UcmdbUIUtils.navigate(InvBscViewContainer.class);
	}

	public static void showGnodeBsReport() {
		UcmdbUIUtils.navigate(InvGNodeBViewContainer.class);
	}

	public static void showENodeBReport() {
		UcmdbUIUtils.navigate(InvENodeBViewContainer.class);
	}

	public static void showSgwReport() {
		UcmdbUIUtils.navigate(InvSgwViewContainer.class);
	}

	public static void showRncReport() {
		UcmdbUIUtils.navigate(InvRncViewContainer.class);
	}

	public static void showCoreElementReport() {
		UcmdbUIUtils.navigate(InvCoreElementViewContainer.class);
	}

	public static void showTrauReport() {
		UcmdbUIUtils.navigate(InvTrauViewContainer.class);
	}

	public static void showMssReport() {
		UcmdbUIUtils.navigate(InvMssViewContainer.class);
	}

	public static void showSranControllerReport() {
		UcmdbUIUtils.navigate(InvRanControllerViewContainer.class);
	}

	public static void showIdusReport() {
		UcmdbUIUtils.navigate(InvIduViewContainer.class);
	}

	public static void showRoutersReport() {
		UcmdbUIUtils.navigate(InvRouterViewContainer.class);
	}

	public static void showMfsReport() {
		UcmdbUIUtils.navigate(InvMfsViewContainer.class);
	}

	public static void showTrauBoardReport() {
		UcmdbUIUtils.navigate(InvTrauBoardViewContainer.class);
	}

	public static void showMscReport() {
		UcmdbUIUtils.navigate(InvMscViewContainer.class);
	}

	public static void showMgwReport() {
		UcmdbUIUtils.navigate(InvMgwViewContainer.class);
	}

	public static void showMmeReport() {
		UcmdbUIUtils.navigate(InvMmeViewContainer.class);
	}

	public static void showSgsnReport() {
		UcmdbUIUtils.navigate(InvSgsnViewContainer.class);
	}

	public static void showGgsnReport() {
		UcmdbUIUtils.navigate(InvGgsnViewContainer.class);
	}

	public static void showHssReport() {
		UcmdbUIUtils.navigate(InvHssViewContainer.class);
	}

	public static void showHlrReport() {
		UcmdbUIUtils.navigate(InvHlrViewContainer.class);
	}

	public static void showPgwReport() {
		UcmdbUIUtils.navigate(InvPgwViewContainer.class);
	}

	public static void showIpclkReport() {
		UcmdbUIUtils.navigate(InvIpclkViewContainer.class);
	}

	public static void showRanBsReport() {
		UcmdbUIUtils.navigate(RanBsNodeView.class);
	}

	public static void showEthernetSwitchReport() {
		UcmdbUIUtils.navigate(InvEthernetSwitchViewContainer.class);
	}

	public static void showWdmReport() {
		UcmdbUIUtils.navigate(InvWdmViewContainer.class);
	}

	public static void showMtaReport() {
		UcmdbUIUtils.navigate(InvMtaViewContainer.class);
	}

	public static void showAdmReport() {
		UcmdbUIUtils.navigate(InvAdmViewContainer.class);
	}

	public static void showAtmSwitchReport() {
		UcmdbUIUtils.navigate(InvAtmSwitchViewContainer.class);
	}

	public static void showSmartExtensionReport() {
		UcmdbUIUtils.navigate(InvSmartExtensionViewContainer.class);
	}

	public static void showDxxReport() {
		UcmdbUIUtils.navigate(InvDxxViewContainer.class);
	}

	public static void showVsatReport() {
		UcmdbUIUtils.navigate(VsatView.class);
	}

	public static void showDdfReport() {
		UcmdbUIUtils.navigate(DdfView.class);
	}

	public static void showDdfConnectivityReport() {
		UcmdbUIUtils.navigate(DdfConnectivityView.class);
	}

	public static void showConfiguredRingReport() {
		UcmdbUIUtils.navigate(InvConfiguredRingViewContainer.class);
	}

	public static void showDxxConfigurationReport() {
		UcmdbUIUtils.navigate(DxxConfigurationView.class);
	}

	public static void showDdfConfigurationReport() {
		UcmdbUIUtils.navigate(DdfConfigurationView.class);
	}

	public static void showMiscTrafficReport() {
		UcmdbUIUtils.navigate(InvMiscTrafficViewContainer.class);
	}

	public static void showAutoDeducedRingReport() {
		UcmdbUIUtils.navigate(AutoDeducedRingView.class);
	}

	public static void showMatrixResourceUsageReport() {
		UcmdbUIUtils.navigate(MatrixResourceUsageView.class);
	}

	public static void showTributariesConfigurationReport() {
		UcmdbUIUtils.navigate(TributariesConfigurationView.class);
	}

	public static void showCapacityPlanningInfoReport() {
		UcmdbUIUtils.navigate(CapacityPlanningInfoView.class);
	}

	public static void showCCInformationReport() {
		UcmdbUIUtils.navigate(InvCCInformationViewContainer.class);
	}

	public static void showAutoDeducedConfiguredRingReport() {
		UcmdbUIUtils.navigate(AutoDeducedConfiguredRingView.class);
	}

	public static void showCopperCableReport() {
		UcmdbUIUtils.navigate(CopperCableViewContainer.class);
	}

	public static void showPreferencesPage() {
		UcmdbUIUtils.navigate(HomeExplorerView.class);
	}

	public static void showTRReport() {
		UcmdbUIUtils.navigate(InvTrLinkContainer.class);
	}

	public static void showInternalLinksReport() {
		UcmdbUIUtils.navigate(InvInternalLinkViewContainer.class);
	}

	public static void showTrLinkE1StatusReport() {
		UcmdbUIUtils.navigate(TrLinkE1StatusView.class);
	}

	public static void showTrLinkVCStatusReport() {
		UcmdbUIUtils.navigate(TrLinkVCStatusView.class);
	}

	public static void showCoaxCableReport() {
		UcmdbUIUtils.navigate(CoaxCableViewContainer.class);
	}

	public static void showCopperCablesDetailsReport() {
		UcmdbUIUtils.navigate(CopperCablesDetailsView.class);
	}

	public static void showSpliceModulesReport() {
		UcmdbUIUtils.navigate(InvSpliceModulesViewContainer.class);
	}

	public static void showMasksReport() {
		UcmdbUIUtils.navigate(InvMasksViewContainer.class);
	}

	public static void showOspPathwayReport() {
		UcmdbUIUtils.navigate(OspPathwaysViewContainer.class);
	}

	public static void showOntReport() {
		UcmdbUIUtils.navigate(InvOntViewContainer.class);
	}

	public static void showCopperDistributionFrameMagazineReport() {
		UcmdbUIUtils.navigate(CopperDistributionFrameMagazineView.class);
	}

	public static void showCopperDistributionFrameCabinetReport() {
		UcmdbUIUtils.navigate(CopperDistributionFrameCabinetView.class);
	}

	public static void showFiberDistributionFrameMagazineReport() {
		UcmdbUIUtils.navigate(FiberDistributionFrameMagazineView.class);
	}

	public static void showFiberDistributionFrameCabinetReport() {
		UcmdbUIUtils.navigate(FiberDistributionFrameCabinetView.class);
	}

	public static void showOpticalSplitterReport() {
		UcmdbUIUtils.navigate(InvOpticalSplitterViewContainer.class);
	}

	public static void showMduReport() {
		UcmdbUIUtils.navigate(InvMduViewContainer.class);
	}

	public static void showFOCableReport() {
		UcmdbUIUtils.navigate(FoCableViewContainer.class);
	}

	public static void showCopperDistributionFrameReport() {
		UcmdbUIUtils.navigate(InvCopperDistributionFrameViewContainer.class);
	}

	public static void showFiberDistributionFrameReport() {
		UcmdbUIUtils.navigate(InvFiberDistributionFrameViewContainer.class);
	}

	public static void showDistributionFrameConnectivityReport() {
		UcmdbUIUtils.navigate(DistributionFrameConnectivityView.class);
	}

	public static void showCoaxCableDetailsReport() {
		UcmdbUIUtils.navigate(CoaxCableDetailsView.class);
	}

	public static void showFOCableDetailsReport() {
		UcmdbUIUtils.navigate(FOCableDetailsView.class);
	}

	public static void showOLTSubscriberReport() {
		UcmdbUIUtils.navigate(OLTSubscriberView.class);
	}

	public static void showXDSLBoxReport() {
		UcmdbUIUtils.navigate(InvXDSLBoxViewContainer.class);
	}

	public static void showXDSLSplitterReport() {
		UcmdbUIUtils.navigate(InvXDSLSplitterViewContainer.class);
	}

	public static void showOdfConfigurationReport() {
		UcmdbUIUtils.navigate(OdfConfigurationView.class);
	}

	public static void showGisReport() {
		UcmdbUIUtils.navigate(GisView.class);
	}

	public static void showExchangeReport() {
		UcmdbUIUtils.navigate(ExchangeView.class);
	}

	public static void showSiteReport() {
		UcmdbUIUtils.navigate(InvSiteViewContainer.class);
	}

	public static void showPassiveCatalogReport() {
		UcmdbUIUtils.navigate(InvPassiveCatalogViewContainer.class);
	}

	public static void showRanBsNodeReport() {
		UcmdbUIUtils.navigate(RanBsVNodeViewContainer.class);
	}

	public static void showSiteComponentReport() {
		UcmdbUIUtils.navigate(SiteComponentPage.class);

	}

	public static void showHubSiteReport() {
		UcmdbUIUtils.navigate(HubSiteView.class);
	}

	public static void showSitePowerCoolingReport() {
		UcmdbUIUtils.navigate(SitePowerCoolingView.class);
	}

	public static void showZoneReport() {
		UcmdbUIUtils.navigate(InvZoneViewContainer.class);
	}

	public static void showAdditionalInformationReport() {
		UcmdbUIUtils.navigate(ElementAdditionalInformationPage.class);
	}

	public static void showDashboard() {
		UcmdbUIUtils.navigate(DashboardPage.class);
	}

	public static void showVPNReport() {
		UcmdbUIUtils.navigate(InvVpnViewContainer.class);
	}

	public static void showCircuitTrafficReport() {
		UcmdbUIUtils.navigate(CircuitTrafficViewContainer.class);
	}

	public static void showThreeGRoutingAreaReport() {
		UcmdbUIUtils.navigate(InvThreeGRacViewContainer.class);
	}

	public static void showTwoGRoutingAreaReport() {
		UcmdbUIUtils.navigate(InvTwoGRacViewContainer.class);
	}

	public static void showThreeGLocationAreaReport() {
		UcmdbUIUtils.navigate(InvThreeGLacViewContainer.class);
	}

	public static void showTwoGLocationAreaReport() {
		UcmdbUIUtils.navigate(InvTwoGLacViewContainer.class);
	}

	public static void showCostumerReport() {
		UcmdbUIUtils.navigate(CustomerViewContainer.class);
	}

	public static void showDot1QVlanReport() {
		UcmdbUIUtils.navigate(Dot1QVlanViewContainer.class);
	}

	public static void showIPv4Edit() {
		UcmdbUIUtils.navigate(IPDataViewContainer.class);
	}

	public static void showIPv6Edit() {
		UcmdbUIUtils.navigate(InvIPDatav6AddressView.class);
	}

	public static void showIPRangeEdit() {
		UcmdbUIUtils.navigate(InvIPRangeAddressView.class);
	}

	public static void showAdslReport() {
		UcmdbUIUtils.navigate(StaticAdslView.class);
	}

	public static void showIllReport() {
		UcmdbUIUtils.navigate(StaticIllView.class);
	}

	public static void showPublicIpPrefixReport() {
		UcmdbUIUtils.navigate(StaticIpPrefixView.class);
	}

	public static void showDhcpIpReport() {
		UcmdbUIUtils.navigate(StaticDhcpIpView.class);
	}

	public static void showNgoossReport() {
		UcmdbUIUtils.navigate(StaticNgoossView.class);
	}

	public static void showTrackingAreaReport() {
		UcmdbUIUtils.navigate(InvTacViewContainer.class);
	}

	public static void showLambdaReport() {
		UcmdbUIUtils.navigate(InvLambdaViewContainer.class);
	}

	public static void showLambdaSReport() {
		UcmdbUIUtils.navigate(LambdaServiceViewContainer.class);
	}

	public static void showLambdaRouteReport() {
		UcmdbUIUtils.navigate(LambdaRouteHopViewContainer.class);
	}

	public static void showCrLogEdit() {
		UcmdbUIUtils.navigate(CrLogViewContainer.class);
	}

	public static void showServiceAccountNoReport() {
		UcmdbUIUtils.navigate(InvServiceAccountView.class);
	}

	public static void showSiteMilestonesReport() {
		UcmdbUIUtils.navigate(SiteMilestoneView.class);
	}

	public static void showMdfPortReport() {
		UcmdbUIUtils.navigate(CopperDistributionFramePortView.class);
	}

	public static void showOdfPortReport() {
		UcmdbUIUtils.navigate(FiberDistributionFramePortView.class);
	}

	public static void showPassiveCategoryCatalogReport() {
		UcmdbUIUtils.navigate(PassiveCategoryCatalogViewContainer.class);
	}

	public static void showPassiveCategoryNodeReport() {
		UcmdbUIUtils.navigate(PassiveCategoryNodeViewContainer.class);
	}

	public static void showNamingRulesReport() {
		UcmdbUIUtils.navigate(NamingRulesViewContainer.class);
	}

	public static void customizedConfigurationTemplatesReport() {
		UcmdbUIUtils.navigate(CustomizedConfigurationTemplatesViewContainer.class);
	}

	public static void systemPreferencesReport() {
		UcmdbUIUtils.navigate(SystemPreferencesEditContainer.class);
	}

	public static void showPassiveCategoryStatusConfigurationReport() {
		UcmdbUIUtils.navigate(PassiveCategoryStatusConfigurationViewContainer.class);
	}

	public static void showNetStatusConfigurationReport() {
		UcmdbUIUtils.navigate(NetStatusConfigurationViewContainer.class);
	}

	public static void showStatusElementsConfigurationReport() {
		UcmdbUIUtils.navigate(NepStatusAttributesConfigurationViewContainer.class);
	}

	public static void showSiteHisotryReport() {
		UcmdbUIUtils.navigate(SiteHistoryViewContainer.class);
	}

	public static void showLinkHistoryReport() {
		UcmdbUIUtils.navigate(InvTrLinkView.class);
	}

	public static void showNodesRoutesReport() {
		UcmdbUIUtils.navigate(NodeRoutesReportContainer.class);
	}

	public static void showELineHistoryReport() {
		UcmdbUIUtils.navigate(InvELineHistoryView.class);
	}

	public static void showNodeTrafficReport() {
		UcmdbUIUtils.navigate(NodeTrafficContainer.class);
	}

	public static void showTrafficReport() {
		UcmdbUIUtils.navigate(TrafficReportContainer.class);
	}

	public static void showTrLinkRoutesReport() {
		UcmdbUIUtils.navigate(TrLinkRoutesReportContainer.class);
	}

	public static void showSiteOverlappingReport() {
		UcmdbUIUtils.navigate(InvSiteOverlappingViewContainer.class);
	}

	public static void showVersionManagement() {
		UcmdbUIUtils.navigate(VersionManagementViewContainer.class);
	}

	public static void showSiteHistory() {
		UcmdbUIUtils.navigate(SiteHistoryView.class);
	}

	public static void showCopperDistributionFrameAssetHistory() {
		UcmdbUIUtils.navigate(CopperDistributionFrameAssetHistoryContainer.class);
	}
}
