package com.nettom.ace.ucmdb.domain.service.common;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.LeasedLineOfferedCapacity;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.NonLeasedLineLink;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspJumpering;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImport;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.repository.version.CategoryService;
import com.nettom.ace.ucmdb.domain.service.AdmService;
import com.nettom.ace.ucmdb.domain.service.AtmSwitchServcie;
import com.nettom.ace.ucmdb.domain.service.BTSService;
import com.nettom.ace.ucmdb.domain.service.BscService;
import com.nettom.ace.ucmdb.domain.service.CCInformationService;
import com.nettom.ace.ucmdb.domain.service.CommandInstanceService;
import com.nettom.ace.ucmdb.domain.service.CommandService;
import com.nettom.ace.ucmdb.domain.service.ConfiguredRingNeRelationService;
import com.nettom.ace.ucmdb.domain.service.CoreElementService;
import com.nettom.ace.ucmdb.domain.service.CustomerNERelationService;
import com.nettom.ace.ucmdb.domain.service.CustomerService;
import com.nettom.ace.ucmdb.domain.service.DxxService;
import com.nettom.ace.ucmdb.domain.service.ENodeBService;
import com.nettom.ace.ucmdb.domain.service.EthernetSwitchService;
import com.nettom.ace.ucmdb.domain.service.FunctionalRoleService;
import com.nettom.ace.ucmdb.domain.service.GgsnService;
import com.nettom.ace.ucmdb.domain.service.GroupService;
import com.nettom.ace.ucmdb.domain.service.HlrService;
import com.nettom.ace.ucmdb.domain.service.HsrpRecordService;
import com.nettom.ace.ucmdb.domain.service.HsrpService;
import com.nettom.ace.ucmdb.domain.service.HssService;
import com.nettom.ace.ucmdb.domain.service.IPDataService;
import com.nettom.ace.ucmdb.domain.service.IPDataV6Service;
import com.nettom.ace.ucmdb.domain.service.IPRangeService;
import com.nettom.ace.ucmdb.domain.service.IduService;
import com.nettom.ace.ucmdb.domain.service.IpAddressingService;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.MMEService;
import com.nettom.ace.ucmdb.domain.service.MfsService;
import com.nettom.ace.ucmdb.domain.service.MgwService;
import com.nettom.ace.ucmdb.domain.service.MscService;
import com.nettom.ace.ucmdb.domain.service.MssService;
import com.nettom.ace.ucmdb.domain.service.MultiTechnologyAccessService;
import com.nettom.ace.ucmdb.domain.service.NamingRuleCounterSizeService;
import com.nettom.ace.ucmdb.domain.service.NamingRulesService;
import com.nettom.ace.ucmdb.domain.service.NeighborRecordService;
import com.nettom.ace.ucmdb.domain.service.NetStatusService;
import com.nettom.ace.ucmdb.domain.service.NodeBService;
import com.nettom.ace.ucmdb.domain.service.NodeBoardService;
import com.nettom.ace.ucmdb.domain.service.NodeCabinetService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NodeInterfaceStatusService;
import com.nettom.ace.ucmdb.domain.service.NpsZoneService;
import com.nettom.ace.ucmdb.domain.service.OdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.OperatorService;
import com.nettom.ace.ucmdb.domain.service.ParameterService;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.domain.service.RanBsNodeService;
import com.nettom.ace.ucmdb.domain.service.RncService;
import com.nettom.ace.ucmdb.domain.service.Role2GControllerService;
import com.nettom.ace.ucmdb.domain.service.Role3GControllerService;
import com.nettom.ace.ucmdb.domain.service.RouterService;
import com.nettom.ace.ucmdb.domain.service.RoutingTableRecordService;
import com.nettom.ace.ucmdb.domain.service.RsvpService;
import com.nettom.ace.ucmdb.domain.service.SGWService;
import com.nettom.ace.ucmdb.domain.service.SRanControllerService;
import com.nettom.ace.ucmdb.domain.service.ServiceAccountNeRelationService;
import com.nettom.ace.ucmdb.domain.service.ServiceAccountService;
import com.nettom.ace.ucmdb.domain.service.ServiceInstanceInterfaceService;
import com.nettom.ace.ucmdb.domain.service.SgsnService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.SiteWarehouseAssociationService;
import com.nettom.ace.ucmdb.domain.service.SlaNERelationService;
import com.nettom.ace.ucmdb.domain.service.SmartExtensionService;
import com.nettom.ace.ucmdb.domain.service.SubInterfaceService;
import com.nettom.ace.ucmdb.domain.service.TransmissionLinkService;
import com.nettom.ace.ucmdb.domain.service.TrauService;
import com.nettom.ace.ucmdb.domain.service.VirtualInterfaceService;
import com.nettom.ace.ucmdb.domain.service.VlanService;
import com.nettom.ace.ucmdb.domain.service.VpnService;
import com.nettom.ace.ucmdb.domain.service.VrfService;
import com.nettom.ace.ucmdb.domain.service.WarehouseService;
import com.nettom.ace.ucmdb.domain.service.WdmService;
import com.nettom.ace.ucmdb.domain.service.ZonePointService;
import com.nettom.ace.ucmdb.domain.service.catalog.AdmTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.AtmSwitchTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.BoardTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.BscTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.BtsTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CopperDistributionFrameTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.CoreelementTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.DxxTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ENodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.EthernetSwitchTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.GgsnTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.IduTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MduTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MfsTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MgwTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MmeTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MscTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MssTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.MultiTechnologyAccessTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.NodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.OdfTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RanBsNodeTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RncTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RouterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SRanControllerTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SatelliteCategoryService;
import com.nettom.ace.ucmdb.domain.service.catalog.SgsnTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SgwTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SmartExtensionTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.TrauTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.WdmTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.XDSLSplitterTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.XdslBoxTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.ZoneTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.template.InvPhysConfTemplateService;
import com.nettom.ace.ucmdb.domain.service.common.parser1x3x.Transmission1x3xParser;
import com.nettom.ace.ucmdb.domain.service.common.sla.SlaConfigurationService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxCableToOspPathwayMappingService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CoaxCableTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableToOspPathwayMappingService;
import com.nettom.ace.ucmdb.domain.service.dwdm.CopperCableTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableToOspPathwayMappingService;
import com.nettom.ace.ucmdb.domain.service.dwdm.FoCableTypeService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ConfiguredRingService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.ElementCustomizedAttributeService;
import com.nettom.ace.ucmdb.domain.service.network.ExchangeService;
import com.nettom.ace.ucmdb.domain.service.network.IpclkService;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.network.MdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.MdfPortService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;
import com.nettom.ace.ucmdb.domain.service.network.MduService;
import com.nettom.ace.ucmdb.domain.service.network.MiscTrafficService;
import com.nettom.ace.ucmdb.domain.service.network.OdfMagazineService;
import com.nettom.ace.ucmdb.domain.service.network.OdfPortService;
import com.nettom.ace.ucmdb.domain.service.network.OdfService;
import com.nettom.ace.ucmdb.domain.service.network.OntService;
import com.nettom.ace.ucmdb.domain.service.network.OpticalSplitterService;
import com.nettom.ace.ucmdb.domain.service.network.RingNEService;
import com.nettom.ace.ucmdb.domain.service.network.XdslBoxService;
import com.nettom.ace.ucmdb.domain.service.network.XdslSplitterService;
import com.nettom.ace.ucmdb.domain.service.network.passiveelement.PassiveCatalogService;
import com.nettom.ace.ucmdb.domain.service.network.threeg.SpusForRncService;
import com.nettom.ace.ucmdb.domain.service.physicalconfiguration.PortConnectionService;
import com.nettom.ace.ucmdb.domain.service.view.InvAdmService;
import com.nettom.ace.ucmdb.domain.service.view.InvAtmSwitchService;
import com.nettom.ace.ucmdb.domain.service.view.InvCopperDistributionFrameService;
import com.nettom.ace.ucmdb.domain.service.view.InvEthernetSwitchService;
import com.nettom.ace.ucmdb.domain.service.view.InvIduService;
import com.nettom.ace.ucmdb.domain.service.view.InvMduService;
import com.nettom.ace.ucmdb.domain.service.view.InvMultiTechnologyAccessService;
import com.nettom.ace.ucmdb.domain.service.view.InvNeighbordRecordService;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeShelfService;
import com.nettom.ace.ucmdb.domain.service.view.InvSiteService;
import com.nettom.ace.ucmdb.domain.service.vlan.ReservedVlanService;
import com.nettom.ace.ucmdb.domain.service.zone.AreaLevelService;
import com.nettom.ace.ucmdb.domain.service.zone.NpsAreaService;

