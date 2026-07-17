package com.nettom.ace.ucmdb.api.controller;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;

import com.nettom.ace.ucmdb.api.service.FnApisImplService;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.AddATBDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.AutoLoadFullOspConnectionsDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.BswForMdfPortDto;
import com.nettom.ace.ucmdb.domain.dto.ConnectivitySubscriberDTO;
import com.nettom.ace.ucmdb.domain.dto.CopyOdfCabinetAndMagazineCfgDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateApDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateCabinetDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateDpointDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateExchangeDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateFdhDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateFtpDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateNewExchangeDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateNewFtpDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateNewMdfDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateNewOdfDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateNewOntDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.CreateSiteDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditApDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditAtbDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditBontDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditCabinetDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditDPDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditExchangeDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditFiberCabinetDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditOdfDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditOntDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditSiteDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.FnAutoLoadingModel;
import com.nettom.ace.ucmdb.domain.dto.GetPossibleOspConnectionsDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.GetVaprocCmdValueByNameDtoRequest2;
import com.nettom.ace.ucmdb.domain.dto.LightAbstractInterface;
import com.nettom.ace.ucmdb.domain.dto.LightCabinetsDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.LightCustomerExtended;
import com.nettom.ace.ucmdb.domain.dto.LightFnObject;
import com.nettom.ace.ucmdb.domain.dto.LightOdfPort;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.dto.LightSiteDTO;
import com.nettom.ace.ucmdb.domain.dto.LightTelNodeDTO;
import com.nettom.ace.ucmdb.domain.dto.LightTelecomNodeBean;
import com.nettom.ace.ucmdb.domain.dto.LightTelecomNodeBeanContextHolder;
import com.nettom.ace.ucmdb.domain.dto.MdfPortIdDto;
import com.nettom.ace.ucmdb.domain.dto.MdfTypeDto;
import com.nettom.ace.ucmdb.domain.dto.OdfTypeDTO;
import com.nettom.ace.ucmdb.domain.dto.SaveOrUpdateOspConnectionDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.TransferredOspConnection;
import com.nettom.ace.ucmdb.domain.dto.UpdateCustomerInfoDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.UpdateDpPortDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.UpdateExchangeDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.UpdateFdhDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.UpdateMdfDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.UpdateOspConnectionsStatusDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.UpdatePairsStatusDtoRequestV1;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetailsMPLS;
import com.nettom.ace.ucmdb.domain.model.LightNptObject;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.AccessDeviceType;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mpls.CustomNeDetailsMPLSContext;
import com.nettom.ace.ucmdb.domain.model.network.mpls.TransferredMplsDetails;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
@RestController
@RequestMapping("/fn/apis") 
public class FnApisController  {
	private static Logger logger = LoggerFactory.getLogger(FnApisController.class);
	
@Autowired
private FnApisImplService fnApisImplService;

	@RequestMapping(value = "/getBontName", method = RequestMethod.GET, params = { "subscriberNo","versionName" }, produces = "application/json")
	public ResponseEntity<List<String>> getBontName(String subscriberNo, String versionName) throws UcmdbException {
		
		logger.info(">>> getBontName endpoint called with parameters: subscriberNo: {} and versionName: {}",
				subscriberNo, versionName);
		try {
			List<String> bontNames = fnApisImplService.getBontName(subscriberNo, versionName);
			logger.info("getBontName method returned {} BONT names", bontNames.size());
			// return the result and HTTP status 200 OK
			return ResponseEntity.ok(bontNames);
		} catch (Exception e) {
			logger.error("Exception occurred in getBontName method: {}", e.getMessage(), e);
			// return HTTP status 500 Internal Server Error
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
		}}

	@RequestMapping(value = "/getBontObjectId", method = RequestMethod.GET, params = { "bontName",
	"versionName" }, produces = "application/json")
	public ResponseEntity<String> getBontObjectId(String bontName, String versionName) throws UcmdbException {
		
		logger.info(">>> getBontObjectId endpoint called with parameters: bontName: {} and versionName: {}", bontName,
				versionName);
		try {
			 String result = fnApisImplService.getBontObjectId(bontName, versionName);
			logger.info("getBontObjectId method returned versionId {}", result);
			if (result != null) {
				// return the result and HTTP status 200 OK
				return ResponseEntity.ok(result);
			} else {
				// Return the result and HTTP status 204 OK
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("no result found !");
			}
		} catch (Exception e) {
			logger.error(">>> Exception occurred in getBontObjectId method: {}", e.getMessage(), e);
			// return HTTP status 500 Internal Server Error
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(">>> An error occurred while processing the request.");
		}
	
	}
	@RequestMapping(value = "/checkExchangeByExchangeCode", method = RequestMethod.GET, params = { "versionName",
	"exchangeCode" }, produces = "application/json")
public ResponseEntity<Boolean> checkExchangeByExchangeCode(@RequestParam String versionName,
	@RequestParam String exchangeCode) {
try {
	boolean exists = fnApisImplService.checkExchangeByExchangeCode(exchangeCode,versionName);
	logger.info("checkExchangeByExchangeCode method returned {}", exists);
	// return the result and HTTP status 200 OK
	return ResponseEntity.ok(exists);
} catch (Exception e) {
	logger.error("Exception occurred in checkExchange method with versionName={} and exchangeCode={}",
			versionName, exchangeCode, e);
	// return HTTP status 500 Internal Server Error
	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(false);
}
}
	@RequestMapping(value = "/getVpnNames", method = RequestMethod.GET, params = {
	"versionName" }, produces = "application/json")
public ResponseEntity<List<String>> getVpnNames(@RequestParam String versionName) {
logger.info(">>> getVpnNames endpoint called with parameter: versionName={}", versionName);

try {
	List<String> vpnNames = fnApisImplService.getVpnNames(versionName);
	logger.info(">>> getVpnNames endpoint retrieved {} VPN names", vpnNames.size());
	// Return the result and HTTP status 200 OK
	return ResponseEntity.ok(vpnNames);
} catch (Exception e) {
	logger.error(">>> Exception occurred while retrieving VPN names for versionName={}: {}", versionName,
			e.getMessage(), e);

	// Return HTTP status 500 Internal Server Error with an empty list
	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
}
}
	@RequestMapping(value = "/getSiteByName", method = RequestMethod.GET, params = { "name",
	"versionName" }, produces = "application/json")
public ResponseEntity<LightSiteDTO> getSiteByName(@RequestParam String name, @RequestParam String versionName) {

logger.info(">>> getSiteByName endpoint called with parameters: name={}, versionName={}", name, versionName);

try {
	LightSiteDTO lightSite = fnApisImplService.getSiteByName(name, versionName);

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
	@RequestMapping(value = "/getNodeTypeName", method = RequestMethod.GET, params = { "nodeId",
	"versionName" }, produces = "application/json")
public ResponseEntity<String> getNodeTypeName(@RequestParam String nodeId, @RequestParam String versionName) {

logger.info(">>> getNodeTypeName endpoint called with parameters: nodeId={}, versionName={}", nodeId,
		versionName);
try {
	String nodeTypeName = fnApisImplService.getNodeTypeName(nodeId, versionName);

	if (nodeTypeName != null) {
		logger.info("Successfully retrieved node type name for nodeId={} and versionName={}: {}", nodeId,
				versionName, nodeTypeName);
		// Return the result and HTTP status 200 OK
		return ResponseEntity.ok(nodeTypeName);
	} else {
		logger.warn("No node type name found for nodeId={} and versionName={}", nodeId, versionName);
		// Return HTTP status 204 NO_CONTENT
		return ResponseEntity.status(HttpStatus.NO_CONTENT)
				.body("Node type name not found for the given nodeId and versionName.");
	}
} catch (Exception e) {
	logger.error(">>> Exception occurred while retrieving node type name for nodeId={} and versionName={}: {}",
			nodeId, versionName, e.getMessage(), e);
	// Return HTTP status 500 Internal Server Error
	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
			.body("An error occurred while processing your request.");
}
}
	

@RequestMapping(value = "/getNodeType", method = RequestMethod.GET, params = { "nodeId",
	"versionName" }, produces = "application/json")
public ResponseEntity<String> getNodeType(@RequestParam String nodeId, @RequestParam String versionName) {

logger.info(">>> getNodeType endpoint called with parameters: nodeId={}, versionName={}", nodeId, versionName);
try {
	String iNodeType = fnApisImplService.getNodeType(nodeId, versionName);

	if (iNodeType != null) {
		logger.info("Successfully retrieved INodeType for nodeId={} and versionName={}", nodeId, versionName);
		// Return the result and HTTP status 200 OK
		return ResponseEntity.ok(iNodeType);
	} else {
		logger.warn("No INodeType found for nodeId={} and versionName={}", nodeId, versionName);
		// Return HTTP status 204 NO_CONTENT
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
	}
} catch (Exception e) {
	logger.error(">>> Exception occurred while retrieving node type for nodeId={} and versionName={}: {}",
			nodeId, versionName, e.getMessage(), e);
	// Return HTTP status 500 Internal Server Error
	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
}
}
//**
@RequestMapping(value = "/getBswPair", method = RequestMethod.GET, params = { "mdfPortId",
	"versionName" }, produces = "application/json")
public ResponseEntity<String> getBswPair(@RequestParam String mdfPortId, @RequestParam String versionName) {

logger.info(">>> getBswPair endpoint called with parameters: mdfPortId={}, versionName={}", mdfPortId,
		versionName);
try {
	String bswPair = fnApisImplService.getBswPair(mdfPortId, versionName);

	if (bswPair != null) {
		logger.info("Successfully retrieved BSW pair for mdfPortId={} and versionName={}: {}", mdfPortId,
				versionName, bswPair);
		// Return the result and HTTP status 200 OK
		return ResponseEntity.ok(bswPair);
	} else {
		logger.warn("No BSW pair found for mdfPortId={} and versionName={}", mdfPortId, versionName);
		// Return HTTP status 204 NO_CONTENT
		return ResponseEntity.status(HttpStatus.NO_CONTENT)
				.body("No BSW pair found for the given mdfPortId and versionName.");
	}
} catch (Exception e) {
	logger.error(">>> Exception occurred while retrieving BSW pair for mdfPortId={} and versionName={}: {}",
			mdfPortId, versionName, e.getMessage(), e);
	// Return HTTP status 500 Internal Server Error
	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
			.body("An error occurred while processing your request.");
}
}

@RequestMapping(value = "/getApsByFDH", method = RequestMethod.GET, params = { "fdhCode", "exchangeCode",
	"versionName" }, produces = "application/json")
public ResponseEntity<String> getApsByFDH(@RequestParam String fdhCode, @RequestParam String exchangeCode,
	@RequestParam String versionName) {

logger.info(">>> getApsByFDH endpoint called with parameters: fdhCode={}, exchangeCode={}, versionName={}",
		fdhCode, exchangeCode, versionName);

try {
	String ap = fnApisImplService.getApsByFDH(fdhCode, exchangeCode, versionName);

	if (ap != null) {
		logger.info("Successfully retrieved AP for fdhCode={}, exchangeCode={}, versionName={}: {}", fdhCode,
				exchangeCode, versionName, ap);
		// Return the result and HTTP status 200 OK
		return ResponseEntity.ok(ap);
	} else {
		logger.warn("No AP found for fdhCode={}, exchangeCode={}, versionName={}", fdhCode, exchangeCode,
				versionName);
		// Return HTTP status 204 NO_CONTENT
		return ResponseEntity.status(HttpStatus.NO_CONTENT)
				.body("No AP found for the given FDH code and exchange code.");
	}
} catch (Exception e) {
	logger.error(
			">>> Exception occurred while retrieving AP for fdhCode={}, exchangeCode={}, versionName={}: {}",
			fdhCode, exchangeCode, versionName, e.getMessage(), e);
	// Return HTTP status 500 Internal Server Error
	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
			.body("An error occurred while processing your request.");
}
}

@RequestMapping(value = "/getCabinetUnderDaughterExchange", method = RequestMethod.GET, params = {
	"motherExchangeCode", "cabinetCode", "versionName" }, produces = "application/json")
public ResponseEntity<LightTelNodeDTO> getCabinetUnderDaughterExchange(@RequestParam String motherExchangeCode,
	@RequestParam String cabinetCode, @RequestParam String versionName) {

logger.info(
		">>> getCabinetUnderDaughterExchange endpoint called with parameters: motherExchangeCode={}, cabinetCode={}, versionName={}",
		motherExchangeCode, cabinetCode, versionName);

try {
	LightTelNodeDTO cabinet = fnApisImplService.getCabinetUnderDaughterExchange(motherExchangeCode,
			cabinetCode, versionName);

	if (cabinet != null) {
		logger.info(
				"Successfully retrieved cabinet for motherExchangeCode={}, cabinetCode={}, versionName={}: {}",
				motherExchangeCode, cabinetCode, versionName, cabinet);
		// Return the result and HTTP status 200 OK
		return ResponseEntity.ok(cabinet);
	} else {
		logger.warn("No cabinet found for motherExchangeCode={}, cabinetCode={}, versionName={}",
				motherExchangeCode, cabinetCode, versionName);
		// Return HTTP status 204 NO_CONTENT
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
	}
} catch (Exception e) {
	logger.error(
			">>> Exception occurred while retrieving cabinet for motherExchangeCode={}, cabinetCode={}, versionName={}: {}",
			motherExchangeCode, cabinetCode, versionName, e.getMessage(), e);
	// Return HTTP status 500 Internal Server Error
	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
}
}

@RequestMapping(value = "/getCmdParameterValueByCmdName", method = RequestMethod.GET, params = { "nodeId",
	"commandName", "versionName" }, produces = "application/json")
public ResponseEntity<Map<String, String>> getCmdParameterValueByCmdName(@RequestParam String nodeId,
	@RequestParam String commandName, @RequestParam String versionName) {

logger.info(
		">>> getCmdParameterValueByCmdName endpoint called with parameters: nodeId={}, commandName={}, versionName={}",
		nodeId, commandName, versionName);

try {
	Map<String, String> result = fnApisImplService.getCmdParameterValueByCmdName(nodeId, commandName,
			versionName);

	if (result != null && !result.isEmpty()) {
		logger.info(
				"Successfully retrieved command parameter values for nodeId={}, commandName={}, versionName={}",
				nodeId, commandName, versionName);
		// Return the result with HTTP status 200 OK
		return ResponseEntity.ok(result);
	} else {
		logger.warn("No command parameter values found for nodeId={}, commandName={}, versionName={}", nodeId,
				commandName, versionName);
		// Return HTTP status 204 NO_CONTENT when the result is empty
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyMap());
	}
} catch (Exception e) {
	logger.error(
			">>> Exception occurred while retrieving command parameter values for nodeId={}, commandName={}, versionName={}: {}",
			nodeId, commandName, versionName, e.getMessage(), e);
	// Return HTTP status 500 INTERNAL_SERVER_ERROR when an exception occurs
	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyMap());
}
}


@RequestMapping(value = "/getElementAdditionalInfo", method = RequestMethod.GET, params = { "elementId",
	"versionName" }, produces = "application/json")
public ResponseEntity<Map<String, String>> getElementAdditionalInfo(@RequestParam String elementId,
	@RequestParam String versionName) {

logger.info(">>> getElementAdditionalInfo endpoint called with parameters: elementId={}, versionName={}",
		elementId, versionName);

try {
	Map<String, String> result = fnApisImplService.getElementAdditionalInfo(elementId, versionName);

	if (result != null && !result.isEmpty()) {
		logger.info("Successfully retrieved additional information for elementId={}, versionName={}", elementId,
				versionName);
		// Return the result with HTTP status 200 OK
		return ResponseEntity.ok(result);
	} else {
		logger.warn("No additional information found for elementId={}, versionName={}", elementId, versionName);
		// Return HTTP status 204 NO_CONTENT when the result is empty
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyMap());
	}
} catch (Exception e) {
	logger.error(
			">>> Exception occurred while retrieving additional information for elementId={}, versionName={}: {}",
			elementId, versionName, e.getMessage(), e);
	// Return HTTP status 500 INTERNAL_SERVER_ERROR when an exception occurs
	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyMap());
}
}

