package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;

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
import com.nettom.ace.ucmdb.domain.model.catalog.CoreelementType;
import com.nettom.ace.ucmdb.domain.model.catalog.MfsType;
import com.nettom.ace.ucmdb.domain.model.network.CoreElement;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Mfs;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMfs;
import com.nettom.ace.ucmdb.domain.repository.version.MfsRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.MfsTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class MfsService extends NetworkElementService<Mfs, String, MfsRepository> {

	@Autowired
	private MfsTypeService mfsTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SiteService siteService;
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
	public Mfs saveMfs(InvMfs entity, String versionId, boolean csvImport) throws UcmdbException {
		Mfs mfs = null;
		if (entity.getId() != null) {
			mfs = versionService.getMfs(versionId, entity.getId());

			if (mfs == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found", "Mfs"));
		} else {
			mfs = new Mfs();
			mfs.setId(getIdStatic());
		}
		validateNameAndObjectId(entity, versionId);

		if (entity.getName() != null && entity.getName().length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("Mfs", "ucmdb.exception.name.less.characters"));

		if (entity.getObjectId() != null && entity.getObjectId().length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("Mfs", "ucmdb.exception.id.less.characters"));

		mfs.setName(entity.getName());
		mfs.setObjectId(entity.getObjectId());
		mfs.setVersionId(versionId);
		mfs.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(mfs.getNptView(), entity.getInvNetStatus(),
				entity.toMfs().getNptView().getProvisionedDate());

		MfsType aMfsTypeBean = null;
		if (entity.getTypeId() != null)
			aMfsTypeBean = mfsTypeService.loadById(entity.getTypeId());

		MfsType currentType = null;
		if (mfs.getType() != null) {
			currentType = mfsTypeService.loadById(mfs.getType());
		}
		if (aMfsTypeBean == null) {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.mfsType.undefined.mfs",
					entity.getType().getName(), entity.getName()));
		} else
			mfs.setType(aMfsTypeBean.getId());

		physicalConfigurationService.removePhysicalConfiguration(entity, currentType, aMfsTypeBean);

		Site currentSite = versionService.getSite(versionId, mfs.getSite());
		Site newSite = null;

		if (entity.getSiteId() != null && !entity.getSiteId().isEmpty())
			newSite = siteService.loadById(entity.getSiteId());

		siteService.updateSiteBean(mfs, currentSite, newSite);

		if (newSite != null) {
			mfs.setSite(newSite.getId());
			mfs.setVersionId(newSite.getVersionId());
		}

//		Iterator<MfsPiece> Mfsiter = MfsBean.getMfsPiecesTreemap().values().iterator();
//		while (Mfsiter.hasNext()) {
//			MfsPiece Mfspiece = Mfsiter.next();
//			if (Mfspiece != null) {
//				String pieceName = Mfspiece.getName() == null ? "" : Mfspiece.getName().replace(name, data[1]);
//				if (pieceName != null && pieceName.length() > 100) {
//					NptException e = new NptException(
//							UcmdbI18nManager.getText("exception.mfs.piece.name.less.characters"));
//					e.setCat(Category.LESS_CHARACTTERS);
//					throw e;
//
//				}
//				String pieceObjId = Mfspiece.getObjectId() == null ? ""
//						: Mfspiece.getObjectId().replace(objectid, data[0]);
//				if (pieceObjId != null && pieceObjId.length() > 100) {
//					NptException e = new NptException(
//							UcmdbI18nManager.getText("exception.mfs.piece.name.less.characters"));
//					e.setCat(Category.LESS_CHARACTTERS);
//					throw e;
//
//				}
//				Mfspiece.setName(pieceName);
//				Mfspiece.setObjectId(pieceObjId);
//				addService.updateNodeForMfsPiece(MfsBean, Mfspiece, versionId);
//				// redimension
//				VersionUpdateManager.getInstance().addNode(versionId, Mfspiece);
//			}
//		}
//
//		getAddPersister().addMfs(MfsBean);
//		getVersionRegistry().getMfsRepository().load(version.getID_NPT(),  MfsBean);
//
//		// redimension
//		VersionUpdateManager.getInstance().addNode(versionId, MfsBean);
//		if (!data[1].equals(name)) {
//			result.addTraffic(
//					trafficManager.renameTrafficUnitForNode(MfsBean.getID_NPT(), name, data[1], versionId, false));
//			if (!csImport)
//				trafficManager.processAfterDimension(result, versionId);
//		}

		return save(mfs);
	}