@Service
public class ImportServiceImpl {

	@Autowired
	private FoCableService foCableService;
	@Autowired
	private FoCableTypeService foCableTypeService;
	@Autowired
	private FoCableToOspPathwayMappingService foCableToOspPathwayMappingService;
	@Autowired
	private OspPathwayService ospPathwayService;
	@Autowired
	private CoaxCableTypeService coaxCableTypeService;
	@Autowired
	private CoaxCableService coaxCableService;
	@Autowired
	private CoaxCableToOspPathwayMappingService coaxCableToOspPathwayMappingService;
	@Autowired
	private XdslBoxService xdslBoxService;
	@Autowired
	private XdslBoxTypeService xdslBoxTypeService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private XdslSplitterService xdslSplitterService;
	@Autowired
	private XDSLSplitterTypeService xdslSplitterTypeService;
	@Autowired
	private ExchangeService exchangeService;
	@Autowired
	private OdfTypeService odfTypeService;
	@Autowired
	private OpticalSplitterService opticalSplitterService;
	@Autowired
	private OdfService odfService;
	@Autowired
	private CopperCableTypeService copperCableTypeService;
	@Autowired
	private CopperCableService copperCableService;
	@Autowired
	private CopperCableToOspPathwayMappingService copperCableToOspPathwayMappingService;
	@Autowired
	private OspPathwayTypeService ospPathwayTypeService;
	@Autowired
	private OntService ontService;
	@Autowired
	private MduService mduService;
	@Autowired
	private MduTypeService mduTypeService;
	@Autowired
	private MdfService mdfService;
	@Autowired
	private CopperDistributionFrameTypeService copperDistributionFrameTypeService;
	@Autowired
	private MultiTechnologyAccessService mtaService;
	@Autowired
	private MultiTechnologyAccessTypeService mtaTypeService;
	@Autowired
	private InvMultiTechnologyAccessService invMtaService;
	@Autowired
	private InvMduService invMduService;
	@Autowired
	private InvCopperDistributionFrameService invCopperDistributionFrameService;
	@Autowired
	private MdfCabinetService mdfCabinetService;
	@Autowired
	private MdfMagazineService mdfMagazineService;
	@Autowired
	private OdfCabinetService odfCabinetService;
	@Autowired
	private OdfMagazineService odfMagazineService;
	@Autowired
	private MdfPortService mdfPortService;
	@Autowired
	private OdfPortService odfPortService;
	@Autowired
	private AdmService admService;
	@Autowired
	private AdmTypeService admTypeService;
	@Autowired
	private SmartExtensionService smartExtensionService;
	@Autowired
	private SmartExtensionTypeService smartExtensionTypeService;
	@Autowired
	private WdmService wdmService;
	@Autowired
	private WdmTypeService wdmTypeService;
	@Autowired
	private EthernetSwitchService ethernetSwitchService;
	@Autowired
	private EthernetSwitchTypeService ethernetSwitchTypeService;
	@Autowired
	private RouterService routerService;
	@Autowired
	private RouterTypeService routerTypeService;
	@Autowired
	private AtmSwitchServcie atmService;
	@Autowired
	private AtmSwitchTypeService atmTypeService;
	@Autowired
	private DxxService dxxService;
	@Autowired
	private DxxTypeService dxxTypeService;
	@Autowired
	private IduService iduService;
	@Autowired
	private IduTypeService iduTypeService;
	@Autowired
	private SatelliteCategoryService satelliteCategoryService;
	@Autowired
	private MiscTrafficService miscTrafficService;
	@Autowired
	private BoardTypeService boardTypeService;
	@Autowired
	private TransmissionLinkService transmissionLinkService;
	@Autowired
	private ZoneTypeService zoneTypeService;
	@Autowired
	private NetStatusService netStatusService;
	@Autowired
	private NpsAreaService npsAreaService;
	@Autowired
	private NpsZoneService npsZoneService;
	@Autowired
	private ZonePointService zonePointService;
	@Autowired
	private BscService bscService;
	@Autowired
	private BscTypeService bscTypeService;
	@Autowired
	private OperatorService operatorService;
	@Autowired
	private RncService rncService;
	@Autowired
	private RncTypeService rncTypeService;
	@Autowired
	private SpusForRncService spusForRncService;
	@Autowired
	private BTSService btsService;
	@Autowired
	private BtsTypeService btsTypeService;
	@Autowired
	private ENodeBService eNodeBService;
	@Autowired
	private ENodeBTypeService eNodeBTypeService;
	@Autowired
	private CoreElementService coreElementService;
	@Autowired
	private CoreelementTypeService coreelementTypeService;
	@Autowired
	private FunctionalRoleService functionalRoleService;
	@Autowired
	private MscService mscService;
	@Autowired
	private MscTypeService mscTypeService;
	@Autowired
	private InvSiteService invSiteService;
	@Autowired
	private IpclkService ipclkService;
	@Autowired
	private SgsnTypeService sgsnTypeService;
	@Autowired
	private SgsnService sgsnService;
	@Autowired
	private GgsnTypeService ggsnTypeService;
	@Autowired
	private GgsnService ggsnService;
	@Autowired
	private SgwTypeService sgwTypeService;
	@Autowired
	private SGWService sgwService;
	@Autowired
	private MgwTypeService mgwTypeService;
	@Autowired
	private MgwService mgwService;
	@Autowired
	private MfsTypeService mfsTypeService;
	@Autowired
	private MfsService mfsService;
	@Autowired
	private HlrService hlrService;
	@Autowired
	private HssService hssService;
	@Autowired
	private MssService mssService;
	@Autowired
	private MssTypeService mssTypeService;
	@Autowired
	private RanBsNodeTypeService ranBsNodeTypeService;
	@Autowired
	private RanBsNodeService ranBsNodeService;
	@Autowired
	private NodeBTypeService nodeBTypeService;
	@Autowired
	private NodeBService nodeBService;
	@Autowired
	private MmeTypeService mmeTypeService;
	@Autowired
	private MMEService mmeService;
	@Autowired
	private TrauTypeService trauTypeService;
	@Autowired
	private TrauService trauService;
	@Autowired
	private ReservedVlanService reservedVlanService;
	@Autowired
	private VlanService vlanService;
	@Autowired
	private ServiceInstanceInterfaceService serviceInstanceInterfaceService;
	@Autowired
	private NodeInterfaceService nodeInterfaceService;
	@Autowired
	private InvNodeShelfService invNodeShelfService;
	@Autowired
	private NodeCabinetService nodeCabinetService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private ElementCustomizedAttributeService elementCustomizedAttributeService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private IPDataService ipDataService;
	@Autowired
	private IPDataV6Service ipDataV6Service;
	@Autowired
	private InvNetworkElementService invNetworkElementService;
	@Autowired
	private IPRangeService ipRangeService;
	@Autowired
	private VrfService vrfService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private VpnService vpnService;
	@Autowired
	private InvPhysConfTemplateService invPhysConfTemplateService;
	@Autowired
	private VirtualInterfaceService virtualInterfaceService;
	@Autowired
	private HsrpService hsrpService;
	@Autowired
	private NeighborRecordService neighborRecordService;
	@Autowired
	private SubInterfaceService subInterfaceService;
	@Autowired
	private SRanControllerService sRanControllerService;
	@Autowired
	private SRanControllerTypeService sRanControllerTypeService;
	@Autowired
	private AreaLevelService areaLevelService;
	@Autowired
	private CCInformationService ccInformationService;
	@Autowired
	private ConfiguredRingService configuredRingService;
	@Autowired
	private RingNEService ringNEService;
	@Autowired
	private CategoryService categoryService;
	@Autowired
	private PassiveCatalogService passiveCatalogService;
	@Autowired
	private NamingRulesService namingRulesService;
	@Autowired
	private NamingRuleCounterSizeService namingRuleCounterSizeService;
	@Autowired
	private PortConnectionService portConnectionService;
	@Autowired
	private Role2GControllerService role2gControllerService;
	@Autowired
	private Role3GControllerService role3gControllerService;
	@Autowired
	private RsvpService rsvpService;
	@Autowired
	private HsrpRecordService hsrpRecordService;
	@Autowired
	private CommandService commandService;
	@Autowired
	private InvNeighbordRecordService invNeighbordRecordService;
	@Autowired
	private RoutingTableRecordService routingTableRecordService;
	@Autowired
	private InvAdmService invAdmService;
	@Autowired
	private InvIduService invIduService;
	@Autowired
	private InvEthernetSwitchService invEthernetSwitchService;
	@Autowired
	private InvAtmSwitchService invAtmSwitchService;
	@Autowired
	private ParameterService parameterService;
	@Autowired
	private CommandInstanceService commandInstanceService;
	@Autowired
	private NodeBoardService nodeBoardService;
	@Autowired
	private NodeInterfaceStatusService nodeInterfaceStatusService;
	@Autowired
	private WarehouseService warehouseService;
	@Autowired
	private SiteWarehouseAssociationService siteWarehouseAssociationService;
	@Autowired
	private CustomerService customerService;
	@Autowired
	private ConfiguredRingNeRelationService configuredRingNeRelationService;
	@Autowired
	private ServiceAccountService serviceAccountService;
	@Autowired
	private CustomerNERelationService customerNERelationService;
	@Autowired
	private ServiceAccountNeRelationService serviceAccountNeRelationService;
	@Autowired
	private SlaNERelationService slaNERelationService;
	@Autowired
	private SlaConfigurationService slaConfigurationService;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private GroupService groupService;

