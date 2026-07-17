package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.SgwType;
import com.nettom.ace.ucmdb.domain.model.catalog.TrauType;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trau;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrau;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrauBoard;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTrauBoard;
import com.nettom.ace.ucmdb.domain.repository.version.TrauRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.TrauTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.view.InvTrauBoardService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class TrauService extends NetworkElementService<Trau, String, TrauRepository> {


	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;

	@Autowired
	private DecomissionedItemService decomissionedItemService;

	@Autowired
	private TrafficManager trafficManager;

	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;

	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;

	@Autowired
	private SiteService siteService;

	@Autowired
	private NetworkElementDumpService networkElementDumpService;

	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private TrauBoardService trauBoardService;
	@Autowired
	private InvTrauBoardService invTrauBoardService;
	@Autowired
	private Level1LinkService level1LinkService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private TrauTypeService trauTypeService;

	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Transactional
	public Trau saveTrau(InvTrau invNode, String versionId, boolean csvImport) throws UcmdbException {
		Trau trauBean = null;

		if (invNode.getId() != null) {
			trauBean = loadById(invNode.getId());
			if (trauBean == null)
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Trau"));
		} else {
			trauBean = new Trau();
			trauBean.setId(getIdStatic());

		}
		validateNameAndObjectId(invNode, versionId);
		trauBean.setName(invNode.getName());
		trauBean.setObjectId(invNode.getObjectId());
		trauBean.setVersionId(versionId);
		trauBean.setTrauType(invNode.getTypeId());
		trauBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(trauBean, invNode.getInvNetStatus(), invNode.getProvisionedDate());
		TrauType currentType = null;
		if (trauBean.getType() != null) {
			currentType = trauTypeService.loadById(trauBean.getType());
		}
		TrauType aTrauTypeBean = null;
		if (invNode.getTypeId() != null)
			aTrauTypeBean = trauTypeService.loadById(invNode.getTypeId());

		if (aTrauTypeBean == null) {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.trauType.undefined.trau",
					invNode.getType().getName(), invNode.getName()));
		}

		physicalConfigurationService.removePhysicalConfiguration(invNode, currentType, aTrauTypeBean);
		if(aTrauTypeBean != null)
		{
			trauBean.setType(aTrauTypeBean.getId());
		}
		Site currentSite = versionService.getSite(versionId, trauBean.getSite());
		Site newSite = null;
		if (invNode.getSiteId() != null && !invNode.getSiteId().isEmpty())
			newSite = siteService.loadById(invNode.getSiteId());
		siteService.updateSiteBean(trauBean, currentSite, newSite);
		if (newSite != null) {
			trauBean.setSite(newSite.getId());
			trauBean.setVersionId(newSite.getVersionId());
		}

		// redimension
		//VersionUpdateManager.getInstance().addNode(versionId, TrauBean);

		if(trauBean != null)
		{
			trauBean.setElementNodeId(invNode.getElementNodeId());

			Map<String, Object> data = new HashMap<>();
			data.put("netStatus", invNode.getInvNetStatus());
			data.put("subNetStatus", invNode.getSubNetStatus());
			data.put("provisionedDate", invNode.getProvisionedDate());
			versionService.checkAndUpdateStatusElementsOfFollowed(trauBean.getNptView(), data);
			/*	if(csImport)
			{
				try
				{
					editNetworkManager.saveOamIp((String) data.get("oamIp") , trauBean , versionId);
				}
				catch(NptException e)
				{
					NptException exception = new NptException(e.getMessage() + " for TRAU ("+ trauBean.getName()+")\n");
					exception.setCat(e.getCat());
					throw exception;
				}
			}*/
		}
		return save(trauBean);
	}
	@Transactional
	public void deleteTrau(InvTrau node)  throws UcmdbException  {

		Trau trau = null;
		if (node != null)
			trau = loadById(node.getId());
		if (trau != null) {
			historyDeletedItemService.considerItem(trau);
			warehouseHistoryTrackerService.considerItem(trau);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());


			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(trau, trau.getVersionId());
			trafficManager.deleteTrafficForNodes(nodesToDeleteRoute, trau.getVersionId());
			trafficManager.deleteLevel1Link(trau, trau.getVersionId());

			versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, trau.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(trau.getId());
			elementAdditionalInfoService.deleteElementAdditionalInfo(trau, trau.getVersionId());

			networkElementDumpService.deleteNetworkElementDumpByNode(trau.getVersionId(), trau.getId());



			/*
			// remove from network graph
			List<Node> pieces = new ArrayList<Node>();
			pieces.add(trau);
			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(pieces, versionId);
			 */
			Set<String> modifiedNodes = new HashSet<String>();

			for (TelecomNodeBean nodet : nodesToDeleteRoute)
			{
				String parentId = trafficManager.getParentId(nodet.getID_NPT(), nodet.getVersionId());
				modifiedNodes.add(parentId);
				trafficManager.deleteRoute(nodet, parentId, nodet.getVersionId());
			}
			List<Level1Link> l1list = level1LinkService.getL1Link(trau.getID_NPT(), trau.getVersionId());

			//VersionUpdateManager.getInstance().removeNode(versionId, trau);

			// delete its trauBoards
			List<InvTrauBoard> trauBoards = invTrauBoardService.findAnyMatching(QInvTrauBoard.invTrauBoard.trauId.eq(trau.getId())
					.and(QInvTrauBoard.invTrauBoard.versionId.eq(trau.getVersionId())));
			for (InvTrauBoard tbbean : trauBoards)
			{
				trauBoardService.deleteById(tbbean.getId());
				/*	// redimension
				if(tbbean.getBscPiece() != null)
				{
					modifiedNodes.add(trafficManager.getParentId(tbbean.getBscPiece().getID_NPT(), versionId));
				}

				getAddPersister().removeTrauBoard(tbbean.getID_NPT());
				getDeletePersister().addTrauBoard(tbbean);*/
			}
			Iterator<Level1Link> l1iter = l1list.iterator();
			while (l1iter.hasNext())
			{
				Level1Link l1 = l1iter.next();
				if(l1 != null)
					level1LinkService.deleteL1Link(l1, trau.getVersionId());
			}

			trafficManager.redimensionNodes(modifiedNodes, trau.getVersionId());
			trafficManager.deleteTrafficRow(node, trau.getVersionId());
			trafficManager.processAfterDimension(node, trau.getVersionId());


			logicalInterfaceService.deleteLoopbackInterfacesForNode(trau.getID_NPT(), trau.getVersionId(),trau.getNeType());
			delete(trau);
			siteComponentService.saveSiteComponent(trau, trau.getVersionId());
		}
		else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));

	}
	
	public void testTrau(String objectId, String name, Site aSite,String versionId) throws UcmdbException{
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.trau.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		Trau existeTrau = null;
		Site existeSite = UcmdbServiceProvider.getInstance().getSiteService().loadById(aSite.getID_NPT());
		existeTrau = findByObjectIdAndVersionId(objectId,versionId);
		
		if(existeTrau != null)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.trau.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(existeSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.TRAU);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.trau.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(objectId != null && objectId.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.trau.id.less.characters");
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
	public Trau createTrau(String id, String name, String siteObjectId, String type, String versionId) throws UcmdbException {
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvTrau invNode = new InvTrau();
        
		invNode.setName(name);
		invNode.setObjectId(id);
		invNode.setVersionId(versionId);
		
		if (site.getNptView() != null) {
			invNode.setSiteId(site.getNptView().getId());
			invNode.setSiteObjectId(site.getNptView().getObjectId());
			invNode.setSiteName(site.getNptView().getName());
			invNode.setVersionId(site.getVersionId());
		}

		TrauType nodeType = trauTypeService.findTrauTypeByName(type);

		if (nodeType != null) {
			invNode.setTypeCategory(nodeType.getTypeCategory());
			invNode.setTypeId(nodeType.getId());
		} else{
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.trauType.undefined.trau", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			
			}


		return saveTrau(invNode, versionId,false);	
		

	}
	
}