//	@Transactional
	public void deleteMfs(InvMfs node) throws UcmdbException {
		Mfs mfs = null;
		if (node != null)
			mfs = loadById(node.getId());
		if (mfs != null) {
			historyDeletedItemService.considerItem(mfs);
			warehouseHistoryTrackerService.considerItem(mfs);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());
//			checkDeleteMfs(mfs, node.getVersionId(), versionService);
//			TrafficDimensionResult result = new TrafficDimensionResult();
//			Set<String> modifiedNodes = new HashSet<String>();
//			modifiedNodes.add(mfs.getID_NPT());
//			Iterator<MfsPiece> iterator = mfs.getMfsPiecesTreemap().values().iterator();
//			while (iterator.hasNext())
//			{
//				MfsPiece mfspiece = iterator.next();
//				result.addTraffic(trafficManager.deleteRoute(mfspiece, mfs.getID_NPT(), versionId));
//				
//				List<Level1Link> l1list = trafficManager.getL1Link(mfspiece.getID_NPT(), versionId, versionService);
//				
//				Iterator<Level1Link> l1iter = l1list.iterator();
//				while (l1iter.hasNext())
//				{
//					Level1Link l1 = (Level1Link) l1iter.next();
//					if(l1 != null)
//						trafficManager.deleteL1Link(l1, versionId, versionService);
//				}
//				VersionUpdateManager.getInstance().removeNode(versionId, mfspiece);
//			}
//			result.addTraffic(trafficManager.redimensionNodes(modifiedNodes, versionId, result.getTrafficRows(), result.getTrafficRowsToDelete()));
//			result.addTraffic(trafficManager.deleteTrafficRow(result.getTrafficRowsToDelete(), versionId));
//			trafficManager.processAfterDimension(result, versionId);
//			deleteParentMFSForPiece(mfs, versionId, versionService);
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, mfs.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(mfs.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(node.getId(), node.getVersionId(), mfs.getNeType());
			elementAdditionalInfoService.deleteElementAdditionalInfo(mfs, mfs.getVersionId());
			siteComponentService.saveSiteComponent(mfs, mfs.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(mfs.getVersionId(), mfs.getId());
			delete(mfs);
		}
	}

	public void testMfs(String id, String name, Site aSite, String versionId) throws UcmdbException {

		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.mfs.missing.data", name);
		boolean added = true;
		if (name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		Mfs existeMfs = null;
		Site existeSite = UcmdbServiceProvider.getInstance().getSiteService().loadById(aSite.getID_NPT());
		existeMfs = null;
		try {
			existeMfs = loadById(id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (existeMfs != null) {
			message = UcmdbI18nManager.getText("ucmdb.exception.mfs.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if (existeSite == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.MFS);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if (name != null && name.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.exception.mfs.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (id != null && id.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.exception.mfs.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (!added) {
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}

	}

//private boolean checkDeleteMfs(Mfs mfs, String versionId, VersionService versionService) throws NptException {
//		
//		if(mfs != null)
//		{
//			StringBuffer message = new StringBuffer();
//			StringBuffer erromessage = new StringBuffer();
//			
//			for (Bsc bsc : versionService.getBscs(versionId))
//			{
//				for (BscPiece piece : bsc.getPsPieces().values())
//				{
//					if(piece.getParentTelecomComponent() != null && piece.getParentTelecomComponent() instanceof MfsPiece)
//						if(((MfsPiece) piece.getParentTelecomComponent()).getMfs().getId().equals(mfs.getID_NPT()))
//							if(piece.getRouteL1LinkIDsSeparatedwithColon() != null)
//								if(!piece.getRouteL1LinkIDsSeparatedwithColon().equals(""))
//								{
//									erromessage.append(piece.getName() + "\n");
//								}
//				}
//			}
//			
//			if(erromessage.length() > 0)
//				throw new NptException(UcmdbI18nManager.getTextParam("exception.cant.deleted.parentFor", mfs.getName(), erromessage.toString()));
//			if(!mfs.getPcuCardBeanMap().isEmpty())
//				message.append(UcmdbI18nManager.getText("exception.delete.bsc.mfs.pcucard"));
//			if(message.length() > 0)
//				throw new NptException(message.toString());
//			
//			return true;
//		}
//		else
//			throw new NptException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
//	}

	public Mfs createMfs(String id, String name, String siteObjectId, String type, String versionId)
			throws UcmdbException {

		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvMfs invMfs = new InvMfs();

		invMfs.setName(name);
		invMfs.setObjectId(id);
		invMfs.setVersionId(versionId);

		if (site.getNptView() != null) {
			invMfs.setSiteId(site.getNptView().getId());
			invMfs.setSiteObjectId(site.getNptView().getObjectId());
			invMfs.setSiteName(site.getNptView().getName());
			invMfs.setVersionId(site.getVersionId());
		}

		MfsType mfsType = mfsTypeService.findMfsTypeByName(type);

		if (mfsType != null) {
			invMfs.setTypeCategory(mfsType.getTypeCategory());
			invMfs.setTypeId(mfsType.getId());
		} else {
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.mfsType.undefined.mfs", type, id));
	     	e.setCat(Category.UNDEFINED_TYPE);
		   throw e;
		}
		return saveMfs(invMfs, versionId, false);
	}

}
