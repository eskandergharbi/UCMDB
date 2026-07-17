package com.nettom.ace.ucmdb.domain.service;

import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;
import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;
import com.bilgi.geokit.kernel.feature.geom.GKPoint;
import com.bilgi.geokit.kernel.util.GKDistance;
import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.CustomizedAttributeSearchInput;
import com.nettom.ace.ucmdb.domain.dto.LightNodeSiteDto;
import com.nettom.ace.ucmdb.domain.dto.LightSiteDTO;
import com.nettom.ace.ucmdb.domain.dto.SiteSearchInput;
import com.nettom.ace.ucmdb.domain.dto.SiteSearchResult;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.QFollowed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QOdf;
import com.nettom.ace.ucmdb.domain.model.network.QOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.QSpliceModule;
import com.nettom.ace.ucmdb.domain.model.network.QWdm;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.SiteWarehouseAssociation;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.QNpsZone;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences.PreferencesType;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDdf;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDdf;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvFiberDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.model.warehouse.Warehouse;
import com.nettom.ace.ucmdb.domain.repository.version.SiteRepository;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspPathwayService;
import com.nettom.ace.ucmdb.domain.service.network.SpliceModuleService;
import com.nettom.ace.ucmdb.domain.service.view.InvDdfService;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;
import com.nettom.ace.ucmdb.domain.service.view.InvOdfService;
import com.nettom.ace.ucmdb.domain.service.view.InvTransmissionLinkService;
import com.nettom.ace.ucmdb.domain.service.view.NetworkService;
import com.nettom.ace.ucmdb.domain.service.zone.NpsAreaService;
import com.nettom.ace.ucmdb.domain.validation.BeanValidation;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.JPAExpressions;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class SiteService extends NetworkElementService<Site, String, SiteRepository> {

	@Autowired
	private WarehouseService warehouseService;
	@Autowired
	private SiteWarehouseAssociationService siteWarehouseAssociationService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private InvNetworkElementService invNetworkElementService;

	@Autowired
	private GsmDfdService gsmDfdService;
	@Autowired
	private InvDdfService invDfdService;
	@Autowired
	private InvOdfService invOdfService;
	@Autowired
	private LevelXLinkService levelXLinkService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private OspPathwayService ospPathwayService;
	@Autowired
	private SpliceModuleService spliceModuleService;

	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	InvTransmissionLinkService invTransmissionLinkService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private NetworkService networkService;
	@Autowired
	private NepGeneralPreferencesService  nepGeneralPreferencesService;
	@Autowired NpsAreaService npsAreaService;

	@Transactional
	public Site saveSite(InvSite invSite, String versionId) throws UcmdbException {
		if (invSite == null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Site"));

		Site site = null;
		if (invSite.getId() != null) {
			site = loadById(invSite.getId());
			if (site == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Site"));
			}
		} else {
			site = new Site(getIdStatic());
		}
		validateObjectId(invSite.getId(), invSite.getObjectId(), versionId);
		validateName(invSite.getId(), invSite.getName().trim().replaceAll(" ", "").toUpperCase(), versionId);
		site.setName(invSite.getName().trim().replaceAll(" ", "").toUpperCase());
		site.setObjectId(invSite.getObjectId());
		site.setVersionId(versionId);
		netStatusService.setStatus(site, invSite.getInvNetStatus(), invSite.getProvisionedDate());
		if(invSite.getLatitude() != null && ( invSite.getLatitude()<10.0 || invSite.getLatitude()>=30.0 || invSite.getLatitude().toString().length() > 11))
		{
			throw new UcmdbException(I18nManager.getText("ucmdb.exception.address.wrong.latitude"));
		}
		
		site.setLatitude((double) invSite.getLatitude());
		
		if(invSite.getLongitude() != null && ( invSite.getLongitude()<50.0 || invSite.getLongitude()>=60.0 || invSite.getLongitude().toString().length() > 11))
		{
			throw new UcmdbException(I18nManager.getText("ucmdb.exception.address.wrong.longitude"));
		}
		
		site.setLongitude((double) invSite.getLongitude());
		
		if (invSite.getAddress().length() > 255) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.node.address.less.characters", "Site"));
		}
		site.setAddress(invSite.getAddress());
		if (invSite.getInvSubNetStatus() != null)
			site.setSubNetStatus(invSite.getInvSubNetStatus().getId());
		site.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		site.setElementNodeId(invSite.getElementNodeId());
		site.setElementState(invSite.getElementState());

		NpsZone zone = null;
		if(invSite.getZoneId() != null)
			zone = UcmdbServiceProvider.getInstance().getNpsZoneService()
			.findAnyMatching(QNpsZone.npsZone.id.equalsIgnoreCase(invSite.getZoneId())).stream().findFirst().orElse(null);
					
					
		
		if(zone == null)
			setMandatoryZone(site);
		else
			site.setZone(invSite.getZoneId());
		
		if(invSite.getOnAirDate() != null)
			site.setOnAirDate(invSite.getOnAirDate());
		
		if(invSite.getParentHubSiteID() != null && !invSite.getParentHubSiteID().equals("") && !invSite.getParentHubSiteID().equals("NONE"))
		{
			Site parentSite = findSiteByObjectId( invSite.getParentHubSiteID(),invSite.getVersionId());
			
			if(parentSite != null)
			{
				if(!parentSite.isHubSite())
				{
					throw new UcmdbException("Site " + parentSite.getName() + " isn't a hub site for site: " + invSite.getName());
					
				}
				
				site.setParentHubSiteID(parentSite.getID_NPT());
			}
			else
			{
				throw new UcmdbException(I18nManager.getTextParam("ucmdb.exception.parenthubsite.id.notfound", invSite.getParentHubSiteID(), invSite.getName()));
				
			}
			
		}
		else
			site.setParentHubSiteID(null);
		
		if(invSite.getExchangeCode() != null && !invSite.getExchangeCode().trim().isEmpty())
		{
			List<Site> siteWithSameExchangeCode = findByExcCode(invSite.getVersionId(), invSite.getExchangeCode());
			if(siteWithSameExchangeCode != null && !siteWithSameExchangeCode.isEmpty())
			{
				throw new UcmdbException("Site " + invSite.getName() + "/" + invSite.getObjectId() + ": exchange code '" + invSite.getExchangeCode() + "' is used for another site");
				
			}
			else
				site.setExchangeCode(invSite.getExchangeCode().trim());
		}
		else
		{
			site.setExchangeCode(null);
		}
			
		
		return save(site);

	}

	private void setMandatoryZone(Site site) throws UcmdbException
	{
		boolean mandatory = false;
		NepGeneralPreferences pref = UcmdbServiceProvider.getInstance().getNepGeneralPreferencesService().findByPreferencesType(PreferencesType.setZoneMandatoryToSite);
		if(pref != null)
			mandatory = BeanValidation.toBoolean(pref.getPreferencesValue());
		if(mandatory)
			site.setZoneId( UcmdbServiceProvider.getInstance().getNpsZoneService().getDefaultZone().getId());
		else
			site.setZoneId(null);
	}
	private List<Site> findByExcCode(String versionId, String exchangeCode) {
		
		return findAnyMatching(QSite.site.exchangeCode.equalsIgnoreCase(exchangeCode).and(QSite.site.versionId.eq(versionId)));
	}

	private void _validateSiteWarehouseAssociationFields(SiteWarehouseAssociation siteWarehouseAssociation) {
		if (siteWarehouseAssociation == null) {
			throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing",
					"Site Warehouse Association"));

		}

		if (siteWarehouseAssociation.getSiteObjectId() == null
				|| siteWarehouseAssociation.getSiteObjectId().isEmpty()) {
			throw new RuntimeException(
					UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Site ObjectID"));

		}

		if (siteWarehouseAssociation.getSiteName() == null || siteWarehouseAssociation.getSiteName().isEmpty()) {
			throw new RuntimeException(
					UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Site Name"));
		}

		if (siteWarehouseAssociation.getWarehouseObjectId() == null
				|| siteWarehouseAssociation.getWarehouseObjectId().isEmpty()) {
			throw new RuntimeException(
					UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Warehouse ObjectID"));

		}

		if (siteWarehouseAssociation.getWarehouseName() == null
				|| siteWarehouseAssociation.getWarehouseName().isEmpty()) {
			throw new RuntimeException(
					UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Warehouse Name"));
		}

		if (siteWarehouseAssociation.getVersionId() == null || siteWarehouseAssociation.getVersionId().isEmpty()) {

			throw new RuntimeException(
					UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Version ID"));
		}

		if (siteWarehouseAssociation.getVersionName() == null || siteWarehouseAssociation.getVersionName().isEmpty()) {
			throw new RuntimeException(
					UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Version Name"));
		}
	}

	@Transactional
	public void siteDetailsMiscellaneousSave(InvSite invSite, String versionId, List<InvSite> childrens)
			throws UcmdbException {
		if (invSite == null)
			throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Site"));

		Site site = null;
		if (invSite.getId() != null) {
			site = loadById(invSite.getId());
			if (site == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Site"));
			}
		}
		site.setHubSite(invSite.isHubSite());
		if (invSite.getParentHubSiteID() != null) {
			Site parentHubSite = null;
			parentHubSite = getRepository().findByIdAndVersionId(invSite.getParentHubSiteID(), versionId);

			if (parentHubSite == null)
				parentHubSite = findByObjectIdAndVersionId(invSite.getParentHubSiteObjectId(), versionId);

			if (parentHubSite != null) {
				if (!parentHubSite.isHubSite()) {
					throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.site.parentHubSite",
							parentHubSite.getName(), site.getName()));

				}

				site.setParentHubSiteID(parentHubSite.getId());
			} else {
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.parenthubsite.id.notfound",
						invSite.getParentHubSiteID(), site.getName()));

			}
		}

		if (childrens != null) {
			List<Site> oldChildrens = getRepository().findByParentHubSiteIDAndVersionId(site.getId(), versionId);
			for (Site s : oldChildrens) {
				s.setParentHubSiteID(null);
				getRepository().save(s);

			}
			if (childrens != null) {
				for (InvSite o : childrens) {
					Site ste = loadById(o.getId());
					if (ste != null) {
						ste.setParentHubSiteID(site.getId());
						getRepository().save(ste);
					}
				}
			}
		}
		List<SiteWarehouseAssociation> existingAssociation = siteWarehouseAssociationService
				.findAllBySiteObjectIdAndVersionId(site.getObjectId(), versionId);
		siteWarehouseAssociationService.deleteAll(existingAssociation);

		if (invSite.getWarehouseObjectId() != null) {

			Warehouse warehouse = warehouseService.findByWarehouseIdAndWarehouseName(invSite.getWarehouseObjectId(),
					invSite.getWarehouseName());
			if (warehouse == null)
				throw new RuntimeException(
						UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Warehouse"));

			if (versionId == null || versionId.isEmpty())
				throw new RuntimeException(
						UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Version"));

			SiteWarehouseAssociation siteWarehouseAssociation = new SiteWarehouseAssociation(site.getObjectId(),
					site.getName(), warehouse.getWarehouseId(), warehouse.getWarehouseName(), versionId,
					versionService.loadById(versionId).getName());

			_validateSiteWarehouseAssociationFields(siteWarehouseAssociation);

			siteWarehouseAssociation.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());

			siteWarehouseAssociation.setId(getIdStatic());
			siteWarehouseAssociationService.save(siteWarehouseAssociation);

		}
		site.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		site.setOnAirDate(invSite.getOnAirDate());

		site.setManagedBy(invSite.getManagedBy());
		site.setSiteCategory(invSite.getSiteCategory());
		site.setSitePriority(invSite.getSitePriority());
		validateExchangeCode(site.getId(), site.getName(), site.getObjectId(), invSite.getExchangeCode(), versionId);
		site.setExchangeCode(invSite.getExchangeCode());
		save(site);
	}

	public void validateName(String id, String name, String versionId) throws UcmdbException {
		boolean exist = false;
		Site site = findByNameAndVersionId(name, versionId);
		if (site != null) {
			exist = !site.getId().equals(id);
		}
		if (exist)
			throw new UcmdbException(UcmdbI18nManager.getText("exception.name.already.exist"));

		if (name.length() > 100) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.node.name.less.characters", "Site"));
		}

	}

	public void validateObjectId(String id, String objectId, String versionId) throws UcmdbException {
		if (objectId == null || objectId.trim().isEmpty()) {

			throw new UcmdbException(UcmdbI18nManager.getText("exception.node.objectId"));
		}
		boolean exist = false;
		Site site = findByObjectIdAndVersionId(objectId, versionId);
		if (site != null) {
			exist = !site.getId().equals(id);
		}
		if (exist)
			throw new UcmdbException(UcmdbI18nManager.getText("exception.id.already.exist"));
		if (objectId.length() > 100) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.node.id.less.characters", "Site"));
		}
	}

	public void validateExchangeCode(String siteId, String siteName, String siteObjectId, String exchangeCode,
			String versionId) throws UcmdbException {
		if (exchangeCode != null && !exchangeCode.trim().isEmpty()) {
			List<Site> siteWithSameExchangeCode = getRepository().findByExchangeCodeAndVersionId(versionId,
					exchangeCode.toLowerCase());
			if (siteWithSameExchangeCode != null && !siteWithSameExchangeCode.isEmpty()
					&& !siteWithSameExchangeCode.get(0).getId().equals(siteId)) {
				UcmdbI18nManager.getTextParam("exception.message.exchangeCode", siteName, siteObjectId, exchangeCode);

			}
		}
	}

	public List<Site> findByExchangeCodeAndVersionId(String versionId, String lowerCase) {
		return getRepository().findByExchangeCodeAndVersionId(versionId, lowerCase);
	}

	public Site findSiteByName(String versionId, String siteName) {
		return getRepository().findSiteByNameAndVersionId(siteName, versionId);
	}

	public Site findSiteByObjectId(String objectId, String versionId) {
		return getRepository().findSiteByObjectIdAndVersionId(objectId, versionId);
	}

	public void updateSiteBean(TelecomNodeBean<?> node, Site currentSite, Site newSite) throws UcmdbException {
		boolean siteModified = false;
		if (newSite != null) {
			if (currentSite == null)
				siteModified = true;
			else if (!currentSite.getName().equals(newSite.getName()))
				siteModified = true;
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("error.updateSite.checkNotNull"));
		if (siteModified) {
			physicalConfigurationService.checkNodeConnectivity(node, newSite.getVersionId());
		}
	}

	public Collection<Site> findByVersionIdAndObjectIdIn(String versionId, Set<String> siteObjectIds) {
		return getRepository().findByVersionIdAndObjectIdIn(versionId, siteObjectIds);
	}

	public Collection<Site> findByVersionIdAndNameIn(String versionId, Set<String> names) {
		return getRepository().findByVersionIdAndNameIn(versionId, names);
	}

	@Transactional
	public void deleteSite(InvSite node) throws UcmdbException {

		Site site = null;
		if (node != null)
			site = loadById(node.getId());
		if (site != null) {
			checkDeleteSite(site, site.getVersionId());
			InvDdf gsmDfdBean = invDfdService.findAnyMatching(
					QInvDdf.invDdf.versionId.eq(site.getVersionId()).and(QInvDdf.invDdf.siteId.eq(site.getId())))
					.stream().findAny().orElse(null);

			if (gsmDfdBean != null)
				gsmDfdService.deleteDfd(gsmDfdBean);
			List<InvFiberDistributionFrame> odfsBean = invOdfService.findAnyMatching(
					QInvFiberDistributionFrame.invFiberDistributionFrame.versionId.eq(site.getVersionId())
							.and(QInvFiberDistributionFrame.invFiberDistributionFrame.siteId.eq(site.getId())));
			if (odfsBean != null && !odfsBean.isEmpty())
				for (InvFiberDistributionFrame odf : odfsBean)
					UcmdbServiceProvider.getInstance().getOdfService().deleteOdf(odf);

			historyDeletedItemService.considerItem(site);
			warehouseHistoryTrackerService.considerItem(site);
			levelXLinkService.deleteLxLink(site.getID_NPT(), site.getVersionId());
			getRepository().delete(site);
			List<Odf> odfs = UcmdbServiceProvider.getInstance().getOdfService().findAnyMatching(
					QOdf.odf.versionId.eq(site.getVersionId()).and(QOdf.odf.parentId.isNotNull().and(QOdf.odf.parentId
							.eq(site.getID_NPT()).and(QOdf.odf.id.notEqualsIgnoreCase(site.getID_NPT())))));
			for (Odf o : odfs) {

				o.setParentId(null);
				o.setParentType(null);
				UcmdbServiceProvider.getInstance().getOdfService().save(o);

			}
			List<OpticalSplitter> opticalSplitters = UcmdbServiceProvider.getInstance().getOpticalSplitterService()
					.findAnyMatching(QOpticalSplitter.opticalSplitter.versionId.eq(site.getVersionId())
							.and(QOpticalSplitter.opticalSplitter.parentId.isNotNull()
									.and(QOpticalSplitter.opticalSplitter.parentId.eq(site.getID_NPT()))));

			for (OpticalSplitter o : opticalSplitters) {
				if (o.getParentId() != null && o.getParentId().equals(site.getID_NPT())) {
					o.setParentId(null);
					o.setParentType(null);
					UcmdbServiceProvider.getInstance().getOpticalSplitterService().save(o);
				}
			}

			pointTemplateElementsService.deleteRelatedPointTemplateElements(site.getId());

			Collection<Site> vBeans = findAnyMatching(
					QSite.site.versionId.eq(site.getVersionId()).and(QSite.site.parentHubSiteID.eq(site.getID_NPT())));

			Iterator<Site> vIterator = vBeans.iterator();

			while (vIterator.hasNext()) {
				Site s = vIterator.next();

				s.setParentHubSiteID(null);
				getRepository().save(s);
			}
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));

	}

	public boolean checkDeleteSite(Site site, String versionId) throws UcmdbException {

		if (site != null) {
			long nodes = invNetworkElementService.countAnyMatching(QInvNetworkElement.invNetworkElement.versionId
					.eq(versionId).and(QInvNetworkElement.invNetworkElement.siteId.eq(site.getId()))
					.and(QInvNetworkElement.invNetworkElement.nodeType.in(Arrays.asList(PossibleNodeType.ODF))));

			if (nodes > 0 || trLinksPassThroughSite(site.getId(), versionId)
					|| spliceModuleService
							.findAnyMatching(QSpliceModule.spliceModule.siteId.eq(site.getId())
									.and(QSpliceModule.spliceModule.versionId.eq(versionId)))
							.stream().findFirst().isPresent())
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("exception.site.delete.sub.element", site.getName()));

			long res = ospPathwayService
					.countAnyMatching(QOspPathway.ospPathway.versionId.eq(versionId).and(QOspPathway.ospPathway.site1Id
							.eq(site.getId()).or(QOspPathway.ospPathway.site2Id.eq(site.getId()))));
			if (res > 0)
				throw new UcmdbException(UcmdbI18nManager.getText("exception.site.osp"));

			return true;
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}

	public boolean trLinksPassThroughSite(String siteId, String versionId) {

		if (siteId == null)
			return false;
		long trLinkExist = invTransmissionLinkService
				.countAnyMatching(QInvTransmissionLink.invTransmissionLink.isNotNull()
						.and(QInvTransmissionLink.invTransmissionLink.levelxlink.isNotNull()
								.and(QInvTransmissionLink.invTransmissionLink.toSiteId.eq(siteId))
								.and(QInvTransmissionLink.invTransmissionLink.versionId.eq(versionId))));

		return trLinkExist > 0;

	}

	public Site findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId);
	}

	public Site findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId);
	}

	public boolean siteExist(String versionId, String name, String id) {
		List<Site> sitesList = getRepository().findByNameAndObjectIdAndVersionId(versionId, name, id);
		return sitesList != null && sitesList.size() > 0;
	}

	public Site findSiteByObjectIdAndVersionId(String objectId, String versionId) {
		return findAnyMatching(QSite.site.objectId.eq(objectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
	}

	public List<Site> findByNetStatusVersionId(List<String> netStatuses, String versionId) {
//		return findAnyMatching(QSite.site.versionId.eq(versionId))
//				.stream().filter(site -> site.getNetStatus()!= null && site.getNetStatus().equals(netStatus)).collect(Collectors.toList());
		QSite site = QSite.site;
		QFollowed followed = new QFollowed(site);

		BooleanExpression predicate = site.versionId.eq(versionId).and(followed.netStatus.in(netStatuses));

		return findAnyMatching(predicate);

	}
	
	public long countByNetStatusesAndVersionIdAndType(List<String> netStatusIds, String versionId, PointElementType type) {
		QSite site = QSite.site;
		QFollowed followed = new QFollowed(site);
		return getJPAQueryFactory()
	            .select(site.count())
	            .from(site)
	            .where(site.versionId.eq(versionId)
	                    .and(followed.netStatus.in(netStatusIds)).and(site.elementtype.eq(type.toString())))
	            .fetchOne();
	}
	
	public List<Site> findByNetStatusVersionId(String netStatus, String versionId) {
		return findAnyMatching(QSite.site.versionId.eq(versionId))
				.stream().filter(site -> site.getNetStatus()!= null && site.getNetStatus().equals(netStatus)).collect(Collectors.toList());
	}
	@ToBeImplemented
	public List<SiteSearchResult> getSitesBySearchInputParams(String versionId,SiteSearchInput searchParam,List<CustomizedAttributeSearchInput> customizedAttributeSearchInputs) throws UcmdbException{
		
		if(searchParam == null)
			throw new UcmdbException(I18nManager.getTextParam("general.exception.missing.input", "No Input param is entered!"));
		try{
			String country = nepGeneralPreferencesService.getCountry();
			List<Site> currentSites = new ArrayList<>();
			List<SiteSearchResult> resultSites = new ArrayList<>();
			List<BooleanExpression> predicates = processPredicatesSearchInputs(searchParam);
//			List<Site> allSites= new ArrayList<>(NepServices.getVersionService().getSites(versionId));
//			Map<String,Site> sitesById= new HashMap<>();
//			for (Site site : allSites) {
//				sitesById.put(site.getId(), site);
//			}

			Map<String, NpsArea> areasById = npsAreaService.findAll().stream()
				    .collect(Collectors.toMap(NpsArea::getId, Function.identity()));

			//Predicates Inputs
			if(predicates.size()>0){
				BooleanExpression predicateRes = predicates.get(0);  
				for (int i=1;i<predicates.size();i++) {
					predicateRes=predicateRes.and(predicates.get(i));
				}
				currentSites = findAnyMatching(predicateRes, QSite.site.versionId.eq(versionId));
//						NepServices.getDomainService().findAllWhere(SiteRepository.class, versionId, predicateRes);
				if(currentSites.isEmpty())
					return new ArrayList<>();

			}else
				currentSites = findAnyMatching(QSite.site.versionId.eq(versionId));

			if(checkDataExisting(searchParam)){
				currentSites=processGeneralSearchInputs(versionId,currentSites,searchParam);
				if(currentSites.isEmpty())
					return resultSites;
			}
			
			//Process sites coordinates
			currentSites=processSiteCoordinates(versionId, currentSites, searchParam);
	
			//Process parentHubSite
			currentSites= processParentHubSite(versionId, currentSites, searchParam);
			
			//Customized Attributes Inputs
			if(customizedAttributeSearchInputs != null && !customizedAttributeSearchInputs.isEmpty()){
				currentSites=processAdditionalInfoFilter(currentSites,customizedAttributeSearchInputs,versionId);
				if(currentSites.isEmpty())
					return resultSites;
			}

			//Regions Inputs
			if(checkRegionsExisting(searchParam)){
				currentSites =processRegionsFilter(currentSites,searchParam);
				if(currentSites.isEmpty())
					return resultSites;
			}

			fillSitesSearchResutls(currentSites, resultSites, areasById,country);
			return resultSites;
		}catch (Exception e) {
			throw new UcmdbException("Error while searching sites "+e.getMessage());
		}	}

	public String getZoneName(Site site) {
		NpsZone zone = null;
		if(site != null && site.getZoneId() != null) {
			try {
				zone = UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(site.getZoneId());
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if(zone != null) return zone.getName();
		return "";
	}
	@Transactional
	public Site editSiteStatus(String id , String versionId , String statusName) throws UcmdbException {
		Site site = getRepository().findByIdAndVersionId(id, versionId);
		if (site == null) {
			throw new NoElementFoundException(
					UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Site"));
		}
		NetStatus netStatus = netStatusService.findNetStatusByName(statusName);
		if (statusName != null && !statusName.isEmpty()) {
			netStatusService.setStatus(site, netStatus, LocalDateTime.now());
			save(site);
			
		} else {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.node.status.name"));
		}
		return site;
	}
	@ToBeImplemented(comment = "to be ckecked")
	public Site editSite(Site site , String[] data , String versionId) {
		if (site == null) {
			throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Site"));
		}
		if (data == null || data.length < 2) {
			throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Site Name"));
		}
		String siteName = data[1];
		if (siteName != null && !siteName.isEmpty()) {
			site.setName(siteName.trim().replaceAll(" ", "").toUpperCase());
		} else {
			throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Site Name"));
		}
		if (data.length > 1) {
			String siteObjectId = data[0];
			if (siteObjectId != null && !siteObjectId.isEmpty()) {
				site.setObjectId(siteObjectId);
			} else {
				throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Site ObjectID"));
			}
		}
		site.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		if (versionId != null && !versionId.isEmpty()) {
			site.setVersionId(versionId);
		} else {
			throw new RuntimeException(UcmdbI18nManager.getTextParam("exception.mandatory.field.is.missing", "Version ID"));
		}
		return getRepository().save(site);
	}

	public Site getSiteByCoordinates(double lattitude, double longitude, String coordinate_system, boolean locationFormatDMS, Double precision, String versionId){
	

		
		GKICoordinateSystem coordSys = GKCoordSysWarehouse.getGeographicCoordinateSystem(coordinate_system);
		
		Site tempSite = null;
		Double tempMinimalDistance = null;
		for (Site site : getAllSites(versionId))
		{
			double currentDistance = GKDistance.distance(coordSys, new GKPoint(longitude, lattitude), new GKPoint(site.getLongitude(), site.getLatitude()));
			
			if((precision != null && currentDistance <= precision) || precision == null)
			{
				if(tempMinimalDistance == null || currentDistance < tempMinimalDistance)
				{
					tempSite = site;
					tempMinimalDistance = currentDistance;
				}
			}
			
		}
		
		return tempSite;
	}

	public Collection<Site> getAllSites(String versionId) {
		SiteRepository repository = getRepository();
		if (repository == null) {
			throw new RuntimeException(UcmdbI18nManager.getText("exception.repository.not.found"));
		}
		return repository.findAllByVersionId(versionId);
	}

	public LightSiteDTO getSiteByName(String name, String versionId) 
		throws UcmdbException {
			try
			{
				Site site = findAnyMatching(QSite.site.versionId.eq(versionId).and(QSite.site.name.equalsIgnoreCase(name))).stream().findFirst().orElse(null);
				if(site != null) {
					LightSiteDTO invSite = new LightSiteDTO();
				
				invSite.setObjectId(site.getObjectId());
				invSite.setSiteName(site.getName());
				NpsZone zone = UcmdbServiceProvider.getInstance().getNpsZoneService().findByElementId(site.getZoneId());
				if(zone!=null)
				invSite.setRegionName(zone.getName());
				invSite.setExchCode(site.getExchangeCode());
				invSite.setLatitude(site.getLatitude());
				invSite.setLongitude(site.getLongitude());
				return invSite;
				}else
					return new LightSiteDTO();
			}
			catch(Exception e)
			{
				throw e;
			}
	}
		
	public Site findSiteByNameOrObjectId(String siteId, String versionId) throws UcmdbException {
	    Site site = findSiteByObjectId(versionId, siteId);
		if(site == null)
			site = findSiteByName(versionId, siteId);
		if(site == null)
			throw new UcmdbException("Site not found.");
	    return site;
    }


	public static List<BooleanExpression> processPredicatesSearchInputs(SiteSearchInput searchParam) {
		List<BooleanExpression> predicates = new ArrayList<>();
		if(searchParam.getObjectId() != null && !searchParam.getObjectId().isEmpty()){
			predicates.add(QSite.site.objectId.containsIgnoreCase(searchParam.getObjectId()));
		}
		if(searchParam.getName() != null && !searchParam.getName().isEmpty()){
			predicates.add(QSite.site.name.containsIgnoreCase(searchParam.getName()));
		}
		
		if(searchParam.getAddress() != null && !searchParam.getAddress().isEmpty()){
			predicates.add(QSite.site.address.containsIgnoreCase(searchParam.getAddress()));
		}
		if(searchParam.getIsHubSite() != null){
			predicates.add(QSite.site.hubSite.eq(searchParam.getIsHubSite()));
		}
		if(searchParam.getOnAirDate() != null){
			predicates.add(QSite.site.onAirDate.between(NptUtils.getZeroTimeDate(searchParam.getOnAirDate()), NptUtils.getEndTimeOfTheDay(searchParam.getOnAirDate())));
		}
		return predicates;
	}
	
	private  void fillSitesSearchResutls(List<Site> currentSites, List<SiteSearchResult> resultSites, Map<String, NpsArea> areasById, String country) {

		String parentAreaName=null;
		String parentHubSite=null;
		String managedBy=null;
		String sitePriority;
		String siteCategory;
		String status=null;
		String zoneName = null;
		String areaName =null ;


		for (Site site : currentSites) {
			parentAreaName="";
			parentHubSite="";
			managedBy="";
			sitePriority="";
			siteCategory="";
			status="";
			
			NpsZone zone =  UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(site.getZoneId());;

			if(zone != null && zone.getParentZone()!=null && areasById.containsKey(zone.getParentZone())){
				parentAreaName= areasById.get(zone.getParentZone()).getName();
			}

			if(site.getParentHubSiteID()!=null){
				parentHubSite= loadById(site.getParentHubSiteID()).getObjectId();
			}

			if(site.getManagedBy()!=null){
				
				managedBy=UcmdbServiceProvider.getInstance().getSiteManagerService().loadById(site.getManagedBy()).getName();
			
						}

			if(site.getSitePriority()!=null){
				sitePriority= UcmdbServiceProvider.getInstance().getSitePriorityService().loadById(site.getSitePriority()).getName();
			}

			if(site.getSiteCategory()!=null){
				siteCategory=UcmdbServiceProvider.getInstance().getSiteCategoryService().loadById(site.getSiteCategory()).getName();
			}

			if(site.getNetStatus()!=null){
				status=UcmdbServiceProvider.getInstance().getNetStatusService().loadById(site.getNetStatus()).getName();
			}

			if(site.getZoneId() !=null){
			NpsZone npsZone	=UcmdbServiceProvider.getInstance().getNpsZoneService().loadById(site.getZoneId());
			zoneName = npsZone.getName();
				if(npsZone.getArea()!=null){
					areaName=UcmdbServiceProvider.getInstance().getNpsAreaService().loadById(npsZone.getArea()).getName();
				}
				
			}

			
			resultSites.add(new SiteSearchResult(site.getId(),site.getObjectId(),site.getName(), site.getLongitude(), 
					site.getLatitude(), site.getAddress(), zoneName,areaName, parentAreaName,
					country, site.isHubSite(), parentHubSite, managedBy, 
					sitePriority,NptUtils.convertToDate(site.getInsertdate()),NptUtils.convertToDate(site.getChangedate()), site.getOnAirDate(), 
					siteCategory, status));
		}
	}

	
	private  boolean checkDataExisting(SiteSearchInput searchParam){
		boolean dataExist = false;
		if((searchParam.getStatuses() != null && !searchParam.getStatuses().isEmpty()) || searchParam.getInsertDate() != null || searchParam.getUpdateDate() != null
				|| (searchParam.getSiteCategories() != null && !searchParam.getSiteCategories().isEmpty()) || (searchParam.getManagedBys() != null && !searchParam.getManagedBys().isEmpty())
				|| (searchParam.getSitePriorities() != null && !searchParam.getSitePriorities().isEmpty())
				|| (searchParam.getParentHubSiteId() != null && !searchParam.getParentHubSiteId().isEmpty())){
			dataExist = true;
		}
		return dataExist;
	}

	public static List <Site> processGeneralSearchInputs(String versionId,List<Site> currentSites,SiteSearchInput searchParam) {
		List <Site> resultSites = new ArrayList<>();
		boolean isMatch=false;
		Set <String> statusesToUpperCase = new HashSet<>();
		Set <String> siteCategoriesToUpperCase = new HashSet<>();
		Set <String> managedBysToUpperCase = new HashSet<>();
		Set <String> sitePrioritiesToUpperCase = new HashSet<>();
		
		fillSearchParamWithUpperCase(searchParam, statusesToUpperCase, siteCategoriesToUpperCase, managedBysToUpperCase, sitePrioritiesToUpperCase);
		
		for(Site site:currentSites){

			if(!statusesToUpperCase.isEmpty()){
				isMatch=false;
				if(site.getNetStatus()!=null){
					String netStatus =   UcmdbServiceProvider.getInstance().getNetStatusService().loadById(site.getNetStatus()).getName();
							
					if( netStatus!=null && statusesToUpperCase.contains(netStatus.toUpperCase())){
						isMatch = true;
					}
				}
				if(!isMatch)
					continue;
			}

			if(searchParam.getInsertDate() != null){
				if(!NptUtils.getZeroTimeDate(searchParam.getInsertDate()).equals(NptUtils.getZeroTimeDate(NptUtils.convertToDate(site.getInsertdate())))){
					continue;
				}
			}
			if(searchParam.getUpdateDate() != null){
				if(!NptUtils.getZeroTimeDate(searchParam.getUpdateDate()).equals(NptUtils.getZeroTimeDate(NptUtils.convertToDate(site.getChangedate())))){
					continue;
				}
			}

			if(!siteCategoriesToUpperCase.isEmpty()){
				isMatch=false;

				if(site.getSiteCategory()!=null){
					if(siteCategoriesToUpperCase.contains( UcmdbServiceProvider.getInstance().getSiteCategoryService().loadById(site.getSiteCategory()).getName().toUpperCase())){
						isMatch=true;
					}
				}	
				if(!isMatch)
					continue;
			}

			if(!managedBysToUpperCase.isEmpty()){
				isMatch=false;
					if(site.getManagedBy()!=null){
						if(managedBysToUpperCase.contains( UcmdbServiceProvider.getInstance().getSiteManagerService().loadById(site.getManagedBy()).getName().toUpperCase())){
							isMatch=true;
						}
					}
				if(!isMatch)
					continue;
			}

			if(!sitePrioritiesToUpperCase.isEmpty()){
				isMatch=false;
					if(site.getSitePriority() != null){
						if(sitePrioritiesToUpperCase.contains(
								UcmdbServiceProvider.getInstance().getSitePriorityService()
								.loadById(site.getSitePriority()).getName().toUpperCase())){
							isMatch=true;
						}
					}
				if(!isMatch)
					continue;
			}

			resultSites.add(site);
		}
		return resultSites;
	}
	private static void fillSearchParamWithUpperCase (SiteSearchInput searchParam, Set <String> statusesToUpperCase,
			Set <String> siteCategoriesToUpperCase,Set <String> managedBysToUpperCase,Set <String> sitePrioritiesToUpperCase){
		if(searchParam.getStatuses() != null && !searchParam.getStatuses().isEmpty()){

			for(String status:searchParam.getStatuses()){
				statusesToUpperCase.add(status.toUpperCase());
			}
		}
		if(searchParam.getSiteCategories() != null && !searchParam.getSiteCategories().isEmpty()){

			for(String siteCategory:searchParam.getSiteCategories()){
				siteCategoriesToUpperCase.add(siteCategory.toUpperCase());
			}
		}
		if(searchParam.getManagedBys() != null && !searchParam.getManagedBys().isEmpty()){

			for(String managedBy:searchParam.getManagedBys()){
				managedBysToUpperCase.add(managedBy.toUpperCase());
			}
		}
		if(searchParam.getSitePriorities() != null && !searchParam.getSitePriorities().isEmpty()){

			for(String sitePriority:searchParam.getSitePriorities()){
				sitePrioritiesToUpperCase.add(sitePriority.toUpperCase());
			}
		}
	}
	public  List <Site> processSiteCoordinates(String versionId,List<Site> currentSites,SiteSearchInput searchParam){
		if(searchParam.getLongitude() != null && searchParam.getLatitude()!=null){			
			List <Site> resultSites=new ArrayList<>();
			Double longInput=NptUtils.truncate(searchParam.getLongitude(),2);
			Double latInput=NptUtils.truncate(searchParam.getLatitude(),2);
		
			for(Site site:currentSites){
				if(longInput.equals(NptUtils.truncate(site.getLongitude(), 2)) && latInput.equals(NptUtils.truncate(site.getLatitude(), 2))){
					resultSites.add(site);
				}
			}
			
			return resultSites;
		}
		return currentSites;
	}
public  List <Site> processParentHubSite(String versionId,List<Site> currentSites,SiteSearchInput searchParam){
		
		List <Site>resultSites=new ArrayList<>();
		if(searchParam.getParentHubSiteId() != null && !searchParam.getParentHubSiteId().isEmpty()){			
			List<Site> parentHubSites= getSiteByObjectIdContains(versionId, searchParam.getParentHubSiteId());

			if(parentHubSites==null || parentHubSites.isEmpty()){
				return new ArrayList<>();
			}

			Map<String,Site>parentHubSitesById=parentHubSites!=null?parentHubSites.stream().collect(Collectors.toMap(Site::getID_NPT, e->e)):new HashMap<>();

			for(Site site:currentSites){
				if(parentHubSitesById.isEmpty() || !parentHubSitesById.containsKey(site.getParentHubSiteID()))
					continue;

				resultSites.add(site);
			}
			return resultSites;
		}
		
		return currentSites;
	}

public  List <Site> processAdditionalInfoFilter(List <Site> currentSites, List<CustomizedAttributeSearchInput> customizedAttributeSearchInputs,String versionId){
	//process additional info filter
	boolean isMatched = true;
	List <Site> resultSites = new ArrayList<>();

	if(customizedAttributeSearchInputs != null && !customizedAttributeSearchInputs.isEmpty()){

		Map<String,String> customAttributes = new HashMap<>(); 
		for(CustomizedAttributeSearchInput customAttribute:customizedAttributeSearchInputs){
			customAttributes.put(customAttribute.getKey(), customAttribute.getValue());
		}

		Map<String,Map<String,String>> additionalInfoAttributesValuesByElementId = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getAdditionalInfoAttributesValuesByElementId(customAttributes.keySet(), versionId);
		Set <String> addedSiteIds = new HashSet<>();
		for(Site site:currentSites){
			isMatched = true;
			for(String attribute :customAttributes.keySet()){
				if(attribute != null && !attribute.isEmpty()){
					if(!additionalInfoAttributesValuesByElementId.containsKey(attribute)){
						isMatched = false;
						break;
					}
					if(!additionalInfoAttributesValuesByElementId.get(attribute).containsKey(site.getElementId())){
						isMatched = false;
						break;
					}
					if(!additionalInfoAttributesValuesByElementId.get(attribute).get(site.getElementId()).toUpperCase().contains(customAttributes.get(attribute).toUpperCase())){
						isMatched = false;
						break;
					}
				}
			}

			if(isMatched && !addedSiteIds.contains(site.getId())){
				resultSites.add(site);
				addedSiteIds.add(site.getId());					
			}
		}
	}
	return resultSites;
}	
public  boolean checkRegionsExisting(SiteSearchInput searchParam){
	boolean dataExist = false;
	if(searchParam.getCity() != null || searchParam.getWillayah() != null || searchParam.getGovernorate() != null){
		dataExist = true;
	}
	return dataExist;
}

public  List <Site> processRegionsFilter(List <Site> currentSites, SiteSearchInput searchParam){
	//Search By Area levels
	List <Site> resultSites = new ArrayList<>();

	if((searchParam.getCity()==null||searchParam.getCity().isEmpty()) && (searchParam.getWillayah()==null || searchParam.getWillayah().isEmpty()) && (searchParam.getGovernorate()==null || searchParam.getGovernorate().isEmpty())){
		return currentSites;
	}
	Set<String> zonesIds= getZonesIds(searchParam); 

	if(zonesIds.isEmpty())
		return new ArrayList<>();

	for(Site site:currentSites){
		if(!zonesIds.contains(site.getZoneId())){
			continue;
		}
		resultSites.add(site);
	}

	return resultSites;
}

private  Set<String> getZonesIds(SiteSearchInput searchParam){

	Set<String> zonesIdsByFilter = new HashSet<>();
	Set<String> zonesIdsByWillayahFilter = new HashSet<>();
	Set<String> zonesIdsByGovernorateFilter = new HashSet<>();
	Set<String> zonesIdsRes= new HashSet<>();

	List<NpsZone> npsZones;

	//Fetch zones by City filter
	if(searchParam.getCity() != null && !searchParam.getCity().isEmpty()){
		npsZones = UcmdbServiceProvider.getInstance().getNpsZoneService().getZoneByNameContains(searchParam.getCity());
		if(npsZones.isEmpty())
			return new HashSet<>();
		for (NpsZone npsZone : npsZones) {
			zonesIdsByFilter.add(npsZone.getElementId());
			zonesIdsRes.add(npsZone.getElementId());
		}
	}

	//Fetch zones by Willayah filter
	if(searchParam.getWillayah() != null && !searchParam.getWillayah().isEmpty()){
		Set <String> areaIds = new HashSet<>();
		List<NpsArea> areas= npsAreaService.getAreaByNameContains(searchParam.getWillayah());
		if(areas.isEmpty())
			return new HashSet<>();

		  areaIds = areas.stream()
                .map(NpsArea::getId)
                .collect(Collectors.toSet());
		
		npsZones =UcmdbServiceProvider.getInstance().getNpsZoneService().getZonesByAreaIds(areaIds);
		if(npsZones.isEmpty())
			return new HashSet<>();
		for (NpsZone npsZone : npsZones) {
			zonesIdsByWillayahFilter.add(npsZone.getElementId());
			zonesIdsRes.add(npsZone.getElementId());
		}
	}

	//Fetch zones by Governorate filter
	if(searchParam.getGovernorate() != null && !searchParam.getGovernorate().isEmpty()){
		Set <String> areaIds = new HashSet<>();
		Set<String> parentAreaIds = new HashSet<>();
		List<NpsArea> areas= npsAreaService.getAreaByNameContains(searchParam.getGovernorate());
		if(areas.isEmpty())
			return new HashSet<>();

		parentAreaIds = areas.stream()
                .map(NpsArea::getId)
                .collect(Collectors.toSet());
		
		if(parentAreaIds.isEmpty())
			return new HashSet<>();

		areas = npsAreaService.getAreasByParentIds(parentAreaIds);

		if(areas.isEmpty())
			return new HashSet<>();

		areaIds =areas.stream()
                .map(NpsArea::getId)
                .collect(Collectors.toSet());

		npsZones =UcmdbServiceProvider.getInstance().getNpsZoneService().getZonesByAreaIds(areaIds);


		if(npsZones.isEmpty())
			return new HashSet<>();

		for (NpsZone npsZone : npsZones) {
			zonesIdsByGovernorateFilter.add(npsZone.getElementId());
			zonesIdsRes.add(npsZone.getElementId());
		}
	}

	if(searchParam.getCity() != null && !searchParam.getCity().isEmpty()){
		zonesIdsRes.retainAll(zonesIdsByFilter);
	}

	if(searchParam.getWillayah() != null && !searchParam.getWillayah().isEmpty()){
		zonesIdsRes.retainAll(zonesIdsByWillayahFilter);
	}

	if(searchParam.getGovernorate() != null && !searchParam.getGovernorate().isEmpty()){
		zonesIdsRes.retainAll(zonesIdsByGovernorateFilter);
	}
	return zonesIdsRes;
}

public List<Site> getSiteByObjectIdContains(String versionId, String siteId) {
	return findAnyMatching(QSite.site.isNotNull().and(QSite.site.objectId.containsIgnoreCase(siteId)));
}
public Site addSite(String versionId, String propertyId, double longitude, double latitude) throws UcmdbException {
	
	
	InvSite newSite = new InvSite();
	newSite.setName(propertyId);
	newSite.setObjectId(propertyId);
	newSite.setLongitude(longitude);
	newSite.setLatitude(latitude);
	newSite.setVersionId(versionId);
	
	return saveSite(newSite,versionId);		
}

public Site getSiteByPropertyId(String versionId, String propertyId) throws UcmdbException {
		try
		{
			Site site = findSiteByObjectIdAndVersionId(propertyId, versionId);
			if(site == null)
				site = findSiteByName(versionId, propertyId);
			
			return site;

		}
		catch(Exception e)
		{
		
			throw e;
		}
	}

public void createSite(String siteName, String siteId, String lat, String longitude, String address, String cityId,
		String userName, String versionId) throws UcmdbException{
	InvSite site = new InvSite();
	site.setName(siteName);
	site.setObjectId(siteId);
	site.setLatitude(Double.valueOf(lat));
	site.setLongitude(Double.valueOf(longitude));
	site.setAddress(address);
	site.setZoneId(cityId);
	site.setVersionId(versionId);
	saveSite(site,versionId);
}

public void editSite(String siteName, String siteId, String latitude, String longitude, String address, String cityId,
		String userName, String versionId) throws UcmdbException{
	InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(siteId,versionId);
	site.setName(siteName);
	site.setObjectId(siteId);
	site.setLatitude(Double.valueOf(latitude));
	site.setLongitude(Double.valueOf(longitude));
	site.setAddress(address);
	site.setZoneId(cityId);
	site.setVersionId(versionId);
	saveSite(site,versionId);
	
}

    public List<LightNodeSiteDto> findSitesHavingWdms(String versionId, String filter, int offset, int limit) {
        if (StringUtils.isBlank(versionId)) {
            return new ArrayList<>();
        }

        QSite qSite = QSite.site;
        QWdm qWdm = QWdm.wdm;

        BooleanExpression predicate = qSite.versionId.eq(versionId)
            .and(JPAExpressions.selectFrom(qWdm)
                .where(qWdm.site.eq(qSite.id).and(qWdm.versionId.eq(versionId)))
                .exists());

        if (StringUtils.isNotBlank(filter) && !"%".equals(filter)) {
            predicate = predicate.and(qSite.name.likeIgnoreCase(filter));
        }

        return getJPAQueryFactory()
            .selectDistinct(Projections.constructor(LightNodeSiteDto.class, qSite.id, qSite.objectId, qSite.name))
            .from(qSite)
            .where(predicate)
            .offset(offset)
            .limit(limit)
            .fetch();
    }

    public long countSitesHavingWdms(String versionId, String filter) {
        if (StringUtils.isBlank(versionId)) {
            return 0;
        }

        QSite qSite = QSite.site;
        QWdm qWdm = QWdm.wdm;

        BooleanExpression predicate = qSite.versionId.eq(versionId)
            .and(qSite.name.isNotNull())
            .and(JPAExpressions.selectFrom(qWdm)
                .where(qWdm.site.eq(qSite.id).and(qWdm.versionId.eq(versionId)))
                .exists());

        if (StringUtils.isNotBlank(filter) && !"%".equals(filter)) {
            predicate = predicate.and(qSite.name.likeIgnoreCase(filter));
        }

        Long count = getJPAQueryFactory()
            .selectDistinct(qSite.id.count())
            .from(qSite)
            .where(predicate)
            .fetchOne();

        return count != null ? count : 0;
    }
    public List<LightNodeSiteDto> findSites(String versionId, String filter, int offset, int limit) {
        if (StringUtils.isBlank(versionId)) {
            return new ArrayList<>();
        }

        QSite qSite = QSite.site;
       
        BooleanExpression predicate = qSite.versionId.eq(versionId);

        if (StringUtils.isNotBlank(filter) && !"%".equals(filter)) {
            predicate = predicate.and(qSite.name.likeIgnoreCase(filter));
        }

        return getJPAQueryFactory()
            .selectDistinct(Projections.constructor(LightNodeSiteDto.class, qSite.id, qSite.objectId, qSite.name))
            .from(qSite)
            .where(predicate)
            .offset(offset)
            .limit(limit)
            .fetch();
    }

    public long countSites(String versionId, String filter) {
        if (StringUtils.isBlank(versionId)) {
            return 0;
        }

        QSite qSite = QSite.site;
     

        BooleanExpression predicate = qSite.versionId.eq(versionId)
           
           ;

        if (StringUtils.isNotBlank(filter) && !"%".equals(filter)) {
            predicate = predicate.and(qSite.name.likeIgnoreCase(filter));
        }

        Long count = getJPAQueryFactory()
            .selectDistinct(qSite.id.count())
            .from(qSite)
            .where(predicate)
            .fetchOne();

        return count != null ? count : 0;
    }
}




