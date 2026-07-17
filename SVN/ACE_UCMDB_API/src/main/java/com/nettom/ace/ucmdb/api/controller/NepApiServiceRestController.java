package com.nettom.ace.ucmdb.api.controller;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mobinets.nep.api.dto.BoardRequestDTO;
import com.mobinets.nep.api.dto.CompleteProjectDTO;
import com.mobinets.nep.api.dto.CreateBoardDTO;
import com.mobinets.nep.api.dto.CreateMpiDTO;
import com.mobinets.nep.api.dto.CreateNepProjectDTO;
import com.mobinets.nep.api.dto.CreateNodeDTO;
import com.mobinets.nep.api.dto.CreateOmantelItemCodeDTO;
import com.mobinets.nep.api.dto.CreateShelfRequestDTO;
import com.mobinets.nep.api.dto.CreateSiteDTO;
import com.mobinets.nep.api.dto.CreateSiteExtendedDTO;
import com.mobinets.nep.api.dto.ExportNePmDataDTO;
import com.mobinets.nep.api.dto.FinalizeAsBuiltDTO;
import com.mobinets.nep.api.dto.GetBoardDetailsDTO;
import com.mobinets.nep.api.dto.GetLinkDetailsDTO;
import com.mobinets.nep.api.dto.GetNEByNameDTO;
import com.mobinets.nep.api.dto.GetNEByUniqueIDDTO;
import com.mobinets.nep.api.dto.GetNEDetailsDTO;
import com.mobinets.nep.api.dto.GetNEParentSiteDTO;
import com.mobinets.nep.api.dto.GetNETypeByIdDTO;
import com.mobinets.nep.api.dto.GetNepIaDetailsRequest;
import com.mobinets.nep.api.dto.GetPortDetailsDTO;
import com.mobinets.nep.api.dto.GetSiteByCoordinatesDTO;
import com.mobinets.nep.api.dto.GetSitesMasterDBDTO;
import com.mobinets.nep.api.dto.LogCrTaskDTO;
import com.mobinets.nep.api.dto.MassiveSiteCreateOrUpdateDTO;
import com.mobinets.nep.api.dto.MassiveSiteStatusUpdateDTO;
import com.mobinets.nep.api.dto.RetrieveSiteDTO;
import com.mobinets.nep.api.dto.RiaForManualTtDTO;
import com.mobinets.nep.api.dto.SaveNePmDataDTO;
import com.mobinets.nep.api.dto.SendInitialBoqDTO;
import com.mobinets.nep.api.dto.ServicesImpactedByMultipleResourcesFailureDTO;
import com.mobinets.nep.api.dto.TopologyBasedRCADTO;
import com.mobinets.nep.api.dto.TopologyBasedResourcesFailureDTO;
import com.mobinets.nep.api.dto.TroubleTicketEnrichmentDTO;
import com.mobinets.nep.api.dto.UpdateAssetIdentifierDTO;
import com.mobinets.nep.api.dto.UpdateBoardDTO;
import com.mobinets.nep.api.dto.UpdateCrStatusDTO;
import com.mobinets.nep.api.dto.UpdateNEMetaInfoDTO;
import com.mobinets.nep.api.dto.UpdateNEStatusDTO;
import com.mobinets.nep.api.dto.UpdateShelfDTO;
import com.mobinets.nep.api.dto.UpdateSiteDTO;
import com.mobinets.nep.api.dto.UpdateSiteMetaInfoDTO;
import com.mobinets.nep.api.dto.UpdateSiteStatusDTO;
import com.mobinets.nep.api.dto.UpdateTicketsStatusDTO;
import com.mobinets.nep.api.model.AssetClassificationTo;
import com.mobinets.nep.api.model.BoardDetailsTO;
import com.mobinets.nep.api.model.BoardTO;
import com.mobinets.nep.api.model.CreateNeNepResponse;
import com.mobinets.nep.api.model.CreateSiteNepResponse;
import com.mobinets.nep.api.model.DiscrepancyReportTO;
import com.mobinets.nep.api.model.ElementCatalogueTO;
import com.mobinets.nep.api.model.FetchNetworkDetailsTo;
import com.mobinets.nep.api.model.HWElementTO;
import com.mobinets.nep.api.model.ImpactedNeTO;
import com.mobinets.nep.api.model.ImpactedServiceTO;
import com.mobinets.nep.api.model.LinkDetailsTO;
import com.mobinets.nep.api.model.LocationTO;
import com.mobinets.nep.api.model.MpiDesignTO;
import com.mobinets.nep.api.model.NEDetailsTO;
import com.mobinets.nep.api.model.NEHWInventory;
import com.mobinets.nep.api.model.NETO;
import com.mobinets.nep.api.model.NepFault;
import com.mobinets.nep.api.model.NepMetaInfo;
import com.mobinets.nep.api.model.NepResponse;
import com.mobinets.nep.api.model.NodePmDataTo;
import com.mobinets.nep.api.model.PortTO;
import com.mobinets.nep.api.model.RcaBasedTopologyTO;
import com.mobinets.nep.api.model.RiaForManualTtTo;
import com.mobinets.nep.api.model.SessionDetails;
import com.mobinets.nep.api.model.ShelfTO;
import com.mobinets.nep.api.model.SiteComponentTO;
import com.mobinets.nep.api.model.SiteCoordinateTO;
import com.mobinets.nep.api.model.SiteInventoryTO;
import com.mobinets.nep.api.model.SiteTO;
import com.mobinets.nep.api.model.TopologyBasedImpactedNeTO;
import com.mobinets.nep.api.model.TroubleTicketEnrichmentTo;
import com.nettom.ace.ucmdb.api.service.NepApiService;

