package com.nettom.ace.ucmdb.api.controller;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nettom.ace.ucmdb.api.service.SrdApis;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.CheckGponTrailFeasibilityDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateMdfDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditAtbDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditBontDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.GetPossibleOspConnectionsDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.LightAbstractInterface;
import com.nettom.ace.ucmdb.domain.dto.LightCustomerExtended;
import com.nettom.ace.ucmdb.domain.dto.LightFnObject;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.dto.LightSiteDTO;
import com.nettom.ace.ucmdb.domain.dto.LightTelecomNodeBeanContextHolder;
import com.nettom.ace.ucmdb.domain.dto.MdfTypeDto;
import com.nettom.ace.ucmdb.domain.dto.OdfTypeDTO;
import com.nettom.ace.ucmdb.domain.dto.SaveOrUpdateOspConnectionDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.TransferredOspConnection;
import com.nettom.ace.ucmdb.domain.dto.TransferredServiceTrail;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetails;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetailsMPLS;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.LightSubscriber;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Subscriber;
import com.nettom.ace.ucmdb.domain.model.mpls.AccessDeviceType;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.mpls.CustomNeDetailsMPLSContext;
import com.nettom.ace.ucmdb.domain.model.network.mpls.TransferredMplsDetails;
import com.nettom.ace.ucmdb.domain.model.service.model.APFeasibiltyResult;
import com.nettom.ace.ucmdb.domain.model.service.model.CheckExsitingMWorGENetworkDtoRequest;
import com.nettom.ace.ucmdb.domain.model.service.model.CreateOdfDtoRequest;
import com.nettom.ace.ucmdb.domain.model.service.model.EditMdfDtoRequest;
import com.nettom.ace.ucmdb.domain.model.service.model.IPCoreResult;
import com.nettom.ace.ucmdb.domain.model.service.model.MwGEFeasibilityResult;
import com.nettom.ace.ucmdb.domain.model.serviceType.LightServiceTrail;

@RestController
@RequestMapping("/srd/apis")
public class SrdApisController {
	private static Logger logger = LoggerFactory.getLogger(SrdApisController.class);
	@Autowired
	private SrdApis srdApis;

