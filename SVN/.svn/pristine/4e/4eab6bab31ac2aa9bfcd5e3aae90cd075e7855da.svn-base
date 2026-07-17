package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.RepeaterType;
import com.nettom.ace.ucmdb.domain.model.network.QRepeater;
import com.nettom.ace.ucmdb.domain.model.network.Repeater;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRepeater;
import com.nettom.ace.ucmdb.domain.repository.network.RepeaterRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.SiteComponentService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.domain.service.catalog.RepeaterTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class RepeaterService extends UcmdbGenericEntityService<Repeater, String, RepeaterRepository>{
	
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private RepeaterTypeService repeaterTypeService;
	
	@Transactional
	public void saveRepeater(InvRepeater invRepeater, String versionId,boolean csImport) throws UcmdbException {
		Repeater repeater = null;
		if (invRepeater.getId() != null) {
			repeater = loadById(invRepeater.getId());
			if (repeater == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Repeater"));
			}
		} else {
			repeater = new Repeater();
			repeater.setId(getIdStatic());
			invRepeater.setId(repeater.getId());
		}
		validateNameAndObjectId(invRepeater,versionId);
		
		repeater.setName(invRepeater.getName());
		repeater.setObjectId(invRepeater.getObjectId());
		repeater.setVersionId(versionId);

 		
		if(repeater != null) {
			if(!csImport) {
				Category cat = null;
				String message = "";
				
				if(message.length() > 0)
				{
					
					UcmdbException e = new UcmdbException(message);
					e.setCat(cat);
					throw e;
					
				}
			}
			NetStatus netStatus = null;
			try {
				if(invRepeater.getNetStatus() != null)
				netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().loadById(invRepeater.getNetStatus());
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
			String error = UcmdbServiceProvider.getInstance().getVersionService().validateAndUpdateStatusInfos(repeater.getNptView(),netStatus,null, false);
			UcmdbServiceProvider.getInstance().getVersionService().fillFromMap(repeater);
			
			if(repeater.getName() != null && repeater.getName().length() > 100)
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.repeater.name.less.characters"));
				e.setCat(Category.LESS_CHARACTTERS);
				throw e;
				
			}
			if(repeater.getObjectId() != null && repeater.getObjectId().length() > 100)
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.repeater.id.less.characters"));
				e.setCat(Category.LESS_CHARACTTERS);
				throw e;
				
			}
			
			
			String currentSiteId = repeater.getSite();
			Site currentSite = null;
			if (currentSiteId != null) {
				try {
					currentSite = versionService.getSite(versionId, currentSiteId);
				} catch (Exception msg) {
					getLogger().error(msg.getMessage());
				}
			}

			Site newSite = null;
			if (invRepeater.getSiteId() != null) {
				try {
					newSite = UcmdbServiceProvider.getInstance().getSiteService().loadById(invRepeater.getSiteId());
				} catch (Exception e) {
					getLogger().error(e.getMessage());
				}
			}
			
			if (newSite == null && invRepeater.getId() != null) {

				newSite = currentSite;
				invRepeater.setSiteId(currentSiteId);
			} else if (newSite == null) {
				throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
			}
			
			if(newSite != null)
			{
				repeater.setSite(newSite.getId());
				repeater.setVersionId(versionId); 
			}
			RepeaterType repeaterType = null;
			if(invRepeater.getTypeId() != null && !invRepeater.getTypeId().isEmpty()) {
				repeaterType = repeaterTypeService.loadById(invRepeater.getTypeId());
			}
			
			if(repeaterType == null)
			{
				throw new UcmdbException(UcmdbI18nManager.getTextParam(UcmdbI18nManager.getTextParam("exception.repeater.undefined.type",repeater.getObjectId())));
			}
			
			repeater.setChangedby(invRepeater.getChangedby());
			repeater.setElementNodeId(invRepeater.getElementNodeId());
			repeater.setVswr(invRepeater.getVswr());
			repeater.setChangedate(invRepeater.getChangedate());
			repeater.setRepeaterType(invRepeater.getTypeId());
			
			save(repeater);
		}
			
	}
	@Transactional
	public void deleteRepeater(InvRepeater invRepeater) throws UcmdbException {
		Repeater repeater = null;
		if (invRepeater != null)
			repeater = loadById(invRepeater.getId());
		if (repeater != null) {
	
			historyDeletedItemService.considerItem(repeater);
			warehouseHistoryTrackerService.considerItem(repeater);
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(repeater,
					repeater.getVersionId());
			decomissionedItemService.considerDeleteNode(invRepeater, invRepeater.getVersionId());

		
			delete(repeater);
	
			siteComponentService.saveSiteComponent(repeater, repeater.getVersionId());
		} else

			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}
	
	public void validateNameAndObjectId(InvRepeater invNode, String versionId) throws UcmdbException {
		if (invNode.getName() == null || invNode.getObjectId() == null || invNode.getName().trim().isEmpty()
				|| invNode.getObjectId().trim().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.node.fillNameAndId"));
		}
		Repeater nodeBean = findByNameAndVersionId(invNode.getName(), versionId);

		if ((nodeBean != null && invNode.getId() == null)
				|| (nodeBean != null && !nodeBean.getId().equals(invNode.getId()))) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.name.already.exist"));
		}

		Repeater nodeObjID = findByObjectIdAndVersionId(invNode.getObjectId(), versionId);

		if ((nodeObjID != null && invNode.getId() == null)
				|| (nodeObjID != null && !nodeObjID.getId().equals(nodeObjID.getId()))) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.id.already.exist"));
		}
		if (invNode.getName().length() > 100) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("exception.node.name.less.characters", invNode.getNodeType().toString()));
		}
		if (invNode.getObjectId().length() > 100) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("exception.node.id.less.characters", invNode.getNodeType().toString()));
		}

		}

		
		public Repeater findByObjectIdAndVersionId(String objectId, String versionId) {
			return findAnyMatching(QRepeater.repeater.objectId.eq(objectId).and(QRepeater.repeater.versionId.eq(versionId))).stream().findAny().orElse(null);
		}
		public Repeater findByNameAndVersionId(String name, String versionId) {
			return findAnyMatching(QRepeater.repeater.name.eq(name).and(QRepeater.repeater.versionId.eq(versionId))).stream().findAny().orElse(null);		
		}
		
		public String getTypeName(Repeater repeater) {
			RepeaterType repeaterType = null;
			if (repeater != null) {
				repeaterType = UcmdbServiceProvider.getInstance().getRepeaterTypeService()
						.loadById(repeater.getRepeaterType());
			}

			return repeaterType.getName();

		}
		
		public String getSiteName(Repeater repeater) {
			Site site = null;
			if(repeater != null) {
				site = UcmdbServiceProvider.getInstance().getSiteService().loadById(repeater.getSite());
			}
			
			return site.getName();
			
		}
		public Repeater findByVersionIdAndElementId(String versionId, String elementId) {
			return findAnyMatching(QRepeater.repeater.versionId.eq(versionId).and(QRepeater.repeater.objectId.eq(elementId)))
					.stream()
					.findFirst()
					.orElse(null);
		}


}

