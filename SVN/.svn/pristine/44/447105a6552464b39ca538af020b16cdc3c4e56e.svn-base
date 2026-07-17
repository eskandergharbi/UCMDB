package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.SgsnType;
import com.nettom.ace.ucmdb.domain.model.catalog.SmartExtensionType;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.SmartExtension;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSmartExtension;
import com.nettom.ace.ucmdb.domain.repository.version.SmartExtensionRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.SmartExtensionTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class SmartExtensionService extends NetworkElementService<SmartExtension, String, SmartExtensionRepository> {

	@Autowired
	private SmartExtensionTypeService smartExtensionTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private VersionService versionService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService; 
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	
	@Transactional
	public SmartExtension saveSmartExtension(InvSmartExtension node, String versionId, boolean csvImport) throws UcmdbException {
		SmartExtension smartExtension = null;
		if (node.getId() != null) {
			smartExtension = versionService.getSmartExtension(versionId, node.getId());

			if (smartExtension == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found", "Mfs"));
		} else {
			smartExtension = new SmartExtension();
			smartExtension.setId(getIdStatic());
		}
		
		validateNameAndObjectId(node, versionId);
		
		smartExtension.setName(node.getName());
		smartExtension.setObjectId(node.getObjectId());
		smartExtension.setVersionId(versionId);
		smartExtension.setType(node.getTypeId());
		smartExtension.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(smartExtension.getNptView(), node.getInvNetStatus(),
				node.toSmartExtension().getNptView().getProvisionedDate());
		
		SmartExtensionType aSmartExtensionTypeBean = null;
		if (node.getTypeId() != null)
			aSmartExtensionTypeBean = smartExtensionTypeService.loadById(node.getTypeId());

		SmartExtensionType currentType = null;
		if (smartExtension.getType() != null) {
			currentType = smartExtensionTypeService.loadById(smartExtension.getType());
		}
		if (aSmartExtensionTypeBean == null) {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.mfsType.undefined.mfs",
					node.getType().getName(), node.getName()));
		} else
			smartExtension.setType(aSmartExtensionTypeBean.getId());

		physicalConfigurationService.removePhysicalConfiguration(node, currentType, aSmartExtensionTypeBean);
		
		Site currentSite = versionService.getSite(versionId, smartExtension.getSite());
		Site newSite = null;

		if (node.getSiteId() != null && !node.getSiteId().isEmpty())
			newSite = siteService.loadById(node.getSiteId());

		siteService.updateSiteBean(smartExtension, currentSite, newSite);

		if (newSite != null) {
			smartExtension.setSite(newSite.getId());
			smartExtension.setVersionId(newSite.getVersionId());
		}
		
//		Iterator<SmartExtensionPiece> SmartExtensioniter = aSmartExtensionBean.getPieces().iterator();
//		while (SmartExtensioniter.hasNext())
//		{
//			SmartExtensionPiece aSmartExtensionpiece = SmartExtensioniter.next();
//			if(aSmartExtensionpiece != null)
//			{
//				String pieceObjId = aSmartExtensionpiece.getObjectId() != null ? aSmartExtensionpiece.getObjectId().replace(objectid, data[0]) : "";
//				if(pieceObjId != null && pieceObjId.length() > 100)
//				{
//					NptException e = new NptException(UcmdbI18nManager.getText("exception.smartExtension.piece.id.less.characters"));
//					e.setCat(Category.LESS_CHARACTTERS);
//					throw e;
//					
//				}
//				String pieceName = aSmartExtensionpiece.getName() != null ? aSmartExtensionpiece.getName().replace(name, data[1]) : "";
//				if(pieceName != null && pieceName.length() > 100)
//				{
//					NptException e = new NptException(UcmdbI18nManager.getText("exception.smartExtension.piece.name.less.characters"));
//					e.setCat(Category.LESS_CHARACTTERS);
//					throw e;
//					
//				}
//				aSmartExtensionpiece.setName(pieceName);
//				aSmartExtensionpiece.setObjectId(pieceObjId);
//				// redimension
//				VersionUpdateManager.getInstance().addNode(versionId, aSmartExtensionpiece);
//			}
//		}
//		getAddPersister().addSmartExtension(aSmartExtensionBean);
//		getVersionRegistry().getSmartExtensionRepository().load(version.getID_NPT(), aSmartExtensionBean);
//		// redimension
//		VersionUpdateManager.getInstance().addNode(versionId, aSmartExtensionBean);
//		return aSmartExtensionBean;
		
	return	super.save(smartExtension);
	}
	
	@Transactional
	public void deleteSmartExtension(InvSmartExtension node) throws UcmdbException {
		SmartExtension smartExtension = null;
		if (node != null)
			smartExtension = loadById(node.getId());
		if (smartExtension != null) {
			historyDeletedItemService.considerItem(smartExtension);
			warehouseHistoryTrackerService.considerItem(smartExtension);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());
			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(smartExtension, smartExtension.getVersionId());
			trafficManager.deleteTrafficForNodes(nodesToDeleteRoute, smartExtension.getVersionId());
			trafficManager.deleteLevel1Link(smartExtension, smartExtension.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, smartExtension.getVersionId());
			
//			Site asite = versionService.getSite(versionId,smartExtension.getSite().getID_NPT());
//			if(asite != null)
//			{
//				asite.releaseIndex(smartExtension.getOnSiteNumber());
//				VersionUpdateManager.getInstance().addSite(versionId, asite);
//			}
			
			pointTemplateElementsService.deleteRelatedPointTemplateElements(smartExtension.getID_NPT());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(node.getId(), node.getVersionId(),smartExtension.getNeType());
			elementAdditionalInfoService.deleteElementAdditionalInfo(smartExtension, smartExtension.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(smartExtension.getVersionId(), smartExtension.getId());
			delete(smartExtension);
			siteComponentService.saveSiteComponent(smartExtension, smartExtension.getVersionId());
		}
	}
	
	public SmartExtension createSmartExtension(String id, String name, String siteObjectId, String type, String versionId) throws UcmdbException {
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvSmartExtension invNode = new InvSmartExtension();

		invNode.setName(name);
		invNode.setObjectId(id);
		invNode.setVersionId(versionId);

		if (site.getNptView() != null) {
			invNode.setSiteId(site.getNptView().getId());
			invNode.setSiteObjectId(site.getNptView().getObjectId());
			invNode.setSiteName(site.getNptView().getName());
			invNode.setVersionId(site.getVersionId());
		}

		SmartExtensionType nodeType = smartExtensionTypeService.findByName(type);

		if (nodeType != null) {
			invNode.setTypeCategory(nodeType.getTypeCategory());
			invNode.setTypeId(nodeType.getId());
		} else{
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.smartExtensionType.undefined.smartExtension", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			
			}

		return saveSmartExtension(invNode, versionId,false);	
		

	}
}
