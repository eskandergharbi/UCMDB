package com.nettom.ace.ucmdb.domain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.GNodeBType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.fiveg.GNodeB;
import com.nettom.ace.ucmdb.domain.model.network.fiveg.QGNodeB;
import com.nettom.ace.ucmdb.domain.model.network.fiveg.Role5G;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGNodeB;
import com.nettom.ace.ucmdb.domain.repository.version.GNodeBRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.GNodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class GNodeBService extends NetworkElementService<GNodeB, String, GNodeBRepository> {

	@Autowired
	private NetStatusService netStatusService;
	@Autowired
	private GNodeBTypeService gnodeBTypeService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private NetworkElementConnectionService networkElementConnectionService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalConnectionService logicalConnectionService;

	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;

	@Transactional
	public void saveGNodeB(InvGNodeB invGNodeB, String versionId, Boolean csvimprt) throws UcmdbException {
		GNodeB gNodeB = null;
		if (invGNodeB != null) {
			if (invGNodeB.getId() != null) {
				gNodeB = loadById(invGNodeB.getId());
				if (gNodeB == null) {
					throw new NoElementFoundException(
							UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "GNodeB"));

				}

			} else {
				gNodeB = new GNodeB();
				gNodeB.setId(getIdStatic());
			}
			validateNameAndObjectId(invGNodeB, versionId);

			// Check the site
			Site site = siteService.loadById(invGNodeB.getSiteId());
			if (site == null) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.site.notFound"));
				e.setCat(Category.INVALID_SITE);
				throw e;
			}
			
			Site oldSite = null;
			if (gNodeB.getSite() != null) {
				siteService.loadById(gNodeB.getSite());
			}
			siteService.updateSiteBean(gNodeB, oldSite, site);

			// Check the type
			GNodeBType gnodebType = null;
			try {
				gnodebType = UcmdbServiceProvider.getInstance().getgNodeBTypeService().findGNodeBTypeByName(invGNodeB.getTypeName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			if (gnodebType == null) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam(
						"ucmdb.exception.gnodebType.undefined.gnodeb", invGNodeB.getTypeName(), invGNodeB.getObjectId()));
				e.setCat(Category.UNDEFINED_TYPE);
				throw e;
			}
			GNodeBType currentType = null;
			if (gNodeB.getType() != null) {
				currentType = gnodeBTypeService.loadById(gNodeB.getType());
			}
			gNodeB.setObjectId(invGNodeB.getObjectId());
			gNodeB.setName(invGNodeB.getName());
			gNodeB.setSite(site.getId());
			gNodeB.setVersionId(versionId);
			netStatusService.updateStatusInfos(gNodeB, invGNodeB.getInvNetStatus(), invGNodeB.getInvSubNetStatus(),
					csvimprt);

			physicalConfigurationService.removePhysicalConfiguration(invGNodeB, gnodebType, currentType);
			Boolean isTypeChanged = false;
			if(currentType == null || !currentType.getId().equals(gnodebType.getId())) {
				isTypeChanged = true;
			}
			if (currentType!=null && currentType.getName() != null)
				if (!currentType.getName().toUpperCase().equals(gnodebType.getName().toUpperCase())
						&& !(gNodeB instanceof Role5G)) {
					gNodeB.setType(gnodebType.getId());
					
				}
			gNodeB.setType(invGNodeB.getTypeId());
			if(csvimprt) {
				gNodeB.setOperator(invGNodeB.getOperatorId());
				gNodeB.setMmeList(invGNodeB.getMmeList());
				gNodeB.setSgwList(invGNodeB.getSgwList());
			}
		gNodeB=	save(gNodeB);
		if(isTypeChanged) {
			physicalConfigurationService.useTemplateAndSave(invGNodeB, versionId, gnodebType.getTypeModel(),gnodebType.getDefaultBoardType() );
		}
		}
		 
	}

	@Transactional
	public void deleteGNodeB(InvGNodeB invNode, String versionId) throws UcmdbException {
		if (invNode != null) {

			GNodeB gNodeB = loadById(invNode.getId());
			if (gNodeB != null) {
				historyDeletedItemService.considerItem(gNodeB);
				warehouseHistoryTrackerService.considerItem(gNodeB);
				decomissionedItemService.considerDeleteNode(invNode, versionId);

				networkElementConnectionService.deleteNetworkElementConnectionsBySourceId(versionId, invNode.getId());
				versionService.deleteRelatedTrLinkToNodeWithConfiguration(invNode, versionId);
				logicalConnectionService.deleteLogicalConnections(versionId, invNode.getId());
				pointTemplateElementsService.deleteRelatedPointTemplateElements(gNodeB.getId());
				logicalInterfaceService.deleteLoopbackInterfacesForNode(gNodeB.getId(), gNodeB.getVersionId(),
						gNodeB.getNeType());
				elementAdditionalInfoService.deleteElementAdditionalInfo(gNodeB, gNodeB.getVersionId());
				networkElementDumpService.deleteNetworkElementDumpByNode(gNodeB.getVersionId(), gNodeB.getId());
				delete(gNodeB);
				siteComponentService.saveSiteComponent(gNodeB, gNodeB.getVersionId());
			}
		}

	}

	public GNodeB findGNodeBByObjectIdAndVersionId(String objectId,String versionId) {
		return findAnyMatching(QGNodeB.gNodeB.objectId.eq(objectId).and(QGNodeB.gNodeB.versionId.eq(versionId)))
				.stream()
				.findAny()
				.orElse(null);
	}

	public void testGNodeB(String objectId, String name, Site aSite, String versionId) throws UcmdbException{
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.gnodeB.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		GNodeB gNodeBExist = findGNodeBByVersionIdAndNameAndObjectId(versionId,name,objectId);
		if(gNodeBExist != null)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.gnodeB.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.gNodeB);
			cat = Category.MISSING_SITE;
			added = false;
		}

		else if(UcmdbServiceProvider.getInstance().getVersionService().getSite(versionId, aSite.getID_NPT()) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.gNodeB);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.gnodeB.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(objectId != null && objectId.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.gnodeB.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(!added)
		{
			UcmdbException e = new UcmdbException(message  + ": " + name + "/ " + objectId);
			e.setCat(cat);
			throw e;
		}
		
	}

	private GNodeB findGNodeBByVersionIdAndNameAndObjectId(String versionId, String name, String objectId) {
		return findAnyMatching(QGNodeB.gNodeB.versionId.eq(versionId)
				.and(QGNodeB.gNodeB.name.eq(name)
				.and(QGNodeB.gNodeB.objectId.eq(objectId))))
				.stream()
				.findAny()
				.orElse(null);
	}
}
