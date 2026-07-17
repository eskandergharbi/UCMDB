package com.nettom.ace.ucmdb.ui.utils;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.nettom.ace.ucmdb.domain.interceptor.UserServiceDelegate;
import com.nettom.ace.ucmdb.domain.manager.dwdm.PhysicalConnectivityManager;
import com.nettom.ace.ucmdb.domain.repository.version.CategoryService;
import com.nettom.ace.ucmdb.domain.service.AdmService;
import com.nettom.ace.ucmdb.domain.service.AtmSwitchServcie;
import com.nettom.ace.ucmdb.domain.service.AttributeService;
import com.nettom.ace.ucmdb.domain.service.BTSService;
import com.nettom.ace.ucmdb.domain.service.BscService;
import com.nettom.ace.ucmdb.domain.service.CommandService;
import com.nettom.ace.ucmdb.domain.service.CoreElementService;
import com.nettom.ace.ucmdb.domain.service.CustomerService;
import com.nettom.ace.ucmdb.domain.service.DashboardService;
import com.nettom.ace.ucmdb.domain.service.DxxService;
import com.nettom.ace.ucmdb.domain.service.ENodeBService;
import com.nettom.ace.ucmdb.domain.service.EthernetSwitchService;
import com.nettom.ace.ucmdb.domain.service.FunctionalRoleService;
import com.nettom.ace.ucmdb.domain.service.GgsnService;
import com.nettom.ace.ucmdb.domain.service.GsmLocationAreaService;
import com.nettom.ace.ucmdb.domain.service.GsmRoutingAreaService;
import com.nettom.ace.ucmdb.domain.service.HlrService;
import com.nettom.ace.ucmdb.domain.service.HqCeRelationService;
import com.nettom.ace.ucmdb.domain.service.HsrpRecordService;
import com.nettom.ace.ucmdb.domain.service.HssService;
import com.nettom.ace.ucmdb.domain.service.IduService;
import com.nettom.ace.ucmdb.domain.service.InvPowerBudgetingService;
import com.nettom.ace.ucmdb.domain.service.InvUsedVlanService;
import com.nettom.ace.ucmdb.domain.service.LambdaRouteHopService;
import com.nettom.ace.ucmdb.domain.service.LambdaRouteService;
import com.nettom.ace.ucmdb.domain.service.LogicalConnectionParticipantService;
import com.nettom.ace.ucmdb.domain.service.LogicalConnectionService;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.LteCellService;
import com.nettom.ace.ucmdb.domain.service.MMEService;
import com.nettom.ace.ucmdb.domain.service.MfsService;
import com.nettom.ace.ucmdb.domain.service.MgwService;
import com.nettom.ace.ucmdb.domain.service.MscService;
import com.nettom.ace.ucmdb.domain.service.MssService;
import com.nettom.ace.ucmdb.domain.service.MultiTechnologyAccessService;
import com.nettom.ace.ucmdb.domain.service.NamingRulesService;
import com.nettom.ace.ucmdb.domain.service.NeAssociationService;
import com.nettom.ace.ucmdb.domain.service.NepGeneralPreferencesService;
import com.nettom.ace.ucmdb.domain.service.NepStatusAttributeService;
import com.nettom.ace.ucmdb.domain.service.NetStatusService;
import com.nettom.ace.ucmdb.domain.service.NodeBService;
import com.nettom.ace.ucmdb.domain.service.NodeCabinetService;
import com.nettom.ace.ucmdb.domain.service.NpsZoneService;
import com.nettom.ace.ucmdb.domain.service.OdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.OperatorService;
import com.nettom.ace.ucmdb.domain.service.PassiveElementService;
import com.nettom.ace.ucmdb.domain.service.PassiveElementStatusService;
import com.nettom.ace.ucmdb.domain.service.PathMwService;
import com.nettom.ace.ucmdb.domain.service.PcuCardService;
import com.nettom.ace.ucmdb.domain.service.PgwService;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.domain.service.PointCodeService;
import com.nettom.ace.ucmdb.domain.service.RanBsNodeService;
import com.nettom.ace.ucmdb.domain.service.RanLogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.RncService;
import com.nettom.ace.ucmdb.domain.service.RoleService;
import com.nettom.ace.ucmdb.domain.service.RouterService;
import com.nettom.ace.ucmdb.domain.service.RsvpService;
import com.nettom.ace.ucmdb.domain.service.SGWService;
import com.nettom.ace.ucmdb.domain.service.SRanControllerService;
import com.nettom.ace.ucmdb.domain.service.SgsnService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.SmartExtensionService;
import com.nettom.ace.ucmdb.domain.service.SubNetStatusService;
import com.nettom.ace.ucmdb.domain.service.SubscriberService;
import com.nettom.ace.ucmdb.domain.service.ThreeGLocationAreaService;
import com.nettom.ace.ucmdb.domain.service.ThreeGRoutingAreaService;
import com.nettom.ace.ucmdb.domain.service.TranceiverService;
import com.nettom.ace.ucmdb.domain.service.TransmissionLinkService;
import com.nettom.ace.ucmdb.domain.service.TrauBoardService;
import com.nettom.ace.ucmdb.domain.service.TrauService;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.domain.service.VlanService;
import com.nettom.ace.ucmdb.domain.service.VpnService;
import com.nettom.ace.ucmdb.domain.service.WdmService;
import com.nettom.ace.ucmdb.domain.service.ZonePointService;
import com.nettom.ace.ucmdb.domain.service.catalog.BoardTypePortService;
import com.nettom.ace.ucmdb.domain.service.catalog.BscTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.BtsTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CabinetTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CabinetTypeSpaceService;
import com.nettom.ace.ucmdb.domain.service.catalog.CircuitTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CoreElementTypeFunctionalRoleService;
import com.nettom.ace.ucmdb.domain.service.catalog.DemarcationTypeViewService;
import com.nettom.ace.ucmdb.domain.service.catalog.ENodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.EquipmentModelCabinetTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.EquipmentModelService;
import com.nettom.ace.ucmdb.domain.service.catalog.GgsnTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.HlrTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.HssTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvManufacturerService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvServiceBandwidthService;
import com.nettom.ace.ucmdb.domain.service.catalog.MgwTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MmeTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MotherBoardTypeBoardTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MotherBoardTypeSlotService;
import com.nettom.ace.ucmdb.domain.service.catalog.MscTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MssTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.NodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.PgwTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ProtectionBoardTypesService;
import com.nettom.ace.ucmdb.domain.service.catalog.RepeaterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RncTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RouterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ServiceBandwidthService;
import com.nettom.ace.ucmdb.domain.service.catalog.SgsnTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SgwTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ShelfTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ShelfTypeSlotService;
import com.nettom.ace.ucmdb.domain.service.common.FixedLineDataServiceProfileService;
import com.nettom.ace.ucmdb.domain.service.common.kpi.InvNepKqiTroubleTicketService;
import com.nettom.ace.ucmdb.domain.service.cr.CrLogService;
import com.nettom.ace.ucmdb.domain.service.cr.InvCrLogService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.MaskService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;
import com.nettom.ace.ucmdb.domain.service.dwdm.lambda.LambdaServiceService;
import com.nettom.ace.ucmdb.domain.service.lambda.LambdaRouteGisService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoFixedService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.ElementCustomizedAttributeService;
import com.nettom.ace.ucmdb.domain.service.network.InvLteCellService;
import com.nettom.ace.ucmdb.domain.service.network.InvMdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.IpclkService;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.MdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;
import com.nettom.ace.ucmdb.domain.service.network.MduService;
import com.nettom.ace.ucmdb.domain.service.network.MiscTrafficService;
import com.nettom.ace.ucmdb.domain.service.network.OdfService;
import com.nettom.ace.ucmdb.domain.service.network.OntService;
import com.nettom.ace.ucmdb.domain.service.network.OpticalSplitterService;
import com.nettom.ace.ucmdb.domain.service.network.RepeaterService;
import com.nettom.ace.ucmdb.domain.service.network.SpliceModuleService;
import com.nettom.ace.ucmdb.domain.service.network.TrackingAreaService;
import com.nettom.ace.ucmdb.domain.service.network.XdslBoxService;
import com.nettom.ace.ucmdb.domain.service.network.XdslSplitterService;
import com.nettom.ace.ucmdb.domain.service.network.mpls.VpnRouterInstanceService;
import com.nettom.ace.ucmdb.domain.service.network.passiveelement.PassiveCatalogService;
import com.nettom.ace.ucmdb.domain.service.network.threeg.InvRegistrationAreaService;
import com.nettom.ace.ucmdb.domain.service.network.threeg.RegistrationAreaService;
import com.nettom.ace.ucmdb.domain.service.network.threeg.ServiceAreaService;
import com.nettom.ace.ucmdb.domain.service.networkservice.InvNetworkServiceProvisionningService;
import com.nettom.ace.ucmdb.domain.service.physicalconfiguration.PortConnectionService;
import com.nettom.ace.ucmdb.domain.service.view.*;
import com.nettom.ace.ucmdb.domain.service.zone.AreaLevelService;
import com.nettom.ace.ucmdb.domain.service.zone.NpsAreaService;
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
import com.nettom.ace.ucmdb.ui.security.UserServiceHandler;