	public UcmdbErrorImport importOspPathway(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new DwdmServerCsvHandler(attribute, versionId, ospPathwayTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	// importFoCable
	public UcmdbErrorImport importFOCables(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new FOCableServerCsvHandler(attribute, versionId, foCableService, foCableTypeService,
				ospPathwayService, foCableToOspPathwayMappingService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importCoaxCables(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new CoaxCableServerCsvHandler(attribute, versionId, ospPathwayService,
				coaxCableTypeService, coaxCableService, coaxCableToOspPathwayMappingService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importXDSLBoxConfiguration(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new XDSLBoxServerCsvHandler(attribute, versionId, xdslBoxService,
				xdslBoxTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importXDSLSplitterConfiguration(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new XDSLSplitterServerCsvHandler(attribute, versionId, xdslSplitterService,
				xdslSplitterTypeService, siteService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importOdf(byte[] bytese, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new FiberDistributionFrameServerCsvHandler(attribute, versionId, siteService,
				odfService, odfTypeService, opticalSplitterService, exchangeService);
		parseFile(bytese, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importCopperCables(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new CopperCableServerCsvHandler(attribute, versionId, ospPathwayService,
				copperCableTypeService, copperCableService, copperCableToOspPathwayMappingService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importOpticalSplitter(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {

		ServerCsvHandler handler = new OpticalSplitterServerCsvHandler(attribute, versionId, opticalSplitterService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importOnt(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new OntServerCsvHandler(attribute, versionId, ontService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importMdu(byte[] bytes, Attribute[] attributes, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new MduServerCsvHandler(attributes, versionId, mduTypeService, siteService,
				mduService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importCopperDistribution(byte[] bytese, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new CopperDistributionServerCsvHandler(attribute, versionId, exchangeService,
				siteService, mdfService, invMtaService, copperDistributionFrameTypeService, invMduService,
				invCopperDistributionFrameService);
		parseFile(bytese, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importMta(byte[] bytese, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new MtaServerCsvHandler(attribute, versionId, mtaService, mtaTypeService);
		parseFile(bytese, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importSite(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new SiteServerCsvHandler(attribute, versionId, invSiteService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importCopperDistributionFrameCabinet(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new CopperDistributionFrameCabinetServerCsvHandler(attribute, versionId, mdfService,
				mdfCabinetService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importCopperDistributionFrameMagazine(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new CopperDistributionFrameMagazineServerCsvHandler(attribute, versionId, mdfService,
				mdfCabinetService, mdfMagazineService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importIdu(byte[] bytes, Attribute[] attribute, String versionId, String sep,
			boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new IduServerCsvHandler(attribute, versionId, siteService, satelliteCategoryService,
				iduTypeService, iduService);
		parseFile(bytes, handler, sep, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importFiberDistributionFrameCabinet(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new FiberDistributionFrameCabinetServerCsvHandler(attribute, versionId, odfService,
				odfCabinetService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importFiberDistributionFrameMagazine(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new FiberDistributionFrameMagazineServerCsvHandler(attribute, versionId, odfService,
				odfCabinetService, odfMagazineService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importCopperDistributionFramePorts(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new CopperDistributionFramePortsServerCsvHandler(attribute, versionId, mdfService,
				mdfCabinetService, mdfPortService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importFiberDistributionFramePorts(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new FiberDistributionFramePortsServerCsvHandler(attribute, versionId, odfService,
				odfCabinetService, odfPortService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importBsc(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new BscServerCsvHandler(attribute, versionId, siteService, bscService,
				bscTypeService, operatorService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importAdm(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new AdmServerCsvHandler(attribute, versionId, siteService, admService,
				admTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importSmartExtension(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new SmartExtensionServerCsvHandler(attribute, versionId, siteService,
				smartExtensionService, smartExtensionTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importWdm(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new WdmServerCsvHandler(attribute, versionId, siteService, wdmService,
				wdmTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importEthernetSwitch(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new EthernetSwitchServerCsvHandler(attribute, versionId, siteService,
				ethernetSwitchService, ethernetSwitchTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importRouter(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new RouterServerCsvHandler(attribute, versionId, siteService, routerService,
				routerTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importAtmSwitch(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new AtmSwitchServerCsvHandler(attribute, versionId, siteService, atmService,
				atmTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importDxx(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new DxxServerCsvHandler(attribute, versionId, siteService, dxxService,
				dxxTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importMiscTraffic(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new MiscTrafficServerCsvHandler(attribute, versionId, siteService,
				miscTrafficService, boardTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importTributariesConfiguration(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new TributariesConfigurationServerCsvHandler(attribute, versionId,
				transmissionLinkService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importZoneList(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new ZoneListServerCsvHandler(attribute, versionId, npsZoneService, npsAreaService,
				zonePointService, zoneTypeService, netStatusService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importExchange(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new ExchangeServerCsvHandler(attribute, versionId, siteService, netStatusService,
				exchangeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importRnc(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new RncServerCsvHandler(attribute, versionId, siteService, rncService,
				rncTypeService, operatorService, spusForRncService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importBts(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new BtsServerCsvHandler(attribute, versionId, siteService, btsService,
				btsTypeService, operatorService, bscService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importPgw(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new PgwServerCsvHandler(attribute, versionId);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importENodeB(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new ENodeBServerCsvHandler(attribute, versionId, siteService, eNodeBService,
				eNodeBTypeService, operatorService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importCoreElement(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new CoreElementServerCsvHandler(attribute, versionId, siteService,
				coreElementService, coreelementTypeService, functionalRoleService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importMsc(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new MscServerCsvHandler(attribute, versionId, siteService, mscService,
				mscTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importIpclk(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new IPclkServerCsvHandler(attribute, versionId, ipclkService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importHss(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new HssServerCsvHandler(attribute, versionId, hssService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importHlr(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new HlrServerCsvHandler(attribute, versionId, hlrService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importSgsn(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new SgsnServerCsvHandler(attribute, versionId, siteService, sgsnTypeService,
				sgsnService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importGgsn(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new GgsnServerCsvHandler(attribute, versionId, siteService, ggsnTypeService,
				ggsnService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importSgw(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new SgwServerCsvHandler(attribute, versionId, siteService, sgwTypeService,
				sgwService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importMgw(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new MgwServerCsvHandler(attribute, versionId, siteService, mgwTypeService,
				mgwService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importMfs(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {

		ServerCsvHandler handler = new MfsServerCsvHandler(attribute, versionId, siteService, mfsTypeService,
				mfsService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importMss(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {

		ServerCsvHandler handler = new MssServerCsvHandler(attribute, versionId, siteService, mssTypeService,
				mssService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importRanBs(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader, String nodeType) throws UcmdbException {
		ServerCsvHandler handler = new RanBsServerCsvHandler(attribute, versionId, siteService, ranBsNodeTypeService,
				ranBsNodeService, nodeType);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importNodeB(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new NodeBServerCsvHandler(attribute, versionId, siteService, nodeBTypeService,
				nodeBService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importMme(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new MmeServerCsvHandler(attribute, versionId, siteService, mmeTypeService,
				mmeService);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importTrau(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {

		ServerCsvHandler handler = new TrauServerCsvHandler(attribute, versionId, siteService, trauTypeService,
				trauService);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importIpData(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {

		ServerCsvHandler handler = new IpDataServerCsvHandler(attribute, versionId, siteService);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importIpDataV6(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {

		ServerCsvHandler handler = new IpDataV6ServerCsvHandler(attribute, versionId, siteService);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importTrauBoard(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {

		ServerCsvHandler handler = new TrauBoardServerCsvHandler(attribute, versionId, siteService);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importBoard(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new BoardServerCsvHandler(attribute, versionId);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importCabinet(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new CabinetServerCsvHandler(attribute, versionId);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importShelf(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new ShelfServerCsvHandler(attribute, versionId);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importPort(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new PortServerCsvHandler(attribute, versionId);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importIpRange(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new IpRangeServerCsvHandler(attribute, versionId);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importPassiveNode(byte[] bytes, Attribute[] attribute, String versionId, Category category,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new PassiveNodeServerCsvHandler(attribute, versionId, category);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importVLAN(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new VLANServerCsvHandler(attribute, versionId, vlanService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importReservedVlan(byte[] bytes, Attribute[] attributes, String versionId, String sep,
			boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new ReservedVlanServerCsvHandler(attributes, versionId, routerService,
				ethernetSwitchService, siteService, vlanService, reservedVlanService);
		parseFile(bytes, handler, sep, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importServiceInstanceInterface(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new ServiceInstanceInterfaceServerCsvHandler(attribute, versionId,
				serviceInstanceInterfaceService, nodeInterfaceService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importSubInterface(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new SubInterfaceServerCsvHandler(attribute, versionId, ipDataService,
				ipDataV6Service, vlanService, nodeInterfaceService, invNetworkElementService, logicalInterfaceService,
				ipRangeService, vrfService, neighborRecordService, physicalConfigurationService, vpnService,
				hsrpService, invPhysConfTemplateService, virtualInterfaceService, subInterfaceService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importElementAditionalInfo(byte[] bytes, Attribute[] attribute, String versionId,
			String sep, boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new ElementAdditionalInfoServerCsvHandler(attribute, versionId, invNodeShelfService,
				nodeCabinetService, logicalInterfaceService, transmissionLinkService, ospPathwayService,
				elementCustomizedAttributeService, elementAdditionalInfoService, nodeInterfaceService);
		parseFile(bytes, handler, sep, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importSRanController(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new SRanControllerServerCsvHandler(attribute, versionId, siteService,
				sRanControllerService, sRanControllerTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importPassiveCatalog(byte[] bytes, Attribute[] attribute, String versionId,
			Category category, String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new PassiveCatalogServerCsvHandler(attribute, versionId, category);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importRegions(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new RegionsServerCsvHandler(attribute, versionId, areaLevelService, npsAreaService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importZone(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new ZoneServerCsvHandler(attribute, versionId, zoneTypeService, npsZoneService,
				zonePointService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importCcInformations(byte[] bytes, Attribute[] attributes, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new CCInformationServerCsvHandlerNew(attributes, versionId, ccInformationService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importConfiguredRing(byte[] bytes, Attribute[] attributes, String versionId, String sep,
			boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new ConfiguredRingServerCsvHandler(attributes, versionId, netStatusService,
				configuredRingService, ringNEService);
		parseFile(bytes, handler, sep, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importNamingRule(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new NamingRuleServerCsvHandler(attribute, versionId, categoryService,
				passiveCatalogService, namingRuleCounterSizeService, namingRulesService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importPortConnection(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new PortConnectionServerCsvHandler(attribute, versionId, nodeInterfaceService,
				portConnectionService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importRanRanController(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new RanRanControllerServerCsvHandler(attribute, versionId, siteService,
				role2gControllerService, bscTypeService, sRanControllerService, rncTypeService, role3gControllerService,
				sRanControllerTypeService);

		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importLoopbackInterface(byte[] bytes, Attribute[] attribute, String versionId, String seperator, Boolean ignoreHeader, boolean isDeviceManagement, boolean overrideReserved)
	        throws UcmdbException{
		ServerCsvHandler handler = new LoopbackInterfaceServerCsvHandler(attribute, versionId
		        , isDeviceManagement, overrideReserved);
		 parseFile(bytes, handler, seperator, ignoreHeader);
		 return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importGNodeB(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {

		ServerCsvHandler handler = new GNodeBServerCsvHandler(attribute, versionId, siteService);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importSiteComponent(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new SiteComponentServerCsvHandler(attribute, versionId, invNodeShelfService,
				nodeCabinetService, logicalInterfaceService, transmissionLinkService, ospPathwayService,
				elementCustomizedAttributeService, elementAdditionalInfoService, nodeInterfaceService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importRSVP(byte[] bytes, Attribute[] attribute, String versionId, String sep,
			boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new RSVPServerCsvHandler(attribute, versionId, rsvpService, routerService);
		parseFile(bytes, handler, sep, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importHSRP(byte[] bytes, Attribute[] attributes, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new HSRPServerCsvHandler(attributes, versionId, hsrpRecordService,
				nodeInterfaceService, logicalInterfaceService);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importLogicalConfiguration(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader, String commandId) throws UcmdbException {
		ServerCsvHandler handler = new LogicalConfigurationServerCsvHandler(attribute, versionId, commandId);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importNeighborRecords(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new NeighborRecordServerCsvHandler(attribute, versionId, ipDataService,
				nodeInterfaceService, invNeighbordRecordService, false);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importIpRoutingTable(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new IpRoutingTableServerCsvHandler(attribute, versionId, routerTypeService,
				wdmService/* , routerService */, routingTableRecordService, invAdmService, invEthernetSwitchService,
				invIduService, invAtmSwitchService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importCapacityPlanningInfo(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new CapacityPlanningInfoServerCsvHandler(attribute, versionId, iduService,
				admService, routerService, ethernetSwitchService, wdmService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	private void parseFile(byte[] bytes, ServerCsvHandler handler, String sep, boolean ignoreHeader)
			throws UcmdbException {
		try {
			File f = null;
			try {
				f = NptUtils.bytesToFile(bytes);
			} catch (IOException e) {
				throw new UcmdbException(e);
			}
			handler.setIgnoreHeader(ignoreHeader);
			ServerCsvParser csvParser = new ServerCsvParser(handler, sep);
			csvParser.start(f);
			f.delete();
		} catch (UcmdbException e) {
			Throwable cause = e.getCause();
			if (cause instanceof UcmdbException) {
				throw (UcmdbException) cause;
			} else if (cause instanceof UcmdbException) {
				throw (UcmdbException) cause;
			} else {
				throw e;
			}
		}
	}

	public void importCopperDistributionFrames(List<Mdf> mdfs, String versionId) throws UcmdbException {

		Attribute[] attribute = new Attribute[13];
		attribute[0] = new Attribute(NptConstants.COPPER_DISTRIBUTION_FRAME_ID);
		attribute[1] = new Attribute(NptConstants.COPPER_DISTRIBUTION_FRAME_NAME);
		attribute[2] = new Attribute(NptConstants.siteAttribute);
		attribute[3] = new Attribute(NptConstants.Elements_Category);
		attribute[4] = new Attribute(NptConstants.COPPER_DISTRIBUTION_FRAME_CHANGED_BY);
		attribute[5] = new Attribute(NptConstants.COPPER_DISTRIBUTION_FRAME_WORK_AREA);
		attribute[6] = new Attribute(NptConstants.COPPER_DISTRIBUTION_FRAME_WORK);
		attribute[7] = new Attribute(NptConstants.COPPER_DISTRIBUTION_FRAME_WORK_BY);
		attribute[8] = new Attribute("Parent Name");
		attribute[9] = new Attribute("Parent Type");
		attribute[10] = new Attribute("Code");
		attribute[11] = new Attribute("Code2");
		attribute[12] = new Attribute("Exchange Code");
		for (int i = 0; i < attribute.length; i++)
			attribute[i].setCol(i);
		ServerCsvHandler handler = new CopperDistributionServerCsvHandler(attribute, versionId, exchangeService,
				siteService, mdfService, invMtaService, copperDistributionFrameTypeService, invMduService,
				invCopperDistributionFrameService);
		ServerParser parser = new ServerParser(handler, mdfs);
		parser.parseNpsObject();

	}

	public void importMdfCabinet(List<MdfCabinet> mdfCabinets, String versionId) throws UcmdbException {
		Attribute[] attribute = new Attribute[6];
		attribute[0] = new Attribute("Cabinet Name");
		attribute[1] = new Attribute("Rows Size");
		attribute[2] = new Attribute("Column Size");
		attribute[3] = new Attribute("Mdf Id");
		attribute[4] = new Attribute("Row Start Index");
		attribute[5] = new Attribute("Column Start Index");
		for (int i = 0; i < attribute.length; i++) {
			attribute[i].setCol(i);
		}
		ServerCsvHandler mdfCabinetServerCsvHandler = new MdfCabinetServerCsvHandler(attribute, versionId,
				mdfCabinetService, mdfService);
		ServerParser mdfCabinetParser = new ServerParser(mdfCabinetServerCsvHandler, mdfCabinets);
		mdfCabinetParser.parseNpsObject();

	}

	public void importMdfMagazine(List<MdfMagazine> mdfMagazines, String versionId) throws UcmdbException {

		Attribute[] attribute = new Attribute[11];
		attribute[0] = new Attribute("Magazine Name");
		attribute[1] = new Attribute("Cabinet Name");
		attribute[2] = new Attribute("Odf Id");
		attribute[3] = new Attribute("Magazine Type");
		attribute[4] = new Attribute("Node Interface Type");
		attribute[5] = new Attribute("Start Row");
		attribute[6] = new Attribute("Start Column");
		attribute[7] = new Attribute("Rows Size");
		attribute[8] = new Attribute("Columns Size");
		attribute[9] = new Attribute("Impedance");
		attribute[10] = new Attribute("Subscriber");

		for (int i = 0; i < attribute.length; i++) {
			attribute[i].setCol(i);
		}
		MdfMagazineServerCsvHandler mdfMagazineServerCsvHandler = new MdfMagazineServerCsvHandler(attribute, versionId,
				mdfService, mdfCabinetService, mdfMagazineService);
		ServerParser mdfMagazineParser = new ServerParser(mdfMagazineServerCsvHandler, mdfMagazines);
		mdfMagazineParser.parseNpsObject();

	}

	public void importMdfPort(List<MdfPort> mdfPorts, String versionId) throws UcmdbException {

		Attribute[] attribute = new Attribute[10];
		attribute[0] = new Attribute("Port Name");
		attribute[1] = new Attribute("Row Index");
		attribute[2] = new Attribute("Column Index");
		attribute[3] = new Attribute("MDF Id");
		attribute[4] = new Attribute("Color");
		attribute[5] = new Attribute("Description");
		attribute[6] = new Attribute("Cabinet Name");
		attribute[7] = new Attribute("Magazine Name");
		attribute[8] = new Attribute("BSW");
		attribute[9] = new Attribute("BSW Pair");
		for (int i = 0; i < attribute.length; i++) {
			attribute[i].setCol(i);
		}
		MdfPortsServerCsvHandler mdfPortsServerCsvHandler = new MdfPortsServerCsvHandler(attribute, versionId,
				mdfService, mdfCabinetService, mdfPortService);
		ServerParser mdfPortsParser = new ServerParser(mdfPortsServerCsvHandler, mdfPorts);
		mdfPortsParser.parseNpsObject();

	}

	public void importOspJumpering(List<OspJumpering> ospJumperingConfs, String versionId) throws UcmdbException {
		Attribute[] attributes = new Attribute[13];

		attributes[0] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.element1Id"));
		attributes[1] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.element1Type"));
		attributes[2] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.element1Key"));
		attributes[3] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.element1Side"));
		attributes[4] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.element2Id"));
		attributes[5] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.element2Type"));
		attributes[6] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.element2Key"));
		attributes[7] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.element2Side"));
		attributes[8] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.mainStatus"));
		attributes[9] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.secondaryStatus"));
		attributes[10] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.info"));
		attributes[11] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.changedBy"));
		attributes[12] = new Attribute(UcmdbI18nManager.getText("npt.conf.exportOspJumpConfiguration.changedDate"));

		for (int i = 0; i < attributes.length; i++) {
			attributes[i].setCol(i);
		}
		ServerCsvHandler handler = new OspConnectionServerCsvHandler(attributes, versionId);
		handler.setAutoImporter(true);
		ServerParser parser = new ServerParser(handler, ospJumperingConfs);
		parser.parseNpsObject();

	}

	public UcmdbErrorImport importProbe(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader) throws UcmdbException {
		ProbeServerCsvHandler handler = new ProbeServerCsvHandler(attribute, versionId, parameterService,
				commandService, commandInstanceService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importTransmissionLinkType(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader, String type) throws UcmdbException {
		Class<?> clazz = null;

		switch (type) {
		case NptConstants.NON_LEASED_LINE_LINK_TYPE:
			clazz = NonLeasedLineLink.class;
			break;
		case NptConstants.LEASED_LINE_OFFERED_CAPACITY:
			clazz = LeasedLineOfferedCapacity.class;
			break;
		default:
			break;
		}

		TransmissionLinkTypeServerCsvHandler handler = new TransmissionLinkTypeServerCsvHandler(attribute, clazz,
				versionId);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importEricssonIduTerminalAndFarEndId(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, boolean ignoreHeader) throws UcmdbException {

		ServerCsvHandler handler = new EricssonIduTerminalAndFarEndIdServerCsvHandler(attribute, versionId,
				nodeBoardService, iduTypeService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importInterfaceConfig(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException {

		ServerCsvHandler handler = new InterfaceConfigurationServerCsvHandler(attribute, versionId,
				invNetworkElementService, nodeInterfaceService, nodeInterfaceStatusService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importSiteWarehouseAssociation(byte[] bytes, Attribute[] attributes, String versionId,
			String sep, boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new SiteWarehouseAssociationServerCsvhandler(attributes, versionId, siteService,
				warehouseService, siteWarehouseAssociationService);
		parseFile(bytes, handler, sep, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importCustomerNeRelation(byte[] bytes, Attribute[] attributes, String versionId, String sep,
			boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new CustomNeAssociationServerCsvHandler(attributes, versionId, customerService,
				configuredRingNeRelationService, serviceAccountService, customerNERelationService,
				serviceAccountNeRelationService, slaNERelationService, configuredRingService, slaConfigurationService);
		parseFile(bytes, handler, sep, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importPortChannelPhamilyInterface(byte[] bytes, Attribute[] attribute, String versionId, String seperator, Boolean ignoreHeader, LogicalInterfaceType logicalInterfaceType,
	        boolean overrideReserved)  throws UcmdbException {
		ServerCsvHandler handler = new PortChannelServerCsvHandler(attribute, versionId,
		        ipAddressingService, logicalInterfaceType);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}

	public UcmdbErrorImport importPhysicalConfiguration(byte[] bytes, Attribute[] attribute, String versionId,
			String seperator, Boolean ignoreHeader) throws UcmdbException{
		ServerCsvHandler handler = new PhysicalConfigurationServerCsvHandler(attribute, versionId,ipAddressingService);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}
	public UcmdbErrorImport importLogicalInterface(byte[] bytes, Attribute[] attribute, String versionId, String seperator, Boolean ignoreHeader, LogicalInterfaceType logicalInterfaceType,
	        boolean overrideReserved) throws UcmdbException  {
		
		ServerCsvHandler handler = new VirtualEthernetInterfaceServerCsvHandler(attribute, versionId, ipAddressingService,logicalInterfaceType, overrideReserved);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}
	
	public UcmdbErrorImport importGroup(byte[] bytes, Attribute[] attributes, String versionId, String sep,
			boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new GroupServerCsvHandler(attributes, versionId, groupService);
		parseFile(bytes, handler, sep, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}
	public UcmdbErrorImport importTunnelInterface(byte[] bytes, Attribute[] attribute, String versionId, String seperator, Boolean ignoreHeader, LogicalInterfaceType logicalInterfaceType,
	        boolean overrideReserved) throws UcmdbException {
		ServerCsvHandler handler = new TunnelInterfaceServerCsvHandler(attribute, versionId, 
		        ipAddressingService, logicalInterfaceType, overrideReserved);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}
	public UcmdbErrorImport importVlanInterface(byte[] bytes, Attribute[] attribute, String versionId, String seperator, Boolean ignoreHeader, LogicalInterfaceType logicalInterfaceType, boolean overrideReserved)
	        throws UcmdbException{
		ServerCsvHandler handler = new L3VlanInterfaceServerCsvHandler(attribute, versionId,
		        ipAddressingService, logicalInterfaceType, overrideReserved);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}
	public UcmdbErrorImport importBDIInterface(byte[] bytes, Attribute[] attribute, String versionId, String seperator, Boolean ignoreHeader, LogicalInterfaceType logicalInterfaceType, boolean overrideReserved)
	        throws   UcmdbException {
		ServerCsvHandler handler = new BdiInterfaceServerCsvHandler(attribute, versionId, 
		        ipAddressingService, logicalInterfaceType, overrideReserved);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}
	
	public UcmdbErrorImport importCategory(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader)throws UcmdbException {
		ServerCsvHandler handler = new CategoryServerCsvHandler(attribute, versionId, categoryService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}

	
	public UcmdbErrorImport importRingInterface(byte[] bytes, Attribute[] attribute, String versionId, String seperator, Boolean ignoreHeader, LogicalInterfaceType logicalInterfaceType, boolean overrideReserved)
	        throws UcmdbException{
		ServerCsvHandler handler = new RingInterfaceServerCsvHandler(attribute, versionId,
		        ipAddressingService, logicalInterfaceType, overrideReserved);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}
	public UcmdbErrorImport importMuxRatio(byte[] bytes, Attribute[] attributes, String versionId, String sep, boolean ignoreHeader) throws UcmdbException {
		ServerCsvHandler handler = new MuxRatioServerCsvHandler(attributes, versionId);
		parseFile(bytes, handler, sep, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}
	
	public UcmdbErrorImport importOperator(byte[] bytes, Attribute[] attribute, String versionId, String seperator,
			Boolean ignoreHeader)throws UcmdbException {
		ServerCsvHandler handler = new OperatorServerCsvHandler(attribute, versionId, operatorService);
		parseFile(bytes, handler, seperator, ignoreHeader);

		return handler.getUcmdbErrorImport();
	}
public UcmdbErrorImport importTransmissionLink(byte[] bytes, Attribute[] attribute, String versionId, String seperator, Boolean ignoreHeader) throws UcmdbException {
		 ServerCsvHandler handler = new Transmission1x3xParser(attribute, versionId,  true, false);
		parseFile(bytes, handler, seperator, ignoreHeader);
		return handler.getUcmdbErrorImport();
	}
	
}