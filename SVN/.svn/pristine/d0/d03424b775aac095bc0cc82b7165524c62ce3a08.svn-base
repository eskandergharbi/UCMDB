package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.MgwType;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.Mgw;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.QVirtualMgw;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.VirtualMgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.domain.repository.version.MgwRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.MgwTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class MgwService extends NetworkElementService<Mgw, String, MgwRepository> {
	
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private VirtualMgwService virtualMgwService;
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
	private MgwTypeService mgwTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	
	@Transactional
	public Mgw saveMgw(InvMgw invMgw, String versionId, boolean csImport) throws UcmdbException {
		
		Mgw mgwBean = null;
		if (invMgw.getId() != null) {
			mgwBean = loadById(invMgw.getId());
			if (mgwBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "mgw"));
			}
		} else {
			mgwBean = new Mgw();
			mgwBean.setId(getIdStatic());
			invMgw.setId(mgwBean.getId());
		}
		validateNameAndObjectId(invMgw, versionId);
		mgwBean.setName(invMgw.getName());
		mgwBean.setObjectId(invMgw.getObjectId());
		mgwBean.setVersionId(versionId);
		mgwBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(mgwBean, invMgw.getInvNetStatus(), invMgw.getProvisionedDate());
		if(csImport){
			mgwBean.setSoftwareVersion(invMgw.getSoftwareVersion());
			mgwBean.setMgwBhca(invMgw.getMgwBhca());
			mgwBean.setSimCallsMgw(invMgw.getSimCallsMgw());
			mgwBean.setMaxNbErlangs(invMgw.getMaxNbErlangs());
			mgwBean.setSoftwareVersion(invMgw.getSoftwareVersion());
		}
		Site currentSite = versionService.getSite(versionId, invMgw.getSiteId());
		Site newSite = null;
		if (invMgw.getSiteId() != null && !invMgw.getSiteId().isEmpty())
			newSite = siteService.loadById(invMgw.getSiteId());
		
		Map<String, Object> data = new HashMap<>();
	    data.put("netStatus", invMgw.getInvNetStatus());
	    data.put("subNetStatus", invMgw.getSubNetStatus());
	    data.put("provisionedDate", invMgw.getProvisionedDate());
		versionService.checkAndUpdateStatusElementsOfFollowed(mgwBean.getNptView(), data);
		versionService.fillFromMap(mgwBean); //To be complete: fillFromMap
		
		if (newSite != null) {
			mgwBean.setSite(newSite.getId());
			mgwBean.setVersionId(newSite.getVersionId());
			
			MgwType mgwTypeBean = null;
			if (invMgw.getTypeId() != null)
				mgwTypeBean = mgwTypeService.loadById(invMgw.getTypeId());
			
			MgwType currentType = null;
			if (mgwBean.getType() != null) {
				currentType = mgwTypeService.loadById(mgwBean.getType());
			}
			 
			if (mgwTypeBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.mgwType.undefined.mgw",
						invMgw.getType().getName(), invMgw.getName()));
			}
			invMgw.setVersionId(versionId);
			physicalConfigurationService.removePhysicalConfiguration(invMgw, currentType, mgwTypeBean);
			Boolean isTypeChanged = false;
			if(currentType == null || !currentType.getId().equals(mgwTypeBean.getId())) {
				isTypeChanged = true;
			}
			if (!mgwTypeBean.equals(currentType)) {
				mgwBean.setType(mgwTypeBean.getId());
			}
			
			mgwBean.setType(mgwTypeBean.getId());
			siteService.updateSiteBean(mgwBean, currentSite, newSite);
			
			
			mgwBean= save(mgwBean);
			if(isTypeChanged)
			{
				physicalConfigurationService.useTemplateAndSave(invMgw, versionId, mgwTypeBean.getTypeModel(), mgwTypeBean.getDefaultBoardType());
			}
			return mgwBean;
		}
		return null;
	}
	@Transactional
	public void deleteMgw(InvMgw invMgw) throws UcmdbException {
		
		Mgw mgwBean = null;
		if (invMgw.getId() != null) {
			mgwBean = loadById(invMgw.getId());
			if (mgwBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "mgw"));
			}
		}
		
		if (mgwBean != null) {
			historyDeletedItemService.considerItem(mgwBean);
			warehouseHistoryTrackerService.considerItem(mgwBean);
			decomissionedItemService.considerDeleteNode(mgwBean, mgwBean.getVersionId());
			deleteMgwforVirtualMgw(mgwBean.getID_NPT());
			List<Level1Link> l1list = level1LinkService.getL1Link(mgwBean.getId(), mgwBean.getVersionId());
			Iterator<Level1Link> l1iter = l1list.iterator();
			while (l1iter.hasNext()) {
				Level1Link l1 = (Level1Link) l1iter.next();
				if (l1 != null)
					level1LinkService.deleteL1Link(l1, mgwBean.getVersionId());
			}
			ipAddressingService.deleteIpNode(mgwBean.getID_NPT(), mgwBean.getVersionId());
			circuitService.deleteNodeCircuitForNode(invMgw, invMgw.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invMgw, invMgw.getVersionId());
			logicalConnectionService.deleteLogicalConnections(mgwBean.getId(), mgwBean.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(mgwBean.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(mgwBean.getId(), mgwBean.getVersionId(),mgwBean.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(mgwBean,mgwBean.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(mgwBean.getVersionId(), mgwBean.getId());
			delete(mgwBean);
			siteComponentService.saveSiteComponent(mgwBean, mgwBean.getVersionId());
		}
		else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}

	private void deleteMgwforVirtualMgw(String nodeId) {
		List<VirtualMgw> virtualMgws = virtualMgwService.findAnyMatching(QVirtualMgw.virtualMgw.mgw.eq(nodeId));
		for (VirtualMgw virtualMgw : virtualMgws) {
			virtualMgw.setMgw(null);
			virtualMgwService.save(virtualMgw);
		}

	}
	
	@Transactional
	public void saveDimensioningMgw(InvMgw invNode, String versionId) throws UcmdbException {
		validateInvNode(invNode);
		Mgw mgw = null;
		if (invNode.getId() != null) {
			mgw = loadById(invNode.getId());
			if (mgw == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Mgw"));
			}
		} else {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Mgw"));
		}

		mgw.setMaxNbErlangs(invNode.getMaxNbErlangs() != null ? invNode.getMaxNbErlangs().floatValue() : null);
		mgw.setMgwBhca(invNode.getMgwBhca() != null ? invNode.getMgwBhca().intValue() : null);
		mgw.setSimCallsMgw(invNode.getSimCallsMgw() != null ? invNode.getSimCallsMgw().intValue() : null);
		
		save(mgw);
	}
	
	private void validateInvNode(InvMgw invNode) throws UcmdbException {
	    if (invNode.getMaxNbErlangs() != null && invNode.getMaxNbErlangs() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # Erlangs"));
	    }
	    if (invNode.getMgwBhca() != null && invNode.getMgwBhca() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "MGW BHCA"));
	    }
	    if (invNode.getSimCallsMgw() != null && invNode.getSimCallsMgw() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Simultaneous Calls per MGW"));
	    }
	}
	
	
	@Transactional
	public void saveNetworkingMgw(InvMgw invNode, String versionId) throws UcmdbException {
	    Mgw mgw = loadById(invNode.getId());
	    if (mgw == null) {
	        throw new NoElementFoundException(
	            UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Mgw"));
	    }
	    
	 	Set<String> currentMssIds = invNode.getServingMss().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentMssIds,PossibleNodeType.MGW, PossibleNodeType.MSS);
	    
    	Set<String> currentBscIds = invNode.getServingBsc().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentBscIds,PossibleNodeType.MGW, PossibleNodeType.BSC);

    	Set<String> currentRncIds = invNode.getServingRnc().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentRncIds,PossibleNodeType.MGW, PossibleNodeType.RNC);

    	Set<String> currentMgwIds = invNode.getServingMgw().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentMgwIds,PossibleNodeType.MGW, PossibleNodeType.MGW);

	    save(mgw);
	}
	public Mgw createMgw(String id, String name, String siteObjectId, String type, String versionId)throws UcmdbException{
		try {
			Site site = UcmdbServiceProvider.getInstance().getSiteService()
					.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
					.findFirst().orElse(null);
			if (site == null)
				site = new Site(0, 0);

			InvMgw invNode = new InvMgw();

			invNode.setName(name);
			invNode.setObjectId(id);
			invNode.setVersionId(versionId);

			if (site.getNptView() != null) {
				invNode.setSiteId(site.getNptView().getId());
				invNode.setSiteObjectId(site.getNptView().getObjectId());
				invNode.setSiteName(site.getNptView().getName());
				invNode.setVersionId(site.getVersionId());
			}

			MgwType nodeType = mgwTypeService.findMgwTypeByName(type);

			if (nodeType != null) {
				invNode.setTypeCategory(nodeType.getTypeCategory());
				invNode.setTypeId(nodeType.getId());
			} else {
				UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.mgwType.undefined.mgw", invNode.getName(), invNode.getObjectId()));
				e.setCat(Category.UNDEFINED_TYPE);
				throw e;
			}

			return saveMgw(invNode, versionId, false);
		} catch (Exception e) {
			throw new UcmdbException(e.getMessage());
		}
	}
	
}
