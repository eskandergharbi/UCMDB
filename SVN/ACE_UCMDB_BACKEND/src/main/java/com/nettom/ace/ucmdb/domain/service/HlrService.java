package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.HlrType;
import com.nettom.ace.ucmdb.domain.model.network.Hlr;
import com.nettom.ace.ucmdb.domain.model.network.QHlr;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.domain.repository.version.HlrRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.HlrTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class HlrService extends NetworkElementService<Hlr, String, HlrRepository> {
	
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private LogicalConnectionService logicalConnectionService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private HlrTypeService hlrTypeService;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private MscService mscService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	
	
	@Transactional
	public void saveHlr(InvHlr invHlr, String versionId,boolean csImport) throws UcmdbException {
		
		Hlr oldHlr = null;
		if (invHlr.getId() != null) {
			oldHlr = loadById(invHlr.getId());
			if (oldHlr == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "hlr"));
			}
		} else {
			oldHlr = new Hlr();
			oldHlr.setId(getIdStatic());
		}
		
		validateNameAndObjectId(invHlr, versionId);
		oldHlr.setName(invHlr.getName());
		oldHlr.setObjectId(invHlr.getObjectId());
		oldHlr.setVersionId(versionId);
		oldHlr.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(oldHlr, invHlr.getInvNetStatus(), invHlr.getProvisionedDate());
		Site currentSite = versionService.getSite(versionId, oldHlr.getSite());
		Site newSite = null;
		if (invHlr.getSiteId() != null && !invHlr.getSiteId().isEmpty())
			newSite = siteService.loadById(invHlr.getSiteId());
		if (newSite != null) {
			oldHlr.setSite(newSite.getId());
			oldHlr.setVersionId(newSite.getVersionId());
		}
		
		versionService.fillFromMap(oldHlr); //To be complete: fillFromMap
		Map<String, Object> data = new HashMap<>();
	    data.put("netStatus", invHlr.getInvNetStatus());
	    data.put("subNetStatus", invHlr.getSubNetStatus());
	    data.put("provisionedDate", invHlr.getProvisionedDate());
		versionService.checkAndUpdateStatusElementsOfFollowed(oldHlr.getNptView(), data);
		if(newSite != null) {
			HlrType hlrTypeBean = null;
			if (invHlr.getTypeId() != null)
				hlrTypeBean = hlrTypeService.loadById(invHlr.getTypeId());
			

			if (hlrTypeBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.hlrType.undefined.hlr",
						invHlr.getType().getName(), invHlr.getName()));
			}
			
			oldHlr.setType(hlrTypeBean.getId());
			String errorMessage = "";
			try {
				validateAndCorrectHlrValuesBasedOnCatalog(oldHlr);
			} catch (UcmdbWarning e) {
				errorMessage += e.getMessage();
			}
			
			if (errorMessage.length() > 0) {
				/*
				 * NptException exception = new NptException(errorMessage);
				 * if(errorMessage.length() > 0)
				 * exception.setCat(Category.WRONG_DIMENSION_VALUE); else exception.setCat(cat);
				 * throw exception;
				 */
			}
			
			oldHlr.setSite(invHlr.getSiteId());
			oldHlr.setVersionId(versionId);
			oldHlr.setHlrType(hlrTypeBean.getId());
			siteService.updateSiteBean(oldHlr, currentSite, newSite);
			invHlr.setId(oldHlr.getId());
			save(oldHlr);
		}
	}
	@Transactional
	public void deleteHlr(InvHlr invHlr) throws UcmdbException {
		
		Hlr hlrBean = null;
		if(invHlr.getId() != null)
		{
			hlrBean = loadById(invHlr.getId());
			if(hlrBean == null)
			{
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "hlr"));
			}
		}
		if(hlrBean != null) {
			historyDeletedItemService.considerItem(hlrBean);
			warehouseHistoryTrackerService.considerItem(hlrBean);
			decomissionedItemService.considerDeleteNode(invHlr, invHlr.getVersionId());
			ipAddressingService.deleteIpNode(hlrBean.getId(), hlrBean.getVersionId());
			circuitService.deleteNodeCircuitForNode(invHlr, invHlr.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invHlr, invHlr.getVersionId());
			try {
				deleteById(hlrBean.getId());
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
			pointTemplateElementsService.deleteRelatedPointTemplateElements(hlrBean.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(hlrBean.getId(), hlrBean.getVersionId(),hlrBean.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(hlrBean,hlrBean.getVersionId());
			logicalConnectionService.deleteLogicalConnections(hlrBean.getId(), hlrBean.getVersionId());
			versionService.removeNode(hlrBean.getVersionId(), hlrBean);
			delete(hlrBean);
			siteComponentService.saveSiteComponent(hlrBean, hlrBean.getVersionId());
		}else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
		
	}
	
	
	private void validateAndCorrectHlrValuesBasedOnCatalog(Hlr hlrBean) throws UcmdbWarning {
		
		hlrTypeService.validateAndCorrectHlrValuesBasedOnCatalog(hlrBean);
	}
	
	@Transactional
	public void saveDimensioningHlr(InvHlr invNode, String versionId) throws UcmdbException {
		validateInvNode(invNode);
		Hlr hlr = null;
		if (invNode.getId() != null) {
			hlr = loadById(invNode.getId());
			if (hlr == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Hlr"));
			}
		} else {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Hlr"));
		}

		hlr.setMaxNbSubscribers(invNode.getMaxNbSubscribers() != null ? invNode.getMaxNbSubscribers().intValue() : null);
		save(hlr);
	}
	
	private void validateInvNode(InvHlr invNode) throws UcmdbException {
	    if (invNode.getMaxNbSubscribers() != null && invNode.getMaxNbSubscribers() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # Subscribers"));
	    }
	}
	
	@Transactional
	public void saveNetworkingHlr(InvHlr invNode, String versionId) throws UcmdbException {
	    Hlr hlr = loadById(invNode.getId());
	    if (hlr == null) {
	        throw new NoElementFoundException(
	            UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Hlr"));
	    }

    	Set<String> currentGgsnIds = invNode.getServedGgsn().stream().map(node -> node.getId()).collect(Collectors.toSet());
    	manageLogicalConnections( invNode,versionId,currentGgsnIds,PossibleNodeType.HLR,PossibleNodeType.GGSN);
    	
    	    
    	Set<String> currentSgsnIds = invNode.getServedSgsn().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentSgsnIds,PossibleNodeType.HLR,PossibleNodeType.SGSN);
    	
    	Set<String> currentMscMssIds = invNode.getServedMssMsc().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentMscMssIds,PossibleNodeType.HLR, PossibleNodeType.MSC);
	    manageLogicalConnections(invNode,versionId,currentMscMssIds,PossibleNodeType.HLR,PossibleNodeType.MSS);

	    save(hlr);
	}
	
	public boolean hlrExist(String versionId, String name, String id) {
	    return !findAnyMatching(
	        QHlr.hlr.versionId.eq(versionId)
	            .and(
	                QHlr.hlr.name.eq(name)
	                    .or(QHlr.hlr.objectId.eq(id))
	            )
	    ).isEmpty();
	}
	
}