	@RequestMapping(value = "/getSiteByName", method = RequestMethod.GET, params = { "name",
			"versionName" }, produces = "application/json")
	public ResponseEntity<LightSiteDTO> getSiteByName(@RequestParam String name, @RequestParam String versionName) {

		logger.info(">>> getSiteByName endpoint called with parameters: name={}, versionName={}", name, versionName);

		try {
			LightSiteDTO lightSite = srdApis.getSiteByName(name, versionName);

			if (lightSite != null) {
				logger.info("Successfully retrieved LightSite for name={} and versionName={}: {}", name, versionName,
						lightSite);
				// Return the result and HTTP status 200 OK
				return ResponseEntity.ok(lightSite);
			} else {
				logger.warn("No LightSite found for name={} and versionName={}", name, versionName);
				// Return HTTP status 204 NO_CONTENT
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}
		} catch (Exception e) {
			logger.error(">>> Exception occurred while retrieving LightSite for name={} and versionName={}: {}", name,
					versionName, e.getMessage(), e);
			// Return HTTP status 500 Internal Server Error
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getNetStatusByName", method = RequestMethod.GET, params = { "status" }, produces = {
			"application/json" })
	public ResponseEntity<NetStatus> getNetStatusByName(@RequestParam String status) {

		try {
			if (status == null || status.isEmpty()) {
				logger.error("Missing input: status");
				return ResponseEntity.badRequest().body(null);
			}

			logger.info("Received request for NetStatus by name: {}", status);

			NetStatus netStatus = srdApis.getNetStatusByName(status);

			if (netStatus != null) {
				logger.info("Successfully retrieved NetStatus for name: {}", status);
				return ResponseEntity.ok(netStatus);
			} else {
				logger.warn("No NetStatus found for name: {}", status);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}

		} catch (Exception e) {
			logger.error("Error occurred while retrieving NetStatus by name: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getLightFnObjectById", method = RequestMethod.GET, params = { "type", "id",
			"versionName" }, produces = { "application/json" })
	public ResponseEntity<LightFnObject> getLightFnObjectById(@RequestParam OspParentType type, @RequestParam String id,
			@RequestParam String versionName) {

		try {
			logger.info("Received request for LightFnObject of type: {}, ID: {}, version: {}", type, id, versionName);

			LightFnObject lightFnObject = srdApis.getLightFnObjectById(type, id, versionName);

			if (lightFnObject != null) {
				logger.info("Successfully retrieved LightFnObject.");
				return ResponseEntity.ok(lightFnObject);
			} else {
				logger.warn("No LightFnObject found for type: {}, ID: {}, version: {}", type, id, versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}

		} catch (Exception e) {
			logger.error("Error occurred while retrieving LightFnObject: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getOdfType", method = RequestMethod.GET, params = { "name" }, produces = {
			"application/json" })
	public ResponseEntity<OdfTypeDTO> getOdfType(@RequestParam String name) {

		try {
			if (name == null || name.isEmpty()) {
				logger.error("Missing input: name");
				return ResponseEntity.badRequest().body(null);
			}

			logger.info("Received request for OdfType by name: {}", name);

			OdfTypeDTO odfType = srdApis.getOdfType(name);

			if (odfType != null) {
				logger.info("Successfully retrieved OdfType for name: {}", name);
				return ResponseEntity.ok(odfType);
			} else {
				logger.warn("No OdfType found for name: {}", name);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}

		} catch (Exception e) {
			logger.error("Error occurred while retrieving OdfType by name: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getLightFnObjectByName", method = RequestMethod.GET, params = { "type", "name",
			"versionName" }, produces = { "application/json" })
	public ResponseEntity<LightFnObject> getLightFnObjectByName(@RequestParam OspParentType type,
			@RequestParam String name, @RequestParam String versionName) {

		try {
			logger.info("Received request for LightFnObject of type: {}, name: {}, version: {}", type, name,
					versionName);

			LightFnObject lightFnObject = srdApis.getLightFnObjectByName(type, name, versionName);

			if (lightFnObject != null) {
				logger.info("Successfully retrieved LightFnObject by name.");
				return ResponseEntity.ok(lightFnObject);
			} else {
				logger.warn("No LightFnObject found for type: {}, name: {}, version: {}", type, name, versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}

		} catch (Exception e) {
			logger.error("Error occurred while retrieving LightFnObject by name: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getMdfType", method = RequestMethod.GET, params = {
			"name" }, produces = "application/json")
	public ResponseEntity<MdfTypeDto> getMdfType(@RequestParam String name) {
		try {
			logger.info("Received request to get MdfType with name: {}", name);
			MdfTypeDto mdfType = srdApis.getMdfType(name);
			if (mdfType != null) {
				logger.info("Successfully retrieved MdfType with name: {}", name);
				// Return the result with HTTP status 200 OK
				return ResponseEntity.ok(mdfType);
			} else {
				logger.warn("No MdfType found for name: {}", name);
				// Return HTTP status 204 NO_CONTENT when the result is empty
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}
		} catch (Exception e) {
			logger.error("Exception occurred while retrieving MdfType for name: {}: {}", name, e.getMessage(), e);
			// Return HTTP status 500 INTERNAL_SERVER_ERROR when an exception occurs
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getPossibleNodes", method = RequestMethod.GET, params = { "node1Type", "typeCategory",
			"exchangeCode", "parentName", "versionName" }, produces = { "application/json" })
	public ResponseEntity<List<String>> getPossibleNodes(@RequestParam PossibleNodeType node1Type,
			@RequestParam String typeCategory, @RequestParam String exchangeCode, @RequestParam String parentName,
			@RequestParam String versionName) {

		try {
			logger.info(
					"Received request for possible nodes with node1Type: {}, typeCategory: {}, exchangeCode: {}, parentName: {}, versionName: {}",
					node1Type, typeCategory, exchangeCode, parentName, versionName);

			if (node1Type == null) {
				logger.error("Missing required input parameters.");
				return ResponseEntity.badRequest().body(null);
			}

			List<String> possibleNodes = srdApis.getPossibleNodes(node1Type, typeCategory, exchangeCode, parentName,
					versionName);

			if (possibleNodes != null && !possibleNodes.isEmpty()) {
				logger.info("Successfully retrieved possible nodes.");
				return ResponseEntity.ok(possibleNodes);
			} else {
				logger.warn("No possible nodes found for the given parameters.");
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}

		} catch (Exception e) {
			logger.error("Error occurred while retrieving possible nodes: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getMplsDetailsBySubNo", method = RequestMethod.GET, params = { "versionName",
			"subNo" }, produces = "application/json")
	public ResponseEntity<List<TransferredMplsDetails>> getMplsDetailsBySubNo(@RequestParam String versionName,
			@RequestParam String subNo) {
		logger.info("Received request to get MPLS details by subNo: {}, versionName: {}", subNo, versionName);

		try {
			List<TransferredMplsDetails> result = srdApis.getMplsDetailsBySubNo(versionName, subNo);

			if (result != null && !result.isEmpty()) {
				logger.info("Successfully retrieved {} MPLS details for subNo: {} and versionName: {}", result.size(),
						subNo, versionName);
				return ResponseEntity.ok(result);
			} else {
				logger.warn("No MPLS details found for subNo: {} and versionName: {}", subNo, versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyList());
			}
		} catch (Exception e) {
			logger.error("Exception occurred while retrieving MPLS details for subNo: {} and versionName: {}: {}",
					subNo, versionName, e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
		}
	}

	@RequestMapping(value = "/getAllMplsDetails", method = RequestMethod.GET, params = {
			"versionName" }, produces = "application/json")
	public ResponseEntity<List<TransferredMplsDetails>> getAllMplsDetails(@RequestParam String versionName) {

		logger.info("Received request to get all MPLS details for versionName: {}", versionName);

		try {
			List<TransferredMplsDetails> result = srdApis.getAllMplsDetails(versionName);

			if (result != null && !result.isEmpty()) {
				logger.info("Successfully retrieved {} MPLS details for versionName: {}", result.size(), versionName);
				return ResponseEntity.ok(result);
			} else {
				logger.warn("No MPLS details found for versionName: {}", versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyList());
			}
		} catch (Exception e) {
			logger.error("Failed to retrieve MPLS details for versionName: {}. Error: {}", versionName, e.getMessage(),
					e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
		}
	}

	@RequestMapping(value = "/getCeNeList", method = RequestMethod.GET, params = { "versionName",
			"customerId" }, produces = "application/json")
	public ResponseEntity<LightTelecomNodeBeanContextHolder> getCeNeList(@RequestParam String versionName,
			@RequestParam String customerId) throws UcmdbException {

		logger.info("Received request to get CE NE list for version: {} and customer ID: {}", versionName, customerId);

		if (versionName == null) {
			logger.error("Version name is missing.");
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));
		}

		if (customerId == null) {
			logger.error("Customer ID is missing.");
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "customerId"));
		}

		try {
			LightTelecomNodeBeanContextHolder contextHolder = srdApis.getCeNeList(versionName, customerId);
			logger.info("Successfully retrieved CE NE list.");
			if (contextHolder != null) {
				return ResponseEntity.ok(contextHolder);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}
		} catch (Exception e) {
			logger.error("Error occurred while retrieving CE NE list: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/editBont", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<String> editBont(@RequestBody EditBontDtoRequest request) {
		logger.info("Received request to edit BONT: {}", request);

		try {
			srdApis.editBont(request);

			logger.info("Successfully edited BONT with bontId: {}", request.getBontId());
			return ResponseEntity.ok("BONT edited successfully.");

		} catch (Exception e) {
			logger.error("Error editing BONT with bontId: {}. Error: {}", request.getBontId(), e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error editing BONT: " + e.getMessage());
		}
	}

	@RequestMapping(value = "/getAccessNeList", method = RequestMethod.GET, params = {
			"versionName" }, produces = "application/json")
	public ResponseEntity<LightTelecomNodeBeanContextHolder> getAccessNeList(
			@RequestParam("versionName") String versionName, @RequestParam AccessDeviceType accessType) {

		logger.info("Received request to get Access NE list for VersionName: {} and AccessType: {}", versionName,
				accessType);

		try {
			LightTelecomNodeBeanContextHolder result = srdApis.getAccessNeList(versionName, accessType);

			if (result != null) {
				logger.info("Successfully retrieved Access NE list for VersionName: {}.", versionName);
				return ResponseEntity.ok(result);
			} else {
				logger.warn("No Access NE list found for VersionName: {}.", versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}
		} catch (Exception e) {
			logger.error("Failed to retrieve Access NE list for VersionName: {}. Error: {}", versionName,
					e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getPeNeList", method = RequestMethod.GET, params = {
			"versionName" }, produces = "application/json")
	public ResponseEntity<LightTelecomNodeBeanContextHolder> getPeNeList(@RequestParam String versionName)
			throws Exception {

		logger.info("Received request to get PE NE list for version: {}", versionName);

		try {
			LightTelecomNodeBeanContextHolder nodeListContext = srdApis.getPeNeList(versionName);
			logger.info("Successfully retrieved PE NE list.");

			if (nodeListContext != null) {
				return ResponseEntity.ok(nodeListContext);
			} else {
				logger.warn("No PE NE list found for versionName={}", versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
		} catch (Exception e) {
			logger.error("Error occurred while retrieving PE NE list: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getVlansSetForSelectedPeInterface", params = {
			"versionName" }, method = RequestMethod.POST, produces = { "application/json" })
	public ResponseEntity<Set<Integer>> getVlansSetForSelectedPeInterface(@RequestParam String versionName,
			@RequestBody LightAbstractInterface lightInterface) {
		try {
			logger.info("Received request to get VLANs set for PE interface.");

			Set<Integer> vlans = srdApis.getVlansSetForSelectedPeInterface(versionName, lightInterface);

			if (vlans != null && !vlans.isEmpty()) {
				logger.info("Successfully retrieved VLANs for PE interface.");
				return ResponseEntity.ok(vlans);
			} else {
				logger.warn("No VLANs found for the provided interface.");
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptySet());
			}
		} catch (Exception e) {
			logger.error("Error occurred while retrieving VLANs for PE interface: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getCeNeDetailsContext", method = RequestMethod.POST, params = {
			"versionName" }, produces = "application/json")
	public ResponseEntity<CustomNeDetailsMPLSContext> getCeNeDetailsContext(@RequestParam String versionName,
			@RequestBody CustomNeDetailsMPLS customNeDetailsMPLS) throws Exception {

		logger.info("Received request to get CE NE details context for version: {}", versionName);

		if (versionName == null) {
			logger.error("Version name is missing.");
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));
		}

		if (customNeDetailsMPLS == null) {
			logger.error("Custom NE details are missing.");
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "customNeDetailsMPLS"));
		}

		try {
			CustomNeDetailsMPLSContext context = srdApis.getCeNeDetailsContext(versionName, customNeDetailsMPLS);
			logger.info("Successfully retrieved CE NE details context.");
			if (context != null) {
				return ResponseEntity.ok(context);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}

		} catch (Exception e) {
			logger.error("Error occurred while retrieving CE NE details context: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);

		}
	}

	@RequestMapping(value = "/getAccessNeDetailsContext", method = RequestMethod.POST, params = {
			"versionName" }, produces = "application/json")
	public ResponseEntity<CustomNeDetailsMPLSContext> getAccessNeDetailsContext(
			@RequestParam("versionName") String versionName, @RequestBody CustomNeDetailsMPLS customNeDetailsMPLS) {

		logger.info("Received request to get NE details context for VersionName: {} with details: {}", versionName,
				customNeDetailsMPLS);

		try {
			CustomNeDetailsMPLSContext result = srdApis.getAccessNeDetailsContext(versionName, customNeDetailsMPLS);

			if (result != null) {
				logger.info("Successfully retrieved NE details context for VersionName: {}.", versionName);
				return ResponseEntity.ok(result);
			} else {
				logger.warn("No NE details context found for VersionName: {}.", versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}
		} catch (Exception e) {
			logger.error("Failed to retrieve NE details context for VersionName: {}. Error: {}", versionName,
					e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getPeNeDetailsContext", method = RequestMethod.POST, params = {
			"versionName" }, produces = "application/json")
	public ResponseEntity<CustomNeDetailsMPLSContext> getPeNeDetailsContext(@RequestParam String versionName,
			@RequestBody CustomNeDetailsMPLS customNeDetailsMPLS) throws Exception {

		logger.info("Received request to get PE NE details context for version: {}", versionName);

		if (versionName == null) {
			logger.error("Version name is missing.");
			throw new Exception(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));
		}

		if (customNeDetailsMPLS == null) {
			logger.error("Custom NE details are missing.");
			throw new Exception(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "customNeDetailsMPLS"));
		}

		try {
			CustomNeDetailsMPLSContext context = srdApis.getPeNeDetailsContext(versionName, customNeDetailsMPLS);
			logger.info("Successfully retrieved PE NE details context.");

			if (context != null) {
				return ResponseEntity.ok(context);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
		} catch (Exception e) {
			logger.error("Error occurred while retrieving PE NE details context: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getAccessDeviceDetails", method = RequestMethod.GET, params = { "subscriberNo",
			"versionName" }, produces = "application/json")
	public ResponseEntity<CustomNeDetailsMPLS> getAccessDeviceDetails(@RequestParam String subscriberNo,
			@RequestParam String versionName) {

		logger.info("Received request to get access device details for SubscriberNo: {}, VersionName: {}", subscriberNo,
				versionName);

		try {
			CustomNeDetailsMPLS accessDeviceDetails = srdApis.getAccessDeviceDetails(subscriberNo, versionName);

			if (accessDeviceDetails != null) {
				logger.info("Successfully retrieved access device details for SubscriberNo: {}.", subscriberNo);
				return ResponseEntity.ok(accessDeviceDetails);
			} else {
				logger.warn("No access device details found for SubscriberNo: {}.", subscriberNo);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}
		} catch (Exception e) {
			logger.error("Failed to retrieve access device details for SubscriberNo: {}. Error: {}", subscriberNo,
					e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/editAtb", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<String> editAtb(@RequestBody EditAtbDtoRequest request) {
		logger.info(
				"Received request to edit ATB with OdfportId: {}, AtbName: {}, AtbSize: {}, AtbLongitude: {}, AtbLatitude: {}, VersionName: {}",
				request.getOdfportId(), request.getAtbName(), request.getAtbSize(), request.getAtbLongitude(),
				request.getAtbLatitude(), request.getVersionName());

		try {
			srdApis.editAtb(request);

			logger.info("Successfully edited ATB for OdfportId: {}", request.getOdfportId());
			return ResponseEntity.ok("ATB edited successfully.");
		} catch (Exception e) {
			logger.error("Failed to edit ATB for OdfportId: {}. Error: {}", request.getOdfportId(), e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Failed to edit ATB: " + e.getMessage());
		}
	}

	@RequestMapping(value = "/getTransferedOspConnectionsByNode1OrNode2", method = RequestMethod.GET, params = {
			"versionName", "nodeId" }, produces = { "application/json" })
	public ResponseEntity<List<TransferredOspConnection>> getTransferedOspConnectionsByNode1OrNode2(
			@RequestParam String versionName, @RequestParam String nodeId) {
		try {
			logger.info("Received request for transferred OSP connections by Node1 or Node2. Version: {}, Node ID: {}",
					versionName, nodeId);
			List<TransferredOspConnection> connections = srdApis.getTransferedOspConnectionsByNode1OrNode2(versionName,
					nodeId);
			if (connections != null && !connections.isEmpty()) {
				return ResponseEntity.ok(connections);
			} else {
				logger.warn("No transferred OSP connections found for version: {} and nodeId: {}", versionName, nodeId);
				return ResponseEntity.noContent().build();
			}
		} catch (Exception e) {
			logger.error("Error occurred while retrieving transferred OSP connections: {}", e.getMessage(), e);
			return ResponseEntity.status(500).body(null);
		}
	}

	@RequestMapping(value = "/getActiveLightCustomersExtended", method = RequestMethod.GET, produces = {
			"application/json" })
	public ResponseEntity<List<LightCustomerExtended>> getActiveLightCustomersExtended() {
		try {
			logger.info("Received request to get active light customers.");

			List<LightCustomerExtended> customers = srdApis.getActiveLightCustomersExtended();

			if (customers != null && !customers.isEmpty()) {
				logger.info("Successfully retrieved active light customers.");
				return ResponseEntity.ok(customers);
			} else {
				logger.warn("No active light customers found.");
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(customers);
			}

		} catch (Exception e) {
			logger.error("Error occurred while retrieving active light customers: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/saveMplsDetailsTO", method = RequestMethod.POST, params = { "userName",
			"versionName" }, produces = { "application/json" })
	public ResponseEntity<TransferredMplsDetails> saveMplsDetailsTO(@RequestParam String userName,
			@RequestParam String versionName, @RequestBody TransferredMplsDetails mplsDetailsTO) {

		try {
			logger.info("Received request to save MPLS details for version: {} and user: {}", versionName, userName);

			TransferredMplsDetails savedMplsDetails = srdApis.saveMplsDetailsTO(userName, versionName, mplsDetailsTO);

			logger.info("Successfully saved MPLS details.");
			return ResponseEntity.ok(savedMplsDetails);

		} catch (Exception e) {
			logger.error("Error occurred while saving MPLS details: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/updateMdfAdditionalInfos", method = RequestMethod.PUT, produces = "application/json")
	public ResponseEntity<String> updateMdfAdditionalInfos(@RequestParam String versionName,
			@RequestParam String mdfObjectId, @RequestParam String info) {

		try {
			logger.info("Received request to update MDF Additional Infos for MDF object: {} with info: {}", mdfObjectId,
					info);

			srdApis.updateMdfAdditionalInfos(versionName, mdfObjectId, info);

			return ResponseEntity.ok().body("MDF Additional Infos updated successfully.");

		} catch (IllegalArgumentException e) {
			logger.warn("Bad request for updating MDF Additional Infos: {}", e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

		} catch (Exception e) {
			logger.error("Error updating MDF Additional Infos: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error updating MDF Additional Infos: " + e.getMessage());
		}
	}

	@RequestMapping(value = "/getLightSubscribers", method = RequestMethod.GET, params = {
			"versionName" }, produces = "application/json")
	public ResponseEntity<List<LightSubscriber>> getLightSubscribers(@RequestParam String versionName,
			@RequestBody Subscriber filter) {

		logger.info("Received request to fetch light subscribers for versionName: {}", versionName);
		try {
			if (filter == null || versionName == null) {
				logger.warn("Invalid input: filter or versionName is null.");
				return ResponseEntity.badRequest().build();
			}

			List<LightSubscriber> result = srdApis.getLightSubscribers(filter, versionName);
			if (result != null && !result.isEmpty()) {
				logger.info("Successfully retrieved light subscribers.");
				return ResponseEntity.ok(result);
			} else {
				logger.warn("No light subscribers found for versionName: {}", versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyList());
			}
		} catch (Exception e) {
			logger.error("Error occurred while fetching light subscribers: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
		}
	}

	@RequestMapping(value = "/getTransferredServiceTrailsBySubscriberNo", method = RequestMethod.GET, params = {
			"subscriberNo", "versionName" }, produces = "application/json")
	public ResponseEntity<List<TransferredServiceTrail>> getTransferredServiceTrailsBySubscriberNo(
			@RequestParam String subscriberNo, @RequestParam String versionName) {

		logger.info("Received request to fetch transferred service trails for subscriberNo: {} and versionName: {}",
				subscriberNo, versionName);
		try {
			if (subscriberNo == null || versionName == null) {
				logger.warn("Invalid input: subscriberNo or versionName is null.");
				return ResponseEntity.badRequest().build();
			}

			List<TransferredServiceTrail> result = srdApis.getTransferredServiceTrailsBySubscriberNo(subscriberNo,
					versionName);
			if (result != null && !result.isEmpty()) {
				logger.info("Successfully retrieved transferred service trails.");
				return ResponseEntity.ok(result);
			} else {
				logger.warn("No transferred service trails found for subscriberNo: {} and versionName: {}",
						subscriberNo, versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyList());
			}
		} catch (Exception e) {
			logger.error("Error occurred while fetching transferred service trails: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
		}
	}

	@RequestMapping(value = "/getHQ", method = RequestMethod.GET, params = { "customerName", "hqLat", "hqLong",
			"versionName" }, produces = "application/json")
	public ResponseEntity<CustomNeDetails> getHQ(@RequestParam String customerName, @RequestParam Double hqLat,
			@RequestParam Double hqLong, @RequestParam String versionName) {

		logger.info("Received request to fetch HQ details for customerName: {}, hqLat: {}, hqLong: {}, versionName: {}",
				customerName, hqLat, hqLong, versionName);

		try {

			CustomNeDetails result = srdApis.getHQ(customerName, hqLat, hqLong, versionName);

			if (result != null) {
				logger.info("Successfully retrieved HQ details.");
				return ResponseEntity.ok(result);
			} else {
				logger.warn("No HQ details found for customerName: {}, versionName: {}", customerName, versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
		} catch (Exception e) {
			logger.error("Error occurred while fetching HQ details: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@RequestMapping(value = "/getDistanceToExc", method = RequestMethod.GET, params = { "exc", "objectId", "nodeType",
			"versionName" }, produces = "application/json")
	public ResponseEntity<Double> getDistanceToExc(@RequestParam String exc, @RequestParam String objectId,
			@RequestParam PossibleNodeType nodeType, @RequestParam String versionName) {

		logger.info(
				"Received request to fetch distance to exchange for exc: {}, objectId: {}, nodeType: {}, versionName: {}",
				exc, objectId, nodeType, versionName);

		try {
			if (exc == null || objectId == null || nodeType == null || versionName == null) {
				logger.warn("Invalid input: exc, objectId, nodeType, or versionName is null.");
				return ResponseEntity.badRequest().build();
			}

			double distance = srdApis.getDistanceToExc(exc, objectId, nodeType, versionName);
			logger.info("Successfully retrieved distance: {}.", distance);
			return ResponseEntity.ok(distance);

		} catch (Exception e) {
			logger.error("Error occurred while fetching distance to exchange: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@RequestMapping(value = "/getSubscriberCE", method = RequestMethod.GET, params = { "subscriberNumber",
			"versionName" }, produces = "application/json")
	public ResponseEntity<CustomNeDetails> getSubscriberCE(@RequestParam String subscriberNumber,
			@RequestParam String versionName) {

		logger.info("Received request to fetch subscriber CE for subscriberNumber: {} and versionName: {}",
				subscriberNumber, versionName);

		try {
			if (subscriberNumber == null || versionName == null) {
				logger.warn("Invalid input: subscriberNumber or versionName is null.");
				return ResponseEntity.badRequest().build();
			}

			CustomNeDetails result = srdApis.getSubscriberCE(subscriberNumber, versionName);
			if (result != null) {
				logger.info("Successfully retrieved subscriber CE.");
				return ResponseEntity.ok(result);
			} else {
				logger.warn("Subscriber CE not found for subscriberNumber: {} and versionName: {}", subscriberNumber,
						versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}

		} catch (Exception e) {
			logger.error("Error occurred while fetching subscriber CE: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@RequestMapping(value = "/subscriberExists", method = RequestMethod.GET, params = "subscriberNo", produces = "application/json")
	public ResponseEntity<Boolean> subscriberExists(@RequestParam String subscriberNo) {
		logger.info("Received request to check if subscriber exists: {}", subscriberNo);

		try {
			if (subscriberNo == null || subscriberNo.isEmpty()) {
				logger.warn("Invalid input: subscriberNo is null or empty.");
				return ResponseEntity.badRequest().build();
			}

			Boolean exists = srdApis.subscriberExists(subscriberNo);
			logger.info("Subscriber existence check for {} returned: {}", subscriberNo, exists);
			return ResponseEntity.ok(exists);

		} catch (Exception e) {
			logger.error("Error occurred while checking subscriber existence: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(false);
		}
	}

	@RequestMapping(value = "/getLightServiceTrailBySubscriberNo", method = RequestMethod.GET, params = {
			"subscriberNo", "versionName" }, produces = "application/json")
	public ResponseEntity<List<LightServiceTrail>> getLightServiceTrailBySubscriberNo(@RequestParam String subscriberNo,
			@RequestParam String versionName) {
		logger.info("Received request to get LightServiceTrail by SubscriberNo: {} and VersionName: {}", subscriberNo,
				versionName);

		try {
			if (subscriberNo == null || subscriberNo.isEmpty() || versionName == null || versionName.isEmpty()) {
				logger.warn("Invalid input: subscriberNo or versionName is null or empty.");
				return ResponseEntity.badRequest().build();
			}

			List<LightServiceTrail> serviceTrails = srdApis.getLightServiceTrailBySubscriberNo(subscriberNo,
					versionName);
			logger.info("Successfully retrieved LightServiceTrails for SubscriberNo: {}", subscriberNo);

			return ResponseEntity.ok(serviceTrails);
		} catch (Exception e) {
			logger.error("Error occurred while retrieving LightServiceTrails for SubscriberNo: {}: {}", subscriberNo,
					e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/createMdf", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<Mdf> createMdf(@RequestBody CreateMdfDtoRequest request) {
		logger.info("Received request to create MDF with id: {}", request.getId());
		try {
			Mdf response = srdApis.createMdf(request.getId(), request.getName(), request.getSiteObjectId(),
					request.getParentId(), request.getParentType(), request.getVersionName(), request.getMdfType(),
					request.getUserName(), request.getWorkArea(), request.getWork(), request.getWorkBy(),
					request.getCode(), request.getExchange(), request.getStatus(), request.getCode2());
			if (response != null) {
				logger.info("MDF created successfully with id: {}", request.getId());
				return ResponseEntity.status(HttpStatus.CREATED).body(response);
			} else {
				logger.warn("Failed to create MDF with id: {}", request.getId());
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
			}
		} catch (Exception e) {
			logger.error("Error creating MDF: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/isExchangeNearby", method = RequestMethod.GET, params = { "siteLat", "siteLong",
			"maxDistanceInMeters", "utmZone", "systemCoordinates", "versionName" }, produces = "application/json")
	public ResponseEntity<Boolean> isExchangeNearby(@RequestParam Double siteLat, @RequestParam Double siteLong,
			@RequestParam Double maxDistanceInMeters, @RequestParam String utmZone,
			@RequestParam String systemCoordinates, @RequestParam String versionName) {

		logger.info(
				"Received request to check if exchange is nearby. SiteLat: {}, SiteLong: {}, MaxDistance: {}, UTM Zone: {}, System Coordinates: {}, Version: {}",
				siteLat, siteLong, maxDistanceInMeters, utmZone, systemCoordinates, versionName);

		try {
			Boolean isNearby = srdApis.isExchangeNearby(siteLat, siteLong, maxDistanceInMeters, utmZone,
					systemCoordinates, versionName);

			logger.info("Exchange nearby check completed for coordinates [{}, {}]: {}", siteLat, siteLong, isNearby);
			return ResponseEntity.ok(isNearby);

		} catch (Exception e) {
			logger.error("Error occurred while checking if exchange is nearby: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(false);
		}
	}

	@RequestMapping(value = "/checkGponTrailFeasibility", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<List<APFeasibiltyResult>> checkGponTrailFeasibility(
			@RequestBody CheckGponTrailFeasibilityDtoRequest request) {

		logger.info("Received request to check GPON trail feasibility: {}", request);

		try {
			if (request == null || request.getVersionName() == null || request.getServiceTypeName() == null) {
				logger.warn("Invalid input: Request object or required fields are null.");
				return ResponseEntity.badRequest().build();
			}

			List<APFeasibiltyResult> results = srdApis.checkGponTrailFeasibility(request.getSiteLat(),
					request.getSiteLong(), request.getMaxApDistanceInMeters(), request.getServiceTypeName(),
					request.getNumberOfTrails(), request.getReservedServiceTrailList(), request.getVersionName());

			if (results != null && !results.isEmpty()) {
				logger.info("Successfully retrieved GPON trail feasibility results.");
				return ResponseEntity.ok(results);
			} else {
				logger.warn("No feasible GPON trails found for the given input.");
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyList());
			}
		} catch (Exception e) {
			logger.error("Error occurred while checking GPON trail feasibility: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
		}
	}

	@RequestMapping(value = "/getIPCoreRoute", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<List<IPCoreResult>> getIPCoreRoute(@RequestBody List<String> siteIds,
			@RequestParam String versionName) {

		logger.info("Received request to fetch IPCoreRoute for siteIds: {} and versionName: {}", siteIds, versionName);

		try {
			if (siteIds == null || siteIds.isEmpty() || versionName == null) {
				logger.warn("Invalid input: siteIds are null/empty or versionName is null.");
				return ResponseEntity.badRequest().build();
			}

			List<IPCoreResult> result = srdApis.getIPCoreRoute(siteIds, versionName);
			if (result != null && !result.isEmpty()) {
				logger.info("Successfully retrieved IPCoreRoute.");
				return ResponseEntity.ok(result);
			} else {
				logger.warn("IPCoreRoute not found for siteIds: {} and versionName: {}", siteIds, versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyList());
			}

		} catch (Exception e) {
			logger.error("Error occurred while fetching IPCoreRoute: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
		}
	}

	@RequestMapping(value = "/getActiveLightServiceAccounts", method = RequestMethod.GET, params = { "customerId",
			"versionName" }, produces = { "application/json" })
	public ResponseEntity<List<LightServiceAccount>> getActiveLightServiceAccounts(@RequestParam String versionName,
			@RequestParam String customerId) {

		try {
			logger.info("Received request for active light service accounts for customer ID: {} and version: {}",
					customerId, versionName);

			List<LightServiceAccount> serviceAccounts = srdApis.getActiveLightServiceAccounts(versionName, customerId);

			if (serviceAccounts != null && !serviceAccounts.isEmpty()) {
				logger.info("Successfully retrieved active light service accounts.");
				return ResponseEntity.ok(serviceAccounts);
			} else {
				logger.warn("No active service accounts found for customer ID: {} and version: {}", customerId,
						versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(serviceAccounts);
			}

		} catch (Exception e) {
			logger.error("Error occurred while retrieving active light service accounts: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getPossibleOspConnections", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<List<TransferredOspConnection>> getPossibleOspConnections(
			@RequestBody GetPossibleOspConnectionsDtoRequest request) throws Exception {

		logger.info("Received request to get possible OSP connections for node1: {}, node2: {}, version: {}",
				request.getNode1Name(), request.getNode2Name(), request.getVersionName());

		try {
			List<TransferredOspConnection> connections = srdApis.getPossibleOspConnections(request.getNodeType(),
					request.getNode1Name(), request.getNode2Type(), request.getNode2Name(), request.getVersionName(),
					request.getServiceType(), request.getOrder());

			logger.info("Successfully retrieved possible OSP connections.");

			if (connections != null && !connections.isEmpty()) {
				return ResponseEntity.ok(connections);
			} else {
				logger.warn("No OSP connections found for nodes: {} and {} with versionName={}", request.getNode1Name(),
						request.getNode2Name(), request.getVersionName());
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}
		} catch (Exception e) {
			logger.error("Error occurred while retrieving possible OSP connections: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@RequestMapping(value = "/checkExsitingMWorGENetwork", method = RequestMethod.GET, params = { "subscriberNo",
			"bandWith", "nodeId", "nodeType", "versionName" }, produces = "application/json")
	public ResponseEntity<List<MwGEFeasibilityResult>> checkExsitingMWorGENetwork(@RequestParam String subscriberNo,
			@RequestParam Double bandWith, @RequestParam String nodeId, @RequestParam String nodeType,
			@RequestParam String versionName) {
		logger.info(
				"Received request to check existing MW or GE Network for SubscriberNo: {}, Bandwidth: {}, NodeId: {}, NodeType: {}, VersionName: {}",
				subscriberNo, bandWith, nodeId, nodeType, versionName);

		try {
			if (subscriberNo == null || subscriberNo.isEmpty() || bandWith == null || nodeId == null || nodeId.isEmpty()
					|| nodeType == null || nodeType.isEmpty() || versionName == null || versionName.isEmpty()) {
				logger.warn("Invalid input: One or more required parameters are null or empty.");
				return ResponseEntity.badRequest().build();
			}

			List<MwGEFeasibilityResult> feasibilityResults = srdApis.checkExsitingMWorGENetwork(subscriberNo, bandWith,
					nodeId, nodeType, versionName);
			logger.info("Successfully retrieved feasibility results for SubscriberNo: {}", subscriberNo);

			return ResponseEntity.ok(feasibilityResults);
		} catch (Exception e) {
			logger.error("Error occurred while checking MW or GE Network for SubscriberNo: {}: {}", subscriberNo,
					e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/checkExsitingMWorGENetworkV2", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<List<MwGEFeasibilityResult>> checkExsitingMWorGENetwork(
			@RequestBody CheckExsitingMWorGENetworkDtoRequest request) {
		try {

			List<MwGEFeasibilityResult> feasibilityResults = srdApis.checkExsitingMWorGENetwork(request.getSiteLat(),
					request.getSiteLong(), request.getCustomerName(), request.getMaxDistanceInMeters(),
					request.getBandWith(), request.getNbLines(), request.getNbChannels(), request.getVersionName());
			logger.info("Successfully retrieved feasibility results for customer name: {}", request.getCustomerName());

			return ResponseEntity.ok(feasibilityResults);
		} catch (Exception e) {
			logger.error("Error occurred while checking MW or GE Network for customer name: {}: {}",
					request.getCustomerName(), e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/createOdf", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<Odf> createOdf(@RequestBody CreateOdfDtoRequest request) {
		logger.info("Received request to create ODF with id: {}", request.getId());
		try {
			Odf response = srdApis.createOdf(request.getId(), request.getName(), request.getSiteObjectId(),
					request.getOdfType(), request.getParentId(), request.getParentType(), request.getVersionName(),
					request.getUserName(), request.getWorkArea(), request.getWork(), request.getWorkBy(),
					request.getCode(), request.getCode2(), request.getExchange(), request.getStatus(),
					request.getAddress(), request.getAddress2());

			if (response != null) {
				logger.info("ODF created successfully with id: {}", request.getId());
				return ResponseEntity.status(HttpStatus.CREATED).body(response);
			} else {
				logger.warn("Failed to create ODF with id: {}", request.getId());
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
			}

		} catch (Exception e) {
			logger.error("Error creating ODF: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/editMdf", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<Mdf> editMdf(@RequestBody EditMdfDtoRequest request) {
		logger.info("Received request to edit MDF with id: {}", request.getId());
		try {
			Mdf response = srdApis.editMdf(request.getId(), request.getData(), request.getVersionName(),
					request.getStatus(), request.getUserName());

			if (response != null) {
				logger.info("MDF edited successfully with id: {}", request.getId());
				return ResponseEntity.status(HttpStatus.OK).body(response);
			} else {
				logger.warn("Failed to edit MDF with id: {}", request.getId());
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
			}
		} catch (Exception e) {
			logger.error("Error editing MDF: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getVersionId", method = RequestMethod.GET, params = { "versionName" }, produces = {
			"application/json" })
	public ResponseEntity<String> getVersionId(@RequestParam String versionName) {
		try {
			logger.info("Received request to get version ID for versionName: {}", versionName);

			if (versionName == null || versionName.trim().isEmpty()) {
				logger.error("Missing or empty versionName parameter.");
				return ResponseEntity.badRequest().body("Missing or empty versionName parameter.");
			}

			String version = srdApis.getVersionId(versionName);

			if (version != null) {
				logger.info("Successfully retrieved version ID for versionName: {}", versionName);
				return ResponseEntity.ok(version);
			} else {
				logger.error("Version {} not found", versionName);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Version not found");
			}
		} catch (Exception e) {
			logger.error("Error occurred while retrieving version ID: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/saveOrUpdateOspConnection", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<String> saveOrUpdateOspConnection(@RequestBody SaveOrUpdateOspConnectionDtoRequest request) {
		try {
			logger.info("Received request to save or update Osp Connection: {}", request);
			srdApis.saveOrUpdateOspConnection(request);
			return ResponseEntity.status(HttpStatus.CREATED).body("Osp Connection saved successfully.");
		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());
		} catch (Exception e) {
			logger.error("Error saving or update osp connection: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error saving or update Osp Connection: " + e.getMessage());
		}
	}

	@RequestMapping(value = "/getAdditionalInfoValue", method = RequestMethod.GET, params = { "versionName", "userName",
			"attribute", "elementId" }, produces = "application/json")
	public ResponseEntity<String> getAdditionalInfoValue(@RequestParam String versionName,
			@RequestParam String userName, @RequestParam String attribute, @RequestParam String elementId) {
		logger.info(
				"Received request to fetch additional info for UserName: {}, Attribute: {}, ElementId: {}, VersionName: {}",
				userName, attribute, elementId, versionName);

		try {
			if (elementId == null || elementId.isEmpty() || versionName == null || versionName == null) {
				logger.warn("Invalid input: One or more required parameters are null or empty.");
				return ResponseEntity.badRequest().build();
			}

			String feasibilityResults = srdApis.getAdditionalInfoValue(elementId, attribute, userName, versionName);
			logger.info("Successfully retrieved AdditionalInfo results for ElementId: {}", elementId);

			return ResponseEntity.ok(feasibilityResults);
		} catch (Exception e) {
			logger.error("Error occurred while cretrieved AdditionalInfo for ElementId: {}: {}", elementId,
					e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getAdditionalInfoAttributeValueByElementId", method = RequestMethod.GET, params = {
			"versionName", "userName", "attributeName" }, produces = "application/json")
	public ResponseEntity<Map<String, String>> getAdditionalInfoAttributeValueByElementId(
			@RequestParam String versionName, @RequestParam String userName, @RequestParam String attributeName) {
		logger.info("Received request to fetch additional info for UserName: {}, AttributeName: {}, VersionName: {}",
				userName, attributeName, versionName);

		try {
			if (attributeName == null || attributeName.isEmpty() || versionName == null || versionName == null) {
				logger.warn("Invalid input: One or more required parameters are null or empty.");
				return ResponseEntity.badRequest().build();
			}

			Map<String, String> feasibilityResults = srdApis.getAdditionalInfoAttributeValueByElementId(attributeName,
					userName, versionName);
			logger.info("Successfully retrieved AdditionalInfoAttributeValueByElementId results for AttributeName: {}",
					attributeName);

			return ResponseEntity.ok(feasibilityResults);
		} catch (Exception e) {
			logger.error(
					"Error occurred while cretrieved AdditionalInfoAttributeValueByElementId for AttributeName: {}: {}",
					attributeName, e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@RequestMapping(value = "/getTid", method = RequestMethod.GET, params = { "nodeId", "nodeName", "subno",
			"activePortKey", "versionName" }, produces = { "application/json" })
	public ResponseEntity<String> getTid(@RequestParam String nodeId, @RequestParam String nodeName,
			@RequestParam String subno, @RequestParam String activePortKey, @RequestParam String versionName) {

		try {
			logger.info(
					"Received request for Tid with nodeId: {} and nodeName: {} and subno: {} and activePortKey: {} and versionName: {}",
					nodeId, nodeName, subno, activePortKey, versionName);

			if (nodeId == null) {
				logger.error("Missing required parameters: nodeId.");
				return ResponseEntity.badRequest().body("Missing required parameter: nodeId.");
			}
			if (nodeName == null) {
				logger.error("Missing required parameters: nodeName.");
				return ResponseEntity.badRequest().body("Missing required parameter: nodeName.");
			}
			if (subno == null) {
				logger.error("Missing required parameters: subno.");
				return ResponseEntity.badRequest().body("Missing required parameter: subno.");
			}
			if (activePortKey == null) {
				logger.error("Missing required parameters: activePortKey.");
				return ResponseEntity.badRequest().body("Missing required parameter: activePortKey.");
			}
			if (versionName == null) {
				logger.error("Missing required parameters: versionName.");
				return ResponseEntity.badRequest().body("Missing required parameter: versionName.");
			}

			String tid = srdApis.getTid(nodeId, nodeName, subno, activePortKey, versionName);

			if (tid != null) {
				logger.info("Successfully retrieved tid: {}", tid);
				return ResponseEntity.ok(tid);
			} else {
				logger.warn("Tid not found for device: {}", tid);
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("tid not found for node");
			}

		} catch (Exception e) {
			logger.error("Error occurred while retrieving tid: {}", e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("An error occurred while processing your request.");
		}

	}
}