@RestController
@RequestMapping("/nepApiService")
public class NepApiServiceRestController {

	private static Logger log = LoggerFactory.getLogger(NepApiServiceRestController.class);

	private NepApiService nepApiService;

	@Autowired
	public NepApiServiceRestController(NepApiService nepApiService) {
		this.nepApiService = nepApiService;
	}

	@PostMapping(value = "/getShelf", produces = "application/json")
	public ResponseEntity<?> getShelf(@RequestParam String neId, @RequestParam String neType,
			@RequestParam Integer cabinetIndex, @RequestParam Integer shelfIndex, @RequestBody SessionDetails session)
			throws NepFault {

		log.info(">>> getShelf called with neId: {}, neType: {}, cabinetIndex: {}, shelfIndex: {}, versionId: {}", neId,
				neType, cabinetIndex, shelfIndex, session);
		ShelfTO shelfBean = nepApiService.getShelf(neId, neType, cabinetIndex, shelfIndex, session);
		return ResponseEntity.ok(shelfBean);

	}

	@PostMapping(value = "/getBoard", produces = "application/json")
	public ResponseEntity<?> getBoard(@RequestBody BoardRequestDTO request) throws NepFault {

		log.info(">>> getBoard called with params: {}, versionId: {}", request.getGetBoardParams(),
				request.getSession().getVersion());
		BoardTO boardBean = nepApiService.getBoard(request.getGetBoardParams(), request.getSession());
		return ResponseEntity.ok(boardBean);
	}

	@PostMapping(value = "/getElementByUniqueID", produces = "application/json")
	public ResponseEntity<?> getElementByUniqueID(@RequestParam String uniqueIDType, @RequestParam String uniqueID,
			@RequestBody SessionDetails session) throws NepFault {

		log.info(">>> getElementByUniqueID called with uniqueIDType: {}, uniqueID: {}, versionId: {}", uniqueIDType,
				uniqueID, session);
		HWElementTO element = nepApiService.getElementByUniqueID(uniqueIDType, uniqueID, session);
		return ResponseEntity.ok(element);

	}

	@PostMapping(value = "/createShelf", produces = "application/json")
	public ResponseEntity<?> createShelf(@RequestBody CreateShelfRequestDTO request) throws NepFault {

		log.info(">>> createShelf called with params: {}, versionId: {}", request.getCreateShelfParams(),
				request.getSession().getVersion());
		nepApiService.createShelf(request.getCreateShelfParams(), request.getSession());
		return ResponseEntity.ok().build();
	}

	@PostMapping(value = "/createBoard", produces = "application/json")
	public ResponseEntity<?> createBoard(@RequestBody CreateBoardDTO request) throws NepFault {

		log.info(">>> createBoard called with params: {}, versionId: {}", request.getCreateBoardParams(),
				request.getSession().getVersion());
		nepApiService.createBoard(request.getCreateBoardParams(), request.getSession());
		return ResponseEntity.ok().build();
	}

	@PutMapping("/updateShelf")
	public ResponseEntity<?> updateShelf(@RequestBody UpdateShelfDTO request) throws NepFault {

		log.info(">>> updateShelf called with neId: {}, shelfKey: {}, attribute: {}, session: {}", request.getNeId(),
				request.getShelfKey(), request.getAttribute(), request.getSession());

		nepApiService.updateShelf(request.getNeId(), request.getNeType(), request.getShelfKey(), request.getAttribute(),
				request.getValue(), request.getSession());

		return ResponseEntity.ok().build();
	}

	@PutMapping(value = "/updateBoard", produces = "application/json")
	public ResponseEntity<?> updateBoard(@RequestBody UpdateBoardDTO request) throws NepFault {
		log.info(">>> updateBoard called with neId: {}, neType: {}, boardKey: {}, attribute: {}, value: {}",
				request.getNeId(), request.getNeType(), request.getBoardKey(), request.getAttribute(),
				request.getValue());

		nepApiService.updateBoard(request.getNeId(), request.getNeType(), request.getBoardKey(), request.getAttribute(),
				request.getValue(), request.getSession());

		return ResponseEntity.ok().build();
	}

