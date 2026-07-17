package com.nettom.ace.ucmdb.api.service;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.api.fnParser.FnAPParser;
import com.nettom.ace.ucmdb.api.fnParser.FnActiveNodeParser;
import com.nettom.ace.ucmdb.api.fnParser.FnBSWParser;
import com.nettom.ace.ucmdb.api.fnParser.FnCabinetParser;
import com.nettom.ace.ucmdb.api.fnParser.FnCutOverParser;
import com.nettom.ace.ucmdb.api.fnParser.FnDPParser;
import com.nettom.ace.ucmdb.api.fnParser.FnExchangeParser;
import com.nettom.ace.ucmdb.api.fnParser.FnFDHParser;
import com.nettom.ace.ucmdb.api.fnParser.FnFTPParser;
import com.nettom.ace.ucmdb.api.fnParser.FnGPONHeaderParser;
import com.nettom.ace.ucmdb.api.fnParser.FnMDFParser;
import com.nettom.ace.ucmdb.api.fnParser.FnODFParser;
import com.nettom.ace.ucmdb.api.fnParser.FnOspConnectionParser;
import com.nettom.ace.ucmdb.api.fnParser.FnPreconnectParser;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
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
import com.nettom.ace.ucmdb.domain.dto.TransferredServiceTrail;
import com.nettom.ace.ucmdb.domain.dto.TransferredServiceTrailHop;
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
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MTATypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.OntTypeCategory;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.AccessDeviceType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QOdf;
import com.nettom.ace.ucmdb.domain.model.network.QOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.ServiceTrail;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.network.mpls.CustomNeDetailsMPLSContext;
import com.nettom.ace.ucmdb.domain.model.network.mpls.TransferredMplsDetails;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.odf.OdfPort;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
@Service
public class FnApisImplService implements FnApis {
	private FnCabinetParser fnCabinetParser;
	private FnDPParser fnDPParser;
	private FnFDHParser fnFDHParser;
	private FnAPParser fnAPParser;
	private FnActiveNodeParser fnActiveNodeParser;
	private FnODFParser fnODFParser;
	private FnMDFParser fnMDFParser;
	private FnFTPParser fnFTPParser;
	private FnExchangeParser fnExchangeParser;
	private FnBSWParser fnBSWParser;
	private FnCutOverParser fnCutOverParser;

