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
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.GgsnType;
import com.nettom.ace.ucmdb.domain.model.network.Ggsn;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.repository.version.GgsnRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.GgsnTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class GgsnService extends NetworkElementService<Ggsn, String, GgsnRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private Level1LinkService level1LinkService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private SgsnService sgsnService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private GgsnTypeService ggsnTypeService;
	@Autowired
	private NetStatusService netStatusService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;

	@Transactional
	public Ggsn saveGgsn(InvGgsn invGgsn, String versionId, boolean csImport) throws UcmdbException {

		Ggsn ggsnBean = null;
		if (invGgsn.getId() != null) {
			ggsnBean = loadById(invGgsn.getId());
			if (ggsnBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "ggsn"));
			}
		} else {
			ggsnBean = new Ggsn(getIdStatic());
		}

		validateNameAndObjectId(invGgsn, versionId);
		ggsnBean.setName(invGgsn.getName());
		ggsnBean.setObjectId(invGgsn.getObjectId());
		ggsnBean.setVersionId(versionId);
		netStatusService.setStatus(ggsnBean, invGgsn.getInvNetStatus(), invGgsn.getProvisionedDate());
		ggsnBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());

		Site site = null;
		if (invGgsn.getSiteId() != null) {
			try {
				site = siteService.loadById(invGgsn.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}

		Site currentSite = null;

		if (ggsnBean.getSite() != null) {
			try {
				currentSite = siteService.loadById(ggsnBean.getSite());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}
		if (site != null) {
			GgsnType ggsnType = null;
			if (invGgsn.getTypeId() != null) {
				ggsnType = ggsnTypeService.loadById(invGgsn.getTypeId());
			}
			if (ggsnType == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.ggsnType.undefined.mss",
						invGgsn.getTypeName(), invGgsn.getObjectId()));

			if (!ggsnType.getId().equals(ggsnBean.getType())) {
				ggsnBean.setType(ggsnType.getId());
				invGgsn.setId(ggsnBean.getId());

			}

			GgsnType extingType = null;
			if (ggsnBean != null && ggsnBean.getType() != null) {
				extingType = ggsnTypeService.loadById(ggsnBean.getType());
			}
			if (invGgsn.getId() != null)
				physicalConfigurationService.removePhysicalConfiguration(invGgsn, extingType, ggsnType);

			ggsnBean.setSite(invGgsn.getSiteId());
			ggsnBean.setVersionId(versionId);
			ggsnBean.setGgsnType(ggsnType.getId());
			siteService.updateSiteBean(ggsnBean, currentSite, site);
			ggsnBean.setMaxNbThroughput(invGgsn.getMaxNbThroughput());

			return save(ggsnBean);
		}

		return null;
	}

	@Transactional
	public void deleteGgsn(InvGgsn invGgsn) throws UcmdbException {

		Ggsn ggsn = null;
		if (invGgsn.getId() != null) {
			ggsn = loadById(invGgsn.getId());
			if (ggsn == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "ggsn"));
			}
		}

		if (ggsn != null) {
			historyDeletedItemService.considerItem(ggsn);
			warehouseHistoryTrackerService.considerItem(ggsn);
			decomissionedItemService.considerDeleteNode(invGgsn, invGgsn.getVersionId());

			List<Level1Link> l1list = level1LinkService.getL1Link(ggsn.getId(), ggsn.getVersionId());
			// remove from network
			Iterator<Level1Link> l1iter = l1list.iterator();
			while (l1iter.hasNext()) {
				Level1Link l1 = (Level1Link) l1iter.next();
				if (l1 != null)
					level1LinkService.deleteL1Link(l1, ggsn.getVersionId());
			}

			deleteParentGGSN(ggsn.getID_NPT(), ggsn.getVersionId());
			circuitService.deleteNodeCircuitForNode(ggsn.getId(), ggsn.getVersionId(), ggsn.getNeType());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invGgsn, invGgsn.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(ggsn.getID_NPT());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(ggsn.getId(), ggsn.getVersionId(),
					ggsn.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(ggsn,
					ggsn.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(ggsn.getVersionId(), ggsn.getId());

			delete(ggsn);

			siteComponentService.saveSiteComponent(ggsn, ggsn.getVersionId());
		} else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}

	private void deleteParentGGSN(String ggsnId, String versionId) throws UcmdbException {
		sgsnService.deleteParentGGSN(ggsnId, versionId);
	}

	public String validateAndUpdateStatusInfos(Followed serverInstance, NetStatus netStatus, SubNetStatus subNetStatus,
			boolean csvImport) {
		StringBuffer errorBuffer = new StringBuffer();
		try {
			netStatusService.updateStatusInfos(serverInstance, netStatus, subNetStatus, csvImport);

		} catch (Exception e) {
			errorBuffer.append(e.getMessage() + "\n");
		}
		return errorBuffer.toString();
	}

	@Transactional
	public void saveDimensioningGgsn(InvGgsn invNode, String versionId) throws UcmdbException {
		validateInvNode(invNode);
		Ggsn ggsn = null;
		if (invNode.getId() != null) {
			ggsn = loadById(invNode.getId());
			if (ggsn == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Ggsn"));
			}
		} else {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Ggsn"));
		}

		ggsn.setMaxNbThroughput(invNode.getMaxNbThroughput() != null ? invNode.getMaxNbThroughput().intValue() : null);
		save(ggsn);
	}
	
	private void validateInvNode(InvGgsn invNode) throws UcmdbException {
	    if (invNode.getMaxNbThroughput() != null && invNode.getMaxNbThroughput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # Throughput"));
	    }
	}

	@Transactional
	public void saveNetworkingGgsn(InvGgsn invNode, String versionId) throws UcmdbException {
	    Ggsn ggsn = loadById(invNode.getId());
	    if (ggsn == null) {
	        throw new NoElementFoundException(
	            UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Ggsn"));
	    }
	    
    	Set<String> currentHlrHssIds = invNode.getServedHlrHss().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentHlrHssIds,PossibleNodeType.GGSN, PossibleNodeType.HLR);
	    manageLogicalConnections(invNode,versionId,currentHlrHssIds,PossibleNodeType.GGSN,PossibleNodeType.HSS);

    	Set<String> currentSgsnIds = invNode.getServedSgsn().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentSgsnIds,PossibleNodeType.GGSN,PossibleNodeType.SGSN);

	    save(ggsn);
	}
	
	public Ggsn createGgsn(String id, String name, String siteObjectId, String type, String versionId) throws UcmdbException {
		return createGgsn(id, name, siteObjectId, type, versionId, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
	}
	
	public Ggsn createGgsn(String id, String name, String siteObjectId, String type, String versionId, Long nbSimActiveGprsUsers100, Long nbSimActiveGprsUsers95, Long nbSimActiveGprsUsers98,
	        Float gprsDlTrputSimulation100, Float gprsDlTrputSimulation95, Float gprsDlTrputSimulation98, Long nbSimUmtsPsUsers100, Long nbSimUmtsPsUsers95, Long nbSimUmtsPsUsers98,
	        Float psDlTrput100, Float psDlTrput95, Float psDlTrput98, Long nbSimHsdpaUsers100, Long nbSimHsdpaUsers95, Long nbSimHsdpaUsers98) throws UcmdbException
	{
		InvGgsn aGGSN = new InvGgsn();
		aGGSN.setName(name);
		aGGSN.setNbSimActiveGprsUsers100(nbSimActiveGprsUsers100);
		aGGSN.setNbSimActiveGprsUsers95(nbSimActiveGprsUsers95);
		aGGSN.setNbSimActiveGprsUsers98(nbSimActiveGprsUsers98);
		aGGSN.setGprsDlTrputSimulation100(gprsDlTrputSimulation100);
		aGGSN.setGprsDlTrputSimulation95(gprsDlTrputSimulation95);
		aGGSN.setGprsDlTrputSimulation98(gprsDlTrputSimulation98);
		aGGSN.setNbSimUmtsPsUsers100(nbSimUmtsPsUsers100);
		aGGSN.setNbSimUmtsPsUsers95(nbSimUmtsPsUsers95);
		aGGSN.setNbSimUmtsPsUsers98(nbSimUmtsPsUsers98);
		aGGSN.setPsDlTrput100(psDlTrput100);
		aGGSN.setPsDlTrput95(psDlTrput95);
		aGGSN.setPsDlTrput98(psDlTrput98);
		aGGSN.setNbSimHsdpaUsers100(nbSimHsdpaUsers100);
		aGGSN.setNbSimHsdpaUsers95(nbSimHsdpaUsers95);
		aGGSN.setNbSimHsdpaUsers98(nbSimHsdpaUsers98);
		aGGSN.setVersionId(versionId);
		aGGSN.setObjectId(id);

		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		
		if (site == null)
			site = new Site(0, 0);


	
		if (site.getNptView() != null) {
			aGGSN.setSiteId(site.getNptView().getId());
			aGGSN.setSiteObjectId(site.getNptView().getObjectId());
			aGGSN.setSiteName(site.getNptView().getName());
			aGGSN.setVersionId(site.getVersionId());
		}
		
		GgsnType typeBean = ((GgsnType) ggsnTypeService.findByName(type));
		if(typeBean != null)
		{
			aGGSN.setTypeCategory(typeBean.getTypeCategory());
			aGGSN.setTypeId(typeBean.getId());		}
		else
		{
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.ggsnType.undefined.ggsn", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			
		}
		
		return this.saveGgsn(aGGSN, versionId, false);
	}
	
	public void testGGSN(String objectId, String name, Site aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.ggsn.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		Ggsn existeGgsn = null;
		Site existeSite = UcmdbServiceProvider.getInstance().getSiteService().loadById(aSite.getID_NPT());
		existeGgsn = null;
		try {
			existeGgsn = findByObjectIdAndVersionId(objectId, versionId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if(existeGgsn != null)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.ggsn.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(existeSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.GGSN);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.ggsn.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(objectId != null && objectId.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.ggsn.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
		
	}
	
}