	@PostMapping(value = "/getBoardDetails", produces = "application/json")
	public ResponseEntity<?> getBoardDetails(@RequestBody GetBoardDetailsDTO request) throws NepFault {

		log.info(">>> getBoardDetails called with elemenType: {}, elementId: {}, neType: {}, subElementId: {}",
				request.getElemenType(), request.getElementId(), request.getNeType(), request.getSubElementId());

		BoardDetailsTO boardDetails = nepApiService.getBoardDetails(request.getElemenType(), request.getElementId(),
				request.getNeType(), request.getSubElementId(), request.getSession());

		return ResponseEntity.ok(boardDetails);
	}

	@PostMapping(value = "/getPortDetails", produces = "application/json")
	public ResponseEntity<?> getPortDetails(@RequestBody GetPortDetailsDTO request) throws NepFault {

		log.info(
				">>> getPortDetails called with elementType: {}, elementId: {}, neType: {}, subElementId: {}, session: {}",
				request.getElementType(), request.getElementId(), request.getNeType(), request.getSubElementId(),
				request.getSession());

		PortTO portDetails = nepApiService.getPortDetails(request.getElementType(), request.getElementId(),
				request.getNeType(), request.getSubElementId(), request.getSession());
		return ResponseEntity.ok(portDetails);
	}

	@PostMapping(value = "/getLinkDetails", produces = "application/json")
	public ResponseEntity<?> getLinkDetails(@RequestBody GetLinkDetailsDTO request) throws NepFault {

		log.info(">>> getLinkDetails called with elementType: {}, elementId: {}, neType: {}, session: {}",
				request.getElementType(), request.getElementId(), request.getNeType(), request.getSession());

		LinkDetailsTO linkDetails = nepApiService.getLinkDetails(request.getElementType(), request.getElementId(),
				request.getNeType(), request.getSession());

		return ResponseEntity.ok(linkDetails);
	}

	@PostMapping(value = "/logCrTask", produces = "application/json")
	public ResponseEntity<?> logCrTask(@RequestBody LogCrTaskDTO request) throws NepFault {

		log.info(">>> logCrTask called with params: {}, session: {}", request.getLogCrTaskParams(),
				request.getSession());

		NepResponse response = nepApiService.logCrTask(request.getLogCrTaskParams(), request.getSession());

		return ResponseEntity.ok(response);
	}

	@PutMapping(value = "/updateCrStatus", produces = "application/json")
	public ResponseEntity<?> updateCrStatus(@RequestBody UpdateCrStatusDTO request) throws NepFault {

		log.info(">>> updateCrStatus called with params: {}, session: {}", request.getUpdateCrStatusParams(),
				request.getSession());

		NepResponse response = nepApiService.updateCrStatus(request.getUpdateCrStatusParams(), request.getSession());

		return ResponseEntity.ok(response);
	}

