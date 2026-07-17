package com.nettom.ace.ucmdb.api.service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.dto.EditAtbDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.EditBontDtoRequest;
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
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.LightSubscriber;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Subscriber;
import com.nettom.ace.ucmdb.domain.model.mpls.AccessDeviceType;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.mpls.CustomNeDetailsMPLSContext;
import com.nettom.ace.ucmdb.domain.model.network.mpls.TransferredMplsDetails;
import com.nettom.ace.ucmdb.domain.model.service.model.APFeasibiltyResult;
import com.nettom.ace.ucmdb.domain.model.service.model.IPCoreResult;
import com.nettom.ace.ucmdb.domain.model.service.model.MwGEFeasibilityResult;
import com.nettom.ace.ucmdb.domain.model.serviceType.LightServiceTrail;

public interface SrdApis {

	LightSiteDTO getSiteByName(String name, String versionName) throws UcmdbException;

	String getVersionId(String versionName) throws UcmdbException;

	NetStatus getNetStatusByName(String status) throws UcmdbException;

	LightFnObject getLightFnObjectById(OspParentType type, String id, String versionName) throws UcmdbException;

	OdfTypeDTO getOdfType(String name) throws UcmdbException;

	LightFnObject getLightFnObjectByName(OspParentType type, String name, String versionName) throws UcmdbException;

	MdfTypeDto getMdfType(String name) throws UcmdbException;

	List<String> getPossibleNodes(PossibleNodeType node1Type, String typeCategory, String exchangeCode,
			String parentName, String versionName) throws UcmdbException;

	List<TransferredMplsDetails> getMplsDetailsBySubNo(String versionName, String subNo) throws UcmdbException;

	List<TransferredMplsDetails> getAllMplsDetails(String versionName) throws UcmdbException;

	LightTelecomNodeBeanContextHolder getCeNeList(String versionName, String customerId) throws UcmdbException;

	void editBont(EditBontDtoRequest request) throws UcmdbException;

	LightTelecomNodeBeanContextHolder getAccessNeList(String versionName, AccessDeviceType accessType)
			throws UcmdbException;

	LightTelecomNodeBeanContextHolder getPeNeList(String versionName) throws UcmdbException;

	Set<Integer> getVlansSetForSelectedPeInterface(String versionName, LightAbstractInterface lightInterface)
			throws UcmdbException;

	CustomNeDetailsMPLSContext getCeNeDetailsContext(String versionName, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException;

	CustomNeDetailsMPLSContext getAccessNeDetailsContext(String versionName, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException;

	CustomNeDetailsMPLSContext getPeNeDetailsContext(String versionName, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException;

	CustomNeDetailsMPLS getAccessDeviceDetails(String subscriberNo, String versionName) throws UcmdbException;

	void editAtb(EditAtbDtoRequest request) throws UcmdbException;

	List<TransferredOspConnection> getTransferedOspConnectionsByNode1OrNode2(String versionName, String nodeId)
			throws UcmdbException;

	List<LightCustomerExtended> getActiveLightCustomersExtended() throws UcmdbException;

	TransferredMplsDetails saveMplsDetailsTO(String userName, String versionName, TransferredMplsDetails mplsDetailsTO)
			throws UcmdbException;

	void updateMdfAdditionalInfos(String versionName, String mdfObjectId, String info) throws UcmdbException;

	List<LightSubscriber> getLightSubscribers(Subscriber filter, String versionName) throws UcmdbException;

	List<TransferredServiceTrail> getTransferredServiceTrailsBySubscriberNo(String subscriberNo, String versionName)
			throws UcmdbException;

	CustomNeDetails getHQ(String customerName, Double hqLat, Double hqLong, String versionName) throws UcmdbException;

	double getDistanceToExc(String exc, String objectId, PossibleNodeType nodeType, String versionName)
			throws UcmdbException;

	CustomNeDetails getSubscriberCE(String subscriberNumber, String versionName) throws UcmdbException;

	Boolean subscriberExists(String subscriberNo) throws UcmdbException;

	List<LightServiceTrail> getLightServiceTrailBySubscriberNo(String subscriberNo, String versionName)
			throws UcmdbException;

	Mdf createMdf(String id, String name, String siteObjectId, String parentId, OspParentType parentType,
			String versionName, CopperDistributionFrameType mdftype, String userName, String workArea,
			LocalDateTime work, String workBy, String code, String exchange, String status, String code2)
			throws UcmdbException;

	boolean isExchangeNearby(Double siteLat, Double siteLong, Double maxDistanceInMeters, String utmZone,
			String systemCoordinates, String versionName) throws UcmdbException;

	List<APFeasibiltyResult> checkGponTrailFeasibility(Double siteLat, Double siteLong, Double maxApDistanceInMeters,
			String serviceTypeName, Integer numberOfTrails, List<LightServiceTrail> reservedServiceTrailList,
			String versionName) throws UcmdbException;

	List<IPCoreResult> getIPCoreRoute(List<String> siteIds, String versionName) throws UcmdbException;

	List<LightServiceAccount> getActiveLightServiceAccounts(String versionName, String customerId)
			throws UcmdbException;

	List<TransferredOspConnection> getPossibleOspConnections(PossibleNodeType nodeType, String node1Name,
			PossibleNodeType node2Type, String node2Name, String versionName, ServiceType serviceType, Integer order)
			throws UcmdbException;

	List<MwGEFeasibilityResult> checkExsitingMWorGENetwork(String subscriberNo, Double bandWith, String nodeId,
			String nodeType, String versionName) throws UcmdbException;

	List<MwGEFeasibilityResult> checkExsitingMWorGENetwork(Double siteLat, Double siteLong, String customerName,
			Double maxDistanceInMeters, Double bandWith, Double nbLines, Double nbChannels, String versionName)
			throws UcmdbException;

	Odf createOdf(String id, String name, String siteObjectId, OdfType odfType, String parentId,
			OspParentType parentType, String versionName, String userName, String workArea, Date work, String workBy,
			String code, String code2, String exchange, String status, String address, String address2)
			throws UcmdbException;

	Mdf editMdf(String id, String[] data, String versionName, String status, String userName) throws UcmdbException;

	void saveOrUpdateOspConnection(SaveOrUpdateOspConnectionDtoRequest request) throws UcmdbException;

	String getAdditionalInfoValue(String elementId, String attribute, String userName, String versionName)
			throws UcmdbException;

	Map<String, String> getAdditionalInfoAttributeValueByElementId(String attributeName, String userName,
			String versionName) throws UcmdbException;

	List<IPCoreResult> getRoutersRoute(List<String> siteIds, Set<String> pesObjectId, String versionName)
			throws UcmdbException;

	String getTid(String nodeId, String nodeName, String subno, String activePortKey, String versionName)
			throws UcmdbException;

}
