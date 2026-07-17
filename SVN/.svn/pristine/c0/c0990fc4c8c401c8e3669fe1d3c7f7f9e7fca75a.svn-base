package com.nettom.ace.ucmdb.domain.service.network;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Date;
import java.util.HashMap;
import java.util.stream.Collectors;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.LightNptObject;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.NetworkElementDump;
import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;
import com.nettom.ace.ucmdb.domain.model.catalog.QOdfType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QExchange;
import com.nettom.ace.ucmdb.domain.model.network.QOdf;
import com.nettom.ace.ucmdb.domain.model.network.QOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.ServiceTrail;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.odf.OdfCabinet;
import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.model.odf.QOdfCabinet;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameCabinet;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrameMagazine;
import com.nettom.ace.ucmdb.domain.repository.network.OdfRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementDumpService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.OdfCabinetService;
import com.nettom.ace.ucmdb.domain.service.PointTemplateElementsService;
import com.nettom.ace.ucmdb.domain.service.ServiceTrailService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.TrafficManager;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.domain.service.catalog.OdfTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class OdfService extends NetworkElementService<Odf, String, OdfRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;

	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private TrafficManager trafficManager; 
	@Autowired
	private VersionService versionService;
	@Autowired
	private OdfCabinetService OdfCabinetService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private OdfTypeService odfTypeService;
	@Autowired
	private ServiceTrailService serviceTrailService;
	@Autowired
	private OdfMagazineService odfMagazineService;
	@Transactional
	public Odf saveOdf(InvFiberDistributionFrame invFiberDistributionFrame, String versionId,boolean csvImport) throws UcmdbException {
		Odf odfBean = null;
		if (invFiberDistributionFrame.getId() != null) {
			odfBean = loadById(invFiberDistributionFrame.getId());

			if (odfBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Odf"));
			}
		} else {
			odfBean = new Odf(getIdStatic());
		}
		
		validateNameAndObjectId(invFiberDistributionFrame, versionId);
		odfBean.setName(invFiberDistributionFrame.getName());
		odfBean.setObjectId(invFiberDistributionFrame.getObjectId());
		netStatusService.setStatus(odfBean, invFiberDistributionFrame.getInvNetStatus(),
				invFiberDistributionFrame.getProvisionedDate());
		odfBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		
		String currentSiteId = odfBean.getSite();
		Site currentSite = null;
		if (currentSiteId != null) {
			try {
				currentSite = versionService.getSite(versionId, currentSiteId);
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
		}

		Site newSite = null;
		if (invFiberDistributionFrame.getSiteId() != null) {
			try {
				newSite = siteService.loadById(invFiberDistributionFrame.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}
		
		if (newSite == null && invFiberDistributionFrame.getId() != null) {

			newSite = currentSite;
			invFiberDistributionFrame.setSiteId(currentSiteId);
		} else if (newSite == null) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
		
		OdfType odfType = null;
		if (invFiberDistributionFrame.getTypeId() != null)
			odfType = odfTypeService.loadById(invFiberDistributionFrame.getTypeId());
		if (odfType == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.odfType.undefined.odf",
					invFiberDistributionFrame.getTypeName(), invFiberDistributionFrame.getObjectId()));
		OdfType existingType = null;
		if (odfBean != null && odfBean.getType() != null) {
			existingType = odfTypeService.loadById(odfBean.getType());
		}
		
		if(odfType != null && odfBean.getType() != null)
		{
			if(!odfBean.getType().equals(odfType.getId()))
			{
				List<ServiceTrail> trails = serviceTrailService.getServiceTrailsByNode(odfBean.getID_NPT(), versionId);
				Set<String> subscriberIds = serviceTrailService.getSubscriberIdsByServiceTrails( trails,versionId);
				if(subscriberIds != null && subscriberIds.size() > 0)
				{
					throw new UcmdbException(odfBean.getName() + ": model cannot be changed , it has reserved subscribers");
				}
			}
			
			odfBean.setType(odfType.getId());
		}
		
		Collection<OspConnection> ospConnections = versionService.getOspConnectionByNode1OrNode2( odfBean.getID_NPT(),versionId);
		if(ospConnections.size() == 0)
			odfBean.setExchangeCode(invFiberDistributionFrame.getExchangeCode());
		
		if(odfBean.getParentId() != null && (odfBean.getParentType())!=null){
			odfBean.setParentId(invFiberDistributionFrame.getParentId());
			odfBean.setParentType(invFiberDistributionFrame.getParentType());			
		}
		
		else{
			odfBean.setParentId(null);
			odfBean.setParentType(null);
		}
		trafficManager.editRoutePieces(odfBean);
		
		siteService.updateSiteBean(odfBean,currentSite,newSite);
		odfBean.setSite(invFiberDistributionFrame.getSiteId());
		odfBean.setVersionId(versionId);
		odfBean.setNeType(invFiberDistributionFrame.getNodeType());
		odfBean.setChangedby(invFiberDistributionFrame.getChangedby()); 
		odfBean.setWorkArea(invFiberDistributionFrame.getWorkArea());
		odfBean.setCode(invFiberDistributionFrame.getCode());
		odfBean.setCode2(invFiberDistributionFrame.getCode2());
		odfBean.setNewOdf(invFiberDistributionFrame.getNewOdf());
		
		try {
			odfBean.setWork(invFiberDistributionFrame.getWorkDate());
		} catch (Exception msg) {
			getLogger().error(msg.getMessage());
		}
		odfBean.setWorkBy(invFiberDistributionFrame.getWorkBy());
		odfBean.setType(invFiberDistributionFrame.getTypeId());
		
		save(odfBean);
		
		return odfBean;
	}
	
	
	@Transactional
	public void deleteOdf(InvFiberDistributionFrame node) throws UcmdbException {

		Odf odf = null;
		if (node != null)
			odf = loadById(node.getId());
		if (odf != null) {

			historyDeletedItemService.considerItem(odf);
			warehouseHistoryTrackerService.considerItem(odf);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());
			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(odf, odf.getVersionId());
			trafficManager.deleteTrafficForNodes(nodesToDeleteRoute, odf.getVersionId());
			trafficManager.deleteLevel1Link(odf, odf.getVersionId());

			versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, odf.getVersionId());
			List<OdfCabinet> cabinetsToDelete = OdfCabinetService.findAnyMatching(
					QOdfCabinet.odfCabinet.odfId.isNotNull().and(QOdfCabinet.odfCabinet.odfId.eq(odf.getId())));

			for (OdfCabinet cabinet : cabinetsToDelete) {
				//OdfCabinetService.deleteOdfCabinet(cabinet.getId(), odf.getId(), odf.getVersionId());
			}

			elementAdditionalInfoService.deleteElementAdditionalInfo(odf, odf.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(odf.getId(), odf.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(odf.getID_NPT());

			List<Odf> odfs = findAnyMatching(
					QOdf.odf.versionId.eq(odf.getVersionId()).and(QOdf.odf.parentId.isNotNull())
							.and(QOdf.odf.parentId.eq(odf.getId())).and(QOdf.odf.id.notEqualsIgnoreCase(odf.getId())));
			for (Odf o : odfs) {
				o.setParentId(null);
				o.setParentType(null);
				save(o);

			}
			List<OpticalSplitter> opticalSplitters = UcmdbServiceProvider.getInstance().getOpticalSplitterService()
					.findAnyMatching(QOpticalSplitter.opticalSplitter.versionId.eq(odf.getVersionId())
							.and(QOpticalSplitter.opticalSplitter.parentId.isNotNull()
									.and(QOpticalSplitter.opticalSplitter.parentId.eq(odf.getId()))));
			for (OpticalSplitter o : opticalSplitters) {
				if (o.getParentId() != null && o.getParentId().equals(odf.getId())) {
					o.setParentId(null);
					o.setParentType(null);
					 UcmdbServiceProvider.getInstance().getOpticalSplitterService().save(o);
				}
			}

			versionService.deleteSubscriberConnectivity(odf.getId(), odf.getVersionId());
			delete(odf);
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}

		private Integer getMaxPortsCount(Odf odf) {
		
		// Max ports count should be the minimum between Primary and secondary not the max
		Set<Integer> portsCounts = new HashSet<>();
		
		Collection<OdfCabinet> odfCabinets = UcmdbServiceProvider.getInstance().getOdfCabinetService().findByOdfId(odf.getId());
		
		if(odfCabinets != null)
			for (OdfCabinet mdfCabinet : odfCabinets)
			{
				Integer portsCount = mdfCabinet.getRowSize() * mdfCabinet.getColumnSize();
				portsCounts.add(portsCount);
			}
		
		if(portsCounts.size() > 0)
			return portsCounts.stream().mapToInt(i -> i).min().orElse(0);
		return 0;
		}
	
	public void updateOdfPortCount(Odf odf) {
		Collection<OdfCabinet> odfCabinets = UcmdbServiceProvider.getInstance().getOdfCabinetService().findByOdfId(odf.getId());
		if(odf != null && odfCabinets != null)
			odf.setMaxPortCount(getMaxPortsCount(odf));
		
		save(odf);
	}


	public Odf findByNameOrObjectId(String parentName) {
		Odf result = getRepository().findByName(parentName);
		
		if(result == null)
			result = getRepository().findByObjectId(parentName);
		
		return result;
	}
	
	public Odf findByObjectId(String objectId) {
		return getRepository().findByObjectId(objectId);
	}
	
	public Odf createOdf(String objectId, String name, String siteObjectId, String type, String parentId, OspParentType parentType, boolean csvImport,
			String changedBy, String workArea, Date work, String workBy, String code, String code2, String exchangeCode, NetStatus status, String versionId) throws UcmdbException {
		
	    Site site = UcmdbServiceProvider.getInstance().getSiteService()
					.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
					.findFirst().orElse(null);
			if (site == null)
				site = new Site(0, 0);

			InvFiberDistributionFrame invNode = new InvFiberDistributionFrame();
			
			if(exchangeCode == null || exchangeCode.trim().isEmpty())
				throw new UcmdbException(I18nManager.getTextParam("error.exchange.mandatory", invNode.getTypeCategory(),name));
			invNode.setName(name);
			invNode.setObjectId(objectId);
			invNode.setVersionId(versionId);
			invNode.setCode(code);
			invNode.setCode2(code2);
			invNode.setExchangeCode(exchangeCode);
			
			if(parentType!=null && parentId!=null && !parentId.isEmpty()){
				invNode.setParentId(parentId);
				invNode.setParentType(parentType);
			}


			if (site.getNptView() != null) {
				invNode.setSiteId(site.getNptView().getId());
				invNode.setSiteObjectId(site.getNptView().getObjectId());
				invNode.setSiteName(site.getNptView().getName());
				invNode.setVersionId(site.getVersionId());
			}

			OdfType mfsType = odfTypeService.findByName(type);

			if (mfsType != null) {
				invNode.setTypeCategory(mfsType.getTypeCategory());
				invNode.setTypeId(mfsType.getId());
			} else {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.odfType.exist", type));
				e.setCat(Category.UNDEFINED_TYPE);
				throw e;
			}
			
			invNode.setChangedby(changedBy);
			invNode.setWorkArea(workArea);
			invNode.setWorkBy(workBy);
			invNode.setNetStatusName(
							status.getName());
			invNode.setNetStatus(status.getId());
			if(work!=null)
			invNode.setWorkDate(work.toInstant()
                                          .atZone(ZoneId.systemDefault())
                                          .toLocalDateTime());
			return saveOdf(invNode, versionId, false);	
			
			
			

		}
		
	
	public Odf findAPByCode(String exchangeCode, String fdhId, String code,String versionId) throws UcmdbException {
		
		if(exchangeCode != null && fdhId != null && code != null)
		{
		List<Odf> list = findAnyMatching(QOdf.odf.versionId.eq(versionId)
				.and(QOdf.odf.code.equalsIgnoreCase(code)).and(QOdf.odf.exchangeCode.equalsIgnoreCase(exchangeCode)));
				
				
		
		if(list != null && !list.isEmpty())
		{
			List<Odf> cabinets = list.stream().filter(o -> fdhId.equals(o.getParentId())).filter(o -> 
			{
				return FiberDistributionCategoryType.AP.equals(
						FiberDistributionCategoryType.fromString(
								odfTypeService
								.loadById(o.getType()).getTypeCategory()));
						}
		).collect(Collectors.toList());
			
			
			if(cabinets.size() == 1)
				return cabinets.get(0);
			if(cabinets.size() > 1){
				cabinets = findAP(versionId, exchangeCode, fdhId, code);
				if(cabinets!=null && !cabinets.isEmpty()){
					if(cabinets.size() == 1)
						return cabinets.get(0);
					if(cabinets.size() > 1)
						throw new UcmdbException(UcmdbI18nManager.getTextParam("error.osp.multiple_ap_found", code, fdhId, exchangeCode));
					
				}
			}
		}
		}
		return null;
	}



 List<Odf> findAP (String versionId, String exchangeCode, String fdhId, String code) throws UcmdbException {
		List<Odf> cabinets = null;
		List<Odf> list =  findAnyMatching(QOdf.odf.versionId.eq(versionId));
		if(list!=null && !list.isEmpty())
			cabinets = list.stream().filter(o -> code.equals(o.getCode())).filter(o -> exchangeCode.equals(o.getExchangeCode())).filter(o -> fdhId.equals(o.getCode())).collect(Collectors.toList());
		
		return cabinets;
		
	}

	public List<Odf> getOdfByCategoryByParentId(String versionId, FiberDistributionCategoryType category, String parentId) throws UcmdbException {
		if(category != null && parentId != null)
		{
			return findAnyMatching(QOdf.odf.versionId.eq(versionId).and(QOdf.odf.parentId.isNotNull())
					.and(QOdf.odf.parentId.eq(parentId)).and(QOdf.odf.code.eq(category.toString()))
					);
			
	
	}
		return null;
	}
	
	public List<Odf> getOdfByCategory(String versionId, FiberDistributionCategoryType category) {
	    QOdf odf = QOdf.odf;
	    QOdfType odfType = QOdfType.odfType;

	    return getJPAQueryFactory()
	            .select(odf)
	            .from(odf)
	            .leftJoin(odfType).on(odf.type.eq(odfType.id))
	            .where(odf.versionId.eq(versionId)
	                    .and(odfType.typeCategory.eq(category.toString())))
	            .fetch();
	}

public void editOdf(InvFiberDistributionFrame invFiberDistributionFrame, String versionId,String address,String address2,boolean csvImport) throws UcmdbException {
			
			if(invFiberDistributionFrame.getCode() == null ||invFiberDistributionFrame.getCode().equals("")){
				throw new UcmdbException(UcmdbI18nManager.getTextParam("error.code.mandatory", 
						invFiberDistributionFrame.getCategoryType(),invFiberDistributionFrame.getName()));
			}
			
			if(invFiberDistributionFrame.getExchangeCode()== null || invFiberDistributionFrame.getExchangeCode().equals("")) {
				throw new UcmdbException(UcmdbI18nManager.getTextParam("error.exchange.mandatory", invFiberDistributionFrame.getExchangeCode(),invFiberDistributionFrame.getName()));
			}
			
		invFiberDistributionFrame.setTypeId(UcmdbServiceProvider.getInstance().getOdfTypeService().findByName(invFiberDistributionFrame.getTypeId()).getId());
			
		invFiberDistributionFrame
		.setInvNetStatus(UcmdbServiceProvider.getInstance()
				.getNetStatusService().findNetStatusByName(invFiberDistributionFrame.getNetStatusName()));
			
			
			
		invFiberDistributionFrame.setSiteId(UcmdbServiceProvider.getInstance().getSiteService()
						.findByObjectIdAndVersionId(invFiberDistributionFrame.getSiteObjectId(), versionId).getId());
				
			
			
				if (invFiberDistributionFrame.getParentId()!= null && invFiberDistributionFrame.getParentId().equals(invFiberDistributionFrame.getId())) {
					UcmdbException e = new UcmdbException("Invalid Parent (ODF can not be parent of itself)");
					throw e;
				}

				
			/*Iterator<OdfPiece> Odfiter = aOdfBean.getPieces().iterator();
			while (Odfiter.hasNext())
			{
				OdfPiece aOdfpiece = Odfiter.next();
				if(aOdfpiece != null)
				{
					String pieceName = aOdfpiece.getName().replace(name, data[1]);
					if(pieceName != null && pieceName.length() > 100)
					{
						NptException e = new NptException(I18nManager.getText("exception.ofd.piece.name.less.characters"));
						e.setCat(Category.LESS_CHARACTTERS);
						throw e;
						
					}
					String pieceId = aOdfpiece.getObjectId().replace(objectid, data[0]);
					if(pieceId != null && pieceId.length() > 100)
					{
						NptException e = new NptException(I18nManager.getText("exception.ofd.piece.id.less.characters"));
						e.setCat(Category.LESS_CHARACTTERS);
						throw e;
						
					}
					aOdfpiece.setName(pieceName);
					aOdfpiece.setObjectId(pieceId);
					VersionUpdateManager.getInstance().addNode(versionId, aOdfpiece);
				}
			}*/
			
			
			
		
		
			
			Odf odf = saveOdf(invFiberDistributionFrame, versionId, csvImport);
			
			if (address != null && address2 != null) {
			    Map<String,String> additionalInfos = new HashMap<>();
			    additionalInfos.put("ADDRESS", address);
			    additionalInfos.put("ADDRESS_2", address2);

			    List<ElementAdditionalInfo> infos = new ArrayList<>();
			    for (String attribute : additionalInfos.keySet()) {
			        ElementAdditionalInfo addInfo = new ElementAdditionalInfo();
			        String value = additionalInfos.get(attribute);
			        addInfo.setElementId(odf.getId());
			        addInfo.setElementType(ElementType.Odf);
			        addInfo.setAttribute(attribute);
			        addInfo.setValue(value);
			        addInfo.setCategory(null);
			        addInfo.setVersionId(versionId);
			        infos.add(addInfo);
			    }

			 UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().addOrUpdateElementAdditionalInfos(infos,ElementType.Odf.toString(), odf.getId(), versionId);
			}
			
			
	
	}


public Odf createFtp(String objectId, String exchangeCode, String ftpCode, String fdhCode, String siteId, String type,
		OspParentType parentType, String parentId, String userName, String status, String g3eFid, String woId,
		String featureType, String featureNbrSize, String sdoX, String sdoY, String governorate, String wilayat,
		String town, String jobState, String versionId) throws UcmdbException {
	
			Exchange exchange =UcmdbServiceProvider.getInstance().getExchangeService().findByCodeAndVersionId( exchangeCode,versionId);
			if(exchange == null)
				throw new UcmdbException("Exchange not found");
			
			OpticalSplitter fdh = UcmdbServiceProvider.getInstance().getOpticalSplitterService().
					getOpticalSplitterByCode(exchange.getCode(), fdhCode, versionId);
			if(fdh == null)
				throw new UcmdbException("Optical splitter not found");
			Odf ap = findAPByCode(exchangeCode,fdh.getId(), parentId, versionId);
			
			if(ap ==null)
				throw new UcmdbException("AP not found");
			
		NetStatus statuss= UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
			Odf odf = createOdf(objectId, objectId, siteId, type, ap != null ? ap.getID_NPT() : null, parentType, false,userName, null, null, null, ftpCode, null, exchange.getCode(), statuss, versionId);
			String size = featureNbrSize;
			if(featureNbrSize == null)
			{
				String apSize = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getAdditionalInfoValue(ap.getID_NPT(), "Size", userName , versionId);
				size = apSize != null && !apSize.isEmpty() ? apSize : "0";
			}
			Odf ftp = findByObjectIdAndVersionId(objectId, versionId);
			try {
				UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().saveAdditionalInfo(userName,ftp.getID_NPT(), ElementType.Odf, g3eFid, featureType, null, sdoY, sdoX, size, governorate, wilayat, town, jobState,versionId);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return ftp;
	
	
	
}

public LightNptObject createNewFtp(String objectId, String exchangeCode, String ftpCode, String fdhCode, String siteId, String type, OspParentType parentType, String parentd, 
	    String userName, String status, String g3EFid, String woId, String featureType, String featureNbrSize, String sdoY, String sdoX, String governorate, String wilayat, String town,
	    String jobState,String versionId) throws UcmdbException{
	    	
	    	Odf ftp = createFtp(objectId,exchangeCode,ftpCode,fdhCode,siteId,type,parentType,parentd,userName,status,g3EFid,woId,featureType,featureNbrSize,sdoY,sdoX,governorate,wilayat,town,jobState,versionId);		
	    	if(ftp != null) {
	    		LightNptObject newFtp = new LightNptObject(ftp.getID_NPT(), ftp.getName(), ftp.getObjectId(), ftp.getNeType());
	    		return newFtp;
	    	}
			return null;

	    }
public void createAp(String objectId, String siteId, String type, String fdhCode, OspParentType parentType, String user, String code, String accessPoint, String exchangeCode,
        String status, String physicalType, String g3eFid, String featureType, String featureNbrSize, String sdoY, String sdoX, 
        String governorate, String wilayat, String town, String jobState,String versionId)
        throws UcmdbException {

	OpticalSplitter fdh = UcmdbServiceProvider.getInstance().getOpticalSplitterService().
			getOpticalSplitterByCode(exchangeCode, fdhCode, versionId);
	
	if(fdh == null)
		throw new UcmdbException("Optical Splitter not found");
	NetStatus statuss= UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
	
	createOdf(objectId, objectId, siteId,type, fdh.getID_NPT(), parentType, false, user, null, null, null, code, accessPoint, exchangeCode, statuss, versionId);
	
	Odf createdAp = findAPByCode(exchangeCode, code, fdh.getID_NPT(), versionId);
	
	try {
		UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().saveAdditionalInfo(user,  createdAp.getID_NPT(), ElementType.Odf, g3eFid, featureType, null, sdoY, sdoX, featureNbrSize, governorate, wilayat
			, town, jobState,versionId);
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}


public void editAp(String id, String fdhId, String exchangeCode, String code, String accessPoint, String type,
		String g3eFid, String featureType, String glat, String glong, String size, String governorate, String wilayat,
		String town, String jobState, String status, String userName, String versionId) throws UcmdbException {
	Odf ap = findAPByCode(exchangeCode,fdhId, code, versionId);
	if(ap == null)
		throw new UcmdbException("AP not found");
	OdfType apType = null;
	OdfType existingType = ap.getType() != null ? odfTypeService.loadById(ap.getType()) : null;
	if(existingType==null || !existingType.getName().equalsIgnoreCase(type))
	{
		apType = odfTypeService.findByName(type);
	}
	InvFiberDistributionFrame frame=new InvFiberDistributionFrame();
	frame.setId(id);
	frame.setObjectId(ap.getObjectId());
	frame.setName (ap.getNptName());
	frame.setSiteId(ap.getSite() != null ? ap.getSite() : null);
	frame.setTypeId(apType!=null? apType.getId(): existingType.getId());
	frame.setChangedby(userName);
	frame.setVersionId(versionId);
	frame.setParentId(fdhId);
	frame.setParentType(OspParentType.OPTICALSPLITTER);
	frame.setCode(code); 
	frame.setCode2(accessPoint);
	frame.setExchangeCode(exchangeCode);
	NetStatus statuss= UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
	frame.setInvNetStatus(statuss);
	frame.setNetStatus(statuss.getId());
	frame.setNetStatusName(statuss.getName());
	Odf odf = saveOdf(frame, versionId,false);
	try {
		UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().saveAdditionalInfo(userName, odf.getId(), ElementType.Odf, g3eFid, featureType, null, glat, glong, size, governorate, wilayat, town, jobState,versionId);
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

	
}
@Transactional
public void copyOdfCabinetAndMagazineCfg(String srcOdfId, List<Odf> destOdfs, String versionId) throws UcmdbException {
    

    if (srcOdfId == null || destOdfs == null || versionId == null) {
        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.error.invalid_parameters"));
    }

    Odf srcOdfBean = versionService.getOdf(versionId, srcOdfId);

    if (srcOdfBean == null) {
        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.error.odf_not_found", srcOdfId));
    }

    List<OdfCabinet> sourceCabinets = OdfCabinetService.findByOdfId(srcOdfBean.getId());

    if (sourceCabinets == null || sourceCabinets.isEmpty()) {
        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.error.no_cabinets_found", srcOdfBean.getName()));
    }

    List<String> errors = new ArrayList<>();

    for (Odf targetOdf : destOdfs) {

        try {
            Odf existingOdfBean = versionService.getOdf(versionId, targetOdf.getID_NPT());

            if (existingOdfBean == null) {
                String err = UcmdbI18nManager.getTextParam("ucmdb.general.error.target_odf_missing", targetOdf.getName());
                System.out.println("→ " + err);
                errors.add(err);
                continue;
            }

            for (OdfCabinet srcCab : sourceCabinets) {
                InvFiberDistributionFrameCabinet invCab = new InvFiberDistributionFrameCabinet();
                invCab.setName(srcCab.getName());
                invCab.setRowSize(srcCab.getRowSize());
                invCab.setColumnSize(srcCab.getColumnSize());
                invCab.setRowStartingIndex(srcCab.getRowStartingIndex());
                invCab.setColumnStartingIndex(srcCab.getColumnStartingIndex());
                invCab.setNamingRule(srcCab.getNamingRule());
                invCab.setNamingRulePattern(srcCab.getNamingRulePattern());
                invCab.setOdfId(existingOdfBean.getId());


                OdfCabinet savedCabinet = null;

                try {
                    UcmdbServiceProvider.getInstance().getOdfCabinetService().saveOdfCabinet(invCab);

                    savedCabinet = UcmdbServiceProvider.getInstance().getOdfCabinetService()
                            .findByNameAndOdfId(invCab.getName(), existingOdfBean.getId());
                    

                    if (savedCabinet == null) {
                        throw new UcmdbException("Cabinet non retrouvé après création : " + invCab.getName());
                    }

                } catch (Exception e) {
                    String msg = "Échec création cabinet '" + srcCab.getName() + "': " + e.getMessage();
                    System.out.println("    → " + msg);
                    errors.add(msg);
                    e.printStackTrace();
                    continue; // on passe au cabinet suivant
                }

                List<OdfMagazine> srcMagazines = odfMagazineService.findByCabinetId(srcCab.getId());

                if (srcMagazines != null && !srcMagazines.isEmpty()) {
                    for (OdfMagazine srcMag : srcMagazines) {

                        try {
                            OdfCabinet currentSavedCabinet = UcmdbServiceProvider.getInstance().getOdfCabinetService()
                                    .findByNameAndOdfId(invCab.getName(), existingOdfBean.getId());

                            if (currentSavedCabinet == null) {
                                throw new UcmdbException("Cabinet a disparu entre temps : " + invCab.getName());
                            }

                            InvFiberDistributionFrameMagazine invMagazine = new InvFiberDistributionFrameMagazine();

                            invMagazine.setName(srcMag.getName());
                            invMagazine.setMagazineType(srcMag.getMagazineType());
                            invMagazine.setPortType(srcMag.getPortType());
                            invMagazine.setConnectorType(srcMag.getConnectorType());
                            invMagazine.setStartRowIndex(srcMag.getStartRowIndex());
                            invMagazine.setStartColumnIndex(srcMag.getStartColumnIndex());
                            invMagazine.setRowSize(srcMag.getRowSize());
                            invMagazine.setColumnSize(srcMag.getColumnSize());

                            invMagazine.setOdfId(existingOdfBean.getId());       // ← ODF parent
                            invMagazine.setCabinetId(currentSavedCabinet.getId()); // ← Cabinet ID (clé du crash précédent)
                            UcmdbServiceProvider.getInstance().getOdfMagazineService()
                                    .saveOdfMagazine(invMagazine);
                          
                        } catch (Exception magEx) {
                            String msg = "Échec copie magazine '" + srcMag.getName() + 
                                         "' depuis cabinet '" + srcCab.getName() + "': " + magEx.getMessage();
                            errors.add(msg);
                            magEx.printStackTrace();
                        }
                    }
                }
            }

        } catch (Exception e) {
            String msg = "Erreur globale sur ODF cible '" + targetOdf.getName() + "': " + e.getMessage();
            errors.add(msg);
            e.printStackTrace();
        }
    }

    if (!errors.isEmpty()) {
        String allErrors = String.join("\n", errors);
        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.error.copy_operation_failed", allErrors));
    }

}
public List<Odf> getOdfsByExchangeCode(String versionId, String exchangeCode) throws UcmdbException {
	if(exchangeCode == null)
		return null;
	return findAnyMatching(QExchange.exchange.externalCode.equalsIgnoreCase(exchangeCode).and(QExchange.exchange.versionId.eq(versionId)));
}
public boolean hasNoCabinetsConfigured(String odfId, String versionId) {
	
    Odf odf = loadById(odfId);
        if (odf == null) {
        return true; 
    }
    Collection<OdfCabinet> cabinets = OdfCabinetService.findByOdfId(odfId);
        return cabinets == null || cabinets.isEmpty();
}

}