	@PutMapping(value = "/updateTicketsStatus", produces = "application/json")
	public ResponseEntity<?> updateTicketsStatus(@RequestBody UpdateTicketsStatusDTO request) throws NepFault {

		log.info(">>> updateTicketsStatus called with {} tickets, session: {}",
				request.getUpdateTicketsStatusParam().size(), request.getSession());

		NepResponse response = nepApiService.updateTicketsStatus(request.getUpdateTicketsStatusParam(),
				request.getSession());

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/getNEParentSite", produces = "application/json")
	public ResponseEntity<?> getNEParentSite(@RequestBody GetNEParentSiteDTO request) throws NepFault {

		log.info(">>> getNEParentSite called with neId: {}, neType: {}, session: {}", request.getNeId(),
				request.getNeType(), request.getSession());

		SiteTO site = nepApiService.getNEParentSite(request.getNeId(), request.getNeType(), request.getSession());

		return ResponseEntity.ok(site);
	}

	@PostMapping(value = "/getNEByName", produces = "application/json")
	public ResponseEntity<?> getNEByName(@RequestBody GetNEByNameDTO request) throws NepFault {

		log.info(">>> getNEByName called with neName: {}, domain: {}, vendor: {}, model: {}, session: {}",
				request.getNeName(), request.getDomain(), request.getVendor(), request.getModel(),
				request.getSession());

		Collection<NETO> neList = nepApiService.getNEByName(request.getNeName(), request.getDomain(),
				request.getVendor(), request.getModel(), request.getSession());

		return ResponseEntity.ok(neList);
	}

	@PostMapping(value = "/getNETypeByID", produces = "application/json")
	public ResponseEntity<?> getNETypeByID(@RequestBody GetNETypeByIdDTO request) throws NepFault {

		log.info(">>> getNETypeByID called with neId: {}, vendor: {}, domain: {}, session: {}", request.getNeId(),
				request.getVendor(), request.getDomain(), request.getSession());

		Collection<NETO> neTypes = nepApiService.getNETypeByID(request.getNeId(), request.getVendor(),
				request.getDomain(), request.getSession());

		return ResponseEntity.ok(neTypes);
	}

	@PostMapping(value = "/getNEByUniqueID", produces = "application/json")
	public ResponseEntity<?> getNEByUniqueID(@RequestBody GetNEByUniqueIDDTO request) throws NepFault {

		log.info(">>> getNEByUniqueID called with type: {}, id: {}, session: {}", request.getUniqueIdType(),
				request.getUniqueId(), request.getSession());

		NETO ne = nepApiService.getNEByUniqueID(request.getUniqueIdType(), request.getUniqueId(), request.getSession());

		return ResponseEntity.ok(ne);
	}

	@PostMapping(value = "/getGlobalDetails", produces = "application/json")
	public ResponseEntity<?> getNEGlobalDetails(@RequestParam String neId, @RequestParam String neType,
			@RequestBody SessionDetails session) throws NepFault {

		SiteComponentTO result = nepApiService.getNEGlobalDetails(neId, neType, session);
		return ResponseEntity.ok(result);

	}

	@PostMapping(value = "/getHWInventory", produces = "application/json")
	public ResponseEntity<?> getNEHWInventory(@RequestParam String neId, @RequestParam String neType,
			@RequestBody SessionDetails session) throws NepFault {

		List<NEHWInventory> result = nepApiService.getNEHWInventory(neId, neType, session);
		return ResponseEntity.ok(result);
	}

	@PostMapping(value = "/getMetaInfo", produces = "application/json")
	public ResponseEntity<?> getNEMetaInfo(@RequestParam String neId, @RequestParam String neType,
			@RequestBody SessionDetails session) throws NepFault {

		List<NepMetaInfo> result = nepApiService.getNEMetaInfo(neId, neType, session);
		return ResponseEntity.ok(result);
	}

	@PutMapping(value = "/updateStatus", produces = "application/json")
	public ResponseEntity<?> updateNEStatus(@RequestBody UpdateNEStatusDTO request) throws NepFault {

		log.info(">>> updateNEStatus called with neId: {}, neType: {}, status: {}, session: {}", request.getNeId(),
				request.getNeType(), request.getStatus(), request.getSession());

		nepApiService.updateNEStatus(request.getNeId(), request.getNeType(), request.getStatus(), request.getSession());

		return ResponseEntity.ok().build();
	}

	@PutMapping(value = "/updateMetaInfo", produces = "application/json")
	public ResponseEntity<?> updateNEMetaInfo(@RequestBody UpdateNEMetaInfoDTO request) throws NepFault {
		log.info(">>> updateNEMetaInfo called with neId: {}, neType: {}, infos size: {}, session: {}",
				request.getNeId(), request.getNeType(), request.getInfos() != null ? request.getInfos().size() : 0,
				request.getSession());

		nepApiService.updateNEMetaInfo(request.getNeId(), request.getNeType(), request.getInfos(),
				request.getSession());

		return ResponseEntity.ok().build();
	}

	@PostMapping(value = "/createNode", produces = "application/json")
	public ResponseEntity<?> createNode(@RequestBody CreateNodeDTO request) throws NepFault {

		log.info(">>> createNode called with params: {}, session: {}", request.getCreateNeParam(),
				request.getSession());
		CreateNeNepResponse response = nepApiService.createNode(request.getCreateNeParam(), request.getSession());
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/getNEDetails", produces = "application/json")
	public ResponseEntity<?> getNEDetails(@RequestBody GetNEDetailsDTO request) throws NepFault {

		log.info(">>> getNEDetails called with elemenType: {}, neObjectId: {}, neType: {}, session: {}",
				request.getElemenType(), request.getNeObjectId(), request.getNeType(), request.getSession());

		NEDetailsTO details = nepApiService.getNEDetails(request.getElemenType(), request.getNeObjectId(),
				request.getNeType(), request.getSession());

		return ResponseEntity.ok(details);
	}

	@PostMapping(value = "/getAssetClassification", produces = "application/json")
	public ResponseEntity<?> retrieveAssetClassification(@RequestParam String assetClassificationFlag,
			@RequestBody SessionDetails session) throws NepFault {

		List<AssetClassificationTo> result = nepApiService.retrieveAssetClassification(assetClassificationFlag,
				session);
		return ResponseEntity.ok(result);

	}

	@PostMapping(value = "/getOmantelItemCode", produces = "application/json")
	public ResponseEntity<?> retrieveOmantelItemCode(@RequestParam String frameAgreementId,
			@RequestBody SessionDetails session) throws NepFault {

		List<ElementCatalogueTO> result = nepApiService.retrieveOmantelItemCode(frameAgreementId, session);
		return ResponseEntity.ok(result);
	}

	@PutMapping(value = "/updateAssetIdentifier", produces = "application/json")
	public ResponseEntity<?> updateAssetIdentifier(@RequestBody UpdateAssetIdentifierDTO request) throws NepFault {

		log.info(">>> updateAssetIdentifier called with param: {}, session: {}", request.getUpdateAssetIdParam(),
				request.getSession());

		NepResponse response = nepApiService.updateAssetIdentifier(request.getUpdateAssetIdParam(),
				request.getSession());

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/createOmantelItemCode", produces = "application/json")
	public ResponseEntity<?> createOmantelItemCode(@RequestBody CreateOmantelItemCodeDTO request) throws NepFault {

		log.info(">>> createOmantelItemCode called with {} items, session: {}", request.getParams().size(),
				request.getSession());

		NepResponse response = nepApiService.createOmantelItemCode(request.getParams(), request.getSession());
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/getNepRiaDetails", produces = "application/json")
	public ResponseEntity<?> getNepRiaDetails(@RequestBody GetNepIaDetailsRequest request) {

		log.info(">>> getNepRiaDetails called with requestId: {}, params: {}, session: {}", request.getRequestId(),
				request.getParams().size(), request.getSession());

		nepApiService.getNepRiaDetails(request.getParams(), request.getRequestId(), request.getSession());
		return ResponseEntity.ok().build();
	}

	@PostMapping(value = "/getNepSiaDetails", produces = "application/json")
	public ResponseEntity<?> getNepSiaDetails(@RequestBody GetNepIaDetailsRequest request) {

		log.info(">>> getNepSiaDetails called with requestId: {}, params: {}, session: {}", request.getRequestId(),
				request.getParams().size(), request.getSession());

		nepApiService.getNepSiaDetails(request.getParams(), request.getRequestId(), request.getSession());
		return ResponseEntity.ok().build();
	}

	@PostMapping(value = "/saveNePmData", produces = "application/json")
	public ResponseEntity<?> saveNePmData(@RequestBody SaveNePmDataDTO request) throws NepFault {

		log.info(">>> saveNePmData called with params: {}, session: {}", request.getParams(), request.getSession());

		NepResponse response = nepApiService.saveNePmData(request.getParams(), request.getSession());
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/exportNePmData", produces = "application/json")
	public ResponseEntity<?> exportNePmData(@RequestBody ExportNePmDataDTO request) throws NepFault {

		log.info(">>> exportNePmData called with params: {}, session: {}", request.getParams(), request.getSession());

		NodePmDataTo response = nepApiService.exportNePmData(request.getParams(), request.getSession());
		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/createNEPProject", produces = "application/json")
	public ResponseEntity<?> createNepProject(@RequestBody CreateNepProjectDTO request) throws NepFault {

		log.info(">>> createNepProject called with projectParam: {}, session: {}", request.getProjectParam(),
				request.getSession());

		String projectId = nepApiService.createNEPProject(request.getProjectParam(), request.getSession());
		return ResponseEntity.ok(Collections.singletonMap("projectId", projectId));
	}

	@PostMapping(value = "/initiateResourceDesign", produces = "application/json")
	public ResponseEntity<?> initiateResourceDesign(@RequestParam String parentMpiId,
			@RequestBody SessionDetails session) throws NepFault {

		NepResponse response = nepApiService.initiateResourceDesign(parentMpiId, session);
		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/retrieveResourceDesignBOQ", produces = "application/json")
	public ResponseEntity<?> retrieveResourceDesignBOQ(@RequestParam String mpiId,
			@RequestParam String dependentMpiRequired, @RequestBody SessionDetails session) throws NepFault {

		List<MpiDesignTO> design = nepApiService.retrieveResourceDesignBOQ(mpiId, dependentMpiRequired, session);
		return ResponseEntity.ok(design);
	}

	@PostMapping(value = "/completeProject", produces = "application/json")
	public ResponseEntity<?> completeProject(@RequestBody CompleteProjectDTO request) throws NepFault {

		log.info(">>> completeProject called with projectId: {}, session: {}", request.getNepProjectTO().getProjectId(),
				request.getSession());

		NepResponse response = nepApiService.completeProject(request.getNepProjectTO(), request.getSession());

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/finalizeAsBuilt", produces = "application/json")
	public ResponseEntity<?> finalizeAsBuilt(@RequestBody FinalizeAsBuiltDTO request) throws NepFault {

		log.info(">>> finalizeAsBuilt called with {} items, session: {}", request.getFinalAsBuiltParam().size(),
				request.getSession());

		NepResponse response = nepApiService.finalizeAsBuilt(request.getFinalAsBuiltParam(), request.getSession());

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/sendInitialBoq", produces = "application/json")
	public ResponseEntity<?> sendInitialBoq(@RequestBody SendInitialBoqDTO request) throws NepFault {

		log.info(">>> sendInitialBoq called with {} items, session: {}", request.getBoqParamsList().size(),
				request.getSession());

		NepResponse response = nepApiService.sendInitialBoq(request.getBoqParamsList(), request.getSession());

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/retrieveDiscrepancyReport", produces = "application/json")
	public ResponseEntity<?> retrieveDiscrepancyReport(@RequestParam String mpiId,
			@RequestParam String dependentMPIRequired, @RequestBody SessionDetails session) throws NepFault {

		log.info(">>> retrieveDiscrepancyReport called with mpiId: {}, dependentMPIRequired: {}, session: {}", mpiId,
				dependentMPIRequired, session);

		List<DiscrepancyReportTO> reports = nepApiService.retrieveDiscrepancyReport(mpiId, dependentMPIRequired,
				session);

		return ResponseEntity.ok(reports);
	}

	@PostMapping(value = "/createMpi", produces = "application/json")
	public ResponseEntity<?> createMpi(@RequestBody CreateMpiDTO request) throws NepFault {

		log.info(">>> createMpi called with createMpiParam: {}, session: {}", request.getCreateMpiParam(),
				request.getSession());

		NepResponse response = nepApiService.createMpi(request.getCreateMpiParam(), request.getSession());

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/getSiteDetails", produces = "application/json")
	public ResponseEntity<?> getSiteDetails(@RequestParam String siteId, @RequestBody SessionDetails session)
			throws NepFault {

		log.info(">>> getSiteDetails called with siteId: {}, session: {}", siteId, session);

		SiteTO siteDetails = nepApiService.getSiteDetails(siteId, session);

		return ResponseEntity.ok(siteDetails);
	}

	@PostMapping(value = "/retrieveNode", produces = "application/json")
	public ResponseEntity<?> retrieveNode(@RequestParam String siteId, @RequestBody SessionDetails session)
			throws NepFault {

		log.info(">>> retrieveNode called with siteId: {}, session: {}", siteId, session);

		List<SiteComponentTO> nodes = nepApiService.retrieveNode(siteId, session);

		return ResponseEntity.ok(nodes);
	}

	@PostMapping(value = "/getSiteMetaInfo", produces = "application/json")
	public ResponseEntity<?> getSiteMetaInfo(@RequestParam String siteId, @RequestBody SessionDetails session)
			throws NepFault {

		log.info(">>> getSiteMetaInfo called with siteId: {}, session: {}", siteId, session);

		List<NepMetaInfo> metaInfo = nepApiService.getSiteMetaInfo(siteId, session);

		return ResponseEntity.ok(metaInfo);
	}

	@PostMapping(value = "/getSiteInventory", produces = "application/json")
	public ResponseEntity<?> getSiteInventory(@RequestParam String siteId, @RequestBody SessionDetails session)
			throws NepFault {

		log.info(">>> getSiteInventory called with siteId: {}, session: {}", siteId, session);

		List<SiteInventoryTO> inventory = nepApiService.getSiteInventory(siteId, session);

		return ResponseEntity.ok(inventory);
	}

	@PostMapping(value = "/retrieveSite", produces = "application/json")
	public ResponseEntity<?> retrieveSite(@RequestBody RetrieveSiteDTO request) throws NepFault {

		log.info(">>> retrieveSite called with siteSearchParam: {}, session: {}", request.getSiteSearchParam(),
				request.getSession());

		List<SiteTO> sites = nepApiService.retrieveSite(request.getSiteSearchParam(),
				request.getCustomizedAttributeFilterInput(), request.getSiteCoordinateSystem(), request.getSession());

		return ResponseEntity.ok(sites);
	}

	@PostMapping(value = "/createSite", produces = "application/json")
	public ResponseEntity<?> createSite(@RequestBody CreateSiteDTO request) throws NepFault {

		log.info(">>> createSite called with createSiteParams: {}, session: {}", request.getCreateSiteParams(),
				request.getSession());

		CreateSiteNepResponse response = nepApiService.createSite(request.getCreateSiteParams(),
				request.getSiteCoordinateSystem(), request.getSession());

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/createSiteExtended", produces = "application/json")
	public ResponseEntity<?> createSiteExtended(@RequestBody CreateSiteExtendedDTO request) throws NepFault {

		log.info(">>> createSiteExtended called with createSiteExtendedParams: {}, session: {}",
				request.getCreateSiteExtendedParams(), request.getSession());

		CreateSiteNepResponse response = nepApiService.createSiteExtended(request.getCreateSiteExtendedParams(),
				request.getSiteCoordinateSystem(), request.getSession());

		return ResponseEntity.ok(response);
	}

	@PutMapping(value = "/updateSiteStatus", produces = "application/json")
	public ResponseEntity<?> updateSiteStatus(@RequestBody UpdateSiteStatusDTO request) throws NepFault {

		log.info(">>> updateSiteStatus called with siteStatusParams: {}, session: {}", request.getSiteStatusParams(),
				request.getSession());

		nepApiService.updateSiteStatus(request.getSiteStatusParams(), request.getSession());

		return ResponseEntity.ok().build();
	}

	@PutMapping(value = "/massiveSiteStatusUpdate", produces = "application/json")
	public ResponseEntity<?> massiveSiteStatusUpdate(@RequestBody MassiveSiteStatusUpdateDTO request) throws NepFault {
		log.info(">>> massiveSiteStatusUpdate called with {} sites, session: {}",
				request.getSiteStatusParamsList().size(), request.getSession());

		nepApiService.massiveSiteStatusUpdate(request.getSiteStatusParamsList(), request.getSession());
		return ResponseEntity.ok().build(); // Only returns if no exception
	}

	@PostMapping(value = "/getSiteByCoordinates", produces = "application/json")
	public ResponseEntity<?> getSiteByCoordinates(@RequestBody GetSiteByCoordinatesDTO request) throws NepFault {

		log.info(">>> getSiteByCoordinates called with coordinates: {}, session: {}", request.getSiteCoordinateParams(),
				request.getSession());

		SiteCoordinateTO site = nepApiService.getSiteByCoordinates(request.getSiteCoordinateParams(),
				request.getSiteCoordinateSystem(), request.getSession());

		return ResponseEntity.ok(site);
	}

	@PutMapping(value = "/updateSiteMetaInfo", produces = "application/json")
	public ResponseEntity<?> updateSiteMetaInfo(@RequestBody UpdateSiteMetaInfoDTO request) throws NepFault {

		log.info(">>> updateSiteMetaInfo called with nepMetaInfo: {}, session: {}", request.getNepMetaInfo(),
				request.getSession());

		nepApiService.updateSiteMetaInfo(request.getNepMetaInfo(), request.getSession());

		return ResponseEntity.ok().build();
	}

	@PutMapping(value = "/updateSite", produces = "application/json")
	public ResponseEntity<?> updateSite(@RequestBody UpdateSiteDTO request) throws NepFault {

		log.info(">>> updateSite called with createSiteParams: {}, session: {}", request.getCreateSiteParams(),
				request.getSession());

		NepResponse response = nepApiService.updateSite(request.getCreateSiteParams(),
				request.getSiteCoordinateSystem(), request.getSession());

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/massiveSiteCreateOrUpdate", produces = "application/json")
	public ResponseEntity<?> massiveSiteCreateOrUpdate(@RequestBody MassiveSiteCreateOrUpdateDTO request)
			throws NepFault {

		log.info(">>> massiveSiteCreateOrUpdate called with {} sites, session: {}",
				request.getCreateSiteParamsList().size(), request.getSession());

		nepApiService.massiveSiteCreateOrUpdate(request.getCreateSiteParamsList(), request.getSiteCoordinateSystem(),
				request.getSession());

		return ResponseEntity.ok().build();
	}

	@PostMapping(value = "/getSitesMasterDB", produces = "application/json")
	public ResponseEntity<?> getSitesMasterDB(@RequestBody GetSitesMasterDBDTO request) throws NepFault {

		log.info(">>> getSitesMasterDB called with siteFilteringInput: {}, session: {}",
				request.getSiteFiltiringInput(), request.getSession());

		List<LocationTO> locations = nepApiService.getSitesMasterDB(request.getSiteFiltiringInput(),
				request.getSession());

		return ResponseEntity.ok(locations);
	}

	@PostMapping(value = "/getServicesImpactedByResourceFailure", produces = "application/json")
	public ResponseEntity<?> getServicesImpactedByResourceFailure(@RequestParam String elementType,
			@RequestParam String elementId, @RequestParam String neType, @RequestParam String subElementId,
			@RequestBody SessionDetails session) throws NepFault {

		log.info(
				">>> getServicesImpactedByResourceFailure called with elementType: {}, elementId: {}, neType: {}, subElementId: {}, session: {}",
				elementType, elementId, neType, subElementId, session);

		List<ImpactedServiceTO> services = nepApiService.getServicesImpactedByResourceFailure(elementType, elementId,
				neType, subElementId, session);

		return ResponseEntity.ok(services);
	}

	@PostMapping(value = "/getTopologyBasedResourcesImpactedByResourceFailure", produces = "application/json")
	public ResponseEntity<?> getTopologyBasedResourcesImpactedByResourceFailure(@RequestParam String elementType,
			@RequestParam String elementId, @RequestParam String neType, @RequestParam String subElementId,
			@RequestBody SessionDetails session) throws NepFault {

		log.info(
				">>> getTopologyBasedResourcesImpactedByResourceFailure called with elementType: {}, elementId: {}, neType: {}, subElementId: {}, session: {}",
				elementType, elementId, neType, subElementId, session);

		List<TopologyBasedImpactedNeTO> resources = nepApiService.getTopologyBasedResourcesImpactedByResourceFailure(
				elementType, elementId, neType, subElementId, session);

		return ResponseEntity.ok(resources);
	}

	@PostMapping(value = "/getTopologyBasedResourcesImpactedByMultipleResourceFailure", produces = "application/json")
	public ResponseEntity<?> getTopologyBasedResourcesImpactedByMultipleResourceFailure(
			@RequestBody TopologyBasedResourcesFailureDTO request) throws NepFault {
		log.info(">>> getTopologyBasedResourcesImpactedByMultipleResourceFailure called with {} resources, session: {}",
				request.getFailingRessources().size(), request.getSession());

		List<TopologyBasedImpactedNeTO> resources = nepApiService
				.getTopologyBasedResourcesImpactedByMultipleResourceFailure(request.getFailingRessources(),
						request.getSession());

		return ResponseEntity.ok(resources);
	}

	@PostMapping(value = "/getServiceDependencyResourcesImpactedByResourceFailure", produces = "application/json")
	public ResponseEntity<?> getServiceDependencyResourcesImpactedByResourceFailure(@RequestParam String elementType,
			@RequestParam String elementId, @RequestParam String neType, @RequestParam String subElementId,
			@RequestBody SessionDetails session) throws NepFault {

		log.info(
				">>> getServiceDependencyResourcesImpactedByResourceFailure called with elementType: {}, elementId: {}, neType: {}, subElementId: {}, session: {}",
				elementType, elementId, neType, subElementId, session);

		List<ImpactedNeTO> resources = nepApiService.getServiceDependencyResourcesImpactedByResourceFailure(elementType,
				elementId, neType, subElementId, session);

		return ResponseEntity.ok(resources);
	}

	@PostMapping(value = "/getServicesImpactedByMultipleResourcesFailure", produces = "application/json")
	public ResponseEntity<?> getServicesImpactedByMultipleResourcesFailure(
			@RequestBody ServicesImpactedByMultipleResourcesFailureDTO request) throws NepFault {

		log.info(">>> getServicesImpactedByMultipleResourcesFailure called with {} resources, session: {}",
				request.getFailingRessources().size(), request.getSession());

		List<ImpactedServiceTO> services = nepApiService
				.getServicesImpactedByMultipleResourcesFailure(request.getFailingRessources(), request.getSession());

		return ResponseEntity.ok(services);
	}

	@PostMapping(value = "/getTopologyBasedRCA", produces = "application/json")
	public ResponseEntity<?> getTopologyBasedRCA(@RequestBody TopologyBasedRCADTO request) throws NepFault {

		log.info(">>> getTopologyBasedRCA called with {} resources, tolerance: {}, session: {}",
				request.getFailingResources().size(), request.getTolerance(), request.getSession());

		List<RcaBasedTopologyTO> topology = nepApiService.getTopologyBasedRCA(request.getFailingResources(),
				request.getTolerance(), request.getSession());

		return ResponseEntity.ok(topology);
	}

	@PostMapping(value = "/getRiaForManualTt", produces = "application/json")
	public ResponseEntity<?> getRiaForManualTt(@RequestBody RiaForManualTtDTO request) throws NepFault {

		log.info(">>> getRiaForManualTt called with riaForManualTtParam: {}, session: {}",
				request.getRiaForManualTtParam(), request.getSession());

		RiaForManualTtTo response = nepApiService.getRiaForManualTt(request.getRiaForManualTtParam(),
				request.getSession());

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/getTroubleTicketEnrichment", produces = "application/json")
	public ResponseEntity<?> getTroubleTicketEnrichment(@RequestBody TroubleTicketEnrichmentDTO request)
			throws NepFault {

		log.info(">>> getTroubleTicketEnrichment called with troubleTicketEnrichmentParam: {}, session: {}",
				request.getTroubleTicketEnrichmentParam(), request.getSession());

		TroubleTicketEnrichmentTo response = nepApiService
				.getTroubleTicketEnrichment(request.getTroubleTicketEnrichmentParam(), request.getSession());

		return ResponseEntity.ok(response);

	}

	@PostMapping(value = "/allocateResources", produces = "application/json")
	public ResponseEntity<?> allocateResources(@RequestParam String subscriberNumber,
			@RequestParam String reservationID, @RequestBody SessionDetails session) throws NepFault {

		log.info(">>> allocateResources called with subscriberNumber: {}, reservationID: {}, session: {}",
				subscriberNumber, reservationID, session);

		NepResponse response = nepApiService.allocateResources(subscriberNumber, reservationID, session);

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/reAllocateResources", produces = "application/json")
	public ResponseEntity<?> reAllocateResources(@RequestParam String subscriberNumber, @RequestParam String action,
			@RequestBody SessionDetails session) throws NepFault {

		log.info(">>> reAllocateResources called with subscriberNumber: {}, action: {}, session: {}", subscriberNumber,
				action, session);

		NepResponse response = nepApiService.reAllocateResources(subscriberNumber, action, session);

		return ResponseEntity.ok(response);
	}

	@PostMapping(value = "/fetchNetworkDetails", produces = "application/json")
	public ResponseEntity<?> fetchNetworkDetails(@RequestParam String subscriberNumber,
			@RequestBody SessionDetails session) throws NepFault {
		log.info(">>> fetchNetworkDetails called with subscriberNumber: {}, session: {}", subscriberNumber, session);

		FetchNetworkDetailsTo details = nepApiService.fetchNetworkDetails(subscriberNumber, session);

		return ResponseEntity.ok(details);
	}
}