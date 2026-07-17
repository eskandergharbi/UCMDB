package com.nettom.ace.ucmdb.utils;



import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.nettom.ace.history.service.AssetChangeLogService;
import com.nettom.ace.history.service.ChangeLogService;
import com.nettom.ace.ucmdb.domain.interceptor.UserServiceDelegate;
import com.nettom.ace.ucmdb.domain.manager.ConnectionAndPortsManager;
import com.nettom.ace.ucmdb.domain.repository.version.CategoryService;
import com.nettom.ace.ucmdb.domain.service.*;
import com.nettom.ace.ucmdb.domain.service.catalog.AdmTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.AntennaArmTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.AntennaSupportTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.AtmSwitchTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.BoardTypeEquipmentProtectionService;
import com.nettom.ace.ucmdb.domain.service.catalog.BoardTypePortService;
import com.nettom.ace.ucmdb.domain.service.catalog.BoardTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.BoardTypeTranceiverService;
import com.nettom.ace.ucmdb.domain.service.catalog.BscTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.BtsTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CabinetTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CircuitTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CombinerTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CopperDistributionFrameTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CoreelementTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.DxxTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ENodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.EquipmentModelCabinetTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.EquipmentModelService;
import com.nettom.ace.ucmdb.domain.service.catalog.EthernetSwitchTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.FeederTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.GNodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.GgsnTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.HlrTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.HssTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.IduTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.InternalLinkTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvBoardTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvManufacturerService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvServiceBandwidthService;
import com.nettom.ace.ucmdb.domain.service.catalog.IpclkTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.JumperTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.LeasedLineCatalogService;
import com.nettom.ace.ucmdb.domain.service.catalog.LeasedLineOfferedCapacityService;
import com.nettom.ace.ucmdb.domain.service.catalog.ManufacturerDefaultLinkTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ManufacturerService;
import com.nettom.ace.ucmdb.domain.service.catalog.MaskTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MduTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MfsTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MgwTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MmeTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MotherBoardTypeBoardTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MotherBoardTypeSlotService;
import com.nettom.ace.ucmdb.domain.service.catalog.MscTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MssTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MultiTechnologyAccessTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.NodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.NonLeasedLineLinkService;
import com.nettom.ace.ucmdb.domain.service.catalog.OdfTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.OntTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.OpticalSplitterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.PgwTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RadioAntennaTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RanBsNodeTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RepeaterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RncTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RouterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SRanControllerTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ServiceBandwidthService;
import com.nettom.ace.ucmdb.domain.service.catalog.SgsnTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SgwTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ShelfTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SiteCategoryService;
import com.nettom.ace.ucmdb.domain.service.catalog.SiteManagerService;
import com.nettom.ace.ucmdb.domain.service.catalog.SitePriorityService;
import com.nettom.ace.ucmdb.domain.service.catalog.SmartExtensionTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SpliceModuleTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SplitterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.TmaTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.TmbTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.TransmissionLinkTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.TrauBoardTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.TrauTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.WdmTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.XDSLSplitterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.XdslBoxTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.template.InvPhysConfTemplateService;
import com.nettom.ace.ucmdb.domain.service.common.FixedLineDataServiceProfileService;
import com.nettom.ace.ucmdb.domain.service.common.FnGPONHeaderService;
import com.nettom.ace.ucmdb.domain.service.common.FnPreConnectService;
import com.nettom.ace.ucmdb.domain.service.common.ImportServiceImpl;
import com.nettom.ace.ucmdb.domain.service.common.ServiceTypeConfigurationService;
import com.nettom.ace.ucmdb.domain.service.common.kpi.InvNepKqiTroubleTicketService;
import com.nettom.ace.ucmdb.domain.service.common.kpi.NepKqiService;
import com.nettom.ace.ucmdb.domain.service.common.sla.SlaConfigurationService;
import com.nettom.ace.ucmdb.domain.service.cr.NeCrService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxCableToOspPathwayMappingService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxCableTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxPairService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxSubUnitService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableToOspPathwayMappingService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperPairService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperSubUnitService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoBufferTubeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableToOspPathwayMappingService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoStrandService;
import com.nettom.ace.ucmdb.domain.service.dwdm.LinePropertiesTemplateElementsService;
import com.nettom.ace.ucmdb.domain.service.dwdm.MaskService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspConnectionService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayPointService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.lambda.LambdaPossibilityService;
import com.nettom.ace.ucmdb.domain.service.dwdm.lambda.LambdaServiceService;
import com.nettom.ace.ucmdb.domain.service.failure.RootCauseAnalysisService;
import com.nettom.ace.ucmdb.domain.service.hibernate.AntennaSideArmService;
import com.nettom.ace.ucmdb.domain.service.lambda.LambdaRouteGisService;
import com.nettom.ace.ucmdb.domain.service.mpi.NepMpiService;
import com.nettom.ace.ucmdb.domain.service.network.AccessConfigurationService;
import com.nettom.ace.ucmdb.domain.service.network.AntennaArmService;
import com.nettom.ace.ucmdb.domain.service.network.AntennaOnSiteService;
import com.nettom.ace.ucmdb.domain.service.network.AntennaSupportService;
import com.nettom.ace.ucmdb.domain.service.network.CellService;
import com.nettom.ace.ucmdb.domain.service.network.CgpService;
import com.nettom.ace.ucmdb.domain.service.network.ChannelService;
import com.nettom.ace.ucmdb.domain.service.network.ChanplanService;
import com.nettom.ace.ucmdb.domain.service.network.CombinerService;
import com.nettom.ace.ucmdb.domain.service.network.ConfiguredRingService;
import com.nettom.ace.ucmdb.domain.service.network.CsServiceForNetworkService;
import com.nettom.ace.ucmdb.domain.service.network.CsServiceForVersionService;
import com.nettom.ace.ucmdb.domain.service.network.CsServiceService;
import com.nettom.ace.ucmdb.domain.service.network.DevtrxService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoFixedService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.ElementCustomizedAttributeService;
import com.nettom.ace.ucmdb.domain.service.network.ExchangeService;
import com.nettom.ace.ucmdb.domain.service.network.FeederService;
import com.nettom.ace.ucmdb.domain.service.network.GsmCellBandService;
import com.nettom.ace.ucmdb.domain.service.network.InvLteCellService;
import com.nettom.ace.ucmdb.domain.service.network.InvMdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.IpclkService;
import com.nettom.ace.ucmdb.domain.service.network.IsisAreaPreferencesService;
import com.nettom.ace.ucmdb.domain.service.network.JumperService;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetTypeService;
import com.nettom.ace.ucmdb.domain.service.network.MdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.MdfPortService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;
import com.nettom.ace.ucmdb.domain.service.network.MduService;
import com.nettom.ace.ucmdb.domain.service.network.MiscTrafficService;
import com.nettom.ace.ucmdb.domain.service.network.NpsNetworkService;
import com.nettom.ace.ucmdb.domain.service.network.OdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.OdfPortService;
import com.nettom.ace.ucmdb.domain.service.network.OdfService;
import com.nettom.ace.ucmdb.domain.service.network.OntService;
import com.nettom.ace.ucmdb.domain.service.network.OpticalSplitterService;
import com.nettom.ace.ucmdb.domain.service.network.PsServiceForNetworkService;
import com.nettom.ace.ucmdb.domain.service.network.PsServiceForVersionService;
import com.nettom.ace.ucmdb.domain.service.network.PsServiceService;
import com.nettom.ace.ucmdb.domain.service.network.RadioFreqChannelNumService;
import com.nettom.ace.ucmdb.domain.service.network.RepeaterService;
import com.nettom.ace.ucmdb.domain.service.network.RingNEService;
import com.nettom.ace.ucmdb.domain.service.network.SpliceModuleService;
import com.nettom.ace.ucmdb.domain.service.network.SplitterService;
import com.nettom.ace.ucmdb.domain.service.network.ThreeWayNetworkElementConnectionService;
import com.nettom.ace.ucmdb.domain.service.network.TmaService;
import com.nettom.ace.ucmdb.domain.service.network.TmbService;
import com.nettom.ace.ucmdb.domain.service.network.TrackingAreaService;
import com.nettom.ace.ucmdb.domain.service.network.TrafficUnitService;
import com.nettom.ace.ucmdb.domain.service.network.VersionBackupAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.VersionBackupConfigurationService;
import com.nettom.ace.ucmdb.domain.service.network.XdslBoxService;
import com.nettom.ace.ucmdb.domain.service.network.XdslSplitterService;
import com.nettom.ace.ucmdb.domain.service.network.ericsonidus.EricssonIduIntermediateLinkService;
import com.nettom.ace.ucmdb.domain.service.network.ericsonidus.EricssonIduLogicalSiteParamService;
import com.nettom.ace.ucmdb.domain.service.network.mpls.CloudService;
import com.nettom.ace.ucmdb.domain.service.network.mpls.MplsDetailsService;
import com.nettom.ace.ucmdb.domain.service.network.mpls.VpnRouterInstanceService;
import com.nettom.ace.ucmdb.domain.service.network.mpls.vpn.QosCirService;
import com.nettom.ace.ucmdb.domain.service.network.mpls.vpn.VpnCommandService;
import com.nettom.ace.ucmdb.domain.service.network.mpls.vpn.VpnRangeService;
import com.nettom.ace.ucmdb.domain.service.network.passiveelement.PassiveCatalogService;
import com.nettom.ace.ucmdb.domain.service.network.passiveelement.PassiveElementAttributeTypeValueService;
import com.nettom.ace.ucmdb.domain.service.network.threeg.RegistrationAreaService;
import com.nettom.ace.ucmdb.domain.service.network.threeg.ServiceAreaService;
import com.nettom.ace.ucmdb.domain.service.network.vlan.QinQMplsVlanService;
import com.nettom.ace.ucmdb.domain.service.network.vlan.QinQP2PIllVlanService;
import com.nettom.ace.ucmdb.domain.service.networkservice.InvNetworkServiceProvisionningService;
import com.nettom.ace.ucmdb.domain.service.networkservice.NetworkServiceInfoService;
import com.nettom.ace.ucmdb.domain.service.networkservice.NetworkServiceRequestService;
import com.nettom.ace.ucmdb.domain.service.networkservice.NetworkServiceTrafficPlanService;
import com.nettom.ace.ucmdb.domain.service.nodeInterfaces.AdditionalInfoAttributeTypeService;
import com.nettom.ace.ucmdb.domain.service.nodeInterfaces.ElementCustConfConstraintService;
import com.nettom.ace.ucmdb.domain.service.routereflector.BGPRouteReflectorRecordService;
import com.nettom.ace.ucmdb.domain.service.ucmdberrorimport.UcmdbErrorImportLineService;
import com.nettom.ace.ucmdb.domain.service.ucmdberrorimport.UcmdbErrorImportService;
import com.nettom.ace.ucmdb.domain.service.view.*;
import com.nettom.ace.ucmdb.domain.service.vlan.Dot1QVlanService;
import com.nettom.ace.ucmdb.domain.service.vlan.ReservedVlanService;
import com.nettom.ace.ucmdb.domain.service.zone.AreaLevelService;
import com.nettom.ace.ucmdb.domain.service.zone.NpsAreaService;
import com.nettom.ace.ucmdb.user.service.rest.UAServiceRestClient;

