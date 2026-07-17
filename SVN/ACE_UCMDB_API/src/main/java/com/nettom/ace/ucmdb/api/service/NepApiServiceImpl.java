package com.nettom.ace.ucmdb.api.service;

import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;
import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;
import com.bilgi.geokit.kernel.feature.geom.GKPoint;
import com.bilgi.geokit.kernel.transform.GKCoordinateTransformFactory;
import com.bilgi.geokit.kernel.transform.GKICoordinateTransform;
import com.jamonapi.Monitor;
import com.jamonapi.MonitorFactory;
import com.mobinets.nep.api.model.AssetClassificationTo;
import com.mobinets.nep.api.model.BoardDetailsTO;
import com.mobinets.nep.api.model.BoardTO;
import com.mobinets.nep.api.model.BoqParams;
import com.mobinets.nep.api.model.CreateBoardParams;
import com.mobinets.nep.api.model.CreateMpiParam;
import com.mobinets.nep.api.model.CreateNEPProjectParam;
import com.mobinets.nep.api.model.CreateNeNepResponse;
import com.mobinets.nep.api.model.CreateNeParam;
import com.mobinets.nep.api.model.CreateOmanTelItemCodeParam;
import com.mobinets.nep.api.model.CreateShelfParams;
import com.mobinets.nep.api.model.CreateSiteAbstractParams;
import com.mobinets.nep.api.model.CreateSiteExtendedParams;
import com.mobinets.nep.api.model.CreateSiteNepResponse;
import com.mobinets.nep.api.model.CreateSiteParams;
import com.mobinets.nep.api.model.CustomizedAttributeFilterInput;
import com.mobinets.nep.api.model.DiscrepancyReportTO;
import com.mobinets.nep.api.model.ElementCatalogueTO;
import com.mobinets.nep.api.model.FetchNetworkDetailsTo;
import com.mobinets.nep.api.model.FinalAsBuiltParam;
import com.mobinets.nep.api.model.GetBoardParams;
import com.mobinets.nep.api.model.HWElementTO;
import com.mobinets.nep.api.model.ImpactAnalysisDbServiceParam;
import com.mobinets.nep.api.model.ImpactAnalysisElement;
import com.mobinets.nep.api.model.ImpactedNeTO;
import com.mobinets.nep.api.model.ImpactedServiceTO;
import com.mobinets.nep.api.model.LinkDetailsTO;
import com.mobinets.nep.api.model.LocationTO;
import com.mobinets.nep.api.model.LogCrTaskParams;
import com.mobinets.nep.api.model.MpiDesignTO;
import com.mobinets.nep.api.model.NEDetailsTO;
import com.mobinets.nep.api.model.NEHWInventory;
import com.mobinets.nep.api.model.NETO;
import com.mobinets.nep.api.model.NePmDataParams;
import com.mobinets.nep.api.model.NepFault;
import com.mobinets.nep.api.model.NepMetaInfo;
import com.mobinets.nep.api.model.NepResponse;
import com.mobinets.nep.api.model.NodePmDataParams;
import com.mobinets.nep.api.model.NodePmDataTo;
import com.mobinets.nep.api.model.PortTO;
import com.mobinets.nep.api.model.RcaBasedTopologyTO;
import com.mobinets.nep.api.model.RiaForManualTtParam;
import com.mobinets.nep.api.model.RiaForManualTtTo;
import com.mobinets.nep.api.model.SessionDetails;
import com.mobinets.nep.api.model.ShelfTO;
import com.mobinets.nep.api.model.SiteComponentTO;
import com.mobinets.nep.api.model.SiteCoordinateParams;
import com.mobinets.nep.api.model.SiteCoordinateSystem;
import com.mobinets.nep.api.model.SiteCoordinateTO;
import com.mobinets.nep.api.model.SiteFilteringInput;
import com.mobinets.nep.api.model.SiteInventoryTO;
import com.mobinets.nep.api.model.SiteSearchParam;
import com.mobinets.nep.api.model.SiteStatusParams;
import com.mobinets.nep.api.model.SiteTO;
import com.mobinets.nep.api.model.TopologyBasedImpactedNeTO;
import com.mobinets.nep.api.model.TroubleTicketEnrichmentParam;
import com.mobinets.nep.api.model.TroubleTicketEnrichmentTo;
import com.mobinets.nep.api.model.UpdateAssetIdParam;
import com.mobinets.nep.api.model.UpdateCrStatusParams;
import com.mobinets.nep.api.model.UpdateNEPProjectParam;
import com.mobinets.nep.api.model.UpdateTicketsStatusParam;
import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.CustomizedAttributeSearchInput;
import com.nettom.ace.ucmdb.domain.dto.NamingRulesParmaters;
import com.nettom.ace.ucmdb.domain.dto.SiteSearchInput;
import com.nettom.ace.ucmdb.domain.dto.SiteSearchResult;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.NamingRules;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.QNepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FailureLevel;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.catalog.QShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.SiteManager;
import com.nettom.ace.ucmdb.domain.model.catalog.association.customitemcode.NepCatalogClassification;
import com.nettom.ace.ucmdb.domain.model.common.YesNoOption;
import com.nettom.ace.ucmdb.domain.model.cr.CrLog;
import com.nettom.ace.ucmdb.domain.model.cr.NeCrLog;
import com.nettom.ace.ucmdb.domain.model.dto.CreateNodeInput;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspConnection;
import com.nettom.ace.ucmdb.domain.model.hibernate.AntennaOnSite;
import com.nettom.ace.ucmdb.domain.model.hibernate.AntennaSideArm;
import com.nettom.ace.ucmdb.domain.model.history.HistoryReference;
import com.nettom.ace.ucmdb.domain.model.mpi.QNepMpi;
import com.nettom.ace.ucmdb.domain.model.mpls.cloud.Cloud;
import com.nettom.ace.ucmdb.domain.model.network.Adm;
import com.nettom.ace.ucmdb.domain.model.network.AntennaArm;
import com.nettom.ace.ucmdb.domain.model.network.AntennaSupport;
import com.nettom.ace.ucmdb.domain.model.network.Cgp;
import com.nettom.ace.ucmdb.domain.model.network.Circuit;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Combiner;
import com.nettom.ace.ucmdb.domain.model.network.CoreElement;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.Feeder;
import com.nettom.ace.ucmdb.domain.model.network.Ggsn;
import com.nettom.ace.ucmdb.domain.model.network.Hlr;
import com.nettom.ace.ucmdb.domain.model.network.Hss;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.Idu;
import com.nettom.ace.ucmdb.domain.model.network.Ipclk;
import com.nettom.ace.ucmdb.domain.model.network.Jumper;
import com.nettom.ace.ucmdb.domain.model.network.MDU;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Mgw;
import com.nettom.ace.ucmdb.domain.model.network.MiscTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Msc;
import com.nettom.ace.ucmdb.domain.model.network.Mss;
import com.nettom.ace.ucmdb.domain.model.network.MultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.ONT;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.Pgw;
import com.nettom.ace.ucmdb.domain.model.network.QGenerator;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.QTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.RadioAntenna;
import com.nettom.ace.ucmdb.domain.model.network.RanBsNode;
import com.nettom.ace.ucmdb.domain.model.network.Repeater;
import com.nettom.ace.ucmdb.domain.model.network.Sgsn;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.SmartExtension;
import com.nettom.ace.ucmdb.domain.model.network.SpliceModule;
import com.nettom.ace.ucmdb.domain.model.network.Splitter;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.Tma;
import com.nettom.ace.ucmdb.domain.model.network.Tmb;
import com.nettom.ace.ucmdb.domain.model.network.TrackingArea;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.model.network.XDSLBox;
import com.nettom.ace.ucmdb.domain.model.network.XDSLSplitter;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.CustomizableAttributesConstants;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.network.enums.NamingRuleCounterOrder;
import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell;
import com.nettom.ace.ucmdb.domain.model.network.fourg.MME;
import com.nettom.ace.ucmdb.domain.model.network.fourg.SGW;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Dxx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmDfd;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Mfs;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trau;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trx;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveCatalog;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveNode;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QPassiveCatalog;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfo;
import com.nettom.ace.ucmdb.domain.model.network.threeg.AtmSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.EthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.network.threeg.SRanController;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCell;
import com.nettom.ace.ucmdb.domain.model.network.zone.AreaLevel;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsZone;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelfCommon;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Tranceiver;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.BoardBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences.PreferencesType;
import com.nettom.ace.ucmdb.domain.model.reporting.AdditionalInfoReportingElement;
import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.repository.version.CategoryService;
import com.nettom.ace.ucmdb.domain.service.PassiveElementService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.domain.service.common.ElementAdditionalHelper;
import com.nettom.ace.ucmdb.utils.NamingConventionsUtilities;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;;

@Service
public class NepApiServiceImpl extends CommonApi implements NepApiService {

	private static final Log log = LogFactory.getLog(NepApiServiceImpl.class);

	private Integer logCrApiDiffTime;

	String error = "";

	private String nodeMatchingType;

	private static final String SITE = "SITE";
	private static final String NE = "NE";
	private static final String BOARD = "BOARD";
	private static final String TRANSMISSIONLINK = "TRANSMISSIONLINK";
	private static final String NODEINTERFACE = "NODEINTERFACE";

	public void setLogCrApiDiffTime(Integer logCrApiDiffTime) {
		this.logCrApiDiffTime = logCrApiDiffTime;
	}

	public void setNodeMatchingType(String nodeMatchingType) {
		this.nodeMatchingType = nodeMatchingType;
	}

	@Override
	public ShelfTO getShelf(String neId, String neType, Integer cabinetIndex, Integer shelfIndex,
			SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkParamsGetShelf(neId, neType, shelfIndex);
		PossibleNodeType type = resolveType(neType);
		int cabinet = resolveCabinetIndex(cabinetIndex);

		try {
			return convertFromNodeShelfToShelfTO(UcmdbServiceProvider.getInstance().getNodeShelfService()
					.findShelfByNodeAndCabinet(neId, type.name(), cabinet, shelfIndex, versionId), neId);
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}
	}

	public ShelfTO convertFromNodeShelfToShelfTO(NodeShelf shelf, String nodeId) {
		if (shelf == null) {
			return null;
		}

		ShelfTO dto = new ShelfTO();
		dto.setObjectId(shelf.getId());
		dto.setShelf(shelf.getShelfIndex());
		dto.setShelfType(shelf.getShelfType());
		dto.setShelfDescription(shelf.getDescription());
		dto.setRuIndex(shelf.getStartRu());
		dto.setShelfManufacturer(shelf.getManufacturerName());
		return dto;
	}

	@Override
	public BoardTO getBoard(GetBoardParams getBoardParams, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkParamsGetBoard(getBoardParams);
		PossibleNodeType type = resolveType(getBoardParams.getNeType());
		int shelfIndex = resolveShelfIndex(getBoardParams.getShelfIndex());
		int cabinetIndex = resolveCabinetIndex(getBoardParams.getCabinetIndex());

		try {
			return convertFromBoardToBoardTO(
					UcmdbServiceProvider.getInstance().getNodeBoardService().findBoardByNodeAndCabinetAndSlot(versionId,
							getBoardParams.getNeId(), type.name(), cabinetIndex, shelfIndex, getBoardParams.getSlot(),
							getBoardParams.getSubslot()),
					getBoardParams.getNeId());

		} catch (NepFault fault) {
			throw fault;
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}
	}

