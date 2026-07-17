package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.HssType;
import com.nettom.ace.ucmdb.domain.model.network.Hss;
import com.nettom.ace.ucmdb.domain.model.network.QHss;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHss;
import com.nettom.ace.ucmdb.domain.repository.version.HssRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.HssTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class HssService extends NetworkElementService<Hss, String, HssRepository> {
	
	@Autowired
	private SiteComponentService siteComponentService;
	
	@Autowired
	private LogicalConnectionService logicalConnectionService;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetStatusService netStatusService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private HssTypeService hssTypeService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private MscService mscService;
	
	@Transactional
	public void saveHss(InvHss invHss, String versionId,boolean csvImport) throws UcmdbException {
		
		Hss oldHss = null;
		if (invHss.getId() != null) {
			oldHss = loadById(invHss.getId());
			if (oldHss == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "hss"));
			}
		} else {
			oldHss = new Hss();
			oldHss.setId(getIdStatic());
		}
		
		validateNameAndObjectId(invHss, versionId);
		oldHss.setName(invHss.getName());
		oldHss.setObjectId(invHss.getObjectId());
		oldHss.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(oldHss, invHss.getInvNetStatus(), invHss.getProvisionedDate());
		NetStatus netStatus = null;
//		try {
//			netStatus = netStatusService.loadById(oldHss.getId());
//		} catch (Exception msg) {
//			getLogger().error(msg.getMessage());
//		}
//		String errorBuffer = validateAndUpdateStatusInfos(oldHss.getNptView(), netStatus, csvImport);
		Site currentSite = versionService.getSite(versionId, oldHss.getSite());
		Site newSite = null;
		if (invHss.getSiteId() != null && !invHss.getSiteId().isEmpty())
			newSite = siteService.loadById(invHss.getSiteId());
		if (newSite != null) {
			oldHss.setSite(newSite.getId());
			oldHss.setVersionId(newSite.getVersionId());
		}
		
		if(newSite != null) {
			HssType hssTypeBean = null;
			if (invHss.getTypeId() != null)
				hssTypeBean = hssTypeService.loadById(invHss.getTypeId());
			
			/*
			 * HssType currentType = null; if (oldHss.getType() != null) { currentType =
			 * hssTypeService.loadById(oldHss.getType()); }
			 */
			if (hssTypeBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.hssType.undefined.hss",
						invHss.getType().getName(), invHss.getName()));
			}
			
			
			oldHss.setType(hssTypeBean.getId());
			String errorMessage = "";
			try {
				validateAndCorrectHssValuesBasedOnCatalog(oldHss);
			} catch (UcmdbWarning e) {
				errorMessage += e.getMessage();
			}
			
//			if (errorBuffer.length() > 0 || errorMessage.length() > 0) {

				/*
				 * NptException exception = new NptException(errorBuffer + errorMessage +
				 * oammessage); if (errorMessage.length() > 0)
				 * exception.setCat(Category.WRONG_DIMENSION_VALUE); else if
				 * (oammessage.length() > 0) exception.setCat(cat); else
				 * exception.setCat(Category.UNKNOWN_CATEGORY); throw exception;
				 */
