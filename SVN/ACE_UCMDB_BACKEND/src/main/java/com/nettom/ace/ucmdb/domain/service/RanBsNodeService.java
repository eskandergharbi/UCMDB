package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.RanBsNodeType;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.RanBsNode;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.fourg.Role4G;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2G;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Role3G;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.domain.repository.version.RanBsNodeRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.RanBsNodeTypeService;
import com.nettom.ace.ucmdb.domain.service.view.InvBtsService;
import com.nettom.ace.ucmdb.domain.service.view.InvENodeBService;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeBService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class RanBsNodeService extends NetworkElementService<RanBsNode, String, RanBsNodeRepository> {

	@Autowired
	private NetStatusService netStatusService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private RanBsNodeTypeService ranBsNodeTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private InvBtsService invBtsService;
	@Autowired
	private BTSService bTSService;
	@Autowired
	private InvNodeBService invNodeBService;
	@Autowired
	private NodeBService nodeBService;
	@Autowired
	private InvENodeBService invENodeBService;
	@Autowired
	private ENodeBService eNodeBService;

	@Transactional
	public void deleteRanBs(InvRanBsNode invRanBsNode) throws UcmdbException {

		RanBsNode ranBsNodeBean = null;
		if (invRanBsNode.getId() != null) {
			ranBsNodeBean = loadById(invRanBsNode.getId());
			if (ranBsNodeBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "RanBs"));
			}
		}

		if (ranBsNodeBean != null) {

			historyDeletedItemService.considerItem(ranBsNodeBean);
			warehouseHistoryTrackerService.considerItem(ranBsNodeBean);
			decomissionedItemService.considerDeleteNode(ranBsNodeBean, ranBsNodeBean.getVersionId());
			circuitService.deleteNodeCircuitForNode(invRanBsNode, invRanBsNode.getVersionId());
			ipAddressingService.deleteIpNode(ranBsNodeBean.getID_NPT(), ranBsNodeBean.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invRanBsNode, invRanBsNode.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(ranBsNodeBean.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(ranBsNodeBean.getId(), ranBsNodeBean.getVersionId(),
					ranBsNodeBean.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
					.deleteElementAdditionalInfo(ranBsNodeBean, ranBsNodeBean.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(ranBsNodeBean.getVersionId(),
					ranBsNodeBean.getId());
			deleteBts(ranBsNodeBean);
			deleteNodeB(ranBsNodeBean);
			deleteENodeB(ranBsNodeBean);
			delete(ranBsNodeBean);
			siteComponentService.saveSiteComponent(ranBsNodeBean, ranBsNodeBean.getVersionId());
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}

	private void deleteBts(RanBsNode ranBsNode) throws UcmdbException {
		InvBts invBts = null;
		if (ranBsNode.getId() != null) {
			invBts = invBtsService.findByRoleContainer(ranBsNode.getId(), ranBsNode.getVersionId());
		}
		if (invBts != null) {
			bTSService.deleteBts(invBts);
		}
	}

	private void deleteNodeB(RanBsNode ranBsNode) throws UcmdbException {
		InvNodeB invNodeB = null;
		if (ranBsNode.getId() != null) {
			invNodeB = invNodeBService.findByRoleContainer(ranBsNode.getId(), ranBsNode.getVersionId());
		}

		if (invNodeB != null) {
			nodeBService.deleteNodeB(invNodeB);
		}
	}

	private void deleteENodeB(RanBsNode ranBsNode) throws UcmdbException {
		InvENodeB invENodeB = null;
		if (ranBsNode.getId() != null) {
			invENodeB = invENodeBService.findByRoleContainer(ranBsNode.getId(), ranBsNode.getVersionId());
		}

		if (invENodeB != null) {
			eNodeBService.deleteENodeB(invENodeB);
		}
	}

	@Transactional
	public RanBsNode  saveRanBs(InvRanBsNode invRanBsNode, String versionId, boolean csImport)
			throws UcmdbException, UcmdbWarning {
		RanBsNode ranBsNodeBean = null;
		if (invRanBsNode.getId() != null) {
			ranBsNodeBean = loadById(invRanBsNode.getId());
			if (ranBsNodeBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "RanBs"));
			}
		} else {
			ranBsNodeBean = new RanBsNode();
			ranBsNodeBean.setId(getIdStatic());
			invRanBsNode.setId(ranBsNodeBean.getId());
		}
		validateNameAndObjectId(invRanBsNode, versionId);
		ranBsNodeBean.setName(invRanBsNode.getName());
		ranBsNodeBean.setObjectId(invRanBsNode.getObjectId());
		ranBsNodeBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(ranBsNodeBean, invRanBsNode.getInvNetStatus(), invRanBsNode.getProvisionedDate());

		Site currentSite = versionService.getSite(versionId, invRanBsNode.getSiteId());
		Site newSite = null;
		if (invRanBsNode.getSiteId() != null && !invRanBsNode.getSiteId().isEmpty())
			newSite = siteService.loadById(invRanBsNode.getSiteId());
		if (newSite != null) {
			ranBsNodeBean.setSite(newSite.getId());
			ranBsNodeBean.setVersionId(newSite.getVersionId());

			RanBsNodeType aRanBsType = null;
			if (invRanBsNode.getTypeId() != null) {
				try {
					aRanBsType = ranBsNodeTypeService.loadById(invRanBsNode.getTypeId());
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			if (aRanBsType == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.RanBsNodeType.undefined.RanBs",
						invRanBsNode.getTypeName(), invRanBsNode.getObjectId()));

			RanBsNodeType currentType = null;
			if (ranBsNodeBean.getType() != null) {
				ranBsNodeTypeService.loadById(ranBsNodeBean.getType());
			}
			physicalConfigurationService.removePhysicalConfiguration(invRanBsNode, currentType, aRanBsType);
			Boolean isTypeChanged = false;
			if(currentType == null || !currentType.getId().equals(aRanBsType.getId())) {
				isTypeChanged = true;
			}
			if (!aRanBsType.getId().equals(ranBsNodeBean.getType())) {
				ranBsNodeBean.setType(aRanBsType.getId());
			}
			ranBsNodeBean.setSoftwareVersion(invRanBsNode.getSoftwareVersion());
			ranBsNodeBean.setAdditionalInformation(invRanBsNode.getAdditionalInformation());
			ranBsNodeBean.setExternalCode(invRanBsNode.getExternalCode());
			ranBsNodeBean.setTechnologySupported(invRanBsNode.getTechnologySupported());
			siteService.updateSiteBean(ranBsNodeBean, currentSite, newSite);
			ranBsNodeBean = save(ranBsNodeBean);
			if(isTypeChanged)
				physicalConfigurationService.useTemplateAndSave(invRanBsNode, versionId, aRanBsType.getTypeModel(), aRanBsType.getDefaultBoardType());
			
			InvBts oldRole2G = invBtsService.findByRoleContainer(invRanBsNode.getId(), versionId);
			// Role2G
			if (invRanBsNode.getRole2G() != null && oldRole2G == null) {

				try {
					invRanBsNode.getRole2G().setRoleContainer(ranBsNodeBean.getId());
					invRanBsNode.getRole2G().setInvSite(invRanBsNode.getInvSite());
					Role2G role2G = bTSService.createRole2G(invRanBsNode.getRole2G(), versionId);
				} catch (Exception e) {
					getLogger().error(e.getMessage());
				}

			} else if (invRanBsNode.getRole2G() != null && oldRole2G != null) {
				invRanBsNode.getRole2G().setId(oldRole2G.getId());
				bTSService.saveBts(invRanBsNode.getRole2G(), versionId);
			} else if (invRanBsNode.getRole2G() == null && oldRole2G != null) {
				bTSService.deleteBts(oldRole2G);
			}
			InvNodeB oldRole3G = invNodeBService.findByRoleContainer(ranBsNodeBean.getId(), versionId);
			// Role3G

			if (invRanBsNode.getRole3G() != null && oldRole3G == null) {
				invRanBsNode.getRole3G().setRoleContainer(ranBsNodeBean.getId());
				invRanBsNode.getRole3G().setInvSite(invRanBsNode.getInvSite());
				Role3G role3G = nodeBService.createRole3G(invRanBsNode.getRole3G(), versionId);
			} else if (invRanBsNode.getRole3G() != null && oldRole3G != null) {
				invRanBsNode.getRole3G().setId(oldRole3G.getId());
				nodeBService.saveNodeB(invRanBsNode.getRole3G(), versionId, csImport);
			} else if (invRanBsNode.getRole3G() == null && oldRole3G != null) {
				nodeBService.deleteNodeB(oldRole3G);
			}

			// Role4G
			InvENodeB oldRole4G = invENodeBService.findByRoleContainer(ranBsNodeBean.getId(), versionId);
			if (invRanBsNode.getRole4G() != null && oldRole4G == null) {
				invRanBsNode.getRole4G().setRoleContainer(ranBsNodeBean.getId());
				invRanBsNode.getRole4G().setInvSite(invRanBsNode.getInvSite());
				Role4G role4G = eNodeBService.createRole4G(invRanBsNode.getRole4G(), versionId);
			} else if (invRanBsNode.getRole4G() != null && oldRole4G != null) {
				invRanBsNode.getRole4G().setId(oldRole4G.getId());
				eNodeBService.saveENodeB(invRanBsNode.getRole4G(), versionId, csImport);
			} else if (invRanBsNode.getRole4G() == null && oldRole4G != null) {
				eNodeBService.deleteENodeB(oldRole4G);
			}
			/*
			 * if(csImport) {
			 * ranBsNodeBean.setSoftwareVersion(invRanBsNode.getSoftwareVersion());
			 * ranBsNodeBean.setAdditionalInformation(invRanBsNode.getAdditionalInformation(
			 * ));
			 * ranBsNodeBean.setTechnologySupported(invRanBsNode.getTechnologySupported());
			 * }
			 */
			return ranBsNodeBean;

		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));

	}

	public RanBsNode createRanBs(String id, String name, String siteObjectId, String type, String parent1,
			String parent2, String softVer, String techSupported, String addInfo, String versionId) throws UcmdbException, UcmdbWarning {
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvRanBsNode invNode = new InvRanBsNode();

		invNode.setName(name);
		invNode.setObjectId(id);
		invNode.setVersionId(versionId);

		if (site.getNptView() != null) {
			invNode.setSiteId(site.getNptView().getId());
			invNode.setSiteObjectId(site.getNptView().getObjectId());
			invNode.setSiteName(site.getNptView().getName());
			invNode.setVersionId(site.getVersionId());
		}

		RanBsNodeType nodeType = ranBsNodeTypeService.findRanBsTypeByName(type);

		if (nodeType != null) {
			invNode.setTypeCategory(nodeType.getTypeCategory());
			invNode.setTypeId(nodeType.getId());
		} else {
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.ranBsType.undefined.ranBs", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
		}

		return saveRanBs(invNode, versionId, false);
	}

}
