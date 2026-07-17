package com.nettom.ace.ucmdb.domain.service.network;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.XdslBoxType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.XDSLBox;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.domain.repository.network.XdslBoxRepository;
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
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.domain.service.catalog.XdslBoxTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
public class XdslBoxService extends NetworkElementService<XDSLBox, String, XdslBoxRepository> {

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
	private CircuitTrafficService circuitTrafficService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private XdslBoxTypeService xdslBoxTypeService;

	@Transactional
	public XDSLBox saveXdslBox(InvXDSLBox node, String versionId, boolean csvImport) throws UcmdbException {
		XDSLBox xdslBoxBean = null;

		if (node.getId() != null) {
			xdslBoxBean = versionService.getXDSLBox(versionId, node.getId());
			if (xdslBoxBean == null)
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Adm"));
		} else {
			xdslBoxBean = new XDSLBox();
			xdslBoxBean.setId(getIdStatic());
		}
		
		validateNameAndObjectId(node, versionId);

		if (node.getName() != null && node.getName().length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.less.characters"));

		if (node.getObjectId() != null && node.getObjectId().length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("Xdsl Box", "ucmdb.exception.id.less.characters"));

		Site site = versionService.getSite(versionId, node.getSiteId());
		if (site == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("Xdsl Box", "ucmdb.exception.site.notFound"));

		XdslBoxType xdslBoxType = xdslBoxTypeService.loadById(node.getTypeId());

		if (xdslBoxType == null) {
			String type = node.getType() == null ? "" : node.getType().getName();
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.xdslBoxType.undefined.xdslBox",
					node.getType().getName(), node.getName()));
		}
		XdslBoxType xdslBoxType_ = xdslBoxTypeService.loadById(xdslBoxBean.getType());

		if (!xdslBoxType.getId().equals(xdslBoxBean.getType())) {
			xdslBoxBean.setType(xdslBoxType.getId());
					}
		
		Site site_ = versionService.getSite(versionId, xdslBoxBean.getSite());
		
		siteService.updateSiteBean(xdslBoxBean, site_, site);
		physicalConfigurationService.removePhysicalConfiguration(node, xdslBoxType_, xdslBoxType);
		Boolean isTypeChanged = false;
		if(xdslBoxType_ == null || !xdslBoxType_.getId().equals(xdslBoxType.getId())) {
			isTypeChanged = true;
		}
		node.setId(xdslBoxBean.getId());
		
		xdslBoxBean.setName(node.getName());
		xdslBoxBean.setObjectId(node.getObjectId());
		xdslBoxBean.setVersionId(versionId);
		xdslBoxBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(xdslBoxBean, node.getInvNetStatus(), node.getProvisionedDate());
		xdslBoxBean.setSite(site.getId());
		
		xdslBoxBean= save(xdslBoxBean);
		if(isTypeChanged) {
			physicalConfigurationService.useTemplateAndSave(node, versionId, xdslBoxType.getTypeModel(), xdslBoxType.getDefaultBoardType());
		}
		return xdslBoxBean;
	}

	@Transactional
	public void deleteXdslBox(InvXDSLBox node) throws UcmdbException {
		XDSLBox xdslBox = null;
		if (node != null)
			xdslBox = loadById(node.getId());
		if (xdslBox != null) {
			historyDeletedItemService.considerItem(xdslBox);
			warehouseHistoryTrackerService.considerItem(xdslBox);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());
			circuitTrafficService.deleteCircuitAndCircuitDestForNode(node);
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(node, xdslBox.getVersionId());

//			Site asite = versionService.getSite(versionId,idu.getSite().getID_NPT());
//			if(asite != null)
//			{
//				asite.releaseIndex(idu.getOnSiteNumber());
//				VersionUpdateManager.getInstance().addSite(versionId, asite);
//				 VersionBeanManager.getInstance().setVersion(versionService.getVersion(versionId)).checkAndAutoAddODFCabinetsForSite(versionId,
//				 asite.getID_NPT());
//			}

			pointTemplateElementsService.deleteRelatedPointTemplateElements(xdslBox.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(node.getId(), node.getVersionId(),
					xdslBox.getNeType());
			elementAdditionalInfoService.deleteElementAdditionalInfo(xdslBox, xdslBox.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(xdslBox.getVersionId(), xdslBox.getId());
			delete(xdslBox);
			siteComponentService.saveSiteComponent(xdslBox, xdslBox.getVersionId());
		}
	}
	@ToBeImplemented
	public XDSLBox getXDSLBoxByObjectID(String versionId, String neId) throws UcmdbException {
	return null;
	}
}
