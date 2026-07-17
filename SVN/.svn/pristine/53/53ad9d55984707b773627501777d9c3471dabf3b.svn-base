package com.nettom.ace.ucmdb.api.service;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.dto.AddATBDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.AutoLoadFullOspConnectionsDtoRequest;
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
import com.nettom.ace.ucmdb.domain.dto.MdfTypeDto;
import com.nettom.ace.ucmdb.domain.dto.OdfTypeDTO;
import com.nettom.ace.ucmdb.domain.dto.SaveOrUpdateOspConnectionDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.TransferredOspConnection;
import com.nettom.ace.ucmdb.domain.dto.UpdateCustomerInfoDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.UpdateDpPortDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.UpdateExchangeDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.UpdateFdhDtoRequest;
import com.nettom.ace.ucmdb.domain.dto.UpdateMdfDtoRequest;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetailsMPLS;
import com.nettom.ace.ucmdb.domain.model.LightNptObject;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.mpls.AccessDeviceType;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mpls.CustomNeDetailsMPLSContext;
import com.nettom.ace.ucmdb.domain.model.network.mpls.TransferredMplsDetails;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;

public interface FnApis {
	
	public List<String> getBontName(String subscriberNo, String versionName) throws UcmdbException;
	public String getBontObjectId(String bontName, String versionName) throws UcmdbException ;
	public boolean checkExchangeByExchangeCode(String exchangeCode,String versionName)  throws UcmdbException;
	public List<String> getVpnNames(String versionName) throws UcmdbException;
	public LightSiteDTO getSiteByName(String name, String versionName) throws UcmdbException;
	public String getNodeTypeName(String nodeId, String versionName) throws UcmdbException;
	public String getNodeType(String nodeId, String versionName) throws UcmdbException;
	public String getBswPair(String mdfPortId, String versionName) throws UcmdbException;
	public String getApsByFDH(String fdhCode, String exchangeCode, String versionName) throws UcmdbException;
	public LightTelNodeDTO getCabinetUnderDaughterExchange(String motherExchangeCode, String cabinetCode,String versionName)throws UcmdbException;
	public Map<String, String> getCmdParameterValueByCmdName(String nodeId, String commandName, String versionName) throws UcmdbException;
	public Map<String, String> getElementAdditionalInfo(String elementId, String versionName) throws UcmdbException;
	public String getRegion(String siteId, String versionName)  throws UcmdbException;
	public LightOdfPort getLightOdfPortByKey(String versionName, String nodeId, String odfPortKey) throws UcmdbException;
	public MdfPort getMdfPortByKey(String versionName, String nodeId, String mdfPortKey) throws UcmdbException;
	public OdfPort getOdfPortByKey(String versionName, String nodeId, String odfPortKey) throws UcmdbException;
	public List<String> getPossibleNodes(PossibleNodeType node1Type, String typeCategory, String exchangeCode,String parentName, String versionName) throws UcmdbException;
	public LightSiteDTO getSiteByObjectId(String siteObjectId, String versionName) throws UcmdbException;
	public String getVersionId(String versionName) throws UcmdbException;
	public List<String> getVersionNames();
	public LightFnObject getLightFnObjectById(OspParentType type, String id, String versionName) throws UcmdbException;
	public LightFnObject getLightFnObjectByName(OspParentType type, String name, String versionName) throws UcmdbException;
	public void updatePairsStatus(String userName, String versionName, String subscriberNo, String woNo,
			String newStatus) throws UcmdbException ;
	public MdfTypeDto getMdfType(String name) throws UcmdbException;
	public FnAutoLoadingModel parseCabinets(String folderPath, String versionName) throws UcmdbException;
	public FnAutoLoadingModel parseDPs(String folderPath, String versionName) throws UcmdbException;
	public FnAutoLoadingModel parseFDHs(String folderPath, Set<String> cabinetTypes, String versionName)  throws UcmdbException;
	public FnAutoLoadingModel parseAPs(String folderPath, String versionName)  throws UcmdbException;
	public FnAutoLoadingModel parseActiveNodes(String folderPath, String versionName)  throws UcmdbException;
	public FnAutoLoadingModel parseODFs(String folderPath, String versionName) throws UcmdbException;
	public FnAutoLoadingModel parseMDFs(String folderPath, String versionName) throws UcmdbException ;
	public FnAutoLoadingModel parseFTPs(String folderPath, String versionName) throws UcmdbException;
	public FnAutoLoadingModel parseExchanges(String folderPath, String versionName) throws UcmdbException ;
	public FnAutoLoadingModel parseBSWs(String folderPath, String versionName) throws UcmdbException;
	public FnAutoLoadingModel parseCutOver(String folderPath, String versionName)  throws UcmdbException ;
	public FnAutoLoadingModel parsePreconnect(String folderPath, String versionName)  throws UcmdbException;
	public FnAutoLoadingModel parseGPONHeader(String folderPath, String versionName) throws UcmdbException;
	public FnAutoLoadingModel parseOspConnection(String folderPath, String versionName) throws UcmdbException ;
	public void deleteMplsDetails(String userName, String subscriberNo, String versionName)  throws UcmdbException ;
	public List<TransferredMplsDetails> getMplsDetailsBySubNo(String versionName, String subNo)  throws UcmdbException ;
	public void updateOspConnectionsStatus(String newStatus, String subNo, String versionName,
			Set<String> connectionsIds) throws UcmdbException;
	public List<ConnectivitySubscriberDTO> getConnectivitySubscribesFromPENodes(String versionName)  throws UcmdbException;
	public void createNewMdf(CreateNewMdfDtoRequest request)  throws UcmdbException;
	public void updateMdf(UpdateMdfDtoRequest request)  throws UcmdbException;
	public void updateMdfAdditionalInfos(String versionName, String mdfObjectId, String info)  throws UcmdbException;
	
