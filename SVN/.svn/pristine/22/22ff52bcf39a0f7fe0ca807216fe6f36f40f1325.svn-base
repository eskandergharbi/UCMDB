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
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.EthernetSwitchType;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.mpls.QSupportedProtocol;
import com.nettom.ace.ucmdb.domain.model.mpls.SupportedProtocol;
import com.nettom.ace.ucmdb.domain.model.network.MultiplexingNode;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.threeg.EthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IsisRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.repository.version.EthernetSwitchRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.EthernetSwitchTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
public class EthernetSwitchService extends NetworkElementService<EthernetSwitch, String, EthernetSwitchRepository> {

	@Autowired
	private EthernetSwitchTypeService ethernetSwitchTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SupportedProtocolService supportedProtocolService;
	@Autowired
	private RoutingTableRecordService routingTableRecordService;
	@Autowired
	private IsisRoutingProtocolService isisRoutingProtocolService;
	@Autowired
	private OspfRoutingProtocolService ospfRoutingProtocolService;
	@Autowired
	private StaticRoutingProtocolService staticRoutingProtocolService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private TrafficManager trafficManager;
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
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private LogicalCircuitService logicalCircuitService;
	
	@SuppressWarnings("unused")
	@Transactional
	public EthernetSwitch saveEthernetSwitch(InvEthernetSwitch invNode, String versionId, boolean csvImport)
			throws UcmdbException {
		EthernetSwitch ethernetSwitchBean = null;

		if (invNode.getId() != null) {
			ethernetSwitchBean = versionService.getEthernetSwitch(versionId, invNode.getId());
			if (ethernetSwitchBean == null)
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Adm"));
		} else {
			ethernetSwitchBean = new EthernetSwitch();
			ethernetSwitchBean.setId(getIdStatic());
			invNode.setId(ethernetSwitchBean.getId());

		}
		validateNameAndObjectId(invNode, versionId);

		if (invNode.getName() != null && invNode.getName().length() > 100)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("Ethernet Switch", "ucmdb.exception.name.less.characters"));

