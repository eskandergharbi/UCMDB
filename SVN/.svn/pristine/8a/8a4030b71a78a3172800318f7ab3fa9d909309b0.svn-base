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
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.SgwType;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.fourg.SGW;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.repository.version.SGWRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.SgwTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class SGWService extends NetworkElementService<SGW, String, SGWRepository> {
	
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private ENodeBService  eNodeBService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private SgwTypeService sgwTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	
	@Transactional
	public SGW saveSgw(InvSgw invSgw, String versionId,boolean csvImport) throws UcmdbException {

		SGW sgw = null;
		if (invSgw.getId() != null) {
			sgw = loadById(invSgw.getId());
			if (sgw == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "sgw"));
			}
		} else {
			sgw = new SGW();
			sgw.setId(getIdStatic());
		}

		validateNameAndObjectId(invSgw, versionId);
		sgw.setName(invSgw.getName());
		sgw.setObjectId(invSgw.getObjectId());
		sgw.setVersionId(versionId);
		sgw.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());

		Site site = null;
		if (invSgw.getSiteId() != null) {
			try {
				site = siteService.loadById(invSgw.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}

		Site currentSite = null;
		
		if (sgw.getSite() != null) {
			try {
				currentSite = siteService.loadById(sgw.getSite());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}
		
		siteService.updateSiteBean(sgw, currentSite, site);
		if (site != null) {
			SgwType sgwTypeBean = null;
			if (invSgw.getTypeId() != null)
				sgwTypeBean = sgwTypeService.loadById(invSgw.getTypeId());
			if (sgwTypeBean == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.sgwType.undefined.sgw",
						invSgw.getTypeName(), invSgw.getObjectId()));
			SgwType existingType = null;
			if (sgw != null && sgw.getType() != null) {
				existingType = sgwTypeService.loadById(sgw.getType());
			}
			invSgw.setVersionId(versionId);
			if (invSgw.getId() != null)
				physicalConfigurationService.removePhysicalConfiguration(invSgw, existingType, sgwTypeBean);
			invSgw.setId(sgw.getId());
			Boolean isTypeChanged = false;
			if(existingType == null || !existingType.getId().equals(sgwTypeBean.getId())) {
				isTypeChanged = true;
			}
			if (!sgwTypeBean.getId().equals(sgw.getType())) {
				sgw.setType(sgwTypeBean.getId());
			}
			sgw.setSite(site.getID_NPT());
			sgw.setVersionId(versionId);
			sgw.setName(invSgw.getName());
			sgw.setObjectId(invSgw.getObjectId());
			sgw.setOperator(invSgw.getOperatorId());
			sgw.setEthVCMapping(invSgw.getEthVCMapping());
			netStatusService.setStatus(sgw, invSgw.getInvNetStatus(), invSgw.getProvisionedDate());
			sgw= save(sgw);
			if(isTypeChanged)
			{
				physicalConfigurationService.useTemplateAndSave(invSgw, versionId, sgwTypeBean.getTypeModel(), sgwTypeBean.getDefaultBoardType());

			}
			return sgw;
		}
		return null ;
				
	}
	@Transactional
	public void deleteSgw(InvSgw invSgw) throws UcmdbException {
		
		SGW sgw = null;
		if(invSgw.getId() != null)
		{
			sgw = loadById(invSgw.getId());
			if(sgw == null)
			{
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "sgw"));
			}
		}
		
		if (sgw != null) {
			
			historyDeletedItemService.considerItem(sgw);
			warehouseHistoryTrackerService.considerItem(sgw);
			decomissionedItemService.considerDeleteNode(invSgw, sgw.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invSgw, invSgw.getVersionId());
			deleteParentSGWMME(sgw.getId(), sgw.getNeType().name(), sgw.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(sgw.getID_NPT());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(sgw.getId(), sgw.getVersionId(),sgw.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(sgw,sgw.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(sgw.getVersionId(),sgw.getId());
			
			delete(sgw);
			siteComponentService.saveSiteComponent(sgw, sgw.getVersionId());
		} else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}

	private void deleteParentSGWMME(String sgwId, String nodeType, String versionId) {
		eNodeBService.deleteParentSGWMME(sgwId,nodeType,versionId);	
	}
	
	@Transactional
	public void saveDimensioningSgw(InvSgw invNode, String versionId) throws UcmdbException {
		validateInvNode(invNode);
		SGW sgw = null;
		if (invNode.getId() != null) {
			sgw = loadById(invNode.getId());
			if (sgw == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Sgw"));
			}
		} else {
			throw new NoElementFoundException(
					UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Sgw"));
		}
		sgw.setMaxNbThroughput(invNode.getMaxNbThroughput() != null ? invNode.getMaxNbThroughput().intValue() : null);
	    save(sgw);
	}
	
	private void validateInvNode(InvSgw invNode) throws UcmdbException {
	    if (invNode.getMaxNbThroughput() != null && invNode.getMaxNbThroughput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # Throughput"));
	    }
	}
	public void saveNetworkingSgw(InvSgw invNode, String versionId) throws UcmdbException  {
	    SGW sgw = loadById(invNode.getId());
	    if (sgw == null) {
	        throw new NoElementFoundException(
	            UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Sgw"));
	    }
    	Set<String> currentMmeIds = invNode.getServingMme().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentMmeIds,PossibleNodeType.SGW,PossibleNodeType.MME);
    	
    	Set<String> currentSgsnIds = invNode.getConnectedSgsn().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentSgsnIds,PossibleNodeType.SGW,PossibleNodeType.SGSN);
    	
    	Set<String> currentPgwIds = invNode.getServingPgw().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentPgwIds,PossibleNodeType.SGW,PossibleNodeType.PGW);
    	
    	Set<String> currentENodeBIds = invNode.getServedENodeB().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentENodeBIds,PossibleNodeType.SGW,PossibleNodeType.eNodeB);
    	
        save(sgw);
	}

	
	public void testSgw(String objectId, String name, Site aSite,String type, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.sgw.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		SGW sgwExisting = null;
		Site existeSite = UcmdbServiceProvider.getInstance().getSiteService().loadById(aSite.getID_NPT());
		sgwExisting = null;
		try {
			sgwExisting = loadById(objectId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if(sgwExisting != null)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.sgw.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(existeSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.GGSN);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.sgw.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(objectId != null && objectId.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.sgw.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		
		SgwType mmeTypeBean = UcmdbServiceProvider.getInstance().getSgwTypeService().findSgwTypeByName(type);
		if(null == mmeTypeBean)
		{
			message = UcmdbI18nManager.getTextParam("ucmdb.exception.sgw.type.undefined", type, objectId);
			cat = Category.UNDEFINED_TYPE;
			added = false;
		}
		
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
		
	}
	
	public SGW createSgw(String objId, String name, String siteObjId, String sgwType, String operator, String ethVcMapping, String versionId) throws UcmdbException {
		
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvSgw invNode = new InvSgw();
        
		invNode.setName(name);
		invNode.setObjectId(objId);
		invNode.setVersionId(versionId);
		
		if (site.getNptView() != null) {
			invNode.setSiteId(site.getNptView().getId());
			invNode.setSiteObjectId(site.getNptView().getObjectId());
			invNode.setSiteName(site.getNptView().getName());
			invNode.setVersionId(site.getVersionId());
		}

		SgwType nodeType = sgwTypeService.findSgwTypeByName(sgwType);

		if (nodeType != null) {
			invNode.setTypeCategory(nodeType.getTypeCategory());
			invNode.setTypeId(nodeType.getId());
		}

		return saveSgw(invNode, versionId,false);	
		

	}
}
