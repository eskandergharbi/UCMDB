package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.AtmSwitchType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.network.Adm;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.threeg.AtmSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.domain.repository.version.AtmSwitcheRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.AtmSwitchTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class AtmSwitchServcie extends NetworkElementService<AtmSwitch, String, AtmSwitcheRepository> {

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
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private AtmSwitchTypeService atmSwitchTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private RoutingTableRecordService routingTableRecordService;
	@Autowired
	private StaticRoutingProtocolService staticRoutingProtocolService;
	@Autowired
	private OspfRoutingProtocolService ospfRoutingProtocolService;
	@Autowired
	private IsisRoutingProtocolService isisRoutingProtocolService;

	@Transactional
	public AtmSwitch saveAtmSwitch(InvAtmSwitch invAtmSwitch, String versionId, boolean csvImport)
			throws UcmdbException {
		AtmSwitch atmSwitchBean = null;
		if (invAtmSwitch.getId() != null) {
			atmSwitchBean = loadById(invAtmSwitch.getId());

			if (atmSwitchBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "AtmSwitch"));
			}
		} else {
			atmSwitchBean = new AtmSwitch(getIdStatic());
			invAtmSwitch.setId(atmSwitchBean.getId());
		}

		validateNameAndObjectId(invAtmSwitch, versionId);
		atmSwitchBean.setName(invAtmSwitch.getName());
		atmSwitchBean.setObjectId(invAtmSwitch.getObjectId());
		netStatusService.setStatus(atmSwitchBean, invAtmSwitch.getInvNetStatus(), invAtmSwitch.getProvisionedDate());
		atmSwitchBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		try {
			atmSwitchBean.setEthVCMapping(invAtmSwitch.getEthVCMapping());
		} catch (IllegalArgumentException e) {
			atmSwitchBean.setEthVCMapping(null); // auto
		}

		AtmSwitchType atmSwitchTypeBean = null;
		if (invAtmSwitch.getTypeId() != null)
			atmSwitchTypeBean = atmSwitchTypeService.loadById(invAtmSwitch.getTypeId());
		if (atmSwitchTypeBean == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.atmSwitchType.undefined.coreelement",
					invAtmSwitch.getTypeName(), invAtmSwitch.getObjectId()));
		AtmSwitchType existingType = null;
		if (atmSwitchBean != null && atmSwitchBean.getType() != null) {
			existingType = atmSwitchTypeService.loadById(atmSwitchBean.getType());
		}

		if (invAtmSwitch.getId() != null)
			physicalConfigurationService.removePhysicalConfiguration(invAtmSwitch, existingType, atmSwitchTypeBean);
		
		
		Boolean isTypeChanged = false;
		if(existingType == null || !existingType.getId().equals(atmSwitchTypeBean.getId())) {
			isTypeChanged = true;
		}
		
		if (!atmSwitchTypeBean.getId().equals(atmSwitchBean.getType())) {
			atmSwitchBean.setType(atmSwitchTypeBean.getId());
			
 		}

		String currentSiteId = atmSwitchBean.getSite();
		Site currentSite = null;
		if (currentSiteId != null) {
			try {
				currentSite = versionService.getSite(versionId, currentSiteId);
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
		}

		Site newSite = null;
		if (invAtmSwitch.getSiteId() != null) {
			try {
				newSite = siteService.loadById(invAtmSwitch.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}

		if (newSite == null && invAtmSwitch.getId() != null) {

			newSite = currentSite;
			invAtmSwitch.setSiteId(currentSiteId);
		} else if (newSite == null) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}

		if (atmSwitchTypeBean != null) {

			boolean newtypePwAware = atmSwitchTypeService.isSupportedProtocol(atmSwitchTypeBean.getId(),
					SupportedProtocols.PW_AWARE);

			if (atmSwitchBean.getEnablePW() != newtypePwAware) {

				versionService.deleteAffectedTrafficByPWChange(versionId, Arrays.asList(atmSwitchBean));
				atmSwitchBean.setEnablePW(newtypePwAware);
			}

			String type = atmSwitchTypeBean.getName();
			boolean hasRoutingTable, hasStatic, hasOspf, hasIsis;
			if (invAtmSwitch.getRoutingTableAbility() != null)
				hasRoutingTable = true;

			else if (invAtmSwitch.getRoutingTableAbility() == null)
				hasRoutingTable = false;
			else
				hasRoutingTable = atmSwitchTypeService.isSupportedProtocol(atmSwitchTypeBean.getId(),
						SupportedProtocols.IPROUTINGTABLE);

			if (invAtmSwitch.getStaticRoutingAbility() != null)
				hasStatic = true;

			else if (invAtmSwitch.getStaticRoutingAbility() == null)
				hasStatic = false;

			else
				hasStatic = atmSwitchTypeService.isSupportedProtocol(atmSwitchTypeBean.getId(),
						SupportedProtocols.STATICROUTINGPROTOCOL);

			if (invAtmSwitch.getOspfRoutingAbility() != null)
				hasOspf = true;

			else if (invAtmSwitch.getOspfRoutingAbility() == null)
				hasOspf = false;

			else
				hasOspf = atmSwitchTypeService.isSupportedProtocol(atmSwitchTypeBean.getId(),
						SupportedProtocols.OSPFROUTINGPROTOCOL);

			if (invAtmSwitch.getIsisRoutingAbility() != null)
				hasIsis = true;
			else if (invAtmSwitch.getIsisRoutingAbility() == null)
				hasIsis = false;
			else
				hasIsis = atmSwitchTypeService.isSupportedProtocol(atmSwitchTypeBean.getId(),
						SupportedProtocols.ISISROUTINGPROTOCOL);

			List<RoutingTableRecord> records = new ArrayList<RoutingTableRecord>();
			records.addAll(versionService.getValidRoutingTableRecordsByNodeId(versionId, atmSwitchBean.getID_NPT()));
			GlobalStaticRoutingProtocol globalStaticRoutingProtocol = versionService
					.getGlobalStaticRoutingProtocolByNodeId(versionId, atmSwitchBean.getID_NPT());
			Collection<OspfRoutingProtocol> ospfProtocols = versionService.getOspfRoutingByNodeId(versionId,
					atmSwitchBean.getID_NPT());
			Collection<IsisRoutingProtocol> isisProtocols = versionService.getIsisProtocolByNodeId(versionId,
					atmSwitchBean.getID_NPT());

			if (records != null && records.size() > 0 && !hasRoutingTable) {
				for (RoutingTableRecord record : records) {
					routingTableRecordService.delete(record);
				}

			}
			if (globalStaticRoutingProtocol != null && !hasStatic) {
				List<StaticRoutingProtocol> staticProtocols = staticRoutingProtocolService
						.findByGlobalStaticRoutingProtocolIdAndVersionId(globalStaticRoutingProtocol.getId(),
								versionId);

				for (StaticRoutingProtocol record : staticProtocols) {
					staticRoutingProtocolService.deleteStaticRoute(record.getId(), globalStaticRoutingProtocol,
							versionId);
				}
			}
			if (ospfProtocols != null && ospfProtocols.size() > 0 && !hasOspf) {
				for (OspfRoutingProtocol protocol : ospfProtocols) {
					ospfRoutingProtocolService.deleteOspfRoutingProtocol(protocol.getId(), versionId);
				}

			}
			if (isisProtocols.size() > 0 && !hasIsis) {
				for (IsisRoutingProtocol protocol : isisProtocols) {
					isisRoutingProtocolService.deleteIsIsRoutingProtocol(protocol, versionId);
				}
			}

			atmSwitchBean.setRoutingTableAbility(hasRoutingTable);
			atmSwitchBean.setStaticRoutingAbility(hasStatic);
			atmSwitchBean.setOspfRoutingAbility(hasOspf);
			atmSwitchBean.setIsisRoutingAbility(hasIsis);

		}
		/*
		 * if (!csImport) atmSwitchBean.fillCapacityPlanningInfo(new
		 * CapacityPlanningInfo(data[9], data[10], data[11], data[12]));
		 * 
		 * Iterator<AtmSwitchPiece> atmiter = atmSwitchBean.getPieces().iterator();
		 * while (atmiter.hasNext()) { AtmSwitchPiece atmpiece = atmiter.next(); if
		 * (atmpiece != null) { String atmPieceName = atmpiece.getName() != null ?
		 * atmpiece.getName().replace(name, data[1]) : ""; if (atmPieceName != null &&
		 * atmPieceName.length() > 100) { NptException e = new NptException(
		 * UcmdbI18nManager.getText("exception.atmSwitch.piece.name.less.characters"));
		 * e.setCat(Category.LESS_CHARACTTERS); throw e;
		 * 
		 * } String atmPieceId = atmpiece.getObjectId() != null ?
		 * atmpiece.getObjectId().replace(objectid, data[0]) : ""; if (atmPieceId !=
		 * null && atmPieceId.length() > 100) { NptException e = new NptException(
		 * UcmdbI18nManager.getText("exception.atmSwitch.piece.id.less.characters"));
		 * e.setCat(Category.LESS_CHARACTTERS); throw e;
		 * 
		 * } atmpiece.setName(atmPieceName); atmpiece.setObjectId(atmPieceId);
		 * 
		 * // redimension VersionUpdateManager.getInstance().addNode(versionId,
		 * atmpiece); } }
		 */

		if (!invAtmSwitch.getName().equals(atmSwitchBean.getName())) {
			trafficManager.renameTrafficUnitForNode(atmSwitchBean.getID_NPT(), atmSwitchBean.getName(),
					invAtmSwitch.getName(), versionId, false);
			if (!csvImport)
				trafficManager.processAfterDimension(invAtmSwitch, versionId);
		}

		siteService.updateSiteBean(atmSwitchBean, currentSite, newSite);
		atmSwitchBean.setSite(invAtmSwitch.getSiteId());
		atmSwitchBean.setVersionId(versionId);
		siteService.updateSiteBean(atmSwitchBean, currentSite, newSite);
		atmSwitchBean.setNeType(invAtmSwitch.getNodeType());
		atmSwitchBean.setChangedby(invAtmSwitch.getChangedby());
		atmSwitchBean.setType(invAtmSwitch.getTypeId());

		atmSwitchBean= save(atmSwitchBean);
		
		if (isTypeChanged) {
			physicalConfigurationService.useTemplateAndSave(invAtmSwitch, versionId, atmSwitchTypeBean.getTypeModel(), atmSwitchTypeBean.getDefaultBoardType());
		}
		return atmSwitchBean;

	}

	@Transactional
	public void deleteAtmSwitch(InvAtmSwitch invAtmSwitch) throws UcmdbException {

		AtmSwitch atmSwitch = null;

		if (invAtmSwitch.getId() != null) {
			atmSwitch = loadById(invAtmSwitch.getId());
			if (atmSwitch == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "AtmSwitch"));
			}
		}

		if (atmSwitch != null) {
			historyDeletedItemService.considerItem(atmSwitch);
			warehouseHistoryTrackerService.considerItem(atmSwitch);
			decomissionedItemService.considerDeleteNode(invAtmSwitch, invAtmSwitch.getVersionId());

			circuitTrafficService.deleteCircuitAndCircuitDestForNode(invAtmSwitch);
			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(atmSwitch,
					atmSwitch.getVersionId());
			trafficManager.deleteTrafficForNodes(nodesToDeleteRoute, atmSwitch.getVersionId());
			trafficManager.deleteLevel1Link(atmSwitch, atmSwitch.getVersionId());

			for (TelecomNodeBean<?> circuit : nodesToDeleteRoute) {
				if (circuit instanceof CircuitTraffic) {
					circuitTrafficService.deleteCircuitTraffic(circuit.getID_NPT(), true, atmSwitch.getVersionId());
				}
			}

			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invAtmSwitch, invAtmSwitch.getVersionId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(atmSwitch.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(invAtmSwitch.getId(), invAtmSwitch.getVersionId(),
					atmSwitch.getNeType());
			elementAdditionalInfoService.deleteElementAdditionalInfo(atmSwitch, atmSwitch.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(atmSwitch.getVersionId(), atmSwitch.getId());

			delete(atmSwitch);
			siteComponentService.saveSiteComponent(atmSwitch, atmSwitch.getVersionId());
		} else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}

	public AtmSwitch createAtmSwitch(String id, String name, String siteId, String type, String ethVcMappin,
			String versionId) throws UcmdbException {

		InvAtmSwitch invAtmSwitch = new InvAtmSwitch();

		Site site = siteService.findAnyMatching(QSite.site.objectId.eq(siteId).and(QSite.site.versionId.eq(versionId)))
				.stream()
				.findFirst()
				.orElse(null);

		if (site == null)
			site = new Site(0, 0);

		invAtmSwitch.setName(name);
		invAtmSwitch.setObjectId(id);
		invAtmSwitch.setVersionId(versionId);

		if (site.getNptView() != null) {
			invAtmSwitch.setSiteId(site.getNptView().getId());
			invAtmSwitch.setSiteObjectId(site.getNptView().getObjectId());
			invAtmSwitch.setSiteName(site.getNptView().getName());
			invAtmSwitch.setVersionId(site.getVersionId());
		}

		AtmSwitchType aAtmSwitchTypeBean = atmSwitchTypeService.findByName(type);
		if (aAtmSwitchTypeBean != null) {
			invAtmSwitch.setTypeCategory(aAtmSwitchTypeBean.getTypeCategory());
			invAtmSwitch.setTypeId(aAtmSwitchTypeBean.getId());
		} else {
			UcmdbException e = new UcmdbException(
					I18nManager.getTextParam("exception.atmSwitchType.undefined.atmSwitch", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;

		}

		try {
			invAtmSwitch.setEthVCMapping(VCMapping.valueOf(ethVcMappin));
		} catch (IllegalArgumentException e) {
			invAtmSwitch.setEthVCMapping(null);
		}

		return saveAtmSwitch(invAtmSwitch, versionId, false);

	}

}
