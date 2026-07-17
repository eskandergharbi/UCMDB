package com.nettom.ace.ucmdb.domain.service.network;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.manager.ConnectionAndPortsManager;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModel;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.OpticalSplitterType;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModel;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.template.InvPhysConfTemplate;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QOdf;
import com.nettom.ace.ucmdb.domain.model.network.QOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfoDTO;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.repository.network.OpticalSplitterRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementDumpService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.domain.service.PointTemplateElementsService;
import com.nettom.ace.ucmdb.domain.service.SiteComponentService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.TrafficManager;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.domain.service.catalog.OpticalSplitterTypeService;
import com.nettom.ace.ucmdb.domain.validation.BeanConverter;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class OpticalSplitterService extends NetworkElementService<OpticalSplitter, String, OpticalSplitterRepository> {

	@Autowired
	private SiteService siteService;
	@Autowired
	private OpticalSplitterTypeService opticalSplitterTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private TrafficManager trafficManager; 
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService; 

	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private ConnectionAndPortsManager connectionAndPortsManager;
	
	public OpticalSplitter saveOpticalSplitter(InvOpticalSplitter invNode, String versionId) throws UcmdbException {

		OpticalSplitter opticalSplitter=new OpticalSplitter();

		if (invNode != null) {
			if (invNode.getId() != null) {
				opticalSplitter = loadById(invNode.getId());
			} else {
				opticalSplitter = new OpticalSplitter(getIdStatic());
			}
			validateNameAndObjectId(invNode, versionId);

			// Check the site
			Site site = versionService.getSite(versionId, invNode.getSiteId());
			if (site == null) {
				UcmdbException e = new UcmdbException(
						UcmdbI18nManager.getTextParam("exception.site.notFound") + ": " + invNode.getName());
				e.setCat(Category.INVALID_SITE);
				throw e;
			}

			// Check the type
			OpticalSplitterType opticalSplitterType = opticalSplitterTypeService.loadById(invNode.getTypeId());
			if (opticalSplitterType == null) {
				String type = invNode.getType() == null ? "" : invNode.getTypeName();
				UcmdbException e = new UcmdbException(UcmdbI18nManager
						.getTextParam("exception.osplitterType.undefined.osplitter", type, invNode.getObjectId()));
				e.setCat(Category.UNDEFINED_TYPE);
				throw e;
			}

			netStatusService.setStatus(opticalSplitter, invNode.getInvNetStatus(), invNode.getProvisionedDate());
			opticalSplitter.setName(invNode.getName());
			opticalSplitter.setObjectId(invNode.getObjectId());
			opticalSplitter.setVersionId(versionId);
			opticalSplitter.setSite(invNode.getSiteId());
			opticalSplitter.setType(invNode.getTypeId());
			opticalSplitter.setExchangeCode(invNode.getExchangeCode());
			opticalSplitter.setParentId(invNode.getParentId());
			opticalSplitter.setParentType(OspParentType.valueOfString(invNode.getParentType()));
			opticalSplitter.setCode(invNode.getCode());
			opticalSplitter.setCode2(invNode.getCode2());
			
			opticalSplitter= save(opticalSplitter);
		}
		return opticalSplitter;

	}

	public void deleteOpticalSplitter(InvOpticalSplitter invNode, String versionId) throws UcmdbException {

		OpticalSplitter opticalSplitter = null;

		if (invNode != null) {
			if (invNode.getId() != null) {
				opticalSplitter = loadById(invNode.getId());
			} else {
				throw new NoElementFoundException("Optical Splitter Node not found");
			}

			historyDeletedItemService.considerItem(opticalSplitter);
			warehouseHistoryTrackerService.considerItem(opticalSplitter);
			decomissionedItemService.considerDeleteNode(invNode, versionId);
			pointTemplateElementsService.deleteRelatedPointTemplateElements(opticalSplitter.getId());
			elementAdditionalInfoService.deleteElementAdditionalInfo(opticalSplitter, opticalSplitter.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(opticalSplitter.getVersionId(),
					opticalSplitter.getId());
			List<Odf> odfs = UcmdbServiceProvider.getInstance().getOdfService()
					.findAnyMatching(QOdf.odf.parentId.eq(invNode.getId()).and(QOdf.odf.versionId.eq(versionId)));
			for (Odf odf : odfs) {
				odf.setParentId(null);
				odf.setParentType(null);
				UcmdbServiceProvider.getInstance().getOdfService().save(odf);
			}
			delete(opticalSplitter);
			siteComponentService.saveSiteComponent(opticalSplitter, opticalSplitter.getVersionId());
			connectionAndPortsManager.deleteSubscriberConnectivity(opticalSplitter.getId(), versionId);
		}

	}

	
	public boolean opticalSplitterExist(String versionId, String name, String objectId) {
		return countAnyMatching(QOpticalSplitter.opticalSplitter.versionId.eq(versionId)
												.and(QOpticalSplitter.opticalSplitter.name.eq(name))
												.and(QOpticalSplitter.opticalSplitter.objectId.eq(objectId))) > 0;
				
	}
	
	public OpticalSplitter getOpticalSplitterByCode(String exchangeCode, String fdhCode, String versionId) throws UcmdbException{
		List<OpticalSplitter> list =  findAnyMatching(QOpticalSplitter.opticalSplitter.code.equalsIgnoreCase(fdhCode)
				.and(QOpticalSplitter.opticalSplitter.exchangeCode.equalsIgnoreCase(exchangeCode))
						.and(QOpticalSplitter.opticalSplitter.versionId.equalsIgnoreCase(versionId)));
		if(list != null && !list.isEmpty())
		{
			if(list.size() == 1)
				return list.get(0);
			if(list.size() > 1)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("error.osp.multiple_op_found", fdhCode, exchangeCode));
		}
		
		
		return null;
	}
	public OpticalSplitter createOpticalSplitterWithSpecifiedTemplate(OpticalSplitter opticalSplitter, InvPhysConfTemplate specifiedTemplate, String versionId) throws UcmdbException {
		
		if(opticalSplitter != null && versionId != null && opticalSplitter.getSite() != null && opticalSplitter.getNptView() != null && opticalSplitter.getObjectId() != null
		        && opticalSplitter.getName() != null)
		{
			
			Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(opticalSplitter.getSite());
					
			// test the object data
			testOpticalSplitter(opticalSplitter.getObjectId(), opticalSplitter.getName(), site, versionId);
			
			// Check the type
			OpticalSplitterType opticalSplitterType = opticalSplitterTypeService.loadById(opticalSplitter.getType());
			if(opticalSplitterType == null)
			{
				String type = opticalSplitter.getType() == null ? "" : opticalSplitter.getType();
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.osplitterType.undefined.osplitter", type, opticalSplitter.getObjectId()));
				e.setCat(Category.UNDEFINED_TYPE);
				throw e;
			}
			
			if(opticalSplitter.getExchangeCode() == null || opticalSplitter.getExchangeCode().trim().isEmpty())
				throw new UcmdbException(UcmdbI18nManager.getTextParam("error.exchange.mandatory", opticalSplitter.getNeType().toString(), opticalSplitter.getName()));
			
			if(opticalSplitter.getCode() == null || opticalSplitter.getCode().trim().isEmpty())
				throw new UcmdbException(UcmdbI18nManager.getTextParam("error.code.mandatory", opticalSplitter.getNeType().toString(), opticalSplitter.getName()));
			
			OpticalSplitter opticalSplitterView = new OpticalSplitter(getIdStatic(), versionId, opticalSplitterType.getId(), site.getId(), opticalSplitter.getName(),
			        opticalSplitter.getObjectId());
			opticalSplitterView.setExchangeCode(opticalSplitter.getExchangeCode());
			
			/*// add piece
			OpticalSplitterPiece opticalSplitterPiece = new OpticalSplitterPiece();
			opticalSplitterPiece.setId(getIdStatic());
			opticalSplitterPiece.setName(opticalSplitter.getName());
			opticalSplitterPiece.setObjectId(opticalSplitter.getObjectId());
			
			opticalSplitterPiece.setOpticalSplitter(opticalSplitterView);
			Set<OpticalSplitterPiece> pieces = new HashSet<OpticalSplitterPiece>();
			pieces.add(opticalSplitterPiece);
			opticalSplitterView.setPieces(pieces);
			*/
			OpticalSplitter opticalSplitterBean = opticalSplitterView;//new OpticalSplitter(versionId, opticalSplitterView.getId());
			opticalSplitterBean.setVersionId(versionId);
			opticalSplitterBean.setSite(site.getId());
			opticalSplitterBean.setType(opticalSplitterType.getId());
			if(opticalSplitter.getParentId() != null && !opticalSplitter.getParentId().isEmpty() && opticalSplitter.getParentType() != null)
			{
				opticalSplitterBean.setParentId(opticalSplitter.getParentId());
				opticalSplitterBean.setParentType(opticalSplitter.getParentType());
			}
			else
			{
				opticalSplitterBean.setParentId(null);
				opticalSplitterBean.setParentType(null);
			}
			opticalSplitterBean.setCode(opticalSplitter.getCode());
			opticalSplitterBean.setCode2(opticalSplitter.getCode2());
			opticalSplitterBean =save( opticalSplitterBean);
			/*
			VersionUpdateManager.getInstance().addNode(versionId, opticalSplitterBean.getNptView());
			VersionUpdateManager.getInstance().addNode(versionId, pieces.iterator().next());
			
			getAddPersister().addOpticalSplitter(opticalSplitterBean);
			*/
			InvNode invNode = new InvNode();
			//convert to inv node
			invNode.setId(getIdStatic());
			invNode.setVersionId(versionId);
			invNode.setSiteId(site.getId());
			invNode.setName(opticalSplitter.getName());
			invNode.setObjectId(opticalSplitter.getObjectId());
			
			UcmdbServiceProvider.getInstance().getPhysicalConfigurationService().loadConfigurationFromTemplate(invNode, specifiedTemplate);
			TelecomNodePhyInfoDTO phyInfoImpl = physicalConfigurationService
					.loadConfigurationFromTemplate(invNode, specifiedTemplate);
			UcmdbServiceProvider.getInstance().getPhysicalConfigurationService().saveCfg(phyInfoImpl, invNode, versionId);
			
			
			return opticalSplitterBean;
		}
		else
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.missing.fields"));
			e.setCat(Category.MISSING_DATA);
			throw e;
		}
		
	}

	public void testOpticalSplitter(String objectId, String name, Site aSite, String versionId) throws UcmdbException {
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.opticalSplitter.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(opticalSplitterExist(versionId,name, objectId))
		{
			message += UcmdbI18nManager.getText("exception.opticalSplitter.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += "Site Missing";
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if( UcmdbServiceProvider.getInstance().getSiteService().loadById(aSite.getId()) == null)
		{
			message +="Site Missing";
			cat = Category.MISSING_SITE;
			added = false;
		}
		
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.opticalSplitter.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(objectId != null && objectId.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.opticalSplitter.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
	}

	public void createFdh(String objectId, String siteId, String exchangeCode, String featureNbr, String type,
			String status, String code2, String user, String workOrderId, String cabinetType, String size,
			String g3eFid, String featureType, String sdoY, String sdoX, String governorate, String wilayat,
			String town, String jobState, String address, String address2, String versionId) throws UcmdbException{
			{
				InvOpticalSplitter opticalSplitter = new InvOpticalSplitter();
				OpticalSplitterType opModel= null;
				opticalSplitter.setObjectId(objectId);
				opticalSplitter.setName(objectId);
				opticalSplitter.setCode(featureNbr);
				
				if(type!=null) {
					
					 opModel = opticalSplitterTypeService.findByName(type) ;
					 
						 opticalSplitter.setType(opModel);
				
				}
				
				if(type==null || type.trim().isEmpty() || opModel==null) {
				
				
				// So model to be selected is the one with max number of boards <= number of splitters starting by sorting models by max boards in descending order.
				int numberOfSplitters = size != null ? Math.round(BeanConverter.toIntegerPrimitive(size) / 32) : 8;
				
				Map<String, String> opticalSplitterTypes = opticalSplitterTypeService.findAll().stream().filter(e -> e.getTypeModel() != null)
				        .collect(Collectors.toMap(OpticalSplitterType::getId, OpticalSplitterType::getTypeModel));
				
				List<EquipmentModel> equipmodels = UcmdbServiceProvider.getInstance().getEquipmentModelService()
						.findAnyMatching(QEquipmentModel.equipmentModel.nodeType.eq(PossibleNodeType.Optical_Splitter.name()))
						.stream()
				        .filter(e -> opticalSplitterTypes.containsValue(e.getDisplayName())).collect(Collectors.toList());
				//			List<ICabinetType> cabinets = new ArrayList<>();
				//			List<IShelf> shelves = new ArrayList<>();
				Map<String, Integer> shelfTypeMap = new HashMap<>();
				for (EquipmentModel model : equipmodels)
				{
					List<EquipmentModelCabinetType> equipModelCabinets=UcmdbServiceProvider.getInstance().getEquipmentModelCabinetTypeService()
							.findAnyMatching(QEquipmentModelCabinetType.equipmentModelCabinetType.equipmentModelId.eq(model.getId()));
					for (EquipmentModelCabinetType cabtype : equipModelCabinets)
					{
						List<ShelfType> shelfTypes=UcmdbServiceProvider.getInstance()
								.getShelfTypeService().findAnyMatching
								(QShelfType.shelfType.cabinetTypeId.eq(cabtype.getCabinetTypeId())
										.and(QShelfType.shelfType.cabinetTypeShelfTypeId.eq(cabtype.getId())));
						for (ShelfType shelftype : shelfTypes)
						{
							if(shelftype.getNumberOfSlot() != null && BeanConverter.toIntegerPrimitive(shelftype.getNumberOfSlot()) <= numberOfSplitters)
								shelfTypeMap.put(model.getDisplayName(), BeanConverter.toIntegerPrimitive(shelftype.getNumberOfSlot()));
						}
					}
				}
				String defaultModel = "Optical_Splitter_1:32_8";
				Entry<String, Integer> filteredshelf = shelfTypeMap.entrySet().stream().filter(entry -> entry.getKey().equals(defaultModel)).findFirst().orElse(null);
				if(filteredshelf == null)
					filteredshelf = shelfTypeMap.entrySet().stream().sorted(Collections.reverseOrder(Map.Entry.comparingByValue())).findFirst().orElse(null);
				
				//			for(ICabinetType cab : cabinets)
				//			{
				//				shelves.addAll(cab.getShlefts());
				//			}
				//			Comparator<IShelf> comparator = Comparator.comparing(
				//			        IShelf::getNumberOfSlot, (s1, s2) -> {
				//			        	
				//			             if(Integer.parseInt(s2) == Integer.parseInt(s1)) return 0; 
				//			             else  if(Integer.parseInt(s2) > Integer.parseInt(s1))return 1;
				//			             else
				//			            	 return -1;
				//			        });
				//			IShelf filteredshelf = shelves.stream().filter(e -> e.getNumberOfSlot() != null && Integer.parseInt(e.getNumberOfSlot()) <= Math.round(Integer.parseInt
				//					(size)/32)).sorted(comparator).findFirst().orElse(null);
				
				if(filteredshelf != null)
				{
					String modeltype = filteredshelf.getKey();
					Entry<String, String> map = opticalSplitterTypes.entrySet().stream().filter(e -> modeltype.equals(e.getValue())).findFirst().orElse(null);
					opModel = map != null ? opticalSplitterTypeService.loadById(map.getKey()) : null;
					opticalSplitter.setType(opModel);
				}
				
				}
				//			Collection<OpticalSplitterType> filteredSplitters = opticalSplitterTypes.stream().filter(s->s.getName().contains("1:32_") )/*&& s.getDefaultBoardType().getMotherBoardTypeBoardTypes() != null && s.getDefaultBoardType().getMotherBoardTypeBoardTypes().size() > 0)*/.collect(Collectors.toList());
				
				//			filteredSplitters.stream().sorted(Collections.reverseOrder(comparator));
				
				//			for (OpticalSplitterType opType : filteredSplitters)
				//			{
				//				int index = opType.getName().lastIndexOf("_");
				//				int fdhsize = Integer.parseInt(opType.getName().substring(index+1, opType.getName().length())) ;
				//				
				//					if(fdhsize <= numberOfSplitters)
				//					{
				//						opticalSplitter.setType(opType);
				//						finalSize = fdhsize;
				//						break;
				//					}
				//				
				//			}
				
				
//				LightSite site = getSiteByName(siteId , versionName);
				InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(siteId, versionId);
				opticalSplitter.setSiteId(site.getId());
				opticalSplitter.setInvSite(site);
				opticalSplitter.setSiteObjectId(siteId);
				
				
				opticalSplitter.setExchangeCode(exchangeCode);
				NetStatus fdhStatus = status != null && !status.isEmpty() ? UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status) : null;
				opticalSplitter.setNetStatus(fdhStatus.getId());
				opticalSplitter.setInvNetStatus(fdhStatus);
				opticalSplitter.setNetStatusName(fdhStatus.getName());
				opticalSplitter.setCode2(code2);
				// Passive Node = PassiveNode for new naming convention
				OpticalSplitter opticalSplitter_ = saveOpticalSplitter(opticalSplitter, versionId);
				//			opticalSplitter = getOpticalSplitterByCode(exchangeCode, featureNbr, versionName);
				
			try {
				UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().saveAdditionalInfo( user, opticalSplitter_.getID_NPT(), "FDH", workOrderId, ElementType.Optical_Splitter, g3eFid, featureType, cabinetType, sdoY, sdoX,
					        size != null ? size : "256", governorate, wilayat, town, jobState, address, address2,versionId);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				
			}
			
			
		
		
	}

	public void editFiberCabinet(String objectId, String passiveNode, String g3eFid, String featureType,
			String workOrderId, String cabinetType, String glat, String glong, String size, String governorate,
			String wilayat, String town, String jobState, String userName, String versionId) throws UcmdbException {
		InvOpticalSplitter opticalSplitter =UcmdbServiceProvider.getInstance().getInvOpticalSplitterService().findByObjectIdAndVersionId(objectId, versionId);
		if(opticalSplitter == null)
			throw new UcmdbException("FDH not found");
		
		opticalSplitter.setCode2(passiveNode);
		opticalSplitter.setChangedby(userName);
		saveOpticalSplitter(opticalSplitter,versionId);
		try {
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().
		saveAdditionalInfo(userName, opticalSplitter.getId(), "FDH", workOrderId, ElementType.Optical_Splitter, g3eFid, featureType, cabinetType, glat, glong, size, governorate,
		        wilayat, town, jobState, null, null,versionId);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
public void updateFdh(String name, String siteId, String exchangeCode, String featureNbr, String type, String code2,String cabinetType, String address, String address2,  String user,String versionId) throws UcmdbException{
		
		InvOpticalSplitter opticalSplitter = UcmdbServiceProvider.getInstance().getInvOpticalSplitterService().findByObjectIdAndVersionId(name, versionId);
		if(opticalSplitter == null)
			throw new UcmdbException("FDH not found");
		
		opticalSplitter.setName(name );
		opticalSplitter.setCode(featureNbr);
		opticalSplitter.setExchangeCode(exchangeCode);
		InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(siteId, versionId);
		opticalSplitter.setSiteId(site.getId());
		opticalSplitter.setInvSite(site);
		opticalSplitter.setSiteObjectId(siteId);
		
		opticalSplitter.setCode2(code2);
		opticalSplitter.setTypeId(opticalSplitterTypeService.findByName(type).getId());
		Map<String, String> additionalInfos = new HashMap<String, String>();
		additionalInfos.put("FDH_CABINET_TYPE", cabinetType);
		additionalInfos.put("ADDRESS", address);
		additionalInfos.put("ADDRESS_2", address2);
		UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().saveAdditionalInfoByElement( user, opticalSplitter.getId(), ElementType.Optical_Splitter, additionalInfos,versionId);
		saveOpticalSplitter(opticalSplitter, versionId);
	}
	
}
