package com.nettom.ace.ucmdb.domain.service.network;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.MiscTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.domain.repository.network.MiscTrafficRepository;
import com.nettom.ace.ucmdb.domain.service.CircuitService;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.LogicalInterfaceService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementDumpService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.domain.service.SiteComponentService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class MiscTrafficService extends NetworkElementService<MiscTraffic, String, MiscTrafficRepository>{
	
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SiteService siteService;
	
	@Transactional
	public void saveMiscTraffic(InvMiscTraffic invMiscTraffic, String versionId,boolean csvImport) throws UcmdbException {
		MiscTraffic miscTrafficBean = null;
		
		if (invMiscTraffic.getId() != null) {
			miscTrafficBean = loadById(invMiscTraffic.getId());

			if (miscTrafficBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Core Element"));
			}
		} else {
			miscTrafficBean = new MiscTraffic(getIdStatic());
		}
		
		validateNameAndObjectId(invMiscTraffic, versionId);
		miscTrafficBean.setName(invMiscTraffic.getName());
		miscTrafficBean.setObjectId(invMiscTraffic.getObjectId());
		miscTrafficBean.setModel(invMiscTraffic.getModel());
		netStatusService.setStatus(miscTrafficBean, invMiscTraffic.getInvNetStatus(),
				invMiscTraffic.getProvisionedDate());
		miscTrafficBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		
		if (invMiscTraffic.getId() != null) {
			physicalConfigurationService.removePhysicalConfiguration(invMiscTraffic, null, null);
			
			// TODO add type
			physicalConfigurationService.useTemplateAndSave(invMiscTraffic, versionId, null);
		}
		String currentSiteId = miscTrafficBean.getSite();
		Site currentSite = null;
		if (currentSiteId != null) {
			try {
				currentSite = versionService.getSite(versionId, currentSiteId);
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
		}

		Site newSite = null;
		if (invMiscTraffic.getSiteId() != null) {
			try {
				newSite = siteService.loadById(invMiscTraffic.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}
		
		if (newSite == null && invMiscTraffic.getId() != null) {

			newSite = currentSite;
			invMiscTraffic.setSiteId(currentSiteId);
		} else if (newSite == null) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}	
		miscTrafficBean.setSite(invMiscTraffic.getSiteId());
		miscTrafficBean.setVersionId(versionId);
		siteService.updateSiteBean(miscTrafficBean, currentSite, newSite);
		save(miscTrafficBean);
	}
	@Transactional
	public void deleteMiscTraffic(InvMiscTraffic invMiscTraffic) throws UcmdbException{
		
		MiscTraffic miscTraffic = null;

		if (invMiscTraffic.getId() != null) {
			miscTraffic = loadById(invMiscTraffic.getId());
			if (miscTraffic == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Misc Traffic"));
			}
		}
		if (miscTraffic != null) {
			
			historyDeletedItemService.considerItem(miscTraffic);
			warehouseHistoryTrackerService.considerItem(miscTraffic);
			decomissionedItemService.considerDeleteNode(invMiscTraffic, miscTraffic.getVersionId());
			circuitService.deleteNodeCircuitForNode(invMiscTraffic, invMiscTraffic.getVersionId());
			versionService.removeNode(miscTraffic.getVersionId(), miscTraffic);
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invMiscTraffic, invMiscTraffic.getVersionId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(miscTraffic.getId(), miscTraffic.getVersionId(),miscTraffic.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(miscTraffic,miscTraffic.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(miscTraffic.getVersionId(),miscTraffic.getId());
			
			delete(miscTraffic);
			
			siteComponentService.saveSiteComponent(miscTraffic, miscTraffic.getVersionId());
		}else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}
	@ToBeImplemented
	public MiscTraffic getMiscByObjectID(String versionId, String neId) throws UcmdbException {
		return null;
	}
}