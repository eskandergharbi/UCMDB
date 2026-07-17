package com.nettom.ace.ucmdb.api.service;

import java.util.Collection;
import java.util.List;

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
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public interface NepApiService {
	// ### HWInventoryService ###
	public ShelfTO getShelf(String neId, String neType, Integer cabinetIndex, Integer sheldIndex,
			SessionDetails session) throws NepFault;

	public BoardTO getBoard(GetBoardParams getBoardParams, SessionDetails session) throws NepFault;

	public HWElementTO getElementByUniqueID(String uniqueIDType, String uniqueID, SessionDetails session)
			throws NepFault;

	public void createShelf(CreateShelfParams createShelfParams, SessionDetails session) throws NepFault;

	public void createBoard(CreateBoardParams createBoardParams, SessionDetails session) throws NepFault;

	public void updateShelf(String neId, String neType, String shelfKey, String attribute, String value,
			SessionDetails session) throws NepFault;

	public void updateBoard(String neId, String neType, String boardKey, String attribute, String value,
			SessionDetails session) throws NepFault;

	public BoardDetailsTO getBoardDetails(String elemenType, String elementId, String neType, String subElementId,
			SessionDetails session) throws NepFault;

	public PortTO getPortDetails(String elementType, String elementId, String neType, String subElementId,
			SessionDetails session) throws NepFault;

	// ### LinkInventoryService ###
	public LinkDetailsTO getLinkDetails(String elementType, String elementId, String neType, SessionDetails session)
			throws NepFault;

	public NepResponse logCrTask(LogCrTaskParams logCrTaskParams, SessionDetails session) throws NepFault;

	public NepResponse updateCrStatus(UpdateCrStatusParams updateCrStatusParams, SessionDetails session)
			throws NepFault;

	public NepResponse updateTicketsStatus(List<UpdateTicketsStatusParam> updateTicketsStatusParam,
			SessionDetails session) throws NepFault;

	public SiteTO getNEParentSite(String neId, String neType, SessionDetails session) throws NepFault;

	public Collection<NETO> getNEByName(String neName, String domain, String vendor, String model,
			SessionDetails session) throws NepFault;

	public Collection<NETO> getNETypeByID(String neId, String vendor, String domain, SessionDetails session)
			throws NepFault;

	public NETO getNEByUniqueID(String uniqueIdType, String uniqueId, SessionDetails session) throws NepFault;

	public SiteComponentTO getNEGlobalDetails(String neId, String neType, SessionDetails session) throws NepFault;

	public List<NEHWInventory> getNEHWInventory(String neId, String neType, SessionDetails session) throws NepFault;

	public List<NepMetaInfo> getNEMetaInfo(String neId, String neType, SessionDetails session) throws NepFault;

	public void updateNEStatus(String neId, String neType, String status, SessionDetails session) throws NepFault;

	public void updateNEMetaInfo(String neId, String neType, List<NepMetaInfo> infos, SessionDetails session)
			throws NepFault;

	public CreateNeNepResponse createNode(CreateNeParam createNeParam, SessionDetails session) throws NepFault;

	public NEDetailsTO getNEDetails(String elemenType, String neObjectId, String neType, SessionDetails session)
			throws NepFault;

	public List<AssetClassificationTo> retrieveAssetClassification(String assetClassificationFlag,
			SessionDetails session) throws NepFault;

	public List<ElementCatalogueTO> retrieveOmantelItemCode(String frameAgreementId, SessionDetails session)
			throws NepFault;

	public NepResponse updateAssetIdentifier(UpdateAssetIdParam updateAssetIdParam, SessionDetails session)
			throws NepFault;

	public NepResponse createOmantelItemCode(List<CreateOmanTelItemCodeParam> createOmantTelItemCodeParams,
			SessionDetails session) throws NepFault;

	public void getNepRiaDetails(List<ImpactAnalysisDbServiceParam> impactAnalysisDbServiceParam, String requestId,
			SessionDetails session);

	public void getNepSiaDetails(List<ImpactAnalysisDbServiceParam> impactAnalysisDbServiceParam, String requestId,
			SessionDetails session);

	public NepResponse saveNePmData(NePmDataParams nePmDataParams, SessionDetails session) throws NepFault;

	public NodePmDataTo exportNePmData(NodePmDataParams nodePmDataParams, SessionDetails session) throws NepFault;

	public String createNEPProject(CreateNEPProjectParam nepProjectTO, SessionDetails session) throws NepFault;

	public NepResponse initiateResourceDesign(String parentMpiId, SessionDetails session) throws NepFault;

	public List<MpiDesignTO> retrieveResourceDesignBOQ(String mpiId, String dependentMpiRequired,
			SessionDetails session) throws NepFault;

	public NepResponse completeProject(UpdateNEPProjectParam nepProjectTO, SessionDetails session) throws NepFault;

	public NepResponse finalizeAsBuilt(List<FinalAsBuiltParam> finalAsBuiltParam, SessionDetails session)
			throws NepFault;

	public NepResponse sendInitialBoq(List<BoqParams> boqParamsList, SessionDetails session) throws NepFault;

	public List<DiscrepancyReportTO> retrieveDiscrepancyReport(String mpiId, String dependentMPIRequired,
			SessionDetails session) throws NepFault;

	public NepResponse createMpi(CreateMpiParam createMpiParam, SessionDetails session) throws NepFault;

	public SiteTO getSiteDetails(String siteId, SessionDetails session) throws NepFault;

	public List<SiteComponentTO> retrieveNode(String siteId, SessionDetails session) throws NepFault;

	public List<NepMetaInfo> getSiteMetaInfo(String siteId, SessionDetails session) throws NepFault;

	public List<SiteInventoryTO> getSiteInventory(String siteId, SessionDetails session) throws NepFault;

	public List<SiteTO> retrieveSite(SiteSearchParam siteSearchParam,
			List<CustomizedAttributeFilterInput> CustomizedAttributeFilterInput,
			SiteCoordinateSystem siteCoordinateSystem, SessionDetails session) throws NepFault;

	public CreateSiteNepResponse createSite(CreateSiteParams createSiteParams,
			SiteCoordinateSystem siteCoordinateSystem, SessionDetails session) throws NepFault;

	public CreateSiteNepResponse createSiteExtended(CreateSiteExtendedParams createSiteExtendedParams,
			SiteCoordinateSystem siteCoordinateSystem, SessionDetails session) throws NepFault;

	public void updateSiteStatus(SiteStatusParams siteStatusParams, SessionDetails session) throws NepFault;

	public void massiveSiteStatusUpdate(List<SiteStatusParams> siteStatusParamsList, SessionDetails session)
			throws NepFault;

	public SiteCoordinateTO getSiteByCoordinates(SiteCoordinateParams siteCoordinateParams,
			SiteCoordinateSystem siteCoordinateSystem, SessionDetails session) throws NepFault;

	public void updateSiteMetaInfo(NepMetaInfo nepMetaInfo, SessionDetails session) throws NepFault;

	public NepResponse updateSite(CreateSiteParams createSiteParams, SiteCoordinateSystem siteCoordinateSystem,
			SessionDetails session) throws NepFault;

	public void massiveSiteCreateOrUpdate(List<CreateSiteParams> createSiteParamsList,
			SiteCoordinateSystem siteCoordinateSystem, SessionDetails session) throws NepFault;

	public List<LocationTO> getSitesMasterDB(SiteFilteringInput siteFiltiringInput, SessionDetails session)
			throws NepFault;

	public List<ImpactedServiceTO> getServicesImpactedByResourceFailure(String elementType, String elementId,
			String neType, String subElementId, SessionDetails session) throws NepFault;

	public List<TopologyBasedImpactedNeTO> getTopologyBasedResourcesImpactedByResourceFailure(String elementType,
			String elementId, String neType, String subElementId, SessionDetails session) throws NepFault;

	public List<TopologyBasedImpactedNeTO> getTopologyBasedResourcesImpactedByMultipleResourceFailure(
			List<ImpactAnalysisElement> failingRessources, SessionDetails session) throws NepFault;

	public List<ImpactedNeTO> getServiceDependencyResourcesImpactedByResourceFailure(String elementType,
			String elementId, String neType, String subElementId, SessionDetails session) throws NepFault;

	public List<ImpactedServiceTO> getServicesImpactedByMultipleResourcesFailure(
			List<ImpactAnalysisElement> failingRessources, SessionDetails session) throws NepFault;

	public List<RcaBasedTopologyTO> getTopologyBasedRCA(List<ImpactAnalysisElement> failingResources, double tolerance,
			SessionDetails session) throws NepFault;

	public RiaForManualTtTo getRiaForManualTt(RiaForManualTtParam riaForManualTtParam, SessionDetails session)
			throws NepFault;

	public TroubleTicketEnrichmentTo getTroubleTicketEnrichment(
			TroubleTicketEnrichmentParam troubleTicketEnrichmentParam, SessionDetails session) throws NepFault;

	public NepResponse allocateResources(String subscriberNumber, String reservationID, SessionDetails session)
			throws NepFault;

	public NepResponse reAllocateResources(String subscriberNumber, String action, SessionDetails session)
			throws NepFault;

	public FetchNetworkDetailsTo fetchNetworkDetails(String subscriberNumber, SessionDetails session) throws NepFault;

	List<String> getPossibleNodes(PossibleNodeType node1Type, String typeCategory, String exchangeCode,
			String parentName, String versionName) throws UcmdbException;

}