		if (invNode.getObjectId() != null && invNode.getObjectId().length() > 100)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("Ethernet Switch", "ucmdb.exception.id.less.characters"));

		ethernetSwitchBean.setName(invNode.getName());
		ethernetSwitchBean.setObjectId(invNode.getObjectId());
		ethernetSwitchBean.setVersionId(versionId);
		ethernetSwitchBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		ethernetSwitchBean.setExternalCode(
				invNode.getExternalCode() != null ? invNode.getExternalCode() : ethernetSwitchBean.getExternalCode());
		netStatusService.setStatus(ethernetSwitchBean.getNptView(), invNode.getInvNetStatus(),
				invNode.toEthernetSwitch().getNptView().getProvisionedDate());

		try {
			if (invNode.getTotalPower() != null) {
				ethernetSwitchBean.setTotalPower(invNode.getTotalPower());
			}
			if (invNode.getPowerThreShold() != null) {
				ethernetSwitchBean.setPowerThreshold(invNode.getPowerThreShold());
			}
		} catch (NumberFormatException e) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.totalPower.wrongFormat"));
		}
		
		EthernetSwitchType aEthernetSwitchTypeBean = null;
		EthernetSwitchType currentType = null;
		if (ethernetSwitchBean.getType() != null)
			currentType = ethernetSwitchTypeService.loadById(ethernetSwitchBean.getType());

		if (invNode.getTypeId() != null) {
			aEthernetSwitchTypeBean = ethernetSwitchTypeService.loadById(invNode.getTypeId());
		}

		if (aEthernetSwitchTypeBean == null) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.ethernetSwitchType.undefined.ethernetSwitch",
					invNode.getTypeName(), invNode.getObjectId()));
		}
		
		physicalConfigurationService.removePhysicalConfiguration(invNode, currentType, aEthernetSwitchTypeBean);
		Boolean isTypeChanged = false;
		if(currentType == null || !currentType.getId().equals(aEthernetSwitchTypeBean.getId())) {
			isTypeChanged = true;
		}
		if (!aEthernetSwitchTypeBean.equals(currentType)) {
			ethernetSwitchBean.setType(aEthernetSwitchTypeBean.getId());
			}
		
		if (aEthernetSwitchTypeBean != null) {

			boolean newtypePwAware = getPwAware(aEthernetSwitchTypeBean.getId());
			if (ethernetSwitchBean.getEnablePW() != newtypePwAware) {

				deleteAffectedTrafficByPWChange(versionId, Arrays.asList(ethernetSwitchBean));
				ethernetSwitchBean.setEnablePW(newtypePwAware);
			}
			
			String type = aEthernetSwitchTypeBean.getName();
			
			boolean hasRoutingTable, hasStatic, hasOspf, hasIsis, isTunnelNode;
			if (invNode.getRoutingTableAbility() != null)
				hasRoutingTable = invNode.getRoutingTableAbility();
			else
				hasRoutingTable = ethernetSwitchTypeService.isSupportedProtocol(aEthernetSwitchTypeBean.getId(),
						SupportedProtocols.IPROUTINGTABLE);

			if (invNode.getStaticRoutingAbility() != null)
				hasStatic = invNode.getStaticRoutingAbility();

			else
				hasStatic = ethernetSwitchTypeService.isSupportedProtocol(aEthernetSwitchTypeBean.getId(),
						SupportedProtocols.STATICROUTINGPROTOCOL);

			if (invNode.getOspfRoutingAbility() != null)
				hasOspf = invNode.getOspfRoutingAbility();

			else
				hasOspf = ethernetSwitchTypeService.isSupportedProtocol(aEthernetSwitchTypeBean.getId(),
						SupportedProtocols.OSPFROUTINGPROTOCOL);

			if (invNode.getIsisRoutingAbility() != null)
				hasIsis = invNode.getIsisRoutingAbility();

			else
				hasIsis = ethernetSwitchTypeService.isSupportedProtocol(aEthernetSwitchTypeBean.getId(),
						SupportedProtocols.ISISROUTINGPROTOCOL);

			if (invNode.getIsTunnelNode() != null)
				isTunnelNode = invNode.getIsTunnelNode();

			else
				isTunnelNode = ethernetSwitchTypeService.isSupportedProtocol(aEthernetSwitchTypeBean.getId(), SupportedProtocols.TUNNEL);
			
			List<RoutingTableRecord> records = new ArrayList<RoutingTableRecord>();
			records.addAll(versionService.getValidRoutingTableRecordsByNodeId(versionId, ethernetSwitchBean.getID_NPT()));
			GlobalStaticRoutingProtocol globalStaticRoutingProtocol = versionService
					.getGlobalStaticRoutingProtocolByNodeId(versionId, ethernetSwitchBean.getID_NPT());
			Collection<OspfRoutingProtocol> ospfProtocols = versionService.getOspfRoutingByNodeId(versionId,
					ethernetSwitchBean.getID_NPT());
			Collection<IsisRoutingProtocol> isisProtocols = versionService.getIsisProtocolByNodeId(versionId,
					ethernetSwitchBean.getID_NPT());
			
			if (records != null && records.size() > 0 && !hasRoutingTable)
				for (RoutingTableRecord record : records)
					routingTableRecordService.delete(record);
			
			if (globalStaticRoutingProtocol != null && !hasStatic) {
				List<StaticRoutingProtocol> staticProtocols = staticRoutingProtocolService
						.findByGlobalStaticRoutingProtocolIdAndVersionId(globalStaticRoutingProtocol.getId(),
								versionId);

				for (StaticRoutingProtocol record : staticProtocols)
					staticRoutingProtocolService.deleteStaticRoute(record.getId(), globalStaticRoutingProtocol,
							versionId);
			}
			
			if (ospfProtocols != null && ospfProtocols.size() > 0 && !hasOspf)
				for (OspfRoutingProtocol protocol : ospfProtocols)
					ospfRoutingProtocolService.deleteOspfRoutingProtocol(protocol.getId(), versionId);
			
			if (isisProtocols.size() > 0 && !hasIsis)
				for (IsisRoutingProtocol protocol : isisProtocols)
					isisRoutingProtocolService.deleteIsIsRoutingProtocol(protocol, versionId);
			
			Collection<LogicalCircuit> circuits = versionService.getLogicalCircuitsPassingByNodeId(versionId,
					invNode.getId());
			
			if (circuits != null && !circuits.isEmpty() && !isTunnelNode) {
				UcmdbException e = new UcmdbException(UcmdbI18nManager
						.getTextParam("exception.tunnel.protocol.ability.could.not.be.removed", invNode.getName()));
				throw e;
			}
			
			ethernetSwitchBean.setRoutingTableAbility(hasRoutingTable);
			ethernetSwitchBean.setStaticRoutingAbility(hasStatic);
			ethernetSwitchBean.setOspfRoutingAbility(hasOspf);
			ethernetSwitchBean.setIsisRoutingAbility(hasIsis);
			ethernetSwitchBean.setTunnelNode(isTunnelNode);
			
			Site currentSite = versionService.getSite(versionId, ethernetSwitchBean.getSite());
			Site newSite = null;
			
			if (invNode.getSiteId() != null && !invNode.getSiteId().isEmpty())
				newSite = siteService.loadById(invNode.getSiteId());
			
			siteService.updateSiteBean(ethernetSwitchBean, currentSite, newSite);
			
			if (newSite != null) {
				ethernetSwitchBean.setSite(newSite.getId());
				ethernetSwitchBean.setVersionId(newSite.getVersionId());
			}
			
			try {
				ethernetSwitchBean.setEthVCMapping(invNode.getEthVCMapping());
			} catch (IllegalArgumentException e) {
				ethernetSwitchBean.setEthVCMapping(null); // auto
			}
			
//			Iterator<EthernetSwitchPiece> EthernetSwitchiter = EthernetSwitchBean.getPieces().iterator();
//			while (EthernetSwitchiter.hasNext()) {
//				EthernetSwitchPiece EthernetSwitchpiece = EthernetSwitchiter.next();
//				if (EthernetSwitchpiece != null) {
//					String pieceName = EthernetSwitchpiece.getName().replace(name, data[1]);
//					if (pieceName != null && pieceName.length() > 100) {
//						NptException e = new NptException(
//								UcmdbI18nManager.getText("exception.ethernet.switch.piece.name.less.characters"));
//						e.setCat(Category.LESS_CHARACTTERS);
//						throw e;
//					}
//					String pieceObjId = EthernetSwitchpiece.getObjectId().replace(objectid, data[0]);
//					if (pieceObjId != null && pieceObjId.length() > 100) {
//						NptException e = new NptException(
//								UcmdbI18nManager.getText("exception.ethernet.switch.piece.id.less.characters"));
//						e.setCat(Category.LESS_CHARACTTERS);
//						throw e;
//
//					}
//					EthernetSwitchpiece.setName(pieceName);
//					EthernetSwitchpiece.setObjectId(pieceObjId);
//
//					// redimension
//					VersionUpdateManager.getInstance().addNode(versionId, EthernetSwitchpiece);
//				}
//			}
//
//			if (!csImport) {
//				EthernetSwitchBean.fillMplsAttributes(
//						new MplsAttributes(data[13], data[14], data[15], data[16], data[17], data[18], data[19]));
//				EthernetSwitchBean
//						.fillCapacityPlanningInfo(new CapacityPlanningInfo(data[20], data[21], data[22], data[23]));
//			}
			
			if (!invNode.getName().equals(ethernetSwitchBean.getName())) {
				trafficManager.renameTrafficUnitForNode(ethernetSwitchBean.getID_NPT(), ethernetSwitchBean.getName(),invNode.getName(), versionId, true);
				if (!csvImport)
					trafficManager.processAfterDimension(invNode, versionId);
			}

			ethernetSwitchBean = save(ethernetSwitchBean);
			if (isTypeChanged) {
				physicalConfigurationService.useTemplateAndSave(invNode, versionId,
						aEthernetSwitchTypeBean.getTypeModel(), aEthernetSwitchTypeBean.getDefaultBoardType());

			}
			return ethernetSwitchBean;
		}
		return null;
	}

	private void deleteAffectedTrafficByPWChange(String versionId, List<? extends MultiplexingNode> multiplexingNodes) {
		versionService.deleteAffectedTrafficByPWChange(versionId, multiplexingNodes);
	}
	
	public boolean getPwAware(String ethernetSwitchTypeId) {
		SupportedProtocol supportedProtocol = supportedProtocolService
				.findAnyMatching(QSupportedProtocol.supportedProtocol1.ethernetSwitchTypeId.eq(ethernetSwitchTypeId)
						.and(QSupportedProtocol.supportedProtocol1.supportedProtocol.eq(SupportedProtocols.PW_AWARE)))
				.stream().findFirst().orElse(null);
		if (supportedProtocol != null)
			return true;
		return false;
	}

	@Transactional
	public void deleteEthernetSwitch(InvEthernetSwitch node) throws UcmdbException {
		EthernetSwitch ethernetSwitch = null;
		if (node != null)
			ethernetSwitch = loadById(node.getId());
		if (ethernetSwitch != null) {
			historyDeletedItemService.considerItem(ethernetSwitch);
			warehouseHistoryTrackerService.considerItem(ethernetSwitch);
			decomissionedItemService.considerDeleteNode(node, node.getVersionId());
			List<TelecomNodeBean> nodesToDeleteRoute = trafficManager.getDownstramNodes(ethernetSwitch, ethernetSwitch.getVersionId());
			trafficManager.deleteTrafficForNodes(nodesToDeleteRoute, ethernetSwitch.getVersionId());
			trafficManager.deleteLevel1Link(ethernetSwitch, ethernetSwitch.getVersionId());
			logicalCircuitService.deleteRelatedLogicalCircuits(ethernetSwitch.getId(),  ethernetSwitch.getVersionId());
			versionService.deleteIpRecords(node);
			pointTemplateElementsService.deleteRelatedPointTemplateElements(ethernetSwitch.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(node.getId(), node.getVersionId(),ethernetSwitch.getNeType());
			elementAdditionalInfoService.deleteElementAdditionalInfo(ethernetSwitch, ethernetSwitch.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(ethernetSwitch.getVersionId(), ethernetSwitch.getId());
			
			delete(ethernetSwitch);
			
			siteComponentService.saveSiteComponent(ethernetSwitch, ethernetSwitch.getVersionId());
			
		}
	}
	public EthernetSwitch createEthernetSwitch(String id, String name, String siteObjectId, String type, String ethVcMapping, String externalCode, Float totalPower, Float powerThreshold, String versionId) throws UcmdbException {
		
		InvEthernetSwitch invEthernetSwitch = new InvEthernetSwitch(); 
		Site site = siteService.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId)))
				.stream()
				.findFirst()
				.orElse(null);

		if (site == null)
			site = new Site(0, 0);

		invEthernetSwitch.setName(name);
		invEthernetSwitch.setObjectId(id);
		invEthernetSwitch.setVersionId(versionId);

		if (site.getNptView() != null) {
			invEthernetSwitch.setSiteId(site.getNptView().getId());
			invEthernetSwitch.setSiteObjectId(site.getNptView().getObjectId());
			invEthernetSwitch.setSiteName(site.getNptView().getName());
			invEthernetSwitch.setVersionId(site.getVersionId());
		}

	
		EthernetSwitchType aEthernetSwitchTypeBean = ethernetSwitchTypeService.findByName(type);
		if(aEthernetSwitchTypeBean != null)
		{
			invEthernetSwitch.setTypeCategory(aEthernetSwitchTypeBean.getTypeCategory());
		    invEthernetSwitch.setTypeId(aEthernetSwitchTypeBean.getId());	
			long countPwAware  = supportedProtocolService.countAnyMatching(QSupportedProtocol.supportedProtocol1.supportedProtocol.eq(SupportedProtocols.PW_AWARE));
			invEthernetSwitch.setEnablePW((countPwAware>0));
		}
		else
		{
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.ethernetSwitchType.undefined.ethernetSwitch", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			
		}
		try
		{
			invEthernetSwitch.setEthVCMapping(VCMapping.valueOfVcMapping(ethVcMapping));
		}
		catch(IllegalArgumentException e)
		{
			invEthernetSwitch.setEthVCMapping(null);
		}
	
		invEthernetSwitch.setMultiplexingRatio((float) 100);
		invEthernetSwitch.setAf11MuxRatio(100L);
		invEthernetSwitch.setAf12MuxRatio(100L);
		invEthernetSwitch.setBeMuxRatio(100L);
		invEthernetSwitch.setMultiplexingMode(MultiplexingMode.MULTIPLEXING_PER_COS);
		invEthernetSwitch.setExternalCode(externalCode);
		

		invEthernetSwitch.setTotalPower(totalPower);
		
		return this.saveEthernetSwitch(invEthernetSwitch, versionId, false);
	}
	

	
	
}
