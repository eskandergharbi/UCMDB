package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.PgwType;
import com.nettom.ace.ucmdb.domain.model.network.Pgw;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.repository.version.PgwRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.PgwTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class PgwService extends NetworkElementService<Pgw, String, PgwRepository> {

	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private LogicalConnectionService logicalConnectionService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private PgwTypeService pgwTypeService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private MscService mscService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private IpAddressingService ipAddressingService;

	@Transactional
	public void savePgw(InvPgw invPgw, String versionId, boolean csImport) throws UcmdbException {

		Pgw oldPgw = null;
		if (invPgw.getId() != null) {
			oldPgw = loadById(invPgw.getId());
			if (oldPgw == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "pgw"));
			}
		} else {
			oldPgw = new Pgw();
			oldPgw.setId(getIdStatic());
		}

		validateNameAndObjectId(invPgw, versionId);
		oldPgw.setName(invPgw.getName());
		oldPgw.setObjectId(invPgw.getObjectId());
		oldPgw.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		netStatusService.setStatus(oldPgw, invPgw.getInvNetStatus(), invPgw.getProvisionedDate());
		Site currentSite = versionService.getSite(versionId, oldPgw.getSite());
		Site newSite = null;
		if (invPgw.getSiteId() != null && !invPgw.getSiteId().isEmpty())
			newSite = siteService.loadById(invPgw.getSiteId());

		versionService.fillFromMap(oldPgw); // To be complete: fillFromMap

		if (newSite != null) {
			oldPgw.setSite(newSite.getId());
			oldPgw.setVersionId(newSite.getVersionId());

			PgwType pgwTypeBean = null;
			if (invPgw.getTypeId() != null)
				pgwTypeBean = pgwTypeService.loadById(invPgw.getTypeId());

			if (pgwTypeBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmdb.exception.pgwType.undefined.pgw",
						invPgw.getType().getName(), invPgw.getName()));
			}

			oldPgw.setType(pgwTypeBean.getId());
			String errorMessage = "";
			try {
				validateAndCorrectPgwValuesBasedOnCatalog(oldPgw);
			} catch (UcmdbWarning e) {
				errorMessage += e.getMessage();
			}

			if (errorMessage.length() > 0) {
				/*
				 * NptException exception = new NptException(errorMessage); if
				 * (errorMessage.length() > 0) exception.setCat(Category.WRONG_DIMENSION_VALUE);
				 * else exception.setCat(cat); throw exception;
				 */
			}
			 

			oldPgw.setPgwType(pgwTypeBean.getId());
			siteService.updateSiteBean(oldPgw, currentSite, newSite);
			invPgw.setId(oldPgw.getId());
			save(oldPgw);
		}
	}

	@Transactional
	public void deletePgw(InvPgw invPgw) throws UcmdbException {

		Pgw pgwBean = null;
		if (invPgw.getId() != null) {
			pgwBean = loadById(invPgw.getId());
			if (pgwBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "pgw"));
			}
		}

		if (pgwBean != null) {

			historyDeletedItemService.considerItem(pgwBean);
			warehouseHistoryTrackerService.considerItem(pgwBean);
			decomissionedItemService.considerDeleteNode(pgwBean, pgwBean.getVersionId());
			ipAddressingService.deleteIpNode(pgwBean.getId(), pgwBean.getVersionId());
			circuitService.deleteNodeCircuitForNode(invPgw, invPgw.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invPgw, invPgw.getVersionId());
			try {
				deleteById(pgwBean.getId());
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
			logicalConnectionService.deleteLogicalConnections(pgwBean.getId(), pgwBean.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(pgwBean.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(pgwBean.getId(), pgwBean.getVersionId(),
					pgwBean.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(pgwBean,
					pgwBean.getVersionId());
			delete(pgwBean);
			siteComponentService.saveSiteComponent(pgwBean, pgwBean.getVersionId());
		}
	}

	private void validateAndCorrectPgwValuesBasedOnCatalog(Pgw pgwBean) throws UcmdbWarning {

		pgwTypeService.validateAndCorrectPgwValuesBasedOnCatalog(pgwBean);
	}

	
	@Transactional
	public void saveDimensioningPgw(InvPgw invNode, String versionId) throws UcmdbException {
		validateInvNode(invNode);
		Pgw pgw = null;
		if (invNode.getId() != null) {
			pgw = loadById(invNode.getId());
			if (pgw == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Pgw"));
			}
		} else {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Pgw"));
		}

		pgw.setMaxNbThroughput(invNode.getMaxNbThroughput() != null ? invNode.getMaxNbThroughput().intValue() : null);
		save(pgw);
	}
	
	private void validateInvNode(InvPgw invNode) throws UcmdbException {
	    if (invNode.getMaxNbThroughput() != null && invNode.getMaxNbThroughput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # Throughput"));
	    }
	}

	@Transactional
	public void saveNetworkingPgw(InvPgw invNode, String versionId) throws UcmdbException {
	    Pgw pgw = loadById(invNode.getId());
	    if (pgw == null) {
	        throw new NoElementFoundException(
	            UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Pgw"));
	    }    
	    
	    Set<String> currentSgwIds = invNode.getServedSgw().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentSgwIds,PossibleNodeType.PGW, PossibleNodeType.SGW);

	    save(pgw);
	}
	
		public void testPgw(String id, String name, InvSite aSite, String versionId) throws UcmdbException {
		
		try {
			Category cat = null;
			String message = "";
			message += "\n";
			message += UcmdbI18nManager.getTextParam("ucmdb.exception.pgw.missing.data", name);
			boolean added = true;
			if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
			{
				message += UcmdbI18nManager.getText("ucmdb.exception.pgw.same.nameOrId");
				cat = Category.MISSING_DATA;
				added = false;
			}
			if(UcmdbServiceProvider.getInstance().getInvPgwService().pgwExist(versionId, name, id))
			{
				message = UcmdbI18nManager.getText("ucmdb.exception.pgw.same.nameOrId");
				cat = Category.SAME_DATA;
				added = false;
			}
			if(aSite == null)
			{
				message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.PGW);
				cat = Category.MISSING_SITE;
				added = false;
			}
			else if( UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(aSite.getObjectId() ,versionId)== null)
			{
				message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.PGW);
				cat = Category.MISSING_SITE;
				added = false;
			}
			if(name != null && name.length() > 100)
			{
				message = UcmdbI18nManager.getText("ucmdb.exception.pgw.name.less.characters");
				cat = Category.LESS_CHARACTTERS;
				added = false;
			}
			if(id != null && id.length() > 100)
			{
				message = UcmdbI18nManager.getText("ucmdb.exception.pgw.id.less.characters");
				cat = Category.LESS_CHARACTTERS;
				added = false;
			}
			if(!added)
			{
				UcmdbException e = new UcmdbException(message);
				e.setCat(cat);
				throw e;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
