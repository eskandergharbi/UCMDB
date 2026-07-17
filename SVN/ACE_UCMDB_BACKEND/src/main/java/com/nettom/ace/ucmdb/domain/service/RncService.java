package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FactoryOptions;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.RncType;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.NetworkElementConnection;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Role3GController;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.repository.version.RncRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.RncTypeService;
import com.nettom.ace.ucmdb.domain.service.network.threeg.SpusForRncService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class RncService extends NetworkElementService<Rnc, String, RncRepository> {
	
	@Autowired
	NetStatusService netStatusService;
	@Autowired
	SiteService siteService;
	@Autowired
	RncTypeService rncTypeService;
	@Autowired
	PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private Level1LinkService level1LinkService;
	@Autowired
	private LogicalConnectionService logicalConnectionService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private NetworkElementConnectionService networkElementConnectionService;
	@Autowired
	private RanLogicalInterfaceService ranLogicalInterfaceService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService; 
	@Autowired
	private SpusForRncService spusForRncService;
	
	
	@Transactional
	public Rnc saveRnc(InvRnc invRnc, String versionId,boolean csvImport) throws UcmdbException {
		Rnc rncBean = null;
		if(invRnc.getId() != null)
		{
			rncBean = loadById(invRnc.getId());
			if(rncBean == null)
			{
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "rnc"));
			}
		}
		else
		{
			rncBean = new Rnc(getIdStatic());
			invRnc.setId(rncBean.getId());
		}
		
		validateNameAndObjectId(invRnc,versionId);
		rncBean.setName(invRnc.getName());
		rncBean.setObjectId(invRnc.getObjectId());
		rncBean.setVersionId(versionId);
		netStatusService.setStatus(rncBean, invRnc.getInvNetStatus(), invRnc.getProvisionedDate());
		rncBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		
		boolean shouldRedimension = false;
		String currentSiteId = rncBean.getSite();
		Site currentSite = null;
		if (currentSiteId != null) {
			try {
				currentSite = versionService.getSite(versionId, currentSiteId);
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
		}

		Site newSite = null;
		if (invRnc.getSiteId() != null) {
			try {
				newSite = siteService.loadById(invRnc.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}
		
		if (newSite == null && invRnc.getId() != null) {
			newSite = currentSite;
			invRnc.setSiteId(currentSiteId);
		} else if (newSite == null) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
		
			RncType rncType = null;
			if(invRnc.getTypeId() != null)
				rncType = rncTypeService.loadById(invRnc.getTypeId());
			if(rncType == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.rncType.undefined.rnc", invRnc.getTypeName(), invRnc.getObjectId()));
			RncType existingType = null;
			if(rncBean != null && rncBean.getType() != null) {
				existingType = rncTypeService.loadById(rncBean.getType());
			}
			if(invRnc.getId() != null)
			physicalConfigurationService.removePhysicalConfiguration(invRnc, existingType, rncType);
			Boolean isTypeChanged = false;
			if(existingType == null || !existingType.getId().equals(rncType.getId())) {
				isTypeChanged = true;
			}
			if(!rncType.getId().equals(rncBean.getType()))
			{
				rncBean.setType(rncType.getId());
				
			}
			

			try {
				rncBean.setEthVCMapping(invRnc.getEthVCMapping());
			} catch (IllegalArgumentException e) {
				rncBean.setEthVCMapping(null);
			}
			
			try {
				rncBean.setExternalCode(
						rncBean.getExternalCode() == null ? rncBean.getExternalCode() : rncBean.getExternalCode());
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
			
			if (!invRnc.getName().equals(rncBean.getName())) {

				trafficManager.renameTrafficUnitForNode(rncBean.getID_NPT(), rncBean.getName(), invRnc.getName(), versionId, false);
				if (!csvImport)
					trafficManager.processAfterDimension(invRnc,versionId);
			}
			
			if (shouldRedimension && !csvImport) {
				Set<String> nodesModified = new HashSet<String>();
				nodesModified.add(rncBean.getID_NPT());
				/*
				 * result.addTraffic(trafficManager.redimensionNodes(nodesModified, versionId,
				 * result.getTrafficRows(), result.getTrafficRowsToDelete()));
				 * result.addTraffic(trafficManager.deleteTrafficRow(result.
				 * getTrafficRowsToDelete(), versionId));
				 * trafficManager.processAfterDimension(result, versionId);
				 */
			}
			
			rncBean.setSite(invRnc.getSiteId());
			rncBean.setOperator(invRnc.getOperatorId());
			siteService.updateSiteBean(rncBean,currentSite,newSite);
			rncBean= save(rncBean);
			if (isTypeChanged) {
				physicalConfigurationService.useTemplateAndSave(invRnc, versionId, rncType.getTypeModel(), rncType.getDefaultBoardType());
			}
			
			return rncBean;
		
	}
	
	@Transactional
	public void deleteRnc(InvRnc invRnc) throws UcmdbException {

		Rnc rnc = null;

		if (invRnc.getId() != null) {
			rnc = loadById(invRnc.getId());
			if (rnc == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "rnc"));
			}
		}
		if (rnc != null) {

			historyDeletedItemService.considerItem(rnc);
			warehouseHistoryTrackerService.considerItem(rnc);
			decomissionedItemService.considerDeleteNode(invRnc, rnc.getVersionId());

			Set<String> modifiedNodes = new HashSet<String>();
			modifiedNodes.add(rnc.getId());

			List<Level1Link> l1list = level1LinkService.getL1Link(rnc.getId(), rnc.getVersionId());

			// remove from network

			Iterator<Level1Link> l1iter = l1list.iterator();
			while (l1iter.hasNext()) {
				Level1Link l1 = (Level1Link) l1iter.next();
				if (l1 != null)
					level1LinkService.deleteL1Link(l1, rnc.getVersionId());
			}
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invRnc, rnc.getVersionId());//to be complete later (applyReRouting,findLinkForReRouting)
			deleteLogicalConnections(rnc, rnc.getVersionId());
			trafficManager.redimensionNodes(modifiedNodes, rnc.getVersionId());
			trafficManager.deleteTrafficRow(invRnc,rnc.getVersionId());
			trafficManager.processAfterDimension(invRnc,rnc.getVersionId());
			deleteParentRnc(rnc.getId(), rnc.getVersionId());
			circuitService.deleteNodeCircuitForNode(rnc.getId(), rnc.getVersionId(), rnc.getNeType());
			ipAddressingService.deleteIpNode(rnc.getID_NPT(), rnc.getVersionId());
			String id = rnc.getID_NPT();
			String versionId = rnc.getVersionId();
			
			NetworkElementConnection connection = networkElementConnectionService.findByVersionIdAndId(versionId, id);
			if (connection != null) {
			    networkElementConnectionService.deleteNetworkElementConnectionsBySourceId(versionId,connection.getSourceElement());

			}
			
			ranLogicalInterfaceService.deleteConnectedInterfaces(rnc.getId(), rnc.getVersionId(),rnc.getNeType());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(rnc.getId(), rnc.getVersionId(),rnc.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(rnc,rnc.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(rnc.getVersionId(),rnc.getId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(rnc.getID_NPT());
			delete(rnc);
			siteComponentService.saveSiteComponent(rnc, rnc.getVersionId());
			
		} else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}
	
	private void deleteLogicalConnections(Rnc rnc, String versionId) throws UcmdbException {
		logicalConnectionService.deleteLogicalConnections(versionId, rnc.getId());

	}

	private void deleteParentRnc(String rncId, String versionId) throws UcmdbException {
		UcmdbServiceProvider.getInstance().getNodeBService().removeNodeBParentNodes(rncId, versionId);
	}
	
	public void removeSgsnsForRnc(String sgsnId,String versionId){
		List<Rnc> rncs = findAnyMatching(QRnc.rnc.sgsn.eq(sgsnId).and(QRnc.rnc.versionId.eq(versionId)));
		if(rncs != null) {
			for(Rnc rnc :rncs) {
				rnc.setSgsn(null);
				save(rnc);
			}
		}
	}
	
	@Transactional
	public void saveDimensioningRnc(InvRnc invNode, String versionId) throws UcmdbException {
		
		Rnc rnc = null;
		if (invNode.getId() != null) {
			rnc = loadById(invNode.getId());
			if (rnc == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Rnc"));
			}
		}else {
			throw new NoElementFoundException(
					UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Rnc"));
		}
		validateInvRnc(invNode);  

		rnc.setMaxNbNodeb(invNode.getMaxNbNodeb() != null ? invNode.getMaxNbNodeb().longValue() : null);
		rnc.setMaxNbCells(invNode.getMaxNbCells() != null ? invNode.getMaxNbCells().longValue() : null);
		rnc.setMaxNbErlangs(invNode.getMaxNbErlangs() != null ? invNode.getMaxNbErlangs().floatValue() : null);
		rnc.setMaxNbSimUser(invNode.getMaxNbSimUser() != null ? invNode.getMaxNbSimUser().floatValue() : null);
		rnc.setMaxCsDLTrput(invNode.getMaxCsDLTrput() != null ? invNode.getMaxCsDLTrput().floatValue() : null);
		rnc.setMaxPsDLTrput(invNode.getMaxPsDLTrput() != null ? invNode.getMaxPsDLTrput().floatValue() : null);
		rnc.setMaxDLTrput(invNode.getMaxDLTrput() != null ? invNode.getMaxDLTrput().floatValue() : null);
		rnc.setMaxCsULTrput(invNode.getMaxCsULTrput() != null ? invNode.getMaxCsULTrput().floatValue() : null);
		rnc.setMaxPsULTrput(invNode.getMaxPsULTrput() != null ? invNode.getMaxPsULTrput().floatValue() : null);
		rnc.setMaxULTrput(invNode.getMaxULTrput() != null ? invNode.getMaxULTrput().floatValue() : null);
		rnc.setAvailableChannelElementsDownlink(invNode.getAvailableChanelEmentsDownLink() != null ? invNode.getAvailableChanelEmentsDownLink().intValue() : null);
		rnc.setAvailableChannelElementsUplink(invNode.getAvailableChanelEmentSupLink()!= null ? invNode.getAvailableChanelEmentSupLink().intValue() : null);
		rnc.setMaxIubPerLicense(invNode.getMaxIubPerLicense() != null ? invNode.getMaxIubPerLicense().floatValue() : null);
		rnc.setMaxIubTrputPerES(invNode.getMaxIubTrputPerES() != null ? invNode.getMaxIubTrputPerES().floatValue() : null);
		rnc.setMaxIubTrputPerMS(invNode.getMaxIubTrputPerMS() != null ? invNode.getMaxIubTrputPerMS().floatValue() : null);
		rnc = save(rnc);
		
		spusForRncService.save(invNode.getSpusForRncList(), rnc.getID_NPT());
		
	}
	private void validateInvRnc(InvRnc invNode) throws UcmdbException {
	    if (invNode.getMaxNbNodeb() != null && invNode.getMaxNbNodeb() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of NodeB"));
	    }
	    if (invNode.getMaxNbCells() != null && invNode.getMaxNbCells() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of Cells"));
	    }
	    if (invNode.getMaxNbErlangs() != null && invNode.getMaxNbErlangs() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of Erlangs"));
	    }
	    if (invNode.getMaxNbSimUser() != null && invNode.getMaxNbSimUser() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of Simultaneous Users"));
	    }
	    if (invNode.getMaxCsDLTrput() != null && invNode.getMaxCsDLTrput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max CS Downlink Throughput"));
	    }
	    if (invNode.getMaxPsDLTrput() != null && invNode.getMaxPsDLTrput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max PS Downlink Throughput"));
	    }
	    if (invNode.getMaxDLTrput() != null && invNode.getMaxDLTrput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Downlink Throughput"));
	    }
	    if (invNode.getMaxCsULTrput() != null && invNode.getMaxCsULTrput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max CS Uplink Throughput"));
	    }
	    if (invNode.getMaxPsULTrput() != null && invNode.getMaxPsULTrput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max PS Uplink Throughput"));
	    }
	    if (invNode.getMaxULTrput() != null && invNode.getMaxULTrput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Uplink Throughput"));
	    }
	    if (invNode.getAvailableChanelEmentsDownLink() != null && invNode.getAvailableChanelEmentsDownLink() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Available Channel Elements in Downlink"));
	    }
	    if (invNode.getAvailableChanelEmentSupLink() != null && invNode.getAvailableChanelEmentSupLink() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Available Channel Elements in Uplink"));
	    }
	    if (invNode.getMaxIubPerLicense() != null && invNode.getMaxIubPerLicense() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max IUB Throughput per License"));
	    }
	    if (invNode.getMaxIubTrputPerES() != null && invNode.getMaxIubTrputPerES() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max IUB Throughput per Extension Subtrack"));
	    }
	    if (invNode.getMaxIubTrputPerMS() != null && invNode.getMaxIubTrputPerMS() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max IUB Throughput per Main Subtrack"));
	    }
	}

	
	@Transactional
	public void saveNetworkingRnc(InvRnc invNode, String versionId) throws UcmdbException {
	    Rnc rnc = loadById(invNode.getId());
	    if (rnc == null) {
	        throw new NoElementFoundException(
	            UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Rnc"));
	    }

	    if (invNode.getOperatorId() != null) {
	        rnc.setOperator(invNode.getOperatorId());
	    }
	    
	    
    	Set<String> currentRncIds = invNode.getServingRnc().stream()
    	    .map(node -> node.getId())
    	    .collect(Collectors.toSet());

    	manageLogicalConnections(
    	    invNode,
    	    versionId,
    	    currentRncIds,
    	    PossibleNodeType.RNC,
    	    PossibleNodeType.RNC
    	);
	    
	    
	    	Set<String> currentMssMscIds = invNode.getServingMssMsc().stream()
	    	    .map(node -> node.getId())
	    	    .collect(Collectors.toSet());

	    	manageLogicalConnections(
	    	    invNode,
	    	    versionId,
	    	    currentMssMscIds,
	    	    PossibleNodeType.RNC,
	    	    PossibleNodeType.MSC
	    	);

	    	manageLogicalConnections(
	    	    invNode,
	    	    versionId,
	    	    currentMssMscIds,
	    	    PossibleNodeType.RNC,
	    	    PossibleNodeType.MSS
	    	);
	    
	    Set<String> currentMgwIds = invNode.getServingMgw().stream()
	    	    .map(mgw -> mgw.getId())
	    	    .collect(Collectors.toSet());
	    
	    manageLogicalConnections(
	        invNode,
	        versionId,
	        currentMgwIds,
	        PossibleNodeType.RNC,
	        PossibleNodeType.MGW
	    );
	    
	    Set<String> currentSgsnIds = invNode.getServingSgsn().stream()
	    	    .map(sgsn -> sgsn.getId())
	    	    .collect(Collectors.toSet());

	    	    manageLogicalConnections(
	    	        invNode,
	    	        versionId,
	    	        currentSgsnIds,
	    	        PossibleNodeType.RNC,
	    	        PossibleNodeType.SGSN
	    	    );

	    save(rnc);
	}
	
	public Rnc createRncFactory(InvRnc invRnc, String versionId, FactoryOptions option) throws UcmdbException {
		Rnc rncBean;
		switch (option)
		{
			case Role3GController:
				rncBean = createRnc(invRnc, versionId, new Role3GController());
				break;
			
			default:
				rncBean = createRnc(invRnc, versionId, new Rnc());
				UcmdbServiceProvider.getInstance().getPhysicalConfigurationService().useTemplateAndSave(invRnc, versionId, invRnc.getTypeModel());
				break;
		}
		return rncBean;
	}
	
	private Rnc createRnc(InvRnc invRnc, String versionId, Rnc rnc) throws UcmdbException {
		
		Rnc rncBean; 
		rnc.setId(getIdStatic());
		if(rnc instanceof Role3GController)
			rncBean = (Role3GController)rnc;		
		else
			rncBean =  rnc;
		rncBean.setVersionId(versionId);
		
		NetStatus netStatus = null;
		try {
			netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().loadById(invRnc.getId());
		} catch (Exception msg) {
			getLogger().error(msg.getMessage());
		}
		String error = UcmdbServiceProvider.getInstance().getVersionService().validateAndUpdateStatusInfos(rncBean.getNptView(),netStatus,null, false);

		String siteObjectId = (invRnc.getSiteId() != null) ? invRnc.getSiteId() : null;
		String id = invRnc.getObjectId();
		String name = invRnc.getName();
		String type = (invRnc.getType() != null) ? invRnc.getTypeId() : null;
		String operator = (invRnc.getOperator() != null) ? invRnc.getOperatorId() : null;
		
		Site site = UcmdbServiceProvider.getInstance().getVersionService().getSite(versionId, siteObjectId);
		testRnc(id, name, site, versionId);
		//rnc.setId(generateId());
		rncBean.setName(name);
		
		if(site.getNptView() != null)
		{
			rncBean.setSite(site.getNptView().getId());
			rncBean.setVersionId(site.getVersionId());
		}
		
 		 
		rncBean.setObjectId(id);
		rncBean.setExternalCode(rnc.getExternalCode() == null ? id : rnc.getExternalCode());
		
		RncType aRncTypeBean = UcmdbServiceProvider.getInstance().getRncTypeService().loadById(type);

		if(aRncTypeBean != null)
		{
			rnc.setType(aRncTypeBean.getdType());
		}
		else
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.rncType.undefined.rnc", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			
		}
		
		rnc.setOperator(operator);
		
		rncBean.setSite(site.getId());
		if(aRncTypeBean != null)
			rncBean.setRncType(aRncTypeBean.getdType());
		 save(rnc);
		
		return rncBean;
	}
	
	private void testRnc(String id, String name, Site aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.rnc.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		
		if(findByNameAndVersionId(name, versionId)!=null)
		{
			message = UcmdbI18nManager.getText("exception.rnc.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.RNC);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(UcmdbServiceProvider.getInstance().getVersionService().getSite(versionId,aSite.getID_NPT()) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.RNC);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.rnc.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.rnc.id.less.characters");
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
	
	
	public Rnc createRnc(String id, String name, String siteObjectId, String type, String mscname, String sgsnname, String operator, String ethVcMappingStr,
	          String versionId) throws UcmdbException {
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvRnc invNode = new InvRnc();

		invNode.setName(name);
		invNode.setObjectId(id);
		invNode.setVersionId(versionId);
		invNode.setEthVCMapping(VCMapping.valueOf(ethVcMappingStr));

		if (site.getNptView() != null) {
			invNode.setSiteId(site.getNptView().getId());
			invNode.setSiteObjectId(site.getNptView().getObjectId());
			invNode.setSiteName(site.getNptView().getName());
			invNode.setVersionId(site.getVersionId());
		}

		RncType mfsType = rncTypeService.findByName(type);

		if (mfsType != null) {
			invNode.setTypeCategory(mfsType.getTypeCategory());
			invNode.setTypeId(mfsType.getId());
		} else{
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.rncType.undefined.rnc", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			
			}

		return saveRnc(invNode, versionId, false);	
	}
	
}
