package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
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
import com.nettom.ace.ucmdb.domain.model.catalog.MmeType;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.fourg.MME;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.repository.version.MMERepository;
import com.nettom.ace.ucmdb.domain.service.catalog.MmeTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class MMEService extends NetworkElementService<MME, String, MMERepository> {

	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private ENodeBService eNodeBService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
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
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private MmeTypeService mmeTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;

	@Transactional
	public MME saveMme(InvMme invMme, String versionId, boolean csImport) throws UcmdbException {

		MME mmeBean = null;
		if (invMme.getId() != null) {
			mmeBean = loadById(invMme.getId());
			if (mmeBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "mme"));
			}
		} else {
			mmeBean = new MME();
			mmeBean.setId(getIdStatic());
			invMme.setId(mmeBean.getId());
		}

		validateNameAndObjectId(invMme, versionId);
		mmeBean.setName(invMme.getName());
		mmeBean.setObjectId(invMme.getObjectId());
		mmeBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(mmeBean, invMme.getInvNetStatus(), invMme.getProvisionedDate());

		Site currentSite = versionService.getSite(versionId, invMme.getSiteId());
		Site newSite = null;
		if (invMme.getSiteId() != null && !invMme.getSiteId().isEmpty())
			newSite = siteService.loadById(invMme.getSiteId());

		if (newSite != null) {
			mmeBean.setSite(newSite.getId());
			mmeBean.setVersionId(newSite.getVersionId());

			MmeType mmeTypeBean = null;
			if (invMme.getTypeId() != null)
				mmeTypeBean = mmeTypeService.loadById(invMme.getTypeId());

			MmeType currentType = null;
			if (mmeBean.getType() != null) {
				currentType = mmeTypeService.loadById(mmeBean.getType());
			}

			if (mmeTypeBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.mmeType.undefined.mme",
						invMme.getType().getName(), invMme.getName()));
			}
			invMme.setVersionId(versionId);
			physicalConfigurationService.removePhysicalConfiguration(invMme, currentType, mmeTypeBean);
			Boolean isTypeChanged = false;
			if(currentType == null || !currentType.getId().equals(mmeTypeBean.getId())) {
				isTypeChanged = true;
			}
			if (!mmeTypeBean.equals(currentType)) {
				mmeBean.setType(mmeTypeBean.getId());
				
			}

			mmeBean.setType(mmeTypeBean.getId());
			mmeBean.setOperator(mmeBean.getOperator());
			siteService.updateSiteBean(mmeBean, currentSite, newSite);
			
			mmeBean= save(mmeBean);
			if(isTypeChanged)
			{
				physicalConfigurationService.useTemplateAndSave(invMme, versionId, mmeTypeBean.getTypeModel(), mmeTypeBean.getDefaultBoardType());
			}
			return mmeBean;
		}
		return null;
	}

	@Transactional
	public void deleteMme(InvMme invMme) throws UcmdbException {

		MME mmeBean = null;
		if (invMme.getId() != null) {
			mmeBean = loadById(invMme.getId());
			if (mmeBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "mme"));
			}
		}

		if (mmeBean != null) {
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invMme, invMme.getVersionId());
			deleteParentSGWMME(mmeBean.getId(), mmeBean.getNeType().name(), mmeBean.getVersionId());
			historyDeletedItemService.considerItem(mmeBean);
			warehouseHistoryTrackerService.considerItem(mmeBean);
			decomissionedItemService.considerDeleteNode(mmeBean, mmeBean.getVersionId());
			ipAddressingService.deleteIpNode(mmeBean.getID_NPT(), mmeBean.getVersionId());
			circuitService.deleteNodeCircuitForNode(invMme, invMme.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invMme, invMme.getVersionId());
			try {
				deleteById(mmeBean.getID_NPT());
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
			pointTemplateElementsService.deleteRelatedPointTemplateElements(mmeBean.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(mmeBean.getId(), mmeBean.getVersionId(),
					mmeBean.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(mmeBean,
					mmeBean.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(mmeBean.getVersionId(), mmeBean.getId());

			delete(mmeBean);
			siteComponentService.saveSiteComponent(mmeBean, mmeBean.getVersionId());
		}
	}

	private void deleteParentSGWMME(String mmeId, String nodeType, String versionId) {
		eNodeBService.deleteParentSGWMME(mmeId, nodeType, versionId);
	}

	@Transactional
	public void saveNetworkingMme(InvMme invNode, String versionId) throws UcmdbException {
		MME mme = loadById(invNode.getId());
		if (mme == null) {
			throw new NoElementFoundException(
					UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Mme"));
		}

		Set<String> currentTacIds = invNode.getTrackingArea().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentTacIds, PossibleNodeType.MME, PossibleNodeType.TAC);

		Set<String> currentENodeBIds = invNode.getServedENodeB().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentENodeBIds, PossibleNodeType.MME, PossibleNodeType.eNodeB);

		Set<String> currentSgwIds = invNode.getServedSgw().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentSgwIds, PossibleNodeType.MME, PossibleNodeType.SGW);

		Set<String> currentHssIds = invNode.getServedHss().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentHssIds, PossibleNodeType.MME, PossibleNodeType.HSS);

		Set<String> currentMmeIds = invNode.getServedMme().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentMmeIds, PossibleNodeType.MME, PossibleNodeType.MME);

		Set<String> currentSgsnIds = invNode.getServedSgsn().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentSgsnIds, PossibleNodeType.MME, PossibleNodeType.SGSN);

		Set<String> currentMssIds = invNode.getServedMss().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentMssIds, PossibleNodeType.MME, PossibleNodeType.MSS);

		save(mme);
	}

	public void testMme(String objectId, String name, Site aSite, String type, String versionId) throws UcmdbException {
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.mme.missing.data", name);
		boolean added = true;
		if (name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		MME existeMme = null;
		Site existeSite = UcmdbServiceProvider.getInstance().getSiteService().loadById(aSite.getID_NPT());
		existeMme = findByObjectIdAndVersionId(objectId, versionId);

		if (existeMme != null) {
			message = UcmdbI18nManager.getText("ucmdb.exception.mme.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if (existeSite == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.MME);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if (name != null && name.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.exception.mme.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (objectId != null && objectId.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.exception.mme.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		MmeType mmeTypeBean = null;
		if (type != null)
			mmeTypeBean = UcmdbServiceProvider.getInstance().getMmeTypeService().findMmeTypeByName(type);
		if (null == mmeTypeBean) {
			message = I18nManager.getTextParam("ucmdb.exception.mme.type.undefined", existeMme.getMmeType());
			cat = Category.UNDEFINED_TYPE;
			added = false;
		}
		if (!added) {
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}

	}

	public MME createMme(String objId, String name, String siteObjId, String mmeType, String ethVcMapping,
			String versionId) throws UcmdbException {

		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvMme invNode = new InvMme();

		invNode.setName(name);
		invNode.setObjectId(objId);
		invNode.setVersionId(versionId);

		if (site.getNptView() != null) {
			invNode.setSiteId(site.getNptView().getId());
			invNode.setSiteObjectId(site.getNptView().getObjectId());
			invNode.setSiteName(site.getNptView().getName());
			invNode.setVersionId(site.getVersionId());
		}

		invNode.setEthVCMapping(ethVcMapping);

		MmeType nodeType = mmeTypeService.findMmeTypeByName(mmeType);

		if (nodeType != null) {
			invNode.setTypeCategory(nodeType.getTypeCategory());
			invNode.setTypeId(nodeType.getId());
		} else {

			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.mmeType.undefined.mme",
					invNode.getType() != null ? invNode.getType().getName() : "", invNode.getObjectId()));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;

		}
		return saveMme(invNode, versionId, false);
	}

}