//			}
			
			oldHss.setSite(invHss.getSiteId());
			oldHss.setVersionId(versionId);
			oldHss.setHssType(hssTypeBean.getId());
			siteService.updateSiteBean(oldHss, currentSite, newSite);
			save(oldHss);
		}
	}
	
	public void validateAndCorrectHssValuesBasedOnCatalog(Hss hssBean) throws UcmdbException, UcmdbWarning {
		
		hssTypeService.validateAndCorrectHssValuesBasedOnCatalog(hssBean);
	}
	
	public String validateAndUpdateStatusInfos(Followed serverInstance, NetStatus netStatus, boolean csvImport)
	{
		StringBuffer errorBuffer = new StringBuffer();
		try {
			netStatusService.updateStatusInfos(serverInstance, netStatus,null, csvImport);
			
		} catch (Exception e) {
			errorBuffer.append(e.getMessage()+"\n");
		}
		return errorBuffer.toString();
	}
	@Transactional
	public void deleteHss(InvHss invHss) throws UcmdbException {
		
		Hss hssBean = null;
		if(invHss.getId() != null)
		{
			hssBean = loadById(invHss.getId());
			if(hssBean == null)
			{
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "hss"));
			}
		}
		
		if (hssBean != null) {
			
			historyDeletedItemService.considerItem(hssBean);
			warehouseHistoryTrackerService.considerItem(hssBean);
			decomissionedItemService.considerDeleteNode(invHss, invHss.getVersionId());
			ipAddressingService.deleteIpNode(hssBean.getId(), hssBean.getVersionId());
			circuitService.deleteNodeCircuitForNode(invHss, invHss.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invHss, invHss.getVersionId());
			try {
				deleteById(hssBean.getId());
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
			pointTemplateElementsService.deleteRelatedPointTemplateElements(hssBean.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(hssBean.getId(), hssBean.getVersionId(),hssBean.getNeType());
			logicalConnectionService.deleteLogicalConnections(hssBean.getId(), hssBean.getVersionId());
			ipAddressingService.deleteIpNode(hssBean.getID_NPT(), hssBean.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(hssBean.getID_NPT());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(hssBean.getId(), hssBean.getVersionId(),hssBean.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(hssBean,hssBean.getVersionId());
			delete(hssBean);
			siteComponentService.saveSiteComponent(hssBean, hssBean.getVersionId());
		}else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}

	@Transactional
	public void saveNetworkingHss(InvHss invNode, String versionId) throws UcmdbException {
	    Hss hss = loadById(invNode.getId());
	    if (hss == null) {
	        throw new NoElementFoundException(
	            UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Hss"));
	    }

    	Set<String> currentGgsnIds = invNode.getServedGgsn().stream().map(node -> node.getId()).collect(Collectors.toSet());
    	manageLogicalConnections( invNode,versionId,currentGgsnIds,PossibleNodeType.HSS,PossibleNodeType.GGSN);
    	
    	    
    	Set<String> currentSgsnIds = invNode.getServedSgsn().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentSgsnIds,PossibleNodeType.HSS,PossibleNodeType.SGSN);
    	
    	Set<String> currentMscMssIds = invNode.getServedMssMsc().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentMscMssIds,PossibleNodeType.HSS, PossibleNodeType.MSC);
	    manageLogicalConnections(invNode,versionId,currentMscMssIds,PossibleNodeType.HSS,PossibleNodeType.MSS);
	    
    	Set<String> currentMmeIds = invNode.getServedMme().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentMmeIds,PossibleNodeType.HSS,PossibleNodeType.MME);
    	

	    save(hss);
	}

	@Transactional
	public void saveDimensioningHss(InvHss invNode, String versionId) throws UcmdbException {
		validateInvNode(invNode);
		Hss hss = null;
		if (invNode.getId() != null) {
			hss = loadById(invNode.getId());
			if (hss == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Hss"));
			}
		} else {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Hss"));
		}

		hss.setMaxNbSubscribers(invNode.getMaxNbSubscribers() != null ? invNode.getMaxNbSubscribers().intValue() : null);
		save(hss);
	}
	
	private void validateInvNode(InvHss invNode) throws UcmdbException {
	    if (invNode.getMaxNbSubscribers() != null && invNode.getMaxNbSubscribers() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # Subscribers"));
	    }
	}
	
	public boolean hssExist(String versionId, String name, String id) {
	    return !findAnyMatching(
	        QHss.hss.versionId.eq(versionId)
	            .and(
	                QHss.hss.name.eq(name)
	                    .or(QHss.hss.objectId.eq(id))
	            )
	    ).isEmpty();
	}

}
