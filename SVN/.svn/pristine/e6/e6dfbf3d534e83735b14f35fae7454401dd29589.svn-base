package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.catalog.SRanControllerType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2GController;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Role3GController;
import com.nettom.ace.ucmdb.domain.model.network.threeg.SRanController;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.domain.repository.version.SRanControllerRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.RncTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SRanControllerTypeService;
import com.nettom.ace.ucmdb.domain.service.view.InvBscService;
import com.nettom.ace.ucmdb.domain.service.view.InvRncService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class SRanControllerService extends NetworkElementService<SRanController, String, SRanControllerRepository> {
	
	@Autowired
	NetStatusService netStatusService;
	@Autowired
	SiteService siteService;
	@Autowired
	RncTypeService rncTypeService;
	@Autowired
	PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	NepStatusAttributeService nepStatusAttributeService;
	@Autowired
	SRanControllerTypeService sRanControllerTypeService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private InvBscService invBscService;
	@Autowired
	private InvRncService invRncService;
	@Autowired
	private BscService bscService;
	@Autowired
	private RncService rncService;
	@Autowired
	private Role2GControllerService role2GControllerService;
	@Autowired
	private Role3GControllerService role3GControllerService;

	
	@Transactional
	public void deleteSRanController(InvSRanController invSRanController) throws UcmdbException{
		SRanController sRanController = null;

		if (invSRanController.getId() != null) {
			sRanController = loadById(invSRanController.getId());
			if (sRanController == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "SRanController"));
			}
		}
		if (sRanController != null) {
			historyDeletedItemService.considerItem(sRanController);
			warehouseHistoryTrackerService.considerItem(sRanController);
			decomissionedItemService.considerDeleteNode(invSRanController, sRanController.getVersionId());
			
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invSRanController, invSRanController.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(sRanController.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(sRanController.getId(), sRanController.getVersionId(),sRanController.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(sRanController,sRanController.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(sRanController.getVersionId(),sRanController.getId());
			InvBsc invBsc = null; 
			try {
				invBsc = UcmdbServiceProvider.getInstance().getInvBscService().loadById(invSRanController.getId());
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
			if(invBsc != null) {
				invBscService.delete(invBsc);
			}
			InvRnc invRnc = null;
			try {
				invRnc = UcmdbServiceProvider.getInstance().getInvRncService().loadById(invSRanController.getId());
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
			
			if(invRnc != null) {
				invRncService.delete(invRnc);
			}
			delete(sRanController);
			siteComponentService.saveSiteComponent(sRanController, sRanController.getVersionId());
		}else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}
	@Transactional
	public SRanController saveSRanController(InvSRanController invSRanController, String versionId,boolean csvImport) throws UcmdbException {
		
		SRanController sRanControllerBean = null;
		if(invSRanController.getId() != null)
		{
			sRanControllerBean = loadById(invSRanController.getId());
			if(sRanControllerBean == null)
			{
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "sRanController"));
			}
		}
		else
		{
			sRanControllerBean = new SRanController(getIdStatic());
		}
		
		 if (!csvImport) {
			 validateNameAndObjectId(invSRanController, versionId); 
		 }
		sRanControllerBean.setName(invSRanController.getName());
		sRanControllerBean.setObjectId(invSRanController.getObjectId());
		netStatusService.setStatus(sRanControllerBean, invSRanController.getInvNetStatus(), invSRanController.getProvisionedDate());
		sRanControllerBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		
		String currentSiteId = sRanControllerBean.getSite();
		Site currentSite = null;
		if (currentSiteId != null) {
			try {
				currentSite = versionService.getSite(versionId, currentSiteId);
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
		}

		Site newSite = null;
		if (invSRanController.getSiteId() != null) {
			try {
				newSite = siteService.loadById(invSRanController.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}
		
		if (newSite == null && invSRanController.getId() != null) {

			newSite = currentSite;
			invSRanController.setSiteId(currentSiteId);
		} else if (newSite == null) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
		
		SRanControllerType sranType = null;
		if (invSRanController.getTypeId() != null)
			sranType = sRanControllerTypeService.loadById(invSRanController.getTypeId());
		if (sranType == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.SRanControllerType.undefined.coreelement",
					invSRanController.getTypeName(), invSRanController.getObjectId()));
		SRanControllerType existingType = null;
		if (sRanControllerBean != null && sRanControllerBean.getType() != null) {
			existingType = sRanControllerTypeService.loadById(sRanControllerBean.getType());
		}
		if(invSRanController.getId() != null)
		physicalConfigurationService.removePhysicalConfiguration(invSRanController, existingType, sranType);
		Boolean isTypeChanged = false;
		if(existingType == null || !existingType.getId().equals(sranType.getId())) {
			isTypeChanged = true;
		}
		
		invSRanController.setId(sRanControllerBean.getId());
		if(!sranType.getId().equals(sRanControllerBean.getType()))
		{
			sRanControllerBean.setType(sranType.getId());
		}
		sRanControllerBean.setSite(invSRanController.getSiteId());
		sRanControllerBean.setType(invSRanController.getTypeId());
		sRanControllerBean.getNptView().setVersionId(versionId);
		sRanControllerBean.getNptView().setNetStatus(sRanControllerBean.getNetStatus());
		sRanControllerBean.getNptView().setProvisionedDate(sRanControllerBean.getNptView().getProvisionedDate());
		
		sRanControllerBean=save(sRanControllerBean);
		if(isTypeChanged)
		{
			physicalConfigurationService.useTemplateAndSave(invSRanController, versionId, sranType.getTypeModel(), sranType.getDefaultBoardType());

		}
		
		Role2GController role2gbean = role2GControllerService.findByRoleContainer(sRanControllerBean.getId());
		Role3GController role3gbean = role3GControllerService.findByRoleContainer(sRanControllerBean.getId());
		InvBsc invBsc = null;
		try {
			if (role2gbean != null) {
				invBsc  = invSRanController.getRole2GController();
				invBsc.setRoleContainer(invSRanController.getId());
				bscService.saveBsc(invBsc, versionId);
			} else if (invSRanController.getRole2GController() != null) {
				Role2GController role2GControllerBean = null;
				try {
					role2GControllerBean = UcmdbServiceProvider.getInstance().getRole2GControllerService().createRole2GControllerBean(invSRanController.getRole2GController(), versionId);
				} catch (Exception msg) {
					msg.printStackTrace();
				}
				if (role2GControllerBean != null) {
					invBsc  = invBscService.loadById(role2GControllerBean.getId());
					invBsc.setRoleContainer(sRanControllerBean.getId());
					invBsc.setVersionId(versionId);
					bscService.saveBsc(invBsc, versionId);
				}
				
				//sRanControllerBean.setRole2GController(role2GControllerBean);
			}
			 else if (invSRanController.getRole2GController() == null) {
				 bscService.deleteBsc(invBsc);
 			}
			
		} catch (Exception msg) {
			getLogger().error(msg.getMessage());
		}
		
		InvRnc invRnc = null;
		try {
			if (role3gbean != null) {
				invRnc = invSRanController.getRole3GController();
				invRnc.setRoleContainer(invSRanController.getId());
				rncService.saveRnc(invRnc, versionId, false);
			} else if (invSRanController.getRole3GController() != null) {
				Role3GController role3GControllerBean = null;
				try {
					role3GControllerBean = UcmdbServiceProvider.getInstance().getRole3GControllerService().createRole3GControllerBean(invSRanController.getRole3GController(),versionId);
				} catch (Exception e) {
					e.printStackTrace();
				}
				if (role3GControllerBean != null) {
					invRnc  = invRncService.loadById(role3GControllerBean.getId());
					invRnc.setRoleContainer(sRanControllerBean.getId());
					invRnc.setVersionId(versionId);
					rncService.saveRnc(invRnc, versionId, false);
				}

 			} else if (invSRanController.getRole3GController() == null ) {
 				
				rncService.deleteRnc(invRnc);
 			}
		} catch (Exception msg) {
			getLogger().error(msg.getMessage());
		}
		
		save(sRanControllerBean);
		
		return sRanControllerBean;
	}
	
	public void updateSiteBean(TelecomNodeBean<?> node, Site currentSite, Site newSite) throws UcmdbException {
		boolean siteModified = false;
		if(newSite != null)
		{
			if(currentSite == null)
				siteModified = true;
			else if(!currentSite.getName().equals(newSite.getName()))
				siteModified = true;
		}
		else
			throw new UcmdbException(UcmdbI18nManager.getText("error.updateSite.checkNotNull"));
		if(siteModified)
		{
			physicalConfigurationService.checkNodeConnectivity(node, node.getVersionId());
		}
	}
	
	protected void setStatus(Followed node, NetStatus netStatus, LocalDateTime provisionedDate) throws UcmdbException {
		PointElementType elementType = node.getFollowedElmentType();
		if(netStatus != null)
		{
			
			if(!nepStatusAttributeService.checkNepStatusAssignement(netStatus.getId(), elementType, true))
				throw new UcmdbException("Selected Nep Status '" + netStatus + "' is no longer assigned to " + elementType);
		}
		node.setNetStatus(netStatus.getId());
		Collection<NepStatusAttribute> nepStatusAttributes = nepStatusAttributeService.findByElementTypeAndIsActiveAndNetStatusIsNotNull(elementType, true);
		NepStatusAttribute nepStatusAttribute = null;
		
		for (NepStatusAttribute attribute : nepStatusAttributes)
		{
			if(attribute.getNepStatus() != null && attribute.getNepStatus().equals(netStatus.getId()))
			{
				nepStatusAttribute = attribute;
				break;
			}
		}
		if(netStatus != null && provisionedDate != null && nepStatusAttributes != null && nepStatusAttribute.getHasDate())
		{
			node.setProvisionedDate(provisionedDate);
		}
		else
			node.setProvisionedDate(null);
	}
	
}
