package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.manager.ConnectionAndPortsManager;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.MultiTechnologyAccessType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.network.MultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.QMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.repository.version.MultiTechnologyAccessRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.MultiTechnologyAccessTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.domain.service.network.MdfService;
import com.nettom.ace.ucmdb.domain.service.network.MduService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
@Transactional(readOnly = true)
public class MultiTechnologyAccessService
extends NetworkElementService<MultiTechnologyAccess, String, MultiTechnologyAccessRepository> {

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
	@Autowired
	private LogicalCircuitService logicalCircuitService;
	@Autowired
	private MduService mduService;
	@Autowired
	private MdfService mdfService;
	@Autowired
	private ConnectionAndPortsManager connectionAndPortsManager;
	@Autowired
	private SiteService siteService;
	@Autowired
	private MultiTechnologyAccessTypeService multiTechnologyAccessServicetype;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private NodeInterfaceService nodeInterfaceService;

	@Transactional
	public MultiTechnologyAccess saveMta(InvMultiTechnologyAccess invNode, String versionId, boolean csvImport) throws UcmdbException {
		MultiTechnologyAccess multiTechnologyAccess = null;
		if (invNode != null) {
			if (invNode.getId() != null)
				multiTechnologyAccess = loadById(invNode.getId());
			else {
				multiTechnologyAccess = new MultiTechnologyAccess(getIdStatic());
			}

			validateNameAndObjectId(invNode, versionId);

			multiTechnologyAccess.setName(invNode.getName());
			multiTechnologyAccess.setObjectId(invNode.getObjectId());
			multiTechnologyAccess.setVersionId(versionId);
			multiTechnologyAccess.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());

			Site site = versionService.getSite(versionId, invNode.getSiteId());
			if (site == null) {
				throw new ValidationException("Site Nt fund");
			}
			MultiTechnologyAccessType newMultiTechnologyAccessType = multiTechnologyAccessServicetype
					.loadById(invNode.getTypeId());
			if (newMultiTechnologyAccessType == null) {
				throw new ValidationException(UcmdbI18nManager.getTextParam("ucmdb.exception.mtaType.undefined.mta",
						invNode.getType().getName(), invNode.getObjectId()));
			} else
				multiTechnologyAccess.setType(invNode.getTypeId());

			if (!multiTechnologyAccess.getType().equals(newMultiTechnologyAccessType.getId())) {
				if (versionService.checkIfTransmissionLinksAreAlreadyConnected(multiTechnologyAccess.getId(),multiTechnologyAccess.getVersionId()))
					throw new ValidationException(
							UcmdbI18nManager.getTextParam("ucmdb.exception.edit.node.transmissionLinkAlreadyConnected",
									multiTechnologyAccess.getType(), multiTechnologyAccess.getName(),
									newMultiTechnologyAccessType.getId()));
				else
					physicalConfigurationService.removePhysicalConfiguration(invNode, newMultiTechnologyAccessType,
							invNode.getType());
			}

			if (invNode.getParentId() != null) {
				MultiTechnologyAccess parent = versionService.getMultiTechnologyAccess(versionId,
						invNode.getParentId());
				if (parent == null) {

					throw new ValidationException(
							UcmdbI18nManager.getText("ucmdb.exception.multiTechnologyAccess.parent.notFound"));
				}
				if (parent.getId().equals(invNode.getId())) {

					throw new ValidationException(
							UcmdbI18nManager.getText("ucmdb.exception.multiTechnologyAccess.parent.invalid"));
				}
			}
			multiTechnologyAccess.setSite(invNode.getSiteId());
			multiTechnologyAccess.setParentId(invNode.getParentId());
			multiTechnologyAccess.setNetStatus(invNode.getNetStatus());
			multiTechnologyAccess.setProvisionedDate(invNode.getProvisionedDate());

			if (invNode.getExchangeCode() != null && !invNode.getExchangeCode().trim().isEmpty()) {
				Collection<OspConnection> ospConnections = versionService.getOspConnectionByNode1OrNode2(
						multiTechnologyAccess.getId(),versionId);
				if (ospConnections.size() == 0 || multiTechnologyAccess.getExchangeCode() == null
						|| multiTechnologyAccess.getExchangeCode().isEmpty())
					multiTechnologyAccess.setExchangeCode(invNode.getExchangeCode());

			}

			return save(multiTechnologyAccess);
		}

		return null;
	}



	@Transactional
	public void deleteMta(InvMultiTechnologyAccess invNode, String versionId) throws UcmdbException {
		if (invNode == null) {
			return;
		}
		MultiTechnologyAccess mta = loadById(invNode.getId());
		if (mta != null) {
			historyDeletedItemService.considerItem(mta);
			warehouseHistoryTrackerService.considerItem(mta);
			decomissionedItemService.considerDeleteNode(invNode, versionId);
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invNode, mta.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(mta.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(invNode.getId(), invNode.getVersionId(),
					mta.getNeType());
			elementAdditionalInfoService.deleteElementAdditionalInfo(mta, mta.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(mta.getVersionId(), mta.getId());
			delete(mta);
			siteComponentService.saveSiteComponent(mta, mta.getVersionId());
			updateDependentMdu(mta, versionId);
			updateDependentMdf(mta, versionId);
			updateDependentMta(mta, versionId);
			deleteSubscriberConnectivity(mta.getId(), versionId);

		} else {
			throw new NoElementFoundException("Mta Not found  : " + invNode.getName());
		}

	}

	private void deleteSubscriberConnectivity(String id, String versionId) throws UcmdbException {
		connectionAndPortsManager.deleteSubscriberConnectivity(id, versionId);

	}

	private void updateDependentMta(MultiTechnologyAccess mta, String versionId) {
		mduService.removeParentIdByMta(mta, versionId);

	}

	private void updateDependentMdf(MultiTechnologyAccess mta, String versionId) {
		mdfService.removeParentIdByMta(mta, versionId);

	}

	private void updateDependentMdu(MultiTechnologyAccess mta, String versionId) {
		Collection<MultiTechnologyAccess> mtas = findAnyMatching(
				QMultiTechnologyAccess.multiTechnologyAccess.parentId.eq(mta.getId()));

		for (MultiTechnologyAccess multiTechnologyAccess : mtas) {
			multiTechnologyAccess.setParentId(null);
		}
		saveAll(mtas);
	}
	
	public boolean MultiTechnologyAccessExists(String id, String name, String objectId) {
		Optional<MultiTechnologyAccess> e = getRepository().findByObjectIdAndNameIgnoreCase(objectId, name);

		
		if (e.isPresent())
			return !e.get().getId().equals(id);

		return false;
	}
	
	public MultiTechnologyAccess createMultiTechnologyAccess(String id, String name, String siteObjectId, String type, String versionId) throws UcmdbException{
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvMultiTechnologyAccess invMfs = new InvMultiTechnologyAccess();

		invMfs.setName(name);
		invMfs.setObjectId(id);
		invMfs.setVersionId(versionId);

		if (site.getNptView() != null) {
			invMfs.setSiteId(site.getNptView().getId());
			invMfs.setSiteObjectId(site.getNptView().getObjectId());
			invMfs.setSiteName(site.getNptView().getName());
			invMfs.setVersionId(site.getVersionId());
		}

		MultiTechnologyAccessType mfsType = multiTechnologyAccessServicetype.findByName(type);

		if (mfsType != null) {
			invMfs.setTypeCategory(mfsType.getTypeCategory());
			invMfs.setTypeId(mfsType.getId());
		} else {	
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.multiTechnologyAccess.undefined.multiTechnologyAccess", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
		}

		return saveMta(invMfs, versionId, false);	
	}
}
