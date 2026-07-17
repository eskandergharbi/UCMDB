package com.nettom.ace.ucmdb.domain.service.network;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.manager.ConnectionAndPortsManager;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.IduType;
import com.nettom.ace.ucmdb.domain.model.catalog.MduType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.network.MDU;
import com.nettom.ace.ucmdb.domain.model.network.MultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.QMDU;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.domain.repository.network.MduRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementDumpService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.PointTemplateElementsService;
import com.nettom.ace.ucmdb.domain.service.SiteComponentService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.TrafficManager;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.domain.service.catalog.MduTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
@Transactional(readOnly = true)
public class MduService extends NetworkElementService<MDU, String, MduRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private MduTypeService mduTypeService;
	@Autowired
	private SiteService siteService;

	@Autowired
	private ConnectionAndPortsManager connectionAndPortsManager;

	@Transactional
	public MDU saveMdu(InvMdu invNode, boolean csvImport, String versionId) throws UcmdbException {
		MDU mdu = null;

		if (invNode != null) {

			if (invNode.getId() == null) {
				mdu = new MDU(getIdStatic());
				mdu.setVersionId(versionId);
				mdu.setNeType(PossibleNodeType.MDU);
			} else {
				mdu = loadById(invNode.getId());
				if (mdu == null) {
					throw new NoElementFoundException(
							UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));
				}
			}
			validateNameAndObjectId(invNode, versionId);

			// Check the site
			Site site = versionService.getSite(versionId, invNode.getSiteId());
			if (site == null) {

				throw new NoElementFoundException(UcmdbI18nManager.getText("ucmdb.exception.site.notFound"));
			}

			MduType mduType = mduTypeService.loadById(invNode.getTypeId());
			if (mduType == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.mduType.undefined.mdu",
						invNode.getTypeName(), invNode.getName()));
			}

			mdu.setSite(invNode.getSiteId());
			mdu.setType(invNode.getTypeId());
			mdu.setName(invNode.getName());
			mdu.setObjectId(invNode.getObjectId());
			mdu.setParentId(invNode.getParentId());
			mdu.setVersionId(versionId);
			if (invNode.getExchangeCode() != null && !invNode.getExchangeCode().trim().isEmpty()) {
				Collection<OspConnection> ospConnections = versionService.getOspConnectionByNode1OrNode2(
						mdu.getID_NPT(),versionId);
				if (ospConnections.size() == 0)
					mdu.getNptView().setExchangeCode(invNode.getExchangeCode());
			}
			save(mdu);
		}
		return mdu;
	}

	@Transactional
	public void deleteMdu(InvMdu node, String versionId) throws UcmdbException {
		if (node != null && versionId != null) {
			MDU mdu = versionService.getMdu(versionId, node.getId());
			if (mdu != null) {

				historyDeletedItemService.considerItem(mdu);
				warehouseHistoryTrackerService.considerItem(mdu);
				decomissionedItemService.considerDeleteNode(node, versionId);
				versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, mdu.getVersionId());
				pointTemplateElementsService.deleteRelatedPointTemplateElements(mdu.getId());
				elementAdditionalInfoService.deleteElementAdditionalInfo(mdu, mdu.getVersionId());
				networkElementDumpService.deleteNetworkElementDumpByNode(mdu.getVersionId(), mdu.getId());
				delete(mdu);
				siteComponentService.saveSiteComponent(mdu, mdu.getVersionId());

				Collection<MDU> mdus = findAnyMatching(QMDU.mDU.parentId.eq(mdu.getId()));

				for (MDU m : mdus) {
					m.setParentId(null);
				}
				saveAll(mdus);

				deleteSubscriberConnectivity(mdu, versionId);
			} else {
				throw new NoElementFoundException("Mdu Not found  : " + node.getName());

			}
		}

	}

	private void deleteSubscriberConnectivity(MDU mdu, String versionId) throws UcmdbException {
		connectionAndPortsManager.deleteSubscriberConnectivity(mdu.getId(), versionId);

	}

	public void removeParentIdByMta(MultiTechnologyAccess mta, String versionId) {
		Collection<MDU> mdus = findAnyMatching(QMDU.mDU.parentId.eq(mta.getId()));

		for (MDU mdu : mdus) {
			mdu.setParentId(null);
		}
		saveAll(mdus);

	}

	@ToBeImplemented
	public MDU getMduByObjectId(String versionId, String neId) throws UcmdbException {
		return null;
	}

	public MDU createMdu(String id, String name, String siteObjectId, String type, String parentObjectId,
			String versionId) throws UcmdbException {

		InvMdu invMdu = new InvMdu();

		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		invMdu.setName(name);
		invMdu.setObjectId(id);
		invMdu.setVersionId(versionId);

		if (site.getNptView() != null) {
			invMdu.setSiteId(site.getNptView().getId());
			invMdu.setSiteObjectId(site.getNptView().getObjectId());
			invMdu.setSiteName(site.getNptView().getName());
			invMdu.setVersionId(site.getVersionId());
		}

		MduType aIduTypeBean = mduTypeService.findMduTypeByName(type);
		if (aIduTypeBean != null) {
			invMdu.setTypeCategory(aIduTypeBean.getTypeCategory());
			invMdu.setTypeId(aIduTypeBean.getId());
		} else {
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.missing.fields"));
			e.setCat(Category.MISSING_DATA);
			throw e;
		}
		return this.saveMdu(invMdu, false, versionId);
	}

}
