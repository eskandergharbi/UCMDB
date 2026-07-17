package com.nettom.ace.ucmdb.domain.service.network;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.IpclkType;
import com.nettom.ace.ucmdb.domain.model.network.Ipclk;
import com.nettom.ace.ucmdb.domain.model.network.QIpclk;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIpclk;
import com.nettom.ace.ucmdb.domain.repository.network.IpclkRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementDumpService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.PhysicalConfigurationService;
import com.nettom.ace.ucmdb.domain.service.SiteComponentService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.domain.service.catalog.IpclkTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
public class IpclkService extends NetworkElementService<Ipclk, String, IpclkRepository> {

	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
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
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private IpclkTypeService ipclkTypeService;

	@Transactional
	public void saveIpclk(InvIpclk node, String versionId, boolean csvImport) throws UcmdbException {
		Ipclk ipclk = null;
		if (node.getId() != null) {
			ipclk = loadById(node.getId());
			if (ipclk == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "hlr"));
			}
		} else {
			ipclk = new Ipclk();
			ipclk.setId(getIdStatic());
		}
		
		validateNameAndObjectId(node, versionId);
		
		versionService.fillFromMap(ipclk);
		
		if (node.getName() != null && node.getName().length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.name.less.characters"));

		if (node.getObjectId() != null && node.getObjectId().length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ONT", "ucmdb.exception.id.less.characters"));
		
		Site currentSite = versionService.getSite(versionId, ipclk.getSite());
		Site newSite = null;
	
		if (node.getSiteId() != null && !node.getSiteId().isEmpty())
			newSite = siteService.loadById(node.getSiteId());
		
		if (newSite != null) {
			ipclk.setSite(newSite.getId());
			ipclk.setVersionId(newSite.getVersionId());
		}
		
		siteService.updateSiteBean(ipclk, currentSite, newSite);
		
		ipclk.setName(node.getName());
		ipclk.setObjectId(node.getObjectId());
		ipclk.setVersionId(versionId);
		ipclk.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		
		netStatusService.setStatus(ipclk, node.getInvNetStatus(), node.getProvisionedDate());
		
		Map<String, Object> data = new HashMap<>();
		data.put("netStatus", node.getInvNetStatus());
	    data.put("subNetStatus", node.getSubNetStatus());
	    data.put("provisionedDate", node.getProvisionedDate());

	    versionService.checkAndUpdateStatusElementsOfFollowed(ipclk.getNptView(), data);
		
	    if(newSite != null) {
			IpclkType ipclkTypeBean = null;
			if (node.getTypeId() != null)
				ipclkTypeBean = ipclkTypeService.loadById(node.getTypeId());
			

			if (ipclkTypeBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.ipclkType.undefined.ipclk",
						node.getType().getName(), node.getName()));
			}
			
			ipclk.setType(ipclkTypeBean.getId());

			ipclk.setSite(node.getSiteId());
			ipclk.setVersionId(versionId);
			ipclk.setIpclkType(ipclkTypeBean.getId());
			if(node.getElementNodeId()!=null)
				ipclk.setElementNodeId(node.getElementNodeId());
			node.setId(ipclk.getId());
			save(ipclk);
		}
	}

	@Transactional
	public void deleteIpclk(InvIpclk node) throws UcmdbException {
		Ipclk ipclk = null;
		if (node != null)
			ipclk = loadById(node.getId());
		if (ipclk != null) {
			historyDeletedItemService.considerItem(ipclk);
			warehouseHistoryTrackerService.considerItem(ipclk);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());
			physicalConfigurationService.removeNodeWithConfiguration(node.getVersionId(), node);
			elementAdditionalInfoService.deleteElementAdditionalInfo(ipclk, ipclk.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(ipclk.getVersionId(), ipclk.getId());
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());

			delete(ipclk);

			siteComponentService.saveSiteComponent(ipclk, ipclk.getVersionId());
		}
	}

	public boolean ipclkExist(String versionId, String name, String id) {
	    return !findAnyMatching(
	        QIpclk.ipclk.versionId.eq(versionId)
	            .and(
	                QIpclk.ipclk.name.eq(name)
	                    .or(QIpclk.ipclk.objectId.eq(id))
	            )
	    ).isEmpty();
	}
	public Ipclk getIpclkByObjectId(String versionId, String objectId) {
		QIpclk qIpclk = QIpclk.ipclk;
		return getRepository().findOne(qIpclk.versionId.eq(versionId).and(qIpclk.objectId.eq(objectId))).orElse(null);
	}
}