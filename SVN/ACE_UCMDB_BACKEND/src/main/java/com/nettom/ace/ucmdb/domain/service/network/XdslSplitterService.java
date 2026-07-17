package com.nettom.ace.ucmdb.domain.service.network;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.XDSLSplitterType;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.XDSLSplitter;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CCInformation;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.domain.repository.network.XdslSplitterRepository;
import com.nettom.ace.ucmdb.domain.service.CCInformationService;
import com.nettom.ace.ucmdb.domain.service.CircuitTrafficService;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementDumpService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.domain.service.PointTemplateElementsService;
import com.nettom.ace.ucmdb.domain.service.SiteComponentService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.TrafficManager;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.domain.service.catalog.XDSLSplitterTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class XdslSplitterService extends NetworkElementService<XDSLSplitter, String, XdslSplitterRepository> {

	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private CircuitTrafficService circuitTrafficService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private CCInformationService cCInformationService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private XDSLSplitterTypeService xdslSplitterTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;

	@Transactional
	public XDSLSplitter saveXDSLSplitter(InvXDSLSplitter invXDSLSplitter, String versionId, boolean csvImport)
			throws UcmdbException {

		if (invXDSLSplitter == null)
			throw new UcmdbException("xDSL Splitter " + invXDSLSplitter + ": Null entity!", NeTypes.XDSL_SPLITTER,
					Category.MISSING_DATA);
		if (invXDSLSplitter.getVersionId() == null)
			throw new UcmdbException("xDSL Splitter " + invXDSLSplitter + ": Missing version ID!",
					NeTypes.XDSL_SPLITTER, Category.MISSING_DATA);
		if (invXDSLSplitter.getSiteId() == null)
			throw new UcmdbException("xDSL Splitter " + invXDSLSplitter + ": Missing Site!", NeTypes.XDSL_SPLITTER,
					Category.MISSING_SITE);
		if (invXDSLSplitter.getObjectId() == null)
			throw new UcmdbException("xDSL Splitter " + invXDSLSplitter + ": Missing Object ID!", NeTypes.XDSL_SPLITTER,
					Category.MISSING_DATA);
		if (invXDSLSplitter.getName() == null)
			throw new UcmdbException("xDSL Splitter " + invXDSLSplitter + ": Missing Name!", NeTypes.XDSL_SPLITTER,
					Category.MISSING_DATA);
		/*
		 * if(invXDSLSplitter.getNptView() == null) throw new
		 * UcmdbException("xDSL Splitter " + invXDSLSplitter + ": Missing View!",
		 * NeTypes.XDSL_SPLITTER, Category.MISSING_DATA);
		 */
		if (invXDSLSplitter.getType() == null)
			throw new UcmdbException("xDSL Splitter " + invXDSLSplitter + ": Missing Type!", NeTypes.XDSL_SPLITTER,
					Category.MISSING_TYPE);

		XDSLSplitter xdslSplitterBean = null;
		if (invXDSLSplitter.getId() != null) {
			xdslSplitterBean = loadById(invXDSLSplitter.getId());

			if (xdslSplitterBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "xdslSplitter"));
			}
		} else {
			xdslSplitterBean = new XDSLSplitter();
			xdslSplitterBean.setId(getIdStatic());
			invXDSLSplitter.setId(xdslSplitterBean.getId());
		}

		validateNameAndObjectId(invXDSLSplitter, versionId);

		String currentSiteId = xdslSplitterBean.getSite();
		Site currentSite = null;
		if (currentSiteId != null) {
			try {
				currentSite = versionService.getSite(versionId, currentSiteId);
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
		}

		Site newSite = null;
		if (invXDSLSplitter.getSiteId() != null) {
			try {
				newSite = siteService.loadById(invXDSLSplitter.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}

		if (newSite == null && invXDSLSplitter.getId() != null) {

			newSite = currentSite;
			invXDSLSplitter.setSiteId(currentSiteId);
		} else if (newSite == null) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}

		XDSLSplitterType xdslSplitterType = null;
		if (invXDSLSplitter.getTypeId() != null)
			xdslSplitterType = xdslSplitterTypeService.loadById(invXDSLSplitter.getTypeId());
		if (xdslSplitterType == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.xdslSplitterType.undefined.xdslSplitter",
					invXDSLSplitter.getTypeName(), invXDSLSplitter.getObjectId()));
		XDSLSplitterType existingType = null;
		if (xdslSplitterBean != null && xdslSplitterBean.getType() != null) {
			existingType = xdslSplitterTypeService.loadById(xdslSplitterBean.getType());
		}
		if (invXDSLSplitter.getId() != null)
			physicalConfigurationService.removePhysicalConfiguration(invXDSLSplitter, existingType, xdslSplitterType);
		
		invXDSLSplitter.setId(xdslSplitterBean.getId());

		Boolean isTypeChanged = false;
		if(existingType == null || !existingType.getId().equals(xdslSplitterType.getId())) {
			isTypeChanged = true;
		}
		if (!xdslSplitterType.getId().equals(xdslSplitterBean.getType())) {
			xdslSplitterBean.setType(xdslSplitterType.getId());
		}

		xdslSplitterBean.setName(invXDSLSplitter.getName());
		xdslSplitterBean.setObjectId(invXDSLSplitter.getObjectId());
		netStatusService.setStatus(xdslSplitterBean, invXDSLSplitter.getInvNetStatus(),
				invXDSLSplitter.getProvisionedDate());
		xdslSplitterBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		xdslSplitterBean.setSite(invXDSLSplitter.getSiteId());
		xdslSplitterBean.setVersionId(versionId);
		siteService.updateSiteBean(xdslSplitterBean, currentSite, newSite);
	    xdslSplitterBean=	save(xdslSplitterBean);
		if (isTypeChanged) {
			physicalConfigurationService.useTemplateAndSave(invXDSLSplitter, versionId, xdslSplitterType.getTypeModel(),
					xdslSplitterType.getDefaultBoardType());

		}
		return xdslSplitterBean;
	}

	@Transactional
	public void deleteXDSLSplitter(InvXDSLSplitter invXDSLSplitter) throws UcmdbException {

		XDSLSplitter xdslSplitter = null;

		if (invXDSLSplitter.getId() != null) {
			xdslSplitter = loadById(invXDSLSplitter.getId());
			if (xdslSplitter == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "xdslSplitter"));
			}
		}
		if (xdslSplitter != null) {
			historyDeletedItemService.considerItem(xdslSplitter);
			warehouseHistoryTrackerService.considerItem(xdslSplitter);

			decomissionedItemService.considerDeleteNode(invXDSLSplitter, xdslSplitter.getVersionId());
			circuitTrafficService.deleteCircuitAndCircuitDestForNode(invXDSLSplitter);
			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(xdslSplitter,
					xdslSplitter.getVersionId());
			trafficManager.deleteTrafficForNodes(nodesToDeleteRoute, xdslSplitter.getVersionId());
			trafficManager.deleteLevel1Link(xdslSplitter, xdslSplitter.getVersionId());

			for (TelecomNodeBean<?> node : nodesToDeleteRoute) {
				if (node instanceof CircuitTraffic) {
					circuitTrafficService.deleteCircuitTraffic(node.getID_NPT(), true, xdslSplitter.getVersionId());
				}
			}

			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invXDSLSplitter, xdslSplitter.getVersionId());
			List<CCInformation> ccInformations = cCInformationService.findByNodeIdAndVersionId(xdslSplitter.getId(),
					xdslSplitter.getVersionId());
			for (CCInformation ccInformation : ccInformations) {
				cCInformationService.delete(ccInformation);
			}
			pointTemplateElementsService.deleteRelatedPointTemplateElements(xdslSplitter.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(xdslSplitter.getId(), xdslSplitter.getVersionId(),
					xdslSplitter.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
					.deleteElementAdditionalInfo(xdslSplitter, xdslSplitter.getVersionId());

			networkElementDumpService.deleteNetworkElementDumpByNode(xdslSplitter.getVersionId(), xdslSplitter.getId());
			delete(xdslSplitter);
			siteComponentService.saveSiteComponent(xdslSplitter, xdslSplitter.getVersionId());
		} else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}
	
	public XDSLSplitter getXDSLSplitterByObjectID(String versionId, String neId) throws UcmdbException {
		if (versionId == null || neId == null) {
			throw new UcmdbException("Version ID or NE ID is null");
		}
		XDSLSplitter xdslSplitter = getRepository().findByObjectIdAndVersionId(neId, versionId);
		if (xdslSplitter == null) {
			throw new NoElementFoundException(
					UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "xdslSplitter"));
		}
		return xdslSplitter;
	}
}