	private FnPreconnectParser fnPreconnectParser;
	private FnGPONHeaderParser fnGGPONHeaderParser;
	private FnOspConnectionParser fnOspConnectionParser;
	 public FnApisImplService(FnCabinetParser fnCabinetParser,FnDPParser fnDPParser,FnFDHParser fnFDHParser,FnAPParser fnAPParser,FnActiveNodeParser fnActiveNodeParser,FnODFParser fnODFParser, FnMDFParser fnMDFParser,FnFTPParser fnFTPParser,
			 FnExchangeParser fnExchangeParser, FnBSWParser fnBSWParser, FnCutOverParser fnCutOverParser,
			 FnPreconnectParser fnPreconnectParser, FnOspConnectionParser fnOspConnectionParser,
				FnGPONHeaderParser fnGPONHeaderParser) {
	        this.fnCabinetParser = fnCabinetParser;
	        this.fnDPParser=fnDPParser;
	        this.fnFDHParser=fnFDHParser;
	        this.fnAPParser=fnAPParser;
	        this.fnActiveNodeParser=fnActiveNodeParser;
	        this.fnODFParser=fnODFParser;
	        this.fnMDFParser=fnMDFParser;
	        this.fnFTPParser=fnFTPParser;
	        this.fnExchangeParser=fnExchangeParser;
	        this.fnBSWParser =fnBSWParser;
	        this.fnCutOverParser=fnCutOverParser;

			this.fnPreconnectParser = fnPreconnectParser;
			this.fnOspConnectionParser = fnOspConnectionParser;
			this.fnGGPONHeaderParser = fnGPONHeaderParser;
	    }
	@Override
	public List<String> getBontName(String subscriberNo, String versionName) throws UcmdbException {
		String version =getVersionId(versionName);
	
		if(subscriberNo == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input",subscriberNo));
		return UcmdbServiceProvider.getInstance().getMplsDetailsService().getBontName(subscriberNo,version);
	}
	@Override
	public String getBontObjectId(String bontName, String versionName) throws UcmdbException {
		String version =getVersionId(versionName);
		
		if(bontName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input",bontName));
		return UcmdbServiceProvider.getInstance().getOntService().getOntByName(bontName,version);
	}
	@Override
	public boolean checkExchangeByExchangeCode( String exchangeCode,String versionName)  throws UcmdbException {
		String version =getVersionId(versionName);
		
		
		return UcmdbServiceProvider.getInstance().getExchangeService().checkExchangeByExchangeCode(exchangeCode,version);
	}
	@Override
	public List<String> getVpnNames(String versionName) throws UcmdbException {
		String version =getVersionId(versionName);
		
		
		return UcmdbServiceProvider.getInstance().getVpnService().getVpnNames(version) ;
	}
	@Override
	public LightSiteDTO getSiteByName(String name, String versionName) throws UcmdbException {
		String version =getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getSiteService().getSiteByName(name,version);
		
	}
	@Override
	public String getNodeTypeName(String nodeId, String versionName) throws UcmdbException{
		String version =getVersionId(versionName);
			
		InvNetworkElement node= UcmdbServiceProvider.getInstance().getInvNetworkElementService().findByVersionIdAndId(version, nodeId);
		if(node==null)
			return null;
		return node.getTypeName();
		
	}
	@Override
	public String getNodeType(String nodeId, String versionName) throws UcmdbException{
		String version =getVersionId(versionName);
		InvNetworkElement node=  UcmdbServiceProvider.getInstance().getInvNetworkElementService().findByVersionIdAndId(version, nodeId);
		if(node==null)
			return null;
		return node.getTypeName();
	}
	@Override
	public String getBswPair(String mdfPortId, String versionName) throws UcmdbException{
		String version =getVersionId(versionName);
			return  UcmdbServiceProvider.getInstance().getMdfPortService().getBswPair(mdfPortId,version);
	}
	
	@Override
	public String getApsByFDH(String fdhCode, String exchangeCode, String versionName) throws UcmdbException{
		String version =getVersionId(versionName);
		
		if(  UcmdbServiceProvider.getInstance().getOpticalSplitterService().countAnyMatching(QOpticalSplitter.opticalSplitter.versionId.eq(version).
				 and(QOpticalSplitter.opticalSplitter.exchangeCode.equalsIgnoreCase(exchangeCode))
				 .and(QOpticalSplitter.opticalSplitter.code.equalsIgnoreCase(fdhCode)))>1)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("error.osp.multiple_op_found", fdhCode, exchangeCode));
		
			OpticalSplitter splitter =  UcmdbServiceProvider.getInstance().getOpticalSplitterService().findAnyMatching(QOpticalSplitter.opticalSplitter.versionId.eq(version).
					 and(QOpticalSplitter.opticalSplitter.exchangeCode.equalsIgnoreCase(exchangeCode))
					 .and(QOpticalSplitter.opticalSplitter.code.equalsIgnoreCase(fdhCode))).stream().findFirst().orElse(null);
			if(splitter == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", exchangeCode));
			Odf odf = UcmdbServiceProvider.getInstance().getOdfService()
					.findAnyMatching(QOdf.odf.versionId.eq(version)
							.and(QOdf.odf.parentId.eq(splitter.getId()))
							.and(QOdf.odf.code.equalsIgnoreCase(FiberDistributionCategoryType.AP.toString()))).stream().findFirst().orElse(null);
			
			String ap = null;
			if(odf != null)
				ap = odf.getObjectId();
			return ap;

	}
	
	
	@Override
	public LightTelNodeDTO getCabinetUnderDaughterExchange(String motherExchangeCode, String cabinetCode,
			String versionName)throws UcmdbException{
		String version =getVersionId(versionName);
		List<Exchange> daughterExchanges =UcmdbServiceProvider.getInstance().getExchangeService().findByMotherExchangeCode(motherExchangeCode,version);
		if(daughterExchanges != null)
		{
			
			daughterExchanges = daughterExchanges.stream()
			        .filter(e -> "MSAN".equals(e.getMsan()) || "IMSAN".equals(e.getMsan()) || (e.getType() != null && e.getType().toUpperCase().contains("MA56") && "GE".equals(e.getSystem())))
			        .collect(Collectors.toList());
			
			List<String> exchangeCodes = daughterExchanges.stream().map(Exchange::getCode).collect(Collectors.toList());
			
			List<Mdf> fnCabinets = UcmdbServiceProvider.getInstance().getMdfService().getCabinetsByCodes(exchangeCodes, version);
			
			if(fnCabinets != null)
				for (Mdf cabinet : fnCabinets)
				{
					if(cabinet.getCode().contains(cabinetCode) && !cabinet.getCode().toUpperCase().startsWith("L") && !cabinet.getCode().startsWith("999"))
					{
						LightTelNodeDTO foundedCabinet = new LightTelNodeDTO(cabinet.getId(), cabinet.getName(), PossibleNodeType.Cabinet,cabinet.getCode(),
								cabinet.getExchangeCode());
						
						
						return foundedCabinet;
					}
				}
			
		}
		
		return null;
	}
	@Override
	public Map<String, String> getCmdParameterValueByCmdName(String nodeId, String commandName, String versionName) throws UcmdbException{
		String version =getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getQosConfigurationItemService().getCmdParameterValueByCmdName(nodeId,commandName,version);
	}
	@Override
	public Map<String, String> getElementAdditionalInfo(String elementId, String versionName) throws UcmdbException{
		String version =getVersionId(versionName);
		   Collection<ElementAdditionalInfo> infos = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getElementAdditionalInfo(version,elementId);
		  if(infos==null || infos.isEmpty())
			  return new HashMap<String,String>();
		  return  infos.stream().collect(Collectors.toMap(ElementAdditionalInfo::getAttribute, ElementAdditionalInfo::getValue));
				
		
	}
	@Override
	public LightOdfPort getLightOdfPortByKey(String versionName, String nodeId, String odfPortKey) throws UcmdbException{
		String version =getVersionId(versionName);
			OdfPort temp = UcmdbServiceProvider.getInstance().getOdfPortService().getOdfPortByKey(version, nodeId, odfPortKey);
				
				if(temp != null)
					return new LightOdfPort(temp.getId(), temp.getPortName(), temp.getRowIndex(), temp.getColumnIndex(), temp.getAtbName(), temp.getAtbLongitude(), temp.getAtbLatitude(),
					        temp.getAtbSize(), temp.getMagazine());
			
		return null;
	}
	@Override
	public MdfPort getMdfPortByKey(String versionName, String nodeId, String mdfPortKey) throws UcmdbException{
		String version =getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getMdfPortService().getMdfPortByKey(nodeId,mdfPortKey,version);
		}
	@Override
	public OdfPort getOdfPortByKey(String versionName, String nodeId, String odfPortKey) throws UcmdbException{
		String version =getVersionId(versionName);
		
		return UcmdbServiceProvider.getInstance().getOdfPortService().getOdfPortByKey(version, nodeId, odfPortKey);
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
	            .collect(Collectors.toList());  // <-- removed extra parenthesis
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
	@Override
	public LightSiteDTO getSiteByObjectId(String siteObjectId, String versionName) throws UcmdbException {
		String version =getVersionId(versionName);
	Site site =  UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(siteObjectId, version);
		String zoneName =null;
		NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService().findByElementId(site.getZoneId());
		if(zone!=null)
			zoneName=zone.getName();
			
		return new LightSiteDTO(site.getName(),site.getObjectId(),zoneName, site.getExchangeCode(), site.getLatitude(),
				site.getLongitude());}
	@Override
	public String getVersionId(String versionName) throws UcmdbException{
		Version version = UcmdbServiceProvider.getInstance().getVersionService().getVersionByName(versionName);
		if(version == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", versionName));
		return version.getId();
	}
	@Override
	public List<String> getVersionNames() {
		return UcmdbServiceProvider.getInstance().getVersionService().findAll().stream().map(Version::getName).collect(Collectors.toList());
	}
	@Override
	public LightFnObject getLightFnObjectById(OspParentType type, String id, String versionName) throws UcmdbException{
		String versionId =getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getVersionService().getLightFnObjectById(type, id, versionId);
	}
	@Override
	public LightFnObject getLightFnObjectByName(OspParentType type, String name, String versionName) throws UcmdbException{
		String version =getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getVersionService().getLightFnObjectByName(type, name, version);
	}
	@Override
	public void updatePairsStatus(String userName, String versionName, String subscriberNo, String woNo,
			String newStatus) throws UcmdbException {

		String version =getVersionId(versionName);
			try
			{
				String subscriberId = UcmdbServiceProvider.getInstance().getSubscriberService()._getSubscriberId(subscriberNo);
				List<ServiceTrail> serviceTrails = UcmdbServiceProvider.getInstance().getServiceTrailService().getServiceTrails( subscriberId, woNo,version);
				UcmdbServiceProvider.getInstance().getOspConnectionService()._updateOspConnections(newStatus, version, serviceTrails);
				
			}
			catch(Exception e)
			{
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.error.updating", "Pair Status") + e.getMessage(), e);
			}
		
		
	}
	@Override
	public MdfTypeDto getMdfType(String name) throws UcmdbException {
		try
		{
			MdfTypeDto mdfType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().findMdfTypeDTOByName(name);
			
			return mdfType;
		}
		catch(Exception e)
		{
			throw e;
		}
	}
	@Override
	public FnAutoLoadingModel parseCabinets(String folderPath, String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName);
		 	return fnCabinetParser.parseFiles(folderPath, versionId);
		
		
	}
	@Override
	public FnAutoLoadingModel parseDPs(String folderPath, String versionName) throws UcmdbException{
		String versionId =getVersionId(versionName);	
		return fnDPParser.parseFiles(folderPath, versionId);
	}
	@Override
	public FnAutoLoadingModel parseFDHs(String folderPath, Set<String> cabinetTypes, String versionName)  throws UcmdbException{
		String versionId =getVersionId(versionName);	
		return fnFDHParser.parseFiles(folderPath, cabinetTypes, versionId);
	}
	@Override
	public FnAutoLoadingModel parseAPs(String folderPath, String versionName)  throws UcmdbException{
		String versionId =getVersionId(versionName);	
		return fnAPParser.parseFiles(folderPath, versionId);
	}
	@Override
	public FnAutoLoadingModel parseActiveNodes(String folderPath, String versionName)  throws UcmdbException{
		String versionId =getVersionId(versionName);	
		return fnActiveNodeParser.parseFiles(folderPath, versionId);
	}
	@Override
	public FnAutoLoadingModel parseODFs(String folderPath, String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName);	
		return fnODFParser.parseFiles(folderPath, versionId);
	}
	@Override
	public FnAutoLoadingModel parseMDFs(String folderPath, String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName);	
		return fnMDFParser.parseFiles(folderPath, versionId);
	}
	@Override
	public FnAutoLoadingModel parseFTPs(String folderPath, String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName);
		return  fnFTPParser.parseFiles(folderPath, versionId);
	}
	@Override
	public FnAutoLoadingModel parseExchanges(String folderPath, String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName);
		return  fnExchangeParser.parseFiles(folderPath, versionId);
	}
	@Override
	public FnAutoLoadingModel parseBSWs(String folderPath, String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName);
		return   fnBSWParser.parseFiles(folderPath, versionId);
	}
	@Override
	public FnAutoLoadingModel parseCutOver(String folderPath, String versionName)  throws UcmdbException {
		String versionId =getVersionId(versionName);
		return  fnCutOverParser.parseFiles(folderPath, versionId);
	}
	@Override
	public FnAutoLoadingModel parsePreconnect(String folderPath, String versionName)  throws UcmdbException {
		String versionId =getVersionId(versionName);
		return  fnPreconnectParser.parseFiles(folderPath, versionId);
	}
	@Override
	public FnAutoLoadingModel parseGPONHeader(String folderPath, String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName);
		return  fnGGPONHeaderParser.parseFiles(folderPath, versionId);
	}
	@Override
	public FnAutoLoadingModel parseOspConnection(String folderPath, String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName);
		return  fnOspConnectionParser.parseFiles(folderPath, versionId);
	}
	@Override
	public void deleteMplsDetails(String userName, String subscriberNo, String versionName)  throws UcmdbException {
		String versionId =getVersionId(versionName);
		 UcmdbServiceProvider.getInstance().getMplsDetailsService().deleteMplsDetailsBySubSo(subscriberNo,versionId);
		
	}
	@Override
	public List<TransferredMplsDetails> getMplsDetailsBySubNo(String versionName, String subNo) throws UcmdbException {
		String versionId =getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getMplsDetailsService().getMplsDetailsBySubNo( subNo,versionId);

	}
	@Override
	public void updateOspConnectionsStatus(String newStatus, String subNo, String versionName,
			Set<String> connectionsIds) throws UcmdbException {
		String versionId =getVersionId(versionName);
		
		UcmdbServiceProvider.getInstance().getOspConnectionService().updateOspConnectionsStatus(newStatus,subNo,versionId,connectionsIds);
	}
	@Override
	public List<ConnectivitySubscriberDTO> getConnectivitySubscribesFromPENodes(String versionName)  throws UcmdbException {
		String versionId =getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getSubscriberService().getConnectivitySubscribesFromPENodes(versionId);
	}
	@Override
	public void createNewMdf(CreateNewMdfDtoRequest request)  throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		
		InvCopperDistributionFrame invCopperDistributionFrame = new InvCopperDistributionFrame();
		invCopperDistributionFrame.setObjectId(request.getId());
		invCopperDistributionFrame.setName(request.getName());
		InvSite invSite=UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(request.getSiteObjectId(), versionId);
		if(invSite==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.site.does.not.exist",request.getSiteObjectId()));
		
		invCopperDistributionFrame.setSiteId(invSite.getId());
		invCopperDistributionFrame.setSiteObjectId(request.getSiteObjectId());
		invCopperDistributionFrame.setInvSite(invSite);
		invCopperDistributionFrame.setSiteName(invSite.getName());
		invCopperDistributionFrame.setParentNodeId(request.getParentId());
		invCopperDistributionFrame.setParentType(request.getParentType());
		invCopperDistributionFrame.setVersionId(versionId);
		if(request.getMdfType()==null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.copperDistributionFrameType.undefined",
					""));
		invCopperDistributionFrame.setTypeId(request.getMdfType().getId());
		invCopperDistributionFrame.setInsertBy(request.getUserName());
		invCopperDistributionFrame.setExchWarea(request.getWorkArea());
		invCopperDistributionFrame.	setWorkDate(request.getWork());
		invCopperDistributionFrame.setWorkBy(request.getWorkBy());
		invCopperDistributionFrame.setCode(	request.getCode());
				invCopperDistributionFrame.setExchange(request.getExchange());
				NetStatus statuss = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(request.getStatus());
				invCopperDistributionFrame.setNetStatusName(statuss.getName());
				invCopperDistributionFrame.setNetStatus(statuss.getId());
				invCopperDistributionFrame.setCode2(	request.getCode2());
		Mdf mdf=UcmdbServiceProvider.getInstance().getMdfService().saveMdf(invCopperDistributionFrame,versionId, false);
		if(mdf==null) {
			throw new UcmdbException("Failed to create the new MDF");
		}
	}
	@Override
	public void updateMdf(UpdateMdfDtoRequest request)  throws UcmdbException {
String versionId =getVersionId(request.getVersionName());
		
		InvCopperDistributionFrame invCopperDistributionFrame = new InvCopperDistributionFrame();
		invCopperDistributionFrame.setId(request.getId());
		invCopperDistributionFrame.setName(request.getData()[1]);
		invCopperDistributionFrame.setObjectId(request.getData()[0]);
		invCopperDistributionFrame.setSiteObjectId(request.getData()[2]);
		
		invCopperDistributionFrame.setParentNodeId(request.getData()[8]);
		invCopperDistributionFrame.setParentType(OspParentType.valueOfString(request.getData()[9]));
		invCopperDistributionFrame.setVersionId(versionId);
		invCopperDistributionFrame.setChangedby(request.getData()[4]);
		invCopperDistributionFrame.setTypeId(UcmdbServiceProvider.getInstance()
				.getCopperDistributionFrameTypeService()
				.findByName(request.getData()[3]).getId());
		//invCopperDistributionFrame.setU	request.getUserName());
		invCopperDistributionFrame.setExchWarea(request.getData()[5]);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX");
		OffsetDateTime odt = OffsetDateTime.parse(request.getData()[6], formatter);
		LocalDateTime ldt = odt.toLocalDateTime();
		invCopperDistributionFrame.setWorkDate(ldt);

		invCopperDistributionFrame.setWorkBy(request.getData()[7]);
		invCopperDistributionFrame.setCode(	request.getData()[10]);
				invCopperDistributionFrame.setExchange(request.getData()[12]);
				NetStatus status =UcmdbServiceProvider.getInstance().getNetStatusService()
				.findNetStatusByName(request.getStatus());
				invCopperDistributionFrame.setNetStatusName(
						status.getName());
				invCopperDistributionFrame.setNetStatus(status.getId());
				invCopperDistributionFrame.setCode2(request.getData()[11]);
	
		Mdf mdf=UcmdbServiceProvider.getInstance().getMdfService().saveMdf(invCopperDistributionFrame,versionId, false);
		if(mdf==null) {
			throw new UcmdbException("Failed to update the  MDF");
		}
	}
	@Override
	public void updateMdfAdditionalInfos(String versionName, String mdfObjectId, String info)  throws UcmdbException {
		String versionId =getVersionId(versionName);
		
		UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().updateMdfAdditionalInfos(versionId, mdfObjectId, info);

		
		
	}
	@Override
	public String autoLoadFullOspConnections(AutoLoadFullOspConnectionsDtoRequest request) throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		
		return UcmdbServiceProvider.getInstance().getOspConnectionService().autoLoadFullOspConnections(request,versionId);
	}
	@Override
	public void createNewOdf(CreateNewOdfDtoRequest request) throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		NetStatus status = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(request.getStatus());
		Odf odf =UcmdbServiceProvider.getInstance().getOdfService()
				.createOdf(request.getId(),request.getName(), request.getSiteObjectId(), request.getOdfTypeId(), 
						request.getParentId(),  request.getParentType(), false, request.getUserName(), request.getWorkArea(), request.getWork(),
						request.getWorkBy(),  request.getCode(), request.getCode2(), request.getExchange(), status,versionId);
				
		
		if(odf == null)
			throw new UcmdbException("Failed to create the new ODF");
	}
	@Override
	public void createNewOnt(CreateNewOntDtoRequest request) throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		
		UcmdbServiceProvider.getInstance().getOntService().
 createNewOnt(request.getObjectId(),request.getName(),request.getSiteObjectId(),request.getType(),versionId,request.getUserName(),request.getExchange());
	
	}

	@Override
	public void editBont(EditBontDtoRequest request)  throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getOntService().
		editBont(request.getBontId(),request.getBontName(), 
				request.getSiteName(), request.getExc(),request.getType(), request.getBontId(), versionId);
		
	}
	@Override
	public void editOdf(EditOdfDtoRequest request) throws UcmdbException{
		InvFiberDistributionFrame iFDF = new InvFiberDistributionFrame();
		String versionId =getVersionId(request.getVersionName());
		iFDF.setId(request.getId());
		if(request.getData().length > 11)
		iFDF.setCode(request.getData()[11]);
		if(request.getData().length > 13)
			iFDF.setExchangeCode(request.getData()[13]);
		iFDF.setName(request.getData()[1]);
		iFDF.setObjectId(request.getData()[0]);
		iFDF.setTypeId(request.getData()[3]);
		iFDF.setNetStatusName(request.getStatus());
		iFDF.setSiteObjectId(request.getData()[2]);
		iFDF.setParentId(request.getData()[9]);
		iFDF.setParentType(OspParentType.valueOfString(request.getData()[10]));
		iFDF.setChangedby(request.getData()[4]);
		iFDF.setWorkArea(request.getData()[5]);
		iFDF.setCode2(request.getData()[12]);
		iFDF.setNewOdf(request.getData()[14]);
	//	iFDF.setWorkDate(LocalDateTime.parse(request.getData()[6]));
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX");
		OffsetDateTime odt = OffsetDateTime.parse(request.getData()[6], formatter);
		LocalDateTime ldt = odt.toLocalDateTime();
		iFDF.setWorkDate(ldt);
		iFDF.setWorkBy(request.getData()[7]);
		String address2=null;
		if(request.getData().length>15)
			address2=request.getData()[15];
		UcmdbServiceProvider.getInstance().getOdfService().editOdf(iFDF,versionId,request.getData()[14],address2,false);
	}
	@Override
	public OdfTypeDTO getOdfType(String name) throws UcmdbException{
		return UcmdbServiceProvider.getInstance().getOdfTypeService().findOdfTypeDTOByName(name);
	}
	@Override
	public void editAtb(EditAtbDtoRequest request) throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
			OdfPort odfport = UcmdbServiceProvider.getInstance().getOdfPortService().loadById(request.getOdfportId());
			if(odfport != null)
			{
				odfport.setAtbName(request.getAtbName());
				odfport.setAtbSize(request.getAtbSize());
				odfport.setAtbLongitude(request.getAtbLongitude());
				odfport.setAtbLatitude( request.getAtbLatitude());
				UcmdbServiceProvider.getInstance().getOdfPortService().updateOdfMagazinePorts(Arrays.asList(odfport), versionId);
		
		
	}
	
	
}
	@Override
	public void updateCustomerInfo(UpdateCustomerInfoDtoRequest request) throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().updateCustomerInfo(request.getUserName(),
		request.getSubscriberNo(), request.getFullName(), request.getAddress(), request.getContractNumber(),
		request.getFirstContactNumber(), request.getSecondContactNumber(), request.getCustomerId(),
		request.getCustomerGroup(), request.getCustomerCategory(), request.getAccountNo(),
		request.getPostalCode(), request.getPostalArea(), request.getServiceInfo(), request.getBillFname(),
		request.getBillLname(), request.getCustAddress1(), request.getCustAddress3(), request.getRemark(),
		request.getTitleCj(), request.getBillMinit(), request.getBillTitle(), request.getArTiltleCj(),
		request.getArBillFnameCj(), request.getArBillMinitCj(), request.getArBillTitleCj(),
		request.getArBillLnameCj(), request.getWoNo(), request.getCustomerContactNo1(),
		request.getCustomerContactNo2(), request.getCustomerEmail(),versionId);
		
	}
	@Override
	public void createExchange(CreateExchangeDtoRequest request)  throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
	
		UcmdbServiceProvider.getInstance().getExchangeService().FNExchange(request.getExchangeCode(), request.getExchangeName(),
		request.getArea(), request.getSiteObjectId(), request.getRegion(), request.getStatus(),
		request.getG3EFid(), request.getFeatureType(), request.getJobState(), request.getActiveNode(),
		request.getUserName(), request.getSdoY(), request.getSdoX(),
		request.getGovernorate(), request.getWilayat(), request.getTown(),versionId);
	}
	@Override
	public void editExchange(EditExchangeDtoRequest request) throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getExchangeService().editExchange(request.getExchangeCode(), request.getExchangeName(), request.getArea(),
		request.getSiteObjectId(), request.getRegion(), request.getG3eFid(), request.getFeatureType(),
		request.getJobState(), request.getActiveNode(), request.getUserName(),
		request.getSdoY(), request.getSdoX(), request.getGovernorate(), request.getWilayat(),
		request.getTown(),versionId);
		
	}
	@Override
	public void updateExchange(UpdateExchangeDtoRequest request) throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getExchangeService().updateExchange(request.getCode(), request.getName(), request.getArea(),
		request.getSiteObjectId(), request.getCode2(), request.getMotherExchange(),
		request.getInstallationDate(), request.getFeatureType(), request.getJobState(), request.getRegion(),
		request.getNetworkOrder(), request.getSingleOrder(), request.getG3efid(), request.getStatus(),
		request.getType(), request.getLocation(), request.getNote1(), request.getNote2(),
		request.getNote3(), request.getNote4(), request.getNote5(), request.getSystem(),
		request.getCapacity(), request.getMsan(), request.getDivision(), request.getWorkArea(),
		request.getGfname(), request.getGdis(), request.getZone(), request.getCompany(),
		 request.getUserName(),versionId);
		
	}
	@Override
	public void deleteExchange(String exchangeCode, String versionName)  throws UcmdbException{
		String versionId =getVersionId(versionName);
		UcmdbServiceProvider.getInstance().getExchangeService().deleteExchange(exchangeCode, versionId);
	}
	@Override
	public LightTelecomNodeBean getLightCabinetByCode(String exchangeCode, String cabinetCode, String versionName)throws UcmdbException {
		String versionId =getVersionId(versionName);
		
		Mdf cabinet = UcmdbServiceProvider.getInstance().getMdfService().getCabinetByCode(cabinetCode, exchangeCode, versionId);
				
				if(cabinet!=null) {
					LightTelecomNodeBean foundedCabinet = new LightTelecomNodeBean(cabinet.getId(), cabinet.getName(), PossibleNodeType.Cabinet);
					foundedCabinet.setCode(cabinet.getCode());
					foundedCabinet.setExchange(cabinet.getExchangeCode());

					return foundedCabinet;
				}
			
		return null;
	}
	@Override
	public List<LightTelecomNodeBean> getLightCabinetsByCodes(LightCabinetsDtoRequest request)  throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
	
		List<Mdf> fnCabinets = UcmdbServiceProvider.getInstance().getMdfService().getCabinetsByCodes(request.getExchangeCodes(), versionId);
		
		if(fnCabinets != null)
		{
			//if cabinet Codes are null we are fetching all cabinets under mentioned Exchanges
			List<LightTelecomNodeBean> lightCabinets = fnCabinets.stream()
					.filter(cab ->  request.getCabinetCodes()!=null && ! request.getCabinetCodes().isEmpty()?
							request.getCabinetCodes().contains(cab.getCode()): true).map(cab -> {
				LightTelecomNodeBean foundedCabinet = new LightTelecomNodeBean(cab.getId(), cab.getName(), PossibleNodeType.Cabinet);
				foundedCabinet.setCode(cab.getCode());
				foundedCabinet.setExchange(cab.getExchangeCode());
				
				return foundedCabinet;
			}).collect(Collectors.toList());
			
			return lightCabinets;
		}
		
		return Collections.emptyList();
	}
	@Override
	public void updateMdfPort(String port, String bsw, String bswPair, String versionName) throws UcmdbException{
		String versionId =getVersionId(versionName);
		MdfPort port_ =UcmdbServiceProvider.getInstance().getMdfPortService().loadById(port);
		port_.setBsw(bsw);
		port_.setBswPair(bswPair);
			UcmdbServiceProvider.getInstance().getMdfPortService().updateMdfMagazinePorts(Arrays.asList(port_), versionId);
			
		}
	@Override
	public void deleteMdf(String mdfId, String versionName)throws UcmdbException{
		String versionId =getVersionId(versionName);
		InvCopperDistributionFrame invCopperDistributionFrame = new InvCopperDistributionFrame();
		invCopperDistributionFrame.setVersionId(versionId);
		invCopperDistributionFrame.setId(mdfId);
		UcmdbServiceProvider.getInstance().getMdfService().deleteMdf(invCopperDistributionFrame);
	}
	@Override
	public void deleteOdf(String odfId, String versionName) throws UcmdbException{
		String versionId =getVersionId(versionName);
		
		InvFiberDistributionFrame node= new InvFiberDistributionFrame();
		node.setVersionId(versionId);
		node.setId(odfId);
		UcmdbServiceProvider.getInstance().getOdfService().deleteOdf(node);
	}
	@Override
	public void deleteOpticalSplitter(String opticalSplitterId, String versionName) throws UcmdbException{
		String versionId =getVersionId(versionName);
		InvOpticalSplitter op = new InvOpticalSplitter();
		op.setId(opticalSplitterId);
		op.setVersionId(versionId);
		UcmdbServiceProvider.getInstance().getOpticalSplitterService().deleteOpticalSplitter(op, versionId);
		
	}
	@Override
	public void createDpoint(CreateDpointDtoRequest request) throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		
		UcmdbServiceProvider.getInstance().getMdfService().createDpoint(request
		.getObjectId(), request.getName(), request.getSiteObjectId(),
		request.getIdfCode(), request.getParentType(), request.getType(), request.getCode(),
		request.getExchange(), request.getStatus(), request.getCode2(),
		request.getUserName(), request.getG3EFid(), request.getFeatureType(), request.getSdoY(),
		request.getSdoX(), request.getFeatureNbrSize(), request.getGovernorate(), request.getWilayat(),
		request.getTown(), request.getJobState(),versionId);	
	}
	@Override
	public void updateDpPort(UpdateDpPortDtoRequest request)  throws UcmdbException{
String versionId =getVersionId(request.getVersionName());
		
		UcmdbServiceProvider.getInstance().getMdfPortService().updateDpPort(request.getDpCode(), request.getCabinetCode(), request.getExchangeCode(),
		request.getPortKey(), request.getBsw(), versionId);
		
	}
	@Override
	public void createCabinet(CreateCabinetDtoRequest request)  throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getMdfService().createCabinet(request.getObjectId(), request.getSiteId(), request.getFeatureNbr(),
				request.getExchange(), request.getCabinetType(), request.getStatus(), request.getPassiveNode(),
				request.getUser(), request.getG3EFid(), request.getFeatureType(),
				request.getSdoY(), request.getSdoX(), request.getFeatureNbrSize(), request.getGovernorate(),
				request.getWilayat(), request.getTown(), request.getJobState(),versionId);
		 
	}
	@Override
	public void createFdh(CreateFdhDtoRequest request)   throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getOpticalSplitterService().createFdh(request.getObjectId(), request.getSiteId(), request.getExchangeCode(),
		request.getFeatureNbr(), request.getType(), request.getStatus(), request.getCode2(),
	 request.getUser(), request.getWorkOrderId(), request.getCabinetType(),
		request.getSize(), request.getG3EFid(), request.getFeatureType(), request.getSdoY(),
		request.getSdoX(), request.getGovernorate(), request.getWilayat(), request.getTown(),
		request.getJobState(), request.getAddress(), request.getAddress2(),versionId);
		
	}
	@Override
	public Odf createFtp(CreateFtpDtoRequest request)   throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
	return	UcmdbServiceProvider.getInstance().getOdfService().createFtp(request.getObjectId(), request.getExchangeCode(),
		request.getFtpCode(), request.getFdhCode(), request.getSiteId(), request.getType(),
		request.getParentType(), request.getParentId(), request.getUserName(),
		request.getStatus(), request.getG3eFid(), request.getWoId(), request.getFeatureType(),
		request.getFeatureNbrSize(), request.getSdoX(), request.getSdoY(), request.getGovernorate(),
		request.getWilayat(), request.getTown(), request.getJobState(),versionId);
	}
	@Override
	public LightNptObject createNewFtp(CreateNewFtpDtoRequest request) throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
	return	UcmdbServiceProvider.getInstance().getOdfService().createNewFtp(
			request.getObjectId(), request.getExchangeCode(),
		request.getFtpCode(), request.getFdhCode(), request.getSiteId(), request.getType(),
		request.getParentType(), request.getParentd(),  request.getUserName(),
		request.getStatus(), request.getG3eFid(), request.getWoId(), request.getFeatureType(),
		request.getFeatureNbrSize(), request.getSdoX(), request.getSdoY(), request.getGovernorate(),
		request.getWilayat(), request.getTown(), request.getJobState(),versionId);
	}
	@Override
	public void createAp(CreateApDtoRequest request) throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getOdfService().createAp(request
		.getObjectId(), request.getSiteId(), request.getType(),
		request.getFdhCode(), request.getParentType(),  request.getUser(),
		request.getCode(), request.getAccessPoint(), request.getExchangeCode(), request.getStatus(),
		request.getPhysicalType(), request.getG3eFid(), request.getFeatureType(),
		request.getFeatureNbrSize(), request.getSdoY(), request.getSdoX(), request.getGovernorate(),
		request.getWilayat(), request.getTown(), request.getJobState(),versionId);
		
	}
	@Override
	public void addATB(AddATBDtoRequest request) throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getOdfPortService().addATB(request.getFtpObjectId(), request.getExchangeCode(), request.getApCode(),
		request.getPortKey(), request.getAtbName(), request.getAtbSize(), request.getAtbLongitude(),
		request.getAtbLatitude(),versionId);
	}
	@Override
	public void checkAndUpdateFtpSize(String ftpId, String apId, String versionName) throws UcmdbException{
		String versionId =getVersionId(versionName);
		UcmdbServiceProvider.getInstance().getOdfCabinetService().checkAndUpdateFtpSize( ftpId,apId,versionId);
		
	}
	@Override
	public void editAP(EditApDtoRequest request)  throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getOdfService().editAp(request.getId(), request.getFdhId(), request.getExchangeCode(),
		request.getCode(), request.getAccessPoint(), request.getType(), request.getG3eFid(),
		request.getFeatureType(), request.getGlat(), request.getGlong(), request.getSize(),
		request.getGovernorate(), request.getWilayat(), request.getTown(), request.getJobState(),
		request.getStatus(), request.getUserName(),versionId);
		
	}
	
	@Override
	public void editDP(EditDPDtoRequest request)  throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getMdfService().editDP(request.getObjectId(), request.getAccessPoint(), request.getType(),
		request.getG3eFid(), request.getFeatureType(), request.getGlat(), request.getGlong(),
		request.getSize(), request.getGovernorate(), request.getWilayat(), request.getTown(),
		request.getJobState(), request.getStatus(),request.getUserName(),versionId);

		
	}
	
	@Override
	public void editCabinet(EditCabinetDtoRequest request)  throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getMdfService().editCabinet(request.getObjectId(), request.getPassiveNode(), request.getG3eFid(),
		request.getCabinetType(), request.getFeatureType(), request.getGlat(), request.getGlong(),
		request.getSize(), request.getGovernorate(), request.getWilayat(), request.getTown(),
		request.getJobState(), request.getStatus(), request.getUserName(),versionId);
		
	}
	@Override
	public void editFiberCabinet(EditFiberCabinetDtoRequest request)  throws UcmdbException{
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getOpticalSplitterService().editFiberCabinet(	request.getObjectId(), request.getPassiveNode(), request.getG3eFid(),
		request.getFeatureType(), request.getWorkOrderId(), request.getCabinetType(), request.getGlat(),
		request.getGlong(), request.getSize(), request.getGovernorate(), request.getWilayat(),
		request.getTown(), request.getJobState(),request.getUserName(),versionId);
		
	}
	@Override
	public void editOnt(EditOntDtoRequest request) throws UcmdbException {
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getOntService().editONT(request.getObjectId(), request.getFdhCode(), request.getApCode(),
		request.getG3eFid(), request.getFeatureType(), request.getGlat(), request.getGlong(),
		request.getSize(), request.getGovernorate(), request.getWilayat(), request.getTown(),
		request.getJobState(),  request.getUserName(),versionId);
	}
	@Override
	public void copyOdfCabinetAndMagazineCfg(CopyOdfCabinetAndMagazineCfgDtoRequest request) throws UcmdbException {
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getOdfCabinetService().copyOdfCabinetAndMagazineCfg(
		request.getSrcOdfId(), request.getDestOdfs(),
		versionId);
	}
	@Override
	public List<String> getPENodesIds(String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getPENodesIds(versionId);
	}
	@Override
	public String getRouterObjectIdbyID(String routerId, ManufacturerValue manufacturer, String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getRouterService().getRouterObjectIdbyID(routerId,manufacturer,versionId);
	}
	@Override
	public void updateOspConnectionStatusBykey(String versionName, String subscriberNo, String status, String id) throws UcmdbException {
		String versionId =getVersionId(versionName);
		UcmdbServiceProvider.getInstance().getOspConnectionService().updateOspConnectionStatusBykey(subscriberNo,status,id,versionId);
	}
	@Override
	public void saveOrUpdateOspConnection(SaveOrUpdateOspConnectionDtoRequest request) throws UcmdbException {
		String versionId =getVersionId(request.getVersionName());
	UcmdbServiceProvider.getInstance().getOspConnectionService().saveOrUpdateOspConnection(request.getPort1(), request.getPort2(),
		request.getNetStatus(), request.getElement1Type(), request.getElement1End(),
		request.getElement2Type(), request.getElement2End(), request.getInfo(), request.getNode1Id(),
		request.getNode2Id(), request.getVersionName(), request.getExistingOspConnection(),versionId);
		
	}
	@Override
	public void createNewExchange(CreateNewExchangeDtoRequest request)throws UcmdbException {
		String versionId =getVersionId(request.getVersionName());
		UcmdbServiceProvider.getInstance().getExchangeService().createNewExchange(
		request.getId(), request.getName(), request.getCode(),
		request.getArea(), request.getSite(), request.getActiveNode(), request.getExchange(),
		request.getInstallationDate(), request.getFeatureType(), request.getJobState(), request.getRegion(),
		request.getNetworkOrder(), request.getSingleOrder(), request.getG3efid(), request.getStatus(),
		request.getType(), request.getLocation(), request.getNote1(), request.getNote2(),
		request.getNote3(), request.getNote4(), request.getNote5(), request.getSystem(),
		request.getCapacity(), request.getMsan(), request.getDivision(), request.getWorkArea(),
		request.getGfname(), request.getGdis(), request.getZone(), request.getCompany(),
		request.getUserName(),versionId);
	}
	@Override
	public void updateFdh(UpdateFdhDtoRequest request) throws UcmdbException {
		String versionId =getVersionId(request.getVersionName()); 
		UcmdbServiceProvider.getInstance().getOpticalSplitterService().updateFdh(request
		.getName(), request.getSiteId(), request.getExchangeCode(),
		request.getFeatureNbr(), request.getType(), request.getCode2(), request.getCabinetType(),
		request.getAddress(), request.getAddress2(), request.getUser(),versionId);
		
	}
	@Override
	public String getTypeCategoryByNodeName(String device, String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName); 
		return UcmdbServiceProvider.getInstance().getInvNetworkElementService().getTypeCategoryByNodeName(device, versionId);
	}
	@Override
	public void createSite(CreateSiteDtoRequest request) throws UcmdbException {
		String versionId =getVersionId(request.getVersionName()); 
		UcmdbServiceProvider.getInstance().getSiteService().createSite(
		request.getSiteName(), request.getSiteId(), request.getLat(),
		request.getLongitude(), request.getAddress(), request.getCityId(),
		request.getUserName(),versionId);
	}
	@Override
	public void editSite(EditSiteDtoRequest request) throws UcmdbException {
		String versionId =getVersionId(request.getVersionName()); 
		UcmdbServiceProvider.getInstance().getSiteService().editSite(request.getSiteName(), request.getSiteId(), request.getLatitude(),
				request.getLongitude(), request.getAddress(), request.getCityId(),
				
		request.getUserName(),versionId);
		
	}
	@Override
	public void saveH248Instance(String nodeId, String mgIp, String mgPort, String mgId, String versionName)  throws UcmdbException {
		String versionId =getVersionId(versionName); 
		UcmdbServiceProvider.getInstance().getCommandInstanceService().saveH248Instance(nodeId, mgIp, mgPort, mgId, versionId);
	}
	@Override
	public Map<String, String> getVaprocCmdValueByName(GetVaprocCmdValueByNameDtoRequest2 request) throws UcmdbException {
		String versionId =getVersionId(request.getVersionName()); 
		return UcmdbServiceProvider.getInstance().getServiceTrailService().getVaprocCmdValueByName(request.getSubscriberNo(),
		request.getAcceptableServiceTypes(), request.getAdditionalService(), versionId);
		
	}
	@Override
	public void deleteOspConnections(String ospIdToDelete, Boolean forceDelete, String versionName) throws UcmdbException{
		String versionId =getVersionId(versionName); 
 UcmdbServiceProvider.getInstance().getOspConnectionService().deleteOspConnection(ospIdToDelete, forceDelete, versionId);
		
	}
	@Override
	public String getTid(String nodeId, String nodeName, String subno, String activePortKey, String versionName) throws UcmdbException{

		String versionId =getVersionId(versionName);  
			return UcmdbServiceProvider.getInstance().getInvNetworkElementService().getTid(nodeId, nodeName, subno,activePortKey, versionId);
 
	}
	@Override
	public String getObjectIdByNodeName(String nodeName, String versionName) throws UcmdbException {
		String versionId =getVersionId(versionName);  
		return UcmdbServiceProvider.getInstance().getInvNetworkElementService().getObjectIdByNodeName(nodeName,versionId);
	}
	@Override
	public String getBoardType(String versionName, String activeNodeName, String activePortKey) throws UcmdbException {
		String versionId = getVersionId(versionName);
		return UcmdbServiceProvider.getInstance().getInvNetworkElementService().getBoardType(activeNodeName,activePortKey,versionId);
	}
	
	@Override
	public void autoCreateBSWByMdfPortId(String versionName, String mdfPortId) throws UcmdbException{
	String	versionId = getVersionId(versionName);
		
			
			UcmdbServiceProvider.getInstance().getMdfPortService().autocreateBswByMdfPortId( mdfPortId,versionId);
		
	}
	public void updateBswForMdfPort(String new_Bsw, String new_BswPair,String versionName, String newDpObjectId , String newDPPair) throws UcmdbException{
		String	versionId = getVersionId(versionName);
		
		
		UcmdbServiceProvider.getInstance().getMdfService().updateBswForMdfPort(new_Bsw, new_BswPair, newDpObjectId, newDPPair, versionId);
	}
	@Override
	public String getRegion(String siteId, String versionName)  throws UcmdbException{
		String versionId =getVersionId(versionName);
		
		return UcmdbServiceProvider.getInstance().getNpsZoneService().getRegion(siteId, versionId);
	}
	@Override
	public NetStatus getNetStatusByName(String statusName) throws UcmdbException{
		 return UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(statusName);
	}
	@Override
	public LightTelecomNodeBeanContextHolder getAccessNeList(String versionName, AccessDeviceType accessType) throws Exception {
		if(accessType == null)
			throw new Exception(I18nManager.getTextParam("general.exception.missing.input", "accessType"));
		
		if(versionName == null)
			throw new Exception(I18nManager.getTextParam("general.exception.missing.input", "versionName"));
		
		String versionId = getVersionId(versionName);
		
		try
		{
			
			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getAccessNeList(versionId, accessType);
			
		}
		catch(Exception e)
		{
			
			throw e;
		}
	}
	
	@Override
	public LightTelecomNodeBeanContextHolder getPeNeList(String versionName) throws Exception {
		
		if(versionName == null)
			throw new Exception(I18nManager.getTextParam("general.exception.missing.input", "versionName"));
		
		String versionId = getVersionId(versionName);
		
		try
		{
			
			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getPeNeList(versionId);
			
		}
		catch(Exception e)
		{
			
			throw e;
		}
	}
	
	@Override
	public Set<Integer> getVlansSetForSelectedPeInterface(String versionName, LightAbstractInterface lightInterface) throws Exception {
		
		if(versionName == null)
			throw new Exception(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));
		
		String versionId = getVersionId(versionName);
		
		try
		{
			
			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getVlansSetForSelectedPeInterface(versionId, lightInterface);
			
		}
		catch(Exception e)
		{
			
			throw e;
		}}
	@Override
	public LightTelecomNodeBeanContextHolder getCeNeList(String versionName, String customerId) throws UcmdbException {

		if (customerId == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "customerId"));

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		String versionId = getVersionId(versionName);

		try {
			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getCeNeList(versionId, customerId);
		} catch (Exception e) {

			 
			throw e;
		}
	}
	@Override
	public CustomNeDetailsMPLSContext getCeNeDetailsContext(String versionName, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException {

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		if (customNeDetailsMPLS == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "customNeDetailsMPLS"));

		String versionId = getVersionId(versionName);

		try {

			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getCeNeDetailsContext(versionId,
					customNeDetailsMPLS);

		} catch (Exception e) {

		 	throw e;
		}
	}
	@Override
	public CustomNeDetailsMPLSContext getAccessNeDetailsContext(String versionName,
			CustomNeDetailsMPLS customNeDetailsMPLS) throws UcmdbException {

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		if (customNeDetailsMPLS == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "customNeDetailsMPLS"));

		String versionId = getVersionId(versionName);

		try {

			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getAccessNeDetailsContext(versionId,
					customNeDetailsMPLS);

		} catch (Exception e) {
 throw e;
		}
	}

	@Override
	public CustomNeDetailsMPLSContext getPeNeDetailsContext(String versionName, CustomNeDetailsMPLS customNeDetailsMPLS)
			throws UcmdbException {

		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		if (customNeDetailsMPLS == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "customNeDetailsMPLS"));

		String versionId = getVersionId(versionName);

		try {

			return UcmdbServiceProvider.getInstance().getMplsDetailsService().getPeNeDetailsContext(versionId,
					customNeDetailsMPLS);

		} catch (Exception e) {

		 	throw e;
		}
	}

	@Override
	public CustomNeDetailsMPLS getAccessDeviceDetails(String subscriberNo, String versionName) throws UcmdbException {
		if (versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));

		if (subscriberNo == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "subscriberNo"));

		String versionId = getVersionId(versionName);
		PossibleNodeType nodeType = null;
		String deviceId = null, deviceName = null, portNo = null, typeCategory = null;

		List<TransferredServiceTrail> trails = UcmdbServiceProvider.getInstance().getServiceTrailService()
				.getTransferredServiceTrailListBySubscriberNos(Arrays.asList(subscriberNo), versionId);
		if (trails != null && !trails.isEmpty()) {
			TransferredServiceTrail trail = trails.get(0);
			List<TransferredServiceTrailHop> hops = trail.getHops();

			if (hops != null && !hops.isEmpty()) {
				for (TransferredServiceTrailHop hop : hops) {
					TransferredOspConnection ospConnection = hop.getOspConnection();

					if (ospConnection != null) {
						if (ospConnection.getNode1Type() != null
								&& ((PossibleNodeType.MultiTechnologyAccess).equals(ospConnection.getNode1Type())
										|| (PossibleNodeType.MDU).equals(ospConnection.getNode1Type()))) {
							nodeType = ospConnection.getNode1Type();
							deviceId = ospConnection.getOspConnection().getNodeId();
							portNo = ospConnection.getPort1Key();
							deviceName = ospConnection.getNode1Name();
							typeCategory = ospConnection.getNode1TypeCategory();
							break;
						}

						else if (ospConnection.getNode2Type() != null
								&& ((PossibleNodeType.MultiTechnologyAccess).equals(ospConnection.getNode2Type())
										|| (PossibleNodeType.MDU).equals(ospConnection.getNode2Type()))) {
							nodeType = ospConnection.getNode2Type();
							deviceId = ospConnection.getOspConnection().getNode2Id();
							portNo = ospConnection.getPort2Key();
							deviceName = ospConnection.getNode2Name();
							typeCategory = ospConnection.getNode2TypeCategory();
							break;
						}
					}
				}
			}

		}

		CustomNeDetailsMPLS accessNeDetails = null;

		if (deviceName != null && !deviceName.isEmpty()) {
			INodeType accesDeviceType = null;
			InvNetworkElement accessDevice = null;
			NodeInterfaceBean accessInterface = null;
			LightAbstractInterface lightAccessInterface = null;

			AccessDeviceType accessDeviceTypeEnum = null;
			if (MTATypeCategory.MSAN.name().equalsIgnoreCase(typeCategory))
				accessDeviceTypeEnum = AccessDeviceType.MSAN;
			else if (MTATypeCategory.OLT.name().equalsIgnoreCase(typeCategory))
				accessDeviceTypeEnum = AccessDeviceType.GPON;
			else if (OntTypeCategory.BONT.name().equalsIgnoreCase(typeCategory))
				accessDeviceTypeEnum = AccessDeviceType.BONT;
			else if (PossibleNodeType.MDU.equals(nodeType))
				accessDeviceTypeEnum = AccessDeviceType.MDU;

			if (deviceId != null && nodeType != null) {
				accessDevice = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
						.findByVersionIdAndId(versionId, deviceId);
				if (accessDevice != null) {
					accessNeDetails = CustomNeDetailsMPLS.convertToCustomNeDetailsMPLS(accessDevice, null);
					accessNeDetails.setAccessDeviceType(accessDeviceTypeEnum);
					if (portNo != null)
						try {
							accessInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
									.getNodeInterfaceByName(versionId, accessDevice.toInvNode(), portNo);
						} catch (Exception e) {
					 	}
					// Todo
//					if (accessInterface == null)
//						accessInterface = NepServices.getPhyInfoService().getNodeInterfaceByKey(accessDevice, portNo);

					if (accessInterface != null) {
						// Todo
//						lightAccessInterface = LightAbstractInterface.fromNodeInterfaceBean(accessInterface,
//								accessDevice.getID_NPT(), accessDevice.getNeType());
						accessNeDetails.setLightInterface(lightAccessInterface);
					}
				} else if (deviceName != null)
					accessNeDetails = new CustomNeDetailsMPLS(deviceName);

			}

		}
		return accessNeDetails;
	}

 

	@Override
	public List<TransferredOspConnection> getTransferedOspConnectionsByNode1OrNode2(String versionName, String nodeId)
			throws UcmdbException {
		String versionId = getVersionId(versionName);
		try {
			return UcmdbServiceProvider.getInstance().getOspConnectionService()
					.getTransferedOspConnectionsByNode1OrNode2(versionId, nodeId);
		} catch (Exception e) {
			 throw e;
		}

	}

	@Override
	public List<LightCustomerExtended> getActiveLightCustomersExtended() throws UcmdbException {
		List<LightCustomerExtended> lightExtendedCustomers = new ArrayList<LightCustomerExtended>();
		List<Customer> customers = UcmdbServiceProvider.getInstance().getCustomerService().getActiveCustomers();
		for (Customer customer : customers) {
			lightExtendedCustomers.add(LightCustomerExtended.toLightCustomerExtended(customer));
		}
		return lightExtendedCustomers;
	}

	@Override
	public TransferredMplsDetails saveMplsDetailsTO(String userName, String versionName,
			TransferredMplsDetails mplsDetailsTO) throws UcmdbException {
		try {
			if (mplsDetailsTO == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "mplsDetailsTO"));

			if (versionName == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));
			String versionId = getVersionId(versionName);
