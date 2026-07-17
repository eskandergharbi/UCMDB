package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.MscType;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.Msc;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBsc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.domain.repository.version.MscRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.MscTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class MscService extends NetworkElementService<Msc, String, MscRepository> {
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
	private BscService bscServices;
	@Autowired
	private RncService rncServices;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private LogicalConnectionService logicalConnectionService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private MscTypeService mscTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private TrafficManager trafficManager;

	@Transactional
	public Msc saveMsc(InvMsc invMsc, String versionId, boolean csImport) throws UcmdbException {

		Msc mscBean = null;
		if (invMsc.getId() != null) {
			mscBean = loadById(invMsc.getId());
			if (mscBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "msc"));
			}
		} else {
			mscBean = new Msc();
			mscBean.setId(getIdStatic());
			invMsc.setId(mscBean.getId());
		}

		validateNameAndObjectId(invMsc, versionId);
		mscBean.setName(invMsc.getName());
		mscBean.setObjectId(invMsc.getObjectId());
		mscBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(mscBean, invMsc.getInvNetStatus(), invMsc.getProvisionedDate());

		Site currentSite = versionService.getSite(versionId, invMsc.getSiteId());
		Site newSite = null;
		if (invMsc.getSiteId() != null && !invMsc.getSiteId().isEmpty())
			newSite = siteService.loadById(invMsc.getSiteId());
		if (newSite != null) {

			mscBean.setSite(newSite.getId());
			mscBean.setVersionId(newSite.getVersionId());

			MscType mscTypeBean = null;
			if (invMsc.getTypeId() != null)
				mscTypeBean = mscTypeService.loadById(invMsc.getTypeId());

			MscType currentType = null;
			if (mscBean.getType() != null) {
				currentType = mscTypeService.loadById(mscBean.getType());
			}

			if (mscTypeBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.mscType.undefined.msc",
						invMsc.getType().getName(), invMsc.getName()));
			}
			invMsc.setVersionId(versionId);
			physicalConfigurationService.removePhysicalConfiguration(invMsc, currentType, mscTypeBean);
			Boolean isTypeChanged = false;
			if(currentType == null || !currentType.getId().equals(mscTypeBean.getId())) {
				isTypeChanged = true;
			}
			if (!mscTypeBean.equals(currentType)) {
				mscBean.setMscType(mscTypeBean.getId());
			}

			if (!invMsc.getName().equals(mscBean.getName())) {
				trafficManager.renameTrafficUnitForNode(mscBean.getID_NPT(), mscBean.getName(), invMsc.getName(),
						versionId, true);
				if (!csImport)
					trafficManager.processAfterDimension(invMsc, versionId);
			}

			mscBean.setMscType(mscTypeBean.getId());
			siteService.updateSiteBean(mscBean, currentSite, newSite);
			
			mscBean= save(mscBean);
			if(isTypeChanged) {
				physicalConfigurationService.useTemplateAndSave(invMsc, versionId, mscTypeBean.getTypeModel(), mscTypeBean.getDefaultBoardType());

			}
			return mscBean;
		}

		throw new UcmdbException(UcmdbI18nManager.getTextParam("error.updateSite.checkNotNull"));
	}

	@Transactional
	public void deleteMsc(InvMsc invMsc) throws UcmdbException {

		Msc mscBean = null;
		if (invMsc.getId() != null) {
			mscBean = loadById(invMsc.getId());
			if (mscBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "msc"));
			}
		}
		if (mscBean != null) {
			historyDeletedItemService.considerItem(mscBean);
			warehouseHistoryTrackerService.considerItem(mscBean);
			decomissionedItemService.considerDeleteNode(mscBean, mscBean.getVersionId());

			List<Level1Link> l1list = level1LinkService.getL1Link(mscBean.getId(), mscBean.getVersionId());

			// remove from network graph
			versionService.removeNode(mscBean.getVersionId(), mscBean);// to be complete removeNode
			// remove from network

			Iterator<Level1Link> l1iter = l1list.iterator();
			while (l1iter.hasNext()) {
				Level1Link l1 = (Level1Link) l1iter.next();
				if (l1 != null)
					level1LinkService.deleteL1Link(l1, mscBean.getVersionId());
			}

			deleteMSCforBscsAndRncs(mscBean.getID_NPT(), mscBean.getVersionId());
			ipAddressingService.deleteIpNode(mscBean.getId(), mscBean.getVersionId());
			circuitService.deleteNodeCircuitForNode(invMsc, invMsc.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invMsc, invMsc.getVersionId());
			logicalConnectionService.deleteLogicalConnections(mscBean.getId(), mscBean.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(mscBean.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(mscBean.getId(), mscBean.getVersionId(),
					mscBean.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(mscBean,
					mscBean.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(mscBean.getVersionId(), mscBean.getId());
			delete(mscBean);
			siteComponentService.saveSiteComponent(mscBean, mscBean.getVersionId());
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));

	}

	private void deleteMSCforBscsAndRncs(String nodeId, String versionId) {

		List<Bsc> bscs = bscServices.findAnyMatching(QBsc.bsc.msc.eq(nodeId).and(QBsc.bsc.versionId.eq(versionId)));
		List<Rnc> rncs = rncServices.findAnyMatching(QRnc.rnc.msc.eq(nodeId).and(QRnc.rnc.versionId.eq(versionId)));
		try {
			for (Bsc bsc : bscs) {
				bsc.setMsc(null);
				;
				bscServices.save(bsc);
			}
			for (Rnc rnc : rncs) {
				rnc.setMsc(null);
				rncServices.save(rnc);
			}
		} catch (Exception e) {
			getLogger().error(e.getMessage());
		}
	}

	@Transactional
	public void saveDimensioningMsc(InvMsc invNode, String versionId) throws UcmdbException {
		validateInvNode(invNode);
		Msc msc = null;
		if (invNode.getId() != null) {
			msc = loadById(invNode.getId());
			if (msc == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Msc"));
			}
		} else {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Msc"));
		}

		msc.setMaxNbErlangs(invNode.getMaxNbErlangs() != null ? invNode.getMaxNbErlangs().floatValue() : null);
		msc.setMaxNbCsSubscribers(
				invNode.getMaxNbCsSubscribers() != null ? invNode.getMaxNbCsSubscribers().longValue() : null);
		msc.setMaxBscs(invNode.getMaxBscs() != null ? invNode.getMaxBscs().intValue() : null);
		msc.setMaxRncs(invNode.getMaxRncs() != null ? invNode.getMaxRncs().intValue() : null);
		msc.setMaxPagingCap(invNode.getMaxPagingCap() != null ? invNode.getMaxPagingCap().intValue() : null);
		msc.setMscBhca(invNode.getMscBhca() != null ? invNode.getMscBhca().intValue() : null);

		msc.setMax2GNbErlangs(invNode.getMax2GNbErlangs() != null ? invNode.getMax2GNbErlangs().floatValue() : null);
		msc.setMaxNb2GCells(invNode.getMaxNb2GCells() != null ? invNode.getMaxNb2GCells().longValue() : null);
		msc.setMaxNb2GCsSubscribers(
				invNode.getMaxNb2GCsSubscribers() != null ? invNode.getMaxNb2GCsSubscribers().longValue() : null);
		msc.setMaxNbBcchSdcch(invNode.getMaxNbBcchSdcch() != null ? invNode.getMaxNbBcchSdcch().longValue() : null);
		msc.setMaxNbTrxs(invNode.getMaxNbTrxs() != null ? invNode.getMaxNbTrxs().longValue() : null);
		msc.setMaxNbErlangs4each2GLA(
				invNode.getMaxNbErlangs4each2GLA() != null ? invNode.getMaxNbErlangs4each2GLA().floatValue() : null);
		msc.setMaxNb2GCells4eachLA(
				invNode.getMaxNb2GCells4eachLA() != null ? invNode.getMaxNb2GCells4eachLA().longValue() : null);
		msc.setMaxNbCsSubscribers4each2GLA(
				invNode.getMaxNbCsSubscribers4each2GLA() != null ? invNode.getMaxNbCsSubscribers4each2GLA().longValue()
						: null);
		msc.setMaxNbBcchSdcch4eachLA(
				invNode.getMaxNbBcchSdcch4eachLA() != null ? invNode.getMaxNbBcchSdcch4eachLA().longValue() : null);
		msc.setMaxNbTrx4eachLA(invNode.getMaxNbTrx4eachLA() != null ? invNode.getMaxNbTrx4eachLA().longValue() : null);

		// Set 3G-specific limits
		msc.setMax3GNbErlangs(invNode.getMax3GNbErlangs() != null ? invNode.getMax3GNbErlangs().floatValue() : null);
		msc.setMaxNb3GCells(invNode.getMaxNb3GCells() != null ? invNode.getMaxNb3GCells().longValue() : null);
		msc.setMaxNb3GCsSubscribers(
				invNode.getMaxNb3GCsSubscribers() != null ? invNode.getMaxNb3GCsSubscribers().longValue() : null);
		msc.setMaxNbErlangs4each3GLA(
				invNode.getMaxNbErlangs4each3GLA() != null ? invNode.getMaxNbErlangs4each3GLA().floatValue() : null);
		msc.setMaxNb3GCells4eachLA(
				invNode.getMaxNb3GCells4eachLA() != null ? invNode.getMaxNb3GCells4eachLA().longValue() : null);
		msc.setMaxNbCsSubscribers4each3GLA(
				invNode.getMaxNbCsSubscribers4each3GLA() != null ? invNode.getMaxNbCsSubscribers4each3GLA().longValue()
						: null);

		save(msc);
	}

	private void validateInvNode(InvMsc invNode) throws UcmdbException {
		if (invNode.getMaxNbErlangs() != null && invNode.getMaxNbErlangs() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of Erlangs"));
		}

		if (invNode.getMaxNbCsSubscribers() != null && invNode.getMaxNbCsSubscribers() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of CS Subscribers"));
		}

		if (invNode.getMaxBscs() != null && invNode.getMaxBscs() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of BSCs"));
		}

		if (invNode.getMaxRncs() != null && invNode.getMaxRncs() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of RNCs"));
		}

		if (invNode.getMaxPagingCap() != null && invNode.getMaxPagingCap() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Paging Capacity"));
		}

		if (invNode.getMscBhca() != null && invNode.getMscBhca() < 0) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "MSC BHCA"));
		}

		if (invNode.getMax2GNbErlangs() != null && invNode.getMax2GNbErlangs() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max 2G # of Erlangs"));
		}

		if (invNode.getMaxNb2GCells() != null && invNode.getMaxNb2GCells() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of 2G Cells"));
		}

		if (invNode.getMaxNb2GCsSubscribers() != null && invNode.getMaxNb2GCsSubscribers() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of 2G CS Subscribers"));
		}

		if (invNode.getMaxNbBcchSdcch() != null && invNode.getMaxNbBcchSdcch() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of BCCH SDCCH"));
		}

		if (invNode.getMaxNbTrxs() != null && invNode.getMaxNbTrxs() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of TRXs"));
		}

		if (invNode.getMaxNbErlangs4each2GLA() != null && invNode.getMaxNbErlangs4each2GLA() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Erlangs for each 2G Location Area"));
		}

		if (invNode.getMaxNb2GCells4eachLA() != null && invNode.getMaxNb2GCells4eachLA() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of 2G Cells for each Location Area"));
		}

		if (invNode.getMaxNbCsSubscribers4each2GLA() != null && invNode.getMaxNbCsSubscribers4each2GLA() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of CS Subscribers for each 2G Location Area"));
		}

		if (invNode.getMaxNbBcchSdcch4eachLA() != null && invNode.getMaxNbBcchSdcch4eachLA() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of BCCH SDCCH for each Location Area"));
		}

		if (invNode.getMaxNbTrx4eachLA() != null && invNode.getMaxNbTrx4eachLA() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of TRX for each Location Area"));
		}

		if (invNode.getMax3GNbErlangs() != null && invNode.getMax3GNbErlangs() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max 3G # of Erlangs"));
		}

		if (invNode.getMaxNb3GCells() != null && invNode.getMaxNb3GCells() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of 3G Cells"));
		}

		if (invNode.getMaxNb3GCsSubscribers() != null && invNode.getMaxNb3GCsSubscribers() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of 3G CS Subscribers"));
		}

		if (invNode.getMaxNbErlangs4each3GLA() != null && invNode.getMaxNbErlangs4each3GLA() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Erlangs for each 3G Location Area"));
		}

		if (invNode.getMaxNb3GCells4eachLA() != null && invNode.getMaxNb3GCells4eachLA() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of 3G Cells for each Location Area"));
		}

		if (invNode.getMaxNbCsSubscribers4each3GLA() != null && invNode.getMaxNbCsSubscribers4each3GLA() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max # of CS Subscribers for each 3G Location Area"));
		}
	}

	@Transactional
	public void saveNetworkingMsc(InvMsc invNode, String versionId) throws UcmdbException {
		Msc msc = loadById(invNode.getId());
		if (msc == null) {
			throw new NoElementFoundException(
					UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Msc"));
		}

		Set<String> currentHlrHssIds = invNode.getServingHlrHss().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentHlrHssIds, PossibleNodeType.MSC, PossibleNodeType.HLR);
		manageLogicalConnections(invNode, versionId, currentHlrHssIds, PossibleNodeType.MSC, PossibleNodeType.HSS);

		Set<String> currentMscMssIds = invNode.getConnectedMscMss().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentMscMssIds, PossibleNodeType.MSC, PossibleNodeType.MSC);
		manageLogicalConnections(invNode, versionId, currentMscMssIds, PossibleNodeType.MSC, PossibleNodeType.MSS);

		Set<String> currentMgwIds = invNode.getServedMgw().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentMgwIds, PossibleNodeType.MSC, PossibleNodeType.MME);

		Set<String> currentSgsnIds = invNode.getConnectedSgsn().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentSgsnIds, PossibleNodeType.MSC, PossibleNodeType.GGSN);

		Set<String> currentBscIds = invNode.getServedBsc().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentBscIds, PossibleNodeType.MSC, PossibleNodeType.BSC);

		Set<String> currentRncIds = invNode.getServedRnc().stream().map(node -> node.getId())
				.collect(Collectors.toSet());
		manageLogicalConnections(invNode, versionId, currentRncIds, PossibleNodeType.MSC, PossibleNodeType.RNC);

		msc.setMscPool(invNode.getMscPool());

		save(msc);
	}

	public Msc createMsc(String id, String name, String siteObjectId, String type, String versionId)
			throws UcmdbException {
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvMsc invNode = new InvMsc();

		invNode.setName(name);
		invNode.setObjectId(id);
		invNode.setVersionId(versionId);

		if (site.getNptView() != null) {
			invNode.setSiteId(site.getNptView().getId());
			invNode.setSiteObjectId(site.getNptView().getObjectId());
			invNode.setSiteName(site.getNptView().getName());
			invNode.setVersionId(site.getVersionId());
		}

		MscType nodeType = mscTypeService.findByName(type);

		if (nodeType != null) {
			invNode.setTypeCategory(nodeType.getTypeCategory());
			invNode.setTypeId(nodeType.getId());
		} else
		{
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.mscType.undefined.msc", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			
		}
		return saveMsc(invNode, versionId, false);
	}

}