	public String autoLoadFullOspConnections(AutoLoadFullOspConnectionsDtoRequest request) throws UcmdbException;
	public void createNewOdf(CreateNewOdfDtoRequest request) throws UcmdbException;
	public void createNewOnt(CreateNewOntDtoRequest request) throws UcmdbException;
	public void editBont(EditBontDtoRequest request)  throws UcmdbException;
	public void editOdf(EditOdfDtoRequest request) throws UcmdbException;
	public OdfTypeDTO getOdfType(String name) throws UcmdbException;
	public void editAtb(EditAtbDtoRequest request) throws UcmdbException;
	public void updateCustomerInfo(UpdateCustomerInfoDtoRequest request) throws UcmdbException;
	public void createExchange(CreateExchangeDtoRequest request)  throws UcmdbException;
	public void editExchange(EditExchangeDtoRequest request) throws UcmdbException;
	public void updateExchange(UpdateExchangeDtoRequest request) throws UcmdbException;
	public void deleteExchange(String exchangeCode, String versionName)  throws UcmdbException;
	public LightTelecomNodeBean getLightCabinetByCode(String exchangeCode, String cabinetCode, String versionName)throws UcmdbException;
	public List<LightTelecomNodeBean> getLightCabinetsByCodes(LightCabinetsDtoRequest request)  throws UcmdbException;
	public void updateMdfPort(String port, String bsw, String bswPair, String versionName) throws UcmdbException;
	public void deleteMdf(String mdfId, String versionName)throws UcmdbException;
	public void deleteOdf(String odfId, String versionName) throws UcmdbException;
	public void deleteOpticalSplitter(String opticalSplitterId, String versionName) throws UcmdbException;
	public void createDpoint(CreateDpointDtoRequest request) throws UcmdbException;
	public void updateDpPort(UpdateDpPortDtoRequest request)  throws UcmdbException;
	public void createCabinet(CreateCabinetDtoRequest request)  throws UcmdbException;
	public void createFdh(CreateFdhDtoRequest request)   throws UcmdbException;
	public Odf createFtp(CreateFtpDtoRequest request)   throws UcmdbException;
	public LightNptObject createNewFtp(CreateNewFtpDtoRequest request) throws UcmdbException;
	public void createAp(CreateApDtoRequest request) throws UcmdbException;
	public void addATB(AddATBDtoRequest request) throws UcmdbException;
	public void checkAndUpdateFtpSize(String ftpId, String apId, String versionName) throws UcmdbException;
	public void editAP(EditApDtoRequest request)  throws UcmdbException;
	public void editDP(EditDPDtoRequest request)  throws UcmdbException;
	public void editCabinet(EditCabinetDtoRequest request)  throws UcmdbException;
	public void editFiberCabinet(EditFiberCabinetDtoRequest request)  throws UcmdbException;
	public void editOnt(EditOntDtoRequest request) throws UcmdbException ;
	public void copyOdfCabinetAndMagazineCfg(CopyOdfCabinetAndMagazineCfgDtoRequest request) throws UcmdbException;
	public List<String> getPENodesIds(String versionName) throws UcmdbException ;
	public String getRouterObjectIdbyID(String routerId, ManufacturerValue manufacturer, String versionName) throws UcmdbException;
	
