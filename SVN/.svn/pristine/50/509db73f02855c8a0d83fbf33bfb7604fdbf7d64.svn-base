package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.catalog.DxxType;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Dxx;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDxx;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.repository.version.DxxRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.DxxTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class DxxService extends NetworkElementService<Dxx, String, DxxRepository> {
	@Autowired
	private DxxTypeService dxxTypeService;

	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;

	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;

	@Autowired
	private TrafficManager trafficManager;

	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;

	@Autowired
	private NetworkElementDumpService networkElementDumpService;

	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	public Dxx saveDxx(InvDxx invNode, String versionId, boolean csvImport) throws UcmdbException{
		Dxx dxxBean = null;

		if (invNode.getId() != null) {
			dxxBean = loadById(invNode.getId());
			if (dxxBean == null)
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Dxx"));
		} else {
			dxxBean = new Dxx();
			dxxBean.setId(getIdStatic());
			invNode.setId(dxxBean.getId());

		}
		validateNameAndObjectId(invNode, versionId);
		dxxBean.setName(invNode.getName());
		dxxBean.setObjectId(invNode.getObjectId());
		dxxBean.setVersionId(versionId);
		dxxBean.setType(invNode.getTypeId());
		dxxBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(dxxBean, invNode.getInvNetStatus(), invNode.getProvisionedDate());

		DxxType currentType = null;
		if (dxxBean.getType() != null) {
			currentType = dxxTypeService.loadById(dxxBean.getType());
		}
		DxxType aDxxTypeBean = null;
		if (invNode.getTypeId() != null)
			aDxxTypeBean = dxxTypeService.loadById(invNode.getTypeId());

		if (aDxxTypeBean == null) {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.dxxType.undefined.dxx",
					invNode.getType().getName(), invNode.getName()));
		}

		if (!dxxBean.getType().equals(invNode.getTypeId())) {
			if (versionService.checkIfTransmissionLinksAreAlreadyConnected(dxxBean.getId(),dxxBean.getVersionId()))
				throw new ValidationException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.edit.node.transmissionLinkAlreadyConnected",
								dxxBean.getType(), dxxBean.getName(),
								dxxBean.getId()));
		}
		physicalConfigurationService.removePhysicalConfiguration(invNode, currentType, aDxxTypeBean);
		Boolean isTypeChanged = false;
		if(currentType == null || !currentType.getId().equals(aDxxTypeBean.getId())) {
			isTypeChanged = true;
		}
		if(aDxxTypeBean != null)
		{
			dxxBean.setType(aDxxTypeBean.getId());
			
		}
		Site currentSite = versionService.getSite(versionId, dxxBean.getSite());
		Site newSite = null;
		if (invNode.getSiteId() != null && !invNode.getSiteId().isEmpty())
			newSite = siteService.loadById(invNode.getSiteId());
		siteService.updateSiteBean(dxxBean, currentSite, newSite);
		if (newSite != null) {
			dxxBean.setSite(newSite.getId());
			dxxBean.setVersionId(newSite.getVersionId());
		}
		/*
		 * Iterator<DxxPiece> dxxiter = dxxBean.getPieces().iterator(); while
		 * (dxxiter.hasNext()) { DxxPiece dxxpiece = dxxiter.next(); if (dxxpiece !=
		 * null) { String nodeName = dxxpiece.getName() != null ?
		 * dxxpiece.getName().replace(name, data[1]) : ""; if (nodeName != null &&
		 * nodeName.length() > 100) { NptException e = new NptException(
		 * UcmdbI18nManager.getText("exception.dxx.piece.name.less.characters"));
		 * e.setCat(Category.LESS_CHARACTTERS); throw e;
		 *
		 * } String nodeObjId = dxxpiece.getObjectId() != null ?
		 * dxxpiece.getObjectId().replace(objectid, data[0]) : ""; if (nodeObjId != null
		 * && nodeObjId.length() > 100) { NptException e = new NptException(
		 * UcmdbI18nManager.getText("exception.dxx.piece.id.less.characters"));
		 * e.setCat(Category.LESS_CHARACTTERS); throw e;
		 *
		 * } dxxpiece.setName(nodeName); dxxpiece.setObjectId(nodeObjId);
		 *
		 * // redimension VersionUpdateManager.getInstance().addNode(versionId,
		 * dxxpiece);
		 *
		 * } }
		 *
		 * getAddPersister().addDxx(dxxBean);
		 * getVersionRegistry().getDxxRepository().load(version.getID_NPT(), dxxBean);
		 *
		 * // redimension VersionUpdateManager.getInstance().addNode(versionId,
		 * dxxBean);
		 */
		if (!invNode.getName().equals(dxxBean.getName())) {

			trafficManager.renameTrafficUnitForNode(dxxBean.getID_NPT(), dxxBean.getName(), invNode.getName(), versionId, false);
			if (!csvImport)
				trafficManager.processAfterDimension(invNode,versionId);
		}
		dxxBean= save(dxxBean);
		if(isTypeChanged)
		{
			physicalConfigurationService.useTemplateAndSave(invNode, versionId, aDxxTypeBean.getTypeModel(), aDxxTypeBean.getDefaultBoardType());
		}
		return dxxBean;
		
	}
	public void deleteDxx(InvDxx node) throws UcmdbException  {

		Dxx dxx = null;
		if (node != null)
			dxx = loadById(node.getId());
		if (dxx != null) {
			historyDeletedItemService.considerItem(dxx);
			warehouseHistoryTrackerService.considerItem(dxx);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());
			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(dxx, dxx.getVersionId());
			trafficManager.deleteTrafficForNodes(nodesToDeleteRoute, dxx.getVersionId());
			trafficManager.deleteLevel1Link(dxx, dxx.getVersionId());

			versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, dxx.getVersionId());

			/*Site asite = versionService.getSite(versionId,dxx.getSite().getID_NPT());
			if(asite != null)
			{
				asite.releaseIndex(dxx.getOnSiteNumber());
				VersionUpdateManager.getInstance().addSite(versionId, asite);
			}*/
			logicalInterfaceService.deleteLoopbackInterfacesForNode(dxx.getID_NPT(), dxx.getVersionId(),dxx.getNeType());
			elementAdditionalInfoService.deleteElementAdditionalInfo(dxx, dxx.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(dxx.getVersionId(), dxx.getId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(dxx.getId());
			delete(dxx);
		}
		else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));

	}
	
	
	public Dxx createDxx(String id, String name, String siteObjectId, String type, String versionId) throws UcmdbException {
		
		
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvDxx invDxx = new InvDxx();

		invDxx.setName(name);
		invDxx.setObjectId(id);
		invDxx.setVersionId(versionId);

		if (site.getNptView() != null) {
			invDxx.setSiteId(site.getNptView().getId());
			invDxx.setSiteObjectId(site.getNptView().getObjectId());
			invDxx.setSiteName(site.getNptView().getName());
			invDxx.setVersionId(site.getVersionId());
		}

		DxxType aDxxtype = dxxTypeService.findByName(type);

		if (aDxxtype != null) {
			invDxx.setTypeCategory(aDxxtype.getTypeCategory());
			invDxx.setTypeId(aDxxtype.getId());
		} else {
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.dxxType.undefined.dxx", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;

		}
		return this.saveDxx(invDxx, versionId, false);
		
	}  

}