@Component
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class UcmdbServices {
	private static UcmdbServices instance;

	public static UcmdbServices getInstance() {
		return instance;
	}
	@Autowired
	private NeAssociationService neAssociationService;
	@Autowired
	private InvNetworkServiceProvisionningService invNetworkServiceProvisionningService;
	@Autowired
	private FixedLineDataServiceProfileService fixedLineDataServiceProfileService;

	@Autowired
	private RepeaterTypeService repeaterTypeService;
	@Autowired
	private RepeaterService repeaterService;
	@Autowired
	private InvRepeaterService invRepeaterService;
	@Autowired
	private InvFiberDistributionFrameMagazineService invFiberDistributionFrameMagazineService;
	@Autowired
	private InvFiberDistributionFrameCabinetService invFiberDistributionFrameCabinetService;
	@Autowired
	private OdfCabinetService odfCabinetService;
	@Autowired
	private MdfMagazineService mdfMagazineService;
	@Autowired
	private InvMdfMagazineService invMdfMagazineService;
	@Autowired
	private MdfCabinetService mdfCabinetService;
	@Autowired
	private MiscTrafficService miscTrafficService;
	@Autowired
	private InvMiscTrafficService invMiscTrafficService;
	@Autowired
	private AtmSwitchServcie atmSwitchServcie;
	@Autowired
	private MdfService mdfService;
	@Autowired
	private OdfService odfService;
	@Autowired
	private MgwService mgwService;
	@Autowired
	private MscService mscService;
	@Autowired
	private HlrService hlrService;
	@Autowired
	private AreaLevelService areaLevelService;

	@Autowired
	private BscService bscService;
	@Autowired
	private BscTypeService bscTypeService;
	@Autowired
	private BTSService btsService;
	@Autowired
	private BtsTypeService btsTypeService;
	@Autowired
	private CircuitTypeService circuitTypeServices;
	@Autowired
	private DashboardService dashboardService;
	@Autowired
	private ElementAdditionalInfoFixedService elementAdditionalInfoFixedService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private ElementCustomizedAttributeService elementCustomizedAttributeService;
	@Autowired
	private ENodeBService enodeBService;
	@Autowired
	private ENodeBTypeService eNodeBTypeService;
	@Autowired
	private GgsnTypeService ggsnTypeService;
	@Autowired
	private HlrTypeService hlrTypeService;
	@Autowired
	private HssTypeService hssTypeService;
	@Autowired
	private IduService iduService;
	@Autowired
	private InvAccessListRecordService invAccessListRecordService;
	@Autowired
	private InvAdditionalInformationService invAdditionalInformationService;
	@Autowired
	private InvAdmService invAdmService;
	@Autowired
	private InvAdslService invAdslService;
	@Autowired
	private InvAtmSwitchService invAtmSwitchService;
	@Autowired
	private InvBoardService invBoardService;
	@Autowired
	private InvBscService invBscService;
	@Autowired
	private InvBtsService invBtsService;
	@Autowired
	private InvCircuitTrafficService invCircuitTrafficService;
	@Autowired
	private InvCiscoClassMapService invCiscoClassMapService;
	@Autowired
	private InvCiscoPolicyMapService invCiscoPolicyMapService;
	@Autowired
	private InvConfiguredRingService invConfiguredRingService;
	@Autowired
	private InvCopperDistributionFrameService invCopperDistributionFrameService;
	@Autowired
	private InvCoreElementService invCoreElementService;
	@Autowired
	private InvCustomerService invCustomerService;
	@Autowired
	public InvDhcpIpService invDhcpIpService;
	@Autowired
	private InvDot1QVlanService invDot1QVlanService;
	@Autowired
	private InvDxxService invDxxService;
	@Autowired
	private InvENodeBService invENodeBService;
	@Autowired
	private EquipmentModelService equipmentModelService;
	@Autowired
	private InvEthernetSwitchService invEthernetSwitchService;
	@Autowired
	private InvGgsnService invGgsnService;
	@Autowired
	private InvGNodeBService invGNodeBService;
	@Autowired
	private InvGsmCellService invGsmCellService;
	@Autowired
	private InvHlrService invHlrService;
	@Autowired
	private InvHssService invHssService;
	@Autowired
	private InvHuaweiBehaviorService invHuaweiBehaviorService;
	@Autowired
	private InvHuaweiClassifierService invHuaweiClassifierService;
	@Autowired
	private InvHuaweiPolicyService invHuaweiPolicyService;
	@Autowired
	private InvIduService invIduService;
	@Autowired
	private InvIllService invIllService;
	@Autowired
	private InvInterfaceAssociationService invInterfaceAssociationService;
	@Autowired
	private InvIpclkService invIpclkService;
	@Autowired
	private InvIPDataService invIPDataService;
	@Autowired
	private InvIPDataV6Service invIPDataV6Service;
	@Autowired
	private InvIPPrefixRecordService invIPPrefixRecordService;
	@Autowired
	private InvIpPrefixService invIpPrefixService;
	@Autowired
	private InvIPRangeService invIPRangeService;
	@Autowired
	private InvISISService invISISService;
	@Autowired
	private InvLocationAreaService invLocationAreaService;
	@Autowired
	private InvMduService invMduService;
	@Autowired
	private InvMfsService invMfsService;
	@Autowired
	private InvMgwService invMgwService;
	@Autowired
	private InvMmeService invMmeService;
	@Autowired
	private InvMscService invMscService;
	@Autowired
	private InvMssService invMssService;
	@Autowired
	private InvMultiTechnologyAccessService invMultiTechnologyAccessService;
	@Autowired
	private InvNeighbordRecordService invNeighbordRecordService;
	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private InvNgoossService invNgoossService;
	@Autowired
	private InvNodeBService invNodeBService;
	@Autowired
	private InvNodeInterfaceService invNodeInterfaceService;
	@Autowired
	private InvOdfService invOdfService;
	@Autowired
	private InvOntService invOntService;
	@Autowired
	private InvOpticalSplitterService invOpticalSplitterService;
	@Autowired
	private InvPassiveCategoryService invPassiveCategoryService;
	@Autowired
	private InvPassiveElementService invPassiveElementService;
	@Autowired
	private InvPassiveNodeAttributeService invPassiveNodeAttributeService;
	@Autowired
	private InvPgwService invPgwService;
	@Autowired
	private InvPhysicalConfigurationService invPhysicalConfigurationService;
	@Autowired
	private InvQinQMplsVlanService invQinQMplsVlanService;
	@Autowired
	private InvQinQP2PIllVlanService invQinQP2PIllVlanService;
	@Autowired
	private InvQosConfigurationService invQosConfigurationService;
	@Autowired
	private InvRadioAntennaService invRadioAntennaService;
	@Autowired
	private InvRanBsNodeService invRanBsNodeService;
	@Autowired
	private InvRanInterfacePortService invRanInterfacePortService;
	@Autowired
	private InvRanInterfaceService invRanInterfaceService;
	@Autowired
	private InvRingService invRingService;
	@Autowired
	private InvRncService invRncService;
	@Autowired
	private InvRoutePolicyService invRoutePolicyService;
	@Autowired
	private InvRouterService invRouterService;
	@Autowired
	private RouterTypeService routerTypeService;
	@Autowired
	private InvRoutingAreaService invRoutingAreaService;
	@Autowired
	private InvServiceAccountService invServiceAccountService;
	@Autowired
	private InvSgsnService invSgsnService;
	@Autowired
	private InvSgwService invSgwService;
	@Autowired
	private InvSiteComponentService invSiteComponentService;
	@Autowired
	private InvSiteService invSiteService;
	@Autowired
	private InvSmartExtensionService invSmartExtensionService;
	@Autowired
	private InvSRanControllerService invSRanControllerService;
	@Autowired
	private InvThreeGCellService invThreeGCellService;
	@Autowired
	private InvTransmissionLinkService invTransmissionLinkService;
	@Autowired
	private InvTransmissionLinkTypeService invTransmissionLinkTypeService;
	@Autowired
	private InvTrauBoardService invTrauBoardService;
	@Autowired
	private InvTrauService invTrauService;
	@Autowired
	private InvValidRoutingTableService invValidRoutingTableService;
	@Autowired
	private InvVlanService invVlanService;
	@Autowired
	private InvVrfRoutingTableService invVrfRoutingTableService;
	@Autowired
	private InvWarehouseService invWarehouseService;
	@Autowired
	private InvWdmService invWdmService;
	@Autowired
	private InvXDSLBoxService invXDSLBoxService;
	@Autowired
	private InvXDSLSplitterService invXDSLSplitterService;
	@Autowired
	private InvZoneService invZoneService;
	@Autowired
	private LogicalConnectionParticipantService logicalConnectionParticipantService;
	@Autowired
	private LogicalConnectionService logicalConnectionService;
	@Autowired
	private InvManufacturerService manufacturerService;
	@Autowired
	private MgwTypeService mgwTypeService;
	@Autowired
	private MmeTypeService mmeTypeService;
	@Autowired
	private MscTypeService mscTypeService;
	@Autowired
	private MssTypeService mssTypeService;
	@Autowired
	private NepGeneralPreferencesService nepGeneralPreferencesService;
	@Autowired
	private NepStatusAttributeService nepStatusAttributeService;
	@Autowired
	private NetStatusService netStatusService;
	@Autowired
	private NodeBService nodeBService;
	@Autowired
	private NodeBTypeService nodeBTypeService;
	@Autowired
	private NpsAreaService npsAreaService;
	@Autowired
	private NpsZoneService npsZoneService;
	@Autowired
	private OperatorService operatorService;
	@Autowired
	private PassiveElementStatusService passiveElementStatusService;
	@Autowired
	private PgwTypeService pgwTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private RanBsNodeService ranBsNodeService;
	@Autowired
	private RncService rncService;
	@Autowired
	private RncTypeService rncTypeService;
	@Autowired
	private RouterService routerService;
	@Autowired
	private SgsnTypeService sgsnTypeService;
	@Autowired
	private SgwTypeService sgwTypeService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private TransmissionLinkService transmissionLinkService;
	@Autowired
	private InvSlaConfigurationService slaConfigurationService;
	@Autowired
	private SRanControllerService sRanControllerService;
	@Autowired
	private SubNetStatusService subNetStatusService;
	@Autowired
	private UcmdbDataProvider ucmdbDataProvider;
	@Autowired
	private UserServiceDelegate userServiceDelegate;
	@Autowired
	private VersionService versionService;
	@Autowired
	private VlanService vlanService;
	@Autowired
	private ZonePointService zonePointService;
	@Autowired
	private CoreElementService coreElementService;
	@Autowired
	private AdmService admService;
	@Autowired
	private SgsnService sgsnService;
	@Autowired
	private InvNodeCabinetService invNodeCabinetService;
	@Autowired
	private DemarcationTypeViewService demarcationTypeViewService;
	@Autowired
	private WdmService wdmService;
	@Autowired
	private MduService mduService;
	@Autowired
	private MultiTechnologyAccessService multiTechnologyAccessService;
	@Autowired
	private GsmLocationAreaService gsmLocationAreaService;
	@Autowired
	private GsmRoutingAreaService gsmRoutingAreaService;
	@Autowired
	private ThreeGLocationAreaService threeGLocationAreaService;
	@Autowired
	private ThreeGRoutingAreaService threeGRoutingAreaService;
	@Autowired
	private MssService mssService;
	@Autowired
	private GgsnService ggsnService;
	@Autowired
	private SGWService sGWService;
	@Autowired
	private HssService hssService;
	@Autowired
	private OntService ontService;
	@Autowired
	private PgwService pgwService;
	@Autowired
	private MfsService mfsService;
	@Autowired
	private NodeCabinetService nodeCabinetService;
	@Autowired
	private TrauService trauService;
	@Autowired
	private OpticalSplitterService opticalSplitterService;
	@Autowired
	private MMEService mmeService;
	@Autowired
	private EthernetSwitchService ethernetSwitchService;
	@Autowired
	private IpclkService ipclkService;
	@Autowired
	private DxxService dxxService;
	@Autowired
	private TrauBoardService trauBoardService;
	@Autowired
	private XdslBoxService xdslBoxService;
	@Autowired
	private SmartExtensionService smartExtensionService;
	@Autowired
	private InvTrackingAreaService invTrackingAreaService;
	@Autowired
	private TrackingAreaService trackingAreaService;
	@Autowired
	private FunctionalRoleService functionalRoleService;
	@Autowired
	private CoreElementTypeFunctionalRoleService coreElementTypeFunctionalRoleService;
	@Autowired
	private RanLogicalInterfaceService ranLogicalInterfaceService;
	@Autowired
	private XdslSplitterService xdslSplitterService;
	@Autowired
	private InvVpnService invVpnService;
	@Autowired
	private VpnService vpnService;
	@Autowired
	private PointCodeService pointCodeService;
	@Autowired
	private InvLogicalInterfaceService invLogicalInterfaceService;
	@Autowired
	private VpnRouterInstanceService vpnRouterInstanceService;
	@Autowired
	private InvVpnCommandService invVpnCommandService;
	@Autowired
	private ServiceAreaService serviceAreaService;
	@Autowired
	private InvServiceAreaService invServiceAreaService;
	@Autowired
	private RegistrationAreaService registrationAreaService;
	@Autowired
	private InvRegistrationAreaService invRegistrationAreaService;
	@Autowired
	private InvSubInterfaceService invSubInterfaceService;
	@Autowired
	private InvLambdaRouteService invLambdaService;
	@Autowired
	private LambdaRouteGisService lambdaRouteGisService;
	@Autowired
	private InvLambdaServiceService invLambdaSService;
	@Autowired
	private LambdaRouteService lambdaRouteService;
    @Autowired
    private LambdaRouteHopService lambdaRouteHopService;
	@Autowired
	private InvLambdaRouteHopService invLambdaRouteService;
	@Autowired
	private LambdaServiceService lambdaServiceService;
	@Autowired
	private PassiveElementService passiveElementService;
	@Autowired
	private CategoryService categoryService;
	@Autowired
	private LteCellService lteCellService;
	@Autowired
	private InvLteCellService invLteCellService;
	@Autowired
	private CustomerService customerService;
	@Autowired
	private InvCrLogService invCrLogService;
	@Autowired
	private CrLogService crLogService;
	@Autowired
	private PassiveCatalogService passiveCatalogService;
	@Autowired
	private SubscriberService subscriberService;
	@Autowired
	private InvSubscriberService invSubscriberService;
	@Autowired
	private InvNetworkServiceProvisionningService invNetworkServiceInfoService;
	@Autowired
	private InvNepKqiTroubleTicketService invNepKqiTroubleTicketService;
	@Autowired
	private InvHqCeRelationService invHqCeRelationService;
	@Autowired
	private HqCeRelationService hqCeRelationService;
	@Autowired
	private InvServiceBandwidthService invServiceBandwidthService;
	@Autowired
	private ServiceBandwidthService serviceBandwidthService;
	@Autowired
	private InvPowerBudgetingService invPowerBudgetingService;
	@Autowired
	private InvStaticRoutingProtocolService invStaticRoutingProtocolService;
	@Autowired
	private InvOspPathwayService invOspPathwayService;
	@Autowired
	private PathMwService pathMwService;
	@Autowired
	private TranceiverService tranceiverService;
	@Autowired
	private InvCopperCableService invCopperCableService;
	@Autowired
	private InvFOCableService invFOCableService;
	@Autowired
	private OspPathwayService ospPathwayService;
	@Autowired
	private FoCableService foCableService;
	@Autowired
	private CopperCableService copperCableService;
	@Autowired
	private CoaxCableService coaxCableService;
	@Autowired
	private InvUsedVlanService invUsedVlanService;
	@Autowired
	private InvMasksService invMasksService;
	@Autowired
	private MaskService maskService;
	@Autowired
	private InvSpliceModulesService invSpliceModulesService;
	@Autowired
	private SpliceModuleService spliceModuleService;
	@Autowired
	private InvCoaxCableService invCoaxCableService;
	@Autowired
	private CommandService commandService;
	@Autowired
	private UserServiceHandler userServiceHandler;
	@Autowired
	private PhysicalConnectivityManager physicalConnectivityManager;
	@Autowired
	private CabinetTypeService cabinetTypeService;
	@Autowired
	private EquipmentModelCabinetTypeService physicalConfigurationEquipmentModelService;
	@Autowired
	private CabinetTypeSpaceService cabinetTypeSpaceService;
	@Autowired
	private BoardTypePortService boardTypePortService;

	@Autowired
	private EquipmentModelCabinetTypeService equipmentModelCabinetTypeService;
	@Autowired
	private MotherBoardTypeBoardTypeService motherBoardTypeBoardTypeService;
	@Autowired
	private MotherBoardTypeSlotService motherBoardTypeSlotService;
	@Autowired
	private ProtectionBoardTypesService protectionBoardTypesService;
	@Autowired
	private ShelfTypeService shelfTypeService;
	@Autowired
	private ShelfTypeSlotService shelfTypeSlotService;
	@Autowired
	private InvLightPhysicalConfigurationService invLightPhysicalConfigurationService;
	@Autowired
	private InvServiceInstanceInterfaceService invServiceInstanceInterfaceService;
	@Autowired
	private InvCCInformationService invCCInformationService;
	@Autowired
	private AttributeService attributeService;
	@Autowired
	private RoleService roleService;
	@Autowired
	private NamingRulesService namingRulesService;
	@Autowired
	private InvAttributeService invAttributeService;
	@Autowired
	private PortConnectionService portConnectionService;
	
	
	@Autowired
	private ZoneLayerService zoneLayerService;
	@Autowired
	private OspPathwayLayerService ospPathwayLayerService;
	@Autowired
	private FoCableLayerService foCableLayerService;
	@Autowired
	private CoaxCableLayerService coaxCableLayerService;
	@Autowired
	private CopperCableLayerService copperCableLayerService;
	@Autowired
	private AdmLayerService admLayerService;
	@Autowired
	private AtmSwitchLayerService atmSwitchLayerService;
	@Autowired
	private BscLayerService bscLayerService;
	@Autowired
	private BtsLayerService btsLayerService;
	@Autowired
	private CopperDistributionFrameLayerService copperDistributionFrameLayerService;
	@Autowired
	private CoreElementLayerService coreElementLayerService;
	@Autowired
	private DxxLayerService dxxLayerService;
	@Autowired
	private ENodeBLayerService eNodeBLayerService;
	@Autowired
	private EthernetSwitchLayerService ethernetSwitchLayerService;
	@Autowired
	private FiberDistributionFrameLayerService fiberDistributionFrameLayerService;
	@Autowired
	private GgsnLayerService ggsnLayerService;
	@Autowired
	private GNodeBLayerService gNodeBLayerService;
	@Autowired
	private HlrLayerService hlrLayerService;
	@Autowired
	private HssLayerService hssLayerService;
	@Autowired
	private IduLayerService iduLayerService;
	@Autowired
	private IpclkLayerService ipclkLayerService;
	@Autowired
	private IT_MiscLayerService iT_MiscLayerService;
	@Autowired
	private MduLayerService mduLayerService;
	@Autowired
	private MfsLayerService mfsLayerService;
	@Autowired
	private MgwLayerService mgwLayerService;
	@Autowired
	private MmeLayerService mmeLayerService;
	@Autowired
	private MscLayerService mscLayerService;
	@Autowired
	private MssLayerService mssLayerService;
	@Autowired
	private MtaLayerService mtaLayerService;
	@Autowired
	private NodeBLayerService nodeBLayerService;
	@Autowired
	private OntLayerService ontLayerService;
	@Autowired
	private OpticalSplitterLayerService opticalSplitterLayerService;
	@Autowired
	private PgwLayerService pgwLayerService;
	@Autowired
	private RanBsLayerService ranBsLayerService;
	@Autowired
	private RncLayerService rncLayerService;
	@Autowired
	private RouterLayerService routerLayerService;
	@Autowired
	private SgsnLayerService sgsnLayerService;
	@Autowired
	private SgwLayerService sgwLayerService;
	@Autowired
	private SiteLayerService siteLayerService;
	@Autowired
	private SmartExtensionLayerService smartExtensionLayerService;
	@Autowired
	private SRanControllerLayerService sRanControllerLayerService;
	@Autowired
	private TransmissionLinkLayerService transmissionLinkLayerService;
	@Autowired
	private TrauLayerService trauLayerService;
	@Autowired
	private WdmLayerService wdmLayerService;
	@Autowired
	private XdslBoxLayerService xdslBoxLayerService;
	@Autowired
	private XdslSplitterLayerService xdslSplitterLayerService;
	@Autowired
	private PcuCardService pcuCardService;
	@Autowired
	private InvPcuCardService invPcuCardService;
	@Autowired
	private RsvpService rsvpService;
	@Autowired
	private HsrpRecordService hsrpRecordService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private MultiplexingRatioVwService multiplexingRatioVwService;
	
	@PostConstruct
	void init() {
		instance = this;
	}

	public AreaLevelService getAreaLevelService() { return areaLevelService; }  
	public BscService getBscService() { return bscService; }  
	public BscTypeService getBscTypeService() { return bscTypeService; }  
	public BTSService getBtsService() { return btsService; }  
	public BtsTypeService getBtsTypeService() { return btsTypeService; }  
	public CircuitTypeService getCircuitTypeServices() { return circuitTypeServices; }  
	public DashboardService getDashboardService() { return dashboardService; }
	public ElementAdditionalInfoFixedService getElementAdditionalInfoFixedService() { return elementAdditionalInfoFixedService; }  
	public ElementAdditionalInfoService getElementAdditionalInfoService() { return elementAdditionalInfoService; }  
	public ElementCustomizedAttributeService getElementCustomizedAttributeService() { return elementCustomizedAttributeService; }  
	public ENodeBService getEnodeBService() { return enodeBService; }  
	public ENodeBService getENodeBService() { return enodeBService; }  
	public ENodeBTypeService geteNodeBTypeService() { return eNodeBTypeService; }  
	public GgsnTypeService getGgsnTypeService() { return ggsnTypeService; } 
	public HlrTypeService getHlrTypeService() { return hlrTypeService; }  
	public HssTypeService getHssTypeService() { return hssTypeService; }  
	public IduService getIduService() { return iduService; }  
	public InvAccessListRecordService getInvAccessListRecordService() { return invAccessListRecordService; }  
	public InvAdditionalInformationService getInvAdditionalInformationService() { return invAdditionalInformationService; }  
	public InvAdmService getInvAdmService() { return invAdmService; }  
	public InvAdslService getInvAdslService() { return invAdslService; }  
	public InvAtmSwitchService getInvAtmSwitchService() { return invAtmSwitchService; }  
	public InvBoardService getInvBoardService() { return invBoardService; }  
	public InvBscService getInvBscService() { return invBscService; }  
	public InvBtsService getInvBtsService() { return invBtsService; }  
	public InvCircuitTrafficService getInvCircuitTrafficService() { return invCircuitTrafficService; } 
	public InvCiscoClassMapService getInvCiscoClassMapService() { return invCiscoClassMapService; }  
	public InvCiscoPolicyMapService getInvCiscoPolicyMapService() { return invCiscoPolicyMapService; }  
	public InvConfiguredRingService getInvConfiguredRingService() { return invConfiguredRingService; }  
	public InvCopperDistributionFrameService getInvCopperDistributionFrameService() { return invCopperDistributionFrameService; }
	public InvCoreElementService getInvCoreElementService() { return invCoreElementService; }  
	public InvCustomerService getInvCustomerService() { return invCustomerService; }  
	public InvDhcpIpService getInvDhcpIpService() { return invDhcpIpService; }  
	public InvDot1QVlanService getInvDot1QVlanService() { return invDot1QVlanService; }  
	public InvDxxService getInvDxxService() { return invDxxService; }  
	public InvENodeBService getInvENodeBService() { return invENodeBService; }  
	public EquipmentModelService getEquipmentModelService() { return equipmentModelService; }  
	public InvEthernetSwitchService getInvEthernetSwitchService() { return invEthernetSwitchService; }  
	public InvGgsnService getInvGgsnService() { return invGgsnService; }  
	public InvGNodeBService getInvGNodeBService() { return invGNodeBService; }  
	public InvGsmCellService getInvGsmCellService() { return invGsmCellService; }  
	public InvHlrService getInvHlrService() { return invHlrService; }  public InvHssService getInvHssService() { return invHssService; }  
	public InvHuaweiBehaviorService getInvHuaweiBehaviorService() { return invHuaweiBehaviorService; }  
	public InvHuaweiClassifierService getInvHuaweiClassifierService() { return invHuaweiClassifierService; }  
	public InvHuaweiPolicyService getInvHuaweiPolicyService() { return invHuaweiPolicyService; }  
	public InvIduService getInvIduService() { return invIduService; }
	public InvIllService getInvIllService() { return invIllService; }  
	public InvInterfaceAssociationService getInvInterfaceAssociationService() { return invInterfaceAssociationService; }  
	public InvIpclkService getInvIpclkService() { return invIpclkService; }  
	public InvIPDataService getInvIPDataService() { return invIPDataService; }  
	public InvIPDataV6Service getInvIPDataV6Service() { return invIPDataV6Service; }  
	public InvIPPrefixRecordService getInvIPPrefixRecordService() { return invIPPrefixRecordService; }  
	public InvIpPrefixService getInvIpPrefixService() { return invIpPrefixService; }  
	public InvIPRangeService getInvIPRangeService() { return invIPRangeService; }  
	public InvISISService getInvISISService() { return invISISService; }  
	public InvLocationAreaService getInvLocationAreaService() { return invLocationAreaService; }  
	public InvMduService getInvMduService() { return invMduService; }  public InvMfsService getInvMfsService() { return invMfsService; }  
	public InvMgwService getInvMgwService() { return invMgwService; }  public InvMmeService getInvMmeService() { return invMmeService; }  
	public InvMscService getInvMscService() { return invMscService; }  public InvMssService getInvMssService() { return invMssService; }  
	public InvMultiTechnologyAccessService getInvMultiTechnologyAccessService() { return invMultiTechnologyAccessService; }  
	public InvNeighbordRecordService getInvNeighbordRecordService() { return invNeighbordRecordService; }  
	public InvNetworkElementService getInvNetworkElementService() { return invNetworkElementService; }  
	public InvNgoossService getInvNgoossService() { return invNgoossService; }  
	public InvNodeBService getInvNodeBService() { return invNodeBService; }  
	public InvNodeInterfaceService getInvNodeInterfaceService() { return invNodeInterfaceService; }  
	public InvOdfService getInvOdfService() { return invOdfService; } 
	public InvOntService getInvOntService() { return invOntService; }  
	public InvOpticalSplitterService getInvOpticalSplitterService() { return invOpticalSplitterService; }  
	public InvPassiveCategoryService getInvPassiveCategoryService() { return invPassiveCategoryService; }
	public InvPassiveElementService getInvPassiveElementService() { return invPassiveElementService; }  
	public InvPassiveNodeAttributeService getInvPassiveNodeAttributeService() { return invPassiveNodeAttributeService; }  
	public InvPgwService getInvPgwService() { return invPgwService; }  
	public InvPhysicalConfigurationService getInvPhysicalConfigurationService() { return invPhysicalConfigurationService; }  
	public InvQinQMplsVlanService getInvQinQMplsVlanService() { return invQinQMplsVlanService; }  
	public InvQinQP2PIllVlanService getInvQinQP2PIllVlanService() { return invQinQP2PIllVlanService; }  
	public InvQosConfigurationService getInvQosConfigurationService() { return invQosConfigurationService; }  
	public InvRadioAntennaService getInvRadioAntennaService() { return invRadioAntennaService; }  
	public InvRanBsNodeService getInvRanBsNodeService() { return invRanBsNodeService; }  
	public InvRanInterfacePortService getInvRanInterfacePortService() { return invRanInterfacePortService; }  
	public InvRanInterfaceService getInvRanInterfaceService() { return invRanInterfaceService; }  
	public InvRingService getInvRingService() { return invRingService; }  
	public InvRncService getInvRncService() { return invRncService; }  
	public InvRoutePolicyService getInvRoutePolicyService() { return invRoutePolicyService; }  
	public InvRouterService getInvRouterService() { return invRouterService; }  
	public RouterTypeService getRouterTypeService() { return routerTypeService; }  
	public InvRoutingAreaService getInvRoutingAreaService() { return invRoutingAreaService; }  
	public InvServiceAccountService getInvServiceAccountService() { return invServiceAccountService; }  
	public InvSgsnService getInvSgsnService() { return invSgsnService; }  
	public InvSgwService getInvSgwService() { return invSgwService; }  
	public InvSiteComponentService getInvSiteComponentService() { return invSiteComponentService; }  
	public InvSiteService getInvSiteService() { return invSiteService; }  
	public InvSmartExtensionService getInvSmartExtensionService() { return invSmartExtensionService; }  
	public InvSRanControllerService getInvSRanControllerService() { return invSRanControllerService; }  
	public InvThreeGCellService getInvThreeGCellService() { return invThreeGCellService; }  
	public InvTransmissionLinkService getInvTransmissionLinkService() { return invTransmissionLinkService; }
	public InvTransmissionLinkTypeService getInvTransmissionLinkTypeService() { return invTransmissionLinkTypeService; }  
	public InvTrauBoardService getInvTrauBoardService() { return invTrauBoardService; }  
	public InvTrauService getInvTrauService() { return invTrauService; }  
	public InvValidRoutingTableService getInvValidRoutingTableService() { return invValidRoutingTableService; }  
	public InvVlanService getInvVlanService() { return invVlanService; }  
	public InvVrfRoutingTableService getInvVrfRoutingTableService() { return invVrfRoutingTableService; }  
	public InvWarehouseService getInvWarehouseService() { return invWarehouseService; }  
	public InvWdmService getInvWdmService() { return invWdmService; }  
	public InvXDSLBoxService getInvXDSLBoxService() { return invXDSLBoxService; }  
	public InvXDSLSplitterService getInvXdslSplitterService() { return invXDSLSplitterService; }  
	public InvXDSLSplitterService getInvXDSLSplitterService() { return invXDSLSplitterService; }  
	public InvZoneService getInvZoneService() { return invZoneService; }  
	public LogicalConnectionParticipantService getLogicalConnectionParticipantService() { return logicalConnectionParticipantService; }  
	public LogicalConnectionService getLogicalConnectionService() { return logicalConnectionService; }  
	public InvManufacturerService getManufacturerService() { return manufacturerService; }  
	public MgwTypeService getMgwTypeService() { return mgwTypeService; }  
	public MmeTypeService getMmeTypeService() { return mmeTypeService; }  
	public MscTypeService getMscTypeService() { return mscTypeService; }  
	public MssTypeService getMssTypeService() { return mssTypeService; }  
	public NepGeneralPreferencesService getNepGeneralPreferencesService() { return nepGeneralPreferencesService; }  
	public NepStatusAttributeService getNepStatusAttributeService() { return nepStatusAttributeService; }  
	public NetStatusService getNetStatusService() { return netStatusService; }  
	public NodeBService getNodeBService() { return nodeBService; }  
	public NodeBTypeService getNodeBTypeService() { return nodeBTypeService; }  
	public NpsAreaService getNpsAreaService() { return npsAreaService; }
	public NpsZoneService getNpsZoneService() { return npsZoneService; }  
	public OperatorService getOperatorService() { return operatorService; }  
	public PassiveElementStatusService getPassiveElementStatusService() { return passiveElementStatusService; }  
	public PgwTypeService getPgwTypeService() { return pgwTypeService; }  
	public PhysicalConfigurationService getPhysicalConfigurationService() { return physicalConfigurationService; }  
	public RanBsNodeService getRanBsNodeService() { return ranBsNodeService; }  
	public RncService getRncService() { return rncService; }  
	public RncTypeService getRncTypeService() { return rncTypeService; }  
	public RouterService getRouterService() { return routerService; }  
	public SgsnTypeService getSgsnTypeService() { return sgsnTypeService; }  
	public SgwTypeService getSgwTypeService() { return sgwTypeService; }  
	public SiteService getSiteService() { return siteService; }  
	public InvSlaConfigurationService getSlaConfigurationService() { return slaConfigurationService; }  
	public SRanControllerService getsRanControllerService() { return sRanControllerService; }  
	public SRanControllerService getSRanControllerService() { return sRanControllerService; }  
	public SubNetStatusService getSubNetStatusService() { return subNetStatusService; }  
	public UcmdbDataProvider getUcmdbDataProvider() { return ucmdbDataProvider; }  
	public UserServiceDelegate getUserServiceDelegate() { return userServiceDelegate; }  
	public VersionService getVersionService() { return versionService; }  
	public VlanService getVlanService() { return vlanService; }  
	public ZonePointService getZonePointService() { return zonePointService; }  
	public void setInvTransmissionLinkService(InvTransmissionLinkService invTransmissionLinkService) { this.invTransmissionLinkService = invTransmissionLinkService; }  
	public CoreElementService getCoreElementService() { return coreElementService; }  
	public AdmService getAdmService() { return admService; }  
	public InvNodeCabinetService getInvNodeCabinetService() { return invNodeCabinetService; }  
	public DemarcationTypeViewService getDemarcationTypeViewService() { return demarcationTypeViewService; }  
	public SgsnService getSgsnService() { return sgsnService; }  
	public WdmService getWdmService() { return wdmService; }  
	public MduService getMduService() { return mduService; }  
	public MultiTechnologyAccessService getMultiTechnologyAccessService() { return multiTechnologyAccessService; }  
	public MssService getMssService() { return mssService; }  
	public GgsnService getGgsnService() { return ggsnService; }  
	public GsmLocationAreaService getGsmLocationAreaService() { return gsmLocationAreaService; }  
	public ThreeGLocationAreaService getThreeGLocationAreaService() { return threeGLocationAreaService; }  
	public GsmRoutingAreaService getGsmRoutingAreaService() { return gsmRoutingAreaService; }  
	public ThreeGRoutingAreaService getThreeGRoutingAreaService() { return threeGRoutingAreaService; }  
	public SGWService getsGWService() { return sGWService; }  
	public HssService getHssService() { return hssService; }
	public HlrService getHlrService() { return hlrService; }  
	public OntService getOntService() { return ontService; }  
	public PgwService getPgwService() { return pgwService; }  
	public MfsService getMfsService() { return mfsService; }  
	public NodeCabinetService getNodeCabinetService() { return nodeCabinetService; }  
	public MscService getMscService() { return mscService; }  
	public MgwService getMgwService() { return mgwService; }  
	public TrauService getTrauService() { return trauService; }  
	public OpticalSplitterService getOpticalSplitterService() { return opticalSplitterService; }  
	public MMEService getMmeService() { return mmeService; }  
	public EthernetSwitchService getEthernetSwitchService() { return ethernetSwitchService; }  
	public IpclkService getIpclkService() { return ipclkService; }  
	public DxxService getDxxService() { return dxxService; } 
	public TrauBoardService getTrauBoardService() { return trauBoardService; }  
	public XdslBoxService getXdslBoxService() { return xdslBoxService; }  
	public SmartExtensionService getSmartExtensionService() { return smartExtensionService; }  
	public InvTrackingAreaService getInvTrackingAreaService() { return invTrackingAreaService; }  
	public FunctionalRoleService getFunctionalRoleService() { return functionalRoleService; }  
	public TrackingAreaService getTrackingAreaService() { return trackingAreaService; }  
	public CoreElementTypeFunctionalRoleService getCoreElementTypeFunctionalRoleService() { return coreElementTypeFunctionalRoleService; }  
	public RanLogicalInterfaceService getRanLogicalInterfaceService() { return ranLogicalInterfaceService; }  
	public XdslSplitterService getXdslSplitterService() { return xdslSplitterService; }  
	public PointCodeService getPointCodeService() { return pointCodeService; }  
	public OdfService getOdfService() { return odfService; }  
	public InvVpnService getInvVpnService() { return invVpnService; }  
	public VpnService getVpnService() { return vpnService; }  
	public MdfService getMdfService() { return mdfService; }  
	public InvLogicalInterfaceService getInvLogicalInterfaceService() { return invLogicalInterfaceService; }  
	public AtmSwitchServcie getAtmSwitchServcie() { return atmSwitchServcie; }  
	public VpnRouterInstanceService getVpnRouterInstanceService() { return vpnRouterInstanceService; }  
	public InvMiscTrafficService getInvMiscTrafficService() { return invMiscTrafficService; }  
	public MiscTrafficService getMiscTrafficService() { return miscTrafficService; }  
	public InvVpnCommandService getInvVpnCommandService() { return invVpnCommandService; }  
	public MdfCabinetService getMdfCabinetService() { return mdfCabinetService; }  
	public ServiceAreaService getServiceAreaService() { return serviceAreaService; }  
	public InvServiceAreaService getInvServiceAreaService() { return invServiceAreaService; }  
	public RegistrationAreaService getRegistrationAreaService() { return registrationAreaService; }  
	public InvRegistrationAreaService getInvRegistrationAreaService() { return invRegistrationAreaService; }  
	public InvSubInterfaceService getInvSubInterfaceService() { return invSubInterfaceService; }  
	public InvLambdaRouteService getInvLambdaRouteService() { return invLambdaService; }  
	public InvLambdaServiceService getInvLambdaServiceService() { return invLambdaSService; }  
	public LambdaRouteService getLambdaRouteService() { return lambdaRouteService; }  
	public InvLambdaRouteHopService getInvLambdaRouteHopService() { return invLambdaRouteService; }  
	public InvMdfMagazineService getInvMdfMagazineService() { return invMdfMagazineService; }  
	public MdfMagazineService getMdfMagazineService() { return mdfMagazineService; }  
	public OdfCabinetService getOdfCabinetService() { return odfCabinetService; }  
	public InvFiberDistributionFrameCabinetService getInvFiberDistributionFrameCabinetService() { return invFiberDistributionFrameCabinetService; }  
	public LambdaServiceService getLambdaServiceService() { return lambdaServiceService; }  
	public InvFiberDistributionFrameMagazineService getInvFiberDistributionFrameMagazineService() { return invFiberDistributionFrameMagazineService; }  
	public InvRepeaterService getInvRepeaterService() { return invRepeaterService; }  
	public RepeaterService getRepeaterService() { return repeaterService; }
	public RepeaterTypeService getRepeaterTypeService() { return repeaterTypeService; }  
	public PassiveElementService getPassiveElementService() { return passiveElementService; }  
	public CategoryService getCategoryService() { return categoryService; }  
	public LteCellService getLteCellService() { return lteCellService; }  
	public CustomerService getCustomerService() { return customerService; }  
	public InvLteCellService getInvLteCellService() { return invLteCellService; }  
	public InvCrLogService getInvCrLogService() { return invCrLogService; }  
	public CrLogService getCrLogService() { return crLogService; }
	public PassiveCatalogService getPassiveCatalogService() { return passiveCatalogService; }  
	public FixedLineDataServiceProfileService getFixedLineDataServiceProfileService() { return fixedLineDataServiceProfileService; }  
	public SubscriberService getSubscriberService() { return subscriberService; }  
	public InvSubscriberService getInvSubscriberService() { return invSubscriberService; }  
	public InvNepKqiTroubleTicketService getInvNepKqiTroubleTicketService() { return invNepKqiTroubleTicketService; }  
	public InvNetworkServiceProvisionningService getInvNetworkServiceProvisionningService() { return invNetworkServiceProvisionningService; }  
	public InvNetworkServiceProvisionningService getInvNetworkServiceInfoService() { return invNetworkServiceInfoService; }  
	public InvHqCeRelationService getInvHqCeRelationService() { return invHqCeRelationService; }
	public HqCeRelationService getHqCeRelationService() { return hqCeRelationService; }
	public InvServiceBandwidthService getInvServiceBandwidthService() { return invServiceBandwidthService; }  
	public ServiceBandwidthService getServiceBandwidthService() { return serviceBandwidthService; }  
	public TransmissionLinkService getTransmissionLinkService() { return transmissionLinkService; }  
	public InvPowerBudgetingService getInvPowerBudgetingService() { return invPowerBudgetingService; }  
	public InvStaticRoutingProtocolService getInvStaticRoutingProtocolService() { return invStaticRoutingProtocolService; }  
	public InvOspPathwayService getInvOspPathwayService() { return invOspPathwayService; }  public PathMwService getPathMWService() { return pathMwService; }  
	public TranceiverService getTranceiverService() { return tranceiverService; }  
	public PathMwService getPathMwService() { return pathMwService; }  
	public InvCopperCableService getInvCopperCableService() { return invCopperCableService; }
	public InvFOCableService getInvFOCableService() { return invFOCableService; }  
	public OspPathwayService getOspPathwayService() { return ospPathwayService; }  
	public FoCableService getFoCableService() { return foCableService; } 
	public CopperCableService getCopperCableService() { return copperCableService; }  
	public CoaxCableService getCoaxCableService() { return coaxCableService; }  
	public InvUsedVlanService getInvUsedVlanService() { return invUsedVlanService; }  
	public InvMasksService getInvMasksService() { return invMasksService; }  
	public MaskService getMasksService() { return maskService; }  public InvSpliceModulesService getInvSpliceModulesService() { return invSpliceModulesService; }  
	public SpliceModuleService getSpliceModuleService() { return spliceModuleService; }  
	public MaskService getMaskService() { return maskService; }  
	public InvCoaxCableService getInvCoaxCableService() { return invCoaxCableService; }  
	public CommandService getCommandService() { return commandService; }  public UserServiceHandler getUserServiceHandler() { return userServiceHandler; }  
	public PhysicalConnectivityManager getPhysicalConnectivityManager() { return physicalConnectivityManager; }  
	public CabinetTypeService getCabinetTypeService() { return cabinetTypeService; }  
	public EquipmentModelCabinetTypeService getPhysicalConfigurationEquipmentModelService() { return physicalConfigurationEquipmentModelService; }  
	public CabinetTypeSpaceService getCabinetTypeSpaceService() {  return cabinetTypeSpaceService; }  
	public BoardTypePortService getBoardTypePortService() {  return boardTypePortService; }  
	public EquipmentModelCabinetTypeService getEquipmentModelCabinetTypeService() {  return equipmentModelCabinetTypeService; }  
	public MotherBoardTypeBoardTypeService getMotherBoardTypeBoardTypeService() {  return motherBoardTypeBoardTypeService; }  
	public MotherBoardTypeSlotService getMotherBoardTypeSlotService() {  return motherBoardTypeSlotService; }  
	public ProtectionBoardTypesService getProtectionBoardTypesService() {  return protectionBoardTypesService; }  
	public ShelfTypeService getShelfTypeService() {  return shelfTypeService; }  
	public ShelfTypeSlotService getShelfTypeSlotService() {  return shelfTypeSlotService; }  
	public InvLightPhysicalConfigurationService getInvLightPhysicalConfigurationService() { return invLightPhysicalConfigurationService; }  
	public InvServiceInstanceInterfaceService getInvServiceInstanceInterfaceService() { return invServiceInstanceInterfaceService; }  
	public InvCCInformationService getInvCCInformationService() { return invCCInformationService; }  
	public AttributeService getAttributeService() { return attributeService; }  
	public RoleService getRoleService() { return roleService; }  
	public NamingRulesService getNamingRulesService() { return namingRulesService; }  
	public InvAttributeService getInvAttributeService() { return invAttributeService; }  
	public PortConnectionService getPortConnectionService() { return portConnectionService; }
	
	public ZoneLayerService getZoneLayerService() { return zoneLayerService; }
	public OspPathwayLayerService getOspPathwayLayerService() { return ospPathwayLayerService; }
	public FoCableLayerService getFoCableLayerService() { return foCableLayerService; }
	public CoaxCableLayerService getCoaxCableLayerService() { return coaxCableLayerService; }
	public CopperCableLayerService getCopperCableLayerService() { return copperCableLayerService; }
	public AdmLayerService getAdmLayerService() {return admLayerService;}
	public AtmSwitchLayerService getAtmSwitchLayerService() { return atmSwitchLayerService; }
	public BscLayerService getBscLayerService() { return bscLayerService; }
	public BtsLayerService getBtsLayerService() { return btsLayerService; }

	public CopperDistributionFrameLayerService getCopperDistributionFrameLayerService() {
		return copperDistributionFrameLayerService;
	}

	public CoreElementLayerService getCoreElementLayerService() {
		return coreElementLayerService;
	}

	public DxxLayerService getDxxLayerService() {
		return dxxLayerService;
	}

	public ENodeBLayerService geteNodeBLayerService() {
		return eNodeBLayerService;
	}

	public EthernetSwitchLayerService getEthernetSwitchLayerService() {
		return ethernetSwitchLayerService;
	}

	public FiberDistributionFrameLayerService getFiberDistributionFrameLayerService() {
		return fiberDistributionFrameLayerService;
	}

	public GgsnLayerService getGgsnLayerService() {
		return ggsnLayerService;
	}

	public GNodeBLayerService getgNodeBLayerService() {
		return gNodeBLayerService;
	}

	public HlrLayerService getHlrLayerService() {
		return hlrLayerService;
	}

	public HssLayerService getHssLayerService() {
		return hssLayerService;
	}

	public IduLayerService getIduLayerService() {
		return iduLayerService;
	}

	public IpclkLayerService getIpclkLayerService() {
		return ipclkLayerService;
	}

	public IT_MiscLayerService getiT_MiscLayerService() {
		return iT_MiscLayerService;
	}

	public MduLayerService getMduLayerService() {
		return mduLayerService;
	}

	public MfsLayerService getMfsLayerService() {
		return mfsLayerService;
	}

	public MgwLayerService getMgwLayerService() {
		return mgwLayerService;
	}

	public MmeLayerService getMmeLayerService() {
		return mmeLayerService;
	}

	public MscLayerService getMscLayerService() {
		return mscLayerService;
	}

	public MssLayerService getMssLayerService() {
		return mssLayerService;
	}

	public MtaLayerService getMtaLayerService() {
		return mtaLayerService;
	}

	public NodeBLayerService getNodeBLayerService() {
		return nodeBLayerService;
	}

	public OntLayerService getOntLayerService() {
		return ontLayerService;
	}

	public OpticalSplitterLayerService getOpticalSplitterLayerService() {
		return opticalSplitterLayerService;
	}

	public PgwLayerService getPgwLayerService() {
		return pgwLayerService;
	}

	public RanBsLayerService getRanBsLayerService() {
		return ranBsLayerService;
	}

	public RncLayerService getRncLayerService() {
		return rncLayerService;
	}

	public RouterLayerService getRouterLayerService() {
		return routerLayerService;
	}

	public SgsnLayerService getSgsnLayerService() {
		return sgsnLayerService;
	}

	public SgwLayerService getSgwLayerService() {
		return sgwLayerService;
	}

	public SiteLayerService getSiteLayerService() {
		return siteLayerService;
	}

	public SmartExtensionLayerService getSmartExtensionLayerService() {
		return smartExtensionLayerService;
	}

	public SRanControllerLayerService getsRanControllerLayerService() {
		return sRanControllerLayerService;
	}

	public TransmissionLinkLayerService getTransmissionLinkLayerService() {
		return transmissionLinkLayerService;
	}

	public TrauLayerService getTrauLayerService() {
		return trauLayerService;
	}

	public WdmLayerService getWdmLayerService() {
		return wdmLayerService;
	}

	public XdslBoxLayerService getXdslBoxLayerService() {
		return xdslBoxLayerService;
	}

	public XdslSplitterLayerService getXdslSplitterLayerService() {
		return xdslSplitterLayerService;
	}

	public PcuCardService getPcuCardService() {
		return pcuCardService;
	}

	public InvPcuCardService getInvPcuCardService() {
		return invPcuCardService;
	}
	
	public RsvpService getRsvpService() {
		return rsvpService;
	}
	
	public HsrpRecordService getHsrpRecordService() {
		return hsrpRecordService;
	}
	public  LogicalInterfaceService getLogicalInterfaceService() { return logicalInterfaceService; }

    public LambdaRouteHopService getLambdaRouteHopService() {
       return lambdaRouteHopService;
    }

	public MultiplexingRatioVwService getMultiplexingRatioVwService() {
		 return multiplexingRatioVwService;
	}
	public NeAssociationService getNeAssociationService() {
	    return neAssociationService;
	}
	
	public LambdaRouteGisService getLambdaRouteGisService() {
		return lambdaRouteGisService;
	}

}
