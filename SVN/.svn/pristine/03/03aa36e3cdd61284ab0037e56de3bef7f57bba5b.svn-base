package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.catalog.CoreElementFunctRole;
import com.nettom.ace.ucmdb.domain.model.catalog.CoreElementFunctRolePK;
import com.nettom.ace.ucmdb.domain.model.catalog.CoreelementType;
import com.nettom.ace.ucmdb.domain.model.catalog.FunctionalRole;
import com.nettom.ace.ucmdb.domain.model.network.CoreElement;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.repository.version.CoreElementRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.CoreelementTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class CoreElementService extends NetworkElementService<CoreElement, String, CoreElementRepository> {

	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private Level1LinkService level1LinkService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private CoreelementTypeService coreelementTypeService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private CoreElementFunctRoleService coreElementFunctRoleService;
	@Autowired
	private RanLogicalInterfaceService ranLogicalInterfaceService;
	@Autowired
	private FunctionalRoleService functionalRoleService;

	@Transactional
	public CoreElement saveCoreElement(InvCoreElement invCoreElement, String versionId, boolean csvImport)
			throws UcmdbException {
		CoreElement coreElementBean = null;
		if (invCoreElement.getId() != null) {
			coreElementBean = loadById(invCoreElement.getId());

			if (coreElementBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Core Element"));
			}
		} else {
			coreElementBean = new CoreElement(getIdStatic());
			invCoreElement.setId(coreElementBean.getId());
		}

		validateNameAndObjectId(invCoreElement, versionId);
		coreElementBean.setName(invCoreElement.getName());
		coreElementBean.setObjectId(invCoreElement.getObjectId());
		netStatusService.setStatus(coreElementBean, invCoreElement.getInvNetStatus(),
				invCoreElement.getProvisionedDate());
		coreElementBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());

		String currentSiteId = coreElementBean.getSite();
		Site currentSite = null;
		if (currentSiteId != null) {
			try {
				currentSite = versionService.getSite(versionId, currentSiteId);
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
		}

		Site newSite = null;
		if (invCoreElement.getSiteId() != null) {
			try {
				newSite = siteService.loadById(invCoreElement.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}

		if (newSite == null && invCoreElement.getId() != null) {

			newSite = currentSite;
			invCoreElement.setSiteId(currentSiteId);
		} else if (newSite == null) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
		CoreelementType coreelementType = null;
		if (invCoreElement.getTypeId() != null)
			coreelementType = coreelementTypeService.loadById(invCoreElement.getTypeId());
		if (coreelementType == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.coreelementType.undefined.coreelement",
					invCoreElement.getTypeName(), invCoreElement.getObjectId()));
		CoreelementType existingType = null;
		if (coreElementBean != null && coreElementBean.getType() != null) {
			existingType = coreelementTypeService.loadById(coreElementBean.getType());
		}
		if (invCoreElement.getId() != null)
			physicalConfigurationService.removePhysicalConfiguration(invCoreElement, existingType, coreelementType);
		Boolean isTypeChanged = false;
		if(existingType == null || !existingType.getId().equals(coreelementType.getId())) {
			isTypeChanged = true;
		}
		if (!coreelementType.getId().equals(coreElementBean.getType())) {
			coreElementBean.setType(coreelementType.getId());	
 		}

		if (!coreElementBean.getType().equals(invCoreElement.getTypeId())) {
			if (versionService.checkIfTransmissionLinksAreAlreadyConnected(coreElementBean.getId(),
					coreElementBean.getVersionId()))
				throw new ValidationException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.edit.node.transmissionLinkAlreadyConnected",
								coreElementBean.getType(), coreElementBean.getName(), coreElementBean.getId()));
		}

		List<CoreElementFunctRole> coreElementFunctRoles = new ArrayList<CoreElementFunctRole>();

		Set<FunctionalRole> invFunctionalRoles = invCoreElement.getFunctionalRoles();
		CoreElementFunctRole coreElementFunctRole = null;
		for (FunctionalRole invFunctionalRole : invFunctionalRoles) {
			coreElementFunctRole = new CoreElementFunctRole();
			CoreElementFunctRolePK coreElementFunctRolePK = new CoreElementFunctRolePK();
			coreElementFunctRolePK.setCoreElementId(coreElementBean.getId());
			coreElementFunctRolePK.setFunctionalRoleId(invFunctionalRole.getId());
			coreElementFunctRole.setId(coreElementFunctRolePK);
			coreElementFunctRoles.add(coreElementFunctRole);
		}

		coreElementBean.setSite(invCoreElement.getSiteId());
		coreElementBean.setOperator(invCoreElement.getOperatorId());
		coreElementBean.setVersionId(versionId);
		siteService.updateSiteBean(coreElementBean, currentSite, newSite);
		
		coreElementBean= save(coreElementBean);
		
		coreElementFunctRoleService.deleteByCoreElementId(invCoreElement.getId());
		if (!coreElementFunctRoles.isEmpty()) {
			coreElementFunctRoleService.saveAll(coreElementFunctRoles);
		}

		
		if (isTypeChanged) {
			physicalConfigurationService.useTemplateAndSave(invCoreElement, versionId, coreelementType.getTypeModel(), coreelementType.getDefaultBoardType());
		}
		return coreElementBean;

	}

	@Transactional
	public void deleteCoreElement(InvCoreElement invCoreElement) throws UcmdbException {

		CoreElement coreElement = null;

		if (invCoreElement.getId() != null) {
			coreElement = loadById(invCoreElement.getId());
			if (coreElement == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Core Element"));
			}
		}
		if (coreElement != null) {
			historyDeletedItemService.considerItem(coreElement);
			warehouseHistoryTrackerService.considerItem(coreElement);
			decomissionedItemService.considerDeleteNode(invCoreElement, coreElement.getVersionId());

			Set<String> modifiedNodes = new HashSet<String>();
			modifiedNodes.add(coreElement.getId());

			List<Level1Link> l1list = level1LinkService.getL1Link(coreElement.getId(), coreElement.getVersionId());

			// remove from network

			Iterator<Level1Link> l1iter = l1list.iterator();
			while (l1iter.hasNext()) {
				Level1Link l1 = (Level1Link) l1iter.next();
				if (l1 != null)
					level1LinkService.deleteL1Link(l1, coreElement.getVersionId());
			}

			trafficManager.redimensionNodes(modifiedNodes, coreElement.getVersionId());
			trafficManager.deleteTrafficRow(invCoreElement, coreElement.getVersionId());
			trafficManager.processAfterDimension(invCoreElement, coreElement.getVersionId());
			ranLogicalInterfaceService.deleteConnectedInterfaces(invCoreElement.getId(), invCoreElement.getVersionId(),
					invCoreElement.getNodeType());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invCoreElement, coreElement.getVersionId());// to
																													// be
																													// complete
																													// later
																													// (applyReRouting,findLinkForReRouting)
			ipAddressingService.deleteIpNode(coreElement.getID_NPT(), coreElement.getVersionId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(coreElement.getId(), coreElement.getVersionId(),
					coreElement.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
					.deleteElementAdditionalInfo(coreElement, coreElement.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(coreElement.getVersionId(), coreElement.getId());

			delete(coreElement);
			siteComponentService.saveSiteComponent(coreElement, coreElement.getVersionId());
		} else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}

	}

	public CoreElement createCoreElement(String id, String name, String siteId, String type, String versionId)
			throws UcmdbException {
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvCoreElement invCoreElement = new InvCoreElement();

		invCoreElement.setName(name);
		invCoreElement.setObjectId(id);
		invCoreElement.setVersionId(versionId);

		if (site.getNptView() != null) {
			invCoreElement.setSiteId(site.getNptView().getId());
			invCoreElement.setSiteObjectId(site.getNptView().getObjectId());
			invCoreElement.setSiteName(site.getNptView().getName());
			invCoreElement.setVersionId(site.getVersionId());
		}

		CoreelementType coreElementType = coreelementTypeService.findByName(type);

		if (coreElementType != null) {
			invCoreElement.setTypeCategory(coreElementType.getTypeCategory());
			invCoreElement.setTypeId(coreElementType.getId());
		} else
			throw new UcmdbException("Undefined CoreElement type for " + name);

		CoreElement result = saveCoreElement(invCoreElement, versionId, false);
		return result;
	}

}