@RequestMapping(value = "/getLightOdfPortByKey", method = RequestMethod.GET, params = { "versionName", "nodeId",
"odfPortKey" }, produces = "application/json")
public ResponseEntity<LightOdfPort> getLightOdfPortByKey(@RequestParam String versionName,
@RequestParam String nodeId, @RequestParam String odfPortKey) {
logger.info(
	"Received request to get light ODF port by key with parameters: versionName={}, nodeId={}, odfPortKey={}",
	versionName, nodeId, odfPortKey);
try {
LightOdfPort result = fnApisImplService.getLightOdfPortByKey(versionName, nodeId, odfPortKey);

if (result != null) {
	logger.info("Successfully retrieved light ODF port with key: {}", odfPortKey);
	// Return the result with HTTP status 200 OK
	return ResponseEntity.ok(result);
} else {
	logger.info("No light ODF port found for the given key: {}", odfPortKey);
	// Return HTTP status 204 NO_CONTENT when the result is empty
	return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
}
} catch (Exception e) {
logger.error("Exception occurred while retrieving light ODF port by key: {}", e.getMessage(), e);
// Return HTTP status 500 INTERNAL_SERVER_ERROR when an exception occurs
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
}
}

@RequestMapping(value = "/getMdfPortByKey", method = RequestMethod.GET, params = { "versionName", "nodeId",
"mdfPortKey" }, produces = "application/json")
public ResponseEntity<MdfPort> getMdfPortByKey(@RequestParam String versionName, @RequestParam String nodeId,
@RequestParam String mdfPortKey) {
logger.info(">>> getMdfPortByKey endpoint called with parameters: versionName={}, nodeId={}, mdfPortKey={}",
	versionName, nodeId, mdfPortKey);

try {
MdfPort result = fnApisImplService.getMdfPortByKey(versionName, nodeId, mdfPortKey);
if (result != null) {
	logger.info("Successfully retrieved MdfPort for versionName={}, nodeId={}, mdfPortKey={}", versionName,
			nodeId, mdfPortKey);
	// Return the result with HTTP status 200 OK
	return ResponseEntity.ok(result);
} else {
	logger.warn("No content found for MdfPort with versionName={}, nodeId={}, mdfPortKey={}", versionName,
			nodeId, mdfPortKey);
	// Return HTTP status 204 NO_CONTENT when the result is empty
	return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
}
} catch (Exception e) {
logger.error("Exception occurred while retrieving MdfPort for versionName={}, nodeId={}, mdfPortKey={}: {}",
		versionName, nodeId, mdfPortKey, e.getMessage(), e);
// Return HTTP status 500 INTERNAL_SERVER_ERROR when an exception occurs
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
}
}
//**
@RequestMapping(value = "/getOdfPortByKey", method = RequestMethod.GET, params = { "versionName", "nodeId",
"odfPortKey" }, produces = "application/json")
public ResponseEntity<OdfPort> getOdfPortByKey(@RequestParam String versionName, @RequestParam String nodeId,
@RequestParam String odfPortKey) {
logger.info("Received request to get ODF port by key with versionName: {}, nodeId: {}, odfPortKey: {}",
	versionName, nodeId, odfPortKey);

try {
OdfPort result = fnApisImplService.getOdfPortByKey(versionName, nodeId, odfPortKey);
if (result != null) {
	logger.info("Successfully retrieved ODF port with key: {} for nodeId: {} and versionName: {}",
			odfPortKey, nodeId, versionName);
	return ResponseEntity.ok(result);
} else {
	logger.warn("No ODF port found with key: {} for nodeId: {} and versionName: {}", odfPortKey, nodeId,
			versionName);
	return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
}
} catch (Exception e) {
logger.error(
		"Exception occurred while retrieving ODF port with key: {} for nodeId: {} and versionName: {}: {}",
		odfPortKey, nodeId, versionName, e.getMessage(), e);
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

		List<String> possibleNodes = fnApisImplService.getPossibleNodes(node1Type, typeCategory, exchangeCode,
				parentName, versionName);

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

@RequestMapping(value = "/getSiteByObjectId", method = RequestMethod.GET, params = { "siteObjectId",
"versionName" }, produces = { "application/json" })
public ResponseEntity<LightSiteDTO> getSiteByObjectId(@RequestParam String siteObjectId,
@RequestParam String versionName) {
try {
logger.info("Received request for site with object ID: {} and version: {}", siteObjectId, versionName);

if (siteObjectId == null) {
	logger.error("Missing or empty siteObjectId parameter.");
	return ResponseEntity.badRequest().body(null);
}

LightSiteDTO site = fnApisImplService.getSiteByObjectId(siteObjectId, versionName);

if (site != null && site.getObjectId() != null) {
	logger.info("Successfully retrieved site by object ID.");
	return ResponseEntity.ok(site);
} else {
	logger.warn("Site not found for object ID: {}", siteObjectId);
	return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new LightSiteDTO());
}

} catch (Exception e) {
logger.error("Error occurred while retrieving site by object ID: {}", e.getMessage(), e);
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

String version = fnApisImplService.getVersionId(versionName);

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
@RequestMapping(value = "/getVersionNames", method = RequestMethod.GET, produces = { "application/json" })
public ResponseEntity<List<String>> getVersionNames() {
	try {
		logger.info("Received request to get version names.");

		List<String> versionNames = fnApisImplService.getVersionNames();

		if (!versionNames.isEmpty()) {
			logger.info("Successfully retrieved version names.");
			return ResponseEntity.ok(versionNames);
		} else {
			logger.warn("No versions found.");
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyList());
		}
	} catch (Exception e) {
		logger.error("Error occurred while retrieving version names: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}





@RequestMapping(value = "/getLightFnObjectById", method = RequestMethod.GET, params = { "type", "id",
"versionName" }, produces = { "application/json" })
public ResponseEntity<LightFnObject> getLightFnObjectById(@RequestParam OspParentType type, @RequestParam String id,
@RequestParam String versionName) {

try {
logger.info("Received request for LightFnObject of type: {}, ID: {}, version: {}", type, id, versionName);

LightFnObject lightFnObject = fnApisImplService.getLightFnObjectById(type, id, versionName);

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







@RequestMapping(value = "/getLightFnObjectByName", method = RequestMethod.GET, params = { "type", "name",
"versionName" }, produces = { "application/json" })
public ResponseEntity<LightFnObject> getLightFnObjectByName(@RequestParam OspParentType type,
@RequestParam String name, @RequestParam String versionName) {

try {
logger.info("Received request for LightFnObject of type: {}, name: {}, version: {}", type, name,
		versionName);

LightFnObject lightFnObject = fnApisImplService.getLightFnObjectByName(type, name, versionName);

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
@RequestMapping(value = "/updatePairsStatus", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> updatePairsStatus(@RequestBody UpdatePairsStatusDtoRequestV1 request) {
	logger.info("Received request to update pairs status for SubscriberNo: {}, WO No: {}, Status: {}, User: {}",
			request.getSubscriberNo(), request.getWoNo(), request.getNewStatus(), request.getUserName());

	try {
		logger.info("Calling the service to update pairs status...");
		fnApisImplService.updatePairsStatus(request.getUserName(), request.getVersionName(),
				request.getSubscriberNo(), request.getWoNo(), request.getNewStatus());
		logger.info("Pairs status updated successfully for SubscriberNo: {}", request.getSubscriberNo());
		return ResponseEntity.ok("Pairs status updated successfully.");
	} catch (Exception e) {
		logger.error("Failed to update pairs status for SubscriberNo: {}. Error: {}", request.getSubscriberNo(),
				e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Failed to update pairs status: " + e.getMessage());
	}
}

@RequestMapping(value = "/getMdfType", method = RequestMethod.GET, params = {
		"name" }, produces = "application/json")
public ResponseEntity<MdfTypeDto> getMdfType(@RequestParam String name) {
	try {
		logger.info("Received request to get MdfType with name: {}", name);
		MdfTypeDto mdfType = fnApisImplService.getMdfType(name);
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

@RequestMapping(value = "/parseCabinets", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseCabinets(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("Received request to parseCabinets with folderPath: {} and versionName: {}", folderPath,
			versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseCabinets(folderPath, versionName);
		logger.info("Successfully parsed cabinets with folderPath: {} and versionName: {}", folderPath,
				versionName);
		return ResponseEntity.ok(result);

	} catch (Exception e) {
		logger.error("Error occurred while parsing cabinets for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}
@RequestMapping(value = "/parseDPs", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseDPs(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("Received request to parseDPs with folderPath: {} and versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseDPs(folderPath, versionName);
		logger.info("Successfully parsed DPs with folderPath: {} and versionName: {}", folderPath, versionName);
		return ResponseEntity.ok(result);

	} catch (Exception e) {
		logger.error("Error occurred while parsing DPs for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}
@RequestMapping(value = "/parseFDHs", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseFDHs(@RequestParam("folderPath") String folderPath,
		@RequestParam("cabinetTypes") Set<String> cabinetTypes, @RequestParam("versionName") String versionName) {
	logger.info("START EXECUTING parseFDHs... folderPath: {}, cabinetTypes: {}, versionName: {}", folderPath,
			cabinetTypes, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseFDHs(folderPath, cabinetTypes, versionName);
		logger.info("Successfully parsed FDHs with folderPath: {}, cabinetTypes: {}, versionName: {}", folderPath,
				cabinetTypes, versionName);
		return ResponseEntity.ok(result);
	} catch (Exception e) {
		logger.error("Error occurred while parsing FDHs for folderPath: {}, cabinetTypes: {}, versionName: {}",
				folderPath, cabinetTypes, versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}

@RequestMapping(value = "/parseAPs", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseAPs(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("Received request to parseAPs with folderPath: {} and versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseAPs(folderPath, versionName);
		logger.info("Successfully parsed APs with folderPath: {} and versionName: {}", folderPath, versionName);
		return ResponseEntity.ok(result);

	} catch (Exception e) {
		logger.error("Error occurred while parsing APs for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}

@RequestMapping(value = "/parseActiveNodes", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseActiveNodes(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("START EXECUTING parseActiveNodes... folderPath: {}, versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseActiveNodes(folderPath, versionName);
		logger.info("Successfully parsed ActiveNodes with folderPath: {} and versionName: {}", folderPath,
				versionName);
		return ResponseEntity.ok(result);
	} catch (Exception e) {
		logger.error("Error occurred while parsing ActiveNodes for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}

@RequestMapping(value = "/parseODFs", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseODFs(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("START EXECUTING parseODFs... folderPath: {}, versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseODFs(folderPath, versionName);
		logger.info("Successfully parsed ODFs with folderPath: {} and versionName: {}", folderPath, versionName);
		return ResponseEntity.ok(result);
	} catch (Exception e) {
		logger.error("Error occurred while parsing ODFs for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}
@RequestMapping(value = "/parseMDFs", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseMDFs(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("START EXECUTING parseMDFs... folderPath: {}, versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseMDFs(folderPath, versionName);
		logger.info("Successfully parsed MDFs with folderPath: {} and versionName: {}", folderPath, versionName);
		return ResponseEntity.ok(result);
	} catch (Exception e) {
		logger.error("Error occurred while parsing MDFs for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}
@RequestMapping(value = "/parseFTPs", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseFTPs(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("START EXECUTING parseFTPs... folderPath: {}, versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseFTPs(folderPath, versionName);
		logger.info("Successfully parsed FTPs with folderPath: {} and versionName: {}", folderPath, versionName);
		return ResponseEntity.ok(result);
	} catch (Exception e) {
		logger.error("Error occurred while parsing FTPs for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}
@RequestMapping(value = "/parseExchanges", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseExchanges(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("START EXECUTING parseExchanges... folderPath: {}, versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseExchanges(folderPath, versionName);
		logger.info("Successfully parsed Exchanges with folderPath: {} and versionName: {}", folderPath,
				versionName);
		return ResponseEntity.ok(result);
	} catch (Exception e) {
		logger.error("Error occurred while parsing Exchanges for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}
@RequestMapping(value = "/parseBSWs", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseBSWs(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("Received request to parseBSWs with folderPath: {} and versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseBSWs(folderPath, versionName);
		logger.info("Successfully parsed BSWs with folderPath: {} and versionName: {}", folderPath, versionName);
		return ResponseEntity.ok(result);

	} catch (Exception e) {
		logger.error("Error occurred while parsing BSWs for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}

@RequestMapping(value = "/parseCutOver", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseCutOver(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("START EXECUTING parseCutOver... folderPath: {}, versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseCutOver(folderPath, versionName);
		logger.info("Successfully parsed CutOver with folderPath: {} and versionName: {}", folderPath, versionName);
		return ResponseEntity.ok(result);
	} catch (Exception e) {
		logger.error("Error occurred while parsing CutOver for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}

@RequestMapping(value = "/parsePreconnect", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parsePreconnect(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("START EXECUTING parsePreconnect... folderPath: {}, versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parsePreconnect(folderPath, versionName);
		logger.info("Successfully parsed Preconnect with folderPath: {} and versionName: {}", folderPath,
				versionName);
		return ResponseEntity.ok(result);
	} catch (Exception e) {
		logger.error("Error occurred while parsing Preconnect for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}
@RequestMapping(value = "/parseGPONHeader", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseGPONHeader(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("START EXECUTING parseGPONHeader... folderPath: {}, versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseGPONHeader(folderPath, versionName);
		logger.info("Successfully parsed GPONHeader with folderPath: {} and versionName: {}", folderPath,
				versionName);
		return ResponseEntity.ok(result);
	} catch (Exception e) {
		logger.error("Error occurred while parsing GPONHeader for folderPath: {} and versionName: {}", folderPath,
				versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}

@RequestMapping(value = "/parseOspConnection", method = RequestMethod.GET, produces = "application/json")
public ResponseEntity<FnAutoLoadingModel> parseOspConnection(@RequestParam("folderPath") String folderPath,
		@RequestParam("versionName") String versionName) {
	logger.info("START EXECUTING parseOspConnection... folderPath: {}, versionName: {}", folderPath, versionName);

	try {
		FnAutoLoadingModel result = fnApisImplService.parseOspConnection(folderPath, versionName);
		logger.info("Successfully parsed OSP connections with folderPath: {} and versionName: {}", folderPath,
				versionName);
		return ResponseEntity.ok(result);
	} catch (Exception e) {
		logger.error("Error occurred while parsing OSP connections for folderPath: {} and versionName: {}",
				folderPath, versionName, e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}

@RequestMapping(value = "/deleteMplsDetails/{userName}", method = RequestMethod.DELETE, params = { "subscriberNo",
		"versionName" }, produces = "application/json")
public ResponseEntity<String> deleteMplsDetails(@PathVariable String userName, @RequestParam String subscriberNo,
		@RequestParam String versionName) {
	try {
		fnApisImplService.deleteMplsDetails(userName, subscriberNo, versionName);
		return ResponseEntity.ok("MPLS Details deleted successfully!");
	} catch (Exception e) {
		logger.error("Error deleting MPLS Details for username: {}. Error: {}", userName, e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error deleting MPLS Details: " + e.getMessage());
	}
}
@RequestMapping(value = "/getMplsDetailsBySubNo", method = RequestMethod.GET, params = { "versionName",
"subNo" }, produces = "application/json")
public ResponseEntity<List<TransferredMplsDetails>> getMplsDetailsBySubNo(@RequestParam String versionName,
@RequestParam String subNo) {
logger.info("Received request to get MPLS details by subNo: {}, versionName: {}", subNo, versionName);

try {
List<TransferredMplsDetails> result = fnApisImplService.getMplsDetailsBySubNo(versionName, subNo);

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



@RequestMapping(value = "/updateOspConnectionsStatus", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> updateOspConnectionsStatus(@RequestBody UpdateOspConnectionsStatusDtoRequest request) {

	try {
		logger.info("Received request to update OSP Connections status: {}");

		fnApisImplService.updateOspConnectionsStatus(request.getNewStatus(),request.getSubNo(),request.getVersionId(),request.getOspConnections());

		return ResponseEntity.ok().body("OSP Connections status updated successfully.");

	} catch (IllegalArgumentException e) {
		logger.warn("Bad request for updating OSP connections status: {}", e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error updating OSP connections status: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error updating OSP connections status: " + e.getMessage());
	}
}
@RequestMapping(value = "/getConnectivitySubscribesFromPENodes", method = RequestMethod.GET, params = {
"versionName" }, produces = "application/json")
public ResponseEntity<List<ConnectivitySubscriberDTO>> getConnectivitySubscribesFromPENodes(
@RequestParam String versionName) throws Exception {

logger.info("Received request to get connectivity subscribes for version: {}", versionName);

if (versionName == null) {
logger.error("Version name is missing.");
return ResponseEntity.badRequest().body(null);
}

try {
List<ConnectivitySubscriberDTO> subscribers = fnApisImplService
		.getConnectivitySubscribesFromPENodes(versionName);
logger.info("Successfully retrieved connectivity subscribes.");

if (subscribers != null && !subscribers.isEmpty()) {
	return ResponseEntity.ok(subscribers);
} else {
	return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyList());
}
} catch (Exception e) {
logger.error("Error occurred while retrieving connectivity subscribes: {}", e.getMessage(), e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
}
}
@RequestMapping(value = "/createNewMdf", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> createNewMdf(@RequestBody CreateNewMdfDtoRequest request) {
	try {
		logger.info(
				"Received request to create MDF with parameters: id={}, name={}, siteObjectId={}, parentId={}, parentType={}, versionName={}, mdfType={}, userName={}, workArea={}, work={}, workBy={}, code={}, exchange={}, status={}, code2={}",
				request.getId(), request.getName(), request.getSiteObjectId(), request.getParentId(),
				request.getParentType(), request.getVersionName(), request.getMdfType(), request.getUserName(),
				request.getWorkArea(), request.getWork(), request.getWorkBy(), request.getCode(),
				request.getExchange(), request.getStatus(), request.getCode2());

		fnApisImplService.createNewMdf(request);

		logger.info("MDF created successfully with name: {}", request.getName());
		return ResponseEntity.status(HttpStatus.CREATED).body("MDF created successfully");
	} catch (IllegalArgumentException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error creating MDF: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error creating MDF: " + e.getMessage());
	}
}

@RequestMapping(value = "/updateMdf", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> updateMdf(@RequestBody UpdateMdfDtoRequest request) {
	logger.info("Received request to update MDF with ID: {}", request.getId());

	try {
		logger.info("Calling the service to update MDF with the provided data...");
		fnApisImplService.updateMdf(request);
		logger.info("MDF updated successfully with ID: {}", request.getId());
		return ResponseEntity.ok("MDF updated successfully.");
	} catch (Exception e) {
		logger.error("Failed to update MDF with ID: {}. Error: {}", request.getId(), e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Failed to update MDF: " + e.getMessage());
	}
}
@RequestMapping(value = "/updateMdfAdditionalInfos", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> updateMdfAdditionalInfos(@RequestParam String versionName,
		@RequestParam String mdfObjectId, @RequestParam String info) {

	try {
		logger.info("Received request to update MDF Additional Infos for MDF object: {} with info: {}", mdfObjectId,
				info);

		fnApisImplService.updateMdfAdditionalInfos(versionName, mdfObjectId, info);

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
@RequestMapping(value = "/autoLoadFullOspConnections", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> autoLoadFullOspConnections(
		@RequestBody AutoLoadFullOspConnectionsDtoRequest request) {
	logger.info(
			"Received request to auto-load full OSP connections with Node1: {}, Node1Category: {}, Node2: {}, Node2Category: {}, VersionName: {}",
			request.getNode1(), request.getNode1Category(), request.getNode2(), request.getNode2Category(),
			request.getVersionName());

	try {
		String result = fnApisImplService.autoLoadFullOspConnections(request);

		logger.info("Successfully auto-loaded full OSP connections between Node1: {} and Node2: {}. Result: {}",
				request.getNode1(), request.getNode2(), result);
		if (result != null) {
			return ResponseEntity.ok(result);
		} else {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No content !");
		}

	} catch (IllegalArgumentException e) {
		logger.warn("Bad request for updating OSP connection status by key: {}", e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Failed to auto-load full OSP connections between Node1: {} and Node2: {}. Error: {}",
				request.getNode1(), request.getNode2(), e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Failed to auto-load full OSP connections: " + e.getMessage());
	}
}
@RequestMapping(value = "/createNewOdf", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> createNewOdf(@RequestBody CreateNewOdfDtoRequest request) {
	try {
		logger.info(
				"Received request to create ODF with parameters: id={}, name={}, siteObjectId={}, odfType={}, parentId={}, parentType={}, versionName={}, userName={}, workArea={}, work={}, workBy={}, code={}, code2={}, exchange={}, status={}",
				request.getId(), request.getName(), request.getSiteObjectId(), request.getOdfTypeId(),
				request.getParentId(), request.getParentType(), request.getVersionName(), request.getUserName(),
				request.getWorkArea(), request.getWork(), request.getWorkBy(), request.getCode(),
				request.getCode2(), request.getExchange(), request.getStatus(), request.getAddress(),
				request.getAddress2());

		fnApisImplService.createNewOdf(request);

		logger.info("ODF created successfully with name: {}", request.getName());
		return ResponseEntity.status(HttpStatus.CREATED).body("ODF created successfully");
	} catch (IllegalArgumentException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error creating ODF: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error creating ODF: " + e.getMessage());
	}
}
@RequestMapping(value = "/createNewOnt", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> createNewOnt(@RequestBody CreateNewOntDtoRequest request) {
	try {
		logger.info(
				"Received request to create ONT with parameters: objectId={}, name={}, siteObjectId={}, type={}, versionName={}, userName={}, exchange={}",
				request.getObjectId(), request.getName(), request.getSiteObjectId(), request.getType(),
				request.getVersionName(), request.getUserName(), request.getExchange());

		fnApisImplService.createNewOnt(request);

		logger.info("ONT created successfully with name: {}", request.getName());
		return ResponseEntity.status(HttpStatus.CREATED).body("ONT created successfully");
	} catch (IllegalArgumentException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error creating ONT: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error creating ONT: " + e.getMessage());
	}
}
@RequestMapping(value = "/editBont", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> editBont(@RequestBody EditBontDtoRequest request) {
	logger.info("Received request to edit BONT: {}", request);

	try {
		fnApisImplService.editBont(request);

		logger.info("Successfully edited BONT with bontId: {}", request.getBontId());
		return ResponseEntity.ok("BONT edited successfully.");

	} catch (Exception e) {
		logger.error("Error editing BONT with bontId: {}. Error: {}", request.getBontId(), e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error editing BONT: " + e.getMessage());
	}
}

@RequestMapping(value = "/editOdf", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> editOdf(@RequestBody EditOdfDtoRequest request) {
	try {
		logger.info(
				"Received request to edit ODF with parameters: id={}, data={}, versionName={}, userName={}, status={}",
				request.getId(), Arrays.toString(request.getData()), request.getVersionName(),
				request.getUserName(), request.getStatus());

		fnApisImplService.editOdf(request);

		logger.info("ODF edited successfully with ID: {}", request.getId());
		return ResponseEntity.status(HttpStatus.OK).body("ODF edited successfully.");
	} catch (IllegalArgumentException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error editing ODF: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error editing ODF: " + e.getMessage());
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

OdfTypeDTO odfType = fnApisImplService.getOdfType(name);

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
@RequestMapping(value = "/editAtb", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> editAtb(@RequestBody EditAtbDtoRequest request) {
	logger.info(
			"Received request to edit ATB with OdfportId: {}, AtbName: {}, AtbSize: {}, AtbLongitude: {}, AtbLatitude: {}, VersionName: {}",
			request.getOdfportId(), request.getAtbName(), request.getAtbSize(), request.getAtbLongitude(),
			request.getAtbLatitude(), request.getVersionName());

	try {
		fnApisImplService.editAtb(request);

		logger.info("Successfully edited ATB for OdfportId: {}", request.getOdfportId());
		return ResponseEntity.ok("ATB edited successfully.");
	} catch (Exception e) {
		logger.error("Failed to edit ATB for OdfportId: {}. Error: {}", request.getOdfportId(), e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Failed to edit ATB: " + e.getMessage());
	}
}
@RequestMapping(value = "/updateCustomerInfo", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> updateCustomerInfo(@RequestBody UpdateCustomerInfoDtoRequest request) {
	logger.info("Received request to update customer info for SubscriberNo: {}, User: {}",
			request.getSubscriberNo(), request.getUserName());
	try {
		logger.info("Calling the service to update customer info...");
		fnApisImplService.updateCustomerInfo(request);
		;
		logger.info("Customer info updated successfully for SubscriberNo: {}", request.getSubscriberNo());
		return ResponseEntity.ok("Customer info updated successfully.");
	} catch (Exception e) {
		logger.error("Failed to update customer info for SubscriberNo: {}. Error: {}", request.getSubscriberNo(),
				e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Failed to update customer info: " + e.getMessage());
	}
}

@RequestMapping(value = "/createExchange", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> createExchange(@RequestBody CreateExchangeDtoRequest request) {
	try {
		logger.info("Creating exchange with request: {}", request);
		fnApisImplService.createExchange(request);
		logger.info("Exchange created successfully");
		// 201
		return ResponseEntity.status(HttpStatus.CREATED).body("Exchange created successfully");
	} catch (Exception e) {
		logger.error("Error creating exchange: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error creating exchange: " + e.getMessage());
	}
}
@RequestMapping(value = "/editExchange", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> editExchange(@RequestBody EditExchangeDtoRequest request) {
	logger.info("Attempting to edit exchange with exchangeCode: {}", request.getExchangeCode());
	try {
		fnApisImplService.editExchange(request);
		logger.info("Exchange with exchangeCode: {} edited successfully.", request.getExchangeCode());
		return ResponseEntity.ok("Exchange edited successfully");
	} catch (Exception e) {
		logger.error("Error editing exchange with exchangeCode: {}. Error: {}", request.getExchangeCode(),
				e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error editing exchange: " + e.getMessage());
	}
}
@RequestMapping(value = "/updateExchange", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> updateExchange(@RequestBody UpdateExchangeDtoRequest request) {
	logger.info("Received request to update Exchange: {}", request);
	try {
		fnApisImplService.updateExchange(request);
		logger.info("Successfully updated Exchange .");
		return ResponseEntity.ok("Exchange updated successfully.");
	} catch (Exception e) {
		logger.error("Error updating Exchange Error: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Failed to update exchange: " + e.getMessage());
	}
}
@RequestMapping(value = "/deleteExchange/{exchangeCode}", method = RequestMethod.DELETE, params = {
"versionName" }, produces = "application/json")
public ResponseEntity<String> deleteExchange(@PathVariable String exchangeCode, @RequestParam String versionName) {
logger.info("Attempting to delete exchange with code: {}, version: {}", exchangeCode, versionName);
try {
	fnApisImplService.deleteExchange(exchangeCode, versionName);
logger.info("Exchange with code: {} deleted successfully.", exchangeCode);
return ResponseEntity.ok("Exchange deleted successfully");
} catch (Exception e) {
logger.error("Error deleting exchange with code: {}. Error: {}", exchangeCode, e.getMessage(), e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		.body("Error deleting exchange: " + e.getMessage());
}
}
@RequestMapping(value = "/getLightCabinetByCode", method = RequestMethod.GET, params = { "exchangeCode",
		"cabinetCode", "versionName" }, produces = "application/json")
public ResponseEntity<LightTelecomNodeBean> getLightCabinetByCode(@RequestParam String exchangeCode,
		@RequestParam String cabinetCode, @RequestParam String versionName) {
	logger.info(
			">>> getLightCabinetByCode endpoint called with parameters: exchangeCode={}, cabinetCode={}, versionName={}",
			exchangeCode, cabinetCode, versionName);

	try {
		LightTelecomNodeBean foundedCabinet = fnApisImplService.getLightCabinetByCode(exchangeCode, cabinetCode,
				versionName);

		if (foundedCabinet != null) {
			logger.info("Successfully retrieved cabinet for exchangeCode={}, cabinetCode={}, versionName={}",
					exchangeCode, cabinetCode, versionName);
			// Return the result with HTTP status 200 OK
			return ResponseEntity.ok(foundedCabinet);
		} else {
			logger.warn("No cabinet found for exchangeCode={}, cabinetCode={}, versionName={}", exchangeCode,
					cabinetCode, versionName);
			// Return HTTP status 204 NO_CONTENT when the result is empty
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
		}
	} catch (Exception e) {
		logger.error(
				">>> Exception occurred while retrieving cabinet for exchangeCode={}, cabinetCode={}, versionName={}: {}",
				exchangeCode, cabinetCode, versionName, e.getMessage(), e);
		// Return HTTP status 500 INTERNAL_SERVER_ERROR when an exception occurs
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}
@RequestMapping(value = "/getLightCabinetsByCodes", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<List<LightTelecomNodeBean>> getLightCabinetsByCodes(
		@RequestBody LightCabinetsDtoRequest request) {
	logger.info("Received request to get light cabinets by codes with parameters: {}", request);
	try {
		List<LightTelecomNodeBean> lightCabinets = fnApisImplService.getLightCabinetsByCodes(
				request);

		if (lightCabinets != null && !lightCabinets.isEmpty()) {
			logger.info("Successfully retrieved light cabinets. Number of cabinets found: {}",
					lightCabinets.size());
			// Return the result with HTTP status 200 OK
			return ResponseEntity.ok(lightCabinets);
		} else {
			logger.info("No light cabinets found for the given parameters.");
			// Return HTTP status 204 NO_CONTENT when the result is empty
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyList());
		}
	} catch (Exception e) {
		logger.error("Exception occurred while retrieving light cabinets by codes: {}", e.getMessage(), e);
		// Return HTTP status 500 INTERNAL_SERVER_ERROR when an exception occurs
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
	}
}
@RequestMapping(value = "/updateMdfPort", method = RequestMethod.PUT,produces = "application/json")
public ResponseEntity<String> updateMdfPort(
        @RequestParam("port") String port,
        @RequestParam("bsw") String bsw,
        @RequestParam("bswPair") String bswPair,
        @RequestParam("versionName") String versionName) {

try {
logger.info("Received request to update MDF Port: {}", port);

fnApisImplService.updateMdfPort(port,bsw,bswPair, versionName);

return ResponseEntity.ok().body("MDF Port updated successfully.");

} catch (IllegalArgumentException e) {
logger.warn("Bad request for updating MDF Port: {}", e.getMessage());
return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

} catch (Exception e) {
logger.error("Error updating MDF Port: {}", e.getMessage(), e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		.body("Error updating MDF Port: " + e.getMessage());
}
}
@RequestMapping(value = "/deleteMdf/{mdfId}", method = RequestMethod.DELETE, params = {
"versionName" }, produces = "application/json")
public ResponseEntity<String> deleteMdf(@PathVariable String mdfId, @RequestParam String versionName) {
try {
	fnApisImplService.deleteMdf(mdfId, versionName);
logger.info("Mdf with id: {} deleted successfully.", mdfId);
return ResponseEntity.ok("Exchange deleted successfully");
} catch (Exception e) {
logger.error("Error deleting Mdf with id: {}. Error: {}", mdfId, e.getMessage(), e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		.body("Error deleting Mdf: " + e.getMessage());
}
}
@RequestMapping(value = "/deleteOdf/{odfId}", method = RequestMethod.DELETE, params = {
"versionName" }, produces = "application/json")
public ResponseEntity<String> deleteOdf(@PathVariable String odfId, @RequestParam String versionName) {
try {
	fnApisImplService.deleteOdf(odfId, versionName);
logger.info("Odf with ID: {} deleted successfully.", odfId);
return ResponseEntity.ok("Odf deleted successfully!");
} catch (Exception e) {
logger.error("Error deleting Odf with ID: {}. Error: {}", odfId, e.getMessage(), e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		.body("Error deleting Odf: " + e.getMessage());
}}

@RequestMapping(value = "/deleteOpticalSplitter/{opticalSplitterId}", method = RequestMethod.DELETE, params = {
"versionName" }, produces = "application/json")
public ResponseEntity<String> deleteOpticalSplitter(@PathVariable String opticalSplitterId,
@RequestParam String versionName) {
try {
	fnApisImplService.deleteOpticalSplitter(opticalSplitterId, versionName);
logger.info("Optical Splitter with ID: {} deleted successfully.", opticalSplitterId);
return ResponseEntity.ok("Optical Splitter deleted successfully.");
} catch (Exception e) {
logger.error("Error deleting Optical Splitter with ID: {}. Error: {}", opticalSplitterId, e.getMessage(),
		e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		.body("Error deleting Optical Splitter: " + e.getMessage());
}
}
@RequestMapping(value = "/createDpoint", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> createDpoint(@RequestBody CreateDpointDtoRequest request) {
	logger.info(
			"Received request to create Dpoint with parameters: objectId={}, name={}, siteObjectId={}, idfCode={}, parentType={}, type={}, code={}, exchange={}, status={}, code2={}, versionName={}, userName={}, g3EFid={}, featureType={}, sdoY={}, sdoX={}, featureNbrSize={}, governorate={}, wilayat={}, town={}, jobState={}",
			request.getObjectId(), request.getName(), request.getSiteObjectId(), request.getIdfCode(),
			request.getParentType(), request.getType(), request.getCode(), request.getExchange(),
			request.getStatus(), request.getCode2(), request.getVersionName(), request.getUserName(),
			request.getG3EFid(), request.getFeatureType(), request.getSdoY(), request.getSdoX(),
			request.getFeatureNbrSize(), request.getGovernorate(), request.getWilayat(), request.getTown(),
			request.getJobState());

	try {
		fnApisImplService.createDpoint(request);

		logger.info("Successfully created Dpoint: {}", request.getName());
		// 201
		return ResponseEntity.status(HttpStatus.CREATED).body("Dpoint created successfully");
	} catch (Exception e) {
		logger.error("Error creating Dpoint: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error creating Dpoint: " + e.getMessage());
	}
}
@RequestMapping(value = "/updateDpPort", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> updateDpPort(@RequestBody UpdateDpPortDtoRequest request) {
	logger.info("Received request to update DP Port: {}", request);

	try {
		fnApisImplService.updateDpPort(request);

		logger.info("Successfully updated DP Port with dpCode: {}", request.getDpCode());
		return ResponseEntity.ok("DP Port updated successfully.");

	} catch (Exception e) {
		logger.error("Error updating DP Port with dpCode: {}. Error: {}", request.getDpCode(), e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error updating DP Port: " + e.getMessage());
	}
}
@RequestMapping(value = "/createCabinet", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> createCabinet(@RequestBody CreateCabinetDtoRequest request) {
	try {
		logger.info("Received request to create cabinet with parameters: {}", request);

		fnApisImplService.createCabinet(request);
		// 201
		return ResponseEntity.status(HttpStatus.CREATED).body("Cabinet created successfully");
	} catch (Exception e) {
		logger.error("Error while trying to create cabinet: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error creating cabinet: " + e.getMessage());
	}
}
@RequestMapping(value = "/createFdh", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> createFdh(@RequestBody CreateFdhDtoRequest request) {
	try {
		logger.info("Creating FDH with request: {}", request);

		fnApisImplService.createFdh(request);

		logger.info("FDH created successfully");
		// 201
		return ResponseEntity.status(HttpStatus.CREATED).body("FDH created successfully");
	} catch (Exception e) {
		logger.error("Error creating FDH: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error creating FDH: " + e.getMessage());
	}
}
@RequestMapping(value = "/createFtp", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<Odf> createFtp(@RequestBody CreateFtpDtoRequest request) {
	logger.info("Received request to create FTP with objectId: {}", request.getObjectId());
	try {
		Odf response = fnApisImplService.createFtp(request);
		if (response != null) {
			logger.info("FTP created successfully with objectId: {}", request.getObjectId());
			return ResponseEntity.status(HttpStatus.CREATED).body(response);
		} else {
			// 400
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
		}

	} catch (Exception e) {
		logger.error("Error creating FTP: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}
@RequestMapping(value = "/createNewFtp", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<LightNptObject> createNewFtp(@RequestBody CreateNewFtpDtoRequest request) {
	logger.info("Received request to create new FTP with objectId: {}", request.getObjectId());
	try {
		LightNptObject newFtp = fnApisImplService.createNewFtp(request);

		if (newFtp != null) {
			logger.info("New FTP created successfully with ID: {}", newFtp.getId());
			return ResponseEntity.status(HttpStatus.CREATED).body(newFtp);
		} else {
			logger.warn("FTP creation failed, returning empty response");
			// 400
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
		}
	} catch (Exception e) {
		logger.error("Error creating new FTP: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}

@RequestMapping(value = "/createAp", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> createAp(@RequestBody CreateApDtoRequest request) {
	try {
		logger.info("Received request to create AP with details: {}", request);

		fnApisImplService.createAp(request);

		// 201 Created
		return ResponseEntity.status(HttpStatus.CREATED).body("AP created successfully");

	} catch (IllegalArgumentException e) {
		logger.warn("Bad request for creating AP: {}", e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (HttpClientErrorException e) {
		logger.warn("Client error creating AP: {}", e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Client error: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error creating AP: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating AP: " + e.getMessage());
	}
}
@RequestMapping(value = "/addATB", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> addATB(@RequestBody AddATBDtoRequest request) {
	try {
		logger.info(
				"Received request to add ATB with parameters: ftpObjectId={}, exchangeCode={}, apCode={}, portKey={}, atbName={}, atbSize={}, atbLongitude={}, atbLatitude={}, versionName={}",
				request.getFtpObjectId(), request.getExchangeCode(), request.getApCode(), request.getPortKey(),
				request.getAtbName(), request.getAtbSize(), request.getAtbLongitude(), request.getAtbLatitude(),
				request.getVersionName());

		fnApisImplService.addATB(request);

		logger.info("ATB added successfully with name: {}", request.getAtbName());
		// 201
		return ResponseEntity.status(HttpStatus.CREATED).body("ATB added successfully");
	} catch (Exception e) {
		logger.error("Error adding ATB: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error adding ATB: " + e.getMessage());
	}
}
@RequestMapping(value = "/checkAndUpdateFtpSize", method = RequestMethod.PUT, params = { "versionName", "ftpId",
"apId" }, produces = "application/json")
public ResponseEntity<String> checkAndUpdateFtpSize(@RequestParam String versionName, @RequestParam String ftpId,
@RequestParam String apId) {
logger.info("Received request to check and update FTP size for versionName: {}, ftpId: {}, apId: {}",
	versionName, ftpId, apId);
try {
	fnApisImplService.checkAndUpdateFtpSize( ftpId, apId,versionName);
logger.info("Successfully checked and updated FTP size for ftpId: {}", ftpId);
return ResponseEntity.ok("FTP size checked and updated successfully.");
} catch (Exception e) {
logger.error("Error checking and updating FTP size for ftpId: {}. Error: {}", ftpId, e.getMessage(), e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		.body("Error checking and updating FTP size: " + e.getMessage());
}
}
@RequestMapping(value = "/editAP", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> editAp(@RequestBody EditApDtoRequest request) {
	try {
		logger.info("Editing AP with ID: {}", request.getId());
		fnApisImplService.editAP(request);
		logger.info("AP edited successfully with ID: {}", request.getId());
		return ResponseEntity.ok("AP edited successfully.");
	} catch (Exception e) {
		logger.error("Error editing AP with ID: {}. Error: {}", request.getId(), e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error editing AP: " + e.getMessage());
	}
}
@RequestMapping(value = "/editDP", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> editDP(@RequestBody EditDPDtoRequest request) {
	logger.info("Attempting to edit DP with objectId: {}", request.getObjectId());
	try {
		fnApisImplService.editDP(request);
		logger.info("DP with objectId: {} edited successfully.", request.getObjectId());
		return ResponseEntity.ok("DP edited successfully.");
	} catch (Exception e) {
		logger.error("Error editing DP with objectId: {}. Error: {}", request.getObjectId(), e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error editing DP: " + e.getMessage());
	}
}
@RequestMapping(value = "/editCabinet", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> editCabinet(@RequestBody EditCabinetDtoRequest request) {
	logger.info("Attempting to edit cabinet with objectId: {}", request.getObjectId());
	try {
		fnApisImplService.editCabinet(request);
		logger.info("Cabinet with objectId: {} edited successfully.", request.getObjectId());
		return ResponseEntity.ok("Cabinet edited successfully.");
	} catch (Exception e) {
		logger.error("Error editing cabinet with objectId: {}. Error: {}", request.getObjectId(), e.getMessage(),
				e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error editing cabinet: " + e.getMessage());
	}
}
@RequestMapping(value = "/editFiberCabinet", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> editFiberCabinet(@RequestBody EditFiberCabinetDtoRequest request) {
	logger.info("Attempting to edit fiber cabinet with objectId: {}", request.getObjectId());
	try {
		fnApisImplService.editFiberCabinet(request);
		logger.info("Fiber cabinet with objectId: {} edited successfully.", request.getObjectId());
		return ResponseEntity.ok("Fiber cabinet edited successfully.");
	} catch (Exception e) {
		logger.error("Error editing fiber cabinet with objectId: {}. Error: {}", request.getObjectId(),
				e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error editing fiber cabinet: " + e.getMessage());
	}
}

@RequestMapping(value = "/editOnt", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> editOnt(@RequestBody EditOntDtoRequest request) {
	logger.info("Received request to edit ONT: {}", request);

	try {
		fnApisImplService.editOnt(request);

		logger.info("Successfully edited ONT with objectId: {}", request.getObjectId());
		return ResponseEntity.ok("ONT edited successfully.");

	} catch (Exception e) {
		logger.error("Error editing ONT with objectId: {}. Error: {}", request.getObjectId(), e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error editing ONT: " + e.getMessage());
	}
}
@RequestMapping(value = "/copyOdfCabinetAndMagazineCfg", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> copyOdfCabinetAndMagazineCfg(
		@RequestBody CopyOdfCabinetAndMagazineCfgDtoRequest request) {
	logger.info("Received request to copy ODF Cabinet and Magazine Config from srcOdfId: {} to destOdfs: {}",
			request.getSrcOdfId(), request.getDestOdfs());

	try {
		logger.info("Calling the service to copy ODF Cabinet and Magazine Config...");
		fnApisImplService.copyOdfCabinetAndMagazineCfg(request);
		logger.info("Successfully copied ODF Cabinet and Magazine Config from srcOdfId: {}", request.getSrcOdfId());
		return ResponseEntity.ok("ODF Cabinet and Magazine Configuration copied successfully.");
	} catch (Exception e) {
		logger.error("Failed to copy ODF Cabinet and Magazine Config for srcOdfId: {}. Error: {}",
				request.getSrcOdfId(), e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Failed to copy ODF Cabinet and Magazine Config: " + e.getMessage());
	}
}
@RequestMapping(value = "/getPENodesIds", method = RequestMethod.GET, params = { "versionName" }, produces = {
"application/json" })
public ResponseEntity<List<String>> getPENodesIds(@RequestParam String versionName) {

try {
if (versionName == null || versionName.isEmpty()) {
	logger.error("Missing input: versionName");
	return ResponseEntity.badRequest().body(null);
}

logger.info("Received request for PE Nodes IDs for versionName: {}", versionName);

List<String> peNodesIds = fnApisImplService.getPENodesIds(versionName);

if (peNodesIds != null && !peNodesIds.isEmpty()) {
	logger.info("Successfully retrieved PE Nodes IDs.");
	return ResponseEntity.ok(peNodesIds);
} else {
	logger.warn("No PE Nodes found for versionName: {}", versionName);
	return ResponseEntity.status(HttpStatus.NO_CONTENT).body(peNodesIds);
}

} catch (Exception e) {
logger.error("Error occurred while retrieving PE Nodes IDs: {}", e.getMessage(), e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
}
}
@RequestMapping(value = "/getRouterObjectIdbyID", method = RequestMethod.GET, params = { "routerId", "manufacturer",
"versionName" }, produces = { "application/json" })
public ResponseEntity<String> getRouterObjectIdbyID(@RequestParam String routerId,
@RequestParam ManufacturerValue manufacturer, @RequestParam String versionName) {

try {
logger.info("Received request for router object ID with routerId: {}, manufacturer: {}, versionName: {}",
		routerId, manufacturer, versionName);

if (routerId == null) {
	logger.error("Missing required parameters: routerId or versionName.");
	return ResponseEntity.badRequest().body(null);
}

String routerObjectId = fnApisImplService.getRouterObjectIdbyID(routerId, manufacturer, versionName);

if (routerObjectId != null) {
	logger.info("Successfully retrieved router object ID.");
	return ResponseEntity.ok(routerObjectId);
} else {
	logger.warn("Router object ID not found for routerId: {} and manufacturer: {}.", routerId,
			manufacturer);
	return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No content !");
}

} catch (Exception e) {
logger.error("Error occurred while retrieving router object ID: {}", e.getMessage(), e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
}
}
@RequestMapping(value = "/updateOspConnectionStatusByKey", method = RequestMethod.PUT, produces = "applications/json")
public ResponseEntity<String> updateOspConnectionStatusByKey(@RequestParam String versionName,
		@RequestParam String subscriberNo, @RequestParam String status, @RequestParam String id) {

	try {
		logger.info(
				"Received request to update OSP Connection status by key with versionName={}, subscriberNo={}, status={}, id={}",
				versionName, subscriberNo, status, id);

		fnApisImplService.updateOspConnectionStatusBykey(versionName, subscriberNo, status, id);

		return ResponseEntity.ok().body("OSP Connection status updated successfully.");

	} catch (IllegalArgumentException e) {
		logger.warn("Bad request for updating OSP connection status by key: {}", e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error updating OSP connection status by key: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error updating OSP connection status by key: " + e.getMessage());
	}
}
@RequestMapping(value = "/saveOrUpdateOspConnection", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> saveOrUpdateOspConnection(@RequestBody SaveOrUpdateOspConnectionDtoRequest request) {
	try {
		logger.info("Received request to save or update Osp Connection: {}", request);
		fnApisImplService.saveOrUpdateOspConnection(request);
		return ResponseEntity.status(HttpStatus.CREATED).body("Osp Connection saved successfully.");
	} catch (IllegalArgumentException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());
	} catch (Exception e) {
		logger.error("Error saving or update osp connection: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error saving or update Osp Connection: " + e.getMessage());
	}
}
@RequestMapping(value = "/createNewExchange", method = RequestMethod.POST, produces = { "application/json" })
public ResponseEntity<String> createNewExchange(@RequestBody CreateNewExchangeDtoRequest request) {
	try {
		fnApisImplService.createNewExchange(request);
		logger.info("Successfully creating a new exchange.");
		return new ResponseEntity<>("Exchange created successfully.", HttpStatus.CREATED);
	} catch (IllegalArgumentException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error occurred while creating the exchange: " + e.getMessage(), e);
		return new ResponseEntity<>("Failed to create exchange: " + e.getMessage(),
				HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
@RequestMapping(value = "/updateFdh", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> updateFdh(@RequestBody UpdateFdhDtoRequest request) {
	try {
		logger.info("Received request to update Fdh : {}", request);
		fnApisImplService.updateFdh(request);
		return ResponseEntity.ok().body("Fdh updated successfully .");
	} catch (IllegalArgumentException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());
	} catch (Exception e) {
		logger.error("Error updating Fdh : {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error updating Fdh ." + e.getMessage());
	}
}
@RequestMapping(value = "/getTypeCategoryByNodeName", method = RequestMethod.GET, params = { "device",
"versionName" }, produces = { "application/json" })
public ResponseEntity<String> getTypeCategoryByNodeName(@RequestParam String device,
@RequestParam String versionName) {

try {
logger.info("Received request for type category with device: {} and versionName: {}", device, versionName);

if (device == null) {
	logger.error("Missing required parameters: device.");
	return ResponseEntity.badRequest().body("Missing required parameter: device.");
}

String typeCategory = fnApisImplService.getTypeCategoryByNodeName(device, versionName);

if (typeCategory != null) {
	logger.info("Successfully retrieved type category: {}", typeCategory);
	return ResponseEntity.ok(typeCategory);
} else {
	logger.warn("Type category not found for device: {}", device);
	return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Type category not found for device");
}

} catch (Exception e) {
logger.error("Error occurred while retrieving type category: {}", e.getMessage(), e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		.body("An error occurred while processing your request.");
}
}
@RequestMapping(value = "/createSite", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> createSite(@RequestBody CreateSiteDtoRequest request) {
	try {
		logger.info(
				"Received request to create site with parameters: siteName={}, siteId={}, lat={}, longitude={}, address={}, cityId={}, versionName={}, userName={}",
				request.getSiteName(), request.getSiteId(), request.getLat(), request.getLongitude(),
				request.getAddress(), request.getCityId(), request.getVersionName(), request.getUserName());

		fnApisImplService.createSite(request);

		logger.info("Site created successfully with name: {}", request.getSiteName());
		return ResponseEntity.status(HttpStatus.CREATED).body("Site created successfully");
	} catch (IllegalArgumentException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error creating site: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error creating site: " + e.getMessage());
	}
}
@RequestMapping(value = "/editSite", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> editSite(@RequestBody EditSiteDtoRequest request) {
	try {
		logger.info(
				"Received request to edit site with parameters: siteId={}, siteName={}, latitude={}, longitude={}, address={}, cityId={}, versionName={}, userName={}",
				request.getSiteId(), request.getSiteName(), request.getLatitude(), request.getLongitude(),
				request.getAddress(), request.getCityId(), request.getVersionName(), request.getUserName());
		fnApisImplService.editSite(request);

		logger.info("Site edited successfully with ID: {}", request.getSiteId());
		return ResponseEntity.status(HttpStatus.OK).body("Site edited successfully.");
	} catch (IllegalArgumentException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error editing site: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error editing site: " + e.getMessage());
	}
}

@RequestMapping(value = "/saveH248Instance", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> saveH248Instance(@RequestParam String nodeId, @RequestParam String mgIp,
		@RequestParam String mgPort, @RequestParam String mgId, @RequestParam String versionName) {
	try {
		logger.info(
				"Received request to save H248 Instance with nodeId={}, mgIp={}, mgPort={}, mgId={}, versionName={}",
				nodeId, mgIp, mgPort, mgId, versionName);

		fnApisImplService.saveH248Instance(nodeId, mgIp, mgPort, mgId, versionName);

		logger.info("H248 Instance saved successfully for nodeId: {}", nodeId);
		return ResponseEntity.status(HttpStatus.OK).body("H248 Instance saved successfully.");
	} catch (IllegalArgumentException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error saving H248 Instance: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error saving H248 Instance: " + e.getMessage());
	}
}
@RequestMapping(value = "/getVaprocCmdValueByName2", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<Map<String, String>> getVaprocCmdValueByName2(
		@RequestBody GetVaprocCmdValueByNameDtoRequest2 request) {
	logger.info(
			"Received request to get Vaproc CMD values with SubscriberNo: {}, AcceptableServiceTypes: {}, AdditionalService: {}, VersionName: {}",
			request.getSubscriberNo(), request.getAcceptableServiceTypes(), request.getAdditionalService(),
			request.getVersionName());

	try {
		Map<String, String> result = fnApisImplService.getVaprocCmdValueByName(request);

		logger.info("Successfully retrieved Vaproc CMD values for SubscriberNo: {}", request.getSubscriberNo());

		return ResponseEntity.ok(result);
	} catch (Exception e) {
		logger.error("Failed to retrieve Vaproc CMD values for SubscriberNo: {}. Error: {}",
				request.getSubscriberNo(), e.getMessage(), e);

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyMap());
	}
}
@RequestMapping(value = "/deleteOspConnectionsByOspId", method = RequestMethod.DELETE, produces = "application/json")
public ResponseEntity<String> deleteOspConnectionsByOspId(@RequestParam String ospIdToDelete,
		@RequestParam Boolean forceDelete, @RequestParam String versionName) {
	try {
		logger.info(
				"Received request to deleteOspConnectionsByOspId: ospConnectionID={}, forceDelete={}, versionName={}",
				ospIdToDelete, forceDelete, versionName);

		fnApisImplService.deleteOspConnections(ospIdToDelete, forceDelete, versionName);

		logger.info("OSP connection deleted successfully.");
		return ResponseEntity.status(HttpStatus.OK).body("OSP connection deleted successfully.");
	} catch (Exception e) {
		logger.error("Error deleting OSP connection: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error deleting OSP connection: " + e.getMessage());
	}
}
@RequestMapping(value = "/getTid", method = RequestMethod.GET, params = { "nodeId","nodeName","subno","activePortKey",
"versionName" }, produces = { "application/json" })
public ResponseEntity<String> getTid(@RequestParam String nodeId,@RequestParam String nodeName,@RequestParam String subno,@RequestParam String activePortKey,
@RequestParam String versionName) {

try {
logger.info("Received request for Tid with nodeId: {} and nodeName: {} and subno: {} and activePortKey: {} and versionName: {}",
		nodeId,nodeName,subno,activePortKey, versionName);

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

String tid = fnApisImplService.getTid(nodeId, nodeName, subno, activePortKey, versionName);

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



@RequestMapping(value = "/getObjectIdByNodeName", method = RequestMethod.GET, params = { "nodeName",
"versionName" }, produces = { "application/json" })
public ResponseEntity<String> getObjectIdByNodeName(@RequestParam String nodeName,
@RequestParam String versionName) {

try {
logger.info("Received request for ObjectId with  nodeName: {}  and versionName: {}",
		nodeName, versionName);

if (nodeName == null) {
	logger.error("Missing required parameters: nodeName.");
	return ResponseEntity.badRequest().body("Missing required parameter: nodeName.");
}
if (versionName == null) {
	logger.error("Missing required parameters: versionName.");
	return ResponseEntity.badRequest().body("Missing required parameter: versionName.");
}

String objectId = fnApisImplService.getObjectIdByNodeName( nodeName, versionName);

if (objectId != null) {
	logger.info("Successfully retrieved objectId: {}", objectId);
	return ResponseEntity.ok(objectId);
} else {
	logger.warn("objectId not found for node: {}", nodeName);
	return ResponseEntity.status(HttpStatus.NO_CONTENT).body("ObjectId not found for node");
}

} catch (Exception e) {
logger.error("Error occurred while retrieving objectId: {}", e.getMessage(), e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		.body("An error occurred while processing your request.");
}

}



@RequestMapping(value = "/getBoardType", method = RequestMethod.GET, params = { "versionName","activeNodeName",
"activePortKey" }, produces = { "application/json" })
public ResponseEntity<String>  getBoardType(@RequestParam String versionName,@RequestParam String activeNodeName,@RequestParam String activePortKey) {

try {
logger.info("Received request for board Type with  nodeName: {}  and versionName: {}",
		activeNodeName, versionName);

if (activeNodeName == null) {
	logger.error("Missing required parameters: nodeName.");
	return ResponseEntity.badRequest().body("Missing required parameter: nodeName.");
}
if (versionName == null) {
	logger.error("Missing required parameters: versionName.");
	return ResponseEntity.badRequest().body("Missing required parameter: versionName.");
}

String boardType = fnApisImplService.getBoardType(versionName,activeNodeName,activePortKey);

if (boardType != null) {
	logger.info("Successfully retrieved objectId: {}", boardType);
	return ResponseEntity.ok(boardType);
} else {
	logger.warn("BoardType not found for node: {}", activeNodeName);
	return ResponseEntity.status(HttpStatus.NO_CONTENT).body("BoardType not found for node");
}

} catch (Exception e) {
logger.error("Error occurred while retrieving BoardType: {}", e.getMessage(), e);
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		.body("An error occurred while processing your request.");
}

}



@RequestMapping(value = "/autoCreateBSWByMdfPortId", method = RequestMethod.POST, produces = "application/json")
public ResponseEntity<String> autoCreateBSWByMdfPortId(@RequestBody MdfPortIdDto mdfPortIdDto) {
	try {
		logger.info(
				"Received request to create mdfPortId with parameters: mdfPortId={}, versionName={}",
				mdfPortIdDto.getMdfPortId(), mdfPortIdDto.getVersionName());

		fnApisImplService.autoCreateBSWByMdfPortId(mdfPortIdDto.getVersionName(),mdfPortIdDto.getMdfPortId());

		logger.info("autoCreateBSWByMdfPortId created successfully with mdfPortId: {}", mdfPortIdDto.getMdfPortId());
		return ResponseEntity.status(HttpStatus.CREATED).body("mdfPortId created successfully");
	} catch (IllegalArgumentException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error creating mdfPortId: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error creating mdfPortId: " + e.getMessage());
	}
}

@RequestMapping(value = "/updateBswForMdfPort", method = RequestMethod.PUT, produces = "application/json")
public ResponseEntity<String> updateBswForMdfPort(@RequestBody BswForMdfPortDto bswForMdfPortDto) {
	try {
		logger.info(
				"Received request to update BSW ");

		fnApisImplService.updateBswForMdfPort(bswForMdfPortDto.getNew_Bsw(), bswForMdfPortDto.getNew_BswPair(), bswForMdfPortDto.getVersionName(), bswForMdfPortDto.getNewDpObjectId(),
				bswForMdfPortDto.getNewDPPair());

		logger.info("BSW updated successfully ");
		return ResponseEntity.status(HttpStatus.CREATED).body("BSW updated successfully");
	} catch (IllegalArgumentException e) {

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad Request: " + e.getMessage());

	} catch (Exception e) {
		logger.error("Error update BSW: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Error  update BSW: " + e.getMessage());
	}
}

@RequestMapping(value = "/getRegion", method = RequestMethod.GET, params = { "siteId",
"versionName" }, produces = "application/json")
public ResponseEntity<String> getRegion(@RequestParam String siteId, @RequestParam String versionName) {

logger.info(">>> getRegion endpoint called with parameters: siteId={}, versionName={}", siteId, versionName);
try {
String region = fnApisImplService.getRegion(siteId, versionName);

if (region != null) {
	logger.info("Successfully retrieved region for siteId={} and versionName={}: {}", siteId, versionName,
			region);
	// Return the result and HTTP status 200 OK
	return ResponseEntity.ok(region);
} else {
	logger.warn("No region found for siteId={} and versionName={}", siteId, versionName);
	// Return HTTP status 204 NO_CONTENT
	return ResponseEntity.status(HttpStatus.NO_CONTENT)
			.body("No region found for the given siteId and versionName.");
}
} catch (Exception e) {
logger.error(">>> Exception occurred while retrieving region for siteId={} and versionName={}: {}", siteId,
		versionName, e.getMessage(), e);
// Return HTTP status 500 Internal Server Error
return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		.body("An error occurred while processing your request.");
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

NetStatus netStatus = fnApisImplService.getNetStatusByName(status);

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
@RequestMapping(value = "/getAccessNeList", method = RequestMethod.GET, params = {
"versionName" }, produces = "application/json")
public ResponseEntity<LightTelecomNodeBeanContextHolder> getAccessNeList(
@RequestParam("versionName") String versionName, @RequestParam AccessDeviceType accessType) {

logger.info("Received request to get Access NE list for VersionName: {} and AccessType: {}", versionName,
	accessType);

try {
LightTelecomNodeBeanContextHolder result = fnApisImplService.getAccessNeList(versionName, accessType);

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
LightTelecomNodeBeanContextHolder nodeListContext = fnApisImplService.getPeNeList(versionName);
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

Set<Integer> vlans = fnApisImplService.getVlansSetForSelectedPeInterface(versionName, lightInterface);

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
		LightTelecomNodeBeanContextHolder contextHolder = fnApisImplService.getCeNeList(versionName, customerId);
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
CustomNeDetailsMPLSContext context = fnApisImplService.getCeNeDetailsContext(versionName, customNeDetailsMPLS);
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
CustomNeDetailsMPLSContext context = fnApisImplService.getPeNeDetailsContext(versionName, customNeDetailsMPLS);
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
CustomNeDetailsMPLS accessDeviceDetails = fnApisImplService.getAccessDeviceDetails(subscriberNo, versionName);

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
@RequestMapping(value = "/getTransferedOspConnectionsByNode1OrNode2", method = RequestMethod.GET, params = {
		"versionName", "nodeId" }, produces = { "application/json" })
public ResponseEntity<List<TransferredOspConnection>> getTransferedOspConnectionsByNode1OrNode2(
		@RequestParam String versionName, @RequestParam String nodeId) {
	try {
		logger.info("Received request for transferred OSP connections by Node1 or Node2. Version: {}, Node ID: {}",
				versionName, nodeId);
		List<TransferredOspConnection> connections = fnApisImplService.getTransferedOspConnectionsByNode1OrNode2(versionName,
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

		List<LightCustomerExtended> customers = fnApisImplService.getActiveLightCustomersExtended();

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

		TransferredMplsDetails savedMplsDetails = fnApisImplService.saveMplsDetailsTO(userName, versionName, mplsDetailsTO);

		logger.info("Successfully saved MPLS details.");
		return ResponseEntity.ok(savedMplsDetails);

	} catch (Exception e) {
		logger.error("Error occurred while saving MPLS details: {}", e.getMessage(), e);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
	}
}

@RequestMapping(value = "/getActiveLightServiceAccounts", method = RequestMethod.GET, params = { "customerId",
		"versionName" }, produces = { "application/json" })
public ResponseEntity<List<LightServiceAccount>> getActiveLightServiceAccounts(@RequestParam String versionName,
		@RequestParam String customerId) {

	try {
		logger.info("Received request for active light service accounts for customer ID: {} and version: {}",
				customerId, versionName);

		List<LightServiceAccount> serviceAccounts = fnApisImplService.getActiveLightServiceAccounts(versionName,
				customerId);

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
		List<TransferredOspConnection> connections = fnApisImplService.getPossibleOspConnections(
				request.getNodeType(), request.getNode1Name(), request.getNode2Type(), request.getNode2Name(),
				request.getVersionName(), request.getServiceType(), request.getOrder());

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

@RequestMapping(value = "/getAccessNeDetailsContext", method = RequestMethod.POST, params = {
		"versionName" }, produces = "application/json")
public ResponseEntity<CustomNeDetailsMPLSContext> getAccessNeDetailsContext(
		@RequestParam("versionName") String versionName, @RequestBody CustomNeDetailsMPLS customNeDetailsMPLS) {

	logger.info("Received request to get NE details context for VersionName: {} with details: {}", versionName,
			customNeDetailsMPLS);

	try {
		CustomNeDetailsMPLSContext result = fnApisImplService.getAccessNeDetailsContext(versionName, customNeDetailsMPLS);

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
}