@Component
@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class UcmdbServiceProvider {
	private static UcmdbServiceProvider instance;

	@PostConstruct
	void init() {
		instance = this;
	}

	public static UcmdbServiceProvider getInstance() {
		return instance;
	}
	
	@Autowired
	private IpInterfaceProtocolService ipInterfaceProtocolService;
	@Autowired
	private InvNetworkServiceProvisionningService invNetworkServiceProvisionningService;
	@Autowired
	private QinQServiceOuterVlanService qinQServiceOuterVlanService;
	@Autowired
	private CustomerService customerService;
	@Autowired
	private RepeaterTypeService repeaterTypeService;
	@Autowired
	private InvRepeaterService invRepeaterService;
	@Autowired
	private InvFiberDistributionFrameMagazineService invFiberDistributionFrameMagazineService;
	@Autowired
	private OdfCabinetService odfCabinetService;
	@Autowired
	private OdfMagazineService odfMagazineService;
	@Autowired
	private OdfPortService odfPortService;
	@Autowired
	private InvFiberDistributionFrameCabinetService invFiberDistributionFrameCabinetService;
	@Autowired
	private InvMdfMagazineService invMdfMagazineService;
	@Autowired
	private MdfCabinetService mdfCabinetService;
	@Autowired
	private  DdfCabinetService ddfCabinetService;
	@Autowired
	private MdfMagazineService mdfMagazineService;
	@Autowired
	private MdfPortService mdfPortService;
	@Autowired
	private Role2GControllerService role2GControllerService;
	@Autowired
	private Role3GControllerService role3GControllerService;
	@Autowired
	private ConnectionAndPortsManager connectionAndPortsManager;
	@Autowired
	private VersionService versionService;
	@Autowired
	private DashboardService dashboardService;
	@Autowired
	private BTSService btsService;
	@Autowired
	private RanBsNodeService ranBsNodeService;
	@Autowired
	private InvBtsService invBtsService;
	@Autowired
	private InvSiteService invSiteService;
	@Autowired
	private AreaLevelService areaLevelService;
	@Autowired
	private NpsAreaService npsAreaService;
	@Autowired
	private NepGeneralPreferencesService nepGeneralPreferencesService;
	@Autowired
	private NpsZoneService npsZoneService;
	@Autowired
	private InvPhysicalConfigurationService invPhysicalConfigurationService;
	@Autowired
	private InvAdditionalInformationService invAdditionalInformationService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private InvSiteComponentService invSiteComponentService;
	@Autowired
	private BscService bscService;
	@Autowired
	private OperatorService operatorService;
	@Autowired
	private NetStatusService netStatusService;
	@Autowired
	private BtsTypeService btsTypeService;
	@Autowired
	private InvBscService invBscService;
	@Autowired
	private NodeBTypeService nodeBTypeService;
	@Autowired
	private InvCoreElementService invCoreElementService;
	@Autowired
	private InvNodeBService invNodeBService;
	@Autowired
	private NodeBService nodeBService;
	@Autowired
	private InvRanInterfaceService invRanInterfaceService;
	@Autowired
	private InvRanInterfacePortService invRanInterfacePortService;
	@Autowired
	private NepStatusAttributeService nepStatusAttributeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private InvWarehouseService invWarehouseService;
	@Autowired
	private InvIPDataService invIPDataService;
	@Autowired
	private InvIPDataV6Service invIPDataV6Service;
	@Autowired
	private InvRanBsNodeService invRanBsNodeService;
	@Autowired
	private InvENodeBService invENodeBService;
	@Autowired
	private ENodeBService enodeBService;
	@Autowired
	private RncService rncService;
	@Autowired
	private InvRncService invRncService;
	@Autowired
	private InvRadioAntennaService invRadioAntennaService;
	@Autowired
	private InvMmeService invMmeService;
	@Autowired
	private InvSgwService invSgwService;
	@Autowired
	private InvIduService invIduService;
	@Autowired
	private IduService iduService;
	@Autowired
	private VlanService vlanService;
	@Autowired
	private InvVlanService invVlanService;
	@Autowired
	private InvSRanControllerService invSRanControllerService;
	@Autowired
	private SRanControllerService sRanControllerService;
	@Autowired
	private SubNetStatusService subNetStatusService;
	@Autowired
	private ENodeBTypeService eNodeBTypeService;
	@Autowired
	private InvTransmissionLinkService invTransmissionLinkService;
	@Autowired
	private InvAdmService invAdmService;
	@Autowired
	private InvRouterService invRouterService;
	@Autowired
	private BscTypeService bscTypeService;
	@Autowired
	private RncTypeService rncTypeService;
	@Autowired
	private InvMssService invMssService;
	@Autowired
	private InvMscService invMscService;
	@Autowired
	private InvEthernetSwitchService invEthernetSwitchService;
	@Autowired
	private InvMultiTechnologyAccessService invMultiTechnologyAccessService;
	@Autowired
	private InvMduService invMduService;
	@Autowired
	private InvWdmService invWdmService;
	@Autowired
	private SgsnService sgsnService;
	@Autowired
	private InvGgsnService invGgsnService;
	@Autowired
	private InvMgwService invMgwService;
	@Autowired
	private InvHssService invHssService;
	@Autowired
	private InvHlrService invHlrService;
	@Autowired
	private InvPgwService invPgwService;
	@Autowired
	private InvMfsService invMfsService;
	@Autowired
	private InvTrauService invTrauService;
	@Autowired
	private InvTrauBoardService invTrauBoardService;
	@Autowired
	private InvIpclkService invIpclkService;
	@Autowired
	private InvOntService invOntService;
	@Autowired
	private InvOpticalSplitterService invOpticalSplitterService;
	@Autowired
	private InvXDSLBoxService invXDSLBoxService;
	@Autowired
	private InvOdfService invOdfService;
	@Autowired
	private InvAtmSwitchService invAtmSwitchService;
	@Autowired
	private InvDxxService invDxxService;
	@Autowired
	private InvSmartExtensionService invSmartExtensionService;
	@Autowired
	private InvCustomerService invCustomerService;
	@Autowired
	private InvServiceAccountService invServiceAccountService;
	@Autowired
	private InvSlaConfigurationService slaConfigurationService;
	@Autowired
	private InvRingService invRingService;
	@Autowired
	private InvConfiguredRingService invConfiguredRingService;
	@Autowired
	private InvGNodeBService invGNodeBService;
	@Autowired
	private InvCopperDistributionFrameService invCopperDistributionFrameService;
	@Autowired
	private InvZoneService invZoneService;
	@Autowired
	private ZonePointService zonePointService;
	@Autowired
	private InvXDSLSplitterService invXDSLSplitterService;
	@Autowired
	private LogicalConnectionParticipantService logicalConnectionParticipantService;
	@Autowired
	private LogicalConnectionService logicalConnectionService;
	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private InvQosConfigurationService invQosConfigurationService;
	@Autowired
	private InvHuaweiClassifierService invHuaweiClassifierService;
	@Autowired
	private InvHuaweiBehaviorService invHuaweiBehaviorService;
	@Autowired
	private InvHuaweiPolicyService invHuaweiPolicyService;
	@Autowired
	private InvCiscoClassMapService invCiscoClassMapService;
	@Autowired
	private InvCiscoPolicyMapService invCiscoPolicyMapService;
	@Autowired
	private InvValidRoutingTableService invValidRoutingTableService;
	@Autowired
	private InvVrfRoutingTableService invVrfRoutingTableService;
	@Autowired
	private InvNeighbordRecordService invNeighbordRecordService;
	@Autowired
	private InvAccessListRecordService invAccessListRecordService;
	@Autowired
	private InvIPPrefixRecordService invIPPrefixRecordService;
	@Autowired
	private InvRoutePolicyService invRoutePolicyService;
	@Autowired
	private InvCircuitTrafficService invCircuitTrafficService;
	@Autowired
	private InvRoutingAreaService invRoutingAreaService;
	@Autowired
	private InvLocationAreaService invLocationAreaService;
	@Autowired
	private InvThreeGCellService invThreeGCellService;
	@Autowired
	private InvLteCellService invLteCellService;
	@Autowired
	private InvGsmCellService invGsmCellService;
	@Autowired
	private InvBoardService invBoardService;
	@Autowired
	private CircuitTypeService circuitTypeServices;
	@Autowired
	private InvInterfaceAssociationService invInterfaceAssociationService;
	@Autowired
	private InvISISService invISISService;
	@Autowired
	private InvPassiveElementService invPassiveElementService;
	@Autowired
	private InvPassiveCategoryService invPassiveCategoryService;
	@Autowired
	private PassiveElementStatusService passiveElementStatusService;
	@Autowired
	private InvManufacturerService invManufacturerService;
	@Autowired
	private InvPassiveNodeAttributeService invPassiveNodeAttributeService;
	@Autowired
	private InvNodeInterfaceService invNodeInterfaceService;
	@Autowired
	private EquipmentModelService equipmentModelService;
	@Autowired
	private UserServiceDelegate userServiceDelegate;
	@Autowired
	private InvDot1QVlanService invDot1QVlanService;
	@Autowired
	private GsmCellService gsmCellService;
	@Autowired
	private PassiveElementService passiveElementService;
	@Autowired
	private ThreeGCellService threeGCellService;
	@Autowired
	private LteCellService lteCellService;
	@Autowired
	private ThreeGCarrierService threeGCarrierService;
	@Autowired
	private TrxService trxService;
	@Autowired
	private RouterTypeService routerTypeService;
	@Autowired
	private NodeBoardService nodeBoardService;
	@Autowired
	private NodeSlotService nodeSlotService;
	@Autowired
	private NodeShelfService nodeShelfService;
	@Autowired
	private NodeCabinetService nodeCabinetService;
	@Autowired
	private BatteryService batteryService;
	@Autowired
	private GeneratorService generatorService;
	@Autowired
	private MscService mscService;
	@Autowired
	private MssService mssService;
	@Autowired
	private TransmissionLinkService transmissionLinkService;
	@Autowired
	private InvTransmissionLinkTypeService invTransmissionLinkTypeService;
	@Autowired
	private MgwService mgwService;
	@Autowired
	private GsmDfdService gsmDfdService;
	@Autowired
	private DxxService dxxService;
	@Autowired
	private AdmService admService;
	@Autowired
	private SmartExtensionService smartExtensionService;
	@Autowired
	private RouterService routerService;
	@Autowired
	private EthernetSwitchService ethernetSwitchService;
	@Autowired
	private RingService ringService;
	@Autowired
	private AtmSwitchServcie atmSwitchServcie;
	@Autowired
	private IPDataService ipDataService;
	@Autowired
	private IPDataV6Service ipDataV6Service;
	@Autowired
	private BoardTypeService boardTypeService;
	@Autowired
	private ProcessingBoardMappingService processingBoardMappingService;
	@Autowired
	private IpVrfRecordService ipVrfRecordService;
	@Autowired
	private RoutingTableRecordService routingTableRecordService;
	@Autowired
	private AccessListService accessListService;
	@Autowired
	private IpPrefixListService ipPrefixListService;
	@Autowired
	private RouteMapService routeMapService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private OspfService ospfService;
	@Autowired
	private ThreeGLocationAreaService threeGLocationAreaService;
	@Autowired
	private ThreeGRoutingAreaService threeGRoutingAreaService;
	@Autowired
	private RadioAntennaService radioAntennaService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private CircuitTrafficDestinationService circuitTrafficDestinationService;
	@Autowired
	private NetworkElementConnectionService networkElementConnectionService;
	@Autowired
	private GlobalStaticRoutingProtocolService globalStaticRoutingProtocolService;
	@Autowired
	private IsisRoutingProtocolService isisRoutingProtocolService;
	@Autowired
	private LogicalCircuitService logicalCircuitService;
	@Autowired
	private MduService mduService;
	@Autowired
	private MdfService mdfService;
	@Autowired
	private OntService ontService;
	@Autowired
	private OntTypeService ontTypeService;
	@Autowired
	private MaskService maskService;
	@Autowired
	private SplitterService splitterService;
	@Autowired
	private CombinerService combinerService;
	@Autowired
	private TmaService tmaService;
	@Autowired
	private TmbService tmbService;
	@Autowired
	private JumperService jumperService;
	@Autowired
	private FeederService feederService;
	@Autowired
	private RepeaterService repeaterService;
	@Autowired
	private AntennaArmService antennaArmService;
	@Autowired
	private AntennaSupportService antennaSupportService;
	@Autowired
	private CgpService cgpService;
	@Autowired
	private IpclkService ipclkService;
	@Autowired
	private CellService cellService;
	@Autowired
	private OdfService odfService;
	@Autowired
	private FoCableService foCableService;
	@Autowired
	private CopperCableService copperCableService;
	@Autowired
	private SpliceModuleService spliceModuleService;
	@Autowired
	private MiscTrafficService miscTrafficService;
	@Autowired
	private XdslSplitterService xdslSplitterService;
	@Autowired
	private XdslBoxService xdslBoxService;
	@Autowired
	private PassiveCatalogService passiveCatalogService;
	@Autowired
	private CoaxCableService coaxCableService;
	@Autowired
	private OpticalSplitterService opticalSplitterService;
	@Autowired
	private SubscriberService subscriberService;
	@Autowired
	private ConfiguredRingService configuredRingService;
	@Autowired
	private MplsDetailsService mplsDetailsService;
	@Autowired
	private QinQMplsVlanService qinQMplsVlanService;
	@Autowired
	private QinQP2PIllVlanService qinQP2PIllVlanService;
	@Autowired
	private NepKqiService nepKqiService;
	@Autowired
	private ExchangeService exchangeService;
	@Autowired
	private OspConnectionService ospConnectionService;
	@Autowired
	private GgsnService ggsnService;
	@Autowired
	private MMEService mmeService;
	@Autowired
	private SGWService sgwService;
	@Autowired
	private CoreElementService coreElementService;
	@Autowired
	private NodeInterfaceService nodeInterfaceService;
	@Autowired
	private HqCeRelationService hqCeRelationService;
	@Autowired
	private Dot1QVlanService dot1QVlanService;
	@Autowired
	private WarehouseService warehouseService;
	@Autowired
	private GNodeBService gNodeBService;
	@Autowired
	private PgwService pgwService;
	@Autowired
	private HssService hssService;
	@Autowired
	private TrauService trauService;
	@Autowired
	private TrauBoardService trauBoardService;
	@Autowired
	private PcuCardService pcuCardService;
	@Autowired
	private HlrService hlrService;
	@Autowired
	private MfsService mfsService;
	@Autowired
	private WdmService wdmService;
	@Autowired
	private MultiTechnologyAccessService multiTechnologyAccessService;
	@Autowired
	private AntennaSideArmService antennaSideArmService;
	@Autowired
	private CloudService cloudService;
	@Autowired
	private OspPathwayService ospPathwayService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private GsmLocationAreaService gsmLocationAreaService;
	@Autowired
	private GsmRoutingAreaService gsmRoutingAreaService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private TrackingAreaService trackingAreaService;
	@Autowired
	private ServiceInstanceInterfaceService serviceInstanceInterfaceService;
	@Autowired
	private OspfRoutingProtocolService ospfRoutingProtocolService;
	@Autowired
	private MssTypeService mssTypeService;
	@Autowired
	private InvTrackingAreaService invTrackingAreaService;
	@Autowired
	private VrfService vrfService;
	@Autowired
	private VpnService vpnService;
	@Autowired
	private VpnRouterInstanceService vpnRouterInstanceService;
	@Autowired
	private RsvpService rsvpService;
	@Autowired
	private RsvpDestinationService rsvpDestinationService;
	@Autowired
	private VpnCommandService vpnCommandService;
	@Autowired
	private QosCirService qosCirService;
	@Autowired
	private VpnRangeService vpnRangeService;
	@Autowired
	private InvVpnCommandService invVpnCommandService;
	@Autowired
	private InvQosCirService invQosCirService;
	@Autowired
	private ServiceAreaService serviceAreaService;
	@Autowired
	private RegistrationAreaService registrationAreaService;
	@Autowired
	private InvLogicalInterfaceService invLogicalInterfaceService;
	@Autowired
	private InvSubInterfaceService invSubInterfaceService;
	@Autowired
	private CircuitTrafficService circuitTrafficService;
	@Autowired
	private AtmSwitchServcie atmSwitchService;
	@Autowired
	private LambdaServiceService lambdaServiceService;
	@Autowired
	private LambdaRouteGisService lambdaRouteGisService;
	@Autowired
	private BoardTypePortService boardTypePortService;
	@Autowired
	private InvBoardTypeService invBoardTypeService;
	@Autowired
	private LambdaRouteService lambdaRouteService;
	@Autowired
	private SignalFlowService signalFlowService;
	@Autowired
	private LambdaPossibilityService lambdaPossibilityService;
	@Autowired
	private Level1LinkService level1LinkService;
	@Autowired
	private TrafficUnitService trafficUnitService;
	@Autowired
	private InventoryNeighborService inventoryNeighborService;
	@Autowired
	private GsmCellBandService gsmCellBandService;
	@Autowired
	private PsServiceForVersionService psServiceForVersionService;
	@Autowired
	private RadioFreqChannelNumService radioFreqChannelNumService;
	@Autowired
	private CsServiceForVersionService csServiceForVersionService;
	@Autowired
	private CsServiceForNetworkService csServiceForNetworkService;
	@Autowired
	private CsServiceService csServiceService;
	@Autowired
	private PsServiceService psServiceService;
	@Autowired
	private PsServiceForNetworkService psServiceForNetworkService;
	@Autowired
	private CellPreferencesService cellPreferencesService;
	@Autowired
	private ThreeWayNetworkElementConnectionService threeWayNetworkElementConnectionService;
	@Autowired
	private DeleteService deleteService;
	@Autowired
	private InvNodeCabinetService invNodeCabinetService;
	@Autowired
	private ServiceTypeConfigurationService serviceTypeConfigurationService;
	@Autowired
	private InvServiceBandwidthService serviceBandwidthService;
	@Autowired
	private InvServiceTypeConfigurationService invServiceTypeConfigurationService;
	@Autowired
	private FixedLineDataServiceProfileService fixedLineDataServiceProfileService;
	@Autowired
	private InvHqCeRelationService invHqCeRelationService;
	@Autowired
	private InvSubscriberService invSubscriberService;
	@Autowired
	private InvNepKqiTroubleTicketService invNepKqiTroubleTicketService;
	@Autowired
	private ChangeLogService ucmdbChangeLogService;
	@Autowired
	private TranceiverService tranceiverService;
	@Autowired
	private NetworkServiceRequestService networkServiceRequestService;
	@Autowired
	private NetworkServiceInfoService networkServiceInfoService;
	@Autowired
	private NetworkServiceTrafficPlanService networkServiceTrafficPlanService;
	@Autowired
	private HsrpRecordService hsrpRecordService;
	@Autowired
	private BGPRouteReflectorRecordService bGPRouteReflectorRecordService;
	@Autowired
	private ElementCustomizedAttributeService elementCustomizedAttributeService;
	@Autowired
	private QosConfigurationItemService qosConfigurationItemService;
	@Autowired
	private NetworkService networkService;
	@Autowired
	private NodeInterfacesViewService nodeInterfacesViewService;
	@Autowired
	private NeCrService neCrService;
	@Autowired
	private InvPowerBudgetingService invPowerBudgetingService;
	@Autowired
	private InvOspPathwayService invOspPathwayService;
	@Autowired
	private InvFOCableService invFoCableService;
	@Autowired
	private InvCopperCableService invCopperCableService;
	@Autowired
	private FoStrandService foStrandService;
	@Autowired
	private FoBufferTubeService foBufferTubeService;
	@Autowired
	private LinePropertiesTemplateElementsService linePropertiesTemplateElementsService;
	@Autowired
	private CopperSubUnitService copperSubUnitService;
	@Autowired
	private CopperPairService copperPairService;
	@Autowired
	private OspPathwayPointService ospPathwayPointService;
	@Autowired
	private CoaxPairService coaxPairService;
	@Autowired
	private LambdaRouteHopService lambdaRouteHopService;
	@Autowired
	private CopperCableToOspPathwayMappingService cableToOspPathwayMappingService;
	@Autowired
	private OspPathwayTypeService ospPathwayTypeService;
	@Autowired
	private InvUsedVlanService invUsedVlanService;
	@Autowired
	private ReservedVlanService reservedVlanService;
	@Autowired
	private FoCableTypeService foCableTypeService;
	@Autowired
	private FoCableToOspPathwayMappingService foCableToOspPathwayMappingService;
	@Autowired
	private InvOspConnectionService invOspConnectionService;
	@Autowired
	private CopperCableTypeService copperCableTypeService;
	@Autowired
	private InvCoaxCableService invCoaxCableService;
	@Autowired
	private CoaxCableTypeService coaxCableTypeService;
	@Autowired
	private CoaxCableToOspPathwayMappingService coaxCableToOspPathwayMappingService;
	@Autowired
	private CoaxSubUnitService coaxSubUnitService;
	@Autowired
	private InvSgsnService invSgsnService;
	@Autowired
	private InvMiscTrafficService invMiscTrafficService;
	@Autowired
	private ParameterService parameterService;
	@Autowired
	private CommandService commandService;
	@Autowired
	private ParameterInstanceService parameterInstanceService;
	@Autowired
	private ImportServiceImpl importServiceImpl;
	@Autowired
	private CommandInstanceService commandInstanceService;
	@Autowired
	private UcmdbErrorImportService ucmdbErrorImportService;
	@Autowired
	private UcmdbErrorImportLineService ucmdbErrorImportLineService;
	@Autowired
	private IdGeneratorService idGeneratorService;
	@Autowired
	private OpticalSplitterTypeService opticalSplitterTypeService;
	@Autowired
	private ElementAdditionalInfoFixedService elementAdditionalInfoFixedService;
	@Autowired
	private SiteManagerService siteManagerService;
	@Autowired
	private SitePriorityService sitePriorityService;
	@Autowired
	private SiteCategoryService siteCategoryService;
	@Autowired
	private IpclkTypeService ipclkTypeService;
	@Autowired
	private SgsnTypeService sgsnTypeService;
	@Autowired
	private SgwTypeService sgwTypeService;
	@Autowired
	private HlrTypeService hlrTypeService;
	@Autowired
	private HssTypeService hssTypeService;
	@Autowired
	private RanBsNodeTypeService ranBsNodeTypeService;
	@Autowired
	private NodeCartRidgeShelfService nodeCartRidgeShelfService;	
	@Autowired
	private InvLightPhysicalConfigurationService invLightPhysicalConfigurationService;
	@Autowired
	private MmeTypeService mmeTypeService;
	@Autowired
	private TrauBoardTypeService trauBoardTypeService;
	@Autowired
	private CabinetTypeService cabinetTypeService;
	@Autowired
	private ShelfTypeService shelfTypeService;
	@Autowired
	private InvNodeShelfService invNodeShelfService;
	@Autowired
	private IPRangeService ipRangeService;
	@Autowired
	private InvIPRangeService invIPRangeService;
	@Autowired
	private EquipmentModelCabinetTypeService equipmentModelCabinetTypeService;
	@Autowired
	private IduTypeService iduTypeService;
	@Autowired
	private WdmTypeService wdmTypeService;
	@Autowired
	private AdmTypeService admTypeService;
	@Autowired
	private AtmSwitchTypeService atmSwitchTypeService;
	@Autowired
	private SmartExtensionTypeService smartExtensionTypeService;
	@Autowired
	private EthernetSwitchTypeService ethernetSwitchTypeService;
	@Autowired
	private MscTypeService mscTypeService;
	@Autowired
	private MgwTypeService mgwTypeService;
	@Autowired
	private GgsnTypeService ggsnTypeService;
	@Autowired
	private MduTypeService mduTypeService;
	@Autowired
	private MultiTechnologyAccessTypeService multiTechnologyAccessTypeService;
	@Autowired
	private SRanControllerTypeService sRanControllerTypeService;
	@Autowired
	private CoreelementTypeService coreElementTypeService;
	@Autowired
	private MfsTypeService mfsTypeService;
	@Autowired
	private DxxTypeService dxxTypeService;
	@Autowired
	private PgwTypeService pgwTypeService;
	@Autowired
	private XDSLSplitterTypeService xdslSplitterTypeService;
	@Autowired
	private XdslBoxTypeService xdslBoxTypeService;
	@Autowired
	private OdfTypeService odfTypeService;
	@Autowired
	private SpliceModuleTypeService spliceModuleTypeService;
	@Autowired
	private MaskTypeService maskTypeService;
	@Autowired
	private CategoryService categoryService;
	@Autowired
	private AttributeService attributeService;
	@Autowired
	private PassiveElementAttributeTypeValueService passiveElementAttributeTypeValueService;
	@Autowired
	private ElementCustConfConstraintService elementCustConfConstraintService;
	@Autowired
	private AdditionalInfoAttributeTypeService additionalInfoAttributeTypeService;
	@Autowired
	private NpsNetworkService npsNetworkService;
	@Autowired
	private RoleService roleService;
	@Autowired
	private TrauTypeService trauTypeService;
	@Autowired
	private CopperDistributionFrameTypeService copperDistributionFrameTypeService;
	@Autowired
	private NamingRuleCounterSizeService namingRuleCounterSizeService;
	@Autowired
	private InvAttributeService invAttributeService;
	@Autowired
	private ServiceAccountService serviceAccountService;
	@Autowired
	private ServiceBandwidthService bandwidthService;
	@Autowired
	private QinQCustomerVlanService qinQCustomerVlanService;
	@Autowired
	private EquipementColorPreferencesService equipementColorPreferencesService;
	@Autowired
	private EquipementColorPreferencesDetailsService equipementColorPreferencesDetailsService;
	@Autowired
	private ThresholdTemplateDetailsService thresholdTemplateDetailsService;
	@Autowired
	private StatusAttributeSubNetStatusRelationService statusAttributeSubNetStatusRelationService;
	@Autowired
	private VirtualInterfaceService virtualInterfaceService;
	@Autowired
	private SubInterfaceService subInterfaceService;
	@Autowired
	private HsrpService hsrpService;
	@Autowired
	private MagazineService magazineService;
	@Autowired
	private EricssonIduLogicalSiteParamService ericssonIduLogicalSiteParamService;
	@Autowired
	private EricssonIduIntermediateLinkService ericssonIduIntermediateLinkService;
	@Autowired
	private HistoryReferenceService historyReferenceService;
	@Autowired
	private RouteMapAccessListService routeMapAccessListService;
	@Autowired
	private RouteMapIpPrefixService routeMapIpPrefixService;
	@Autowired
	private ExtendedAccessListService extendedAccessListService;
	@Autowired
	private IfMatchRouteMapCommandService ifMatchRouteMapCommandService;
	@Autowired
	private AntennaOnSiteService antennaOnSiteService;
	@Autowired
	private RouteMapCommandService routeMapCommandService;
	@Autowired
	private IsisAreaPreferencesService isisAreaPreferencesService;
	@Autowired
	private TrxArfcnService arfcnService;
	@Autowired
	private GNodeBTypeService gNodeBTypeService;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private BGPRoutingProtocolService bgpRoutingProtocolService;
	@Autowired
	private BGPPeerService bgpPeerService;
	@Autowired
	private PathMwService pathMwService;
	@Autowired
	private BsMwService bsMwService;
	@Autowired
	private LevelXLinkService levelXLinkService;
	@Autowired
	private AntennaService antennaService;
	@Autowired
	private EquipmentService equipmentService;
	@Autowired
	private ChanplanService chanplanService;
	@Autowired
	private DevtrxService devtrxService;
	@Autowired
	private ChannelService channelService;
	@Autowired
	private OspfNextHopService ospfNextHopService;
	@Autowired
	private OspfEntriesService ospfEntriesService;
	@Autowired
	private OspfCommandService ospfCommandService;
	@Autowired
	private ManufacturerService manufacturerService;
	@Autowired
	private CombinerTypeService combinerTypeService;
	@Autowired
	private SplitterTypeService splitterTypeService;
	@Autowired
	private TmaTypeService tmaTypeService;
	@Autowired
	private TmbTypeService tmbTypeService;
	@Autowired
	private FeederTypeService feederTypeService;
	@Autowired
	private RadioAntennaTypeService radioAntennaTypeService;
	@Autowired
	private AntennaArmTypeService antennaArmTypeService;
	@Autowired
	private VpnV4FamilyService vpnV4FamilyService;
	@Autowired
	private VplsAttributesFamilyService vplsAttributesFamilyService;
	@Autowired
	private BgpVplsPeerService bgpVplsPeerService;
	@Autowired
	private BgpUnicastPeerService bgpUnicastPeerService;
	@Autowired
	private VPNFamilyService vpnFamilyService;
	@Autowired 
	private BgpVpnInstanceService bgpVpnInstanceService;
	@Autowired 
	private BgpVpnInstanceRecordService bgpVpnInstanceRecordService;
	@Autowired
	private L2VPNFamilyService l2vpnFamilyService;
	@Autowired
	private UnicastAttributesFamilyService unicastAttributesFamilyService;
	@Autowired
	private MulticastFamilyService multicastFamilyService;
	@Autowired
	private NamingRulesService namingRulesService;
	
	@Autowired
	private NepCatalogClassificationService nepCatalogClassificationService;
	@Autowired
	private ServiceTrailService serviceTrailService;
	@Autowired
	private UAServiceRestClient uAServiceRestClient;
	@Autowired
	private InvPhysConfTemplateService invPhysConfTemplateService;
	@Autowired
	private NepMpiService nepMpiService;
	@Autowired
	private InvExchangeService invExchangeService;
	@Autowired
	private FnGPONHeaderService fnGPONHeaderService;
	@Autowired
	private FnPreConnectService fnPreConnectService;
	@Autowired
	private AccessConfigurationService accessConfigurationService;
	@Autowired
	private ServiceTrailHopService serviceTrailHopService;
	@Autowired
	private RequestService requestService;
	@Autowired
	private  SlaConfigurationService slaConfigurationService_;
	@Autowired
	private MdfCabinetTypeService mdfCabinetTypeService;
	
	@Autowired
	private RouteExporterService routeExporterService;
	@Autowired
	private RoutingManager routingManager;
	@Autowired
	private DdfPortService ddfPortService;

	@Autowired
	private NeighborRecordService neighborRecordService;
	@Autowired
	private BtsPieceService btsPieceService;
	@Autowired
	private InterfaceAssociationService interfaceAssociationService;
	@Autowired
	private RootCauseAnalysisService rcaService;
	@Autowired
	private LogicalHopService logicalHopService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private MfsPieceService mfsPieceService;
	
	@Autowired
	private MotherBoardTypeBoardTypeService motherBoardTypeBoardTypeService;
	@Autowired
	private MotherBoardTypeSlotService motherBoardTypeSlotService;
	@Autowired
	private BoardTypeEquipmentProtectionService boardTypeEquipmentProtectionService;
	@Autowired
	private CustomerNERelationService customerNERelationService;
	@Autowired
	private ConfiguredRingNeRelationService configuredRingNeRelationService;
	@Autowired
	private ServiceAccountNeRelationService serviceAccountNeRelationService;
	@Autowired
	private SlaNERelationService slaNERelationService;
	@Autowired
	private SlaConfigurationService configurationService;
	@Autowired
	private AbstractCircuitTypeService abstractCircuitTypeService;
	@Autowired
	private RingNEService ringNEService;
	@Autowired
	private JumperTypeService jumperTypeService;
	@Autowired
	private AntennaSupportTypeService antennaSupportTypeService;
	@Autowired
	private InvCapacityPlanningInfoService invCapacityPlanningInfoService;
	@Autowired
	private NonLeasedLineLinkService nonLeasedLineLinkService;
	@Autowired
	private LeasedLineOfferedCapacityService leasedLineOfferedCapacityService;
	@Autowired
	private InternalLinkTypeService internalLinkTypeService;
	@Autowired
	private TransmissionLinkTypeService transmissionLinkTypeService;
	@Autowired
	private LeasedLineCatalogService leasedLineCatalogService;
	@Autowired
	private IsisInterfaceConfigurationService isisInterfaceConfigurationService;
	@Autowired
	private MultiplexingRatioVwService multiplexingRatioVwService;
	 @Autowired
	 private RouteDependencyCalculator routeDependencyCalculator;
	@Autowired
	private StaticRoutingProtocolService staticRoutingProtocolService;
	@Autowired
	private AntennacfgService antennacfgService;
	@Autowired
	private TrLinkPreferencesService trLinkPreferencesService;
	@Autowired
	private ManufacturerDefaultLinkTypeService manufacturerDefaultLinkTypeService;
	@Autowired
	private BoardTypeTranceiverService boardTypeTranceiverService;

	@Autowired
	private InvVpnService invVpnService;
	@Autowired
	private VersionBackupConfigurationService versionBackupConfigurationService;
	@Autowired
	private VersionBackupAdditionalInfoService versionBackupAdditionalInfoService;
	@Autowired
	private AssetChangeLogService assetChangeLogService;

	public InvXDSLSplitterService getInvXDSLSplitterService() {
		return invXDSLSplitterService;
	}

	public InvHuaweiClassifierService getInvHuaweiClassifierService() {
		return invHuaweiClassifierService;
	}

	public VersionService getVersionService() {
		return versionService;
	}

	public DashboardService getDashboardService() {
		return dashboardService;
	}

	public BTSService getBtsService() {
		return btsService;
	}

	public RanBsNodeService getRanBsNodeService() {
		return ranBsNodeService;
	}

	public InvBtsService getInvBtsService() {
		return invBtsService;
	}

	public InvSiteService getInvSiteService() {
		return invSiteService;
	}

	public AreaLevelService getAreaLevelService() {
		return areaLevelService;
	}

	public NpsAreaService getNpsAreaService() {
		return npsAreaService;
	}

	public NepGeneralPreferencesService getNepGeneralPreferencesService() {
		return nepGeneralPreferencesService;
	}

	public NpsZoneService getNpsZoneService() {
		return npsZoneService;
	}

	public InvPhysicalConfigurationService getInvPhysicalConfigurationService() {
		return invPhysicalConfigurationService;
	}

	public InvAdditionalInformationService getInvAdditionalInformationService() {
		return invAdditionalInformationService;
	}

	public SiteService getSiteService() {
		return siteService;
	}

	public InvSiteComponentService getInvSiteComponentService() {
		return invSiteComponentService;
	}

	public BscService getBscService() {
		return bscService;
	}

	public BtsTypeService getBtsTypeService() {
		return btsTypeService;
	}

	public BscTypeService getBscTypeService() {
		return bscTypeService;
	}

	public RncTypeService getRncTypeService() {
		return rncTypeService;
	}

	public OperatorService getOperatorService() {
		return operatorService;
	}

	public NetStatusService getNetStatusService() {
		return netStatusService;
	}

	public InvBscService getInvBscService() {
		return invBscService;
	}

	public NodeBTypeService getNodeBTypeService() {
		return nodeBTypeService;
	}

	public InvCoreElementService getInvCoreElementService() {
		return invCoreElementService;
	}

	public InvNodeBService getInvNodeBService() {
		return invNodeBService;
	}

	public NodeBService getNodeBService() {
		return nodeBService;
	}

	public InvRncService getInvRncService() {
		return invRncService;
	}

	 public InvMgwService getInvMgwService() {
	 return invMgwService;
	 }

	public InvRanInterfaceService getInvRanInterfaceService() {
		return invRanInterfaceService;
	}

	public InvRanInterfacePortService getInvRanInterfacePortService() {
		return invRanInterfacePortService;
	}

	public NepStatusAttributeService getNepStatusAttributeService() {
		return nepStatusAttributeService;
	}

	public PhysicalConfigurationService getPhysicalConfigurationService() {
		return physicalConfigurationService;
	}

	public InvWarehouseService getInvWarehouseService() {
		return invWarehouseService;
	}

	public InvIPDataService getInvIPDataService() {
		return invIPDataService;
	}

	public InvIPDataV6Service getInvIPDataV6Service() {
		return invIPDataV6Service;
	}

	public InvRanBsNodeService getInvRanBsNodeService() {
		return invRanBsNodeService;
	}

	public InvENodeBService getInvENodeBService() {
		return invENodeBService;
	}

	public ENodeBService getENodeBService() {
		return enodeBService;
	}

	public RncService getRncService() {
		return rncService;
	}

	public InvRadioAntennaService getInvRadioAntennaService() {
		return invRadioAntennaService;
	}

	public ENodeBService getEnodeBService() {
		return enodeBService;
	}

	public InvMmeService getInvMmeService() {
		return invMmeService;
	}

	public InvMssService getInvMssService() {
		return invMssService;
	}

	public InvMscService getInvMscService() {
		return invMscService;
	}

	public InvSgwService getInvSgwService() {
		return invSgwService;
	}

	public IduService getIduService() {
		return iduService;
	}

	public InvIduService getInvIduService() {
		return invIduService;
	}

	public InvVlanService getInvVlanService() {
		return invVlanService;
	}

	public VlanService getVlanService() {
		return vlanService;
	}

	public InvSRanControllerService getInvSRanControllerService() {
		return invSRanControllerService;
	}

	public SRanControllerService getSRanControllerService() {
		return sRanControllerService;
	}

	public SubNetStatusService getSubNetStatusService() {
		return subNetStatusService;
	}

	public ENodeBTypeService geteNodeBTypeService() {
		return eNodeBTypeService;
	}

	public InvTransmissionLinkService getInvTransmissionLinkService() {
		return invTransmissionLinkService;
	}

	public void setInvTransmissionLinkService(InvTransmissionLinkService invTransmissionLinkService) {
		this.invTransmissionLinkService = invTransmissionLinkService;
	}

	public InvAdmService getInvAdmService() {
		return invAdmService;
	}

	public InvRouterService getInvRouterService() {
		return invRouterService;
	}

	public SRanControllerService getsRanControllerService() {
		return sRanControllerService;
	}

	public InvEthernetSwitchService getInvEthernetSwitchService() {
		return invEthernetSwitchService;
	}

	public InvMultiTechnologyAccessService getInvMultiTechnologyAccessService() {
		return invMultiTechnologyAccessService;
	}

	public InvMduService getInvMduService() {
		return invMduService;
	}

	public InvWdmService getInvWdmService() {
		return invWdmService;
	}

	public SgsnService getSgsnService() {
		return sgsnService;
	}

	public InvGgsnService getInvGgsnService() {
		return invGgsnService;
	}

//	public InvMgwService getInvMgwService() {
//		return invMgwService;
//	}

	public InvHssService getInvHssService() {
		return invHssService;
	}

	public InvHlrService getInvHlrService() {
		return invHlrService;
	}

	public InvPgwService getInvPgwService() {
		return invPgwService;
	}

	public InvMfsService getInvMfsService() {
		return invMfsService;
	}

	public InvTrauService getInvTrauService() {
		return invTrauService;
	}

	public InvTrauBoardService getInvTrauBoardService() {
		return invTrauBoardService;
	}

	public InvIpclkService getInvIpclkService() {
		return invIpclkService;
	}

	public InvOntService getInvOntService() {
		return invOntService;
	}

	public InvOpticalSplitterService getInvOpticalSplitterService() {
		return invOpticalSplitterService;
	}

	public InvXDSLBoxService getInvXDSLBoxService() {
		return invXDSLBoxService;
	}

	public InvOdfService getInvOdfService() {
		return invOdfService;
	}

	public InvAtmSwitchService getInvAtmSwitchService() {
		return invAtmSwitchService;
	}

	public InvDxxService getInvDxxService() {
		return invDxxService;
	}

	public InvSmartExtensionService getInvSmartExtensionService() {
		return invSmartExtensionService;
	}

	public InvCustomerService getInvCustomerService() {
		return invCustomerService;
	}

	public InvServiceAccountService getInvServiceAccountService() {
		return invServiceAccountService;
	}

	public InvSlaConfigurationService getSlaConfigurationService() {
		return slaConfigurationService;
	}
	public  SlaConfigurationService getSlaConfigurationService_() {
		return slaConfigurationService_;
	}
	public InvRingService getInvRingService() {
		return invRingService;
	}

	public InvConfiguredRingService getInvConfiguredRingService() {
		return invConfiguredRingService;
	}

	public InvGNodeBService getInvGNodeBService() {
		return invGNodeBService;
	}

	public InvCopperDistributionFrameService getInvCopperDistributionFrameService() {
		return invCopperDistributionFrameService;
	}

	public InvZoneService getInvZoneService() {
		return invZoneService;
	}

	public ZonePointService getZonePointService() {
		return zonePointService;
	}

	public InvXDSLSplitterService getInvXdslSplitterService() {
		return invXDSLSplitterService;
	}

	public LogicalConnectionParticipantService getLogicalConnectionParticipantService() {
		return logicalConnectionParticipantService;
	}

	public LogicalConnectionService getLogicalConnectionService() {
		return logicalConnectionService;
	}

	public InvNetworkElementService getInvNetworkElementService() {
		return invNetworkElementService;
	}

	public InvQosConfigurationService getInvQosConfigurationService() {
		return invQosConfigurationService;
	}

	public InvHuaweiBehaviorService getInvHuaweiBehaviorService() {
		return invHuaweiBehaviorService;
	}

	public InvHuaweiPolicyService getInvHuaweiPolicyService() {
		return invHuaweiPolicyService;
	}

	public InvCiscoClassMapService getInvCiscoClassMapService() {
		return invCiscoClassMapService;
	}

	public InvCiscoPolicyMapService getInvCiscoPolicyMapService() {
		return invCiscoPolicyMapService;
	}

	public InvValidRoutingTableService getInvValidRoutingTableService() {
		return invValidRoutingTableService;
	}

	public InvVrfRoutingTableService getInvVrfRoutingTableService() {
		return invVrfRoutingTableService;
	}

	public InvNeighbordRecordService getInvNeighbordRecordService() {
		return invNeighbordRecordService;
	}

	public InvAccessListRecordService getInvAccessListRecordService() {
		return invAccessListRecordService;
	}

	public InvIPPrefixRecordService getInvIPPrefixRecordService() {
		return invIPPrefixRecordService;
	}

	public InvRoutePolicyService getInvRoutePolicyService() {
		return invRoutePolicyService;
	}

	public InvCircuitTrafficService getInvCircuitTrafficService() {
		return invCircuitTrafficService;
	}

	public InvRoutingAreaService getInvRoutingAreaService() {
		return invRoutingAreaService;
	}

	public InvLocationAreaService getInvLocationAreaService() {
		return invLocationAreaService;
	}

	public InvThreeGCellService getInvThreeGCellService() {
		return invThreeGCellService;
	}

	public InvLteCellService getInvLteCellService() {
		return invLteCellService;
	}
	
	public InvGsmCellService getInvGsmCellService() {
		return invGsmCellService;
	}

	public InvBoardService getInvBoardService() {
		return invBoardService;
	}

	public CircuitTypeService getCircuitTypeServices() {
		return circuitTypeServices;
	}

	public InvInterfaceAssociationService getInvInterfaceAssociationService() {
		return invInterfaceAssociationService;
	}

	public InvISISService getInvISISService() {
		return invISISService;
	}

	public InvPassiveElementService getInvPassiveElementService() {
		return invPassiveElementService;
	}

	public InvPassiveCategoryService getInvPassiveCategoryService() {
		return invPassiveCategoryService;
	}

	public PassiveElementStatusService getPassiveElementStatusService() {
		return passiveElementStatusService;
	}

	public InvManufacturerService getInvManufacturerService() {
		return invManufacturerService;
	}

	public InvPassiveNodeAttributeService getInvPassiveNodeAttributeService() {
		return invPassiveNodeAttributeService;
	}

	public EquipmentModelService getEquipmentModelService() {
		return equipmentModelService;
	}

	public InvNodeInterfaceService getInvNodeInterfaceService() {
		return invNodeInterfaceService;
	}


	public UserServiceDelegate getUserServiceDelegate() {
		return userServiceDelegate;
	}

	public InvDot1QVlanService getInvDot1QVlanService() {
		return invDot1QVlanService;
	}

	public GsmCellService getGsmCellService() {
		return gsmCellService;
	}

	public PassiveElementService getPassiveElementService() {
		return passiveElementService;
	}

	public ThreeGCellService getThreeGCellService() {
		return threeGCellService;
	}

	public LteCellService getLteCellService() {
		return lteCellService;
	}

	public ThreeGCarrierService getThreeGCarrierService() {
		return threeGCarrierService;
	}

	public TrxService getTrxService() {
		return trxService;
	}

	public RouterTypeService getRouterTypeService() {
		return routerTypeService;
	}

	public NodeBoardService getNodeBoardService() {
		return nodeBoardService;
	}

	public NodeCabinetService getNodeCabinetService() {
		return nodeCabinetService;
	}

	public NodeShelfService getNodeShelfService() {
		return nodeShelfService;
	}

	public NodeSlotService getNodeSlotService() {
		return nodeSlotService;
	}

	public BatteryService getBatteryService() {
		return batteryService;
	}

	public GeneratorService getGeneratorService() {
		return generatorService;
	}

	public MscService getMscService() {
		return mscService;
	}

	public MssService getMssService() {
		return mssService;
	}

	public TransmissionLinkService getTransmissionLinkService() {
		return transmissionLinkService;
	}
	public InvTransmissionLinkTypeService getInvTransmissionLinkTypeService() {
		return invTransmissionLinkTypeService;
	}

	public MgwService getMgwService() {
		return mgwService;
	}

	public GsmDfdService getGsmDfdService() {
		return gsmDfdService;
	}

	public DxxService getDxxService() {
		return dxxService;
	}

	public AdmService getAdmService() {
		return admService;
	}

	public SmartExtensionService getSmartExtensionService() {
		return smartExtensionService;
	}

	public RouterService getRouterService() {
		return routerService;
	}

	public EthernetSwitchService getEthernetSwitchService() {
		return ethernetSwitchService;
	}

	public RingService getRingService() {
		return ringService;
	}

	public AtmSwitchServcie getAtmSwitchServcie() {
		return atmSwitchServcie;
	}

	public IPDataService getIpDataService() {
		return ipDataService;
	}

	public IPDataV6Service getIpDataV6Service() {
		return ipDataV6Service;
	}

	public BoardTypeService getBoardTypeService() {
		return boardTypeService;
	}

	public ProcessingBoardMappingService getProcessingBoardMappingService() {
		return processingBoardMappingService;
	}

	public AccessListService getAccessListService() {
		return accessListService;
	}

	public IpPrefixListService getIpPrefixListService() {
		return ipPrefixListService;
	}

	public IpVrfRecordService getIpVrfRecordService() {
		return ipVrfRecordService;
	}

	public RouteMapService getRouteMapService() {
		return routeMapService;
	}

	public RoutingTableRecordService getRoutingTableRecordService() {
		return routingTableRecordService;
	}

	public ElementAdditionalInfoService getElementAdditionalInfoService() {
		return elementAdditionalInfoService;
	}

	public LogicalInterfaceService getLogicalInterfaceService() {
		return logicalInterfaceService;
	}

	public OspfService getOspfService() {
		return ospfService;
	}

	public ThreeGLocationAreaService getThreeGLocationAreaService() {
		return threeGLocationAreaService;
	}

	public ThreeGRoutingAreaService getThreeGRoutingAreaService() {
		return threeGRoutingAreaService;
	}

	public RadioAntennaService getRadioAntennaService() {
		return radioAntennaService;
	}

	public CircuitService getCircuitService() {
		return circuitService;
	}

	public CircuitTrafficDestinationService getCircuitTrafficDestinationService() {
		return circuitTrafficDestinationService;
	}

	public NetworkElementConnectionService getNetworkElementConnectionService() {
		return networkElementConnectionService;
	}

	public GlobalStaticRoutingProtocolService getGlobalStaticRoutingProtocolService() {
		return globalStaticRoutingProtocolService;
	}

	public IsisRoutingProtocolService getIsisRoutingProtocolService() {
		return isisRoutingProtocolService;
	}

	public LogicalCircuitService getLogicalCircuitService() {
		return logicalCircuitService;
	}

	public MduService getMduService() {
		return mduService;
	}

	public MdfService getMdfService() {
		return mdfService;
	}

	public OntService getOntService() {
		return ontService;
	}
	
	public OntTypeService getOntTypeService() {
		return ontTypeService;
	}

	public MaskService getMaskService() {
		return maskService;
	}

	public SplitterService getSplitterService() {
		return splitterService;
	}

	public CombinerService getCombinerService() {
		return combinerService;
	}

	public TmaService getTmaService() {
		return tmaService;
	}

	public TmbService getTmbService() {
		return tmbService;
	}

	public JumperService getJumperService() {
		return jumperService;
	}

	public FeederService getFeederService() {
		return feederService;
	}

	public RepeaterService getRepeaterService() {
		return repeaterService;
	}

	public AntennaArmService getAntennaArmService() {
		return antennaArmService;
	}

	public AntennaSupportService getAntennaSupportService() {
		return antennaSupportService;
	}

	public CgpService getCgpService() {
		return cgpService;
	}

	public IpclkService getIpclkService() {
		return ipclkService;
	}

	public CellService getCellService() {
		return cellService;
	}

	public OdfService getOdfService() {
		return odfService;
	}

	public FoCableService getFoCableService() {
		return foCableService;
	}

	public CopperCableService getCopperCableService() {
		return copperCableService;
	}

	public SpliceModuleService getSpliceModuleService() {
		return spliceModuleService;
	}

	public MiscTrafficService getMiscTrafficService() {
		return miscTrafficService;
	}

	public XdslSplitterService getXdslSplitterService() {
		return xdslSplitterService;
	}

	public XdslBoxService getXdslBoxService() {
		return xdslBoxService;
	}

	public PassiveCatalogService getPassiveCatalogService() {
		return passiveCatalogService;
	}

	public CoaxCableService getCoaxCableService() {
		return coaxCableService;
	}

	public OpticalSplitterService getOpticalSplitterService() {
		return opticalSplitterService;
	}

	public SubscriberService getSubscriberService() {
		return subscriberService;
	}

	public ConfiguredRingService getConfiguredRingService() {
		return configuredRingService;
	}

	public MplsDetailsService getMplsDetailsService() {
		return mplsDetailsService;
	}

	public QinQMplsVlanService getQinQMplsVlanService() {
		return qinQMplsVlanService;
	}

	public QinQP2PIllVlanService getQinQP2PIllVlanService() {
		return qinQP2PIllVlanService;
	}

	public NepKqiService getNepKqiService() {
		return nepKqiService;
	}

	public ExchangeService getExchangeService() {
		return exchangeService;
	}

	public OspConnectionService getOspConnectionService() {
		return ospConnectionService;
	}

	public GgsnService getGgsnService() {
		return ggsnService;
	}

	public MMEService getMmeService() {
		return mmeService;
	}

	public SGWService getSGWService() {
		return sgwService;
	}

	public CoreElementService getCoreElementService() {
		return coreElementService;
	}

	public NodeInterfaceService getNodeInterfaceService() {
		return nodeInterfaceService;
	}

	public HqCeRelationService getHqCeRelationService() {
		return hqCeRelationService;
	}

	public Dot1QVlanService getDot1QVlanService() {
		return dot1QVlanService;
	}

	public WarehouseService getWarehouseService() {
		return warehouseService;
	}

	public GNodeBService getGNodeBService() {
		return gNodeBService;
	}

	public PgwService getPgwService() {
		return pgwService;
	}

	public HssService getHssService() {
		return hssService;
	}

	public TrauService getTrauService() {
		return trauService;
	}

	public TrauBoardService getTrauBoardService() {
		return trauBoardService;
	}

	public PcuCardService getPcuCardService() {
		return pcuCardService;
	}

	public HlrService getHlrService() {
		return hlrService;
	}

	public MfsService getMfsService() {
		return mfsService;
	}

	public WdmService getWdmService() {
		return wdmService;
	}

	public MultiTechnologyAccessService getMultiTechnologyAccessService() {
		return multiTechnologyAccessService;
	}

	public AntennaSideArmService getAntennaSideArmService() {
		return antennaSideArmService;
	}

	public CloudService getCloudService() {
		return cloudService;
	}

	public OspPathwayService getOspPathwayService() {
		return ospPathwayService;
	}

	public DecomissionedItemService getDecomissionedItemService() {
		return decomissionedItemService;
	}

	public GsmLocationAreaService getGsmLocationAreaService() {
		return gsmLocationAreaService;
	}

	public GsmRoutingAreaService getGsmRoutingAreaService() {
		return gsmRoutingAreaService;
	}

	public NetworkElementDumpService getNetworkElementDumpService() {
		return networkElementDumpService;
	}

	public TrackingAreaService getTrackingAreaService() {
		return trackingAreaService;
	}

	public GNodeBService getgNodeBService() {
		return gNodeBService;
	}

	public MssTypeService getMssTypeService() {
		return mssTypeService;
	}

	public OspfRoutingProtocolService getOspfRoutingProtocolService() {
		return ospfRoutingProtocolService;
	}

	public ServiceInstanceInterfaceService getServiceInstanceInterfaceService() {
		return serviceInstanceInterfaceService;
	}


	public ConnectionAndPortsManager getConnectionAndPortsManager() {
		return connectionAndPortsManager;
	}

	public InvTrackingAreaService getInvTrackingAreaService() {
		return invTrackingAreaService;
	}

	public Role2GControllerService getRole2GControllerService() {
		return role2GControllerService;
	}

	public Role3GControllerService getRole3GControllerService() {
		return role3GControllerService;
	}

	public VrfService getVrfService() {
		return vrfService;
	}

	public VpnService getVpnService() {
		return vpnService;
	}

	public VpnRouterInstanceService getVpnRouterInstanceService() {
		return vpnRouterInstanceService;
	}

	public RsvpService getRsvpService() {
		return rsvpService;
	}

	public RsvpDestinationService getRsvpDestinationService() {
		return rsvpDestinationService;
	}

	public VpnCommandService getVpnCommandService() {
		return vpnCommandService;
	}

	public QosCirService getQosCirService() {
		return qosCirService;
	}

	public VpnRangeService getVpnRangeService() {
		return vpnRangeService;
	}

	public InvVpnCommandService getInvVpnCommandService() {
		return invVpnCommandService;
	}

	public InvQosCirService getInvQosCirService() {
		return invQosCirService;
	}

	public ServiceAreaService getServiceAreaService() {
		return serviceAreaService;
	}

	public RegistrationAreaService getRegistrationAreaService() {
		return registrationAreaService;
	}

	public MdfPortService getMdfPortService() {
		return mdfPortService;
	}

	public MdfMagazineService getMdfMagazineService() {
		return mdfMagazineService;
	}

	public MdfCabinetService getMdfCabinetService() {
		return mdfCabinetService;
	}

	public InvMdfMagazineService getInvMdfMagazineService() {
		return invMdfMagazineService;
	}

	public InvLogicalInterfaceService getInvLogicalInterfaceService() {
		return invLogicalInterfaceService;
	}

	public InvFiberDistributionFrameCabinetService getInvFiberDistributionFrameCabinetService() {
		return invFiberDistributionFrameCabinetService;
	}

	public OdfPortService getOdfPortService() {
		return odfPortService;
	}

	public OdfMagazineService getOdfMagazineService() {
		return odfMagazineService;
	}

	public OdfCabinetService getOdfCabinetService() {
		return odfCabinetService;
	}

	public InvSubInterfaceService getInvSubInterfaceService() {
		return invSubInterfaceService;
	}

	public InvFiberDistributionFrameMagazineService getInvFiberDistributionFrameMagazineService() {
		return invFiberDistributionFrameMagazineService;
	}

	public CircuitTrafficService getCircuitTrafficService() {
		return circuitTrafficService;
	}

	public AtmSwitchServcie getAtmSwitchService() {
		return atmSwitchService;
	}

	public LambdaServiceService getLambdaServiceService() {
		return lambdaServiceService;
	}

	public BoardTypePortService getBoardTypePortService() {
		return boardTypePortService;
	}

	public InvBoardTypeService getInvBoardTypeService() {
		return invBoardTypeService;
	}

	public InvRepeaterService getInvRepeaterService() {
		return invRepeaterService;
	}

	public RepeaterTypeService getRepeaterTypeService() {
		return repeaterTypeService;
	}

	public LambdaRouteService getLambdaRouteService() {
		return lambdaRouteService;
	}

	public SignalFlowService getSignalFlowService() {
		return signalFlowService;
	}

	public LambdaPossibilityService getLambdaPossibilityService() {
		return lambdaPossibilityService;
	}

	public Level1LinkService getLevel1LinkService() {
		return level1LinkService;
	}

	public TrafficUnitService getTrafficUnitService() {
		return trafficUnitService;
	}

	public InvNodeCabinetService getInvNodeCabinetService() {
		return invNodeCabinetService;
	}

	public InventoryNeighborService getInventoryNeighborService() {
		return inventoryNeighborService;
	}

	public GsmCellBandService getGsmCellBandService() {
		return gsmCellBandService;
	}

	public PsServiceForVersionService getPsServiceForVersionService() {
		return psServiceForVersionService;
	}

	public RadioFreqChannelNumService getRadioFreqChannelNumService() {
		return radioFreqChannelNumService;
	}

	public CsServiceForVersionService getCsServiceForVersionService() {
		return csServiceForVersionService;
	}

	public CsServiceForNetworkService getCsServiceForNetworkService() {
		return csServiceForNetworkService;
	}

	public CsServiceService getCsServiceService() {
		return csServiceService;
	}

	public PsServiceService getPsServiceService() {
		return psServiceService;
	}

	public PsServiceForNetworkService getPsServiceForNetworkService() {
		return psServiceForNetworkService;
	}

	public CellPreferencesService getCellPreferencesService() {
		return cellPreferencesService;
	}

	public ThreeWayNetworkElementConnectionService getThreeWayNetworkElementConnectionService() {
		return threeWayNetworkElementConnectionService;
	}

	public DeleteService getDeleteService() {
		return deleteService;
	}

	public CustomerService getCustomerService() {
		return customerService;
	}

	public ServiceTypeConfigurationService getServiceTypeConfigurationService() {
		return serviceTypeConfigurationService;
	}

	public InvServiceBandwidthService getServiceBandwidthService() {
		return serviceBandwidthService;
	}

	public InvServiceTypeConfigurationService getInvServiceTypeConfigurationService() {
		return invServiceTypeConfigurationService;
	}

	public FixedLineDataServiceProfileService getFixedLineDataServiceProfileService() {
		return fixedLineDataServiceProfileService;
	}

	public InvHqCeRelationService getInvHqCeRelationService() {
		return invHqCeRelationService;
	}

	public InvSubscriberService getInvSubscriberService() {
		return invSubscriberService;
	}

	public InvNepKqiTroubleTicketService getInvNepKqiTroubleTicketService() {
		return invNepKqiTroubleTicketService;
	}

	public QinQServiceOuterVlanService getQinQServiceOuterVlanService() {
		return qinQServiceOuterVlanService;
	}

	public InvNetworkServiceProvisionningService getInvNetworkServiceProvisionningService() {
		return invNetworkServiceProvisionningService;
	}

	public ChangeLogService getChangeLogService() {
		return ucmdbChangeLogService;
	}

	public TranceiverService getTranceiverService() {
		return tranceiverService;
	}

	public NetworkServiceRequestService getNetworkServiceRequestService() {
		return networkServiceRequestService;
	}

	public NetworkServiceInfoService getNetworkServiceInfoService() {
		return networkServiceInfoService;
	}

	public NetworkServiceTrafficPlanService getNetworkServiceTrafficPlanService() {
		return networkServiceTrafficPlanService;
	}

	public HsrpRecordService getHsrpRecordService() {
		return hsrpRecordService;
	}

	public NetworkService getNetworkService() {
		return networkService;
	}

	public NodeInterfacesViewService getNodeInterfacesViewService() {
		return nodeInterfacesViewService;
	}

	public QosConfigurationItemService getQosConfigurationItemService() {
		return qosConfigurationItemService;
	}

	public NeCrService getNeCrService() {
		return neCrService;
	}

	public BGPRouteReflectorRecordService getBGPRouteReflectorRecordService() {
		return bGPRouteReflectorRecordService;
	}

	public ElementCustomizedAttributeService getElementCustomizedAttributeService() {
		return elementCustomizedAttributeService;
	}

	public InvPowerBudgetingService getInvPowerBudgetingService() {
		return invPowerBudgetingService;
	}

	public BGPRouteReflectorRecordService getbGPRouteReflectorRecordService() {
		return bGPRouteReflectorRecordService;
	}

	public InvOspPathwayService getInvOspPathwayService() {
		return invOspPathwayService;
	}

	public InvFOCableService getInvFoCableService() {
		return invFoCableService;
	}

	public InvCopperCableService getInvCopperCableService() {
		return invCopperCableService;
	}

	public FoStrandService getFoStrandService() {
		return foStrandService;
	}

	public FoBufferTubeService getFoBufferTubeService() {
		return foBufferTubeService;
	}

	public LinePropertiesTemplateElementsService getLinePropertiesTemplateElementsService() {
		return linePropertiesTemplateElementsService;
	}

	public CopperSubUnitService getCopperSubUnitService() {
		return copperSubUnitService;
	}

	public CopperPairService getCopperPairService() {
		return copperPairService;
	}

	public OspPathwayPointService getOspPathwayPointService() {
		return ospPathwayPointService;
	}

	public CoaxPairService getCoaxPairService() {
		return coaxPairService;
	}

	public InvUsedVlanService getInvUsedVlanService() {
		return invUsedVlanService;
	}

	public LambdaRouteHopService getLambdaRouteHopService() {
		return lambdaRouteHopService;
	}

	public CopperCableToOspPathwayMappingService getCableToOspPathwayMappingService() {
		return cableToOspPathwayMappingService;
	}

	public OspPathwayTypeService getOspPathwayTypeService() {
		return ospPathwayTypeService;
	}

	public ReservedVlanService getReservedVlanService() {
		return reservedVlanService;
	}

	public FoCableTypeService getFoCableTypeService() {
		return foCableTypeService;
	}

	public FoCableToOspPathwayMappingService getFoCableToOspPathwayMappingService() {
		return foCableToOspPathwayMappingService;
	}
	
	public InvOspConnectionService getInvOspConnectionService() {
		return invOspConnectionService;
	}

	public CopperCableTypeService getCopperCableTypeService() {
		return copperCableTypeService;
	}

	public InvCoaxCableService getInvCoaxCableService() {
		return invCoaxCableService;
	}

	public CoaxCableTypeService getCoaxCableTypeService() {
		return coaxCableTypeService;
	}

	public CoaxCableToOspPathwayMappingService getCoaxCableToOspPathwayMappingService() {
		return coaxCableToOspPathwayMappingService;
	}

	public CoaxSubUnitService getCoaxSubUnitService() {
		return coaxSubUnitService;
	}
	
	public InvSgsnService getInvSgsnService() {
		return invSgsnService;
	}
	
	public InvMiscTrafficService getInvMiscTrafficService() {
		return invMiscTrafficService;
	}

	public ParameterService getParameterService() {
		return parameterService;
	}

	public CommandService getCommandService() {
		return commandService;
	}

	public ParameterInstanceService getParameterInstanceService() {
		return parameterInstanceService;
	}
	
	public ImportServiceImpl getImportServiceImpl() {
		return importServiceImpl;
	}

	public CommandInstanceService getCommandInstanceService() {
		return commandInstanceService;
	}
	
	public UcmdbErrorImportService getUcmdbErrorImportService() {
		return ucmdbErrorImportService;
	}
	
	public UcmdbErrorImportLineService getUcmdbErrorImportLineService() {
		return ucmdbErrorImportLineService;
	}
	public IdGeneratorService getIdGeneratorService() {
		return idGeneratorService;
	}
	
	public OpticalSplitterTypeService getOpticalSplitterTypeService() {
		return opticalSplitterTypeService;
	}
	
	public ElementAdditionalInfoFixedService getElementAdditionalInfoFixedService() {
		return elementAdditionalInfoFixedService;
	}
	
	public SiteManagerService getSiteManagerService() {
		return siteManagerService;
	}

	public SitePriorityService getSitePriorityService() {
		return sitePriorityService;
	}

	public SiteCategoryService getSiteCategoryService() {
		return siteCategoryService;
	}

	public IpclkTypeService getIpclkTypeService() {
		return ipclkTypeService;
	}

	public SgsnTypeService getSgsnTypeService() {
		return sgsnTypeService;
	}

	public SgwTypeService getSgwTypeService() {
		return sgwTypeService;
	}
	
	public HlrTypeService getHlrTypeService() {
		return hlrTypeService;
	}
	
	public HssTypeService getHssTypeService() {
		return hssTypeService;
	}

	public SGWService getSgwService() {
		return sgwService;
	}

	public RanBsNodeTypeService getRanBsNodeTypeService() {
		return ranBsNodeTypeService;
	}
	
	public NodeCartRidgeShelfService getNodeCartRidgeShelfService() {
		return nodeCartRidgeShelfService;
	}

	public MmeTypeService getMmeTypeService() {
		return mmeTypeService;
	}
	
	public InvLightPhysicalConfigurationService getInvLightPhysicalConfigurationService() {
		return invLightPhysicalConfigurationService;
	}

	public TrauBoardTypeService getTrauBoardTypeService() {
		return trauBoardTypeService;
	}

	public CabinetTypeService getCabinetTypeService() {
		return cabinetTypeService;
	}

	public ShelfTypeService getShelfTypeService() {
		return shelfTypeService;
	}

	public InvNodeShelfService getInvNodeShelfService() {
		return invNodeShelfService;
	}
	public DdfCabinetService getDdfCabinetService() {
		return ddfCabinetService;
	}

	public IPRangeService getIpRangeService() {
		return ipRangeService;
	}

	public InvIPRangeService getInvIPRangeService() {
		return invIPRangeService;
	}

	public EquipmentModelCabinetTypeService getEquipmentModelCabinetTypeService() {
		return equipmentModelCabinetTypeService;
	}

	public IduTypeService getIduTypeService() {
		return iduTypeService;
	}
	
	public WdmTypeService getWdmTypeService() {
		return wdmTypeService;
	}
	
	public AdmTypeService getAdmTypeService() {
		return admTypeService;
	}
	
	public AtmSwitchTypeService getAtmSwitchTypeService() {
		return atmSwitchTypeService;
	}
	
	public SmartExtensionTypeService getSmartExtensionTypeService() {
		return smartExtensionTypeService;
	}
	
	public EthernetSwitchTypeService getEthernetSwitchTypeService() {
		return ethernetSwitchTypeService;
	}
	
	public MscTypeService getMscTypeService() {
		return mscTypeService;
	}
	
	public MgwTypeService getMgwTypeService() {
		return mgwTypeService;
	}
	
	public GgsnTypeService getGgsnTypeService() {
		return ggsnTypeService;
	}
	
	public MduTypeService getMduTypeService() {
		return mduTypeService;
	}
	
	public MultiTechnologyAccessTypeService getMultiTechnologyAccessTypeService() {
		return multiTechnologyAccessTypeService;
	}
	
	public SRanControllerTypeService getSRanControllerTypeService() {
		return sRanControllerTypeService;
	}
	
	public CoreelementTypeService getCoreElementTypeService() {
		return coreElementTypeService;
	}
	
	public MfsTypeService getMfsTypeService() {
		return mfsTypeService;
	}
	
	public DxxTypeService getDxxTypeService() {
		return dxxTypeService;
	}
	
	public PgwTypeService getPgwTypeService() {
		return pgwTypeService;
	}
	
	public XDSLSplitterTypeService getXdslSplitterTypeService() {
		return xdslSplitterTypeService;
	}
	
	public XdslBoxTypeService getXdslBoxTypeService() {
		return xdslBoxTypeService;
	}
	
	
	
	public PassiveElementAttributeTypeValueService getPassiveElementAttributeTypeValueService() {
		return passiveElementAttributeTypeValueService;
	}

	public OdfTypeService getOdfTypeService() {
		return odfTypeService;
	}
	
	public SpliceModuleTypeService getSpliceModuleTypeService() {
		return spliceModuleTypeService;
	}
	
	public MaskTypeService getMaskTypeService() {
		return maskTypeService;
	}

	public SRanControllerTypeService getsRanControllerTypeService() {
		return sRanControllerTypeService;
	}

	public CategoryService getCategoryService() {
		return categoryService;
	}

	public AttributeService getAttributeService() {
		return attributeService;
	}
	
	public ElementCustConfConstraintService getElementCustConfConstraintService() {
		return elementCustConfConstraintService;
	}
	
	public AdditionalInfoAttributeTypeService getAdditionalInfoAttributeTypeService() {
		return additionalInfoAttributeTypeService;
	}
	
	public NpsNetworkService getNpsNetworkService() {
		return npsNetworkService;
	}

	public RoleService getRoleService() {
		return roleService;
	}
	
	public TrauTypeService getTrauTypeService() {
		return trauTypeService;
	}
	
	public CopperDistributionFrameTypeService getCopperDistributionFrameTypeService() {
		return copperDistributionFrameTypeService;
	}
	
	public NamingRuleCounterSizeService getNamingRuleCounterSizeService() {
		return namingRuleCounterSizeService;
	}

	public InvAttributeService getInvAttributeService() {
		return invAttributeService;
	}

	public ServiceAccountService getServiceAccountService() {
		return serviceAccountService;
	}

	public ServiceBandwidthService getBandwidthService() {
		return bandwidthService;
	}

	public QinQCustomerVlanService getQinQCustomerVlanService() {
		return qinQCustomerVlanService;
	}
	
	public EquipementColorPreferencesService getEquipementColorPreferencesService() {
		return equipementColorPreferencesService;
	}
	
	public EquipementColorPreferencesDetailsService getEquipementColorPreferencesDetailsService() {
		return equipementColorPreferencesDetailsService;
	}
	
	public ThresholdTemplateDetailsService getThresholdTemplateDetailsService() {
		return thresholdTemplateDetailsService;
	}

	public StatusAttributeSubNetStatusRelationService getStatusAttributeSubNetStatusRelationService() {
		return statusAttributeSubNetStatusRelationService;
	}
	
	public VirtualInterfaceService getVirtualInterfaceService() {
		return virtualInterfaceService;
	}
	
	public SubInterfaceService getSubInterfaceService() {
		return subInterfaceService;
	}
	
	public HsrpService getHsrpService() {
		return hsrpService;
	}
	
	public MagazineService getMagazineService() {
		return magazineService;
	}
	
	public EricssonIduLogicalSiteParamService getEricssonIduLogicalSiteParamService() {
		return ericssonIduLogicalSiteParamService;
	}
	
	public EricssonIduIntermediateLinkService getEricssonIduIntermediateLinkService() {
		return ericssonIduIntermediateLinkService;
	}
	
	
	public HistoryReferenceService getHistoryReferenceService() {
		return historyReferenceService;
	}
	public NamingRulesService getNamingRulesService() {
		return namingRulesService;
	}
	
	public NepCatalogClassificationService getNepCatalogClassificationService() {
		return nepCatalogClassificationService;
	}
	public NepMpiService getNepMpiService() {
		return nepMpiService;
	}
	
	public RouteMapAccessListService getRouteMapAccessListService() {
		return routeMapAccessListService;
	}
	
	public RouteMapIpPrefixService getRouteMapIpPrefixService() {
		return routeMapIpPrefixService;
	}
	
	public ExtendedAccessListService getExtendedAccessListService() {
		return extendedAccessListService;
	}
	
	public IfMatchRouteMapCommandService getIfMatchRouteMapCommandService() {
		return ifMatchRouteMapCommandService;
	}

	public AntennaOnSiteService getAntennaOnSiteService() {
		return antennaOnSiteService;
	}
	
	public RouteMapCommandService getRouteMapCommandService() {
		return routeMapCommandService;
	}
	
	public IsisAreaPreferencesService getIsisAreaPreferencesService() {
		return isisAreaPreferencesService;
	}

	public TrxArfcnService getArfcnService() {
		return arfcnService;
	}

	public GNodeBTypeService getgNodeBTypeService() {
		return gNodeBTypeService;
	}

	public IpAddressingService getIpAddressingService() {
		return ipAddressingService;
	}
	
	public IpInterfaceProtocolService getInterfaceProtocolService() {
		return ipInterfaceProtocolService;
	}

	public BGPRoutingProtocolService getBgpRoutingProtocolService() {
		return bgpRoutingProtocolService;
	}
	
	public BGPPeerService getBGPPeerService() {
		return bgpPeerService;
	}

	public BGPPeerService getBgpPeerService() {
		return bgpPeerService;
	}

	public PathMwService getPathMwService() {
		return pathMwService;
	}

	public BsMwService getBsMwService() {
		return bsMwService;
	}

	public LevelXLinkService getLevelXLinkService() {
		return levelXLinkService;
	}

	public AntennaService getAntennaService() {
		return antennaService;
	}

	public EquipmentService getEquipmentService() {
		return equipmentService;
	}

	public ChanplanService getChanplanService() {
		return chanplanService;
	}

	public DevtrxService getDevtrxService() {
		return devtrxService;
	}

	public ChannelService getChannelService() {
		return channelService;
	}
	
	public OspfNextHopService getOspfNextHopService() {
		return ospfNextHopService;
	}

	public OspfEntriesService getOspfEntriesService() {
		return ospfEntriesService;
	}
	
	public OspfCommandService getOspfCommandService() {
		return ospfCommandService;
	}

	public TmaTypeService getTmaTypeService() {
		return tmaTypeService;
	}

	public ManufacturerService getManufacturerService() {
		return manufacturerService;
	}

	public CombinerTypeService getCombinerTypeService() {
		return combinerTypeService;
	}

	public SplitterTypeService getSplitterTypeService() {
		return splitterTypeService;
	}

	public TmbTypeService getTmbTypeService() {
		return tmbTypeService;
	}

	public FeederTypeService getFeederTypeService() {
		return feederTypeService;
	}

	public RadioAntennaTypeService getRadioAntennaTypeService() {
		return radioAntennaTypeService;
	}

	public AntennaArmTypeService getAntennaArmTypeService() {
		return antennaArmTypeService;
	}
	
	public VpnV4FamilyService getVpnV4FamilyService() {
		return vpnV4FamilyService;
	}
	
	public VplsAttributesFamilyService getVplsAttributesFamilyService() {
		return vplsAttributesFamilyService;
	}
	
	public BgpVplsPeerService getBgpVplsPeerService() {
		return bgpVplsPeerService;
	}
	
	public BgpUnicastPeerService getBgpUnicastPeerService() {
		return bgpUnicastPeerService;
	}

	public VPNFamilyService getVpnFamilyService() {
		return vpnFamilyService;
	}

	public BgpVpnInstanceService getBgpVpnInstanceService() {
		return bgpVpnInstanceService;
	}

	public BgpVpnInstanceRecordService getBgpVpnInstanceRecordService() {
		return bgpVpnInstanceRecordService;
	}

	public L2VPNFamilyService getL2vpnFamilyService() {
		return l2vpnFamilyService;
	}

	public UnicastAttributesFamilyService getUnicastAttributesFamilyService() {
		return unicastAttributesFamilyService;
	}

	public MulticastFamilyService getMulticastFamilyService() {
		return multicastFamilyService;
	}

	public ServiceTrailService getServiceTrailService() {
		return serviceTrailService;
	}

	public UAServiceRestClient getUAServiceRestClient() {
		return uAServiceRestClient;
	}

	public InvPhysConfTemplateService getInvPhysConfTemplateService() {
			return invPhysConfTemplateService;
	}
	public InvExchangeService getInvExchangeService(){
		return invExchangeService;
	}
	public FnGPONHeaderService getFnGPONHeaderService() {
		return fnGPONHeaderService;
	}
	public FnPreConnectService getFnPreConnectService() {
		return fnPreConnectService;
	}
	public AccessConfigurationService getAccessConfigurationService() {
		return accessConfigurationService;
	}

	public ServiceTrailHopService getServiceTrailHopService() {
		return serviceTrailHopService;
	}
	public RequestService getRequestService() {
		return requestService;
	}
	public MdfCabinetTypeService getMdfCabinetTypeService() {
		return mdfCabinetTypeService;
	}


	public RouteExporterService getRouteExportService() {
		return routeExporterService;
	}
	
	public RoutingManager getRoutingkManager() {
		return this.routingManager;
	}
	
	public DdfPortService getDdfPortService() {
		return ddfPortService;
	}
	
	public NeighborRecordService getNeighborRecordService() {
		return neighborRecordService;
	}
	
	public BtsPieceService getBtsPieceService() {
		return btsPieceService;
	}

	public InterfaceAssociationService getInterfaceAssociationService() {
		return interfaceAssociationService;
	}
	
	public RootCauseAnalysisService getRootCauseAnalysisService() {
		return rcaService;
	}
	
	public LogicalHopService getLogicalHopService() {
		return logicalHopService;
	}

	public TrafficManager getTrafficManager() {
		return trafficManager;
	}

	public MfsPieceService getMfsPieceService() {
		return mfsPieceService;
	}
		

	public MotherBoardTypeBoardTypeService getMotherBoardTypeBoardTypeService() {
		return motherBoardTypeBoardTypeService;
	}

	public MotherBoardTypeSlotService getMotherBoardTypeSlotService() {
		return motherBoardTypeSlotService;
	}

	public BoardTypeEquipmentProtectionService getBoardTypeEquipmentProtectionService() {
		return boardTypeEquipmentProtectionService;
	}
	
	public RootCauseAnalysisService getRcaService() {
		return rcaService;
	}
	
	public CustomerNERelationService getCustomerNERelationService() {
		return customerNERelationService;
	}

	public ConfiguredRingNeRelationService getConfiguredRingNeRelationService() {
		return configuredRingNeRelationService;
	}

	public ServiceAccountNeRelationService getServiceAccountNeRelationService() {
		return serviceAccountNeRelationService;
	}

	public SlaNERelationService getSlaNERelationService() {
		return slaNERelationService;
	}

	public SlaConfigurationService getConfigurationService() {
		return configurationService;
	}

	public IpInterfaceProtocolService getIpInterfaceProtocolService() {
		return ipInterfaceProtocolService;
	}

	public UAServiceRestClient getuAServiceRestClient() {
		return uAServiceRestClient;
	}

	public RouteExporterService getRouteExporterService() {
		return routeExporterService;
	}

	public RoutingManager getRoutingManager() {
		return routingManager;
	}

	public AbstractCircuitTypeService getAbstractCircuitTypeService() {
		return abstractCircuitTypeService;
	}

	public RingNEService getRingNEService() {
		return ringNEService;
	}

	public JumperTypeService getJumperTypeService() {
		return jumperTypeService;
	}

	public AntennaSupportTypeService getAntennaSupportTypeService() {
		return antennaSupportTypeService;
	}
	
	public InvCapacityPlanningInfoService getInvCapacityPlanningInfoService() {
		return invCapacityPlanningInfoService;
	}
	
	public NonLeasedLineLinkService getNonLeasedLineLinkService() {
		return nonLeasedLineLinkService;
	}
	
	public LeasedLineOfferedCapacityService getLeasedLineOfferedCapacityService() {
		return leasedLineOfferedCapacityService;
	}
	
	public InternalLinkTypeService getInternalLinkTypeService() {
		return internalLinkTypeService;
	}
	
	public TransmissionLinkTypeService getTransmissionLinkTypeService() {
		return transmissionLinkTypeService;
	}
	
	public LeasedLineCatalogService getLeasedLineCatalogService() {
		return leasedLineCatalogService;
	}

	public IsisInterfaceConfigurationService getIsisInterfaceConfigurationService() {
		return isisInterfaceConfigurationService;
	}
	
	public MultiplexingRatioVwService getMultiplexingRatioVwService() {
		return multiplexingRatioVwService;
	}
	public RouteDependencyCalculator getRouteDependencyCalculator() {
		return routeDependencyCalculator;
	}
	
	public StaticRoutingProtocolService getStaticRoutingProtocolService() {
		return staticRoutingProtocolService;
	}

	public AntennacfgService getAntennacfgService() {
		return antennacfgService;
	}
	public TrLinkPreferencesService getTrLinkPreferencesService() {
		return trLinkPreferencesService;
	}
	public ManufacturerDefaultLinkTypeService getManufacturerDefaultLinkTypeService() {
	return manufacturerDefaultLinkTypeService;
	}
	public BoardTypeTranceiverService getBoardTypeTranceiverService() {
		 return boardTypeTranceiverService;
}

	
	public InvVpnService getInvVpnService() {
		return invVpnService;
	}
	

	public VersionBackupConfigurationService getVersionBackupConfigurationService() {
		return versionBackupConfigurationService;
	}
	
	public VersionBackupAdditionalInfoService getVersionBackupAdditionalInfoService() {
		return versionBackupAdditionalInfoService;
	}
	
	public AssetChangeLogService getAssetChangeLogService() {
		return assetChangeLogService;
	}
	public LambdaRouteGisService getLambdaRouteGisService() {
		return lambdaRouteGisService;
	}

}