	public void updateOspConnectionStatusBykey(String versionName, String subscriberNo, String status, String id) throws UcmdbException;
	public void saveOrUpdateOspConnection(SaveOrUpdateOspConnectionDtoRequest request) throws UcmdbException ;
	public void createNewExchange(CreateNewExchangeDtoRequest request)throws UcmdbException;
	public void updateFdh(UpdateFdhDtoRequest request) throws UcmdbException ;
	public String getTypeCategoryByNodeName(String device, String versionName) throws UcmdbException;
	public void createSite(CreateSiteDtoRequest request) throws UcmdbException;
	public void editSite(EditSiteDtoRequest request) throws UcmdbException ;
	public void saveH248Instance(String nodeId, String mgIp, String mgPort, String mgId, String versionName)  throws UcmdbException;
	public Map<String, String> getVaprocCmdValueByName(GetVaprocCmdValueByNameDtoRequest2 request) throws UcmdbException;
	public void deleteOspConnections(String ospIdToDelete, Boolean forceDelete, String versionName) throws UcmdbException;
	public String getTid(String nodeId, String nodeName, String subno, String activePortKey, String versionName) throws UcmdbException;
	public String getObjectIdByNodeName(String nodeName, String versionName) throws UcmdbException ;
	public String getBoardType(String versionName, String activeNodeName, String activePortKey) throws UcmdbException ;
	public void autoCreateBSWByMdfPortId(String versionName, String mdfPortId) throws UcmdbException;
	public void updateBswForMdfPort(String new_Bsw, String new_BswPair, String newDpObjectId , String newDPPair,String versionId) throws UcmdbException;
	public NetStatus getNetStatusByName(String statusName) throws UcmdbException;
	LightTelecomNodeBeanContextHolder getCeNeList(String versionName, String customerId) throws UcmdbException;

	public LightTelecomNodeBeanContextHolder getAccessNeList(String versionName, AccessDeviceType accessType) throws Exception;

	public LightTelecomNodeBeanContextHolder getPeNeList(String versionName) throws Exception;

	public Set<Integer> getVlansSetForSelectedPeInterface(String versionName, LightAbstractInterface lightInterface)
			throws Exception;
	public CustomNeDetailsMPLSContext getCeNeDetailsContext(String versionName, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException;
	public CustomNeDetailsMPLSContext getPeNeDetailsContext(String versionName, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException;

	public CustomNeDetailsMPLS getAccessDeviceDetails(String subscriberNo, String versionName) throws UcmdbException;

	 
	public List<TransferredOspConnection> getTransferedOspConnectionsByNode1OrNode2(String versionName, String nodeId)
			throws UcmdbException;

	public List<LightCustomerExtended> getActiveLightCustomersExtended() throws UcmdbException;

	public TransferredMplsDetails saveMplsDetailsTO(String userName, String versionName, TransferredMplsDetails mplsDetailsTO)
			throws UcmdbException;
	public CustomNeDetailsMPLSContext getAccessNeDetailsContext(String versionName, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException;

	public List<LightServiceAccount> getActiveLightServiceAccounts(String versionName, String customerId)
			throws UcmdbException;
	public List<TransferredOspConnection> getPossibleOspConnections(PossibleNodeType nodeType, String node1Name,
			PossibleNodeType node2Type, String node2Name, String versionName, ServiceType serviceType, Integer order)
			throws UcmdbException;




}