//			setUser(userName, versionId);
			mplsDetailsTO.setVersionId(versionId);
			UcmdbServiceProvider.getInstance().getMplsDetailsService().saveMplsDetailsTO(mplsDetailsTO);

			return mplsDetailsTO;
		} catch (Exception e) {
		 	throw e;
		}
	}
	@Override
	public List<LightServiceAccount> getActiveLightServiceAccounts(String versionName, String customerId) throws UcmdbException {
		if(customerId == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "customerId"));
		
		if(versionName == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionName"));
		
		
		try
		{
			return UcmdbServiceProvider.getInstance().getServiceAccountService().getActiveLightServiceAccounts(customerId);
		}
		catch(Exception e)
		{
			
		 	throw e;
		}
	}
	@Override
	public List<TransferredOspConnection> getPossibleOspConnections(PossibleNodeType nodeType, String node1Name, PossibleNodeType node2Type, String node2Name, String versionName,
			ServiceType serviceType, Integer order) throws UcmdbException {
		try
		{
			String versionId = getVersionId(versionName);
			
			if(nodeType == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "Node 1 Type"));
			if(node1Name == null || node1Name.trim().isEmpty())
				
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "Node 1 Name"));
			
			if(node2Type == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "Node 2 Type"));
			
			if(node2Name == null || node2Name.trim().isEmpty())
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "Node 2 Name"));
			
//			setUser(null, versionId);
			InvNetworkElement node1 =  UcmdbServiceProvider.getInstance().getInvNetworkElementService().findNodeByVersionIdAndNodeTypeAndName(versionId, nodeType, node1Name);
			
			if(node1 == null)
				throw new UcmdbException("There is no " + nodeType + " with the name " + node1Name);
			
			InvNetworkElement node2 =  UcmdbServiceProvider.getInstance().getInvNetworkElementService().findNodeByVersionIdAndNodeTypeAndName(versionId, node2Type, node2Name);
			
			if(node2 == null)
				throw new UcmdbException("There is no " + nodeType + " with the name " + node1Name);
			
			List<OspConnection> connections = UcmdbServiceProvider.getInstance().getOspConnectionService().getFreeOspConnectionBetweenNodes(versionId, nodeType, node1.getId(), node2Type, node2.getId());
			if(connections != null)
				return UcmdbServiceProvider.getInstance().getOspConnectionService().convertToTransferredOspConnection(serviceType, order, versionId, connections);
			else
				return new ArrayList<>();
			
		}
		catch(Exception e)
		{
		   	throw e;
		}
	}
}