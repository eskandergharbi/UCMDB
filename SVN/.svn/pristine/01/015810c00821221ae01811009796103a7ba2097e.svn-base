package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FactoryOptions;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.DxxType;
import com.nettom.ace.ucmdb.domain.model.catalog.ENodeBType;
import com.nettom.ace.ucmdb.domain.model.network.NetworkElementConnection;
import com.nettom.ace.ucmdb.domain.model.network.QNetworkElementConnection;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.RadioAntenna;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeBBandwidth;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell;
import com.nettom.ace.ucmdb.domain.model.network.fourg.Role4G;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Dxx;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDxx;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.domain.model.view.network.InvRadioAntenna;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgw;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.repository.version.ENodeBRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.ENodeBTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.RncTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ENodeBService extends NetworkElementService<ENodeB, String, ENodeBRepository> {

	@Autowired
	NetStatusService netStatusService;
	@Autowired
	SiteService siteService;
	@Autowired
	RncTypeService rncTypeService;
	@Autowired
	PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	NepStatusAttributeService nepStatusAttributeService;
	@Autowired
	ENodeBTypeService enodeBTypeService;
	@Autowired
	private NetworkElementConnectionService networkElementConnectionService;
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
	private RanLogicalInterfaceService ranLogicalInterfaceService;
	@Autowired
	private LogicalConnectionService logicalConnectionService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private ENodeBBandwidthService eNodeBBandwidthService;
	@Autowired
	private LteCellService lteCellService;
	@Autowired
	private ENodeBTypeService eNodeBTypeService;
	@Autowired
	private RadioAntennaService radioAntennaService;
	@Autowired
	private OperatorService operatorService;

	@Transactional
	public void deleteENodeB(InvENodeB invENodeB) throws UcmdbException {

		ENodeB eNodeB = null;

		if (invENodeB.getId() != null) {
			eNodeB = loadById(invENodeB.getId());
			if (eNodeB == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "ENodeB"));
			}
		}

		if (eNodeB != null) {

			historyDeletedItemService.considerItem(eNodeB);
			warehouseHistoryTrackerService.considerItem(eNodeB);
			decomissionedItemService.considerDeleteNode(invENodeB, invENodeB.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invENodeB, invENodeB.getVersionId());
			circuitService.deleteNodeCircuitForNode(invENodeB, invENodeB.getVersionId());
			delete4GCell(eNodeB.getID_NPT(), eNodeB.getVersionId());
			deleteENodebBandwithes(eNodeB.getId());

			/*
			 * 
			 * String id = enodeBBean.getID_NPT(); for (ENodeB enodeb :
			 * enodeBBean.getConnectedEnodeB().values()) { if(enodeb == null) continue; try
			 * { if(enodeb.getConnectedEnodeB()!=null)
			 * enodeb.getConnectedEnodeB().remove(id); if(enodeb.getNeConnections()!=null)
			 * enodeb.getNeConnections().remove(id);
			 * deleteNeConnections(versionService.getNetworkElementConnectionsBySourceId(
			 * versionId,enodeb.getID_NPT()), versionId);
			 * VersionUpdateManager.getInstance().addENodeB(versionId, enodeb);
			 * getAddPersister().addENodeB(enodeb); }catch(Exception e) { if(enodeb!= null
			 * && enodeb.getObjectId()!= null && enodeBBean!= null &&
			 * enodeBBean.getObjectId()!= null)
			 * log.error("Error while deleting connected eNodeB: "+enodeb.getObjectId()
			 * +" to the main eNodeB: "+enodeBBean.getObjectId()+". Exception: "+e.
			 * getMessage(), e); else log.error(e.getMessage(), e); } }
			 * 
			 * 
			 * 
			 */

			NetworkElementConnection connection = networkElementConnectionService
					.findByVersionIdAndId(eNodeB.getVersionId(), eNodeB.getId());
			if (connection != null) {
				RadioAntenna antenna = versionService.getRadioAntenna(connection.getVersionId(),
						connection.getDestinationElement());
				if (antenna != null) {
					radioAntennaService.delete(antenna);
				}
				networkElementConnectionService.delete(connection);
			}

			networkElementConnectionService.deleteNetworkElementConnectionsBySourceId(invENodeB.getVersionId(),
					invENodeB.getId());
			ranLogicalInterfaceService.deleteConnectedInterfaces(invENodeB.getId(), invENodeB.getVersionId(),
					invENodeB.getNodeType());
			logicalConnectionService.deleteLogicalConnections(invENodeB.getVersionId(), invENodeB.getId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(eNodeB.getId());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(eNodeB.getId(), eNodeB.getVersionId(),
					eNodeB.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(eNodeB,
					eNodeB.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(eNodeB.getVersionId(), eNodeB.getId());
			delete(eNodeB);
			siteComponentService.saveSiteComponent(eNodeB, eNodeB.getVersionId());
		} else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}

	private void delete4GCell(String nodeId, String versionId) {
		lteCellService.delete4GCell(nodeId, versionId);
	}

	private void deleteENodebBandwithes(String nodeId) {
		List<ENodeBBandwidth> eNodeBBandwidths = eNodeBBandwidthService.findByEnodeB(nodeId);
		for (ENodeBBandwidth eNodeBBandwidth : eNodeBBandwidths) {
			eNodeBBandwidthService.delete(eNodeBBandwidth);
		}

	}

	@Transactional
	public ENodeB saveENodeB(InvENodeB invENodeB, String versionId, boolean csvImport) throws UcmdbException {

		ENodeB enodeB = null;
		if (invENodeB.getId() != null) {
			enodeB = loadById(invENodeB.getId());
			if (enodeB == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "ENodeB"));

			}

		} else {
			enodeB = new ENodeB();
			enodeB.setId(getIdStatic());
			invENodeB.setId(enodeB.getId());
		}
		validateNameAndObjectId(invENodeB, versionId);
		enodeB.setName(invENodeB.getName());
		enodeB.setObjectId(invENodeB.getObjectId());
		netStatusService.setStatus(enodeB, invENodeB.getInvNetStatus(), invENodeB.getProvisionedDate());
		enodeB.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());

		String currentSiteId = enodeB.getSite();
		Site currentSite = null;
		if (currentSiteId != null) {
			try {
				currentSite = versionService.getSite(versionId, currentSiteId);
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
		}

		Site newSite = null;
		if (invENodeB.getSiteId() != null) {
			try {
				newSite = siteService.loadById(invENodeB.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}

		if (newSite == null && invENodeB.getId() != null) {

			newSite = currentSite;
			invENodeB.setSiteId(currentSiteId);
		} else if (newSite == null) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}

		ENodeBType enodeBType = null;
		if (invENodeB.getTypeId() != null)
			enodeBType = eNodeBTypeService.loadById(invENodeB.getTypeId());
		if (enodeBType == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.EnodeBType.undefined.EnodeB",
					invENodeB.getTypeName(), invENodeB.getObjectId()));
		ENodeBType existingType = null;
		if (enodeB != null && enodeB.getType() != null) {
			existingType = eNodeBTypeService.loadById(enodeB.getType());
		}
		if (invENodeB.getId() != null)
			physicalConfigurationService.removePhysicalConfiguration(invENodeB, existingType, enodeBType);
		Boolean isTypeChanged = false;
		if(existingType == null || !existingType.getId().equals(enodeBType.getId())) {
			isTypeChanged = true;
		}
		if (!enodeBType.getId().equals(enodeB.getType())) {
			enodeB.setType(enodeBType.getId());
			
			
		}

		siteService.updateSiteBean(enodeB, currentSite, newSite);
		if (newSite != null) {
			enodeB.setSite(newSite.getId());
		}
		enodeB.setOperator(invENodeB.getOperatorId());
		enodeB.setVersionId(versionId);

		enodeB.setTddSupported(invENodeB.getTddSupported());
		enodeB.setUplink64QAMSupported(invENodeB.getUplink64QAMSupported());
		enodeB.setIcicSupported(invENodeB.getIcicSupported());

		enodeB= save(enodeB);
		if (isTypeChanged) {
			physicalConfigurationService.useTemplateAndSave(invENodeB, versionId, enodeBType.getTypeModel(), enodeBType.getDefaultBoardType());
		}
		return enodeB;
	}

	protected void setStatus(Followed node, NetStatus netStatus, LocalDateTime provisionedDate) throws UcmdbException {
		PointElementType elementType = node.getFollowedElmentType();
		if (netStatus != null) {

			if (!nepStatusAttributeService.checkNepStatusAssignement(netStatus.getId(), elementType, true))
				throw new UcmdbException(
						"Selected Nep Status '" + netStatus + "' is no longer assigned to " + elementType);
		}
		node.setNetStatus(netStatus.getId());
		Collection<NepStatusAttribute> nepStatusAttributes = nepStatusAttributeService
				.findByElementTypeAndIsActiveAndNetStatusIsNotNull(elementType, true);
		NepStatusAttribute nepStatusAttribute = null;

		for (NepStatusAttribute attribute : nepStatusAttributes) {
			if (attribute.getNepStatus() != null && attribute.getNepStatus().equals(netStatus.getId())) {
				nepStatusAttribute = attribute;
				break;
			}
		}
		if (netStatus != null && provisionedDate != null && nepStatusAttributes != null
				&& nepStatusAttribute.getHasDate()) {
			node.setProvisionedDate(provisionedDate);
		} else
			node.setProvisionedDate(null);
	}

	public void deleteParentSGWMME(String sgwId, String nodeType, String versionId) {
		List<NetworkElementConnection> networkElementConnections = networkElementConnectionService
				.findAnyMatching(QNetworkElementConnection.networkElementConnection.destinationType.eq(nodeType)
						.and(QNetworkElementConnection.networkElementConnection.destinationElement.eq(sgwId)
								.and(QNetworkElementConnection.networkElementConnection.versionId.eq(versionId))));

		deleteNeConnections(networkElementConnections, versionId);
	}

	private void deleteNeConnections(List<NetworkElementConnection> networkElementConnections, String versionId) {
		for (NetworkElementConnection networkElementConnection : networkElementConnections) {
			networkElementConnectionService.delete(networkElementConnection);
		}

	}

	@Transactional
	public void saveDimensioningENodeB(InvENodeB invNode, String versionId) throws UcmdbException {
		validateInvENodeB(invNode);
		ENodeB enodeb = null;
		if (invNode.getId() != null) {
			enodeb = loadById(invNode.getId());
			if (enodeb == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "eNodeB"));
			}
		} else {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.node.id.not.found", "eNodeB"));
		}

		enodeb.setMaxNbOfCells(invNode.getMaxNbOfCells() != null ? invNode.getMaxNbOfCells().longValue() : null);
		enodeb.setMaxNbOutgoingsPorts(
				invNode.getMaxNbOutgoingsPorts() != null ? invNode.getMaxNbOutgoingsPorts().longValue() : null);
		enodeb.setMaxNbOfUsersSupp(
				invNode.getMaxNbUsersSupported() != null ? invNode.getMaxNbUsersSupported().longValue() : null);
		enodeb.setUplinkPeakThroughput(
				invNode.getUplinkPeakThroughput() != null ? invNode.getUplinkPeakThroughput().floatValue() : null);
		enodeb.setDownlinkPeakThroughput(
				invNode.getDownlinkPeakThroughput() != null ? invNode.getDownlinkPeakThroughput().floatValue() : null);
		enodeb.setMaxPowerInDownlink(
				invNode.getMaxPowerInDownlink() != null ? invNode.getMaxPowerInDownlink().floatValue() : null);

		save(enodeb);
	}

	private void validateInvENodeB(InvENodeB invNode) throws UcmdbException {
		if (invNode.getMaxNbOfCells() != null && invNode.getMaxNbOfCells() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Maximum Number of Cells"));
		}
		if (invNode.getMaxNbOutgoingsPorts() != null && invNode.getMaxNbOutgoingsPorts() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Maximum Number of Outgoing Ports"));
		}
		if (invNode.getMaxNbUsersSupported() != null && invNode.getMaxNbUsersSupported() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Number of Users Supported"));
		}
		if (invNode.getUplinkPeakThroughput() != null && invNode.getUplinkPeakThroughput() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Uplink Peak Throughput"));
		}
		if (invNode.getDownlinkPeakThroughput() != null && invNode.getDownlinkPeakThroughput() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Downlink Peak Throughput"));
		}
		if (invNode.getMaxPowerInDownlink() != null && invNode.getMaxPowerInDownlink() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Power in Downlink"));
		}
	}

	@Transactional
	public void saveNetworkingENodeB(InvENodeB invNode, String versionId) throws UcmdbException {
		ENodeB enodeb = loadById(invNode.getId());
		if (enodeb == null) {
			throw new NoElementFoundException(
					UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "ENodeB"));
		}

		if (invNode.getOperatorId() != null) {
			enodeb.setOperator(invNode.getOperatorId());
		}

		List<NetworkElementConnection> currentElementId = networkElementConnectionService
				.findBySourceElementAndVersionId(enodeb.getId(), versionId);

		Set<String> currentAntennaIds = invNode.getRadioAntennas().stream().map(InvRadioAntenna::getId)
				.collect(Collectors.toSet());

		manageConnections(invNode, versionId, currentElementId.stream()
				.filter(element -> element.getDestinationType().equals(PossibleNodeType.RadioAntenna.toString()))
				.collect(Collectors.toList()), currentAntennaIds, PossibleNodeType.eNodeB,
				PossibleNodeType.RadioAntenna);

		Set<String> currentMmeIds = invNode.getParentMme().stream().map(InvMme::getId).collect(Collectors.toSet());

		manageConnections(invNode, versionId,
				currentElementId.stream()
						.filter(element -> element.getDestinationType().equals(PossibleNodeType.MME.toString()))
						.collect(Collectors.toList()),
				currentMmeIds, PossibleNodeType.eNodeB, PossibleNodeType.MME);

		Set<String> currentENodeBIds = invNode.getConnectedENodeB().stream().map(InvENodeB::getId)
				.collect(Collectors.toSet());

		manageConnections(invNode, versionId,
				currentElementId.stream()
						.filter(element -> element.getDestinationType().equals(PossibleNodeType.eNodeB.toString()))
						.collect(Collectors.toList()),
				currentENodeBIds, PossibleNodeType.eNodeB, PossibleNodeType.eNodeB);

		Set<String> currentSgwIds = invNode.getParentSgw().stream().map(InvSgw::getId).collect(Collectors.toSet());

		manageConnections(invNode, versionId,
				currentElementId.stream()
						.filter(element -> element.getDestinationType().equals(PossibleNodeType.SGW.toString()))
						.collect(Collectors.toList()),
				currentSgwIds, PossibleNodeType.eNodeB, PossibleNodeType.SGW);

		save(enodeb);
	}

	public ENodeB findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}

	public Role4G createRole4G(InvENodeB role4g, String versionId) throws UcmdbException, UcmdbWarning {

		Role4G role4gBean = null;

		role4gBean = (Role4G) createENodeBFactory(role4g, versionId, FactoryOptions.Role4G);

		return role4gBean;

	}

	private ENodeB createENodeBFactory(InvENodeB role4G, String versionId, FactoryOptions option)
			throws UcmdbException, UcmdbWarning {
		ENodeB enodebBean = null;
		switch (option) {
		case Role4G:

			enodebBean = createENodeB(role4G, versionId, new Role4G());
			break;

		default:
			enodebBean = createENodeB(role4G, versionId, new ENodeB());
			UcmdbServiceProvider.getInstance().getPhysicalConfigurationService().useTemplateAndSave(role4G, versionId, role4G.getTypeModel());
			break;
		}
		return enodebBean;

	}

	private ENodeB createENodeB(InvENodeB data, String versionId, ENodeB enodeb) throws UcmdbException, UcmdbWarning {

		ENodeB enodeBBean = null;

		if (enodeb instanceof Role4G) {
			enodeBBean = (Role4G) enodeb;
			((Role4G) enodeb).setRoleContainer(data.getRoleContainer());
		} else
			enodeBBean = enodeb;
		enodeb.setVersionId(versionId);
		String errorBuff = versionService.validateAndUpdateStatusInfos(enodeb, data.getInvNetStatus(),
				data.getInvSubNetStatus(), false);

		Site site = siteService.findByObjectIdAndVersionId(data.getSiteObjectId(), versionId);
		enodeb.setId(getIdStatic());
		enodeb.setName(data.getName());
		data.setId(enodeb.getId());
		enodeb.setObjectId(data.getObjectId());
		enodeb.setBeBwPriority(20L);
		enodeb.setAf11BwPriority(50L);
		enodeb.setAf12BwPriority(30L);

		if (site.getNptView() != null) {
			enodeb.setSite(site.getId());
			enodeb.setVersionId(site.getVersionId());
		}

		ENodeBType currentType = UcmdbServiceProvider.getInstance().geteNodeBTypeService().loadById(data.getTypeId());
		if (currentType != null) {
			enodeb.setType(currentType.getId());
		} else {
			UcmdbException e = new UcmdbException(UcmdbI18nManager
					.getTextParam("ucmdb.exception.enodeBType.undefined.enodeB", data.getTypeName(), data.getTypeId()));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;

		}

		enodeb.setLteCellsTreeMap(new TreeMap<String, LteCell>());
		enodeb.setConnectedEnodeB(new HashMap<String, ENodeB>());
		enodeb.setConnectedAntennas(new HashMap<String, RadioAntenna>());

		testENodeB(enodeb.getId(), enodeb.getName(), site, versionId);

		save(enodeb);

		return enodeb;
	}

	public void testENodeB(String id, String name, Site aSite, String versionId) throws UcmdbException {

		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.enodeB.missing.data", name);
		boolean added = true;
		if (name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if (UcmdbServiceProvider.getInstance().getHssService().hssExist(versionId, name, id)) {
			message = UcmdbI18nManager.getText("ucmdb.exception.enodeB.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if (aSite == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.HSS);
			cat = Category.MISSING_SITE;
			added = false;
		} else if (findInvSiteByObjectId(aSite.getObjectId(), versionId) == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.HSS);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if (name != null && name.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.exception.hss.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (id != null && id.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.exception.hss.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (!added) {
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}

	}

	public InvSite findInvSiteByObjectId(String objectId, String versionId) {
		return UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(objectId, versionId);
	}

	
	
	public ENodeB createENodeB(String id, String name, String siteObjectId, String type, String operator, String oamip,
			String versionId) throws UcmdbException {

		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvENodeB invENodeB = new InvENodeB();

		invENodeB.setName(name);
		invENodeB.setObjectId(id);
		invENodeB.setVersionId(versionId);

		if (site.getNptView() != null) {
			invENodeB.setSiteId(site.getNptView().getId());
			invENodeB.setSiteObjectId(site.getNptView().getObjectId());
			invENodeB.setSiteName(site.getNptView().getName());
			invENodeB.setVersionId(site.getVersionId());
		}

		ENodeBType eNodeBType = enodeBTypeService.findByName(type);

		if (eNodeBType != null) {
			invENodeB.setTypeCategory(eNodeBType.getTypeCategory());
			invENodeB.setTypeId(eNodeBType.getId());
		} else {

			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.enodeBType.undefined.enodeB", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;

		}

		ENodeBType aeNodeBTypeBean = eNodeBTypeService.findByName(type);
		if (aeNodeBTypeBean != null) {
			invENodeB.setTypeCategory(aeNodeBTypeBean.getTypeCategory());
			invENodeB.setTypeId(aeNodeBTypeBean.getId());
		} else {
			UcmdbException e = new UcmdbException(
					I18nManager.getTextParam("exception.enodeBType.undefined.enodeB", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;

		}

		Operator anOper = operatorService.findByName(operator);
		if (anOper != null) {
			invENodeB.setOperatorId(anOper.getId());
			invENodeB.setOperator(anOper);
			invENodeB.setOperatorName(anOper.getName());
		}

		return this.saveENodeB(invENodeB, versionId, false);

	}

}