	@Override
	@ToBeImplemented
	public HWElementTO getElementByUniqueID(String uniqueIdType, String uniqueId, SessionDetails session)
			throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkParamsGetElementByUniqueId(uniqueIdType, uniqueId);
		try {
			return convertObjectToHW(getElementByUniqueID(uniqueIdType, uniqueId, versionId));
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}
	}

	public Object getElementByUniqueID(String uniqueIdType, String uniqueId, String versionId) throws UcmdbException {

		HistoryReference hr = UcmdbServiceProvider.getInstance().getPhysicalConfigurationService()
				.getTelecomNodeByUniqueId(uniqueIdType, uniqueId, versionId);
		if (hr != null) {
			String fullId = hr.getElementid();
			String nodeObjectId = resolveNodeObjectID(fullId);
			return resolveObject(fullId, hr.getElementType(), nodeObjectId, versionId, uniqueIdType, uniqueId);
		}

		return hr;
	}

	@Override
	public void createShelf(CreateShelfParams createShelfParams, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkParamsCreateShelf(createShelfParams);
		PossibleNodeType type = resolveType(createShelfParams.getNeType());
		int shelf = resolveShelfIndex(createShelfParams.getShlefIndex());
		int cabinet = resolveCabinetIndex(createShelfParams.getCabinetIndex());

		try {
			UcmdbServiceProvider.getInstance().getNodeShelfService().createNodeShelf(createShelfParams.getNeId(), type,
					cabinet, shelf, createShelfParams.getShelfType(), createShelfParams.getStartRU(), versionId);
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}

	}

	@Override
	public void createBoard(CreateBoardParams createBoardParams, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkParamsCreateBoard(createBoardParams);
		PossibleNodeType type = resolveType(createBoardParams.getNeType());
		int cabinet = resolveCabinetIndex(createBoardParams.getCabinetIndex());
		BoardType boardType = new BoardType();
		boardType.setBoardTypeCode(createBoardParams.getBoardType());
		boardType.setDescription(createBoardParams.getDescription());
		boardType.setNodeType(type.toString());
		InvNetworkElement invNetworkElement = new InvNetworkElement();
		invNetworkElement.setId(createBoardParams.getNeId());
		invNetworkElement.setNodeType(type);
		invNetworkElement.setObjectId(createBoardParams.getNeId());
		invNetworkElement.setVersionId(versionId);

		
		try {
			UcmdbServiceProvider.getInstance().getNodeBoardService().createDefaultBoard(boardType, invNetworkElement);
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}
	}

	@Override
	public void updateShelf(String neId, String neType, String shelfKey, String attribute, String value,
			SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkParamsUpdateShelf(neId, neType, shelfKey, attribute, value);
		resolveType(neType);
		try {
			UcmdbServiceProvider.getInstance().getNodeShelfService().updateShelf(neId, neType, shelfKey, attribute,
					value, versionId);
		} catch (UcmdbException e) {
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}
	}

	@Override
	public void updateBoard(String neId, String neType, String boardKey, String attribute, String value,
			SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkParamsUpdateBoard(neId, neType, boardKey, attribute, value);
		resolveType(neType);
		try {
			UcmdbServiceProvider.getInstance().getNodeBoardService().updateBoard(neId, neType, boardKey, attribute,
					value, versionId);
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}

	}

	@Override
	public BoardDetailsTO getBoardDetails(String elemenType, String elementId, String neType, String subElementId,
			SessionDetails session) throws NepFault {
		try {
			Version version = resolveVersion(session);
			String versionId = null;
			versionId = version.getIdVersion();
//			setAuthentication(versionId);

			checkGetBoardDetailsParams(elemenType, elementId, neType, subElementId);

			Integer cabinetIndex = Integer.parseInt(subElementId.split("/")[0]);
			Integer shelfIndex = Integer.parseInt(subElementId.split("/")[1]);
			Integer slotIndex = Integer.parseInt(subElementId.split("/")[2]);
			Integer subslotIndex = Integer.parseInt(subElementId.split("/")[3]);

			PossibleNodeType nodeType = resolveType(neType);
			int shelf = resolveShelfIndex(shelfIndex);
			int cabinet = resolveCabinetIndex(cabinetIndex);
			NodeBoard board = UcmdbServiceProvider.getInstance().getNodeBoardService().findBoardByNodeAndCabinetAndSlot(
					versionId, elementId, nodeType.name(), cabinetIndex, shelfIndex, slotIndex, subslotIndex);
			if (board == null) {
				throw new NepFault(NepFault.BOARD_NOT_FOUND, "Board was not found at specified position.");
			}
			YesNoOption isProtection = board != null ? YesNoOption.fromBooleanValue(board.isProtection()) : null;
			String protection = null;
			if (isProtection != null)
				protection = isProtection.toString();
//			return new BoardDetailsTO(board.getNode().getElementName(), board.getNode().getObjectId(), subElementId,
//					board.getBoardSerialNumber(), board.getPartNumber(), board.getBoardTypeCode(), protection);
			return new BoardDetailsTO(board.getElementName(), board.getElementId(), subElementId,
					board.getBoardSerialNumber(), board.getPartNumber(), board.getBoardTypeCode(), protection);
		} catch (NepFault e) {
			log.error(e.getMessage());
			throw new NepFault(e.getErrorCode(), e.getMessage());
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}
	}

	@Override
	public PortTO getPortDetails(String elementType, String elementId, String neType, String subElementId,
			SessionDetails session) throws NepFault {
		PortTO portTo = null;
		try {
			Version version = resolveVersion(session);
			String versionId = null;
			versionId = version.getIdVersion();
//			setAuthentication(versionId);
			checkPortDetailsRequierdFields(elementType, elementId, neType);
			checkElementTypeForPortDetails(elementType);
			checkGetPortParams(subElementId);
			PossibleNodeType nodeType = resolveType(neType);

			TelecomNodeBean<?> node = UcmdbServiceProvider.getInstance().getVersionService()
					.getTelecomNodeByNodeTypeAndObjectId(nodeType.name(), elementId, versionId);

			if (node == null)
				throw new NepFault(NepFault.NE_NOT_FOUND, ": Node with objectId=" + elementId + " was not found");

			TelecomNodePhyInfo telecomNodePhyInfo = UcmdbServiceProvider.getInstance().getPhysicalConfigurationService()
					.fillTelPhInfo(node, versionId);
			if (telecomNodePhyInfo != null) {
				NodeInterfaceBean nodeInterface = telecomNodePhyInfo.getNodeInterfaceByKey(node, subElementId);
				Map<String, Tranceiver> tranceiversByCode = new HashMap<>();
				if (nodeInterface.isTransceiver()) {
					for (Tranceiver tranceiver : UcmdbServiceProvider.getInstance().getVersionService()
							.getTranceivers()) {
						if (tranceiver.getTranceiverCode() != null)
							tranceiversByCode.put(tranceiver.getTranceiverCode().toUpperCase(), tranceiver);
					}
				}

				portTo = convertToPortTo(nodeInterface, tranceiversByCode);
			}
		} catch (NepFault e) {
			log.error(e.getMessage());
			throw new NepFault(e.getErrorCode(), e.getMessage());
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}
		return portTo;
	}

	private void checkElementTypeForPortDetails(String elementType) throws NepFault {
		if (!elementType.equalsIgnoreCase("NODEINTERFACE")) {
			throw new NepFault(NepFault.INVALID_ELEMENT_TYPE,
					"Invalid elementType, ElementType should be NODEINTERFACE");
		}
	}

	private void checkPortDetailsRequierdFields(String elemenType, String elementId, String neType) throws NepFault {
		if (elemenType == null || elemenType.isEmpty()) {
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Element Type is required !");
		}

		if (elementId == null || elementId.isEmpty()) {
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Element ID  is required !");
		}

		if (neType == null || neType.isEmpty()) {
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "NE Type  is required !");
		}
	}

	private PortTO convertToPortTo(NodeInterfaceBean nodeInterface, Map<String, Tranceiver> tranceiversByCode)
			throws NepFault {
		if (nodeInterface == null)
			throw new NepFault(NepFault.PORT_NOT_FOUND, "Node Interface Not Found");

		String parentNeName = null;
		String parentNeId = null;
		String portType = nodeInterface.getInterfaceType() != null ? nodeInterface.getInterfaceType().toString() : null;
		String portSfpPartNumber = null;
		Boolean isProtectionStatus = false;

		if (nodeInterface.getNode() != null) {
			parentNeName = nodeInterface.getNode().getName();
			parentNeId = nodeInterface.getNode().getObjectId();
		}
		// should be implemented later
//		if (nodeInterface.getNodeInterface() != null)
//			isProtectionStatus = ProtectionPortUtils.isProtectionPort(nodeInterface);

		if (nodeInterface.isTransceiver()) {
			String sfpDesc = nodeInterface.getNodeInterface() != null
					? nodeInterface.getNodeInterface().getSfpDescription() != null
							? nodeInterface.getNodeInterface().getSfpDescription().toUpperCase()
							: null
					: null;
			if (sfpDesc != null && tranceiversByCode.containsKey(sfpDesc)) {
				Tranceiver tranceiver = tranceiversByCode.get(nodeInterface.getKey());
				portSfpPartNumber = tranceiver.getPartNumber();
			}
		}
		String capacity = nodeInterface.getInterfaceType() != null
				? nodeInterface.getInterfaceType().getCapacity() != null
						? nodeInterface.getInterfaceType().getCapacity().toString()
						: null
				: null;
		return new PortTO(parentNeName, parentNeId, nodeInterface.getKey(), nodeInterface.getNodeInterfaceName(),
				portType, capacity, nodeInterface.getSerial(), portSfpPartNumber,
				YesNoOption.fromBooleanValue(isProtectionStatus).name());
	}

	private void checkGetPortParams(String subElementId) throws NepFault {

		if (subElementId == null || subElementId.isEmpty()) {
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Sub-Element ID  is required !");
		}

		else if (subElementId.split("/").length != 5) {
			throw new NepFault(NepFault.UNFORMATED_Index,
					"Sub-Element ID format should be as CabinetIndex/ShelfIndex/SlotIndex/SubslotIndex/PortIndex");
		} else {
			Boolean unformatted = false;
			for (String index : subElementId.split("/")) {
				try {
					Integer.parseInt(index);
				} catch (Exception e) {
					unformatted = true;
					break;
				}
			}
			if (unformatted)
				throw new NepFault(NepFault.UNFORMATED_Index,
						"CabinetIndex/ShelfIndex/SlotIndex/SubslotIndex/PortIndex should be Numbers");
		}

	}

	private void checkGetBoardDetailsParams(String elemenType, String neId, String neType, String subElementId)
			throws NepFault {

		String params = "";
		int count = 0;
		if (elemenType == null || elemenType.isEmpty()) {
			count++;
			params += "Element Type ";
		}
		if (neId == null || neId.isEmpty()) {
			count++;
			params += "Element ID ";
		}

		if (neType == null || neType.isEmpty()) {
			count++;
			params += "Ne Type ";
		}
		if (subElementId == null || subElementId.isEmpty()) {
			count++;
			params += "Sub-Element ID ";
		}
		if (count > 1)
			params += " are required !";
		else
			params += " is required !";

		if (count > 0)
			throw new NepFault(NepFault.MISSING_NE_PARAMS, params);

		if (!elemenType.equalsIgnoreCase("board"))
			throw new NepFault(NepFault.INVALID_ELEMENT_TYPE, "Invalid elementType, it should be Board");

		if (subElementId.split("/").length != 4) {
			throw new NepFault(NepFault.UNFORMATED_Index,
					"Sub-Element ID format should be as CabinetIndex/ShelfIndex/SlotIndex/SubslotIndex");
		} else {
			Boolean unformatted = false;
			for (String index : subElementId.split("/")) {
				try {
					Integer.parseInt(index);
				} catch (Exception e) {
					unformatted = true;
					break;
				}
			}
			if (unformatted)
				throw new NepFault(NepFault.UNFORMATED_Index,
						"CabinetIndex/ShelfIndex/SlotIndex/SubslotIndex should be Numbers");

		}
	}

	private void checkParamsGetShelf(String neId, String neType, Integer shelfIndex) throws NepFault {

		if (neId == null || neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id must be filled");
		neId = NptUtils.trimAll(neId);
		if (neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id cannot be empty or space");

		if (neType == null || neType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type must be filled");
		neType = NptUtils.trimAll(neType);
		if (neType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type cannot be empty or space");

		if (shelfIndex == null)
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Shelf Index must be filled");
	}

//
	private void checkParamsGetBoard(GetBoardParams getBoardParams) throws NepFault {
		String params = "";
		if (getBoardParams != null) {
			if (getBoardParams.getNeId() == null || getBoardParams.getNeId().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id must be filled");
			getBoardParams.setNeId(NptUtils.trimAll(getBoardParams.getNeId()));
			if (getBoardParams.getNeId().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id cannot be empty or space");

			if (getBoardParams.getNeType() == null || getBoardParams.getNeType().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type must be filled");
			getBoardParams.setNeType(NptUtils.trimAll(getBoardParams.getNeType()));
			if (getBoardParams.getNeType().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type cannot be empty or space");

			if (getBoardParams.getSlot() == null)
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Slot must be filled");
		} else {
			params = "Node Id, Node Type and Slot are required !";
			throw new NepFault(NepFault.MISSING_NE_PARAMS, params);
		}
	}

	private void checkParamsGetElementByUniqueId(String uniqueIDType, String uniqueID) throws NepFault {
		if (uniqueIDType == null || uniqueIDType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Unique Type Id must be filled");
		uniqueIDType = NptUtils.trimAll(uniqueIDType);
		if (uniqueIDType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Unique Type Id cannot be empty or space");

		if (uniqueID == null || uniqueID.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Unique Id must be filled");
		uniqueID = NptUtils.trimAll(uniqueID);
		if (uniqueID.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Unique Id cannot be empty or space");
	}

	private void checkParamsUpdateShelf(String neId, String neType, String shelfKey, String attribute, String value)
			throws NepFault {
		if (neId == null || neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id must be filled");
		neId = NptUtils.trimAll(neId);
		if (neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id cannot be empty or space");

		if (neType == null || neType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type must be filled");
		neType = NptUtils.trimAll(neType);
		if (neType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type cannot be empty or space");

		if (shelfKey == null || shelfKey.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Shelf Key must be filled");
		shelfKey = NptUtils.trimAll(shelfKey);
		if (shelfKey.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Shelf Key cannot be empty or space");

		if (attribute == null || attribute.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Attribute must be filled");
		attribute = NptUtils.trimAll(attribute);
		if (attribute.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Attribute cannot be empty or space");

		if (value == null || value.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Value must be filled");
		value = NptUtils.trimAll(value);
		if (value.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Value cannot be empty or space");
	}

	private void checkParamsUpdateBoard(String neId, String neType, String boardKey, String attribute, String value)
			throws NepFault {
		if (neId == null || neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id must be filled");
		neId = NptUtils.trimAll(neId);
		if (neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id cannot be empty or space");

		if (neType == null || neType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type must be filled");
		neType = NptUtils.trimAll(neType);
		if (neType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type cannot be empty or space");

		if (boardKey == null || boardKey.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Board Key must be filled");
		boardKey = NptUtils.trimAll(boardKey);
		if (boardKey.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Board Key cannot be empty or space");

		if (attribute == null || attribute.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Attribute must be filled");
		attribute = NptUtils.trimAll(attribute);
		if (attribute.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Attribute cannot be empty or space");

		if (value == null || value.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Value must be filled");
		value = NptUtils.trimAll(value);
		if (value.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Value cannot be empty or space");
	}

	private void checkParamsCreateShelf(CreateShelfParams createShelfParams) throws NepFault {
		String params = "";
		if (createShelfParams != null) {
			if (createShelfParams.getNeId() == null || createShelfParams.getNeId().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id must be filled");
			createShelfParams.setNeId(NptUtils.trimAll(createShelfParams.getNeId()));
			if (createShelfParams.getNeId().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id cannot be empty or space");

			if (createShelfParams.getNeType() == null || createShelfParams.getNeType().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type must be filled");
			createShelfParams.setNeType(NptUtils.trimAll(createShelfParams.getNeType()));
			if (createShelfParams.getNeType().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type cannot be empty or space");

			if (createShelfParams.getShelfType() == null || createShelfParams.getShelfType().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Shelf Type must be filled");
			createShelfParams.setShelfType(NptUtils.trimAll(createShelfParams.getShelfType()));
			if (createShelfParams.getShelfType().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Shelf Type cannot be empty or space");

			if (createShelfParams.getStartRU() == null)
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Start RU must be filled");

		} else {
			params = "Node Id, Node Type, Shelf Type and Start RU are required !";
			throw new NepFault(NepFault.MISSING_NE_PARAMS, params);
		}
	}

	private void checkParamsCreateBoard(CreateBoardParams createBoardParams) throws NepFault {

		String params = "";
		if (createBoardParams != null) {
			if (createBoardParams.getNeId() == null || createBoardParams.getNeId().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id must be filled");
			createBoardParams.setNeId(NptUtils.trimAll(createBoardParams.getNeId()));
			if (createBoardParams.getNeId().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id cannot be empty or space");

			if (createBoardParams.getNeType() == null || createBoardParams.getNeType().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type must be filled");
			createBoardParams.setNeType(NptUtils.trimAll(createBoardParams.getNeType()));
			if (createBoardParams.getNeType().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type cannot be empty or space");

			if (createBoardParams.getSlot() == null)
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Slot must be filled");

			if (createBoardParams.getSubslot() == null)
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Sub Slot must be filled");

			if (createBoardParams.getBoardType() == null || createBoardParams.getBoardType().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Board Type must be filled");
			createBoardParams.setBoardType(NptUtils.trimAll(createBoardParams.getBoardType()));
			if (createBoardParams.getBoardType().isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Board Type cannot be empty or space");

		} else {
			params = "Node Id, Node Type, Slot, Sub Slot and Board Type are required !";
			throw new NepFault(NepFault.MISSING_NE_PARAMS, params);
		}
	}

	@ToBeImplemented(by = "albanna")
	private HWElementTO convertObjectToHW(Object obj) throws NepFault {

		HWElementTO hw = null;
		if (obj != null) {
			hw = new HWElementTO();

			if (obj instanceof NodeBoard) {
				NodeBoard board = (NodeBoard) obj;
				TelecomNodeBean<?> node = board.getNode();
				hw.setNeId(node != null ? node.getObjectId() : null);
//				hw.setParentNEName(node != null && node.getParentTelecomComponent() != null
//						? node.getParentTelecomComponent().getNptName()
//						: null);
				hw.setElementType(board.getNode() != null ? board.getElementName() : null);
				hw.setElementName(board.getElementName());
//				hw.setKey(board.getKey());
			}
//			if (obj instanceof NodeShelf) {
//				NodeShelf shelf = (NodeShelf) obj;
//				TelecomNodeBean<?> node = shelf.getNode();
//				hw.setNeId(node != null ? node.getObjectId() : null);
//				hw.setParentNEName(node != null && node.getParentTelecomComponent() != null
//						? node.getParentTelecomComponent().getNptName()
//						: null);
//				hw.setElementName(shelf.getName());
//				hw.setElementType(PossibleNodeType.Shelf.name());
//				hw.setKey(shelf.getKey());
//			}
//			if (obj instanceof NodeCabinet) {
//				NodeCabinet cabinet = (NodeCabinet) obj;
//				TelecomNodeBean<?> node = cabinet.getNode();
//				hw.setNeId(node != null ? node.getObjectId() : null);
//				hw.setParentNEName(node != null && node.getParentTelecomComponent() != null
//						? node.getParentTelecomComponent().getNptName()
//						: null);
//				hw.setElementName(cabinet.getNptName());
//				hw.setElementType(PossibleNodeType.Cabinet.name());
//				hw.setKey(cabinet.getCabinetIndex() + "");
//			}
		} else
			throw new NepFault(NepFault.NE_NOT_FOUND, "Object not found !");
		return hw;
	}

	private BoardTO convertFromBoardToBoardTO(NodeBoard board,String neId) throws NepFault {
		if(board != null)
		{
					
			BoardTO boardTO = new BoardTO();
			boardTO.setBoardDescription(board.getDescription());
			boardTO.setBoardManufacturer(board.getManufacturerName());
			boardTO.setBoardManufacturingDate(board.getManufacturingDate() != null ? board.getManufacturingDate().toString() : "");
			boardTO.setBoardModel(board.getModel());
			boardTO.setBoardPartNumber(board.getPartNumber());
			boardTO.setBoardSerialNumber(board.getBoardSerialNumber());
//			boardTO.setBoardType(board.getBoardType());
//			boardTO.setCabinet(board.getCabinet());
			boardTO.setCabinetDescription("");//?
			boardTO.setCabinetIssueNumber("");//?
			boardTO.setCabinetManufacturer("");//?
			boardTO.setCabinetManufacturingDate("");//?
			boardTO.setCabinetPartNumber("");//?
			boardTO.setCabinetSN("");//?
			boardTO.setCabinetType("");//?
			boardTO.setCaption(board.getCaption());
			boardTO.setFarEndID(board.getFarEndId());
			boardTO.setHubSite("");
//			boardTO.setIndexOnSlot(board.getIndexOnSlot());
//			boardTO.setMergedBoard(board.getMergedBoard() != null ? board.getMergedBoard().getName() : null);
			boardTO.setModel(board.getModel());
//			boardTO.setNepStatus(board.getNetStatus() != null ? board.getNetStatus().getName() : null);
//			boardTO.setNodeType(board.getNodeType() != null ? board.getNodeType().name() : null);
//			boardTO.setObjectId(neId+"/c"+board.getCabinet()+"/sh"+board.getShelf()+"/s"+board.getSlot()+"/sb"+board.getIndexOnSlot());
//			boardTO.setObjectName(board.getName());
//			boardTO.setParentSite(board.getNode() != null && board.getNode().getSiteId() != null ? board.getNode().getSite().getName() : null);
//			boardTO.setProtectionBorad(board.getProtectionBoard() != null ? board.getProtectionBoard().getName() : null);
			boardTO.setRuIndex(null);//?
//			boardTO.setShelf(board.getShelf());
			boardTO.setShelfDescription("");//?
			boardTO.setShelfIssueNumber("");//?
			boardTO.setShelfManufacturer("");//?
			boardTO.setShelfManufacturingDate("");//?
			boardTO.setShelfPartNumber("");//?
			boardTO.setShelfSN("");//?
//			boardTO.setSlot(board.getSlot());
			boardTO.setTerminalID(board.getTerminalId());
//			boardTO.setXpicBoard(board.getXpicBoardInstance() != null ? board.getXpicBoardInstance().getName() : null);
//			boardTO.setZone(board.getNode() != null && board.getNode().getSiteId() != null ? board.getNode().getSiteName() : null);
			
			return boardTO;
			
		}
		else
			throw new NepFault(NepFault.BOARD_NOT_FOUND, "Board not found !");
	}
	


	@Override
	public LinkDetailsTO getLinkDetails(String elementType, String elementId, String neType, SessionDetails session)
			throws NepFault {
		LinkDetailsTO transmissionLinkTO = null;
		try {
			Version version = resolveVersion(session);
			String versionId = null;
			versionId = version.getIdVersion();
//			setAuthentication(versionId);
			checkTrLinkRequierdFields(elementType, elementId, neType);
			checkElementType(elementType);
			InvTransmissionLink transmissionLink = UcmdbServiceProvider.getInstance().getInvTransmissionLinkService()
					.findByObjectIdAndVersionId(elementId,versionId);
			transmissionLinkTO = convertToLinkDetailsTO(transmissionLink, versionId);
		} catch (NepFault e) {
			log.error(e.getMessage());
			throw new NepFault(e.getErrorCode(), e.getMessage());
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}
		return transmissionLinkTO;
	}

	private void checkElementType(String elementType) throws NepFault {
		if (!elementType.equalsIgnoreCase("TRANSMISSIONLINK")) {
			throw new NepFault(NepFault.INVALID_ELEMENT_TYPE,
					"Invalid elementType, ElementType should be TRANSMISSIONLINK");
		}
	}

	public LinkDetailsTO convertToLinkDetailsTO(InvTransmissionLink transmissionLink, String versionId) {
		if (transmissionLink == null) {
			return null;
		}

		LinkDetailsTO linkDetailsTO = new LinkDetailsTO();

		linkDetailsTO.setNe1Id(transmissionLink.getNode1Id());
		linkDetailsTO.setNe2Id(transmissionLink.getNode2Id());

		linkDetailsTO.setNe1portType(transmissionLink.getBoard1Type());
		linkDetailsTO.setNe2portType(transmissionLink.getBoard2Type());

		linkDetailsTO.setNe1model(transmissionLink.getNode1Model());
		linkDetailsTO.setNe2model(transmissionLink.getNode2Model());

		linkDetailsTO.setLinkType(transmissionLink.getTypeName());

		linkDetailsTO.setBandwidth(transmissionLink.getCapacity());

		String protectionStatus = "UNPROTECTED";
		if (transmissionLink.getIsProtection() != null && transmissionLink.getIsProtection()) {
			protectionStatus = "PROTECTED";
		}
		linkDetailsTO.setProtectionStatus(protectionStatus);

		return linkDetailsTO;
	}

	private void checkTrLinkRequierdFields(String elementType, String elementId, String neType) throws NepFault {
		if (elementType == null || elementType.isEmpty()) {
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Element Type is required !");
		}
		if (elementId == null || elementId.isEmpty()) {
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Element Id is required !");
		}
		if (neType == null || neType.isEmpty()) {
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "NE Type is required !");
		}
	}

	@Override
	public NepResponse logCrTask(LogCrTaskParams logCrTaskParams, SessionDetails session) throws NepFault {
//		try {
//			Version version = resolveVersion(session);
//			String versionId = version.getIdVersion();
//			setAuthentication(versionId);
//
//			validatelogCrTasks(logCrTaskParams);
//			_validateDateParameters(logCrTaskParams.getImplementationStartDate(),
//					logCrTaskParams.getImplementationEndDate());
//			_validateLoggedCr(logCrTaskParams.getCrId(), logCrTaskParams.getTaskId());
//
//			List<NeCrLog> neCrLogs = _validateCIs(logCrTaskParams.getCiIds(), versionId, null);
//			_validateCrOverlapping(logCrTaskParams.getCiIds(), logCrTaskParams.getImplementationStartDate(),
//					logCrTaskParams.getImplementationEndDate());
//
//			CrLog crLog = new CrLog(null, null, null, null, null, logCrTaskParams.getCrId(),
//					logCrTaskParams.getTaskId(), logCrTaskParams.getTaskDescription(),
//					logCrTaskParams.getImplementationStartDate(), logCrTaskParams.getImplementationEndDate(),
//					logCrTaskParams.getStatus(), CrLogLifeCycleStatus.logged, null, logCrTaskParams.getRequestor(),
//					null);
//			NepServices.getInstance().getApiServiceProvider().saveLogCr(crLog, neCrLogs);
//
//		} catch (NepFault e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()), e.getMessage());
//		} catch (NptException e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION), e.getMessage());
//		}
//
//		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
		return null;
	}

	private List<NeCrLog> _validateCIs(List<String> ciIds, String versionId, Boolean backUpRequired) throws NepFault {
		try {
			return UcmdbServiceProvider.getInstance().getNeCrService().validateCIs(ciIds, versionId, backUpRequired);
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.CI_NOT_MATCHING, e.getMessage());
		}
	}

	private void _validateCrOverlapping(List<String> ciIds, Date startDate, Date endDate) throws NepFault {
		try {
			UcmdbServiceProvider.getInstance().getNeCrService().validateCrOverlapping(ciIds, startDate, endDate);
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.OVERLAPPING_BETWEEN_CRs, e.getMessage());
		}
	}

	private void _validateLoggedCr(String crId, String taskId) throws NepFault {
		CrLog crLog = UcmdbServiceProvider.getInstance().getNeCrService().getcrlogifexists(crId, taskId);
		Boolean crExists = crLog != null;
		if (crExists)
			throw new NepFault(NepFault.CR_TASK_ALREADY_REGISTERED, "CR ID &  Task ID already registered");

	}

//	private void _validateDateParameters(Date implementationStartDate, Date implementationEndDate) throws NepFault {
//		if (implementationEndDate.before(implementationStartDate))
//			throw new NepFault(NepFault.END_DATE_LESS_THAN_START_DATE, "End time is less than Start time");
//		Date nowDatePlusTwoHours = new Date(System.currentTimeMillis() + logCrApiDiffTime * 60000);
//		if (nowDatePlusTwoHours.after(implementationStartDate))
//			throw new NepFault(NepFault.CURRENT_DATE_NOT_LESS_THAN_START_DATE,
//					"Current date is not less than start time by minimum " + logCrApiDiffTime + " minutes");
//
//	}
//
//	private void validatelogCrTasks(LogCrTaskParams logCrTasksParams) throws NepFault {
//		if (logCrTasksParams == null)
//			throw new NepFault(NepFault.CR_MISSING_PARAM, " Log Cr Tasks Params must be filled");
//		if (logCrTasksParams.getCrId() == null || NptUtils.trimAll(logCrTasksParams.getCrId()).isEmpty())
//			throw new NepFault(NepFault.CR_MISSING_PARAM, " Cr Id must be filled");
//		if (logCrTasksParams.getTaskId() == null || NptUtils.trimAll(logCrTasksParams.getTaskId()).isEmpty())
//			throw new NepFault(NepFault.CR_MISSING_PARAM, " tasK Id must be filled");
//		if (logCrTasksParams.getCiIds() == null || logCrTasksParams.getCiIds().isEmpty())
//			throw new NepFault(NepFault.CR_MISSING_PARAM, " CI Ids must be filled");
//		if (logCrTasksParams.getImplementationEndDate() == null)
//			throw new NepFault(NepFault.CR_MISSING_PARAM, " Implementation End Date must be filled");
//		if (logCrTasksParams.getImplementationStartDate() == null)
//			throw new NepFault(NepFault.CR_MISSING_PARAM, " Implementation Start Date must be filled");
//	}
//
//	/***************************************************************************/

	@Override
	public NepResponse updateCrStatus(UpdateCrStatusParams updateCrStatusParams, SessionDetails session)
			throws NepFault {
		try {
			Version version = resolveVersion(session);
			String versionId = version.getIdVersion();
//			setAuthentication(versionId);
			validateUpdateCrStatusParams(updateCrStatusParams);

			Boolean backUpRequired = _validateBackupRequired(updateCrStatusParams);
			CrLog crLog = _validateUpdatedCr(updateCrStatusParams.getCrId(), updateCrStatusParams.getTaskId());

			UcmdbServiceProvider.getInstance().getNeCrService().updateCrStatus(crLog, updateCrStatusParams.getStatus(), backUpRequired);

		} catch (NepFault e) {
			log.error(e.getMessage());
			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()), e.getMessage());
		} catch (UcmdbException e) {
			log.error(e.getMessage());
			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION), e.getMessage());
		} catch (Exception e) {
			log.error(e.getMessage());
			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION), e.getMessage());
		}

		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
	}

	private CrLog _validateUpdatedCr(String crId, String taskId) throws NepFault {
		CrLog crLog = UcmdbServiceProvider.getInstance().getNeCrService().getcrlogifexists(crId);
		Boolean crExists = crLog != null;
		if (!crExists)
			throw new NepFault(NepFault.CR_TASK_NOT_REGISTERED, "CR ID and  Task ID not registered");
		// CrLogUtils should be imported

//		else if (CrLogUtils.CLOSED.equalsIgnoreCase(crLog.getStatus()))
//			throw new NepFault(NepFault.CR_STATUS_ALREADY_CLOSED, "CR Status already closed");

		return crLog;

	}

	private Boolean _validateBackupRequired(UpdateCrStatusParams updateCrStatusParams) throws NepFault {

		Boolean backUpRequired = false;
		if (updateCrStatusParams.getBackUpRequired() != null && !updateCrStatusParams.getBackUpRequired().isEmpty()) {
			if ("yes".equalsIgnoreCase(updateCrStatusParams.getBackUpRequired()))
				backUpRequired = true;
			else if ("no".equalsIgnoreCase(updateCrStatusParams.getBackUpRequired()))
				backUpRequired = false;
			else
				throw new NepFault(NepFault.CR_BACKUPREQUIRED_FALSE_VALUE,
						"CR backupRequired  is different than Yes or No or Empty ");
		}
		return backUpRequired;
	}

	private void validateUpdateCrStatusParams(UpdateCrStatusParams updateCrStatusParams) throws NepFault {
		if (updateCrStatusParams == null)
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Update Cr Tasks Params must be filled");

		if (updateCrStatusParams.getCrId() == null || NptUtils.trimAll(updateCrStatusParams.getCrId()).isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Cr Id must be filled");

		if (updateCrStatusParams.getTaskId() == null || NptUtils.trimAll(updateCrStatusParams.getTaskId()).isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " task Id must be filled");

		if (updateCrStatusParams.getStatus() == null || updateCrStatusParams.getStatus().isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Status must be filled");

	}

	@Override
	public NepResponse updateTicketsStatus(List<UpdateTicketsStatusParam> updateTicketsStatusParam,
			SessionDetails session) throws NepFault {
//		try {
//			Version version = resolveVersion(session);
//			String versionId = version.getIdVersion();
////			setAuthentication(versionId);
//			validateupdateTicketsStatusParam(updateTicketsStatusParam);
//			Set<String> incidentIds = updateTicketsStatusParam.stream().filter(e -> e.getIncidentId() != null)
//					.map(e -> e.getIncidentId()).collect(Collectors.toSet());
//			//Map<String, NepKqiTroubleTicket> nepKqiTroubleTickets = UcmdbServiceProvider.getInstance().getInvNepKqiTroubleTicketService().findAllById(incidentIds);
//
//			Date now = new Date();
//			NepKqiTroubleTicket nepKqiTroubleTicket = null;
//			for (UpdateTicketsStatusParam updateTicketsStatus : updateTicketsStatusParam) {
//				nepKqiTroubleTicket = nepKqiTroubleTickets.get(updateTicketsStatus.getIncidentId());
//				if (nepKqiTroubleTicket == null) {
//					throw new NepFault(NepFault.INVALID_TICKET_INCIDENT_ID,
//							"Invalid Incident Id " + updateTicketsStatus.getIncidentId());
//				}
//				if (nepKqiTroubleTicket.getUttStatus() != null && (NepKqiTroubleTicket.closedTicketUttStatus
//						.equalsIgnoreCase(nepKqiTroubleTicket.getUttStatus())
//						|| NepKqiTroubleTicket.resolvedTicketUttStatus
//								.equalsIgnoreCase(nepKqiTroubleTicket.getUttStatus()))) {
//					throw new NepFault(NepFault.CANNOT_UPDATE_CLOSED_TICKET_STATUS,
//							"Closed Ticket " + updateTicketsStatus.getIncidentId() + " Cannot be Updated ");
//				}
//				nepKqiTroubleTicket.setUttStatus(updateTicketsStatus.getStatus());
//				nepKqiTroubleTicket.setLastUttUpdateDate(now);
//			}
//			NepServices.getInstance().getApiServiceProvider()
//					.updateNepKqiTroubleTicket(new ArrayList<>(nepKqiTroubleTickets.values()));
//		} catch (NepFault e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()), e.getMessage());
//		} catch (NptException e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION), e.getMessage());
//		}
//
//		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
		return null;
	}

	private void validateupdateTicketsStatusParam(List<UpdateTicketsStatusParam> updateTicketsStatusParam)
			throws NepFault {
		if (updateTicketsStatusParam == null || updateTicketsStatusParam.isEmpty())
			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " updateTicketsStatusParam must be filled");

		for (UpdateTicketsStatusParam ticketsStatus : updateTicketsStatusParam) {

			if (ticketsStatus.getIncidentId() == null || NptUtils.trimAll(ticketsStatus.getIncidentId()).isEmpty())
				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Incident Id must be filled");

			if (ticketsStatus.getIncidentId() == null || NptUtils.trimAll(ticketsStatus.getStatus()).isEmpty())
				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Status must be filled");
		}

	}

	@Override
	public SiteTO getNEParentSite(String neId, String neType, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkParamsNeParentSite(neId, neType);
		PossibleNodeType type = resolveType(neType);
		String siteId = resolveSiteByNode(neId, type, versionId);
		Site site = UcmdbServiceProvider.getInstance().getSiteService().findByIdAndVersionId(siteId, versionId);
		return convertNptObjectToSiteTO(site);
	}

	@Override
	@ToBeImplemented(by = "abada", comment = "getNEByName to check")
	public Collection<NETO> getNEByName(String neName, String domain, String vendor, String model,
			SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();

//		setAuthentication(versionId);
		checkParamsNeByName(neName);
		List<PossibleNodeType> nodeTypes = resolveDomain(domain);
		Collection<NptObject<?>> nodes = UcmdbServiceProvider.getInstance().getVersionService()
				.getTelecomNodesByName(versionId, neName, vendor, model, nodeTypes);

		return convertNodesToNeList(nodes);
	}

	@Override
	@ToBeImplemented(by = "albanna", comment = "getTelecomNodesById to check")
	public Collection<NETO> getNETypeByID(String neId, String vendor, String domain, SessionDetails session)
			throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();

//		setAuthentication(versionId);
		checkParamsNeByID(neId);

		List<PossibleNodeType> nodeTypes = resolveDomain(domain);
		Collection<NptObject<?>> nodes = UcmdbServiceProvider.getInstance().getVersionService()
				.getTelecomNodesById(versionId, neId, vendor, nodeTypes);
		return convertNodesToNeList(nodes);

	}

	@Override
	public SiteComponentTO getNEGlobalDetails(String neId, String neType, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();

//		setAuthentication(versionId);
		checkParamsNeParentSite(neId, neType);
		PossibleNodeType type = resolveType(neType);
		InvNode node = UcmdbServiceProvider.getInstance().getVersionService().findByNodeIdAndNodeTypeAndVersionId(neId,
				PossibleNodeType.valueOf(neType), versionId);
		return convertNodeToSiteCompTO(node);
	}

	@Override
	public List<NEHWInventory> getNEHWInventory(String neId, String neType, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();

//		setAuthentication(versionId);
		checkParamsNeParentSite(neId, neType);
		PossibleNodeType type = resolveType(neType);
		InvNode node = UcmdbServiceProvider.getInstance().getVersionService().findByNodeIdAndNodeTypeAndVersionId(neId,
				PossibleNodeType.valueOf(neType), versionId);

		return convertToNeInventoryList(node, versionId);
	}

	@Override
	public List<NepMetaInfo> getNEMetaInfo(String neId, String neType, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();

//		setAuthentication(versionId);
		checkParamsNeParentSite(neId, neType);
		PossibleNodeType type = resolveType(neType);
		Collection<ElementAdditionalInfo> additionalInfos;
		try {
			additionalInfos = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
					.getElementAdditionalInfo(versionId, neId);
		} catch (Exception e) {
			throw new NepFault(NepFault.NE_NOT_FOUND, "NE not found !");
		}

		return convertToNeMetaInfos(additionalInfos, neId);
	}

	@Override
	@ToBeImplemented(by = "albanna")
	public void updateNEStatus(String neId, String neType, String status, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkParamsNeStatus(neId, neType, status);
		String neStatus = resolveNetStatusForNEStatus(status);
		PossibleNodeType type = resolveType(neType);
		InvNode node = UcmdbServiceProvider.getInstance().getVersionService().findByNodeIdAndNodeTypeAndVersionId(neId,
				PossibleNodeType.valueOf(neType), versionId);

		if (node == null)
			throw new NepFault(NepFault.NE_NOT_FOUND, "NE not found !");
		try {
//			updateNeStatus(versionId, node, type, neStatus); // to be implemented
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "NEP Internal Exception...");
		}

	}

	@Override
	@ToBeImplemented
	public void updateNEMetaInfo(String neId, String neType, List<NepMetaInfo> infos, SessionDetails session)
			throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkParamsNeParentSite(neId, neType);
		PossibleNodeType type = resolveType(neType);
		ElementType elementType = convertFromPossibleNodeToElementType(type);
		InvNode node = UcmdbServiceProvider.getInstance().getVersionService().findByNodeIdAndNodeTypeAndVersionId(neId,
				PossibleNodeType.valueOf(neType), versionId);
		if (node == null)
			throw new NepFault(NepFault.NE_NOT_FOUND, "NE not found !");

		List<ElementAdditionalInfo> addInfos = convertNepMetaInfoToAddInfos(versionId, infos, node, elementType);

		try {
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
					.addOrUpdateElementAdditionalInfos(addInfos, elementType.name(), node.getId(), versionId);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "NEP Internal Exception...");
		}

	}

	@Override
	public NETO getNEByUniqueID(String uniqueIdType, String uniqueId, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();

//		setAuthentication(versionId);
		checkParamsNeByUniqueID(uniqueId, uniqueIdType);
		HistoryReference hr = UcmdbServiceProvider.getInstance().getPhysicalConfigurationService()
				.getTelecomNodeByUniqueId(uniqueIdType, uniqueId, versionId);

		return convertHistoryReferenceToNe(hr);
	}

	private NETO convertHistoryReferenceToNe(HistoryReference hr) throws NepFault {

		NETO neTo = null;
		if (hr != null) {
			neTo = new NETO();
			String elementId = "";
			String fullId = hr.getElementid();
			if (fullId != null && !fullId.isEmpty())
				elementId = fullId.split("_", 2)[1];
			neTo.setNeId(elementId);
			neTo.setNeType(hr.getElementtype());
		} else
			throw new NepFault(NepFault.NE_NOT_FOUND, "NE not found !");
		return neTo;
	}

	private List<ElementAdditionalInfo> convertNepMetaInfoToAddInfos(String versionId, List<NepMetaInfo> nepMetaInfos,
			InvNode node, ElementType type) {

		List<ElementAdditionalInfo> addInfos = new ArrayList<ElementAdditionalInfo>();
		for (NepMetaInfo info : nepMetaInfos) {
			ElementAdditionalInfo addInfo = new ElementAdditionalInfo();

//			addInfo.setElementId(node.getID_NPT());
			addInfo.setElementType(type);
			addInfo.setAttribute(info.getAttribute());
			addInfo.setValue(info.getValue());
			addInfo.setCategory(info.getCategory());
			addInfo.setNote(info.getNote());
			addInfo.setVersionId(versionId);
			addInfos.add(addInfo);

		}

		return addInfos;
	}

	private ElementType convertFromPossibleNodeToElementType(PossibleNodeType type) {

		ElementType elementType = null;

		switch (type) {
		case COREELEMENT:
			elementType = ElementType.CoreElement;
			break;
		case IPCLK:
			elementType = ElementType.Ipclk;
			break;
		case MSC:
			elementType = ElementType.MSC;
			break;
		case SGW:
			elementType = ElementType.SGW;
			break;
		case SGSN:
			elementType = ElementType.SGSN;
			break;
		case GGSN:
			elementType = ElementType.GGSN;
			break;
		case MFS:
			elementType = ElementType.MFS;
			break;
		case TRAU:
			elementType = ElementType.Trau;
			break;
		case MSS:
			elementType = ElementType.MSS;
			break;
		case MGW:
			elementType = ElementType.MGW;
			break;
		case MME:
			elementType = ElementType.MME;
			break;
		case HLR:
			elementType = ElementType.HLR;
			break;
		case CGP:
			elementType = ElementType.Cgp;
			break;
		case HSS:
			elementType = ElementType.HSS;
			break;
		case PGW:
			elementType = ElementType.PGW;
			break;
		case Optical_Splitter:
			elementType = ElementType.Optical_Splitter;
			break;
		case MDU:
			elementType = ElementType.MDU;
			break;
		case ONT:
			elementType = ElementType.ONT;
			break;
		case MultiTechnologyAccess:
			elementType = ElementType.MultiTechnologyAccess;
			break;
		case XDSL_SPLITTER:
			elementType = ElementType.XDSL_SPLITTER;
			break;
		case XDSL_BOX:
			elementType = ElementType.XDSL_BOX;
			break;
		case MiscTraffic:
			elementType = ElementType.MiscTraffic;
			break;
		case Cloud:
			elementType = ElementType.Cloud;
			break;
		case Router:
			elementType = ElementType.Router;
			break;
		case EthernetSwitch:
			elementType = ElementType.EthernetSwitch;
			break;
		case SpliceModule:
			elementType = ElementType.SpliceModule;
			break;
		case BTS:
			elementType = ElementType.BTS;
			break;
		case BSC:
			elementType = ElementType.BSC;
			break;
		case NodeB:
			elementType = ElementType.NodeB;
			break;
		case eNodeB:
			elementType = ElementType.eNodeB;
			break;
		case RNC:
			elementType = ElementType.RNC;
			break;
		case RanBs:
			elementType = ElementType.SRanBS;
			break;
		case SRanController:
			elementType = ElementType.SRAN_Controllor;
			break;
		case DXX:
			elementType = ElementType.Dxx;
			break;
		case ATMSwitch:
			elementType = ElementType.AtmSwitch;
			break;
		case ADM:
			elementType = ElementType.ADM;
			break;
		case SmartExtension:
			elementType = ElementType.SmartExtension;
			break;
		case IDU:
			elementType = ElementType.IDU;
			break;
		case WDM:
			elementType = ElementType.WDM;
			break;
		case DDF:
			elementType = ElementType.GsmDfd;
			break;
		case TRX:
			elementType = ElementType.TRX;
			break;
		case CELL:
			elementType = ElementType.CELL;
			break;
		case AntennaSupport:
			elementType = ElementType.AntennaSupport;
			break;
		case RadioAntenna:
			elementType = ElementType.RadioAntenna;
			break;
		case Repeater:
			elementType = ElementType.Repeater;
			break;
		case Combiner:
			elementType = ElementType.Combiner;
			break;
		case TMA:
			elementType = ElementType.TMA;
			break;
		case TMB:
			elementType = ElementType.TMB;
			break;
		case Feeder:
			elementType = ElementType.Feeder;
			break;
		case Jumper:
			elementType = ElementType.Jumper;
			break;
		case AntennaArm:
			elementType = ElementType.AntennaArm;
			break;
		case AntennaSideArm:
			elementType = ElementType.AntennaSideArm;
			break;
		case ThreeGCell:
			elementType = ElementType.UMTSCell;
			break;
		case MWANTENNA:
			elementType = ElementType.MWAntenna;
			break;
		case FIBER_DISTRIBUTION_FRAME:
			elementType = ElementType.FiberDistributionFrame;
			break;
		case COPPER_DISTRIBUTION_FRAME:
			elementType = ElementType.CopperDistributionFrame;
			break;
		default:
			break;
		}

		return elementType;
	}

	private String resolveNetStatusForNEStatus(String status) throws NepFault {

		String netStatus = null;

		if (status != null && !status.isEmpty()) {
			Collection<NepStatusAttribute> nepStatusAttributes = UcmdbServiceProvider.getInstance()
					.getNepStatusAttributeService().findByElementType(PointElementType.Site);
			NetStatus netStatusData = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
			for (NepStatusAttribute attribute : nepStatusAttributes) {
				if (attribute.getNepStatus() != null && attribute.getNepStatus().equals(netStatusData.getId())) {
					netStatus = attribute.getNepStatus();
					break;
				}
			}

			if (netStatus == null)
				throw new NepFault(NepFault.NET_STATUS_NOT_FOUND, "Net Status not found");
		}

		return netStatus;
	}

//	private void updateNeStatus(String versionId, TelecomNodeBean<?> node, PossibleNodeType type, NetStatus status)
//			throws NptException, NepFault {
//
//		NptAddService nptAddNetworkService = nepServices.getAddToNetworkService();
//		Followed followedNode = null;
//
//		if (node instanceof Followed)
//			followedNode = (Followed) node;
//		else if (node.getNptView() instanceof Followed)
//			followedNode = (Followed) node.getNptView();
//
//		if (followedNode != null)
//			nptAddNetworkService.saveStatus(versionId, followedNode, status, new Date());
//		else
//			throw new NepFault(NepFault.NE_NOT_FOUND, "Not followed object");
//	}

	private List<NepMetaInfo> convertToNeMetaInfos(Collection<ElementAdditionalInfo> additionalInfos, String neId)
			throws NepFault {

		List<NepMetaInfo> nepMetaInfos = new ArrayList<NepMetaInfo>();
		if (additionalInfos != null && !additionalInfos.isEmpty())
			for (ElementAdditionalInfo elemAddInfo : additionalInfos) {
				NepMetaInfo info = new NepMetaInfo();
				info.setObjectId(neId);
				info.setObjectType(elemAddInfo.getElementType() != null ? elemAddInfo.getElementType().name() : null);
				info.setAttribute(elemAddInfo.getAttribute());
				info.setValue(elemAddInfo.getValue());
				info.setCategory(elemAddInfo.getCategory());
				info.setNote(elemAddInfo.getNote());
				nepMetaInfos.add(info);
			}

		else
			throw new NepFault(NepFault.ADDITIONAL_INFOS_EMPTY, "Additional infos are empty!");

		return nepMetaInfos;
	}

	@SuppressWarnings("unused")
	private List<NEHWInventory> convertToNeInventoryList(InvNode telNode, String versionId) throws NepFault {

		VersionService versionService = UcmdbServiceProvider.getInstance().getVersionService();
		if (telNode != null) {
//			LoadTelPhyInfo.fillTelPhInfo(telNode, versionId, versionService); // to be write the corrected method

			List<NEHWInventory> neInventoryList = new ArrayList<NEHWInventory>();

			String objectName = telNode.getName();
			String objectId = telNode.getObjectId();
			String parentSiteObjectId = telNode.getParentNode().getSiteObjectId() != null
					? telNode.getParentNode().getSiteObjectId()
					: null;
			String zoneOfParentSite = telNode.getSiteName() != null
					? telNode.getParentNode().getInvSite().getZone().getName() == null ? null
							: telNode.getParentNode().getInvSite().getZone().getName()
					: null;
			String model = telNode.getTypeCategory() != null ? telNode.getTypeCategory() : null;
			String hubSiteId = telNode.getInvSite() != null ? telNode.getInvSite().getParentHubSiteID() : null;
			Site hubSite = null;

			if (hubSiteId != null)
				hubSite = versionService.getSite(versionId, hubSiteId);

			boolean isHubSite = hubSite == null ? false : hubSite.isHubSite();

			Map<String, NodeSlot> slots = new HashMap<String, NodeSlot>();
			TelecomNodePhyInfo nodePhyInfo = null; // to be implemented
			if (nodePhyInfo != null) {
				for (NodeSlot s : nodePhyInfo.getNodeSlots().values()) {
					if (s.getSlotIndex() != null)
						slots.put(s.getSlotIndex() + "-" + s.getShelfTypeSlot() + "-" + s.getCabinetIndex(), s);
				}

				for (BoardBean board : nodePhyInfo.getBoards()) {
					String key = board.getSlot() + "-" + board.getShelf() + "-" + board.getCabinet();
					NodeSlot slot = slots.get(key);
					NodeShelfCommon shelf =UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(slot.getShelf());
					NodeCabinet nodeCabinet =UcmdbServiceProvider.getInstance().getNodeCabinetService().loadById(shelf.getCabinet());
					String terminalId = board.getTerminalId();
					String farEndId = board.getFarEndId();
					String boardCaption = board.getCaption() == null ? null
							: board.getCaption().toString().replace(",", " ");
					// String protectionBoard = board.getProtectionBoard() == null ? null :
					// board.getProtectionBoard().getKey();
					String mergedBoard = board.getMergedBoard() == null ? null : board.getMergedBoard().getKey();
					String xpicBoard = board.getXpicBoardInstance() == null ? null
							: board.getXpicBoardInstance().getKey();

					NEHWInventory neInventory = new NEHWInventory();
					neInventory.setObjectId(objectId);
					neInventory.setNodeType(telNode.getNodeType() != null ? telNode.getNodeType().name() : null);
					neInventory.setObjectName(objectName);
					neInventory.setModel(model);
					neInventory.setParentSite(parentSiteObjectId);
					neInventory.setZone(zoneOfParentSite);
					neInventory.setHubSite(isHubSite);
					neInventory.setCabinet(nodeCabinet != null ? nodeCabinet.getCabinetIndex() : 0);
					neInventory.setCabinetType(
							nodeCabinet != null && nodeCabinet.getCabinetType() != null ? nodeCabinet.getCabinetType()
									: null);
					neInventory.setCabinetManufacturer(nodeCabinet != null ? nodeCabinet.getManufacturerName() : null);
					neInventory.setCabinetManufacturingDate(
							nodeCabinet != null && nodeCabinet.getManufacturingDate() != null
									? nodeCabinet.getManufacturingDate().toString()
									: null);
					neInventory.setCabinetPartNumber(nodeCabinet != null ? nodeCabinet.getPartNumber() : null);
					neInventory.setCabinetSN(nodeCabinet != null ? nodeCabinet.getSerialNumber() : null);
					neInventory.setCabinetDescription(nodeCabinet != null ? nodeCabinet.getDescription() : null);
					neInventory.setCabinetIssueNumber(nodeCabinet != null && nodeCabinet.getIssueNumber() != null
							? nodeCabinet.getIssueNumber() + ""
							: null);
					neInventory.setShelf(shelf != null ? shelf.getShelfIndex() : 0);
					neInventory.setShelfType(
							shelf != null && shelf.getShelfType() != null ?UcmdbServiceProvider.getInstance().getShelfTypeService().loadById(shelf.getShelfType()).getCaption() : null);
					neInventory.setRuIndex(shelf != null ? shelf.getShelfIndex() : 0);
					neInventory.setShelfManufacturer(shelf != null ? shelf.getManufacturerName() : null);
					neInventory.setBoardManufacturingDate(shelf != null && shelf.getManufacturingDate() != null
							? shelf.getManufacturingDate().toString()
							: null);
					neInventory.setShelfSN(shelf != null ? shelf.getSerialNumber() : null);
					neInventory.setShelfdescription(shelf != null ? shelf.getDescription() : null);
					neInventory.setShelfIssueNumber(
							shelf != null && shelf.getIssueNumber() != null ? shelf.getIssueNumber() + "" : null);
					neInventory.setSlot(slot != null ? slot.getSlotIndex() : 0);
					neInventory.setSlot(board != null ? board.getIndexOnSlot() : 0);
					neInventory.setBoardType(board != null ? board.getBoardType() : null);
					neInventory.setMergedBoard(mergedBoard);
					neInventory.setTerminalId(terminalId);
					neInventory.setFarEndId(farEndId);
					neInventory.setCaption(boardCaption);
					neInventory.setBoardModel(board != null ? board.getModel() : null);
					neInventory.setBoardManufacturer(board != null ? board.getManufacturerName() : null);
					neInventory.setBoardManufacturingDate(board != null && board.getManufacturingDate() != null
							? board.getManufacturingDate().toString()
							: null);
					neInventory.setBoardPartNumber(
							board != null && board.getPartNumber() != null ? board.getPartNumber() : null);
					neInventory.setBoardSerialNumber(
							board != null && board.getBoardSerialNumber() != null ? board.getBoardSerialNumber()
									: null);
					neInventory.setBoardDescription(board != null ? board.getDescription() : null);
					neInventory.setXPICBoard(xpicBoard);
					neInventory.setNEPStatus(
							board != null && board.getNetStatus() != null ?UcmdbServiceProvider.getInstance().getNetStatusService().loadById(board.getNetStatus()).getName() : null);
					neInventoryList.add(neInventory);

				}
			}

			if (neInventoryList == null || neInventoryList.size() == 0) {
				NEHWInventory neInventory = new NEHWInventory();
				neInventory.setObjectId(objectId);
				neInventory.setNodeType(telNode.getNodeType() != null ? telNode.getNodeType().name() : null);
				neInventory.setObjectName(objectName);
				neInventory.setModel(model);
				neInventory.setParentSite(parentSiteObjectId);
				neInventory.setZone(zoneOfParentSite);
				neInventory.setHubSite(isHubSite);
				neInventoryList.add(neInventory);
			}
			return neInventoryList;
		} else {
			throw new NepFault(NepFault.NE_NOT_FOUND, "NE not found !");
		}
	}

	private String resolveSiteByNode(String neId, PossibleNodeType type, String versionId) throws NepFault {

//		VersionService versionService = nepServices.getVersionService();
		String site = null;

		switch (type) {
		case COREELEMENT:
			CoreElement coreElementBean = UcmdbServiceProvider.getInstance().getCoreElementService()
					.findByObjectIdAndVersionId(neId, versionId);
			site = coreElementBean != null ? coreElementBean.getSite() : null;
			break;
		case IPCLK:
			Ipclk ipclk = UcmdbServiceProvider.getInstance().getIpclkService().findByObjectIdAndVersionId(neId,
					versionId);
			site = ipclk != null ? ipclk.getSite() : null;
			break;
		case MSC:
			Msc mscBean = UcmdbServiceProvider.getInstance().getMscService().findByObjectIdAndVersionId(neId,
					versionId);
			site = mscBean != null ? mscBean.getSite() : null;
			break;
		case SGW:
			SGW sgwBean = UcmdbServiceProvider.getInstance().getSgwService().findByObjectIdAndVersionId(neId,
					versionId);
			site = sgwBean != null ? sgwBean.getSite() : null;
			break;
		case SGSN:
			Sgsn sgsn = UcmdbServiceProvider.getInstance().getSgsnService().findByObjectIdAndVersionId(neId, versionId);
			site = sgsn != null ? sgsn.getSite() : null;
			break;
		case GGSN:
			Ggsn ggsnBean = UcmdbServiceProvider.getInstance().getGgsnService().findByObjectIdAndVersionId(neId,
					versionId);
			site = ggsnBean != null ? ggsnBean.getSite() : null;
			break;
		case MFS:
			Mfs mfsBean = UcmdbServiceProvider.getInstance().getMfsService().findByObjectIdAndVersionId(neId,
					versionId);
			site = mfsBean != null ? mfsBean.getSite() : null;
			break;
		case TRAU:
			Trau trauBean = UcmdbServiceProvider.getInstance().getTrauService().findByObjectIdAndVersionId(neId,
					versionId);
			site = trauBean != null ? trauBean.getSite() : null;
			break;
		case MSS:
			Mss mssBean = UcmdbServiceProvider.getInstance().getMssService().findByObjectIdAndVersionId(neId,
					versionId);
			site = mssBean != null ? mssBean.getSite() : null;
			break;
		case MGW:
			Mgw mgwBean = UcmdbServiceProvider.getInstance().getMgwService().findByObjectIdAndVersionId(neId,
					versionId);
			site = mgwBean != null ? mgwBean.getSite() : null;
			break;
		case MME:
			MME mmeBean = UcmdbServiceProvider.getInstance().getMmeService().findByObjectIdAndVersionId(neId,
					versionId);
			site = mmeBean != null ? mmeBean.getSite() : null;
			break;
		case HLR:
			Hlr hlrBean = UcmdbServiceProvider.getInstance().getHlrService().findByObjectIdAndVersionId(neId,
					versionId);
			site = hlrBean != null ? hlrBean.getSite() : null;
			break;
		case CGP:
			Cgp cgpBean = UcmdbServiceProvider.getInstance().getCgpService().findByObjectIdAndVersionId(neId,
					versionId);
			site = cgpBean != null ? cgpBean.getSite() : null;
			break;
		case HSS:
			Hss hssBean = UcmdbServiceProvider.getInstance().getHssService().findByObjectIdAndVersionId(neId,
					versionId);
			site = hssBean != null ? hssBean.getSite() : null;
			break;
		case PGW:
			Pgw pgwBean = UcmdbServiceProvider.getInstance().getPgwService().findByObjectIdAndVersionId(neId,
					versionId);
			site = pgwBean != null ? pgwBean.getSite() : null;
			break;
		case Optical_Splitter:
			OpticalSplitter opticalSplitter = UcmdbServiceProvider.getInstance().getOpticalSplitterService()
					.findByObjectIdAndVersionId(neId, versionId);
			site = opticalSplitter != null ? opticalSplitter.getSite() : null;
			break;
		case MDU:
			MDU mdu = UcmdbServiceProvider.getInstance().getMduService().findByObjectIdAndVersionId(neId, versionId);
			site = mdu != null ? mdu.getSite() : null;
			break;
		case ONT:
			ONT ontBean = UcmdbServiceProvider.getInstance().getOntService().findByObjectIdAndVersionId(neId,
					versionId);
			site = ontBean != null ? ontBean.getSite() : null;
			break;
		case MultiTechnologyAccess:
			MultiTechnologyAccess multiTechnologyAccessBean = UcmdbServiceProvider.getInstance()
					.getMultiTechnologyAccessService().findByObjectIdAndVersionId(neId, versionId);
			site = multiTechnologyAccessBean != null ? multiTechnologyAccessBean.getSite() : null;
			break;
		case XDSL_SPLITTER:
			XDSLSplitter xdslSplitter = UcmdbServiceProvider.getInstance().getXdslSplitterService()
					.findByObjectIdAndVersionId(neId, versionId);
			site = xdslSplitter != null ? xdslSplitter.getSite() : null;
			break;
		case XDSL_BOX:
			XDSLBox xdslBox = UcmdbServiceProvider.getInstance().getXdslBoxService().findByObjectIdAndVersionId(neId,
					versionId);
			site = xdslBox != null ? xdslBox.getSite() : null;
			break;
		case MiscTraffic:
			MiscTraffic miscTrafficBean = UcmdbServiceProvider.getInstance().getMiscTrafficService()
					.findByObjectIdAndVersionId(neId, versionId);
			site = miscTrafficBean != null ? miscTrafficBean.getSite() : null;
			break;
		case Cloud:
			Cloud cloud = UcmdbServiceProvider.getInstance().getCloudService().findByObjectIdAndVersionId(neId,
					versionId);
			site = cloud != null ? cloud.getSite() : null;
			break;
		case Router:
			Router routerBean = UcmdbServiceProvider.getInstance().getRouterService().findByObjectIdAndVersionId(neId,
					versionId);
			site = routerBean != null ? routerBean.getSite() : null;
			break;
		case EthernetSwitch:
			EthernetSwitch ethernetSwitchBean = UcmdbServiceProvider.getInstance().getEthernetSwitchService()
					.findByObjectIdAndVersionId(neId, versionId);
			site = ethernetSwitchBean != null ? ethernetSwitchBean.getSite() : null;
			break;
		case SpliceModule:
			SpliceModule spliceModule;
			try {
				spliceModule = UcmdbServiceProvider.getInstance().getSpliceModuleService()
						.findByObjectIdAndVersionId(neId, versionId);
				site = spliceModule != null ? spliceModule.getSite() : null;
			} catch (UcmdbException e) {
				e.printStackTrace();
			}
			break;
		case BTS:
			Bts btsBean = UcmdbServiceProvider.getInstance().getBtsService().findByObjectIdAndVersionId(neId,
					versionId);
			site = btsBean != null ? btsBean.getSite() : null;
			break;
		case BSC:
			Bsc bscBean = UcmdbServiceProvider.getInstance().getBscService().findByObjectIdAndVersionId(neId,
					versionId);
			site = bscBean != null ? bscBean.getSite() : null;
			break;
		case NodeB:
			NodeB nodeBBean = UcmdbServiceProvider.getInstance().getNodeBService().findByObjectIdAndVersionId(neId,
					versionId);
			site = nodeBBean != null ? nodeBBean.getSite() : null;
			break;
		case eNodeB:
			ENodeB eNodeBBean = UcmdbServiceProvider.getInstance().getEnodeBService().findByObjectIdAndVersionId(neId,
					versionId);
			site = eNodeBBean != null ? eNodeBBean.getSite() : null;
			break;
		case RNC:
			Rnc rncBean = UcmdbServiceProvider.getInstance().getRncService().findByObjectIdAndVersionId(neId,
					versionId);
			site = rncBean != null ? rncBean.getSite() : null;
			break;
		case RanBs:
			RanBsNode ranBsBean = UcmdbServiceProvider.getInstance().getRanBsNodeService()
					.findByObjectIdAndVersionId(neId, versionId);
			site = ranBsBean != null ? ranBsBean.getSite() : null;
			break;
		case SRanController:
			SRanController sranControllerBean = UcmdbServiceProvider.getInstance().getsRanControllerService()
					.findByObjectIdAndVersionId(neId, versionId);
			site = sranControllerBean != null ? sranControllerBean.getSite() : null;
			break;
		case DXX:
			Dxx dxxBean = UcmdbServiceProvider.getInstance().getDxxService().findByObjectIdAndVersionId(neId,
					versionId);
			site = dxxBean != null ? dxxBean.getSite() : null;
			break;
		case ATMSwitch:
			AtmSwitch atmSwitchBean = UcmdbServiceProvider.getInstance().getAtmSwitchServcie()
					.findByObjectIdAndVersionId(neId, versionId);
			site = atmSwitchBean != null ? atmSwitchBean.getSite() : null;
			break;
		case ADM:
			Adm admBean = UcmdbServiceProvider.getInstance().getAdmService().findByObjectIdAndVersionId(neId,
					versionId);
			site = admBean != null ? admBean.getSite() : null;
			break;
		case SmartExtension:
			SmartExtension smartExtensionBean = UcmdbServiceProvider.getInstance().getSmartExtensionService()
					.findByObjectIdAndVersionId(neId, versionId);
			site = smartExtensionBean != null ? smartExtensionBean.getSite() : null;
			break;
		case IDU:
			Idu iduBean = UcmdbServiceProvider.getInstance().getIduService().findByObjectIdAndVersionId(neId,
					versionId);
			site = iduBean != null ? iduBean.getSite() : null;
			break;
		case WDM:
			Wdm wdmBean = UcmdbServiceProvider.getInstance().getWdmService().findByObjectIdAndVersionId(neId,
					versionId);
			site = wdmBean != null ? wdmBean.getSite() : null;
			break;
		case DDF:
			GsmDfd gsmDfdBean = UcmdbServiceProvider.getInstance().getGsmDfdService().findByObjectIdAndVersionId(neId,
					versionId);
			site = gsmDfdBean != null ? gsmDfdBean.getSite() : null;
			break;
		case TRX:
			try {
				Trx trxBean = UcmdbServiceProvider.getInstance().getTrxService().findByObjectIdAndVersionId(neId,
						versionId);
//				site = trxBean != null && trxBean.getGsmCell() != null ? trxBean.getGsmCell().getNodeSite() : null;
			} catch (UcmdbException e) {
				e.printStackTrace();
			}
			break;
		case AntennaSupport:
			AntennaSupport antennaSupport = UcmdbServiceProvider.getInstance().getAntennaSupportService()
					.findByObjectIdAndVersionId(neId, versionId);
			site = antennaSupport != null ? antennaSupport.getSite() : null;
			break;
		case RadioAntenna:
			RadioAntenna radioAntennaBean;
			try {
				radioAntennaBean = UcmdbServiceProvider.getInstance().getRadioAntennaService()
						.findByObjectIdAndVersionId(neId, versionId);
				site = radioAntennaBean != null ? radioAntennaBean.getSite() : null;
			} catch (UcmdbException e) {
				e.printStackTrace();
			}
			break;
		case GSM_CELL:
//			try {
//				GsmCell gsmCellBean = UcmdbServiceProvider.getInstance().getGsmCellService()
//						.findByObjectIdAndVersionId(neId, versionId);
////				site = gsmCellBean != null ? gsmCellBean.getNodeSite() : null;
//			} catch (UcmdbException e) {
//				e.printStackTrace();
//			}
			break;
		case ThreeGCell:
			try {
				ThreeGCell threegCellBean = UcmdbServiceProvider.getInstance().getThreeGCellService()
						.findByObjectIdAndVersionId(neId, versionId);
//				site = threegCellBean != null ? threegCellBean.getNodeSite() : null;
			} catch (UcmdbException e) {
				e.printStackTrace();
			}
			break;
		case LTE_CELL:
			LteCell lteCellBean = UcmdbServiceProvider.getInstance().getLteCellService()
					.findByObjectIdAndVersionId(neId, versionId);
//			site = lteCellBean != null ? lteCellBean.getNodeSite() : null;
			break;
		case Repeater:
			Repeater repeaterBean = UcmdbServiceProvider.getInstance().getRepeaterService()
					.findByObjectIdAndVersionId(neId, versionId);
			site = repeaterBean != null ? repeaterBean.getSite() : null;
			break;
		case Combiner:
			Combiner combinerBean;
			try {
				combinerBean = UcmdbServiceProvider.getInstance().getCombinerService().findByObjectIdAndVersionId(neId,
						versionId);
				site = combinerBean != null ? combinerBean.getSite() : null;
			} catch (UcmdbException e) {
				e.printStackTrace();
			}
			break;
		case Splitter:
			Splitter splitterBean;
			try {
				splitterBean = UcmdbServiceProvider.getInstance().getSplitterService().findByObjectIdAndVersionId(neId,
						versionId);
				site = splitterBean != null ? splitterBean.getSite() : null;
			} catch (UcmdbException e) {
				e.printStackTrace();
			}
			break;
		case TMA:
			Tma tmaBean;
			try {
				tmaBean = UcmdbServiceProvider.getInstance().getTmaService().findByObjectIdAndVersionId(neId,
						versionId);
				site = tmaBean != null ? tmaBean.getSite() : null;
			} catch (UcmdbException e) {
				e.printStackTrace();
			}
			break;
		case TMB:
			Tmb tmbBean;
			try {
				tmbBean = UcmdbServiceProvider.getInstance().getTmbService().findByObjectIdAndVersionId(neId,
						versionId);
				site = tmbBean != null ? tmbBean.getSite() : null;
			} catch (UcmdbException e) {
				e.printStackTrace();
			}
			break;
		case Feeder:
			Feeder feederBean;
				feederBean = UcmdbServiceProvider.getInstance().getFeederService().findByObjectIdAndVersionId(neId,
						versionId);
				site = feederBean != null ? feederBean.getSite() : null;
			break;
		case Jumper:
			Jumper jumperBean;
			try {
				jumperBean = UcmdbServiceProvider.getInstance().getJumperService().findByObjectIdAndVersionId(neId,
						versionId);
				site = jumperBean != null ? jumperBean.getSite() : null;
			} catch (UcmdbException e) {
				e.printStackTrace();
			}
			break;
		case AntennaArm:
			AntennaArm antennaArmBean;
			try {
				antennaArmBean = UcmdbServiceProvider.getInstance().getAntennaArmService()
						.findByObjectIdAndVersionId(neId, versionId);
				site = antennaArmBean != null ? antennaArmBean.getSite() : null;
			} catch (UcmdbException e) {
				e.printStackTrace();
			}
			break;
		case AntennaSideArm:
			AntennaSideArm antennaSideArm;
			try {
				antennaSideArm = UcmdbServiceProvider.getInstance().getAntennaSideArmService()
						.findByObjectIdAndVersionId(neId, versionId);
				site = antennaSideArm != null ? antennaSideArm.getSite() : null;
			} catch (UcmdbException e) {
				e.printStackTrace();
			}
			break;
		case MWANTENNA:
			// TODO Ask ahmad
			break;
		case FIBER_DISTRIBUTION_FRAME:
			Odf odfBean = UcmdbServiceProvider.getInstance().getOdfService().findByObjectIdAndVersionId(neId,
					versionId);
			site = odfBean != null ? odfBean.getSite() : null;
			break;
		case COPPER_DISTRIBUTION_FRAME:
			Mdf mdfBean = UcmdbServiceProvider.getInstance().getMdfService().findByObjectIdAndVersionId(neId,
					versionId);
			site = mdfBean != null ? mdfBean.getSite() : null;
			break;

		default:
			break;
		}

		if (site == null)
			throw new NepFault(NepFault.NE_NOT_FOUND, "Site not found for NE with id: " + neId);
		return site;

	}

	private SiteTO convertNptObjectToSiteTO(Site site) {

		if (site != null) {
			SiteTO siteTo = new SiteTO();
			siteTo.setId(site.getObjectId());
			siteTo.setName(site.getName());
			return siteTo;
		}
		return null;
	}

	private SiteComponentTO convertNodeToSiteCompTO(InvNode node) throws NepFault {

		if (node != null) {
			SiteComponentTO siteComponentTo = new SiteComponentTO();
			siteComponentTo.setNodeId(node.getObjectId());
			siteComponentTo.setNodeType(node.getNodeType().name() != null ? node.getNodeType().name() : null);
			siteComponentTo.setNodeModel(node.getTypeModel());
			siteComponentTo.setNodeName(node.getName());
			InvSite site = node.getInvSite();
			siteComponentTo.setSiteId(site != null ? site.getObjectId() : null);
			siteComponentTo.setParentNode(node.getParentNode() != null ? node.getParentNode().getName() : null);
			siteComponentTo.setSiteName(site != null ? site.getName() : null);
			siteComponentTo.setCity(site != null ? site.getZone().getName() : null);
			siteComponentTo.setManufacturer(node.getManufacturerName() != null ? node.getManufacturerName() : null);
			siteComponentTo.setNodeTypeModel(node.getNodeType() != null ? node.getNodeType().name() : null);
			siteComponentTo.setParentHubSite(
					site != null && site.getParentHubSiteID() != null ? site.getParentHubSiteName() : null);
			siteComponentTo.setManagedBy(site != null && site.getManagedBy() != null ? site.getManagedBy() : null);
			siteComponentTo
					.setSitePriority(site != null && site.getSitePriority() != null ? site.getSitePriority() : null);
			siteComponentTo
					.setOnAirDate(site != null && site.getOnAirDate() != null ? site.getOnAirDate().toString() : null);
			siteComponentTo.setNepStatus(node.getNetStatus() != null ? node.getNetStatus() : null);

			return siteComponentTo;
		}
		throw new NepFault(NepFault.NE_NOT_FOUND, "NE not found !");
	}

	private Collection<NETO> convertNodesToNeList(Collection<NptObject<?>> nodes) throws NepFault {

		Collection<NETO> neToList = new ArrayList<NETO>();
		if (nodes != null)
			for (NptObject<?> node : nodes) {
				NETO neTo = null;
				if (node instanceof CoreElement) {
					CoreElement obj = (CoreElement) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Ipclk) {
					Ipclk obj = (Ipclk) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Msc) {
					Msc obj = (Msc) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof SGW) {
					SGW obj = (SGW) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Sgsn) {
					Sgsn obj = (Sgsn) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Ggsn) {
					Ggsn obj = (Ggsn) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Mfs) {
					Mfs obj = (Mfs) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Trau) {
					Trau obj = (Trau) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Mss) {
					Mss obj = (Mss) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Mgw) {
					Mgw obj = (Mgw) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof MME) {
					MME obj = (MME) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof TrackingArea) {
					TrackingArea obj = (TrackingArea) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Hlr) {
					Hlr obj = (Hlr) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Cgp) {
					Cgp obj = (Cgp) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Hss) {
					Hss obj = (Hss) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof Pgw) {
					Pgw obj = (Pgw) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof OpticalSplitter) {
					OpticalSplitter obj = (OpticalSplitter) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof MDU) {
					MDU obj = (MDU) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof ONT) {
					ONT obj = (ONT) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof MultiTechnologyAccess) {
					MultiTechnologyAccess obj = (MultiTechnologyAccess) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof XDSLBox) {
					XDSLBox obj = (XDSLBox) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof XDSLSplitter) {
					XDSLSplitter obj = (XDSLSplitter) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);

				}

				if (node instanceof MiscTraffic) {
					MiscTraffic obj = (MiscTraffic) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof Cloud) {
					Cloud obj = (Cloud) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof Router) {
					Router obj = (Router) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof EthernetSwitch) {
					EthernetSwitch obj = (EthernetSwitch) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof EthernetSwitch) {
					EthernetSwitch obj = (EthernetSwitch) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof SpliceModule) {
					SpliceModule obj = (SpliceModule) node;
					neTo = createNeTo(obj.getObjectId(), "Splice Module");
				}

				if (node instanceof Bts) {
					Bts obj = (Bts) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof Bsc) {
					Bsc obj = (Bsc) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof NodeB) {
					NodeB obj = (NodeB) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof ENodeB) {
					ENodeB obj = (ENodeB) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof Rnc) {
					Rnc obj = (Rnc) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof RanBsNode) {
					RanBsNode obj = (RanBsNode) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof SRanController) {
					SRanController obj = (SRanController) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof Trx) {
					Trx obj = (Trx) node;
					neTo = createNeTo(obj.getObjectId(), obj.getTrxType());
				}

				if (node instanceof AntennaSupport) {
					AntennaSupport obj = (AntennaSupport) node;
					neTo = createNeTo(obj.getObjectId(),
							obj.getAntennaSupportType() != null ? obj.getAntennaSupportType() : null);
				}

				if (node instanceof RadioAntenna) {
					RadioAntenna obj = (RadioAntenna) node;
					neTo = createNeTo(obj.getObjectId(),
							obj.getRadioAntennaType() != null ? obj.getRadioAntennaType() : null);
				}

				if (node instanceof ThreeGCell) {
					ThreeGCell obj = (ThreeGCell) node;
					neTo = createNeTo(obj.getObjectId(),
							obj.getCellTechnology() != null && obj.getCellTechnology().toPossibleNodeType() != null
									? obj.getCellTechnology().toPossibleNodeType().name()
									: null);
				}
				if (node instanceof GsmCell) {
					GsmCell obj = (GsmCell) node;
					neTo = createNeTo(obj.getObjectId(),
							obj.getCellTechnology() != null && obj.getCellTechnology().toPossibleNodeType() != null
									? obj.getCellTechnology().toPossibleNodeType().name()
									: null);
				}
				if (node instanceof LteCell) {
					LteCell obj = (LteCell) node;
					neTo = createNeTo(obj.getObjectId(),
							obj.getCellTechnology() != null && obj.getCellTechnology().toPossibleNodeType() != null
									? obj.getCellTechnology().toPossibleNodeType().name()
									: null);
				}
				if (node instanceof Repeater) {
					Repeater obj = (Repeater) node;
					neTo = createNeTo(obj.getObjectId(), obj.getRepeaterType() != null ? obj.getRepeaterType() : null);
				}

				if (node instanceof Combiner) {
					Combiner obj = (Combiner) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNodeType() != null ? obj.getNodeType() : null);
				}

				if (node instanceof Splitter) {
					Splitter obj = (Splitter) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNodeType() != null ? obj.getNodeType() : null);
				}

				if (node instanceof Tma) {
					Tma obj = (Tma) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNodeType() != null ? obj.getNodeType() : null);
				}

				if (node instanceof Tmb) {
					Tmb obj = (Tmb) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNodeType() != null ? obj.getNodeType() : null);
				}

				if (node instanceof Feeder) {
					Feeder obj = (Feeder) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNodeType() != null ? obj.getNodeType() : null);
				}

				if (node instanceof Jumper) {
					Jumper obj = (Jumper) node;
					neTo = createNeTo(obj.getObjectId(), obj.getElementName() != null ? obj.getElementName() : null);
				}

				if (node instanceof AntennaArm) {
					AntennaArm obj = (AntennaArm) node;
					neTo = createNeTo(obj.getObjectId(),
							obj.getAntennaArmType() != null ? obj.getAntennaArmType() : null);
				}

				if (node instanceof AntennaSideArm) {
					AntennaSideArm obj = (AntennaSideArm) node;
					neTo = createNeTo(obj.getObjectId(),
							obj.getAntennaSideArmType() != null ? obj.getAntennaSideArmType() : null);
				}

				if (node instanceof Dxx) {
					Dxx obj = (Dxx) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof AtmSwitch) {
					AtmSwitch obj = (AtmSwitch) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof Adm) {
					Adm obj = (Adm) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof SmartExtension) {
					SmartExtension obj = (SmartExtension) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof Idu) {
					Idu obj = (Idu) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof Wdm) {
					Wdm obj = (Wdm) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof GsmDfd) {
					GsmDfd obj = (GsmDfd) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof GsmDfd) {
					GsmDfd obj = (GsmDfd) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}

				if (node instanceof AntennaOnSite) {
					AntennaOnSite obj = (AntennaOnSite) node;
					neTo = createNeTo(obj.getId(), null);
				}

				if (node instanceof Odf) {
					Odf obj = (Odf) node;
					neTo = createNeTo(obj.getObjectId(), obj.getType() != null ? obj.getType() : null);
				}
				if (node instanceof Mdf) {
					Mdf obj = (Mdf) node;
					neTo = createNeTo(obj.getObjectId(), obj.getCatalogType() != null ? obj.getCatalogType() : null);
				}
				if (node instanceof TrackingArea) {
					TrackingArea obj = (TrackingArea) node;
					neTo = createNeTo(obj.getObjectId(), obj.getNeType() != null ? obj.getNeType().name() : null);
				}
				neToList.add(neTo);
			}
		if (neToList == null || neToList.isEmpty())
			throw new NepFault(NepFault.NE_NOT_FOUND, "NE not found !");
		return neToList;
	}

	private void checkParamsNeParentSite(String neId, String neType) throws NepFault {
		if (neId == null || neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id must be filled");
		neId = NptUtils.trimAll(neId);
		if (neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id cannot be empty or space");

		if (neType == null || neType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type must be filled");
		neType = NptUtils.trimAll(neType);
		if (neType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type cannot be empty or space");
	}

	private void checkParamsNeByName(String neName) throws NepFault {
		if (neName == null || neName.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Ne Name is required !");
		neName = NptUtils.trimAll(neName);
		if (neName.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Ne Name cannot be empty or space");
	}

	private void checkParamsNeByID(String neId) throws NepFault {
		if (neId == null || neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Ne Id is required !");
		neId = NptUtils.trimAll(neId);
		if (neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Ne Id cannot be empty or space");
	}

	private void checkParamsNeByUniqueID(String uniqueId, String uniqueTypeId) throws NepFault {
		if (uniqueId == null || uniqueId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Unique Id must be filled");
		uniqueId = NptUtils.trimAll(uniqueId);
		if (uniqueId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Unique Id cannot be empty or space");

		if (uniqueTypeId == null || uniqueTypeId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Unique Type Id must be filled");
		uniqueTypeId = NptUtils.trimAll(uniqueTypeId);
		if (uniqueTypeId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Unique Type Id cannot be empty or space");
	}

	private void checkParamsNeStatus(String neId, String neType, String status) throws NepFault {
		if (neId == null || neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id must be filled");
		neId = NptUtils.trimAll(neId);
		if (neId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Id cannot be empty or space");

		if (neType == null || neType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type must be filled");
		neType = NptUtils.trimAll(neType);
		if (neType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type cannot be empty or space");

		if (status == null || status.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Status must be filled");
		status = NptUtils.trimAll(status);
		if (status.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Status cannot be empty or space");
	}

	private List<PossibleNodeType> resolveDomain(String domain) throws NepFault {

		List<PossibleNodeType> nodeTypes = new ArrayList<>();

		if (domain != null && !domain.isEmpty())
			switch (domain.toLowerCase()) {
			case "core":
				nodeTypes = getCoreTypes();
				break;
			case "fix":
				nodeTypes = getFixTypes();
				break;
			case "generic":
				nodeTypes = getGenericTypes();
				break;
			case "ip":
				nodeTypes = getIpTypes();
				break;
			case "osp":
				nodeTypes = getOspTypes();
				break;
			case "ran":
				nodeTypes = getRanTypes();
				break;
			case "ran-passive":
				nodeTypes = getRanPassiveTypes();
				break;
			case "transport":
				nodeTypes = getTransportTypes();
				break;
			case "transport-passive":
				nodeTypes = getTransportPassiveTypes();
				break;
			default:
				throw new NepFault(NepFault.DOMAIN_NOT_FOUND, "Domain not Found !");
			}
		else
			nodeTypes = getAllTypes();

		return nodeTypes;
	}

	private List<PossibleNodeType> getCoreTypes() {

		List<PossibleNodeType> nodeTypes = new ArrayList<>();

		nodeTypes.add(PossibleNodeType.COREELEMENT);
		nodeTypes.add(PossibleNodeType.IPCLK);
		nodeTypes.add(PossibleNodeType.MSC);
		nodeTypes.add(PossibleNodeType.SGW);
		nodeTypes.add(PossibleNodeType.SGSN);
		nodeTypes.add(PossibleNodeType.GGSN);
		nodeTypes.add(PossibleNodeType.MFS);
		nodeTypes.add(PossibleNodeType.TRAU);
		nodeTypes.add(PossibleNodeType.MSS);
		nodeTypes.add(PossibleNodeType.MGW);
		nodeTypes.add(PossibleNodeType.MME);
		nodeTypes.add(PossibleNodeType.TAC);
		nodeTypes.add(PossibleNodeType.HLR);
		nodeTypes.add(PossibleNodeType.CGP);
		nodeTypes.add(PossibleNodeType.HSS);
		nodeTypes.add(PossibleNodeType.PGW);

		return nodeTypes;
	}

	private List<PossibleNodeType> getFixTypes() {

		List<PossibleNodeType> nodeTypes = new ArrayList<>();

		nodeTypes.add(PossibleNodeType.Optical_Splitter);
		nodeTypes.add(PossibleNodeType.MDU);
		nodeTypes.add(PossibleNodeType.ONT);
		nodeTypes.add(PossibleNodeType.MultiTechnologyAccess);
		nodeTypes.add(PossibleNodeType.XDSL_BOX);
		nodeTypes.add(PossibleNodeType.XDSL_SPLITTER);

		return nodeTypes;
	}

	private List<PossibleNodeType> getGenericTypes() {

		List<PossibleNodeType> nodeTypes = new ArrayList<>();

		nodeTypes.add(PossibleNodeType.MiscTraffic);
		nodeTypes.add(PossibleNodeType.Cloud);

		return nodeTypes;
	}

	private List<PossibleNodeType> getIpTypes() {

		List<PossibleNodeType> nodeTypes = new ArrayList<>();

		nodeTypes.add(PossibleNodeType.Router);
		nodeTypes.add(PossibleNodeType.EthernetSwitch);

		return nodeTypes;

	}

	private List<PossibleNodeType> getOspTypes() {

		List<PossibleNodeType> nodeTypes = new ArrayList<>();

		nodeTypes.add(PossibleNodeType.SpliceModule);

		return nodeTypes;
	}

	private List<PossibleNodeType> getRanTypes() {

		List<PossibleNodeType> nodeTypes = new ArrayList<>();

		nodeTypes.add(PossibleNodeType.BTS);
		nodeTypes.add(PossibleNodeType.BSC);
		nodeTypes.add(PossibleNodeType.NodeB);
		nodeTypes.add(PossibleNodeType.eNodeB);
		nodeTypes.add(PossibleNodeType.RNC);
		nodeTypes.add(PossibleNodeType.RanBs);
		nodeTypes.add(PossibleNodeType.SRanController);
		nodeTypes.add(PossibleNodeType.TRX);
		nodeTypes.add(PossibleNodeType.CELL);
		nodeTypes.add(PossibleNodeType.GSM_CELL);
		nodeTypes.add(PossibleNodeType.ThreeGCell);
		nodeTypes.add(PossibleNodeType.LTE_CELL);

		return nodeTypes;
	}

	private List<PossibleNodeType> getRanPassiveTypes() {

		List<PossibleNodeType> nodeTypes = new ArrayList<>();

		nodeTypes.add(PossibleNodeType.AntennaSupport);
		nodeTypes.add(PossibleNodeType.RadioAntenna);
		nodeTypes.add(PossibleNodeType.Repeater);
		nodeTypes.add(PossibleNodeType.Combiner);
		nodeTypes.add(PossibleNodeType.Splitter);
		nodeTypes.add(PossibleNodeType.TMA);
		nodeTypes.add(PossibleNodeType.TMB);
		nodeTypes.add(PossibleNodeType.Feeder);
		nodeTypes.add(PossibleNodeType.Jumper);
		nodeTypes.add(PossibleNodeType.AntennaArm);
		nodeTypes.add(PossibleNodeType.AntennaSideArm);

		return nodeTypes;
	}

	private List<PossibleNodeType> getTransportTypes() {

		List<PossibleNodeType> nodeTypes = new ArrayList<>();

		nodeTypes.add(PossibleNodeType.DXX);
		nodeTypes.add(PossibleNodeType.ATMSwitch);
		nodeTypes.add(PossibleNodeType.ADM);
		nodeTypes.add(PossibleNodeType.SmartExtension);
		nodeTypes.add(PossibleNodeType.IDU);
		nodeTypes.add(PossibleNodeType.WDM);

		return nodeTypes;
	}

	private List<PossibleNodeType> getTransportPassiveTypes() {

		List<PossibleNodeType> nodeTypes = new ArrayList<>();

		nodeTypes.add(PossibleNodeType.DDF);
		nodeTypes.add(PossibleNodeType.MWANTENNA);
		nodeTypes.add(PossibleNodeType.FIBER_DISTRIBUTION_FRAME);
		nodeTypes.add(PossibleNodeType.COPPER_DISTRIBUTION_FRAME);

		return nodeTypes;
	}

	private List<PossibleNodeType> getAllTypes() {

		List<PossibleNodeType> nodeTypes = new ArrayList<>();

		nodeTypes.addAll(getCoreTypes());
		nodeTypes.addAll(getFixTypes());
		nodeTypes.addAll(getGenericTypes());
		nodeTypes.addAll(getIpTypes());
		nodeTypes.addAll(getOspTypes());
		nodeTypes.addAll(getRanTypes());
		nodeTypes.addAll(getRanPassiveTypes());
		nodeTypes.addAll(getTransportTypes());
		nodeTypes.addAll(getTransportPassiveTypes());

		return nodeTypes;
	}

	private NETO createNeTo(String objectId, String type) {

		NETO neTo = new NETO();
		neTo.setNeId(objectId);
		neTo.setNeType(type);

		return neTo;
	}

	@Override
	@ToBeImplemented(by = "albanna", comment = "createNode is not implemented yet")
	public CreateNeNepResponse createNode(CreateNeParam createNeParam, SessionDetails session) throws NepFault {
		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		String objectId = null;
		try {
			checkCreateNeParam(createNeParam);
			PossibleNodeType type = null;
			try {
				type = resolveType(createNeParam.getNodeType());
			} catch (Exception e) {
				type = null;
			}
			Integer categoryId = NptUtils.parseInt(createNeParam.getCategoryId());

			if (categoryId == null)
				throw new NepFault(NepFault.MISSING_NE_PARAMS, "Category Id should be a number");

			CreateNodeInput createNodeInput = new CreateNodeInput(createNeParam.getNodeId(),
					createNeParam.getNodeName(), createNeParam.getSiteId(), type, categoryId,
					createNeParam.getDescription());
			objectId = null;
			this.createNode(createNodeInput, versionId);

		} catch (NepFault e) {
			return new CreateNeNepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()), e.getMessage(), "");
		} catch (UcmdbException e) {
			e.printStackTrace();
		}
		return new CreateNeNepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE, objectId);

	}

	private void checkCreateNeParam(CreateNeParam createNeParam) throws NepFault {
		if (createNeParam == null)
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Create Ne Param");

		if (createNeParam.getNodeName() == null || createNeParam.getNodeName().isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Name must be filled");
		createNeParam.setNodeName(NptUtils.trimAll(createNeParam.getNodeName()));
		if (createNeParam.getNodeName().isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Name cannot be empty or space");
		if (createNeParam.getCategoryId() == null || createNeParam.getCategoryId().isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Category Id must be filled");
		createNeParam.setCategoryId(NptUtils.trimAll(createNeParam.getCategoryId()));
		if (createNeParam.getCategoryId().isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Category Id cannot be empty or space");

		if (createNeParam.getSiteId() == null || createNeParam.getSiteId().isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Site Id must be filled");
		createNeParam.setSiteId(NptUtils.trimAll(createNeParam.getSiteId()));
		if (createNeParam.getSiteId().isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Site Id cannot be empty or space");
	}

	@Override
	@ToBeImplemented
	public NEDetailsTO getNEDetails(String elemenType, String neObjectId, String neType, SessionDetails session)
			throws NepFault {
//
//		NEDetailsTO result = null;
//		try {
//			Version version = resolveVersion(session);
//			String versionId = null;
//			versionId = version.getIdVersion();
//
//			setAuthentication(versionId);
//			checkGetNeDetailsParams(elemenType, neObjectId, neType);
//
//			PossibleNodeType nodeType = resolveType(neType);
//			Set<String> objectIds = new HashSet<>();
//			objectIds.add(neObjectId);
//			List<TelecomNodeBean<?>> nodes = nepServices.getApiServiceProvider()
//					.getTelecomNodeByObjectIdsByType(versionId, objectIds, nodeType);
//			if (nodes == null || nodes.isEmpty() || nodes.size() < 1)
//				throw new NepFault(NepFault.NE_NOT_FOUND, "Node is not found");
//
//			VirtualInterface virtualInterface = nepServices.getApiServiceProvider()
//					.getManagementInterface1ByNodeId(versionId, nodes.get(0).getID_NPT());
//			String managementIp = virtualInterface != null
//					? virtualInterface.getIpData() != null ? virtualInterface.getIpData().getIpAddress() : null
//					: null;
//
//			result = convertNodeToNEDetailsTO(nodes.get(0), managementIp);
//		} catch (NepFault e) {
//			throw new NepFault(e.getErrorCode(), e.getMessage());
//		} catch (NptException e) {
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
//		}
//		return result;
		return null;
	}

//	private void checkGetNeDetailsParams(String elemenType, String elementId, String neType) throws NepFault {
//		if (elemenType == null || elemenType.isEmpty())
//			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Element Type must be filled");
//		elemenType = NptUtils.trimAll(elemenType);
//		if (elemenType.isEmpty())
//			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Element Type cannot be empty or space");
//
//		if (elementId == null || elementId.isEmpty())
//			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Element Id must be filled");
//		elementId = NptUtils.trimAll(elementId);
//		if (elementId.isEmpty())
//			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Element Id cannot be empty or space");
//
//		if (neType == null || neType.isEmpty())
//			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type must be filled");
//		neType = NptUtils.trimAll(neType);
//		if (neType.isEmpty())
//			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type cannot be empty or space");
//
//		if (!elemenType.equalsIgnoreCase("node"))
//			throw new NepFault(NepFault.INVALID_ELEMENT_TYPE, "Invalid elementType, it should be Node");
//	}
//
//	private NEDetailsTO convertNodeToNEDetailsTO(TelecomNodeBean<?> node, String managementIp) throws NepFault {
//		if (node == null)
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "Node is not found");
//
//		String siteName = node.getSite() != null ? node.getSite().getName() : null;
//		String status = node.getNetStatus() != null ? node.getNetStatus().toString() : null;
//		NEDetailsTO neInfoTo = new NEDetailsTO(node.getElementName(), siteName, node.getActualNeType(),
//				node.getCatalogType() != null ? node.getCatalogType().getName() : null, managementIp, status);
//		return neInfoTo;
//	}

	@Override
	@ToBeImplemented
	public List<AssetClassificationTo> retrieveAssetClassification(String assetClassificationFlag,
			SessionDetails session) throws NepFault {
//
//		if (assetClassificationFlag == null)
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Asset Classification Flag is missing");
//
//		assetClassificationFlag = NptUtils.trimAll(assetClassificationFlag);
//		if (!assetClassificationFlag.equalsIgnoreCase("") && !assetClassificationFlag.equalsIgnoreCase("yes")
//				&& !assetClassificationFlag.equalsIgnoreCase("no"))
//			throw new NepFault(NepFault.FORMAT_NOT_FOUND, "Asset Classification Flag Possible values (Yes/No)");
//
//		List<AssetClassificationTo> result = new ArrayList<>();
//
//		try {
//			List<TransferredNepCatalogClassification> transferredNepCatalogClassifications = NepServices.getInstance()
//					.getApiServiceProvider().getNepCatalogClassificationList();
//			Collections.sort(transferredNepCatalogClassifications,
//					new Comparator<TransferredNepCatalogClassification>() {
//						public int compare(TransferredNepCatalogClassification a1,
//								TransferredNepCatalogClassification a2) {
//							return a1.getCategoryId().compareTo(a2.getCategoryId());
//						}
//					});
//			for (TransferredNepCatalogClassification catalogClassification : transferredNepCatalogClassifications) {
//				String isPalnned = null;
//				if (catalogClassification != null && catalogClassification.isPlanned() != null)
//					isPalnned = YesNoOption.fromBooleanValue(catalogClassification.isPlanned()) != null
//							? YesNoOption.fromBooleanValue(catalogClassification.isPlanned()).toString()
//							: null;
//				result.add(new AssetClassificationTo(catalogClassification.getL0(), catalogClassification.getL1(),
//						catalogClassification.getL2(), catalogClassification.getL3(), catalogClassification.getL4(),
//						catalogClassification.getDomain(), catalogClassification.getTechnology(),
//						catalogClassification.getCategoryId() + "", isPalnned));
//
//			}
//
//			return result;
//		} catch (Exception e) {
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION,
//					"Error while Loading Asset Classification :" + e.getMessage());
//		}
		return null;
	}

	@Override
	@ToBeImplemented
	public List<ElementCatalogueTO> retrieveOmantelItemCode(String frameAgreementId, SessionDetails session)
			throws NepFault {
//		List<ElementCatalogueTO> result = new ArrayList<>();
//		try {
//			if (frameAgreementId == null || frameAgreementId.isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Frame Agreement Id is missing");
//
//			frameAgreementId = NptUtils.trimAll(frameAgreementId);
//			if (frameAgreementId.isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Frame Agreement Id cannot be empty or space");
//
//			List<AssetCatalogItem> assetCatalogItems = NepServices.getInstance().getApiServiceProvider()
//					.getAssetCatalogItemsBySystemId(frameAgreementId);
//			for (AssetCatalogItem AssetCatalogItem : assetCatalogItems) {
//				result.add(convertAssetCatalogItemToElementCatalogueTO(AssetCatalogItem));
//			}
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION,
//					"Error while Retrieving Omantel Item Code: " + e.getMessage());
//		}
//		return result;
		return null;
	}

//	private ElementCatalogueTO convertAssetCatalogItemToElementCatalogueTO(AssetCatalogItem assetCatalogItem) {
//		return new ElementCatalogueTO(assetCatalogItem.getModelNumber(), assetCatalogItem.getVendorName(),
//				assetCatalogItem.getPartNumber(), assetCatalogItem.getDescription(),
//				assetCatalogItem.getCustomItemCode(), assetCatalogItem.getVendorItemCode(),
//				assetCatalogItem.getCreationDate(), assetCatalogItem.getExpirationDate());
//	}

	@Override
	@ToBeImplemented
	public NepResponse updateAssetIdentifier(UpdateAssetIdParam updateAssetIdParam, SessionDetails session)
			throws NepFault {
//		try {
//			Version version = resolveVersion(session);
//			String versionId = null;
//			versionId = version.getIdVersion();
//			setAuthentication(versionId);
//			checkUpdateAssetIdParams(updateAssetIdParam);
//			Integer materialQuantity = NptUtils.parseInt(updateAssetIdParam.getMaterialQuantity());
//			if (materialQuantity == null)
//				throw new NepFault(NepFault.INVALID_ELEMENT_TYPE, "Material Quantity Should be a number");
//
//			NepServices.getInstance().getApiServiceProvider().updateAssetIdentifier(updateAssetIdParam.getMpiId(),
//					updateAssetIdParam.getOmantelItemCode(), materialQuantity, updateAssetIdParam.getFarId(),
//					versionId);
//		} catch (NepFault e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()),
//					"Error while updating Asset Identifier > " + e.getMessage());
//		} catch (NptException e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION),
//					"Error while updating Asset Identifier > " + e.getMessage());
//		}
//
//		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
		return null;
	}

//	private void checkUpdateAssetIdParams(UpdateAssetIdParam updateAssetIdParam) throws NepFault {
//		if (updateAssetIdParam == null)
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "update Asset Id Param is missing");
//
//		if (updateAssetIdParam.getMpiId() == null || updateAssetIdParam.getMpiId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Mpi Id is missing");
//		updateAssetIdParam.setMpiId(NptUtils.trimAll(updateAssetIdParam.getMpiId()));
//
//		if (updateAssetIdParam.getOmantelItemCode() == null || updateAssetIdParam.getOmantelItemCode().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Omantel Item Code is missing");
//		updateAssetIdParam.setOmantelItemCode(NptUtils.trimAll(updateAssetIdParam.getOmantelItemCode()));
//
//		if (updateAssetIdParam.getFarId() == null || updateAssetIdParam.getFarId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Far Id is missing");
//		updateAssetIdParam.setFarId(NptUtils.trimAll(updateAssetIdParam.getFarId()));
//
//		if (updateAssetIdParam.getMaterialQuantity() == null || updateAssetIdParam.getMaterialQuantity().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Material Quantity is missing");
//		updateAssetIdParam.setMaterialQuantity(NptUtils.trimAll(updateAssetIdParam.getMaterialQuantity()));
//	}

	@Override
	@ToBeImplemented
	public NepResponse createOmantelItemCode(List<CreateOmanTelItemCodeParam> createOmantTelItemCodeParams,
			SessionDetails session) throws NepFault {
//		try {
//			Version version = resolveVersion(session);
//			String versionId = null;
//			versionId = version.getIdVersion();
//			setAuthentication(versionId);
//			List<AssetCatalogItem> assetCatalogItems = convertToAssetCatalogItem(createOmantTelItemCodeParams);
//			Boolean uplExists = NepServices.getInstance().getApiServiceProvider()
//					.checkUplUniqunessExistance(assetCatalogItems);
//			if (uplExists)
//				return new NepResponse(NepFault.getFormattedErrorCode(NepFault.ELEMENT_ALREADY_EXISTS),
//						"UPL ID '" + assetCatalogItems.get(0).getExternalSystemId() + "' is already processed");
//			NepServices.getInstance().getApiServiceProvider().saveAssetCatalogItems(assetCatalogItems);
//		} catch (NepFault e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()), e.getMessage());
//		} catch (NptException e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION), e.getMessage());
//		} catch (Exception e) {
//			log.error(e.getMessage(), e);
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION), e.getMessage());
//		}
//
//		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
		return null;
	}

//	private void checkCreateOmanTelItemCodeParams(CreateOmanTelItemCodeParam createOmanTelItemCodeParam)
//			throws NepFault {
//
//		if (createOmanTelItemCodeParam == null)
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "createOmanTelItemCodeParam is missing");
//
//		if (createOmanTelItemCodeParam.getModelNumber() == null
//				|| createOmanTelItemCodeParam.getModelNumber().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Model Number is missing");
//		createOmanTelItemCodeParam.setModelNumber(NptUtils.trimAll(createOmanTelItemCodeParam.getModelNumber()));
//		if (createOmanTelItemCodeParam.getModelNumber().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Model Number cannot be empty or space");
//
//		if (createOmanTelItemCodeParam.getVendorName() == null || createOmanTelItemCodeParam.getVendorName().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Vendor Name is missing");
//		createOmanTelItemCodeParam.setVendorName(NptUtils.trimAll(createOmanTelItemCodeParam.getVendorName()));
//		if (createOmanTelItemCodeParam.getVendorName().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Vendor Name cannot be empty or space");
//
//		if (createOmanTelItemCodeParam.getPartNumber() == null || createOmanTelItemCodeParam.getPartNumber().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Part Number is missing");
//		createOmanTelItemCodeParam.setPartNumber(NptUtils.trimAll(createOmanTelItemCodeParam.getPartNumber()));
//		if (createOmanTelItemCodeParam.getPartNumber().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Part Number cannot be empty or space");
//
//		if (createOmanTelItemCodeParam.getFrameAgreementId() == null
//				|| createOmanTelItemCodeParam.getFrameAgreementId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Frame Agreement Id is missing");
//		createOmanTelItemCodeParam
//				.setFrameAgreementId(NptUtils.trimAll(createOmanTelItemCodeParam.getFrameAgreementId()));
//		if (createOmanTelItemCodeParam.getFrameAgreementId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Frame Agreement Id cannot be empty or space");
//
//		if (createOmanTelItemCodeParam.getVendorItemCode() == null
//				|| createOmanTelItemCodeParam.getVendorItemCode().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Vendor Item Code cannot be empty or space");
//
//		if (createOmanTelItemCodeParam.getVendorDescription() == null
//				|| createOmanTelItemCodeParam.getVendorDescription().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Vendor Description cannot be empty or space");
//	}
//
//	private List<AssetCatalogItem> convertToAssetCatalogItem(
//			List<CreateOmanTelItemCodeParam> createOmantTelItemCodeParams) throws NepFault {
//		List<AssetCatalogItem> assetCatalogItems = new ArrayList<>();
//		for (CreateOmanTelItemCodeParam omantTelItemCodeParam : createOmantTelItemCodeParams) {
//			checkCreateOmanTelItemCodeParams(omantTelItemCodeParam);
//			if (omantTelItemCodeParam.getCreationDate() != null)
//				checkDateFormat(omantTelItemCodeParam.getCreationDate(), "Creation Date");
//			if (omantTelItemCodeParam.getExpirationDate() != null)
//				checkDateFormat(omantTelItemCodeParam.getExpirationDate(), "Expiration Date");
//			assetCatalogItems.add(new AssetCatalogItem(null, omantTelItemCodeParam.getModelNumber(),
//					omantTelItemCodeParam.getPartNumber(), omantTelItemCodeParam.getVendorName(),
//					omantTelItemCodeParam.getVendorDescription(), omantTelItemCodeParam.getOmantelItemCode(),
//					omantTelItemCodeParam.getVendorItemCode(), null, null, null,
//					omantTelItemCodeParam.getFrameAgreementId(), omantTelItemCodeParam.getCreationDate(),
//					omantTelItemCodeParam.getExpirationDate()));
//		}
//		return assetCatalogItems;
//	}

	@Override
	@ToBeImplemented
	public void getNepRiaDetails(List<ImpactAnalysisDbServiceParam> impactAnalysisDbServiceParam, String requestId,
			SessionDetails session) {
//		try {
//			Version version = resolveVersion(session);
//			String versionId = null;
//			versionId = version.getIdVersion();
//			setAuthentication(versionId);
//			NepServices.getInstance().getApiServiceProvider().getNepRiaDetails(
//					_convertImpactAnalysisDbServiceParams(impactAnalysisDbServiceParam), requestId, versionId);
//		} catch (Exception e) {
//			log.error("Error While loading NepRiaDetails " + e.getMessage());
//		}

	}

	@Override
	@ToBeImplemented
	public void getNepSiaDetails(List<ImpactAnalysisDbServiceParam> impactAnalysisDbServiceParam, String requestId,
			SessionDetails session) {
//		try {
//			Version version = resolveVersion(session);
//			String versionId = null;
//			versionId = version.getIdVersion();
//			setAuthentication(versionId);
//			NepServices.getInstance().getApiServiceProvider().getNepSiaDetails(
//					_convertImpactAnalysisDbServiceParams(impactAnalysisDbServiceParam), requestId, versionId);
//		} catch (Exception e) {
//			log.error("Error While loading NepSiaDetails " + e.getMessage());
//		}

	}

//	private List<ImpactAnalysisDbInput> _convertImpactAnalysisDbServiceParams(
//			List<ImpactAnalysisDbServiceParam> ImpactAnalysisDbServiceParams) {
//		if (ImpactAnalysisDbServiceParams == null || ImpactAnalysisDbServiceParams.isEmpty()) {
//			return new ArrayList<>();
//		}
//		List<ImpactAnalysisDbInput> result = new ArrayList<ImpactAnalysisDbInput>();
//		for (ImpactAnalysisDbServiceParam impactAnalysisDbServiceParams : ImpactAnalysisDbServiceParams) {
//			ImpactAnalysisDbInput impactAnalysisDbService = _convertImpactAnalysisDbServiceParam(
//					impactAnalysisDbServiceParams);
//			if (impactAnalysisDbService != null) {
//				result.add(impactAnalysisDbService);
//			}
//		}
//
//		return result;
//	}
//
//	private ImpactAnalysisDbInput _convertImpactAnalysisDbServiceParam(
//			ImpactAnalysisDbServiceParam impactAnalysisDbServiceParam) {
//		if (impactAnalysisDbServiceParam == null)
//			return null;
//		return new ImpactAnalysisDbInput(impactAnalysisDbServiceParam.getElementType(),
//				impactAnalysisDbServiceParam.getNeName(), impactAnalysisDbServiceParam.getPortNumber(),
//				impactAnalysisDbServiceParam.getRackNumber(), impactAnalysisDbServiceParam.getSlotNumber(),
//				impactAnalysisDbServiceParam.getShelfNumber(), impactAnalysisDbServiceParam.getCabinetNumber());
//	}

	@Override
	@ToBeImplemented
	public NepResponse saveNePmData(NePmDataParams nePmDataParams, SessionDetails session) throws NepFault {
//		try {
//			Version version = resolveVersion(session);
//			String versionId = version.getIdVersion();
////			setAuthentication(versionId);
//			validateNePmDataParams(nePmDataParams);
//			PossibleNodeType nodeType = resolveType(nePmDataParams.getNodeType());
//			PmsReadingLevel timeGranularity = resolveTimeGranularity(nePmDataParams.getTimeGranularity());
//			NepServices.getInstance().getApiServiceProvider().saveNePmData(timeGranularity,
//					NptUtils.getZeroTimeDate(nePmDataParams.getCollectionDate()), nePmDataParams.getNodeName(),
//					nodeType, nePmDataParams.getPmData());
//
//		} catch (NepFault e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()), e.getMessage());
//
//		} catch (IllegalArgumentException e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.FILE_NOT_STRUCTURED), e.getMessage());
//		}
//
//		catch (Exception e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION), e.getMessage());
//		}
//
//		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
		return null;
	}

	private void validateNePmDataParams(NePmDataParams nePmDataParams) throws NepFault {
		if (nePmDataParams == null)
			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " NE Pm Data Params must be filled");
		if (nePmDataParams.getCollectionDate() == null)
			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Collection Date must be filled");
		if (nePmDataParams.getTimeGranularity() == null
				|| NptUtils.trimAll(nePmDataParams.getTimeGranularity()).isEmpty())
			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Time Granularity must be filled");
		if (nePmDataParams.getNodeName() == null || nePmDataParams.getNodeName().isEmpty())
			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Node Name must be filled");
		if (nePmDataParams.getNodeType() == null || nePmDataParams.getNodeType().isEmpty())
			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Node Type must be filled");
		if (nePmDataParams.getPmData() == null || nePmDataParams.getPmData().length == 0)
			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " PM Data must be filled");
	}

//	private PmsReadingLevel resolveTimeGranularity(String timeGranularity) throws NepFault {
//
//		PmsReadingLevel granularity = PmsReadingLevel.valueOfType(timeGranularity);
//
//		if (granularity == null)
//			throw new NepFault(NepFault.TIME_GRANULARITY_NOT_FOUND, "Time Granularity not found !");
//
//		return granularity;
//	}

//
//	private PmsReadingLevel resolveTimeGranularity(String timeGranularity) throws NepFault {
//
//		PmsReadingLevel granularity = PmsReadingLevel.valueOfType(timeGranularity);
//
//		if (granularity == null)
//			throw new NepFault(NepFault.TIME_GRANULARITY_NOT_FOUND, "Time Granularity not found !");
//
//		return granularity;
//	}
//
//	private void validateNePmDataParams(NePmDataParams nePmDataParams) throws NepFault {
//		if (nePmDataParams == null)
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " NE Pm Data Params must be filled");
//		if (nePmDataParams.getCollectionDate() == null)
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Collection Date must be filled");
//		if (nePmDataParams.getTimeGranularity() == null
//				|| NptUtils.trimAll(nePmDataParams.getTimeGranularity()).isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Time Granularity must be filled");
//		if (nePmDataParams.getNodeName() == null || nePmDataParams.getNodeName().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Node Name must be filled");
//		if (nePmDataParams.getNodeType() == null || nePmDataParams.getNodeType().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Node Type must be filled");
//		if (nePmDataParams.getPmData() == null || nePmDataParams.getPmData().length == 0)
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " PM Data must be filled");
//	}
//
	@Override
	@ToBeImplemented
	public NodePmDataTo exportNePmData(NodePmDataParams nodePmDataParams, SessionDetails session) throws NepFault {
//		try {
//			Version version = resolveVersion(session);
//			String versionId = version.getIdVersion();
//			setAuthentication(versionId);
//			validateNodePmDataParams(nodePmDataParams);
//			PossibleNodeType nodeType = resolveType(nodePmDataParams.getNodeType());
//			PmsReadingLevel timeGranularity = resolveTimeGranularity(nodePmDataParams.getTimeGranularity());
//			Byte[] data = NepServices.getInstance().getApiServiceProvider().exportNePmData(timeGranularity,
//					NptUtils.getZeroTimeDate(nodePmDataParams.getCollectionDate()), nodePmDataParams.getNodeName(),
//					nodeType);
//			return new NodePmDataTo(data,
//					new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//							NepResponse.SUCCESSFUL_RESPONSE_MESSAGE));
//
//		} catch (NepFault e) {
//			log.error(e.getMessage());
//			return new NodePmDataTo(null,
//					new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()), e.getMessage()));
//		} catch (Exception e) {
//			log.error(e.getMessage());
//			return new NodePmDataTo(null,
//					new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION), e.getMessage()));
//		}
		return null;
	}

//	private void validateNodePmDataParams(NodePmDataParams nodePmDataParams) throws NepFault {
//		if (nodePmDataParams == null)
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " NE Pm Data Params must be filled");
//		if (nodePmDataParams.getCollectionDate() == null)
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Collection Date must be filled");
//		if (nodePmDataParams.getTimeGranularity() == null
//				|| NptUtils.trimAll(nodePmDataParams.getTimeGranularity()).isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Time Granularity must be filled");
//		if (nodePmDataParams.getNodeName() == null || nodePmDataParams.getNodeName().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Node Name must be filled");
//		if (nodePmDataParams.getNodeType() == null || nodePmDataParams.getNodeType().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Node Type must be filled");
//	}

	@Override
	@ToBeImplemented
	public String createNEPProject(CreateNEPProjectParam nepProjectInput, SessionDetails session) throws NepFault {

//		Version version = resolveVersion(session);
//		if (version != null)
//			setAuthentication(version.getID_NPT());
//
//		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
//		Date startDate = null, finishDate = null;
//
//		if (nepProjectInput.getSitesIds() == null || nepProjectInput.getSitesIds().isEmpty())
//			throw new NepFault(NepFault.PROJECT_EMPTY_OF_SITES, "Project must contains at least one site");
//
//		if (nepProjectInput.getProgramId() == null || nepProjectInput.getProgramId().isEmpty())
//			throw new NepFault(NepFault.EMPTY_PROGRAM_ID, "Program ID must be filled");
//
//		if (nepProjectInput.getProjectId() == null || nepProjectInput.getProjectId().isEmpty())
//			throw new NepFault(NepFault.EMPTY_PROJECT_ID, "Project ID Must be filled");
//
//		if (nepProjectInput.getProjectManagerName() == null || nepProjectInput.getProjectManagerName().isEmpty())
//			throw new NepFault(NepFault.EMPTY_PROJECT_MANAHER_NAME, "Project Manager Name must be filled");
//
//		if (nepProjectInput.getProjectManagerEmail() == null || nepProjectInput.getProjectManagerEmail().isEmpty())
//			throw new NepFault(NepFault.EMPTY_PROJECT_MANAHER_EMAIL, "Project Manager Email must be filled");
//
//		if (nepProjectInput.getProjectOwner() == null || nepProjectInput.getProjectOwner().isEmpty())
//			throw new NepFault(NepFault.EMPTY_PROJECT_OWNER, "Project Owner must be filled");
//
//		if (nepProjectInput.getStartDate() != null && !nepProjectInput.getStartDate().isEmpty())
//			try {
//				startDate = dateFormat.parse(nepProjectInput.getStartDate());
//			} catch (Exception e) {
//				throw new NepFault(NepFault.ILLEGAL_INPUT_FOR_START_DATE,
//						"Illegal input for parameter startDate, the correct format is yyyy-MM-dd");
//
//			}
//
//		if (nepProjectInput.getFinishDate() != null && !nepProjectInput.getFinishDate().isEmpty())
//			try {
//				finishDate = dateFormat.parse(nepProjectInput.getFinishDate());
//			} catch (Exception e) {
//				throw new NepFault(NepFault.ILLEGAL_INPUT_FOR_FINISH_DATE,
//						"Illegal input for parameter finishDate, the correct format is yyyy-MM-dd");
//
//			}
//
//		try {
//			NepServices.getInstance().getApiServiceProvider().createNEPProject(nepProjectInput.getSitesIds(),
//					nepProjectInput.getProgramId(), nepProjectInput.getProjectId(), nepProjectInput.getBusinessCaseId(),
//					nepProjectInput.getProjectManagerName(), nepProjectInput.getProjectManagerEmail(),
//					nepProjectInput.getProjectManagerPhone(), nepProjectInput.getComments(),
//					nepProjectInput.getProjectOwner(), startDate, finishDate, version.getID_NPT());
//		} catch (NptException e) {
//			throw new NepFault(NepFault.NEP_PROJECT_CREATION_ERROR,
//					"Error while creating NEP Project :" + e.getMessage());
//		} catch (NptWarning e) {
//			throw new NepFault(NepFault.NEP_PROJECT_CREATION_ERROR,
//					"Error while creating NEP Project :" + e.getMessage());
//		}
//
//		return "Successfully created with Status Open";
		return null;
	}

	@Override
	@ToBeImplemented
	public NepResponse initiateResourceDesign(String parentMpiId, SessionDetails session) throws NepFault {
//
//		try {
//			if (parentMpiId == null || parentMpiId.isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Parent MPI ID must be filled");
//
//			Version version = resolveVersion(session);
//			String versionId = null;
//			versionId = version.getIdVersion();
//			setAuthentication(versionId);
//
//			NepServices.getInstance().getApiServiceProvider().startBtsRolloutFlow(parentMpiId, versionId);
//
//		} catch (NepFault e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()),
//					"Error while Initiating Resource Design > " + e.getMessage());
//		} catch (NptException e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION),
//					"Error while Initiating Resource Design > " + e.getMessage());
//		}
//		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
		return null;
	}

	@Override
	@ToBeImplemented
	public List<MpiDesignTO> retrieveResourceDesignBOQ(String mpiId, String dependentMpiRequired,
			SessionDetails session) throws NepFault {
//
//		Version version = resolveVersion(session);
//		if (version != null)
//			setAuthentication(version.getID_NPT());
//
//		checkRetrievingParams(mpiId, dependentMpiRequired);
//
//		List<NepBoqType> boqTypes = new ArrayList<>();
//		boqTypes.add(NepBoqType.Planned);
//		List<MpiDesignTO> result = new ArrayList<>();
//		boolean dependentMpiIsRequired = false;
//
//		if (dependentMpiRequired.equalsIgnoreCase("yes")) {
//			dependentMpiIsRequired = true;
//		}
//		if (dependentMpiRequired.equalsIgnoreCase("no")) {
//			dependentMpiIsRequired = false;
//		}
//
//		try {
//			List<TransferredNepBoq> transferredNepBoqs = NepServices.getInstance().getApiServiceProvider()
//					.getNepBoqs(mpiId, dependentMpiIsRequired, boqTypes, version.getID_NPT());
//			for (TransferredNepBoq transfNepBoq : transferredNepBoqs) {
//				result.add(new MpiDesignTO(transfNepBoq.getItemCode(), transfNepBoq.getQuantity() + "",
//						transfNepBoq.getModelNumber(), transfNepBoq.getVendorName(), transfNepBoq.getMpiObjectId(),
//						transfNepBoq.getProgramId(), transfNepBoq.getEpmProjectId(), transfNepBoq.getDepartmentName(),
//						transfNepBoq.getUserName(), transfNepBoq.getSiteId()));
//			}
//			return result;
//		} catch (Exception e) {
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "Error while Loading NEP BOQs :" + e.getMessage());
//		}
		return null;
	}

	@Override
	@ToBeImplemented
	public NepResponse completeProject(UpdateNEPProjectParam updateNEPProjectParam, SessionDetails session)
			throws NepFault {
//		try {
//			Version version = resolveVersion(session);
//			String versionId = null;
//			versionId = version.getIdVersion();
//			setAuthentication(versionId);
//			checkParamsCompleteProject(updateNEPProjectParam);
//
//			NepServices.getInstance().getApiServiceProvider()
//					.updateProjectElementsStatus(updateNEPProjectParam.getMpiId(), versionId);
//		} catch (NepFault e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()),
//					"Error while Completing Project > " + e.getMessage());
//		} catch (NptException e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION),
//					"Error while Completing Project > " + e.getMessage());
//		}
//		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
		return null;
	}

//	private void checkParamsCompleteProject(UpdateNEPProjectParam updateNEPProjectParam) throws NepFault {
//		if (updateNEPProjectParam == null)
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " UpdateNEPProjectParam Object must be filled");
//
//		if (updateNEPProjectParam.getMpiId() == null || updateNEPProjectParam.getMpiId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Mpi Id must be filled");
//		updateNEPProjectParam.setMpiId(NptUtils.trimAll(updateNEPProjectParam.getMpiId()));
//		if (updateNEPProjectParam.getMpiId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Mpi Id cannot be empty or space");
//
//		if (updateNEPProjectParam.getProgramId() == null || updateNEPProjectParam.getProgramId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Program Id must be filled");
//		updateNEPProjectParam.setProgramId(NptUtils.trimAll(updateNEPProjectParam.getProgramId()));
//		if (updateNEPProjectParam.getProgramId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Program Id cannot be empty or space");
//
//		if (updateNEPProjectParam.getProjectId() == null || updateNEPProjectParam.getProjectId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Project Id must be filled");
//		updateNEPProjectParam.setProjectId(NptUtils.trimAll(updateNEPProjectParam.getProjectId()));
//		if (updateNEPProjectParam.getProjectId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Project Id cannot be empty or space");
//
//		if (updateNEPProjectParam.getDependentMpis() == null || updateNEPProjectParam.getDependentMpis().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Dependent Mpis must be filled");
//		List<String> dependentMpisAfterTrim = new ArrayList<>();
//		dependentMpisAfterTrim.addAll(updateNEPProjectParam.getDependentMpis());
//		updateNEPProjectParam.getDependentMpis().clear();
//		for (String depMpi : dependentMpisAfterTrim) {
//			if (NptUtils.trimAll(depMpi).isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Dependent Mpi cannot be empty or space");
//			updateNEPProjectParam.getDependentMpis().add(NptUtils.trimAll(depMpi));
//		}
//	}

	@Override
	@ToBeImplemented
	public NepResponse finalizeAsBuilt(List<FinalAsBuiltParam> finalAsBuiltParams, SessionDetails session)
			throws NepFault {
//		try {
//			Version version = resolveVersion(session);
//			if (version != null)
//				setAuthentication(version.getID_NPT());
//			_validatefinalAsBuiltParam(finalAsBuiltParams);
//			List<ProjectASBuilt> projectASBuilts = _convertfinalAsBuiltParams(finalAsBuiltParams, version.getId());
//
//			NepServices.getInstance().getApiServiceProvider().saveProjectASBuilts(projectASBuilts, version.getId());
//		} catch (NepFault e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()),
//					"Error while saving As Builts > " + e.getMessage());
//		} catch (NptException e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION),
//					"Error while saving As Builts > " + e.getMessage());
//		}
//
//		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
		return null;
	}

//	private List<ProjectASBuilt> _convertfinalAsBuiltParams(List<FinalAsBuiltParam> params, String versionId)
//			throws NepFault {
//		if (params == null || params.isEmpty())
//			return new ArrayList<>();
//		List<ProjectASBuilt> result = new ArrayList<>();
//		for (FinalAsBuiltParam finalAsBuiltParam : params) {
//			ProjectASBuilt generatedProjectASBuilt = _convertfinalAsBuiltParam(finalAsBuiltParam);
//			if (generatedProjectASBuilt != null) {
//				generatedProjectASBuilt.setVersionId(versionId);
//				result.add(generatedProjectASBuilt);
//			}
//		}
//		return result;
//	}
//
//	private ProjectASBuilt _convertfinalAsBuiltParam(FinalAsBuiltParam params) throws NepFault {
//		if (params == null)
//			return null;
//		ProjectASBuilt projectASBuilt = new ProjectASBuilt(params.getSiteId(), params.getSiteName(), params.getRegion(),
//				params.getCity(), params.getParentMpi(),
//				NptUtils.convertListToString(params.getDependentMpis(), ProjectASBuilt.default_serparator),
//				params.getEpmProjectId(), params.getPartNumber(), params.getModelNumber(), params.getDescription(),
//				params.getMajorCategory(), params.getMinorCategory(), params.getEquipmentSerialNumber(),
//				params.getAssetTagCode(), params.getMaterialQuantity(), params.getOmantelItemCode(), null);
//		return projectASBuilt;
//	}
//
//	private void _validatefinalAsBuiltParam(List<FinalAsBuiltParam> finalAsBuiltParams) throws NepFault {
//		if (finalAsBuiltParams == null || finalAsBuiltParams.isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD,
//					"	Submission AsBuilt To NEPProject Param must be filled");
//
//		for (FinalAsBuiltParam finalAsBuiltParam : finalAsBuiltParams) {
//			if (finalAsBuiltParam.getSiteId() == null || finalAsBuiltParam.getSiteId().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Site ID must be filled");
//			finalAsBuiltParam.setSiteId(NptUtils.trimAll(finalAsBuiltParam.getSiteId()));
//			if (finalAsBuiltParam.getSiteId().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Site ID cannot be empty or space");
//
//			if (finalAsBuiltParam.getSiteName() == null || finalAsBuiltParam.getSiteName().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "	Site Name must be filled");
//			finalAsBuiltParam.setSiteName(NptUtils.trimAll(finalAsBuiltParam.getSiteName()));
//			if (finalAsBuiltParam.getSiteName().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Site Name cannot be empty or space");
//
//			if (finalAsBuiltParam.getParentMpi() == null || finalAsBuiltParam.getParentMpi().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Parent Mpi must be filled");
//			finalAsBuiltParam.setParentMpi(NptUtils.trimAll(finalAsBuiltParam.getParentMpi()));
//			if (finalAsBuiltParam.getParentMpi().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Parent Mpi cannot be empty or space");
//
//			if (finalAsBuiltParam.getEpmProjectId() == null || finalAsBuiltParam.getEpmProjectId().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Project Id must be filled");
//			finalAsBuiltParam.setEpmProjectId(NptUtils.trimAll(finalAsBuiltParam.getEpmProjectId()));
//			if (finalAsBuiltParam.getEpmProjectId().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Project Id cannot be empty or space");
//
//			if (finalAsBuiltParam.getPartNumber() == null || finalAsBuiltParam.getPartNumber().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "	Part Number must be filled");
//			finalAsBuiltParam.setPartNumber(NptUtils.trimAll(finalAsBuiltParam.getPartNumber()));
//			if (finalAsBuiltParam.getPartNumber().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Part Number cannot be empty or space");
//
//			if (finalAsBuiltParam.getModelNumber() == null || finalAsBuiltParam.getModelNumber().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Model Number must be filled");
//			finalAsBuiltParam.setModelNumber(NptUtils.trimAll(finalAsBuiltParam.getModelNumber()));
//			if (finalAsBuiltParam.getModelNumber().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Model Number cannot be empty or space");
//
//			if (finalAsBuiltParam.getDescription() == null || finalAsBuiltParam.getDescription().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Description must be filled");
//			finalAsBuiltParam.setDescription(NptUtils.trimAll(finalAsBuiltParam.getDescription()));
//			if (finalAsBuiltParam.getDescription().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Description cannot be empty or space");
//
//			if (finalAsBuiltParam.getMajorCategory() == null || finalAsBuiltParam.getMajorCategory().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Major Category must be filled");
//			finalAsBuiltParam.setMajorCategory(NptUtils.trimAll(finalAsBuiltParam.getMajorCategory()));
//			if (finalAsBuiltParam.getMajorCategory().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Major Category cannot be empty or space");
//
//			if (finalAsBuiltParam.getMinorCategory() == null || finalAsBuiltParam.getMinorCategory().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Minor Category must be filled");
//			finalAsBuiltParam.setMinorCategory(NptUtils.trimAll(finalAsBuiltParam.getMinorCategory()));
//			if (finalAsBuiltParam.getMinorCategory().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Minor Category cannot be empty or space");
//
//			if (finalAsBuiltParam.getEquipmentSerialNumber() == null
//					|| finalAsBuiltParam.getEquipmentSerialNumber().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Equipment Serial Number must be filled");
//			finalAsBuiltParam.setEquipmentSerialNumber(NptUtils.trimAll(finalAsBuiltParam.getEquipmentSerialNumber()));
//			if (finalAsBuiltParam.getEquipmentSerialNumber().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD,
//						" Equipment Serial Number cannot be empty or space");
//
//			if (finalAsBuiltParam.getMaterialQuantity() == null)
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Material Quantity must be filled");
//
//			if (finalAsBuiltParam.getOmantelItemCode() == null || finalAsBuiltParam.getOmantelItemCode().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Omantel Item Code must be filled");
//			finalAsBuiltParam.setOmantelItemCode(NptUtils.trimAll(finalAsBuiltParam.getOmantelItemCode()));
//			if (finalAsBuiltParam.getOmantelItemCode().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Omantel Item Code cannot be empty or space");
//		}
//
//	}

	@Override
	@ToBeImplemented
	public NepResponse sendInitialBoq(List<BoqParams> boqParamsList, SessionDetails session) throws NepFault {
//		try {
//			Version version = resolveVersion(session);
//			if (version != null)
//				setAuthentication(version.getID_NPT());
//
//			_validateBoqParams(boqParamsList);
//
//			List<NepBoq> nepBoqs = _convertBoqParamsToNepBoqs(boqParamsList, version.getId());
//
//			NepServices.getInstance().getApiServiceProvider().saveInitialNepBoqs(nepBoqs, version.getId(),
//					session.getUsername());
//		} catch (NepFault e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()),
//					"Error while initiating Boqs  > " + e.getMessage());
//		} catch (NptException e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION),
//					"Error while initiating Boqs  > " + e.getMessage());
//		}
//
//		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
		return null;
	}
//
//	private List<NepBoq> _convertBoqParamsToNepBoqs(List<BoqParams> boqParamsList, String id) throws NepFault {
//		List<NepBoq> result = new ArrayList<>();
//		if (boqParamsList == null || boqParamsList.isEmpty())
//			return result;
//
//		for (BoqParams boqParams : boqParamsList) {
//			result.add(_convertBoqParamsToNepBoq(boqParams));
//		}
//		return result;
//	}
//
//	private NepBoq _convertBoqParamsToNepBoq(BoqParams boqParams) throws NepFault {
//		return new NepBoq(boqParams.getOmanTelItemCode(), NptUtils.parseInt(boqParams.getMaterialQuantity()),
//				boqParams.getModelNumber(), null, boqParams.getMpiId(), null, boqParams.getEpmProjectId(), null, null,
//				boqParams.getSiteId(), boqParams.getPartNumber(), boqParams.getDescription(),
//				boqParams.getEquipmentSerialNumber(), null, null, null);
//	}
//
//	private void _validateBoqParams(List<BoqParams> boqParamsList) throws NepFault {
//		if (boqParamsList == null || boqParamsList.isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Boq Params must be filled");
//
//		for (BoqParams boqParams : boqParamsList) {
//
//			if (boqParams.getEpmProjectId() == null || boqParams.getEpmProjectId().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Epm Project Id must be filled");
//			boqParams.setEpmProjectId(NptUtils.trimAll(boqParams.getEpmProjectId()));
//			if (boqParams.getEpmProjectId().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Epm Project Id cannot be empty or space");
//
//			if (boqParams.getMpiId() == null || boqParams.getMpiId().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Mpi Id must be filled");
//			boqParams.setMpiId(NptUtils.trimAll(boqParams.getMpiId()));
//			if (boqParams.getMpiId().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Mpi Id cannot be empty or space");
//
//			if (boqParams.getSiteId() == null || boqParams.getSiteId().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Site Id must be filled");
//			boqParams.setSiteId(NptUtils.trimAll(boqParams.getSiteId()));
//			if (boqParams.getSiteId().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Site Id cannot be empty or space");
//
//			if (boqParams.getOmanTelItemCode() == null || boqParams.getOmanTelItemCode().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Omantel Item Code must be filled");
//			boqParams.setOmanTelItemCode(NptUtils.trimAll(boqParams.getOmanTelItemCode()));
//			if (boqParams.getOmanTelItemCode().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " OmanTel Item Code cannot be empty or space");
//
//			if (boqParams.getPartNumber() == null || boqParams.getPartNumber().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Part Number must be filled");
//			boqParams.setPartNumber(NptUtils.trimAll(boqParams.getPartNumber()));
//			if (boqParams.getPartNumber().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Part Number cannot be empty or space");
//
//			if (boqParams.getModelNumber() == null || boqParams.getModelNumber().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Model Number must be filled");
//			boqParams.setModelNumber(NptUtils.trimAll(boqParams.getModelNumber()));
//			if (boqParams.getModelNumber().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Model Number cannot be empty or space");
//
//			if (boqParams.getDescription() == null || boqParams.getDescription().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Description must be filled");
//			boqParams.setDescription(NptUtils.trimAll(boqParams.getDescription()));
//			if (boqParams.getDescription().isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Description cannot be empty or space");
//
//			if ((boqParams.getEquipmentSerialNumber() == null || boqParams.getEquipmentSerialNumber().isEmpty())
//					&& (boqParams.getMaterialQuantity() == null || boqParams.getMaterialQuantity().isEmpty()))
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Material quantity must be filled for Bulk type");
//
//			if (boqParams.getMaterialQuantity() != null && !boqParams.getMaterialQuantity().isEmpty()) {
//				if (NptUtils.parseInt(boqParams.getMaterialQuantity()) == null) {
//					throw new NepFault(NepFault.FORMAT_NOT_FOUND, "Material Quantity should be a number");
//				}
//			}
//		}
//	}

	@Override
	@ToBeImplemented
	public List<DiscrepancyReportTO> retrieveDiscrepancyReport(String mpiId, String dependentMPIRequired,
			SessionDetails session) throws NepFault {
//		Version version = resolveVersion(session);
//		String versionId = null;
//		versionId = version.getIdVersion();
//		setAuthentication(versionId);
//		checkRetrievingParams(mpiId, dependentMPIRequired);
//		List<DiscrepancyReportTO> result = new ArrayList<>();
//		try {
//			List<DiscrepancyReport> discrepancyReport = NepServices.getInstance().getApiServiceProvider()
//					.getDiscepancyReport(mpiId, dependentMPIRequired, versionId);
//
//			for (DiscrepancyReport record : discrepancyReport) {
//				if (record.getTransferredNepBoq() != null)
//					result.add(convertDiscrepnacyReporttoDiscrepancyReportTO(record));
//			}
//			return result;
//
//		} catch (NptException e) {
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION,
//					"Error while retrieving discrepancy report " + e.getMessage());
//		}
		return null;
	}

//	private DiscrepancyReportTO convertDiscrepnacyReporttoDiscrepancyReportTO(DiscrepancyReport record) {
//		return new DiscrepancyReportTO(record.getTransferredNepBoq().getEpmProjectId(),
//				record.getTransferredNepBoq().getMpiObjectId(),
//				record.getMpiApproved() != null ? record.getMpiApproved().toString() : null,
//				record.getTransferredNepBoq().getSiteId(), record.getTransferredNepBoq().getItemCode(),
//				record.getTransferredNepBoq().getPartNumber(), record.getTransferredNepBoq().getModelNumber(),
//				record.getTransferredNepBoq().getDescription(),
//				record.getTransferredNepBoq().getEquipmentSerialNumber(),
//				record.getTransferredNepBoq().getQuantity() != null
//						? record.getTransferredNepBoq().getQuantity().toString()
//						: null,
//				record.getRemarks(), record.getNepQuantity() != null ? record.getNepQuantity().toString() : null);
//	}
//
//	private void checkRetrievingParams(String mpiId, String dependentMPIRequired) throws NepFault {
//		YesNoOption dependentMPIRequiredOption = null;
//		if (mpiId == null || mpiId.isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " MPI Id must be filled");
//
//		mpiId = NptUtils.trimAll(mpiId);
//
//		if (mpiId.isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " MPI Id cannot be empty or space");
//
//		if (dependentMPIRequired == null || dependentMPIRequired.isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Dependent MPI Required must be filled");
//
//		else {
//			dependentMPIRequired = NptUtils.trimAll(dependentMPIRequired);
//
//			if (dependentMPIRequired.isEmpty())
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD,
//						" Dependent MPI Required cannot be empty or space");
//			dependentMPIRequiredOption = YesNoOption.valueOfString(dependentMPIRequired);
//		}
//
//		if (dependentMPIRequiredOption == null)
//			throw new NepFault(NepFault.FORMAT_NOT_FOUND, " Dependent MPI Required must be Yes/No");
//	}

	@Override
	@ToBeImplemented
	public NepResponse createMpi(CreateMpiParam createMpiParam, SessionDetails session) throws NepFault {
//		try {
//			Version version = resolveVersion(session);
//			String versionId = null;
//			versionId = version.getIdVersion();
//			setAuthentication(versionId);
//			if (createMpiParam == null)
//				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Create Mpi Params must be filled");
//
//			checkParentMpiCommonParams(createMpiParam.getParentMpi());
//			String username = resolveUserName(session);
//
//			Boolean hasChild = false;
//			if (createMpiParam.getChildMpiArray() != null && !createMpiParam.getChildMpiArray().isEmpty())
//				for (NepMpiParams mpiParam : createMpiParam.getChildMpiArray()) {
//
//					if (!mpiParam.getCabinet().isEmpty() || !mpiParam.getChangeType().isEmpty()
//							|| !mpiParam.getMpiId().isEmpty() || !mpiParam.getMpiType().isEmpty()
//							|| !mpiParam.getNodeId().isEmpty() || !mpiParam.getNodeType().isEmpty()
//							|| !mpiParam.getSiteId().isEmpty() || !mpiParam.getStatus().isEmpty()
//							|| !mpiParam.getTechnology().isEmpty()) {
//						hasChild = true;
//						break;
//					}
//				}
//
//			if (!hasChild)
//				_createParentMpi(createMpiParam, versionId, username);
//
//			else {
//				NepMpi parentMpi = convertToNepMpi(createMpiParam.getParentMpi(), versionId);
//				List<NepMpi> nepMpis = convertChildrenToNepMPIs(createMpiParam, versionId);
//				NepProject project = NepServices.getInstance().getApiServiceProvider()
//						.getNepProjectByName(createMpiParam.getParentMpi().getMpiId(), versionId);
//				if (project == null) // create parent and child MPIs
//					_createParentMpi(createMpiParam, versionId, username);
//
//				NepServices.getInstance().getApiServiceProvider().saveMpis(parentMpi, nepMpis, versionId);
//			}
//
//		} catch (NepFault e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()),
//					"Error while Creating Mpi(s)  > " + e.getMessage());
//		} catch (NptException e) {
//			log.error(e.getMessage());
//			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION),
//					"Error while Creating Mpi(s)  > " + e.getMessage());
//		}
//
//		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
		return null;
	}

//	private List<NepMpi> convertChildrenToNepMPIs(CreateMpiParam createMpiParam, String versionId) throws NepFault {
//		List<NepMpi> nepMpis = new ArrayList<>();
//		for (NepMpiParams nepMpiParams : createMpiParam.getChildMpiArray()) {
//			checkMpiParams(nepMpiParams);
//			if (nepMpiParams.getNodeType() != null && !nepMpiParams.getNodeType().isEmpty())
//				resolveType(nepMpiParams.getNodeType());
//			resolveMpiType(nepMpiParams.getMpiType());
//			NepMpi nepMpi = convertToNepMpi(nepMpiParams, versionId);
//			nepMpi.setVersionId(versionId);
//			nepMpis.add(nepMpi);
//		}
//		return nepMpis;
//	}
//
//	private void _createParentMpi(CreateMpiParam createMpiParam, String versionId, String username)
//			throws NepFault, NptException {
//		checkMpiParams(createMpiParam.getParentMpi());
//		checkDateFormat(createMpiParam.getStartDate(), "Start Date");
//		checkDateFormat(createMpiParam.getEndDate(), "End Date");
//		if (createMpiParam.getParentMpi().getNodeType() != null
//				&& !createMpiParam.getParentMpi().getNodeType().isEmpty())
//			resolveType(createMpiParam.getParentMpi().getNodeType());
//		resolveMpiType(createMpiParam.getParentMpi().getMpiType());
//		NepMpi nepMpi = convertToNepMpi(createMpiParam.getParentMpi(), versionId);
//		nepMpi.setVersionId(versionId);
//		NepServices.getInstance().getApiServiceProvider().saveProjectAndMainMPI(nepMpi, createMpiParam.getProgramId(),
//				createMpiParam.getEpmProjectId(), createMpiParam.getStartDate(), createMpiParam.getEndDate(), versionId,
//				username);
//	}
//
//	private String resolveUserName(SessionDetails session) {
//		if (session != null && !session.getUsername().isEmpty())
//			return session.getUsername();
//		else
//			return Appuser.getUserName(SecurityContextHolder.getContext());
//	}
//
//	public NepMpi convertToNepMpi(NepMpiParams nepMpiParams, String versionId) {
//		NepMpi nepMpi = new NepMpi(nepMpiParams.getMpiId(), MpiType.valueOfString(nepMpiParams.getMpiType()),
//				nepMpiParams.getTechnology(), nepMpiParams.getChangeType(), nepMpiParams.getStatus(), null,
//				nepMpiParams.getNodeId(), PossibleNodeType.valueOfType(nepMpiParams.getNodeType()),
//				nepMpiParams.getSiteId(), nepMpiParams.getCabinet(), null, versionId);
//		return nepMpi;
//	}
//
//	private MpiType resolveMpiType(String mpiType) throws NepFault {
//
//		MpiType type = MpiType.valueOfString(mpiType);
//
//		if (type == null)
//			throw new NepFault(NepFault.NE_TYPE_NOT_FOUND, "Mpi Type not found !");
//
//		return type;
//	}
//
//	private void checkMpiParams(NepMpiParams parentMpi) throws NepFault {
//
//		if (parentMpi == null)
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Parent Mpi Object must be filled");
//
//		if (parentMpi.getMpiId() == null || parentMpi.getMpiId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Mpi Id must be filled");
//		parentMpi.setMpiId(NptUtils.trimAll(parentMpi.getMpiId()));
//		if (parentMpi.getMpiId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Mpi Id cannot be empty or space");
//
//		if (parentMpi.getMpiType() == null || parentMpi.getMpiType().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Mpi Type must be filled");
//		parentMpi.setMpiType(NptUtils.trimAll(parentMpi.getMpiType()));
//		if (parentMpi.getMpiType().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Mpi Type cannot be empty or space");
//
//		if (parentMpi.getStatus() == null || parentMpi.getStatus().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Status must be filled");
//		parentMpi.setStatus(NptUtils.trimAll(parentMpi.getStatus()));
//		if (parentMpi.getStatus().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Status cannot be empty or space");
//
//		if (parentMpi.getNodeId() == null || parentMpi.getNodeId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Node Id must be filled");
//		parentMpi.setNodeId(NptUtils.trimAll(parentMpi.getNodeId()));
//		if (parentMpi.getNodeId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Node Id cannot be empty or space");
//	}
//
//	private void checkParentMpiCommonParams(NepMpiParams parentMpi) throws NepFault {
//
//		if (parentMpi == null)
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Parent Mpi Object must be filled");
//
//		if (parentMpi.getMpiId() == null || parentMpi.getMpiId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Mpi Id must be filled");
//		parentMpi.setMpiId(NptUtils.trimAll(parentMpi.getMpiId()));
//		if (parentMpi.getMpiId().isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " Mpi Id cannot be empty or space");
//	}
//
	@Override
	public SiteTO getSiteDetails(String siteObjectId, SessionDetails session) throws NepFault {

		Site site = null;
		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		site = resolveSite(siteObjectId, versionId);

		return convertSiteToSiteReport(site);
	}

	@Override
	@ToBeImplemented
	public List<SiteComponentTO> retrieveNode(String siteObjectId, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		VersionService versionService = UcmdbServiceProvider.getInstance().getVersionService();
		PassiveElementService passiveElementService = UcmdbServiceProvider.getInstance().getPassiveElementService();

		Site site = resolveSite(siteObjectId, versionId);
		String siteId = site.getId();

		List<TelecomNodeBean> nodes = new ArrayList<TelecomNodeBean>();
		List<PassiveNode> passiveNodeOnSite = new ArrayList<PassiveNode>();
		List<NptObject<?>> elements = new ArrayList<NptObject<?>>();
		nodes = versionService.getNodesOnSite(versionId, true, true, siteId, null);
//		passiveNodeOnSite = passiveElementService.getPassiveNodeOnASite(siteId, versionId);

		elements = versionService.getElementsOnSite(versionId, siteId, null);
		return convertSiteToSiteComponents(nodes, passiveNodeOnSite, elements);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<NepMetaInfo> getSiteMetaInfo(String siteObjectId, SessionDetails session) throws NepFault {
		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
	    resolveSite(siteObjectId, versionId);
//	    Iterable<ElementAdditionalInfo> additionalInfos	 = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
//				.getElementAdditionalInfo(versionId, siteObjectId);
		Site site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(siteObjectId, versionId);

		return convertAdditionalInfo((Iterable<ElementAdditionalInfo>) UcmdbServiceProvider.getInstance()
				.getElementAdditionalInfoService().findByElementId(site.getId()), siteObjectId);

	}

	@Override
	@ToBeImplemented
	public List<SiteInventoryTO> getSiteInventory(String siteObjectId, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		Site site = resolveSite(siteObjectId, versionId);
		List<TelecomNodeBean> nodes = new ArrayList<>();
		nodes = UcmdbServiceProvider.getInstance().getVersionService().getNodesOnSite(versionId, false, false,
				site.getId(), null);
		return convertToSiteInventoryList(nodes, versionId);
	}

	@Override
	@ToBeImplemented
	public CreateSiteNepResponse createSite(CreateSiteParams createSiteParams,
			SiteCoordinateSystem siteCoordinateSystem, SessionDetails session) throws NepFault {
		Site site = null;
		try {
			Version version = resolveVersion(session);
			checkCreateSiteInput(createSiteParams);
			String siteId = createSiteParams.getSiteId();

//			if (siteId == null || siteId.isEmpty()) {
//				siteId = generateSiteIdName(createSiteParams, version.getId(), createSiteParams.getCity());
//				if (siteId == null) {
//					throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "Site Id cannot be auto-generated");
//				}
//				createSiteParams.setSiteId(siteId);
//			}

			InvSite siteInv = new InvSite();
//			siteInv.setId(createSiteParams.getSiteId());
			siteInv.setName(createSiteParams.getSiteName());
			siteInv.setCoordinateSystem(siteCoordinateSystem.getCo_ordinateSystem_format());

			if (createSiteParams.getLongitude() != null && !createSiteParams.getLongitude().isEmpty()) {
				siteInv.setLongitude(Double.parseDouble(createSiteParams.getLongitude()));
			}
			if (createSiteParams.getLatitude() != null && !createSiteParams.getLatitude().isEmpty()) {
				siteInv.setLatitude(Double.parseDouble(createSiteParams.getLatitude()));
			}

			siteInv.setSiteCategory(createSiteParams.getSiteCategory());
			siteInv.setAddress(createSiteParams.getAddress());
			siteInv.setHubSite(createSiteParams.getIsHubSite());
			siteInv.setParentHubSiteID(createSiteParams.getParentHubSiteId());
			siteInv.setManagedBy(createSiteParams.getManagedBy());
			siteInv.setSitePriority(createSiteParams.getSitePriority());
			siteInv.setOnAirDate(createSiteParams.getOnAirDate());
			siteInv.setObjectId(createSiteParams.getSiteId());


			UcmdbServiceProvider.getInstance().getInvSiteService().saveSite(siteInv, version.getIdVersion());

			// convert InvSite to Site for response
			site = new Site();
			siteInv.toSite(site);

		} catch (NumberFormatException e) {
			throw new NepFault(NepFault.DEFAULT_COORDINATE_SYSTEM_NOT_FOUND,
					"Invalid coordinate format: " + e.getMessage());
		} catch (NepFault e) {
			return new CreateSiteNepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()), e.getMessage(), "");
		} catch (UcmdbException e) {
			return new CreateSiteNepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION),
					"UCMDB error: " + e.getMessage(), "");
		}

		return new CreateSiteNepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE, site.getObjectId());
	}

	@Override
	public CreateSiteNepResponse createSiteExtended(CreateSiteExtendedParams createSiteExtendedParams,
			SiteCoordinateSystem siteCoordinateSystem, SessionDetails session) throws NepFault {

		InvSite invSite = null;
		try {
			Version version = resolveVersion(session);
			checkCreateSiteInput(createSiteExtendedParams);

			String siteId = null;
			NpsZone zone = getNpsZone(createSiteExtendedParams);
			if (zone == null)
				throw new NepFault(NepFault.ZONE_NOT_FOUND, "Zone not found");

			if (createSiteExtendedParams.getSiteId() == null || createSiteExtendedParams.getSiteId().isEmpty()) {
				siteId = generateSiteIdName(createSiteExtendedParams, version.getId(), zone.getName());

				if (siteId == null)
					throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "Site Id can not be auto-generated");

				createSiteExtendedParams.setSiteId(siteId);
			}
			// convert params -> InvSite
			invSite = convertSiteParamToInvSite(createSiteExtendedParams, siteCoordinateSystem, zone, version.getId());
			invSite.setVersionId(version.getIdVersion());
			// call the existing service that expects InvSite
			try {
				UcmdbServiceProvider.getInstance().getSiteService().saveSite(invSite, version.getIdVersion());
			} catch (UcmdbException e) {
				e.printStackTrace();
			}

		} catch (NepFault e) {
			return new CreateSiteNepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()), e.getMessage(), "");
		}

		return new CreateSiteNepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE, invSite.getObjectId());
	}

	private NpsZone getNpsZone(CreateSiteExtendedParams createSiteExtendedParams) throws NepFault {
		try {
			List<NpsZone> zones = UcmdbServiceProvider.getInstance().getNpsZoneService().getZonesByWillayahAndCity(
					createSiteExtendedParams.getWillayah(), createSiteExtendedParams.getCityDisplayName());
			if (zones.size() > 1) {
				throw new Exception("Willayah :  " + createSiteExtendedParams.getWillayah()
						+ " Has multiple Cities with diplay Name : " + createSiteExtendedParams.getCityDisplayName());
			}
			return zones.get(0);
		} catch (Exception NptException) {
			throw new NepFault(NepFault.ZONE_NOT_FOUND, NptException.getMessage());

		}
	}

	@Override
	@ToBeImplemented
	public void updateSiteStatus(SiteStatusParams siteStatusParams, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkUpdateStatusParams(siteStatusParams);
		String netStatus = resolveNetStatus(siteStatusParams.getStatusName());
		Site site = resolveSite(siteStatusParams.getId(), versionId);
		try {
			UcmdbServiceProvider.getInstance().getSiteService().editSiteStatus(site.getID_NPT(), versionId, siteStatusParams.getStatusName());
		} catch (UcmdbException e) {
			log.error(e.getMessage(), e);
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}

	}

	@Override
	@ToBeImplemented(by = "albanna", comment = "importSiteStatus should be implemented and the Exception should be handled")
	public void massiveSiteStatusUpdate(List<SiteStatusParams> siteStatusParamsList, SessionDetails session)
			throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);

		byte[] bytes = writeSiteStatusIntoFile(siteStatusParamsList);
		Attribute[] attributes = new Attribute[2];
		attributes = fillSiteStatusAttributes(attributes);
		try {
			UcmdbServiceProvider.getInstance().getImportServiceImpl().importSite(bytes, attributes, versionId, ",",
					true);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}

	}

	@Override
	@ToBeImplemented()
	public SiteCoordinateTO getSiteByCoordinates(SiteCoordinateParams siteCoordinateParams,
			SiteCoordinateSystem siteCoordinateSystem, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);

		checkSiteCoordinateParams(siteCoordinateParams);

		String coordinateSystemName = resolveCoordinateSystem(siteCoordinateSystem);
		String coordinateSystemFormat = resolveCoordinateSystemFormat(siteCoordinateSystem);
		boolean isDmsFormat = isDmsFormat(coordinateSystemFormat);

		try {
			HashMap<String, Double> locationMap =  convertLocation(isDmsFormat, siteCoordinateParams.getLongitude(),
					siteCoordinateParams.getLattitude());
			
			double lattitude = locationMap.get("lattitude");
			double longitude = locationMap.get("longitude");
			
			Site nepSite = UcmdbServiceProvider.getInstance().getSiteService().getSiteByCoordinates(
					lattitude,longitude, coordinateSystemName,
					isDmsFormat,
					siteCoordinateParams.getPrecision() > 0 ? siteCoordinateParams.getPrecision().doubleValue() : null,
					versionId);
			return convertSiteToSiteCoordinateTO(nepSite);
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}
	}

	@Override
	public void updateSiteMetaInfo(NepMetaInfo nepMetaInfo, SessionDetails session) throws NepFault {

		Version version = resolveVersion(session);
		String versionId = null;
		versionId = version.getIdVersion();
//		setAuthentication(versionId);
		checkUpdateSiteMetaInfo(nepMetaInfo);
		Site site = resolveSite(nepMetaInfo.getObjectId(), versionId);
		ElementAdditionalInfo addInfo = convertNepMetaInfoToAddInfo(versionId, nepMetaInfo, site);
		try {
			InvAdditionalInformation invAddInfo = new InvAdditionalInformation();
			invAddInfo.setId(addInfo.getId());
			invAddInfo.setElementId(site.getId());
			invAddInfo.setElementType(NptConstants.SITE);
			invAddInfo.setVersionId(versionId);
			invAddInfo.setAttribute(addInfo.getAttribute());
			invAddInfo.setValue(addInfo.getValue());
			invAddInfo.setCategory(addInfo.getCategory());
			invAddInfo.setNote(addInfo.getNote());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().saveElementAdditionalInfo(invAddInfo);
		} catch (UcmdbException e) {
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION,
					"Error while updating site meta info: " + e.getMessage());
		}
	}

	public NepResponse updateSite(CreateSiteParams createSiteParams, SiteCoordinateSystem siteCoordinateSystem,
			SessionDetails session) throws NepFault {

		try {
			if (createSiteParams == null) {
				throw new NepFault(NepFault.MISSING_SITE_PARAMS, "Missing site parameters");
			}
			if (createSiteParams.getSiteId() == null || createSiteParams.getSiteId().trim().isEmpty()) {
				throw new NepFault(NepFault.SITE_ID_IS_REQUIRED, "Site id is required");
			}
			Version version = resolveVersion(session);
			String versionId = version.getIdVersion();

			SiteService siteService = UcmdbServiceProvider.getInstance().getSiteService();
			Site existingSite = resolveSite(createSiteParams.getSiteId(), versionId);
			if (existingSite == null) {
				throw new NepFault(NepFault.SITE_NOT_FOUND, "Site with id/objectId '" + createSiteParams.getSiteId()
						+ "' not found for version " + versionId);
			}

			Site newSite = prepareData(existingSite, createSiteParams, siteCoordinateSystem, versionId);

			String[] data = fillData(newSite);
			Site savedSite = siteService.editSite(existingSite, data, versionId);

			boolean modified = false;

			String lonStr = createSiteParams.getLongitude();
			String latStr = createSiteParams.getLatitude();
			if (lonStr != null && !lonStr.trim().isEmpty()) {
				try {
					Double lon = Double.valueOf(lonStr.trim());
					savedSite.setLongitude(lon);
					modified = true;
				} catch (NumberFormatException nfe) {
					throw new NepFault(NepFault.UNFORMATED_LONGTITUDE_LATITUDE, "Invalid longitude format: " + lonStr);
				}
			}
			if (latStr != null && !latStr.trim().isEmpty()) {
				try {
					Double lat = Double.valueOf(latStr.trim());
					savedSite.setLatitude(lat);
					modified = true;
				} catch (NumberFormatException nfe) {
					throw new NepFault(NepFault.UNFORMATED_LONGTITUDE_LATITUDE, "Invalid latitude format: " + latStr);
				}
			}

			if (createSiteParams.getAddress() != null) {
				savedSite.setAddress(createSiteParams.getAddress());
				modified = true;
			}

//			if (createSiteParams.getManagedBy() != null) {
//				savedSite.setManagedBy(createSiteParams.getManagedBy());
//				modified = true;
//			}

			if (createSiteParams.getSiteCategory() != null) {
				savedSite.setSiteCategory(createSiteParams.getSiteCategory());
				modified = true;
			}

			if (createSiteParams.getSitePriority() != null) {
				savedSite.setSitePriority(createSiteParams.getSitePriority());
				modified = true;
			}

			if (createSiteParams.getOnAirDate() != null) {
				savedSite.setOnAirDate(createSiteParams.getOnAirDate());
				modified = true;
			}

			if (createSiteParams.getIsHubSite() != null) {
				savedSite.setHubSite(createSiteParams.getIsHubSite());
				modified = true;
			}

			String parentHubSiteId = createSiteParams.getParentHubSiteId();
			if (parentHubSiteId != null && !parentHubSiteId.isEmpty() ) {
				Site parent = siteService.findByIdAndVersionId(parentHubSiteId, versionId);
				if (parent == null) {
					parent = siteService.findByObjectIdAndVersionId(parentHubSiteId, versionId);
				}
				if (parent == null) {
					throw new NepFault(NepFault.SITE_NOT_FOUND,
							"Parent hub site not found: " + parentHubSiteId + " for version " + versionId);
				}
				if (!Boolean.TRUE.equals(parent.isHubSite())) {
					throw new NepFault(NepFault.MISSING_UPDATE_SITE_META_INFO_PARAMS,
							"Parent site is not marked as a hub site: " + parent.getName());
				}
				savedSite.setParentHubSiteID(parent.getId());
				modified = true;
			}

			if (createSiteParams.getStatus() != null && !createSiteParams.getStatus().trim().isEmpty()) {
				try {
					siteService.editSiteStatus(savedSite.getId(), versionId, createSiteParams.getStatus().trim());
				} catch (Exception e) {
					throw new NepFault(NepFault.NET_STATUS_NOT_FOUND,
							"Failed to update site status '" + createSiteParams.getStatus() + "': " + e.getMessage());
				}
			}

			if (modified) {
				siteService.save(savedSite);
			}

		} catch (NepFault e) {
			return new NepResponse(NepFault.getFormattedErrorCode(e.getErrorCode()), e.getMessage());
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return new NepResponse(NepFault.getFormattedErrorCode(NepFault.NEP_INTERNAL_EXCEPTION), e.getMessage());
		}
		return new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
				NepResponse.SUCCESSFUL_RESPONSE_MESSAGE);
	}

	@Override
	@ToBeImplemented
	public void massiveSiteCreateOrUpdate(List<CreateSiteParams> createSiteParamsList,
			SiteCoordinateSystem siteCoordinateSystem, SessionDetails session) throws NepFault {
//
//		Version version = resolveVersion(session);
//		String versionId = null;
//		versionId = version.getIdVersion();
//		setAuthentication(versionId);
//		String coordinateSystemName = resolveCoordinateSystem(siteCoordinateSystem);
//		error = "";
//
//		try {
//			ImportService importService = nepServices.getImportService();
//			List<Site> sites = convertToListSite(createSiteParamsList, siteCoordinateSystem, versionId);
//			byte[] bytes = nepServices.getApiServiceProvider().getSiteImportCsvSerializedData(NEPBundles.npt, sites,
//					NptConstants.SITE);
//			Attribute[] attributes = importService.getElementAttributes(NptConstants.SITE, NEPBundles.npt,
//					LogicalCategory.ALL);
//			/** SPECIFIC ORDERING TO WEB API CLIENT */
//			for (int i = 0; i < attributes.length; i++) {
//				attributes[i].setCol(i);
//			}
//			/** #################################### */
//			importService.importSite(bytes, attributes, versionId, ",", true, false, coordinateSystemName);
//			showErrorUpdateSiteDetails(error);
//		} catch (NptException e) {
//			log.error(e.getMessage(), e);
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
//		} catch (NptWarning e) {
//			log.error(e.getMessage(), e);
//		} catch (NptRuntimeException e) {
//			log.error(e.getMessage(), e);
//			if (e.getCause() != null && !(e.getCause() instanceof NptWarning))
//				throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
//		}

	}

	private List<Site> convertToListSite(List<CreateSiteParams> params, SiteCoordinateSystem siteCoordinateSystem,
			String versionId) throws NepFault {

		List<Site> sitesList = new ArrayList<>();
		Site site = null;
		String error = "";
		for (CreateSiteParams param : params) {
			if (!param.getSiteId().isEmpty() && !param.getSiteName().isEmpty() && param.getLatitude() != null
					&& param.getLongitude() != null) {
				site = convertSiteParamToSite(param, siteCoordinateSystem,
						UcmdbServiceProvider.getInstance().getNpsZoneService().findByName(param.getCity()), versionId);
				sitesList.add(site);
			} else {
				error = checkParam(param, error);
				if (!error.isEmpty())
					throw new NepFault(NepFault.MISSING_SITE_PARAMS, error);
			}
		}

		return sitesList;
	}

	private Site convertSiteParamToSite(CreateSiteAbstractParams createSiteParams,
			SiteCoordinateSystem siteCoordinateSystem, NpsZone zone, String versionId) throws NepFault {

		String coordinateSystemName = resolveCoordinateSystem(siteCoordinateSystem);
		String coordinateSystemFormat = resolveCoordinateSystemFormat(siteCoordinateSystem);
		boolean isDmsFormat = isDmsFormat(coordinateSystemFormat);
		HashMap<String, Double> locationMap = convertLocation(isDmsFormat, createSiteParams.getLongitude(),
				createSiteParams.getLatitude());
		Double lattitude = locationMap.get("lattitude");
		Double longitude = locationMap.get("longitude");

		if (lattitude == null || longitude == null)
			throw new NepFault(NepFault.UNFORMATED_LONGTITUDE_LATITUDE, "Invalid Latitude/Longitude");

		Site site = new Site();

		site.setObjectId(createSiteParams.getSiteId());
		site.setName(createSiteParams.getSiteName());
		site.setLongitude(longitude);
		site.setLatitude(lattitude);
		site.setHubSite(createSiteParams.getIsHubSite());

		if (UcmdbServiceProvider.getInstance().getVersionService().getSite(versionId,
				createSiteParams.getSiteId()) != null)
			site.setParentHubSiteID(createSiteParams.getParentHubSiteId());
		else
			site.setParentHubSiteID(null);
		site.setAddress(createSiteParams.getAddress());

		if (zone == null)
			throw new NepFault(NepFault.ZONE_NOT_FOUND, "Zone not found");
		site.setZone(zone.getID_NPT());
		site.setSiteCategory(resolveCategory(createSiteParams.getSiteCategory()));
		site.setNetStatus(resolveNetStatus(createSiteParams.getStatus()));
		site.setManagedBy(resolveManagedBy(createSiteParams.getManagedBy()));
		site.setSitePriority(resolveSitePriority(createSiteParams.getSitePriority()));
		site.setOnAirDate(createSiteParams.getOnAirDate());
		site.setCoordinateSystem(coordinateSystemName);

		fixCoordinates(site);

		return site;
	}

	private void fixCoordinates(Site site) {

		if (site.getCoordinateSystem() != null && !site.getCoordinateSystem().trim().isEmpty()) {
			GKPoint gkPoint = getCoordinatesInSystem(site.getLongitude(), site.getLatitude(),
					site.getCoordinateSystem());

			if (gkPoint != null) {
				site.setLongitude(gkPoint.getX());
				site.setLatitude(gkPoint.getY());
			}
		}

	}

	private String[] fillData(Site site) {

		String[] data = new String[16];

		data[0] = site.getObjectId();
		data[1] = site.getName();
		data[2] = site.getLongitude() + "";
		data[3] = site.getLatitude() + "";
		data[4] = site.getAddress();
		data[5] = site.getDemarcationType();
		data[6] = site.getZone() != null ? site.getZone() : "";
//		data[7] = site.getHubSite() + "";//to do
		data[8] = site.getParentHubSiteID();
		data[9] = site.getSiteManagerId();
		data[10] = site.getSitePriority() != null ? site.getSitePriority() : "";
		String date = new SimpleDateFormat("dd.MM.yy", Locale.ENGLISH).format(site.getOnAirDate());
		data[11] = date;
		data[12] = site.getSiteCategory() != null ? site.getSiteCategory() : "";
		data[13] = site.getElementState() + "";
		data[14] = site.getElementNodeId();
		data[15] = site.getSubNetStatus() != null ? site.getSubNetStatus() : "";

		return data;
	}

	private Attribute[] fillSiteStatusAttributes(Attribute[] attributes) {

		attributes[0] = new Attribute("objectId");
		attributes[0].setClazz(String.class);
		attributes[0].setCol(0);
		attributes[1] = new Attribute("statusName");
		attributes[1].setClazz(String.class);
		attributes[1].setCol(1);

		return attributes;
	}

	private byte[] writeSiteStatusIntoFile(List<SiteStatusParams> params) throws NepFault {
		if (params == null || params.isEmpty())
			throw new NepFault(NepFault.MISSING_UPDATE_SITE_STATUS_PARAMS, "Id and status are required !");
		String error = "";
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		BufferedWriter fileWriter = new BufferedWriter(new OutputStreamWriter(baos));
		byte[] bytes = null;

		try {
			fileWriter.append("objectId,statusName");
			fileWriter.append("\n");

			for (SiteStatusParams param : params) {
				if (!param.getId().isEmpty() && !param.getStatusName().isEmpty()) {
					fileWriter.append(param.getId());
					fileWriter.append(",");
					fileWriter.append(param.getStatusName());
					fileWriter.append("\n");
				} else {
					if (param.getStatusName().isEmpty() && !param.getId().isEmpty()) {
						error += String.format("status name is required for id: '%s'", param.getId());
						error += "\n";
					} else if (param.getId().isEmpty() && !param.getStatusName().isEmpty()) {
						error += String.format("Id is required for status: '%s'", param.getStatusName());
						error += "\n";
					} else if (param.getStatusName().isEmpty() && param.getId().isEmpty()) {
						error += String.format("Id and status name are required");
						error += "\n";
					}
				}
			}
			fileWriter.flush();
			fileWriter.close();
			bytes = baos.toByteArray();
		} catch (Exception e) {
			error += NepFault.NEP_INTERNAL_EXCEPTION;
		}
		showErrorUpdateSiteStatus(error);

		return bytes;
	}

	private String checkParam(CreateSiteParams param, String error) {
		int count = 0;

		if (param.getSiteId().isEmpty()) {
			error += "site id,";
			count++;
		}
		if (param.getSiteName().isEmpty()) {
			error += "site name,";
			count++;
		}
		if (param.getLongitude() == null) {
			error += "longtitude,";
			count++;
		}
		if (param.getLatitude() == null) {
			if (count > 0)
				error += " and latitude";
			else
				error += "latitude";
			count++;
		}
		if (count > 1)
			error += " are required !";
		else
			error += " is required !";

		if (count == 0)
			error = "";

		return error;

	}

	private void showErrorUpdateSiteStatus(String error) throws NepFault {
		if (!error.isEmpty())
			throw new NepFault(NepFault.MISSING_UPDATE_SITE_STATUS_PARAMS, error);
	}

	private void showErrorUpdateSiteDetails(String error) throws NepFault {
		if (!error.isEmpty())
			throw new NepFault(NepFault.MISSING_SITE_PARAMS, error);
	}

	private ElementAdditionalInfo convertNepMetaInfoToAddInfo(String versionId, NepMetaInfo nepMetaInfo, Site site) {

		ElementAdditionalInfo addInfo = new ElementAdditionalInfo();

		addInfo.setElementId(site.getID_NPT());
		addInfo.setAttribute(nepMetaInfo.getAttribute());
		addInfo.setValue(nepMetaInfo.getValue());
		addInfo.setCategory(nepMetaInfo.getCategory());
		addInfo.setNote(nepMetaInfo.getNote());
		addInfo.setElementType(ElementType.Site);
		addInfo.setVersionId(versionId);

		return addInfo;
	}

	private SiteCoordinateTO convertSiteToSiteCoordinateTO(Site nepSite) {

		SiteCoordinateTO site = new SiteCoordinateTO();

		if (nepSite != null) {
			site.setSiteId(nepSite.getObjectId());
			site.setSiteName(nepSite.getName());
			site.setSiteType(nepSite.getType());
			site.setZone(nepSite.getZone());
		}

		return site;
	}

	private SiteTO convertSiteToSiteReport(Site nepSite) {

		SiteTO site = new SiteTO();

		if (nepSite != null) {
			site.setId(nepSite.getObjectId());
			site.setName(nepSite.getName());
			site.setLatitude(nepSite.getLatitude());
			site.setLongitude(nepSite.getLongitude());
			site.setAddress(nepSite.getAddress());
			site.setOnAirDate(nepSite.getOnAirDate());
		}

		return site;
	}

	private List<NepMetaInfo> convertAdditionalInfo(Iterable<ElementAdditionalInfo> additionalInfos,
			String siteObjectId) {

		List<NepMetaInfo> infos = new ArrayList<NepMetaInfo>();
		NepMetaInfo info = null;

		if (additionalInfos != null)
			for (ElementAdditionalInfo nepAddInfo : additionalInfos) {
				info = new NepMetaInfo();

				info.setAttribute(nepAddInfo.getAttribute());
				info.setValue(nepAddInfo.getValue());
				info.setCategory(nepAddInfo.getCategory());
				info.setNote(nepAddInfo.getNote());
				info.setObjectType(nepAddInfo.getElementType() != null ? nepAddInfo.getElementType().name() : null);
				info.setObjectId(siteObjectId);
				infos.add(info);
			}

		return infos;
	}

	// convertSiteParamToInvSite: returns InvSite instead of Site
	private InvSite convertSiteParamToInvSite(CreateSiteAbstractParams createSiteParams,
			SiteCoordinateSystem siteCoordinateSystem, NpsZone zone, String versionId) throws NepFault {

		String coordinateSystemName = resolveCoordinateSystem(siteCoordinateSystem);
		String coordinateSystemFormat = resolveCoordinateSystemFormat(siteCoordinateSystem);
		boolean isDmsFormat = isDmsFormat(coordinateSystemFormat);

		HashMap<String, Double> locationMap = convertLocation(isDmsFormat, createSiteParams.getLongitude(),
				createSiteParams.getLatitude());
		Double lattitude = locationMap.get("lattitude");
		Double longitude = locationMap.get("longitude");

		if (lattitude == null || longitude == null)
			throw new NepFault(NepFault.UNFORMATED_LONGTITUDE_LATITUDE, "Invalid Latitude/Longitude");

		InvSite invSite = new InvSite();

		// objectId / name / coords / hub flag
		invSite.setObjectId(createSiteParams.getSiteId());
		invSite.setName(createSiteParams.getSiteName());
		invSite.setLongitude(longitude);
		invSite.setLatitude(lattitude);
		invSite.setHubSite(createSiteParams.getIsHubSite());

		// parent hub site id: keep same logic as before (check existing site)
		if (UcmdbServiceProvider.getInstance().getVersionService().getSite(versionId,
				createSiteParams.getSiteId()) != null) {
			invSite.setParentHubSiteID(createSiteParams.getParentHubSiteId());
		} else {
			invSite.setParentHubSiteID(null);
		}

		invSite.setAddress(createSiteParams.getAddress());

		if (zone == null)
			throw new NepFault(NepFault.ZONE_NOT_FOUND, "Zone not found");

		// set zone via NpsZone helper (InvSite.setZone(NpsZone) exists)
		invSite.setZone(zone);

		invSite.setSiteCategory(resolveCategory(createSiteParams.getSiteCategory()));
		invSite.setNetStatus(resolveNetStatus(createSiteParams.getStatus()));
		invSite.setManagedBy(resolveManagedBy(createSiteParams.getManagedBy()));
		invSite.setSitePriority(resolveSitePriority(createSiteParams.getSitePriority()));
		invSite.setOnAirDate(createSiteParams.getOnAirDate());
		invSite.setCoordinateSystem(coordinateSystemName);

		// transform coordinates if necessary
		fixCoordinates(invSite);

		return invSite;
	}

	@ToBeImplemented
	private String generateSiteIdName(CreateSiteAbstractParams createSiteParams, String versionId, String zoneName)
			throws NepFault {
		String siteIdName = null;
		try {
			NamingRulesParmaters namingRulesParmaters = new NamingRulesParmaters(PossibleNodeType.Site);
			namingRulesParmaters.setNodeTypeName(PossibleNodeType.Site.toString());
			namingRulesParmaters.setZoneName(zoneName);
			siteIdName = null;/*
								 * nepServices.getNetworkService().generateNodeName(namingRulesParmaters,
								 * versionId);
								 */
		} catch (Exception e) {
			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
		}
		return siteIdName;
	}

	private void fixCoordinates(InvSite invSite) {
		if (invSite == null)
			return;

		if (invSite.getCoordinateSystem() != null && !invSite.getCoordinateSystem().trim().isEmpty()) {
			GKPoint gkPoint = getCoordinatesInSystem(invSite.getLongitude(), invSite.getLatitude(),
					invSite.getCoordinateSystem());

			if (gkPoint != null) {
				invSite.setLongitude(gkPoint.getX());
				invSite.setLatitude(gkPoint.getY());
			}
		}
	}

	public GKPoint getCoordinatesInSystem(Double x, Double y, String coordSysName) {

		if (x != null && y != null) {
			GKPoint point = new GKPoint(x, y);
			GKICoordinateSystem srccoordSys = GKCoordSysWarehouse.getGeographicCoordinateSystem(coordSysName);
			if (srccoordSys == null)
				srccoordSys = GKCoordSysWarehouse.getProjectedCoordinateSystem(coordSysName);
			GKICoordinateSystem coorSysDest = null;
			coorSysDest = GKCoordSysWarehouse.getGeographicCoordinateSystem(defaultCoordinateSystemName);
			if (coorSysDest == null)
				coorSysDest = GKCoordSysWarehouse.getProjectedCoordinateSystem(defaultCoordinateSystemName);
			GKICoordinateTransform	 coorTr = GKCoordinateTransformFactory.defaultFactory
					.createFromCoordinateSystems(srccoordSys, coorSysDest);
			coorTr.getMathTransform().transform(point);
			return point;
		}

		return null;
	}

	private String resolveCategory(String categoryName) throws NepFault {

		SiteCategory siteCategory = null;

		if (categoryName != null && !categoryName.isEmpty()) {
			// to be implemented
			siteCategory = UcmdbServiceProvider.getInstance().getSiteCategoryService().findByName(categoryName);
			if (siteCategory == null)
				throw new NepFault(NepFault.SITE_CATEGORY_NOT_FOUND, "Site category not found");
		}

		return siteCategory.getId();
	}

	private String resolveNetStatus(String status) throws NepFault {
		
		if (status == null || status.isEmpty()) {
			throw new NepFault(NepFault.NET_STATUS_NOT_FOUND, "Net Status not found");

		}
			NetStatus data = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
			
			if (data == null)
				throw new NepFault(NepFault.NET_STATUS_NOT_FOUND, "Net Status not found");
			
			NepStatusAttribute nepStatusAttribute =  UcmdbServiceProvider.getInstance()
				.getNepStatusAttributeService().findAnyMatching(QNepStatusAttribute.nepStatusAttribute.elementType
						.eq(PointElementType.Site).and(QNepStatusAttribute.nepStatusAttribute.nepStatus.eq(data.getId()))).stream().findFirst().orElse(null);
						

			if (nepStatusAttribute == null)
				throw new NepFault(NepFault.NET_STATUS_NOT_FOUND, "Net Status not found");
			
			return	nepStatusAttribute.getNepStatus();
		
	}

	private String resolveSitePriority(String priorityName) throws NepFault {
		String sitePriority = null;
		if (priorityName != null && !priorityName.isEmpty()) {
			sitePriority = UcmdbServiceProvider.getInstance().getSitePriorityService().findByNameAsString(priorityName);

			if (sitePriority == null)
				throw new NepFault(NepFault.SITE_PRIORITY_NOT_FOUND, "Site priority not found");
		}

		return sitePriority;
	}

	private String resolveManagedBy(String managedBy) throws NepFault {

		String siteManager = null;

		if (managedBy != null && !managedBy.isEmpty()) {
			siteManager = UcmdbServiceProvider.getInstance().getSiteManagerService().getSiteManagerByName(managedBy);

			if (siteManager == null)
				throw new NepFault(NepFault.SITE_MANAGER_NOT_FOUND, "Site Manager not found");
		}

		return siteManager;
	}

	private Site resolveSite(String siteObjectId, String versionId) throws NepFault {

		Site site = null;

		if (siteObjectId == null || siteObjectId.isEmpty())
			throw new NepFault(NepFault.SITE_ID_IS_REQUIRED, "Site id is required");

		siteObjectId = NptUtils.trimAll(siteObjectId);
		if (siteObjectId.isEmpty())
			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Site Object Id cannot be empty or space");

		site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(siteObjectId, versionId);

		if (site == null)
			throw new NepFault(NepFault.SITE_NOT_FOUND, String.format("Site not found: '%s'", siteObjectId));

		return site;
	}

	@ToBeImplemented
	private List<SiteInventoryTO> convertToSiteInventoryList(List<TelecomNodeBean> nodes, String versionId) {

		VersionService versionService = UcmdbServiceProvider.getInstance().getVersionService();
		UcmdbServiceProvider.getInstance().getPhysicalConfigurationService().fillTelPhInfo(nodes, versionId);

		List<SiteInventoryTO> siteInventoryList = new ArrayList<SiteInventoryTO>();

		for (TelecomNodeBean<?> telNode : nodes) {
			String objectName = telNode.getNptName();
			String objectId = telNode.getObjectId();
			Site site = UcmdbServiceProvider.getInstance().getSiteService()
					.loadById(telNode.getSite());
			String parentSiteObjectId = site.getNptName();
			String zoneOfParentSite = site.getZone();
			String model = telNode.getCatalogType();
			String hubSiteId = site.getParentHubSiteID();
			Site hubSite = null;

			if (hubSiteId != null)
				hubSite = versionService.getSite(versionId, hubSiteId);

			String hubSiteObjectId = hubSite == null ? null : hubSite.getObjectId();

			Map<String, NodeSlot> slots = new HashMap<String, NodeSlot>();
			
//			TelecomNodePhyInfo nodePhyInfo = telNode.getTelPhyInfo();
//			get cabinet and shelf and slot board and node 
//			if (nodePhyInfo != null) {
//				for (NodeSlot s : nodePhyInfo.getNodeSlots().values()) {
			for (NodeSlot s :UcmdbServiceProvider.getInstance().getNodeSlotService().findAnyMatching(QNodeSlot.nodeSlot.nodeId.eq(telNode.getID_NPT()))) {
				Integer shelfIndex = UcmdbServiceProvider.getInstance().getNodeShelfService()
					    .findAnyMatching(QShelfType.shelfType.id.eq(s.getShelf()))
					    .stream()
					    .findFirst()
					    .map(NodeShelf::getShelfIndex)
					    .orElse(null);
				
					if (s.getSlotIndex() != null)
						slots.put(s.getSlotIndex() + "-" + shelfIndex.toString() + "-" + s.getCabinetIndex(), s);
				}
			  List<NodeInterface> nodePhyInfo = UcmdbServiceProvider.getInstance().getNodeInterfaceService().findNodeInterfaces(telNode.getID_NPT(),telNode.getVersionId());

				for (NodeInterface nodeInterface : nodePhyInfo) {
					NodeBoard board = UcmdbServiceProvider.getInstance().getNodeBoardService()
							.findAnyMatching(QNodeBoard.nodeBoard.id.eq(nodeInterface.getNodeBoardId()))
							.stream()
							.findFirst()
							.orElse(null);
					
					NodeSlot slot = UcmdbServiceProvider.getInstance().getNodeSlotService()
							.findAnyMatching(QNodeSlot.nodeSlot.id.eq(board.getSlotId()))
							.stream()
							.findFirst()
							.orElse(null);
					
					NodeShelf shelf = UcmdbServiceProvider.getInstance().getNodeShelfService()
							.findAnyMatching(QNodeShelf.nodeShelf.id.eq(slot.getShelf()))
							.stream()
							.findFirst()
							.orElse(null);
					
					NodeCabinet nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
							.findAnyMatching(QNodeCabinet.nodeCabinet.id.eq(shelf.getCabinet()))
							.stream()
							.findFirst()
							.orElse(null);
					String protectionBoardKey = null;
                    	if (board.getProtectionBoardId() != null) {
					    protectionBoardKey = UcmdbServiceProvider.getInstance()
					        .getNodeBoardService()
					        .findAnyMatching(QNodeBoard.nodeBoard.id.eq(board.getProtectionBoardId()))
					        .stream()
					        .findFirst()
					        .map(node -> node.getId())
					        .orElse(null);
					}
					
                    	String mergedBoardKey = null;

                    	if (board.getMergedBoardId() != null) {
                    	    mergedBoardKey = UcmdbServiceProvider.getInstance()
                    	        .getNodeBoardService()
                    	        .findAnyMatching(QNodeBoard.nodeBoard.id.eq(board.getMergedBoardId()))
                    	        .stream()
                    	        .findFirst()
    					        .map(node -> node.getId())
                    	        .orElse(null);
                    	}

                    	String xpicBoardKey = null;

                    	if (board.getXpicBoardId() != null) {
                    	    xpicBoardKey = UcmdbServiceProvider.getInstance()
                    	        .getNodeBoardService()
                    	        .findAnyMatching(QNodeBoard.nodeBoard.id.eq(board.getXpicBoardId()))
                    	        .stream()
                    	        .findFirst()
    					        .map(node -> node.getId())

                    	        .orElse(null);
                    	}

					String key = slot + "-" + shelf + "-" + nodeCabinet;
					String terminalId = board.getTerminalId();
					String farEndId = board.getFarEndId();
					String boardCaption = board.getCaption() == null ? null
							: board.getCaption().toString().replace(",", " ");

					SiteInventoryTO siteInventory = new SiteInventoryTO();
					siteInventory.setObjectId(objectId);
					siteInventory.setNodeType(telNode.getNeType() != null ? telNode.getNeType().name() : null);
					siteInventory.setObjectName(objectName);
					siteInventory.setModel(model);
					siteInventory.setParentSite(parentSiteObjectId);
					siteInventory.setZone(zoneOfParentSite);
					siteInventory.setHubSite(hubSiteObjectId);
					siteInventory.setCabinet(nodeCabinet != null ? nodeCabinet.getCabinetIndex() : 0);
					
//					siteInventory.setCabinetType(nodeCabinet != null && nodeCabinet.getCabinetType() != null
//							? UcmdbServiceProvider.getInstance().getCabinetTypeService().loadById(nodeCabinet.getCabinetType()).getCabinetTypeCode() 
//							: null);
					siteInventory
							.setCabinetManufacturer(nodeCabinet != null ? nodeCabinet.getManufacturerName() : null);
					siteInventory.setCabinetManufacturingDate(
							nodeCabinet != null &&  nodeCabinet.getManufacturingDate() != null ? Date.from(nodeCabinet.getManufacturingDate().toInstant(ZoneOffset.UTC)) : null);
					
					siteInventory.setCabinetPartNumber(nodeCabinet != null ? nodeCabinet.getPartNumber() : null);
					siteInventory.setCabinetSN(nodeCabinet != null ? nodeCabinet.getSerialNumber() : null);
					siteInventory.setDescription(nodeCabinet != null ? nodeCabinet.getDescription() : null);
					siteInventory.setCabinetIssueNumber(nodeCabinet != null ? nodeCabinet.getIssueNumber() + "" : null);
					siteInventory.setShelf(shelf != null ? shelf.getShelfIndex() : 0);
//					siteInventory.setShelfType(
//							shelf != null && shelf.getShelfType() != null ? 
//								UcmdbServiceProvider.getInstance().getShelfTypeService()
//								.loadById(shelf.getShelfType()).getCaption() : null);
					siteInventory.setRuIndex(shelf != null ? shelf.getShelfIndex() : 0);
					siteInventory.setShelfManufacturer(shelf != null ? shelf.getManufacturerName() : null);
					siteInventory.setBoardManufacturingDate(shelf != null && shelf.getManufacturingDate()!= null ?
							Date.from(shelf.getManufacturingDate().toInstant(ZoneOffset.UTC)) : null);
					siteInventory.setShelfSN(shelf != null ? shelf.getSerialNumber() : null);
					siteInventory.setShelfDescription(shelf != null ? shelf.getDescription() : null);
					siteInventory.setShelfIssueNumber(shelf != null ? shelf.getIssueNumber() + "" : null);
					siteInventory.setSlot(slot != null ? slot.getSlotIndex() : null);
					siteInventory.setIndexOnSlot(board != null ? board.getBoardIndexOnSlot() : null);
					siteInventory.setBoardType(board != null ? board.getBoardTypeCode() : null);
					siteInventory.setMergedBoard(mergedBoardKey);
					siteInventory.setProtecionboard(protectionBoardKey);
					siteInventory.setTerminalId(terminalId);
					siteInventory.setFarEndId(farEndId);
					siteInventory.setCaption(boardCaption);
					siteInventory.setBoardModel(board != null ? board.getModel() : null);
					siteInventory.setBoardManufacturer(board != null ? board.getManufacturerName() : null);
					siteInventory.setBoardManufacturingDate(
						    board != null && board.getManufacturingDate() != null
						        ? Date.from(board.getManufacturingDate().toInstant(ZoneOffset.UTC))
						        : null
						);
					siteInventory.setBoardPartNumber(board != null ? board.getPartNumber() : null);
					siteInventory.setBoardSerialNumber(board != null ? board.getBoardSerialNumber() : null);
					siteInventory.setDescription(board != null ? board.getDescription() : null);
					siteInventory.setXpicBoard(xpicBoardKey);
					siteInventory.setStatus(
							board != null && board.getNetStatus() != null ? board.getNetStatus() : null);
					siteInventoryList.add(siteInventory);
				}
//			}
		}

		return siteInventoryList;
	}

	// Code copied from the report need to be enhanced in the future
	private List<SiteComponentTO> convertSiteToSiteComponents(Collection<TelecomNodeBean> nodes,
			Collection<PassiveNode> passiveNodeOnSite, Collection<NptObject<?>> elements) {

		QBsc qBsc = QBsc.bsc;

		List<SiteComponentTO> siteComponentsList = new ArrayList<SiteComponentTO>();
		if (!nodes.isEmpty() || !passiveNodeOnSite.isEmpty() || !elements.isEmpty())
			for (TelecomNodeBean node : nodes) {
				String parent = null;
				SiteComponentTO siteComponent = new SiteComponentTO();

				siteComponent.setNodeId(node.getObjectId());
				siteComponent.setNodeName(node.getNptName());
				siteComponent.setNodeModel(node.getCatalogType());
				siteComponent.setNodeTypeModel(node.getCatalogType());
				siteComponent.setNodeType(node.getActualNeType());
				if (node instanceof Bsc) {
					Bsc bsc = (Bsc) node;
					if (bsc.getMsc() != null && !bsc.getMsc().isEmpty())
						parent = UcmdbServiceProvider.getInstance().getBscService().loadById(bsc.getMsc()).getName();
					if (bsc.getSgsn() != null && !bsc.getMsc().isEmpty()) {
						if (parent == null)
							parent = UcmdbServiceProvider.getInstance().getSgsnService().loadById(bsc.getSgsn())
									.getName();
						else
							parent += ", " + UcmdbServiceProvider.getInstance().getSgsnService().loadById(bsc.getSgsn())
									.getName();
					}
				} else if (node instanceof Rnc) {
					Rnc rnc = (Rnc) node;
					if (rnc.getMsc() != null && !rnc.getMsc().isEmpty())
						parent = UcmdbServiceProvider.getInstance().getBscService().loadById(rnc.getMsc()).getName();
					if (rnc.getSgsn() != null && !rnc.getSgsn().isEmpty()) {
						if (parent == null)
							parent = UcmdbServiceProvider.getInstance().getSgsnService().loadById(rnc.getSgsn())
									.getName();
						else
							parent += ", " + UcmdbServiceProvider.getInstance().getSgsnService().loadById(rnc.getSgsn())
									.getName();
					}
				} // else if (node.getParentTelecomComponent() != null)
//					parent = node.getParentTelecomComponent().getNptName();

				String siteId = node.getSite();
				this.populateSiteComponentFromSiteId(siteComponent, siteId);
				siteComponent.setParentNode(parent);
				siteComponent.setNepStatus(
						node.getNetStatus() != null && !node.getNetStatus().isEmpty() ? node.getNetStatus() : null);
				siteComponent.setManufacturer(node.getManufacturer() != null ? node.getManufacturer().name() : null);

				siteComponentsList.add(siteComponent);
			}

		for (PassiveNode nodeBean : passiveNodeOnSite) {
			SiteComponentTO siteComponent = new SiteComponentTO();
			siteComponent.setNodeName(nodeBean.getName());

			if (nodeBean.getCatalog() != null && nodeBean.getCatalog().isEmpty()) {
//				No CatalogService in UCMDB project
//			Catalog catalog = UcmdbServiceProvider.getInstance().getCatalogService().loadById(nodeBean.getCatalog());
//			siteComponent.setNodeId(nodeBean.getCatalog() != null ? nodeBean.getCatalog().getName() : null);
//			siteComponent.setNodeModel(nodeBean.getCatalog() != null ? nodeBean.getCatalog().getName() : null);
//			siteComponent.setNodeType(nodeBean.getCatalog() != null
//						? nodeBean.getCatalog().getCategory() != null ? nodeBean.getCatalog().getCategory().toString()
//								: null
//						: null);
//			siteComponent.setNepStatus(nodeBean.getCatalog() != null && nodeBean.getCatalog().getManufacturer() != null
//						&& nodeBean.getCatalog().getManufacturer().getNetStatus() != null
//								? nodeBean.getCatalog().getManufacturer().getNetStatus().getName()
//								: null);
//			siteComponent
//						.setManufacturer(nodeBean.getCatalog() != null && nodeBean.getCatalog().getManufacturer() != null
//								? nodeBean.getCatalog().getManufacturer().getName()
//								: null);	
				siteComponent.setNodeId(nodeBean.getCatalog());
				siteComponent.setNodeModel(nodeBean.getCatalog());
			}

			String siteId = nodeBean.getSite();
			this.populateSiteComponentFromSiteId(siteComponent, siteId);
			siteComponent.setNepStatus(
					nodeBean.getNetStatus() != null && !nodeBean.getNetStatus().isEmpty() ? nodeBean.getNetStatus()
							: null);

			siteComponentsList.add(siteComponent);

		}

		for (NptObject<?> element : elements) {
			SiteComponentTO siteComponent = new SiteComponentTO();
			siteComponent.setNodeName(element.getNptName());

			if (element instanceof Repeater) {
				Repeater reporterBean = (Repeater) element;

				siteComponent.setNodeId(reporterBean.getObjectId());
				siteComponent.setNodeType(PossibleNodeType.Repeater.toString());

				String siteId = reporterBean.getSite();
				this.populateSiteComponentFromSiteId(siteComponent, siteId);
				siteComponent.setNepStatus(reporterBean.getNetStatus() != null && !reporterBean.getNetStatus().isEmpty()
						? reporterBean.getNetStatus()
						: null);

			}
			if (element instanceof AntennaArm) {
				AntennaArm antennaArmBean = (AntennaArm) element;

				siteComponent.setNodeId(antennaArmBean.getObjectId());
				siteComponent.setNodeType(PossibleNodeType.AntennaArm.toString());
				String siteId = antennaArmBean.getSite();
				this.populateSiteComponentFromSiteId(siteComponent, siteId);
				siteComponent
						.setNepStatus(antennaArmBean.getNetStatus() != null && !antennaArmBean.getNetStatus().isEmpty()
								? antennaArmBean.getNetStatus()
								: null);

			}
			if (element instanceof RadioAntenna) {
				RadioAntenna radioAntennaBean = (RadioAntenna) element;
				siteComponent.setNodeId(radioAntennaBean.getObjectId());
				siteComponent.setNodeType(PossibleNodeType.RadioAntenna.toString());
				String siteId = radioAntennaBean.getSite();
				this.populateSiteComponentFromSiteId(siteComponent, siteId);
				siteComponent.setNepStatus(
						radioAntennaBean.getNetStatus() != null && !radioAntennaBean.getNetStatus().isEmpty()
								? radioAntennaBean.getNetStatus()
								: null);

			}

			if (element instanceof AntennaSupport) {
				AntennaSupport antennaSupport = (AntennaSupport) element;

				siteComponent.setNodeId(antennaSupport.getObjectId());
				siteComponent.setNodeType(PossibleNodeType.AntennaSupport.toString());

				String siteId = antennaSupport.getSite();
				this.populateSiteComponentFromSiteId(siteComponent, siteId);
				siteComponent
						.setNepStatus(antennaSupport.getNetStatus() != null && !antennaSupport.getNetStatus().isEmpty()
								? antennaSupport.getNetStatus()
								: null);

			}

			if (element instanceof Combiner) {
				Combiner combinerBean = (Combiner) element;

				siteComponent.setNodeId(combinerBean.getObjectId());
				siteComponent.setNodeType(PossibleNodeType.Combiner.toString());
				String siteId = combinerBean.getSite();
				this.populateSiteComponentFromSiteId(siteComponent, siteId);
				siteComponent.setNepStatus(combinerBean.getNetStatus() != null && !combinerBean.getNetStatus().isEmpty()
						? combinerBean.getNetStatus()
						: null);

			}
			if (element instanceof Splitter) {
				Splitter splitterBean = (Splitter) element;

				siteComponent.setNodeId(splitterBean.getObjectId());
				siteComponent.setNodeType(PossibleNodeType.Splitter.toString());
				String siteId = splitterBean.getSite();
				this.populateSiteComponentFromSiteId(siteComponent, siteId);
				siteComponent.setNepStatus(splitterBean.getNetStatus() != null && !splitterBean.getNetStatus().isEmpty()
						? splitterBean.getNetStatus()
						: null);

			}
			if (element instanceof Feeder) {
				Feeder feederBean = (Feeder) element;

				siteComponent.setNodeId(feederBean.getObjectId());
				siteComponent.setNodeType(PossibleNodeType.Feeder.toString());
				String siteId = feederBean.getSite();
				this.populateSiteComponentFromSiteId(siteComponent, siteId);
				siteComponent.setNepStatus(feederBean.getNetStatus() != null && !feederBean.getNetStatus().isEmpty()
						? feederBean.getNetStatus()
						: null);

			}
			if (element instanceof Jumper) {
				Jumper jumperBean = (Jumper) element;

				siteComponent.setNodeId(jumperBean.getObjectId());
				siteComponent.setNodeType(PossibleNodeType.Jumper.toString());
				String siteId = jumperBean.getSite();
				this.populateSiteComponentFromSiteId(siteComponent, siteId);
				siteComponent.setNepStatus(jumperBean.getNetStatus() != null && !jumperBean.getNetStatus().isEmpty()
						? jumperBean.getNetStatus()
						: null);

			}
			if (element instanceof Tma) {

				Tma tmaBean = (Tma) element;

				siteComponent.setNodeId(tmaBean.getObjectId());
				siteComponent.setNodeType(PossibleNodeType.TMA.toString());
				String siteId = tmaBean.getSite();
				this.populateSiteComponentFromSiteId(siteComponent, siteId);
				siteComponent.setNepStatus(
						tmaBean.getNetStatus() != null && !tmaBean.getNetStatus().isEmpty() ? tmaBean.getNetStatus()
								: null);

			}

			if (element instanceof Tmb) {

				Tmb tmbBean = (Tmb) element;
				siteComponent.setNodeId(tmbBean.getObjectId());
				siteComponent.setNodeType(PossibleNodeType.TMB.toString());
				String siteId = tmbBean.getSite();
				this.populateSiteComponentFromSiteId(siteComponent, siteId);
				siteComponent.setNepStatus(
						tmbBean.getNetStatus() != null && !tmbBean.getNetStatus().isEmpty() ? tmbBean.getNetStatus()
								: null);

			}

			siteComponentsList.add(siteComponent);
		}

		return siteComponentsList;
	}

	private void checkCreateSiteInput(CreateSiteAbstractParams param) throws NepFault {
		String error = "";

		int count = 0;

		if (param.getSiteName() == null || param.getSiteName().isEmpty()) {
			error += "Site Name";
			count++;
		}

		if (param.getLongitude() == null || param.getLongitude().isEmpty()) {
			error += "Longtitude ";
			count++;
		}
		if (param.getLatitude() == null || param.getLatitude().isEmpty()) {
			error += "Latitude ";
			count++;
		}
		if (param instanceof CreateSiteParams) {
			CreateSiteParams createSiteParams = (CreateSiteParams) param;
			if (createSiteParams.getCity() == null || createSiteParams.getCity().isEmpty()) {
				error += "City ";
				count++;
			}
		}
		if (param instanceof CreateSiteExtendedParams) {
			CreateSiteExtendedParams createSiteExtendedParams = (CreateSiteExtendedParams) param;
			if (createSiteExtendedParams.getCityDisplayName() == null
					|| createSiteExtendedParams.getCityDisplayName().isEmpty()) {
				error += "City Display Name ";
				count++;
			}
			if (createSiteExtendedParams.getWillayah() == null || createSiteExtendedParams.getWillayah().isEmpty()) {
				error += "Willayah ";
				count++;
			}
		}

		if (count > 1)
			error += " are required !";
		else
			error += " is required !";

		if (count == 0)
			error = "";

		if (!error.isEmpty())
			throw new NepFault(NepFault.MISSING_SITE_PARAMS, error);
	}

	private void checkUpdateStatusParams(SiteStatusParams siteStatusParams) throws NepFault {

		if (siteStatusParams == null)
			throw new NepFault(NepFault.MISSING_UPDATE_SITE_STATUS_PARAMS, "siteStatusParams is missing");

		if (siteStatusParams.getId() == null || siteStatusParams.getId().isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Site Id must be filled");

		siteStatusParams.setId(NptUtils.trimAll(siteStatusParams.getId()));
		if (siteStatusParams.getId().isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Site Id cannot be empty or space");

		if (siteStatusParams.getStatusName() == null || siteStatusParams.getStatusName().isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Status Name must be filled");

		siteStatusParams.setStatusName(NptUtils.trimAll(siteStatusParams.getStatusName()));
		if (siteStatusParams.getStatusName().isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Status Name cannot be empty or space");

	}

	private void checkSiteCoordinateParams(SiteCoordinateParams siteCoordinateParam) throws NepFault {

		if (siteCoordinateParam == null)
			throw new NepFault(NepFault.MISSING_COORDINATE_SITE_PARAMS, "Latitude and longtitude are required !");

		else {
			String params = "";
			int count = 0;

			if (siteCoordinateParam.getLattitude() == null) {
				count++;
				params += "Latitude ";
			}

			if (siteCoordinateParam.getLongitude() == null) {
				count++;
				params += "longtitude ";
			}

			if (count > 1)
				params += " are required !";
			else
				params += " is required !";

			if (count > 0)
				throw new NepFault(NepFault.MISSING_COORDINATE_SITE_PARAMS, params);
		}
	}

	private void checkUpdateSiteMetaInfo(NepMetaInfo nepMetaInfo) throws NepFault {

		if (nepMetaInfo == null)
			throw new NepFault(NepFault.MISSING_UPDATE_SITE_STATUS_PARAMS, "Object id and attribute are required !");

		else {
			String params = "";
			int count = 0;

			if (nepMetaInfo.getObjectId().isEmpty()) {
				count++;
				params += "Object id ";
			}

			if (nepMetaInfo.getAttribute().isEmpty()) {
				count++;
				params += "attribute ";
			}

			if (count > 1)
				params += " are required !";
			else
				params += " is required !";

			if (count > 0)
				throw new NepFault(NepFault.MISSING_UPDATE_SITE_STATUS_PARAMS, params);
		}
	}

	private Site prepareData(Site site, CreateSiteParams createSiteParams, SiteCoordinateSystem siteCoordinateSystem,
			String versionId) throws NepFault {

		String coordinateSystemName = "";

		if (siteCoordinateSystem.getCo_ordinateSystem_name() != null
				&& !siteCoordinateSystem.getCo_ordinateSystem_name().isEmpty())
			coordinateSystemName = resolveCoordinateSystem(siteCoordinateSystem);
		else
			coordinateSystemName = site.getCoordinateSystem();

		String coordinateSystemFormat = "";

		if (siteCoordinateSystem.getCo_ordinateSystem_format() != null
				&& !siteCoordinateSystem.getCo_ordinateSystem_format().isEmpty())
			coordinateSystemFormat = resolveCoordinateSystemFormat(siteCoordinateSystem);
		else
			coordinateSystemFormat = "dd";

		boolean isDmsFormat = isDmsFormat(coordinateSystemFormat);

		if (createSiteParams.getLongitude() != null && !createSiteParams.getLongitude().isEmpty()
				&& createSiteParams.getLatitude() != null && !createSiteParams.getLatitude().isEmpty()) {
			HashMap<String, Double> locationMap = convertLocation(isDmsFormat, createSiteParams.getLongitude(),
					createSiteParams.getLatitude());
			Double lattitude = locationMap.get("lattitude");
			Double longitude = locationMap.get("longitude");

			if (lattitude == null || longitude == null)
				throw new NepFault(NepFault.UNFORMATED_LONGTITUDE_LATITUDE, "Invalid Latitude/Longitude");

			site.setLongitude(longitude);
			site.setLatitude(lattitude);
		}
		site.setCoordinateSystem(coordinateSystemName);

		if (createSiteParams.getAddress() != null && !createSiteParams.getAddress().isEmpty())
			site.setAddress(createSiteParams.getAddress());

		if (createSiteParams.getOnAirDate() != null)
			site.setOnAirDate(createSiteParams.getOnAirDate());

		if (createSiteParams.getIsHubSite() != null)
			site.setHubSite(createSiteParams.getIsHubSite());

//		if (nepServices.getVersionService().getSiteByObjectId(versionId, createSiteParams.getParentHubSiteId()) != null)
//			site.setParentHubSiteID(createSiteParams.getParentHubSiteId());
		else
			site.setParentHubSiteID(null);

		if (createSiteParams.getManagedBy() != null && !createSiteParams.getManagedBy().isEmpty())
			site.setManagedBy(resolveManagedBy(createSiteParams.getManagedBy()));

		if (createSiteParams.getSiteCategory() != null && !createSiteParams.getSiteCategory().isEmpty())
			site.setSiteCategory(resolveCategory(createSiteParams.getSiteCategory()));

		if (createSiteParams.getSiteId() != null && !createSiteParams.getSiteId().isEmpty())
			site.setObjectId(createSiteParams.getSiteId());

		if (createSiteParams.getSiteName() != null && !createSiteParams.getSiteName().isEmpty())
			site.setName(createSiteParams.getSiteName());

		if (createSiteParams.getSitePriority() != null && !createSiteParams.getSitePriority().isEmpty())
			site.setSitePriority(resolveSitePriority(createSiteParams.getSitePriority()));

		if (createSiteParams.getStatus() != null && !createSiteParams.getStatus().isEmpty())
			site.setNetStatus(resolveNetStatus(createSiteParams.getStatus()));

		if (createSiteParams.getCity() != null && !createSiteParams.getCity().isEmpty()) {
			NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService()
					.findByName(createSiteParams.getCity());

			if (zone == null)
				throw new NepFault(NepFault.ZONE_NOT_FOUND, "Zone not found");

		site.setZone(zone.getId());

		return site;

		}
		return null ;
	}

	@Override
	@ToBeImplemented(comment = "getSitesBySearchInputParams is not implemented in SiteService")
	public List<SiteTO> retrieveSite(SiteSearchParam siteSearchParam,
			List<CustomizedAttributeFilterInput> customizedAttributeInputs, SiteCoordinateSystem siteCoordinateSystem,
			SessionDetails session) throws NepFault {
		List<SiteTO> result = new ArrayList<>();
		List<CustomizedAttributeSearchInput> customAttrSearchInput = new ArrayList<>();
		Double longitude = null;
		Double lattitude = null;

		try {
			Version version = resolveVersion(session);
			String versionId = null;
			versionId = version.getIdVersion();
//			setAuthentication(versionId);
			if (checkIfEmptyInput(siteSearchParam, customizedAttributeInputs))
				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Please Provide at least one input!");

			if (((siteSearchParam.getLongitude() != null && !siteSearchParam.getLongitude().isEmpty())
					|| (siteSearchParam.getLatitude() != null && !siteSearchParam.getLatitude().isEmpty()))
					&& (siteCoordinateSystem == null || siteCoordinateSystem.getCo_ordinateSystem_format() == null
							|| siteCoordinateSystem.getCo_ordinateSystem_format().isEmpty()
							|| siteCoordinateSystem.getCo_ordinateSystem_name() == null
							|| siteCoordinateSystem.getCo_ordinateSystem_name().isEmpty()))
				throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "Coordinate system is missing");

			if (siteCoordinateSystem != null && siteCoordinateSystem.getCo_ordinateSystem_name() != null
					&& !siteCoordinateSystem.getCo_ordinateSystem_name().isEmpty()
					&& siteCoordinateSystem.getCo_ordinateSystem_format() != null
					&& !siteCoordinateSystem.getCo_ordinateSystem_format().isEmpty()
					&& ((siteSearchParam.getLongitude() != null && !siteSearchParam.getLongitude().isEmpty())
							|| (siteSearchParam.getLatitude() != null && !siteSearchParam.getLatitude().isEmpty()))) {
				String coordinateSystemFormat = resolveCoordinateSystemFormat(siteCoordinateSystem);
				boolean isDmsFormat = isDmsFormat(coordinateSystemFormat);
				HashMap<String, Double> locationMap = convertLocation(isDmsFormat, siteSearchParam.getLongitude(),
						siteSearchParam.getLatitude());
				longitude = locationMap.get("longitude");
				lattitude = locationMap.get("lattitude");
			}

			SiteSearchInput siteSearchInput = new SiteSearchInput(siteSearchParam.getId(), siteSearchParam.getName(),
					longitude, lattitude, siteSearchParam.getAddress(), siteSearchParam.getCity(),
					siteSearchParam.getWillayah(), siteSearchParam.getGovernorate(), siteSearchParam.getCountry(),
					siteSearchParam.getIsHubSite(), siteSearchParam.getParentHubSiteId(),
					new HashSet<>(NptUtils.removeEmptyNullValues(siteSearchParam.getManagedBy())),
					new HashSet<>(NptUtils.removeEmptyNullValues(siteSearchParam.getSitePriority())),
					siteSearchParam.getInsertDate(), siteSearchParam.getUpdateDate(), siteSearchParam.getOnAirDate(),
					new HashSet<>(NptUtils.removeEmptyNullValues(siteSearchParam.getSiteCategory())),
					new HashSet<>(NptUtils.removeEmptyNullValues(siteSearchParam.getStatus())));
			if (customizedAttributeInputs != null && !customizedAttributeInputs.isEmpty()) {
				for (CustomizedAttributeFilterInput input : customizedAttributeInputs) {
					if (input == null || input.getKey() == null || input.getKey().isEmpty() || input.getValue() == null
							|| input.getValue().isEmpty())
						continue;
					customAttrSearchInput.add(new CustomizedAttributeSearchInput(input.getKey(), input.getValue()));
				}
			}

			List<SiteSearchResult> searchResults = UcmdbServiceProvider.getInstance().getSiteService()
					.getSitesBySearchInputParams(versionId, siteSearchInput, customAttrSearchInput);
			for (SiteSearchResult siteSearchResult : searchResults) {
				result.add(new SiteTO(siteSearchResult.getObjectId(), siteSearchResult.getName(),
						siteSearchResult.getLongitude(), siteSearchResult.getLatitude(), siteSearchResult.getAddress(),
						siteSearchResult.getCity(), siteSearchResult.getWillayah(), siteSearchResult.getGovernorate(),
						siteSearchResult.getCountry(), siteSearchResult.getIsHubSite(),
						siteSearchResult.getParentHubSiteId(), siteSearchResult.getManagedBy(),
						siteSearchResult.getSitePriority(), siteSearchResult.getInsertDate(),
						siteSearchResult.getUpdateDate(), siteSearchResult.getOnAirDate(),
						siteSearchResult.getSiteCategory(), siteSearchResult.getStatus()));
			}
			if (result.isEmpty()) {
				throw new NepFault(NepFault.NE_NOT_FOUND, "No such Site found");
			}
		} catch (NepFault e) {
			log.error(e.getMessage());
			throw new NepFault(e.getErrorCode(), e.getMessage());
		} catch (UcmdbException e) {
			throw new NepFault(I18nManager.getTextParam("general.exception.missing.input", "No Input param is entered!"));
		}

		return result;
	}

	private Boolean checkIfEmptyInput(SiteSearchParam siteSearchParam,
			List<CustomizedAttributeFilterInput> customizedAttributeInputs) throws NepFault {
		if (siteSearchParam == null || (siteSearchParam.getAddress() == null || siteSearchParam.getAddress().isEmpty())
				&& (siteSearchParam.getOnAirDate() == null)
				&& (siteSearchParam.getManagedBy() == null || siteSearchParam.getManagedBy().isEmpty()
						|| siteSearchParam.getManagedBy().size() == 0
						|| siteSearchParam.getManagedBy().iterator().next().isEmpty())
				&& (siteSearchParam.getCity() == null || siteSearchParam.getCity().isEmpty())
				&& (siteSearchParam.getCountry() == null || siteSearchParam.getCountry().isEmpty())
				&& (siteSearchParam.getSiteCategory() == null || siteSearchParam.getSiteCategory().isEmpty()
						|| siteSearchParam.getSiteCategory().size() == 0
						|| siteSearchParam.getSiteCategory().iterator().next().isEmpty())
				&& (siteSearchParam.getInsertDate() == null) && (siteSearchParam.getUpdateDate() == null)
				&& (siteSearchParam.getGovernorate() == null || siteSearchParam.getGovernorate().isEmpty())
				&& (siteSearchParam.getIsHubSite() == null)
				&& (siteSearchParam.getParentHubSiteId() == null || siteSearchParam.getParentHubSiteId().isEmpty())
				&& (siteSearchParam.getLatitude() == null || siteSearchParam.getLatitude().isEmpty())
				&& (siteSearchParam.getLongitude() == null || siteSearchParam.getLongitude().isEmpty())
				&& (siteSearchParam.getName() == null || siteSearchParam.getName().isEmpty())
				&& (siteSearchParam.getSitePriority() == null || siteSearchParam.getSitePriority().isEmpty()
						|| siteSearchParam.getSitePriority().size() == 0
						|| siteSearchParam.getSitePriority().iterator().next().isEmpty())
				&& (siteSearchParam.getWillayah() == null || siteSearchParam.getWillayah().isEmpty())
				&& (siteSearchParam.getStatus() == null || siteSearchParam.getStatus().isEmpty()
						|| siteSearchParam.getStatus().size() == 0
						|| siteSearchParam.getStatus().iterator().next().isEmpty())
				&& (siteSearchParam.getId() == null || siteSearchParam.getId().isEmpty())
				&& (customizedAttributeInputs == null || customizedAttributeInputs.isEmpty()
						|| customizedAttributeInputs.get(0) == null || customizedAttributeInputs.get(0).getKey() == null
						|| customizedAttributeInputs.get(0).getKey().isEmpty())) {
			return true;
		}
		return false;
	}

	@Override
	@ToBeImplemented
	public List<LocationTO> getSitesMasterDB(SiteFilteringInput siteFiltiringInput, SessionDetails session)
			throws NepFault {

//		Version version = resolveVersion(session);
////		setAuthentication(version.getID_NPT());
//
//		try {
//
//			SiteConsumerInput siteConsumerInput = new SiteConsumerInput();
//			siteConsumerInput.setLocationId(siteFiltiringInput.getLocationId());
//			siteConsumerInput.setCity(siteFiltiringInput.getCity());
//			siteConsumerInput.setStatus(siteFiltiringInput.getStatus());
//			siteConsumerInput.setParentRnc(siteFiltiringInput.getParentRnc());
//			siteConsumerInput.setParentBsc(siteFiltiringInput.getParentBsc());
//			siteConsumerInput.setExchangeName(siteFiltiringInput.getExchangeName());
//			siteConsumerInput.setNeType(siteConsumerInput.getNeType());
//			if (siteFiltiringInput.getCustomizedAttributeFilters() != null) {
//				CustomizedAttributeFilter filter = new CustomizedAttributeFilter();
//				filter.setKey(siteFiltiringInput.getCustomizedAttributeFilters().getKey());
//				filter.setValue(siteFiltiringInput.getCustomizedAttributeFilters().getValue());
//				siteConsumerInput.setCustomizedAttributeFilters(filter);
//			}
//
//			Collection<SiteContext> sites = nepServices.getApiServiceProvider().getFilteredSites(siteConsumerInput,
//					version.getID_NPT());
//
//			return sites.stream().map(siteContext -> convertSiteToLocation(siteContext)).collect(Collectors.toList());
//
//		} catch (Exception e) {
//			log.warn(e.getMessage());
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
//		}
		return null;
	}

	// SiteContext should be imported

//	private LocationTO convertSiteToLocation(SiteContext siteContext) {
//
//		Site site = siteContext.getSite();
//
//		LocationTO locationTO = new LocationTO();
//
//		locationTO.setLocation_id(site.getObjectId());
//		locationTO.setLocation_name(site.getName());
//		locationTO.setLongitude(site.getLongitude());
//		locationTO.setLatitude(site.getLatitude());
//		locationTO.setSite_type(site.getType());
//		locationTO.setStatus(site.getNetStatus() != null ? site.getNetStatus().getName() : "");
//		locationTO.setCity(site.getZoneName());
//		locationTO.setInsertDate(site.getInsertdate());
//		locationTO.setCountry("OMAN");
//
//		Set<String> availableTechnologies = new HashSet<>();
//		Set<String> parentBscs = new HashSet<>();
//		Set<String> parentRnc = new HashSet<>();
//
//		if (siteContext.getNodesOnSite() != null)
//			for (TelecomNodeBean<?> node : siteContext.getNodesOnSite()) {
//				if (node instanceof Bts) {
//					if (node.getParentTelecomComponent() != null)
//						parentBscs.add(node.getParentTelecomComponent().getObjectId());
//				}
//
//				if (node instanceof NodeB) {
//					if (node.getParentTelecomComponent() != null)
//						parentRnc.add(node.getParentTelecomComponent().getObjectId());
//				}
//
//				availableTechnologies.add(getTechnology(node));
//
//			}
//
//		locationTO.setTechnology_equipment_type(
//				availableTechnologies.stream().filter(tech -> !tech.isEmpty()).collect(Collectors.joining("/")));
//
//		Map<String, String> additionalMap = siteContext.getInfos().stream().filter(info -> info.getValue() != null)
//				.collect(Collectors.toMap(ElementAdditionalInfo::getAttribute, ElementAdditionalInfo::getValue,
//						(key1, key2) -> key2));
//
//		locationTO.setExchange_name(additionalMap.get("EXCHANGE_NAME"));
//		locationTO.setNew_site_name(additionalMap.get("NEW_SITE_NAME"));
//		locationTO.setRnc_bsc(getBscRnc(parentBscs, parentRnc));
//
//		locationTO.setGovernorates(siteContext.getL2Area() != null ? siteContext.getL2Area().getAreaName() : null);
//		locationTO.setWilayah(siteContext.getL1Area() != null ? siteContext.getL1Area().getAreaName() : null);
//		return locationTO;
//
//	}

	private String getBscRnc(Set<String> parentBscs, Set<String> parentRnc) {

		String bscs = parentBscs.stream().collect(Collectors.joining("/"));
		String rncs = parentRnc.stream().collect(Collectors.joining("/"));

		return !bscs.isEmpty() ? bscs + "/" + rncs : rncs;
	}

	private String getTechnology(TelecomNodeBean<?> node) {

		if (node instanceof Bts)
			return "2G";

		if (node instanceof NodeB)
			return "3G";

		if (node instanceof ENodeB)
			return "4G";

		if (node instanceof Router)
			return "IP";

		if (node instanceof CoreElement)
			return "Core";

		if (node instanceof MultiTechnologyAccess)
			return "FIX";

		if (node instanceof MDU)
			return "FIX";

		if (node instanceof Adm)
			return "SDH";

		if (node instanceof Wdm)
			return "WDM";

		if (node instanceof Idu)
			return "MW";

		if (node instanceof Hss)
			return "Core";

//		if (node instanceof DXX) //DXX should be imported
//			return "DXX";

		if (node instanceof AtmSwitch)
			return "ATM";

		return "";

	}

	@Override
	@ToBeImplemented
	public List<ImpactedServiceTO> getServicesImpactedByResourceFailure(String elementType, String elementId,
			String neType, String subElementId, SessionDetails session) throws NepFault {

//		Version version = resolveVersion(session);
//		checkParamsImpactByResourceFailure(elementType, elementId, neType);
//		PossibleNodeType nodeType = null;
//		if (elementType.equals(SITE))
//			nodeType = PossibleNodeType.Site;
//		else if (elementType.equals(TRANSMISSIONLINK))
//			nodeType = PossibleNodeType.trlink;
//		else
//			nodeType = resolveType(neType);
//
//		String eltType = resolveElementType(elementType);
//		List<ImpactedServiceTO> result = new ArrayList<>();
//
//		List<CustomImpactAnalysisUtilsInput> routerImpactAnalysisUtilsInputs = new ArrayList<>();
//		try {
//			NeIdType neIdMatchingType = NeIdType.fromStringForImpactAnalysis(nodeMatchingType);
//			ElementFailureImpactAnalysisDP trafficFailureResult = nepServices.getApiServiceProvider()
//					.getServicesImpactedByResourceFailure(eltType, elementId, nodeType.name(), subElementId,
//							version.getID_NPT(), neIdMatchingType);
//
//			if (trafficFailureResult != null) {
//				Map<String, Map<String, FailureLevel>> failureMap = getFailureMap(elementType, trafficFailureResult);
//				Map<String, TelecomNodeBean<?>> sourceNodesMap = trafficFailureResult.getServiceDependentNEs();
//				Map<String, TelecomNodeBean<?>> destinationNodesMap = trafficFailureResult.getAffectedDestinationNode();
//				for (String elementNptId : failureMap.keySet()) {
//					String failedRessourcesName = getFailedElementName(elementNptId, elementType, version.getID_NPT(),
//							trafficFailureResult);
//					for (String pieceId : failureMap.get(elementNptId).keySet()) {
//						TelecomNodeBean<?> piece = trafficFailureResult.getTrafficPerDimNode().get(pieceId);
//
//						ImpactedServiceTO impactedServiceTO = convertPieceToImpactedTO(piece,
//								failureMap.get(elementNptId).get(pieceId), failedRessourcesName,
//								elementType.equalsIgnoreCase(NE) ? neType : elementType, sourceNodesMap,
//								destinationNodesMap);
//						result.add(impactedServiceTO);
//					}
//
//				}
//			}
//			if (PossibleNodeType.Router.equals(nodeType))
//				routerImpactAnalysisUtilsInputs
//						.add(new CustomImpactAnalysisUtilsInput(nodeType, elementId, version.getID_NPT()));
//			appendCustomImpactAnalysisUtilsOutput(result, routerImpactAnalysisUtilsInputs, version.getID_NPT(),
//					neIdMatchingType);
//
//		} catch (NptException e) {
//			log.error(e.getMessage(), e);
//			if (e.getCat() != null && Category.MISSING_NODE.toString().equals(e.getCat().toString()))
//				throw new NepFault(NepFault.ELEMENT_FAILURE_NOT_FOUND, e.getMessage());
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "NEP Internal Exception...");
//		} catch (NptWarning e) {
//			log.error(e.getMessage(), e);
//		}
//		return result;
		return null;
	}

	@Override
	@ToBeImplemented
	public List<TopologyBasedImpactedNeTO> getTopologyBasedResourcesImpactedByResourceFailure(String elementType,
			String elementId, String neType, String subElementId, SessionDetails session) throws NepFault {
//		Version version = resolveVersion(session);
//		checkParamsImpactByResourceFailure(elementType, elementId, neType);
//		PossibleNodeType nodeType = null;
//		if (elementType.equals(SITE))
//			nodeType = PossibleNodeType.Site;
//		else if (elementType.equals(TRANSMISSIONLINK))
//			nodeType = PossibleNodeType.trlink;
//		else
//			nodeType = resolveType(neType);
//		String eltType = resolveElementType(elementType);
//		List<TopologyBasedImpactedNeTO> result = new ArrayList<>();
//
//		try {
//			ElementFailureImpactAnalysisResult failureResult = nepServices.getApiServiceProvider()
//					.getTopologyBasedResourcesImpactedByResourceFailure(eltType, elementId, nodeType.name(),
//							subElementId, version.getIdVersion(),
//							NeIdType.fromStringForImpactAnalysis(nodeMatchingType));
//
//			for (FailedNe failedNe : failureResult.getFailedNes()) {
//				TopologyBasedImpactedNeTO impactedNeTO = new TopologyBasedImpactedNeTO();
//				NepRiaRequestResult node = failedNe.getNe();
//				if (node != null) {
//					impactedNeTO.setNeType(node.getNeType());
//					impactedNeTO.setNeName(node.getNeName());
//					impactedNeTO.setNeModel(node.getNeModel());
//					impactedNeTO.setSiteName(node.getSiteName());
//					impactedNeTO.setStatus(
//							failedNe.getFailureStatus() != null ? failedNe.getFailureStatus().toString() : null);
//					FailedNeResource failedNeResource = failureResult.getFailedNesResourceById(node.getElementId());
//					if (failedNeResource != null) {
//						impactedNeTO.setResourceName(failedNeResource.getResourceName());
//						impactedNeTO.setResourceType(failedNeResource.getResourceType());
//					}
//					result.add(impactedNeTO);
//				}
//			}
//
//		} catch (NptException e) {
//			log.error(e.getMessage(), e);
//			if (e.getCat() != null && Category.MISSING_NODE.toString().equals(e.getCat().toString()))
//				throw new NepFault(NepFault.ELEMENT_FAILURE_NOT_FOUND, e.getMessage());
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "NEP Internal Exception...");
//		} catch (NptWarning e) {
//			log.error(e.getMessage(), e);
//		}
//		return result;
		return null;
	}

	@Override
	@ToBeImplemented
	public List<ImpactedNeTO> getServiceDependencyResourcesImpactedByResourceFailure(String elementType,
			String elementId, String neType, String subElementId, SessionDetails session) throws NepFault {
//		Version version = resolveVersion(session);
//		checkParamsImpactByResourceFailure(elementType, elementId, neType);
//		PossibleNodeType nodeType = resolveType(neType);
//		String eltType = resolveElementType(elementType);
//
//		List<ImpactedNeTO> result = new ArrayList<>();
//
//		try {
//			ElementFailureImpactAnalysisDP trafficFailureResult = nepServices.getApiServiceProvider()
//					.getServicesImpactedByResourceFailure(eltType, elementId, nodeType.name(), subElementId,
//							version.getID_NPT(), NeIdType.fromStringForImpactAnalysis(nodeMatchingType));
//
//			for (String nodeId : trafficFailureResult.getServiceDependentNEs().keySet()) {
//
//				ImpactedNeTO impactedNeTO = getImpactedTelecomNodeTO(nodeId, version.getID_NPT());
//				if (impactedNeTO != null)
//					result.add(impactedNeTO);
//			}
//
//		} catch (NptException e) {
//			log.error(e.getMessage(), e);
//			if (e.getCat() != null && Category.MISSING_NODE.toString().equals(e.getCat().toString()))
//				throw new NepFault(NepFault.ELEMENT_FAILURE_NOT_FOUND, e.getMessage());
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "NEP Internal Exception...");
//		} catch (NptWarning e) {
//			log.error(e.getMessage(), e);
//		}
//		return result;
		return null;
	}

	@Override
	@ToBeImplemented
	public List<ImpactedServiceTO> getServicesImpactedByMultipleResourcesFailure(
			List<ImpactAnalysisElement> failingRessources, SessionDetails session) throws NepFault {

//		Version version = resolveVersion(session);
//
//		if (failingRessources == null || failingRessources.isEmpty())
//			throw new NepFault(NepFault.MISSING_NE_PARAMS, "failingRessources is required");
//
//		List<FailedElement> input = new ArrayList<>();
//
//		List<ImpactedServiceTO> result = new ArrayList<>();
//		List<CustomImpactAnalysisUtilsInput> routerImpactAnalysisUtilsInputs = new ArrayList<>();
//
//		for (ImpactAnalysisElement element : failingRessources) {
//			if (!element.getElementId().isEmpty() && !element.getElementType().isEmpty()
//					&& !element.getNeType().isEmpty())
//				input.add(getFailedElement(element.getNeType(), element.getElementId(), element.getElementType(),
//						element.getSubElementId()));
//			if (PossibleNodeType.Router.toString().equalsIgnoreCase(element.getNeType())) {
//				routerImpactAnalysisUtilsInputs.add(new CustomImpactAnalysisUtilsInput(PossibleNodeType.Router,
//						element.getElementId(), version.getID_NPT()));
//			}
//		}
//		ElementFailureImpactAnalysisDP trafficFailureResult;
//
//		try {
//			NeIdType neIdMatchingType = NeIdType.fromStringForImpactAnalysis(nodeMatchingType);
//			trafficFailureResult = nepServices.getApiServiceProvider()
//					.getServicesImpactedByMultipleResourcesFailure(input, version.getID_NPT(), neIdMatchingType);
//
//			if (trafficFailureResult != null) {
//				getImpactedServices(SITE, trafficFailureResult, result, version.getID_NPT());
//				getImpactedServices(NE, trafficFailureResult, result, version.getID_NPT());
//				getImpactedServices(BOARD, trafficFailureResult, result, version.getID_NPT());
//				getImpactedServices(NODEINTERFACE, trafficFailureResult, result, version.getID_NPT());
//				getImpactedServices(TRANSMISSIONLINK, trafficFailureResult, result, version.getID_NPT());
//
//			}
//			appendCustomImpactAnalysisUtilsOutput(result, routerImpactAnalysisUtilsInputs, version.getID_NPT(),
//					neIdMatchingType);
//		} catch (NptException e) {
//			log.error(e.getMessage(), e);
//			if (e.getCat() != null && Category.MISSING_NODE.toString().equals(e.getCat().toString()))
//				throw new NepFault(NepFault.ELEMENT_FAILURE_NOT_FOUND, e.getMessage());
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "NEP Internal Exception...");
//		} catch (NptWarning e) {
//			log.error(e.getMessage(), e);
//		}
//
//		return result;
		return null;
	}

//	private void appendCustomImpactAnalysisUtilsOutput(List<ImpactedServiceTO> result,
//			List<CustomImpactAnalysisUtilsInput> routerImpactAnalysisUtilsInputs, String versionId,
//			NeIdType neIdMatchingType) {
//		try {
//			if (result != null && routerImpactAnalysisUtilsInputs != null
//					&& !routerImpactAnalysisUtilsInputs.isEmpty()) {
//				List<CustomImpactAnalysisUtilsOutput> customImpactAnalysisUtilsOutputs = nepServices
//						.getApiServiceProvider().getCustomImpactAnalysisUtilsOutputOutput(versionId,
//								routerImpactAnalysisUtilsInputs, neIdMatchingType);
//				if (customImpactAnalysisUtilsOutputs != null) {
//					for (CustomImpactAnalysisUtilsOutput customImpactAnalysisUtilsOutput : customImpactAnalysisUtilsOutputs) {
//						ImpactedServiceTO impactedServiceTO = new ImpactedServiceTO();
//						impactedServiceTO.setCustomerName(customImpactAnalysisUtilsOutput.getCustomerName());
//						impactedServiceTO.setCustomerEmail(customImpactAnalysisUtilsOutput.getCustomerEmail());
//						impactedServiceTO.getServiceAcount().add(customImpactAnalysisUtilsOutput.getServiceAcount());
//						impactedServiceTO
//								.setReferenceResourceType(customImpactAnalysisUtilsOutput.getReferenceResourceType());
//						impactedServiceTO.setRefResourceName(customImpactAnalysisUtilsOutput.getRefResourceName());
//						impactedServiceTO.setFailureStatus(customImpactAnalysisUtilsOutput.getFailureStatus());
//						result.add(impactedServiceTO);
//					}
//				}
//			}
//		} catch (Exception e) {
//			log.error("Error while appendCustomImpactAnalysisUtilsOutput " + e.getMessage(), e);
//		}
//	}

	@Override
	@ToBeImplemented
	public List<RcaBasedTopologyTO> getTopologyBasedRCA(List<ImpactAnalysisElement> failingRessources, double tolerance,
			SessionDetails session) throws NepFault {

//		Version version = resolveVersion(session);
//
//		checkParamsGetTopologyBasedRca(failingRessources);
//
//		List<FailedElement> input = new ArrayList<>();
//
//		for (ImpactAnalysisElement element : failingRessources) {
//			if (!element.getElementId().isEmpty() && !element.getElementType().isEmpty()
//					&& !element.getNeType().isEmpty())
//				input.add(getFailedElement(element.getNeType(), element.getElementId(), element.getElementType(),
//						element.getSubElementId()));
//
//		}
//
//		TrafficFailureImpactAnalysisResult obj = null;
//		try {
//			obj = nepServices.getApiServiceProvider().getTopologyBasedRCA(input, tolerance, version.getId(),
//					NeIdType.fromStringForImpactAnalysis(nodeMatchingType));
//
//		} catch (NptException e) {
//			log.error(e.getMessage(), e);
//			if (e.getCat() != null && Category.MISSING_NODE.toString().equals(e.getCat().toString()))
//				throw new NepFault(NepFault.ELEMENT_FAILURE_NOT_FOUND, e.getMessage());
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "NEP Internal Exception...");
//		} catch (NptWarning e) {
//			log.error(e.getMessage(), e);
//		}
//
//		return convertTrafficToRcaBasedTopologyTO(obj);
		return null;
	}

//	private List<RcaBasedTopologyTO> convertTrafficToRcaBasedTopologyTO(
//			TrafficFailureImpactAnalysisResult trafficResult) throws NepFault {
//
//		List<RcaBasedTopologyTO> rcaBasedTopologyList = new ArrayList<>();
//		if (trafficResult == null)
//			throw new NepFault(NepFault.ELEMENT_FAILURE_NOT_FOUND, "Element failure not found !");
//
//		String globalFailureLevel = getFailureLevel(trafficResult);
//		String globalReason = null;
//
//		if (SITE.equals(globalFailureLevel)) {
//			TrafficFailureRcaGroup group = trafficResult.getSiteGroups().values().stream().findAny().orElse(null);
//			globalReason = getFailureReason(globalFailureLevel, group, trafficResult);
//			RcaBasedTopologyTO rcaBasedTopologyTO = getRcaBasedTolologyTO(globalReason, group, trafficResult,
//					globalFailureLevel);
//			rcaBasedTopologyList.add(rcaBasedTopologyTO);
//
//		} else if (globalFailureLevel != null) {
//			TrafficFailureRcaGroup group = trafficResult.getGroups().values().stream().findAny().orElse(null);
//			globalReason = getFailureReason(globalFailureLevel, group, trafficResult);
//			RcaBasedTopologyTO rcaBasedTopologyTO = getRcaBasedTolologyTO(globalReason, group, trafficResult,
//					globalFailureLevel);
//			rcaBasedTopologyList.add(rcaBasedTopologyTO);
//		} else if (globalFailureLevel == null) {
//			for (TrafficFailureRcaGroup group : trafficResult.getGroups().values()) {
//
//				String failureLevel = getFailureLevelForGroup(group);
//				String reason = getFailureReason(failureLevel, group, trafficResult);
//				RcaBasedTopologyTO rcaBasedTopologyTO = getRcaBasedTolologyTO(reason, group, trafficResult,
//						globalFailureLevel);
//
//				rcaBasedTopologyList.add(rcaBasedTopologyTO);
//			}
//		}
//
//		return rcaBasedTopologyList;
//	}

//	private RcaBasedTopologyTO getRcaBasedTolologyTO(String reason, TrafficFailureRcaGroup group,
//			TrafficFailureImpactAnalysisResult trafficResult, String failureLevel) {
//		RcaBasedTopologyTO rcaBasedTopologyTO = new RcaBasedTopologyTO();
//		Map<String, TelecomNodeBean<?>> sourceNodesMap = new HashMap<>();
//		Map<String, TelecomNodeBean<?>> destinationNodesMap = new HashMap<>();
//
//		rcaBasedTopologyTO.setFailureLevel(failureLevel);
//		rcaBasedTopologyTO.setMainReason(reason);
//		rcaBasedTopologyTO.setGroupId("Group" + group.getGroupIndex());
//		rcaBasedTopologyTO.setImpactedServiceTOs(new ArrayList<>());
//
//		for (RouteBean routeBean : group.getPiecesById().values()) {
//			sourceNodesMap.put(routeBean.getFirstNode().getID_NPT(), routeBean.getFirstNode());
//			destinationNodesMap.put(routeBean.getLastNode().getID_NPT(), routeBean.getLastNode());
//		}
//
//		for (String pieceId : trafficResult.getPiecePerId().keySet()) {
//			TelecomNodeBean<?> piece = trafficResult.getPiecePerId().get(pieceId);
//			if (piece != null) {
//				rcaBasedTopologyTO.getImpactedServiceTOs().add(convertPieceToImpactedTO(piece, null, null, null,
//						trafficResult.getAllNodes(), trafficResult.getAllNodes()));
//			}
//		}
//
//		return rcaBasedTopologyTO;
//	}

//	private String getFailureReason(String failureLevel, TrafficFailureRcaGroup group,
//			TrafficFailureImpactAnalysisResult trafficResult) {
//		if (SITE.equals(failureLevel)) {
//			return getSiteReason(group, trafficResult);
//		}
//
//		if (NE.equals(failureLevel)) {
//			return getNEReason(group, trafficResult);
//		}
//
//		if (TRANSMISSIONLINK.equals(failureLevel)) {
//			return getLinkReason(group, trafficResult);
//		}
//
//		if (BOARD.equals(failureLevel)) {
//			return getBoardReason(group, trafficResult);
//		}
//
//		return null;
//	}

//	private String getFailureLevel(TrafficFailureImpactAnalysisResult trafficResult) {
//		if (trafficResult.getSiteGroups().size() == 1) {
//			if (trafficResult.getGroups().values().size() == 1) {
//				TrafficFailureRcaGroup trafficGroup = trafficResult.getGroups().values().stream().findAny().get();
//				if (trafficGroup.getCommonBoards().size() == 1) {
//
//					if (trafficGroup.getCommonLinks().size() == 1) {
//						return TRANSMISSIONLINK;
//					}
//					return BOARD;
//
//				}
//
//				return NE;
//
//			}
//
//			return SITE;
//		}
//
//		return null;
//	}

//	private String getFailureLevelForGroup(TrafficFailureRcaGroup trafficGroup) {
//
//		if (trafficGroup.getCommonLinks().size() == 1)
//			return TRANSMISSIONLINK;
//
//		if (trafficGroup.getCommonBoards().size() == 1)
//			return BOARD;
//
//		return NE;
//	}

//	private String getSiteReason(TrafficFailureRcaGroup group, TrafficFailureImpactAnalysisResult trafficResult) {
//
//		if (group != null) {
//			LightNptObject siteReason = group.getCommonSites().values().stream().findAny().orElse(null);
//
//			if (siteReason != null) {
//				Site site = trafficResult.getAllSites().get(siteReason.getID_NPT());
//				return site.getName() + "/" + site.getObjectId();
//			}
//		}
//
//		return null;
//
//	}

//	private String getBoardReason(TrafficFailureRcaGroup group, TrafficFailureImpactAnalysisResult trafficResult) {
//
//		if (trafficResult != null && group != null) {
//			String boardReason = group.getCommonBoards().stream().findFirst().orElse(null);
//			if (boardReason != null) {
//				BoardBean boardBean = trafficResult.getAllBoards().get(boardReason);
//				if (boardBean != null) {
//					TelecomNodeBean<?> node = boardBean.getNode();
//					if (node != null) {
//						return node.getNeType() + "/" + node.getNptName() + "/"
//								+ boardBean.getKey().replaceAll("_", "/");
//					}
//				}
//			}
//		}
//		return null;
//	}

//	private String getLinkReason(TrafficFailureRcaGroup group, TrafficFailureImpactAnalysisResult trafficResult) {
//
//		if (group != null) {
//			LightTransmissionLink linkReason = group.getCommonLinks().values().stream().findFirst().orElse(null);
//			if (linkReason != null) {
//				TransmissionLink link = trafficResult.getAllLinks().get(linkReason.getID_NPT());
//				if (link != null) {
//					return link.getNode1().getNptName() + "/" + link.getNodeInterface1().getKey() + "/"
//							+ link.getNode2().getNptName() + "/" + link.getNodeInterface2().getKey();
//				}
//			}
//
//		}
//		return null;
//	}

//	private String getNEReason(TrafficFailureRcaGroup group, TrafficFailureImpactAnalysisResult trafficResult) {
//		if (group != null) {
//			LightNptObject neReason = group.getCommonNodes().values().stream().findFirst().orElse(null);
//			if (neReason != null) {
//				TelecomNodeBean<?> ne = trafficResult.getAllNodes().get(neReason.getID_NPT());
//				if (ne != null) {
//					return ne.getNeType() + "/" + ne.getNptName();
//				}
//			}
//
//		}
//		return null;
//	}

//	private Map<String, Map<String, FailureLevel>> getFailureMap(String elementType,
//			ElementFailureImpactAnalysisDP trafficFailureResult) {
//		if (elementType.equals(SITE))
//			return trafficFailureResult.getAffectedTrafficsBySiteFailure();
//		else if (elementType.equals(TRANSMISSIONLINK))
//			return trafficFailureResult.getAffectedTrafficsByTrLinkFailure();
//		else if (elementType.equals(BOARD))
//			return trafficFailureResult.getAffectedTrafficsByBoardFailure();
//		else if (elementType.equals(NODEINTERFACE))
//			return trafficFailureResult.getAffectedTrafficsByNodeInterfaceFailure();
//		else if (elementType.equals(NE))
//			return trafficFailureResult.getAffectedTrafficsByNEFailure();
//		else
//			return null;
//	}

//	private void getImpactedServices(String elementType, ElementFailureImpactAnalysisDP trafficFailureResult,
//			List<ImpactedServiceTO> result, String versionId) {
//
//		Map<String, Map<String, FailureLevel>> failureMap = getFailureMap(elementType, trafficFailureResult);
//		for (String elementNptId : failureMap.keySet()) {
//			String failedRessourcesName = getFailedElementName(elementNptId, elementType, versionId,
//					trafficFailureResult);
//			for (String pieceId : failureMap.get(elementNptId).keySet()) {
//				TelecomNodeBean<?> piece = trafficFailureResult.getTrafficPerDimNode().get(pieceId);
//
//				ImpactedServiceTO impactedServiceTO = convertPieceToImpactedTO(piece,
//						failureMap.get(elementNptId).get(pieceId), failedRessourcesName, elementType,
//						trafficFailureResult.getServiceDependentNEs(),
//						trafficFailureResult.getAffectedDestinationNode());
//				result.add(impactedServiceTO);
//			}
//
//		}
//
//	}

//	private String getFailedElementName(String elementNptId, String elementType, String versionId,
//			ElementFailureImpactAnalysisDP trafficFailureResult) {
//
//		if (elementType.equalsIgnoreCase(SITE)) {
//			NDSite site = trafficFailureResult.getFailedSites().get(elementNptId);
//			if (site != null)
//				return site.getName();
//		}
//
//		if (elementType.equalsIgnoreCase(NE)) {
//			NDNode node = trafficFailureResult.getFailedNodes().get(elementNptId);
//			if (node != null)
//				return node.getName();
//		}
//
//		if (elementType.equalsIgnoreCase(BOARD)) {
//			NDBoard board = trafficFailureResult.getFailedBoards().get(elementNptId);
//			if (board != null)
//				return board.getNodeName() + " " + board.getNodeType() + " : " + board.getKey();
//		}
//
//		if (elementType.equalsIgnoreCase(TRANSMISSIONLINK)) {
//			NDLink link = trafficFailureResult.getFailedLinks().get(elementNptId);
//			if (link != null)
//				return link.getName();
//		}
//
//		if (elementType.equalsIgnoreCase(NODEINTERFACE)) {
//			NDNodeInterface nodeInterface = trafficFailureResult.getFailedNodeInterface().get(elementNptId);
//			if (nodeInterface != null)
//				return nodeInterface.getNodeType() + " " + nodeInterface.getNodeName() + " : "
//						+ nodeInterface.getPortCaption();
//
//		}
//
//		return null;
//		throw new MethodNotImplementedException("getFailedElementName method is not implemented in NepApiServiceImpl");

//	}

	private ImpactedServiceTO convertPieceToImpactedTO(TelecomNodeBean<?> piece, FailureLevel failureLevel,
			String elementName, String elemenType, Map<String, TelecomNodeBean<?>> sourceNodesMap,
			Map<String, TelecomNodeBean<?>> destinationNodesMap) {
//		ImpactedServiceTO result = getImpactedServiceTO(failureLevel, elementName, elemenType);
//
//		if (piece instanceof Rsvp)
//			return convertRsvpToImpactedTO((Rsvp) piece, result, sourceNodesMap, destinationNodesMap);
//		if (piece instanceof Circuit)
//			return convertCircuitToImpactedTO((Circuit) piece, result, sourceNodesMap, destinationNodesMap);
//		if (piece instanceof CircuitTraffic)
//			return convertCircuitTrafficToImpactedTO((CircuitTraffic) piece, result, sourceNodesMap,
//					destinationNodesMap);
//		if (piece instanceof BtsPiece)
//			return convertBtsPieceToImpactedTO((BtsPiece) piece, result, sourceNodesMap, destinationNodesMap);
//		return null;
		return null;
	}

	private ImpactedServiceTO getImpactedServiceTO(FailureLevel failureLevel, String elementName, String elemenType) {
		ImpactedServiceTO result = new ImpactedServiceTO();
		result.setRefResourceName(elementName);
		result.setReferenceResourceType(elemenType);
		result.setFailureStatus(failureLevel != null ? failureLevel.toString() : null);
		return result;
	}

	private ImpactedServiceTO convertRsvpToImpactedTO(Rsvp piece, ImpactedServiceTO result,
			Map<String, TelecomNodeBean<?>> sourceNodesMap, Map<String, TelecomNodeBean<?>> destinationNodesMap) {
//		Rsvp rsvpBean = (Rsvp) piece;
//
//		TelecomNodeBean<?> sourceNode = null;
//		TelecomNodeBean<?> destinationNode = null;
//		if (rsvpBean.getRouter() != null) {
//			sourceNode = sourceNodesMap
//					.get(rsvpBean.getRouter().getId());/*
//														 * nepServices.getVersionService().getTelecomNode(piece.
//														 * getVersionId(), rsvpBean.getRouter().getId());
//														 */
//			if (sourceNode != null) {
//				result.setServiceSourceSiteName(sourceNode.getSite() != null ? sourceNode.getSite().getName() : "");
//				result.setServiceSourceNodeName(sourceNode.getNptName());
//				_initCustomerAndServiceAccount(result, sourceNode);
//
//			}
//		}
//
//		RsvpDestination rsvpDestination = rsvpBean.getDestination();
//
//		if (rsvpDestination != null) {
//			if (rsvpDestination.getRouter() != null) {
//				destinationNode = destinationNodesMap.get(
//						rsvpDestination.getRouter().getId());/*
//																 * nepServices.getVersionService().getTelecomNode(piece.
//																 * getVersionId(), rsvpDestination.getRouter().getId());
//																 */
//				if (destinationNode != null) {
//					result.setServiceDestinationSiteName(
//							destinationNode.getSite() != null ? destinationNode.getSite().getName() : null);
//					result.setServiceDestinationNodeName(destinationNode.getNptName());
//				}
//			}
//		}
//		if (sourceNode != null && destinationNode != null) {
//			ServiceType serviceType = ImpactAnalysisFailureUtils.getServiceType(sourceNode, destinationNode);
//			result.setServiceType(serviceType != null ? serviceType.toString() : null);
//		}
//
//		return result;
		return null;
	}

	private ImpactedServiceTO convertCircuitToImpactedTO(Circuit piece, ImpactedServiceTO result,
			Map<String, TelecomNodeBean<?>> sourceNodesMap, Map<String, TelecomNodeBean<?>> destinationNodesMap) {

//		TelecomNodeBean<?> sourceNode = sourceNodesMap
//				.get(piece.getNodeId());/*
//										 * nepServices.getVersionService().getTelecomNode(piece.getVersionId(),
//										 * piece.getNodeId());
//										 */
//		result.setServiceId(ImpactAnalysisFailureUtils.getFormatedServiceId(piece.getName()));
//
//		TelecomNodeBean<?> destinationNode = null;
//
//		if (sourceNode != null) {
//			result.setServiceSourceSiteName(sourceNode.getSite() != null ? sourceNode.getSite().getName() : null);
//			result.setServiceSourceNodeName(sourceNode.getNptName());
//			_initCustomerAndServiceAccount(result, sourceNode);
//		}
//
//		CircuitTrafficDestination circuitDestination = piece.getDestination();
//
//		if (circuitDestination != null) {
//			destinationNode = destinationNodesMap
//					.get(circuitDestination.getNodeId());/*
//															 * nepServices.getVersionService().getTelecomNode(piece.
//															 * getVersionId(), circuitDestination.getNodeId());
//															 */
//
//			if (destinationNode != null) {
//				result.setServiceDestinationSiteName(
//						destinationNode.getSite() != null ? destinationNode.getSite().getName() : null);
//				result.setServiceDestinationNodeName(destinationNode != null ? destinationNode.getNptName() : null);
//			}
//
//		}
//		if (sourceNode != null && destinationNode != null) {
//			ServiceType serviceType = ImpactAnalysisFailureUtils.getServiceType(sourceNode, destinationNode);
//			result.setServiceType(serviceType != null ? serviceType.toString() : null);
//		}
//
//		return result;
		return null;
	}

	private ImpactedServiceTO convertCircuitTrafficToImpactedTO(CircuitTraffic piece, ImpactedServiceTO result,
			Map<String, TelecomNodeBean<?>> sourceNodesMap, Map<String, TelecomNodeBean<?>> destinationNodesMap) {
		TelecomNodeBean<?> sourceNode = sourceNodesMap
				.get(piece.getNodeId());/*
										 * nepServices.getVersionService().getTelecomNode(piece.getVersionId(),
										 * piece.getNodeId());
										 */
//		result.setServiceId(ImpactAnalysisFailureUtils.getFormatedServiceId(piece.getName()));
//
//		TelecomNodeBean<?> destinationNode = null;
//		if (sourceNode != null) {
//			result.setServiceSourceSiteName(sourceNode.getSite() != null ? sourceNode.getSite().getName() : null);
//			result.setServiceSourceNodeName(sourceNode.getNptName());
//			_initCustomerAndServiceAccount(result, sourceNode);
//
//		}
//
//		CircuitTrafficDestination circuitDestination = piece.getDestination();
//
//		if (circuitDestination != null) {
//			destinationNode = destinationNodesMap
//					.get(circuitDestination.getNodeId());/*
//															 * nepServices.getVersionService().getTelecomNode(piece.
//															 * getVersionId(), circuitDestination.getNodeId());
//															 */
//
//			if (destinationNode != null) {
//				result.setServiceDestinationSiteName(
//						destinationNode.getSite() != null ? destinationNode.getSite().getName() : null);
//				result.setServiceDestinationNodeName(destinationNode != null ? destinationNode.getNptName() : null);
//			}
//
//		}
//		if (sourceNode != null && destinationNode != null) {
//			ServiceType serviceType = ImpactAnalysisFailureUtils.getServiceType(sourceNode, destinationNode);
//			result.setServiceType(serviceType != null ? serviceType.toString() : null);
//		}
//
//		return result;
		return null;
	}

//	private ImpactedServiceTO convertBtsPieceToImpactedTO(BtsPiece piece, ImpactedServiceTO result,
//			Map<String, TelecomNodeBean<?>> sourceNodesMap, Map<String, TelecomNodeBean<?>> destinationNodesMap) {
//
//		TelecomNodeBean<?> sourceNode = sourceNodesMap.get(piece.getBts() != null ? piece.getBts().getId()
//				: "");/*
//						 * nepServices.getVersionService().getTelecomNode(piece.getVersionId(),
//						 * piece.getBts() != null ? piece.getBts().getId() : "");
//						 */
//		result.setServiceId(ImpactAnalysisFailureUtils.getFormatedServiceId(piece.getName()));
//		TelecomNodeBean<?> destinationNode = null;
//		if (sourceNode != null) {
//			result.setServiceSourceSiteName(sourceNode.getSite() != null ? sourceNode.getSite().getName() : null);
//			result.setServiceSourceNodeName(sourceNode.getNptName());
//			_initCustomerAndServiceAccount(result, sourceNode);
//		}
//
//		BscPiece circuitDestination = piece.getBscPiece();
//
//		if (circuitDestination != null) {
//			destinationNode = destinationNodesMap
//					.get(circuitDestination.getBsc() != null ? circuitDestination.getBsc().getId()
//							: "");/*
//									 * nepServices.getVersionService().getTelecomNode(piece.getVersionId(),
//									 * circuitDestination.getBsc() != null ? circuitDestination.getBsc().getId() :
//									 * "");
//									 */
//
//			if (destinationNode != null) {
//				result.setServiceDestinationSiteName(
//						destinationNode.getSite() != null ? destinationNode.getSite().getName() : null);
//				result.setServiceDestinationNodeName(destinationNode != null ? destinationNode.getNptName() : null);
//			}
//
//		}
//		if (sourceNode != null && destinationNode != null) {
//			ServiceType serviceType = ImpactAnalysisFailureUtils.getServiceType(sourceNode, destinationNode);
//			result.setServiceType(serviceType != null ? serviceType.toString() : null);
//		}
//
//		return result;
//	}

	private void _initCustomerAndServiceAccount(ImpactedServiceTO result, TelecomNodeBean<?> sourceNode) {
//		try {
//			Customer customer = nepServices.getApiServiceProvider().getCustomerByNeId(sourceNode.getElementId(),
//					sourceNode.getVersionId());
//			result.setCustomerName(customer != null ? customer.getCustomerName() : null);
//			result.setCustomerEmail(customer != null ? customer.getEmail() : null);
//			List<ServiceAccount> serviceAccount = nepServices.getApiServiceProvider()
//					.getServiceAccountByNeId(sourceNode.getElementId(), sourceNode.getVersionId());
//			serviceAccount.stream().forEach(account -> {
//				if (account.getAccountNumber() != null)
//					result.getServiceAcount().add(account.getAccountNumber());
//			});
//		} catch (NptException e) {
//			log.error(e.getMessage());
//		}
	}

	private ImpactedNeTO getImpactedTelecomNodeTO(String nodeId, String versionId) {
//		ImpactedNeTO result = new ImpactedNeTO();
//		TelecomNodeBean<?> node = nepServices.getVersionService().getTelecomNode(versionId, nodeId);
//		if (node != null) {
//			result.setNeType(node.getNeType().toString());
//			result.setNeName(node.getNptName());
//			result.setNeModel(node.getCatalogType() != null ? node.getCatalogType().getName() : null);
//			result.setSiteName(node.getSite() != null ? node.getSite().getName() : null);
//		}
//
//		return result;
		return null;
	}

	private void checkParamsImpactByResourceFailure(String elementType, String elementId, String neType)
			throws NepFault {

		if (elementType == null || elementType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Element Type must be filled");
		elementType = NptUtils.trimAll(elementType);
		if (elementType.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Element Type cannot be empty or space");

		if (elementId == null || elementId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Element Id must be filled");
		elementId = NptUtils.trimAll(elementId);
		if (elementId.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, " Element Id cannot be empty or space");

		if (elementType != null && !elementType.equals(TRANSMISSIONLINK) && !elementType.equals(SITE)) {
			if (neType == null || neType.isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type must be filled");
			neType = NptUtils.trimAll(neType);
			if (neType.isEmpty())
				throw new NepFault(NepFault.MISSING_NE_PARAMS, " Node Type cannot be empty or space");
		}
	}

	private String resolveElementType(String elementType) throws NepFault {

		String eltType = null;
		if (elementType.equalsIgnoreCase(SITE))
			eltType = SITE;

		if (elementType.equalsIgnoreCase(NE))
			eltType = NE;

		if (elementType.equalsIgnoreCase(BOARD))
			eltType = BOARD;

		if (elementType.equalsIgnoreCase(TRANSMISSIONLINK))
			eltType = TRANSMISSIONLINK;

		if (elementType.equalsIgnoreCase(NODEINTERFACE))
			eltType = NODEINTERFACE;

		if (eltType == null || eltType.isEmpty())
			throw new NepFault(NepFault.ELEMENT_TYPE_NOT_FOUND, "Element type :" + elementType + " not found");
		else
			return eltType;
	}

	private void checkParamsGetTopologyBasedRca(List<ImpactAnalysisElement> failingResources) throws NepFault {

		if (failingResources == null || failingResources.isEmpty())
			throw new NepFault(NepFault.MISSING_NE_PARAMS, "Element type and element id are required!");

	}

//	private FailedElement getFailedElement(String neType, String elementId, String subElementType,
//			String subElementId) {
//		FailedElement failedElement = new FailedElement();
//		failedElement.setElementType(neType);
//		failedElement.setElementId(elementId);
//		;
//		failedElement.setSubElementType(subElementType);
//		failedElement.setSubElementId(subElementId);
//
//		return failedElement;
//	}

	@Override
	public RiaForManualTtTo getRiaForManualTt(RiaForManualTtParam riaForManualTtParam, SessionDetails session)
			throws NepFault {
		throw new NepFault(NepFault.API_NOT_IMPLEMENTED, NepFault.API_NOT_IMPLEMENTED_MSG);
	}

	@Override
	public TroubleTicketEnrichmentTo getTroubleTicketEnrichment(
			TroubleTicketEnrichmentParam troubleTicketEnrichmentParam, SessionDetails session) throws NepFault {
		throw new NepFault(NepFault.API_NOT_IMPLEMENTED, NepFault.API_NOT_IMPLEMENTED_MSG);
	}

	@Override
	@ToBeImplemented
	public List<TopologyBasedImpactedNeTO> getTopologyBasedResourcesImpactedByMultipleResourceFailure(
			List<ImpactAnalysisElement> failingRessources, SessionDetails session) throws NepFault {
//		Version version = resolveVersion(session);
//
//		if (failingRessources == null || failingRessources.isEmpty())
//			throw new NepFault(NepFault.MISSING_NE_PARAMS, "failingRessources are required");
//
//		List<FailedElement> input = new ArrayList<>();
//
//		List<TopologyBasedImpactedNeTO> result = new ArrayList<TopologyBasedImpactedNeTO>();
//
//		for (ImpactAnalysisElement element : failingRessources) {
//			if (!element.getElementId().isEmpty() && !element.getElementType().isEmpty()
//					&& !element.getNeType().isEmpty())
//				input.add(getFailedElement(element.getNeType(), element.getElementId(), element.getElementType(),
//						element.getSubElementId()));
//
//		}
//		try {
//			ElementFailureImpactAnalysisResult elementFailureImpactAnalysisResult = nepServices.getApiServiceProvider()
//					.getTopologyBasedResourcesImpactedByMultipleResourceFailure(input, version.getID_NPT(),
//							NeIdType.fromStringForImpactAnalysis(nodeMatchingType));
//			if (elementFailureImpactAnalysisResult != null) {
//				for (FailedNe failedNe : elementFailureImpactAnalysisResult.getFailedNes()) {
//					TopologyBasedImpactedNeTO impactedNeTO = new TopologyBasedImpactedNeTO();
//					NepRiaRequestResult node = failedNe.getNe();
//					if (node != null) {
//						impactedNeTO.setNeType(node.getNeType());
//						impactedNeTO.setNeName(node.getNeName());
//						impactedNeTO.setNeModel(node.getNeModel());
//						impactedNeTO.setSiteName(node.getSiteName());
//						impactedNeTO.setStatus(
//								failedNe.getFailureStatus() != null ? failedNe.getFailureStatus().toString() : null);
//						FailedNeResource failedNeResource = elementFailureImpactAnalysisResult
//								.getFailedNesResourceById(node.getElementId());
//						if (failedNeResource != null) {
//							impactedNeTO.setResourceName(failedNeResource.getResourceName());
//							impactedNeTO.setResourceType(failedNeResource.getResourceType());
//						}
//						result.add(impactedNeTO);
//					}
//				}
//			}
//		} catch (NptException e) {
//			log.error(e.getMessage(), e);
//			if (e.getCat() != null && Category.MISSING_NODE.toString().equals(e.getCat().toString()))
//				throw new NepFault(NepFault.ELEMENT_FAILURE_NOT_FOUND, e.getMessage());
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, "NEP Internal Exception...");
//		} catch (NptWarning e) {
//			log.error(e.getMessage(), e);
//		}
//		return result;
		return null;
	}

	@Override
	@ToBeImplemented
	public NepResponse allocateResources(String subscriberNumber, String reservationID, SessionDetails session)
			throws NepFault {
//		Version version = resolveVersion(session);
//		String versionId = null;
//		versionId = version.getIdVersion();
////		setAuthentication(versionId);
//
//		if (subscriberNumber == null || subscriberNumber.isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "subscriberNumber");
//
//		if (reservationID == null || reservationID.isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, "reservationID");
//
//		try {
//			CustomerServiceTrailsWithMsg customerServiceTrailsWithMsg = NepServices.getInstance()
//					.getApiServiceProvider().allocateResources(subscriberNumber, reservationID, versionId);
//			String responseCode = CustomerServiceErrorCode.Success.equals(customerServiceTrailsWithMsg.getErrorCode())
//					|| CustomerServiceErrorCode.FailureWithAlternatePorts
//							.equals(customerServiceTrailsWithMsg.getErrorCode()) ? "Success" : "Failure";
//			String responseMessage = customerServiceTrailsWithMsg.getErrorMessage();
//			return new NepResponse(responseCode, responseMessage);
//		} catch (NptException e) {
//			log.error(e.getMessage());
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
//		}
		return null;
	}

	@Override
	@ToBeImplemented
	public NepResponse reAllocateResources(String subscriberNumber, String action, SessionDetails session)
			throws NepFault {
//		action = "MSAN_PORT_REALLOCATION";
//		Version version = resolveVersion(session);
//		String versionId = null;
//		versionId = version.getIdVersion();
////		setAuthentication(versionId);
//
//		if (subscriberNumber == null || subscriberNumber.isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " subscriberNumber ");
//
//		if (action == null || action.isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " action ");
//
//		if (!action.equals("MSAN_PORT_REALLOCATION"))
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, action + " is not a supported action type ");
//
//		try {
//			CustomerServiceTrailsWithMsg customerServiceTrailsWithMsg = NepServices.getInstance()
//					.getApiServiceProvider().reAllocateResources(subscriberNumber, action, versionId);
//			String responseCode = CustomerServiceErrorCode.Success.equals(customerServiceTrailsWithMsg.getErrorCode())
//					|| CustomerServiceErrorCode.FailureWithAlternatePorts
//							.equals(customerServiceTrailsWithMsg.getErrorCode()) ? "Success" : "Failure";
//			String responseMessage = customerServiceTrailsWithMsg.getErrorMessage();
//			return new NepResponse(responseCode, responseMessage);
//		} catch (NptException e) {
//			log.error(e.getMessage());
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
//		}
		return null;
	}

	@Override
	@ToBeImplemented
	public FetchNetworkDetailsTo fetchNetworkDetails(String subscriberNumber, SessionDetails session) throws NepFault {
//		Version version = resolveVersion(session);
//		String versionId = null;
//		versionId = version.getIdVersion();
////		setAuthentication(versionId);
//
//		if (subscriberNumber == null || subscriberNumber.isEmpty())
//			throw new NepFault(NepFault.MISSING_MANDATORY_FIELD, " subscriberNumber ");
//		try {
//			File workOrder = NepServices.getInstance().getApiServiceProvider().getCustomerServiceWo(subscriberNumber,
//					versionId);
//			if (workOrder == null)
//				throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, " workOrder is null ");
//			return new FetchNetworkDetailsTo(byteToObject(Files.readAllBytes(Paths.get(workOrder.getPath()))),
//					new NepResponse(NepResponse.getFormattedResponseCode(NepResponse.SUCCESSFUL_RESPONSE_CODE),
//							NepResponse.SUCCESSFUL_RESPONSE_MESSAGE));
//
//		} catch (Exception e) {
//			log.error(e.getMessage());
//			throw new NepFault(NepFault.NEP_INTERNAL_EXCEPTION, e.getMessage());
//		}
		return null;
	}

	private static Byte[] byteToObject(byte[] bytesPrim) {
		if (bytesPrim == null)
			return new Byte[0];
		Byte[] bytes = new Byte[bytesPrim.length];
		int i = 0;
		for (byte b : bytesPrim)
			bytes[i++] = b;
		return bytes;

	}

	private void populateSiteComponentFromSiteId(SiteComponentTO siteComponent, String siteId) {
		Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);

		if (site == null) {
			return;
		}

		siteComponent.setSiteId(site.getObjectId());
		siteComponent.setSiteName(site.getName());

		if (site.getParentHubSiteID() != null && !site.getParentHubSiteID().isEmpty()) {
			siteComponent.setParentHubSite(site.getParentHubSiteID());
		}

		if (site.getManagedBy() != null && !site.getManagedBy().isEmpty()) {
			SiteManager manager = UcmdbServiceProvider.getInstance().getSiteManagerService()
					.loadById(site.getManagedBy());
			siteComponent.setManagedBy(manager != null ? manager.getName() : null);
		}

		if (site.getSitePriority() != null && !site.getSitePriority().isEmpty()) {
			siteComponent.setSitePriority(UcmdbServiceProvider.getInstance().getSitePriorityService()
					.loadById(site.getSitePriority()).getName());
		}

		if (site.getOnAirDate() != null) {
			siteComponent.setOnAirDate(site.getOnAirDate().toString());
		}

		if (site.getZoneId() != null && !site.getZoneId().isEmpty()) {
			siteComponent.setCity(
					UcmdbServiceProvider.getInstance().getNpsAreaService().loadById(site.getZoneId()).getName());
		}
	}

	public String createNode(CreateNodeInput createNodeInput, String versionId) throws UcmdbException {
		try {
			String objectId = null;

			NepCatalogClassification  classification= UcmdbServiceProvider.getInstance().getNepCatalogClassificationService().getNepCatalogClassificationByCategoryId(createNodeInput.getCategoryId());
			
			if(classification==null)
				throw new UcmdbException("No Catalog Classification with categoryId '" + createNodeInput.getCategoryId()+"' is found!");

			if(classification.getNepNodeType()!=null && createNodeInput.getNeType()!=null && !classification.getNepNodeType().equals(createNodeInput.getNeType()) )
				throw new UcmdbException("Node Type in the input is different than the node type of the fetched Catalog Classification");
			
			String model = classification.getDefaultCatalogName();
			if(model==null || model.isEmpty())
				throw new UcmdbException("Catalog Classification of categoryId='" + createNodeInput.getCategoryId()+"' doesn't have a default model!");

			createNodeInput.setNeModel(model.trim());
			if(createNodeInput.getNeType()==null)
				createNodeInput.setNeType(classification.getNepNodeType());
			
			if (createNodeInput.getNeObjectId() == null || createNodeInput.getNeObjectId().isEmpty()) {
				objectId = generateNodeName(createNodeInput, versionId);
				createNodeInput.setNeObjectId(objectId);
			}

			objectId = this.createNodeWithAdditionalInfo(createNodeInput, versionId).getObjectId();

			return objectId;
		} catch (UcmdbException e) {
			log.error(e.getMessage(), e);
			throw new UcmdbException("Error while creating node : " + e.getMessage());
		}

	}

	public String generateNodeName(NamingRulesParmaters namingRulesParmaters, String versionId) throws UcmdbException {

		// check whether the node Model (catalog) exists or not
//		if (PossibleNodeType.PASSIVENODE.equals(namingRulesParmaters.getPossibleNodeType())) {
//			PassiveCatalog catalog = this.getPassiveCatalogByName(namingRulesParmaters.getNodeTypeName());
//			if (catalog == null)
//				throw new UcmdbException("Type :" + namingRulesParmaters.getNodeTypeName() + " does not exist.");
//		} else {
//			INodeType iNodeType=catalogViewService.getTypeForNE(PossibleNodeType.getNptConstantValueOfType(namingRulesParmaters.getPossibleNodeType()), namingRulesParmaters.getNodeTypeName());
//			if(iNodeType==null)
//				iNodeType=catalogViewService.getTypeForTrE(PossibleNodeType.getNptConstantValueOfType(namingRulesParmaters.getPossibleNodeType()), namingRulesParmaters.getNodeTypeName());
//
//
//			if(iNodeType==null && !namingRulesParmaters.getPossibleNodeType().equals(PossibleNodeType.Site))
//				throw new UcmdbException("Type :" + namingRulesParmaters.getNodeTypeName() + " does not exist.");
//		}
		// get Naming rule if found or throw exception
		NamingRules oNamingRule = UcmdbServiceProvider.getInstance().getNamingRulesService().getNamingRuleByModel(
				namingRulesParmaters.getNodeTypeName(), namingRulesParmaters.getPossibleNodeType());
		if (oNamingRule == null)
			throw new UcmdbException("Type :'" + namingRulesParmaters.getNodeTypeName()
					+ "' does not have a naming rule (Node Type :" + namingRulesParmaters.getPossibleNodeType() + ")");

		String rule = oNamingRule.getNameRule();
		PossibleNodeType possibleNodeType = namingRulesParmaters.getPossibleNodeType();

		// if naming rule isn't site
		if (!namingRulesParmaters.isSite()) {

			// check catalog type
//			findCatalogTypeByName(namingRulesParmaters.getNodeTypeName(), possibleNodeType.getSpecificType());

			// get Site
			Site site = UcmdbServiceProvider.getInstance().getSiteService()
					.findSiteByNameOrObjectId(namingRulesParmaters.getSiteId(), versionId);

			// fill some value from zone of site
			namingRulesParmaters.fillSiteValues(site);

			if (rule.toLowerCase().contains(NamingConventionsUtilities.REGION.toLowerCase())) {
				NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService()
						.findAnyMatching(QNpsZone.npsZone.id.eq(namingRulesParmaters.getZoneId())).stream().findFirst()
						.orElseGet(() -> UcmdbServiceProvider.getInstance().getNpsZoneService()
								.findAnyMatching(QNpsZone.npsZone.name.contains(namingRulesParmaters.getZoneName()))
								.stream().findFirst().orElse(null));

				if (zone == null)
					throw new UcmdbException(I18nManager.getText("npt.conf.idAutoGeneration.zoneNotFound"));

				Integer level = NamingConventionsUtilities.getAreaLevel(rule);
				if (level == null)
					throw new UcmdbException(I18nManager.getText("npt.conf.idAutoGeneration.areaLevelNotFound"));

				NpsArea area = UcmdbServiceProvider.getInstance().getAreaLevelService().getAreaByLevel(level, zone);
				if (area == null)
					throw new UcmdbException(I18nManager.getText("npt.conf.idAutoGeneration.areaNotFound"));

				namingRulesParmaters.setRegion_abbr(area.getAbbreviation());
				namingRulesParmaters.setRegionName(area.getName());
			}
		}

		else {
			if (rule.toLowerCase().contains(NamingConventionsUtilities.REGION.toLowerCase())) {

				Integer level = NamingConventionsUtilities.getAreaLevel(rule);
				if (level == null)
					throw new UcmdbException(I18nManager.getText("npt.conf.idAutoGeneration.areaLevelNotFound"));

				AreaLevel areaLevel = UcmdbServiceProvider.getInstance().getAreaLevelService()
						.getAreaLevelByLevelNumber(level);
				if (areaLevel == null)
					throw new UcmdbException(I18nManager.getText("npt.conf.idAutoGeneration.areaLevelNotFound"));

				Map<Integer, NpsArea> regionsByLevel = namingRulesParmaters.getRegionsByLevel();
				if (regionsByLevel == null || !regionsByLevel.containsKey(level))
					throw new UcmdbException(areaLevel.getName() + " should be selected");

				NpsArea area = regionsByLevel.get(level);
				if (area == null)
					throw new UcmdbException(I18nManager.getText("npt.conf.idAutoGeneration.areaNotFound"));

				namingRulesParmaters.setRegion_abbr(area.getAbbreviation());
				namingRulesParmaters.setRegionName(area.getName());
			}
		}

		// fill data map used during generate node
		Map<String, Object> data = NamingConventionsUtilities.fillDataMap(namingRulesParmaters);

		return NamingConventionsUtilities
				.generateNodeName(
						UcmdbServiceProvider.getInstance().getGeneratorService()
								.findAnyMatching(QGenerator.generator.versionId.eq(versionId)),
						oNamingRule, data, getNamingRuleCounterOrder());
	}

	private String generateNodeName(CreateNodeInput createNodeInput, String versionId) throws UcmdbException {
		String name = null;

		NamingRulesParmaters namingRulesParmaters = new NamingRulesParmaters(createNodeInput.getSiteObjectId(),
				createNodeInput.getNeObjectId(), null, createNodeInput.getNeType(), createNodeInput.getNeModel());
		try {
			name = this.generateNodeName(namingRulesParmaters, versionId);
		} catch (UcmdbException e) {
			throw new UcmdbException(e.getMessage());

		}
		return name;
	}

	private PassiveCatalog getPassiveCatalogByName(String name) {
		CategoryService categoryService = UcmdbServiceProvider.getInstance().getCategoryService();
		List<PassiveCatalog> res = UcmdbServiceProvider.getInstance().getPassiveCatalogService()
				.findAnyMatching(QPassiveCatalog.passiveCatalog.name.equalsIgnoreCase(name));
		if (res != null && !res.isEmpty())
			for (PassiveCatalog passiveCatalog : res)
				if (categoryService.loadById(passiveCatalog.getCategory()) != null)
					if (passiveCatalog.getCategory() != null && CategoryType.CATALOG
							.equals(categoryService.loadById(passiveCatalog.getCategory()).getType()))
						return passiveCatalog;

		return null;
	}

	public TelecomNodeBean<?> createNodeWithAdditionalInfo(CreateNodeInput createNodeInput, String versionId)
			throws UcmdbException {
		TelecomNodeBean<?> createdNode;
		try {
			createdNode = saveNode(createNodeInput, versionId);

			// Add additinal info
			Map<String, String> attributesValues = new HashMap<>();
			attributesValues.put(CustomizableAttributesConstants.NE_CATALOGUE_ATTRIBUTE_DESCRIPTION,
					createNodeInput.getDescription());
			AdditionalInfoReportingElement additionalInfoReportingElement = geAdditionalInfoReportingElement(
					createdNode.getID_NPT(), createdNode.getNeType(), versionId, attributesValues);
			saveAllElementAdditionalInfo(additionalInfoReportingElement, createNodeInput.getNeType());
		} catch (UcmdbException | UcmdbWarning e) {
			throw new UcmdbException("Unable to save additional info for the node." + e.getMessage());
		}

		return createdNode;
	}

	public TelecomNodeBean<?> saveNode(CreateNodeInput createNodeInput, String versionId)
			throws UcmdbException, UcmdbWarning {
		if (createNodeInput == null)
			throw new UcmdbException(I18nManager.getTextParam("general.exception.missing.input", "Custom Ne Params"));
		Site site = UcmdbServiceProvider
				.getInstance().getSiteService().findAnyMatching(QSite.site.objectId
						.eq(createNodeInput.getSiteObjectId()).and(QSite.site.versionId.eq(versionId)))
				.stream().findFirst().orElse(null);

		if (site == null)
			throw new UcmdbException(
					I18nManager.getTextParam("general.exception.site.notexist", createNodeInput.getSiteObjectId()));

		switch (createNodeInput.getNeType()) {

		case ADM:
			Adm adm = UcmdbServiceProvider.getInstance().getAdmService().createAdm(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), null,
					null, versionId);
			return adm;

		case ATMSwitch:
			AtmSwitch atmSwitch = UcmdbServiceProvider.getInstance().getAtmSwitchServcie().createAtmSwitch(
					createNodeInput.getNeObjectId(), createNodeInput.getNeName(), createNodeInput.getSiteObjectId(),
					createNodeInput.getNeModel(), VCMapping.UNKNOWN.toString(), versionId);
			return atmSwitch;

		case BSC:
			Bsc bsc = UcmdbServiceProvider.getInstance().getBscService().createBsc(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), null,
					null, null, versionId);
			return bsc;

		case BTS:
			Bts bts = UcmdbServiceProvider.getInstance().getBtsService().createBts(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), null,
					0, null, null, versionId);
			return bts;

		case COREELEMENT:
			CoreElement coreElement = UcmdbServiceProvider.getInstance().getCoreElementService().createCoreElement(
					createNodeInput.getNeObjectId(), createNodeInput.getNeName(), site.getObjectId(),
					createNodeInput.getNeModel(), versionId);
			return coreElement;

		case DXX:
			Dxx dxx = UcmdbServiceProvider.getInstance().getDxxService().createDxx(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(),
					versionId);
			return dxx;

		case eNodeB:
			ENodeB eNodeB = UcmdbServiceProvider.getInstance().getEnodeBService().createENodeB(
					createNodeInput.getNeObjectId(), createNodeInput.getNeName(), createNodeInput.getSiteObjectId(),
					createNodeInput.getNeModel(), null, null, versionId);
			return eNodeB;

		case EthernetSwitch:
			EthernetSwitch ethSw = UcmdbServiceProvider.getInstance().getEthernetSwitchService().createEthernetSwitch(
					createNodeInput.getNeObjectId(), createNodeInput.getNeName(), createNodeInput.getSiteObjectId(),
					createNodeInput.getNeModel(), null, null, null, null, versionId);
			return ethSw;

		case GGSN:
			Ggsn ggsn = UcmdbServiceProvider.getInstance().getGgsnService().createGgsn(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(),
					versionId);
			return ggsn;

		case IDU:
			Idu idu = UcmdbServiceProvider.getInstance().getIduService().createIdu(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), null,
					null, null, versionId);
			return idu;

		case MDU:
			MDU mdu = UcmdbServiceProvider.getInstance().getMduService().createMdu(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), null,
					versionId);
			return mdu;

		case MFS:
			Mfs mfs = UcmdbServiceProvider.getInstance().getMfsService().createMfs(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(),
					versionId);
			return mfs;

		case MGW:
			Mgw mgw = UcmdbServiceProvider.getInstance().getMgwService().createMgw(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(),
					versionId);
			return mgw;

		case MSC:
			Msc msc = UcmdbServiceProvider.getInstance().getMscService().createMsc(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(),
					versionId);
			return msc;

		case MSS:
			Mss mss = UcmdbServiceProvider.getInstance().getMssService().createMss(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(),
					versionId);
			return mss;

		case MME:
			MME mme = UcmdbServiceProvider.getInstance().getMmeService().createMme(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(),
					VCMapping.UNKNOWN.toString(), versionId);
			return mme;

		case MultiTechnologyAccess:
			MultiTechnologyAccess mtan = UcmdbServiceProvider.getInstance().getMultiTechnologyAccessService()
					.createMultiTechnologyAccess(createNodeInput.getNeObjectId(), createNodeInput.getNeName(),
							createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), versionId);
			return mtan;

		case NodeB:
			NodeB nodeB = UcmdbServiceProvider.getInstance().getNodeBService().createNodeB(
					createNodeInput.getNeObjectId(), createNodeInput.getNeName(), createNodeInput.getSiteObjectId(),
					createNodeInput.getNeModel(), VCMapping.UNKNOWN.toString(), versionId);
			return nodeB;

		case FIBER_DISTRIBUTION_FRAME:
			// TODO: to add code to odf
			Odf odf = UcmdbServiceProvider.getInstance().getOdfService().createOdf(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), null,
					OspParentType.ODF, false, null, null, null, null, null, null, null, null,versionId);
			return odf;

		case RNC:
			Rnc rnc = UcmdbServiceProvider.getInstance().getRncService().createRnc(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), null,
					null, null, VCMapping.UNKNOWN.toString(), versionId);
			return rnc;

		case Router:
			Router router = UcmdbServiceProvider.getInstance().getRouterService().createRouter(
					createNodeInput.getNeObjectId(), createNodeInput.getNeName(), createNodeInput.getSiteObjectId(),
					createNodeInput.getNeModel(), null, createNodeInput.getNeObjectId(), null, null, versionId);
			return router;

		case RanBs:
			RanBsNode ranBs = UcmdbServiceProvider.getInstance().getRanBsNodeService().createRanBs(
					createNodeInput.getNeObjectId(), createNodeInput.getNeName(), createNodeInput.getSiteObjectId(),
					createNodeInput.getNeModel(), null, null, null, null, null, versionId);
			return ranBs;

		case SGSN:
			Sgsn sgsn = UcmdbServiceProvider.getInstance().getSgsnService().createSgsn(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), null,
					versionId); // to note: parameter ggsnName is filled by getParentObjectId,, Is this true??
			return sgsn;

		case SmartExtension:
			SmartExtension smartExt = UcmdbServiceProvider.getInstance().getSmartExtensionService()
					.createSmartExtension(createNodeInput.getNeObjectId(), createNodeInput.getNeName(),
							createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), versionId);
			return smartExt;

		case SGW:
			SGW sgw = UcmdbServiceProvider.getInstance().getSgwService().createSgw(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), null,
					VCMapping.UNKNOWN.toString(), versionId);
			return sgw;

		case TRAU:
			Trau trau = UcmdbServiceProvider.getInstance().getTrauService().createTrau(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(),
					versionId);
			return trau;

		case WDM:
			Wdm wdm = UcmdbServiceProvider.getInstance().getWdmService().createWdm(createNodeInput.getNeObjectId(),
					createNodeInput.getNeName(), createNodeInput.getSiteObjectId(), createNodeInput.getNeModel(), null,
					versionId);
			return wdm;

		default:
			return null;
		}
	}

	private NamingRuleCounterOrder getNamingRuleCounterOrder() {
		NamingRuleCounterOrder namingRuleCounterOrder = null;
		try {
			NepGeneralPreferences nepGeneralPreferences = UcmdbServiceProvider.getInstance()
					.getNepGeneralPreferencesService().findByPreferencesType(PreferencesType.NAMING_RULE_COUNTER_ORDER);
			if (nepGeneralPreferences != null) {
				namingRuleCounterOrder = NamingRuleCounterOrder.valueOf(nepGeneralPreferences.getPreferencesValue());
			}
		} catch (Exception e) {
			log.error("Error while getting NamingRuleCounterOrder " + e.getMessage(), e);
		}
		return namingRuleCounterOrder;
	}

	public void saveAllElementAdditionalInfo(AdditionalInfoReportingElement additionalInfoTransporter,  PossibleNodeType possibleNodeType)
			throws UcmdbException, UcmdbWarning {

		String versionId = additionalInfoTransporter.getVersionId();
		String elementId = additionalInfoTransporter.getElementId();

		IElementWithAdditionalInfo element = findIElementWithAdditionalInfo(elementId, versionId, possibleNodeType);

		if (element != null) {
			Collection<ElementAdditionalInfo> allAdditionalInfos = new ArrayList<>();
			allAdditionalInfos.addAll(additionalInfoTransporter.getFixedAdditionalInfos());
			allAdditionalInfos.addAll(additionalInfoTransporter.getAdditionalInfos());
			saveAddInfo(allAdditionalInfos, null, elementId, versionId  , possibleNodeType);
		}
	}

	public IElementWithAdditionalInfo findIElementWithAdditionalInfo(String elementId, String versionId , PossibleNodeType possibleNodeType) {

		VersionService versionService = UcmdbServiceProvider.getInstance().getVersionService();

		if (elementId == null)
			return null;

		Object o = null;
		if (versionId != null) {
			o = versionService.findByNodeIdAndNodeTypeAndVersionId(elementId, possibleNodeType, versionId);

			if (o == null)
				o = UcmdbServiceProvider.getInstance().getTransmissionLinkService()
				.findAnyMatching(QTransmissionLink.transmissionLink.id.eq(elementId))
				.stream()
				.findFirst()
				.orElse(null); 
				if (o == null)
					o = UcmdbServiceProvider.getInstance().getOspConnectionService()
							.findAnyMatching(QOspConnection.ospConnection.versionId.eq(versionId)
									.and(QOspConnection.ospConnection.id.eq(elementId)))
							.stream().findFirst().orElse(null);
		}
		if (o == null) {
			o = UcmdbServiceProvider.getInstance().getNpsZoneService()
					.findAnyMatching(QNpsZone.npsZone.id.eq(elementId))
					.stream().findFirst().orElse(null);
		}

		if (o == null) {
				o = UcmdbServiceProvider.getInstance().getNepMpiService().findAnyMatching(QNepMpi.nepMpi.id.eq(elementId))
						.stream().findFirst().orElse(null);
		}

		if (o instanceof IElementWithAdditionalInfo)
			return (IElementWithAdditionalInfo) o;
		return null;
	}

	public void saveAddInfo(Collection<ElementAdditionalInfo> additionalInfos,
			Collection<ElementCustomizedAttribute> elementCustomizedAttributesByType, String elementId,
			String versionId, PossibleNodeType possibleNodeType) throws UcmdbException, UcmdbWarning {
		Monitor mon = MonitorFactory.start(
				"AdditionalInfoManager.saveAddInfo(Collection<ElementAdditionalInfo>, Collection<ElementCustomizedAttribute>, String, String)");
		IElementWithAdditionalInfo element = findIElementWithAdditionalInfo(elementId, versionId, possibleNodeType);

		try {
			if (element != null) {
				checkDuplicateValuesOfAttribute(additionalInfos, element);

				PossibleNodeType nodeType = deduceNodeType(additionalInfos);

				Map<String, ElementCustomizedAttribute> existingCustomizedAttributesByAttributeName = getExistingCustomizedAttributesByType(
						elementCustomizedAttributesByType, nodeType);

				Set<ElementAdditionalInfoFixed> fixedAddInfo = new HashSet<>();
				Set<ElementAdditionalInfo> freeAddInfo = new HashSet<>();
				fillAddInfoSets(additionalInfos, versionId, nodeType, existingCustomizedAttributesByAttributeName,
						fixedAddInfo, freeAddInfo, elementId);

//				Map<String, ElementAdditionalInfo> existingElementAdditionalInfoByAttribute = getExistingElementAdditionalInfoByAttribute(element);
//
//				saveFixedAddInfo(elementId, versionId, element, existingCustomizedAttributesByAttributeName, fixedAddInfo,existingElementAdditionalInfoByAttribute);
//				saveFreeAddInfo(versionId, freeAddInfo, existingElementAdditionalInfoByAttribute);				NepServices.getAdditionalInfoService().setAdditionalInfos(element, existingElementAdditionalInfoByAttribute.values());
			} else
				throw new UcmdbException(I18nManager.getText("exception.node.notFound"));
		}

		catch (Exception e) {
			log.error("Error while saving AdditionalInfo " + e.getMessage(), e);
			throw new UcmdbException("Error while saving AdditionalInfo " + e.getMessage(), e);
		} finally {
			mon.stop();
		}

	}

	private void checkDuplicateValuesOfAttribute(Collection<ElementAdditionalInfo> additionalInfos,
			IElementWithAdditionalInfo element) throws UcmdbException {
		Set<String> attributes = new HashSet<String>();
		for (ElementAdditionalInfo addInfo : additionalInfos) {
			if (attributes.contains(addInfo.getAttribute().toLowerCase())) {
				throw new UcmdbException("Node : " + element.toString() + " , Attribute : " + addInfo.getAttribute()
						+ " already exists");
			}
			attributes.add(addInfo.getAttribute().toLowerCase());
		}
	}

	private PossibleNodeType deduceNodeType(Collection<ElementAdditionalInfo> additionalInfos) {
		PossibleNodeType nodeType = null;
		for (ElementAdditionalInfo elementAdditionalInfo : additionalInfos)
			if (elementAdditionalInfo.getElementType() != null) {
				nodeType = elementAdditionalInfo.getElementType().toPossibleNodeType();
				break;
			}
		return nodeType;
	}

	private void fillAddInfoSets(Collection<ElementAdditionalInfo> additionalInfos, String versionId,
			PossibleNodeType nodeType,
			Map<String, ElementCustomizedAttribute> existingCustomizedAttributesByAttributeName,
			Set<ElementAdditionalInfoFixed> fixedAddInfo, Set<ElementAdditionalInfo> freeAddInfo, String elementId)
			throws Exception {

		Monitor mon = MonitorFactory.start(
				"AdditionalInfoManager.fillAddInfoSets(Collection<ElementAdditionalInfo>, String, PossibleNodeType, Map<String, ElementCustomizedAttribute>, Set<ElementAdditionalInfoFixed>, Set<ElementAdditionalInfo>, String)");

		Monitor monUserName = MonitorFactory.start("ElementAdditionalHelper.fillAddInfoSets.username");
//		String userName = AppUserUtil.getUserName();
		String userName = null;

		monUserName.stop();

		try {
			for (ElementAdditionalInfo elementAdditionalInfo : additionalInfos) {
				Monitor monFor = MonitorFactory.start("ElementAdditionalHelper.fillAddInfoSets.for");

				Monitor monisFixed = MonitorFactory.start("ElementAdditionalHelper.fillAddInfoSets.for.isFixed");
				boolean isFixed = existingCustomizedAttributesByAttributeName
						.containsKey(elementAdditionalInfo.getAttribute().toLowerCase());
				monisFixed.stop();

				if (isFixed) {// is fixed
					Monitor monIfIsFixed = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.if.isFixed");

					Monitor monIfIsFixed1 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.if.isFixed.1");
					ElementCustomizedAttribute existingElementCustomizedAttribute = existingCustomizedAttributesByAttributeName
							.get(elementAdditionalInfo.getAttribute().toLowerCase());
					ElementAdditionalInfoFixed additionalInfoFixed = new ElementAdditionalInfoFixed();
					monIfIsFixed1.stop();

					Monitor monIfIsFixed2 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.if.isFixed.2");
					additionalInfoFixed.setElementId(elementId);
					additionalInfoFixed.setElementType(elementAdditionalInfo.getElementType());
					additionalInfoFixed.setVersionId(versionId);
					additionalInfoFixed.setFixedRef(existingElementCustomizedAttribute.getId());
					monIfIsFixed2.stop();

					Monitor monIfIsFixed3 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.if.isFixed.3");
					additionalInfoFixed.setAttribute(existingElementCustomizedAttribute.getName());
					additionalInfoFixed.setValue(elementAdditionalInfo.getValue());
					additionalInfoFixed.setNote(elementAdditionalInfo.getNote());
					additionalInfoFixed.setCategory(existingElementCustomizedAttribute.getDefaultCategory());
					monIfIsFixed3.stop();

					Monitor monIfIsFixed4 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.if.isFixed.4");
					if (additionalInfoFixed.getCategory() == null || additionalInfoFixed.getCategory().isEmpty())
						additionalInfoFixed.setCategory(elementAdditionalInfo.getCategory());
					monIfIsFixed4.stop();

					Monitor monIfIsFixed5 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.if.isFixed.5");
					if (elementAdditionalInfo instanceof ElementAdditionalInfoFixed)
						additionalInfoFixed
								.setDocument(((ElementAdditionalInfoFixed) elementAdditionalInfo).getDocument());
					monIfIsFixed5.stop();

					Monitor monIfIsFixed6 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.if.isFixed.6");
					additionalInfoFixed.setFollowedAttributes(userName, LocalDateTime.now());
					monIfIsFixed6.stop();

					Monitor monIfIsFixed7 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.if.isFixed.7");
					ElementAdditionalHelper.validateValue(additionalInfoFixed.getValue(),
							existingElementCustomizedAttribute, new HashMap<String, byte[]>());
					monIfIsFixed7.stop();

					Monitor monIfIsFixed8 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.if.isFixed.8");
					fixedAddInfo.add(additionalInfoFixed);
					monIfIsFixed8.stop();

					monIfIsFixed.stop();
				} else {
					Monitor monelseIsFixed = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.ekse.isFixed");

					Monitor monElseIsFixed1 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.else.isFixed.1");
					ElementAdditionalInfo addInfo = new ElementAdditionalInfo();
					addInfo.setElementId(elementId);
					addInfo.setElementType(elementAdditionalInfo.getElementType());
					addInfo.setVersionId(versionId);
					addInfo.setAttribute(elementAdditionalInfo.getAttribute());
					monElseIsFixed1.stop();

					Monitor monElseIsFixed2 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.else.isFixed.2");
					addInfo.setValue(elementAdditionalInfo.getValue());
					addInfo.setNote(elementAdditionalInfo.getNote());
					addInfo.setCategory(elementAdditionalInfo.getCategory());
					monElseIsFixed2.stop();

					Monitor monElseIsFixed3 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.else.isFixed.3");
					addInfo.setFollowedAttributes(userName, LocalDateTime.now());
					monElseIsFixed3.stop();

					Monitor monElseIsFixed4 = MonitorFactory
							.start("ElementAdditionalHelper.fillAddInfoSets.for.else.isFixed.4");
					freeAddInfo.add(addInfo);
					monElseIsFixed4.stop();

					monelseIsFixed.stop();
				}
				monFor.stop();
			}
		} finally {
			mon.stop();
		}
	}

	private Map<String, ElementCustomizedAttribute> getExistingCustomizedAttributesByType(
			Collection<ElementCustomizedAttribute> elementCustomizedAttributesByType, PossibleNodeType nodeType) {
		Monitor mon = MonitorFactory.start(
				"com.mobinets.nep.npt.service.impl.AdditionalInfoManager.getExistingCustomizedAttributesByType(Collection<ElementCustomizedAttribute>, PossibleNodeType)");
		try {
			Map<String, ElementCustomizedAttribute> existingCustomizedAttributesByAttributeName = new HashMap<>();
			if (elementCustomizedAttributesByType == null)
//				elementCustomizedAttributesByType =  networkService.getElementCustomizedAttributesByElementType(nodeType);

				for (ElementCustomizedAttribute customizedAttribute : elementCustomizedAttributesByType)
					existingCustomizedAttributesByAttributeName.put(customizedAttribute.getName().toLowerCase(),
							customizedAttribute);
			return existingCustomizedAttributesByAttributeName;
		} finally {
			mon.stop();
		}
	}


	public AdditionalInfoReportingElement geAdditionalInfoReportingElement(String elementId,
			PossibleNodeType elementType, String versionId, Map<String, String> attributesValues) {

		AdditionalInfoReportingElement transporter = new AdditionalInfoReportingElement(elementId, versionId,
				new ArrayList<>(), new ArrayList<>());

		Collection<ElementCustomizedAttribute> attributes = UcmdbServiceProvider.getInstance()
				.getElementCustomizedAttributeService().getElementCustomizedAttributesByElementType(elementType);

		Map<String, ElementCustomizedAttribute> existingAttributesByName = new HashMap<>();

		if (attributes != null && !attributes.isEmpty()) {

			for (ElementCustomizedAttribute elementCustomizedAttribute : attributes) {
				existingAttributesByName.put(elementCustomizedAttribute.getName(), elementCustomizedAttribute);
			}
		}
		ElementAdditionalInfoFixed additionalInfoFixed = null;
		ElementAdditionalInfo addInfo = null;
		for (String attributeName : attributesValues.keySet()) {
			if (existingAttributesByName.containsKey(attributeName)) {
				additionalInfoFixed = new ElementAdditionalInfoFixed();
				additionalInfoFixed.setElementId(elementId);
				additionalInfoFixed.setElementType(elementType.toElementType());
				additionalInfoFixed.setVersionId(versionId);
				additionalInfoFixed.setFixedRef(existingAttributesByName.get(attributeName).getId());
				additionalInfoFixed.setAttribute(existingAttributesByName.get(attributeName).getName());
				additionalInfoFixed.setValue(attributesValues.get(attributeName));
				additionalInfoFixed.setCategory(existingAttributesByName.get(attributeName).getDefaultCategory());
//				additionalInfoFixed.setFollowedAttributes(AppUserUtil.getUserName(), new Date());
				transporter.getFixedAdditionalInfos().add(additionalInfoFixed);
				continue;
			}
			addInfo = new ElementAdditionalInfo();
			addInfo.setElementId(elementId);
			addInfo.setElementType(elementType.toElementType());
			addInfo.setVersionId(versionId);
			addInfo.setAttribute(attributeName);
			addInfo.setValue((attributesValues.get(attributeName)));
			addInfo.setVersionId(versionId);
//			addInfo.setFollowedAttributes(AppUserUtil.getUserName(), new Date());
			transporter.getAdditionalInfos().add(addInfo);
		}
		return transporter;

	}
	
	@Override
	public List<String> getPossibleNodes(PossibleNodeType node1Type, String typeCategory, String exchangeCode,
	                                     String parentName, String versionName) throws UcmdbException {

	    String version = getVersionId(versionName);

	    if (node1Type == null) {
	        throw new UcmdbException(
	                UcmdbI18nManager.getTextParam("general.exception.missing.input", "Node 1 Type")
	        );
	    }

	    List<InvNetworkElement> nodes =
	            UcmdbServiceProvider.getInstance()
	                    .getInvNetworkElementService()
	                    .findNodeByVersionIdAndNodeType(version, node1Type);

	    return nodes.stream()
	            .filter(node ->
	                    isValidNE(typeCategory, node)
	                            && (exchangeCode != null && !exchangeCode.trim().isEmpty()
	                            ? exchangeCode.equalsIgnoreCase(node.getExchangeCode())
	                            : true)
	                            && ((parentName != null && !parentName.trim().isEmpty() &&node.getParentnode() != null && !node.getParentnode().trim().isEmpty())
	                            ? parentName.equals(node.getParentnode())
	                            : true)
	            )
	            .map(InvNetworkElement::getNodeName)
	            .collect(Collectors.toList());
	}

	
	private boolean isValidNE(String typeCategory, InvNetworkElement node) {
		if(typeCategory == null || typeCategory.trim().isEmpty())
			return true;
		else if(typeCategory.equalsIgnoreCase(node.getTypeCategory() != null ? node.getTypeCategory().toString() : ""))
			return true;
		else if(PossibleNodeType.Optical_Splitter.equals(node.getNodeType()) && ("FDH".equalsIgnoreCase(typeCategory) || PossibleNodeType.Optical_Splitter.toString().equalsIgnoreCase(typeCategory)))
			return true;
		return false;
	}
	
	private String getVersionId(String versionName) throws UcmdbException {
		Version version = UcmdbServiceProvider.getInstance().getVersionService().getVersionByName(versionName);
		if (version == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", versionName));
		return version.getId();
	}


}
