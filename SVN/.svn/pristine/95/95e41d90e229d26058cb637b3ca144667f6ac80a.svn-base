package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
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
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.SgsnType;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.QSgsn;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Sgsn;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.repository.version.SgsnRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.SgsnTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;


@Service
public class SgsnService extends NetworkElementService<Sgsn, String, SgsnRepository> {
	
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
	private IpAddressingService ipAddressingService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private LogicalConnectionService logicalConnectionService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private SgsnTypeService sgsnTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	
	
	public List<Sgsn> findSgsnByVersionId(String versionId){
		return getRepository().findSgsnByVersionId(versionId);
	}
	@Transactional
	public void deleteSgsn(InvSgsn invSgsn) throws UcmdbException {
		
		Sgsn sgsn = null;
		if(invSgsn.getId() != null)
		{
			sgsn = loadById(invSgsn.getId());
			if(sgsn == null)
			{
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "sgsn"));
			}
		}
		if (sgsn != null) {
			
			historyDeletedItemService.considerItem(sgsn);
			warehouseHistoryTrackerService.considerItem(sgsn);
			decomissionedItemService.considerDeleteNode(invSgsn, sgsn.getVersionId());
			
			List<Level1Link> l1list = level1LinkService.getL1Link(sgsn.getId(), sgsn.getVersionId());
			// remove from network
			Iterator<Level1Link> l1iter = l1list.iterator();
			while (l1iter.hasNext()) {
				Level1Link l1 = (Level1Link) l1iter.next();
				if (l1 != null)
					level1LinkService.deleteL1Link(l1, sgsn.getVersionId());
			}
			
			deleteSgsnforBscsAndRncsAndPcuCards(sgsn.getId(),sgsn.getVersionId());
			ipAddressingService.deleteIpNode(sgsn.getID_NPT(), sgsn.getVersionId());
			circuitService.deleteNodeCircuitForNode(sgsn.getId(), sgsn.getVersionId(), sgsn.getNeType());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invSgsn, invSgsn.getVersionId());
			logicalConnectionService.deleteLogicalConnections(sgsn.getVersionId(), sgsn.getId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(sgsn.getID_NPT());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(sgsn.getId(), sgsn.getVersionId(),sgsn.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(sgsn,sgsn.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(sgsn.getVersionId(),sgsn.getId());
			
			delete(sgsn);
			
			siteComponentService.saveSiteComponent(sgsn, sgsn.getVersionId());
			
		} else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}
	
	private void deleteSgsnforBscsAndRncsAndPcuCards(String sgsnId, String versionId) {
		versionService.removeBscsAndRncsAndPcuCards(sgsnId, versionId);
	}
	
	@Transactional
	public Sgsn saveSgsn(InvSgsn invSgsn, String versionId) throws UcmdbException {
		
		Sgsn sgsn = null;
		if (invSgsn.getId() != null) {
			sgsn = loadById(invSgsn.getId());
			if (sgsn == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Sgsn"));
			}
		} else {
			sgsn = new Sgsn(getIdStatic());
			invSgsn.setId(sgsn.getId());
		}

		validateNameAndObjectId(invSgsn, versionId);
		sgsn.setName(invSgsn.getName());
		sgsn.setObjectId(invSgsn.getObjectId());
		sgsn.setVersionId(versionId);
		netStatusService.setStatus(sgsn, invSgsn.getInvNetStatus(), invSgsn.getProvisionedDate());
		sgsn.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());

		Site site = null;
		if (invSgsn.getSiteId() != null) {
			try {
				site = siteService.loadById(invSgsn.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}

		if (site != null) {
			SgsnType sgsnTypeBean = null;
			if (invSgsn.getTypeId() != null)
				sgsnTypeBean = sgsnTypeService.loadById(invSgsn.getTypeId());
			if (sgsnTypeBean == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.sgsnType.undefined.sgsn",invSgsn.getTypeName(), invSgsn.getObjectId()));
			SgsnType existingType = null;
			if (sgsn != null && sgsn.getType() != null) {
				existingType = sgsnTypeService.loadById(sgsn.getType());
			}
			if (invSgsn.getId() != null)
				physicalConfigurationService.removePhysicalConfiguration(invSgsn, existingType, sgsnTypeBean);
			Boolean isTypeChanged = false;
			if(existingType == null || !existingType.getId().equals(sgsnTypeBean.getId())) {
				isTypeChanged = true;
			}
			if (!sgsnTypeBean.getId().equals(sgsn.getType())) {
				sgsn.setType(sgsnTypeBean.getId());
			}
			sgsn.setSite(invSgsn.getSiteId());
			sgsn.setVersionId(versionId);
			sgsn= save(sgsn);
			if (isTypeChanged) {
				physicalConfigurationService.useTemplateAndSave(invSgsn, versionId, sgsnTypeBean.getTypeModel(), sgsnTypeBean.getDefaultBoardType());
			}
			return sgsn;
		}
		return null;
	}
	
	public void deleteParentGGSN(String ggsnId, String versionId) {
		
		List<Sgsn> sgsns = findAnyMatching(QSgsn.sgsn.ggsn.eq(ggsnId).and(QSgsn.sgsn.versionId.eq(versionId)));
		for(Sgsn sgsn :sgsns) {
			sgsn.setGgsn(null);
			save(sgsn);
		}
	}
	
	@Transactional
	public void saveDimensioningSgsn(InvSgsn invNode, String versionId) throws UcmdbException {
		validateInvNode(invNode);
		Sgsn sgsn = null;
		if (invNode.getId() != null) {
			sgsn = loadById(invNode.getId());
			if (sgsn == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Sgsn"));
			}
		} else {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Sgsn"));
		}
		
		//save dimensioning.
		sgsn.setMaxThroughput(invNode.getMaxThroughput() != null ? invNode.getMaxThroughput().floatValue() : null);
		sgsn.setMaxNbOfBscs(invNode.getMaxNbOfBscs() != null ? invNode.getMaxNbOfBscs().intValue() : null);
		sgsn.setMaxNbOfRncs(invNode.getMaxNbOfRncs() != null ? invNode.getMaxNbOfRncs().intValue() : null);
		sgsn.setMaxAttachedSubscribers(invNode.getMaxAttachedSubscribers() != null ? invNode.getMaxAttachedSubscribers().intValue() : null);
		sgsn.setMaxPagCapacity(invNode.getMaxPagCapacity() != null ? invNode.getMaxPagCapacity().intValue() : null);

		//save 2G dimensioning.
		sgsn.setMaxNb2gCells(invNode.getMaxNb2gCells() != null ? invNode.getMaxNb2gCells().intValue() : null);
		sgsn.setMaxNbTrxs(invNode.getMaxNbTrxs() != null ? invNode.getMaxNbTrxs().intValue() : null);
		sgsn.setMaxNb2gPsSubscribers(invNode.getMaxNb2gPsSubscribers() != null ? invNode.getMaxNb2gPsSubscribers().intValue() : null);
		sgsn.setMaxNb2gThroughput(invNode.getMaxNb2gThroughput() != null ? invNode.getMaxNb2gThroughput().floatValue() : null);
		sgsn.setMaxNbBcchSdcch(invNode.getMaxNbBcchSdcch() != null ? invNode.getMaxNbBcchSdcch().intValue() : null);
		sgsn.setMaxNbAssignedPdch(invNode.getMaxNbAssignedPdch() != null ? invNode.getMaxNbAssignedPdch().intValue() : null);
		sgsn.setMaxNbCells4each2GRA(invNode.getMaxNbCells4each2GRA() != null ? invNode.getMaxNbCells4each2GRA().longValue() : null);
		sgsn.setMaxNbTrx4eachRA(invNode.getMaxNbTrx4eachRA() != null ? invNode.getMaxNbTrx4eachRA().longValue() : null);
		sgsn.setMaxNbPsSubscribers4each2GRA(invNode.getMaxNbPsSubscribers4each2GRA() != null ? invNode.getMaxNbPsSubscribers4each2GRA().longValue() : null);
		sgsn.setMaxTrputKbps4each2GRA(invNode.getMaxTrputKbps4each2GRA() != null ? invNode.getMaxTrputKbps4each2GRA().floatValue() : null);
		sgsn.setMaxNbBcchSdcch4eachRA(invNode.getMaxNbBcchSdcch4eachRA() != null ? invNode.getMaxNbBcchSdcch4eachRA().longValue() : null);
		sgsn.setMaxNbAssignedPdch4eachRA(invNode.getMaxNbAssignedPdch4eachRA() != null ? invNode.getMaxNbAssignedPdch4eachRA().longValue() : null);
		
		//save 3G dimensioning
		sgsn.setMaxNb3gCells(invNode.getMaxNb3gCells() != null ? invNode.getMaxNb3gCells().intValue() : null);
		sgsn.setMaxNb3gPsSubscribers(invNode.getMaxNb3gPsSubscribers() != null ? invNode.getMaxNb3gPsSubscribers().intValue() : null);
		sgsn.setMaxNb3gThroughput(invNode.getMaxNb3gThroughput() != null ? invNode.getMaxNb3gThroughput().floatValue() : null);
		sgsn.setMaxNbCells4each3GRA(invNode.getMaxNbCells4each3GRA() != null ? invNode.getMaxNbCells4each3GRA().longValue() : null);
		sgsn.setMaxNbPsSubscribers4each3GRA(invNode.getMaxNbPsSubscribers4each3GRA() != null ? invNode.getMaxNbPsSubscribers4each3GRA().longValue() : null);
		sgsn.setMaxTrputKbps4each3GRA(invNode.getMaxTrputKbps4each3GRA() != null ? invNode.getMaxTrputKbps4each3GRA().floatValue() : null);
		
	    save(sgsn);
	}
	
	private void validateInvNode(InvSgsn invNode) throws UcmdbException {
	    
		if (invNode.getMaxThroughput() != null && invNode.getMaxThroughput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Throughput"));
	    }
	    if (invNode.getMaxNbOfBscs() != null && invNode.getMaxNbOfBscs() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of BSCs"));
	    }
	    if (invNode.getMaxNbOfRncs() != null && invNode.getMaxNbOfRncs() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of RNCs"));
	    }
	    if (invNode.getMaxAttachedSubscribers() != null && invNode.getMaxAttachedSubscribers() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max number of attached Subscribers"));
	    }
	    if (invNode.getMaxPagCapacity() != null && invNode.getMaxPagCapacity() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Paging Capacity"));
	    }
	    
	    //2g
	    if (invNode.getMaxNb2gCells() != null && invNode.getMaxNb2gCells() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of 2G Cells"));
	    }
	    if (invNode.getMaxNbTrxs() != null && invNode.getMaxNbTrxs() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of TRXs"));
	    }
	    if (invNode.getMaxNb2gPsSubscribers() != null && invNode.getMaxNb2gPsSubscribers() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of 2G PS Subscribers"));
	    }
	    if (invNode.getMaxNb2gThroughput() != null && invNode.getMaxNb2gThroughput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # 2G Throughput"));
	    }
	    if (invNode.getMaxNbBcchSdcch() != null && invNode.getMaxNbBcchSdcch() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of BCCH/SDCCH"));
	    }
	    if (invNode.getMaxNbAssignedPdch() != null && invNode.getMaxNbAssignedPdch() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # Assigned PDCH"));
	    }
	    if (invNode.getMaxNbCells4each2GRA() != null && invNode.getMaxNbCells4each2GRA() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of 2G Cells for each Routing Area"));
	    }
	    if (invNode.getMaxNbTrx4eachRA() != null && invNode.getMaxNbTrx4eachRA() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of TRXs for each Routing Area"));
	    }
	    if (invNode.getMaxNbPsSubscribers4each2GRA() != null && invNode.getMaxNbPsSubscribers4each2GRA() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of 2G PS Subscribers for each Routing Area"));
	    }
	    if (invNode.getMaxTrputKbps4each2GRA() != null && invNode.getMaxTrputKbps4each2GRA() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of 2G Throughput for each Routing Area"));
	    }
	    if (invNode.getMaxNbBcchSdcch4eachRA() != null && invNode.getMaxNbBcchSdcch4eachRA() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of BCCH/SDCCH for each Routing Area"));
	    }
	    if (invNode.getMaxNbAssignedPdch4eachRA() != null && invNode.getMaxNbAssignedPdch4eachRA() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # Assigned PDCH for each Routing Area"));
	    }
	    
	    //3g
	    if (invNode.getMaxNb3gCells() != null && invNode.getMaxNb3gCells() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of 3G Cells"));
	    }
	    if (invNode.getMaxNb3gPsSubscribers() != null && invNode.getMaxNb3gPsSubscribers() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of 3G PS Subscribers"));
	    }
	    if (invNode.getMaxNb3gThroughput() != null && invNode.getMaxNb3gThroughput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of 3G Throughput"));
	    }
	    if (invNode.getMaxNbCells4each3GRA() != null && invNode.getMaxNbCells4each3GRA() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of Cells for each 3G Routing Area"));
	    }
	    if (invNode.getMaxNbPsSubscribers4each3GRA() != null && invNode.getMaxNbPsSubscribers4each3GRA() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of 3G PS Subscribers for each Routing Area"));
	    }
	    if (invNode.getMaxTrputKbps4each3GRA() != null && invNode.getMaxTrputKbps4each3GRA() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "\"Max # of 3G Throughput in Kbps for each 3G Routing Area"));
	    }
	}

	@Transactional
	public void saveNetworkingSgsn(InvSgsn invNode, String versionId) throws UcmdbException {
	    Sgsn sgsn = loadById(invNode.getId());
	    if (sgsn == null) {
	        throw new NoElementFoundException(
	            UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Sgsn"));
	    }
	    
	    Set<String> current2GLacIds = invNode.getServing2GLac().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,current2GLacIds,PossibleNodeType.SGSN,PossibleNodeType.GSM_LAC);
    	
	    Set<String> current3GLacIds = invNode.getServing3GLac().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,current3GLacIds,PossibleNodeType.SGSN,PossibleNodeType.UMTS_LAC);
	    
    	Set<String> currentHlrHssIds = invNode.getServingHlrHss().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentHlrHssIds,PossibleNodeType.SGSN, PossibleNodeType.HLR);
	    manageLogicalConnections(invNode,versionId,currentHlrHssIds,PossibleNodeType.SGSN,PossibleNodeType.HSS);

    	Set<String> currentGgsnIds = invNode.getServingGgsn().stream().map(node -> node.getId()).collect(Collectors.toSet());
    	manageLogicalConnections( invNode,versionId,currentGgsnIds,PossibleNodeType.SGSN,PossibleNodeType.GGSN);
    	
    	Set<String> currentSgwIds = invNode.getConnectedSgw().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentSgwIds,PossibleNodeType.SGSN,PossibleNodeType.SGW);
    	    
    	Set<String> currentSgsnIds = invNode.getConnectedSgsn().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentSgsnIds,PossibleNodeType.SGSN,PossibleNodeType.SGSN);
    	
    	Set<String> currentMmeIds = invNode.getConnectedMme().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentMmeIds,PossibleNodeType.SGSN,PossibleNodeType.MME);
    	
    	Set<String> currentMscMssIds = invNode.getConnectedMscMss().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentMscMssIds,PossibleNodeType.SGSN, PossibleNodeType.MSC);
	    manageLogicalConnections(invNode,versionId,currentMscMssIds,PossibleNodeType.SGSN,PossibleNodeType.MSS);

    	Set<String> currentBscIds = invNode.getServedBsc().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentBscIds,PossibleNodeType.SGSN, PossibleNodeType.BSC);

    	Set<String> currentRncIds = invNode.getServedRnc().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentRncIds,PossibleNodeType.SGSN, PossibleNodeType.RNC);

	    save(sgsn);
	}

	public void testSGSN(String id, String name, Site aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.sgsn.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		Sgsn existeSgsn = null;
		Site existeSite = UcmdbServiceProvider.getInstance().getSiteService().loadById(aSite.getID_NPT());
		existeSgsn = null;
		try {
			existeSgsn = findByObjectIdAndVersionId(id, versionId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if(existeSgsn != null)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.sgsn.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(existeSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.SGSN);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.sgsn.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.sgsn.id.less.characters");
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
	
	public Sgsn createSgsn(String id, String name, String siteObjectId, String type, String ggsnName, String versionId) throws UcmdbException {
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvSgsn invNode = new InvSgsn();

		invNode.setName(name);
		invNode.setObjectId(id);
		invNode.setVersionId(versionId);

		if (site.getNptView() != null) {
			invNode.setSiteId(site.getNptView().getId());
			invNode.setSiteObjectId(site.getNptView().getObjectId());
			invNode.setSiteName(site.getNptView().getName());
			invNode.setVersionId(site.getVersionId());
		}

		SgsnType nodeType = sgsnTypeService.findByName(type);

		if (nodeType != null) {
			invNode.setTypeCategory(nodeType.getTypeCategory());
			invNode.setTypeId(nodeType.getId());
		} else{
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.sgsnType.undefined.sgsn", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			
			}

		return saveSgsn(invNode, versionId);	
	}
	
	
}
