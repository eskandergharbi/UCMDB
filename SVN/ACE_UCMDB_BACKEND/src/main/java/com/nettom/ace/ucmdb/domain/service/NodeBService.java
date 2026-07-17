package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.HashSet;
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
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FactoryOptions;
import com.nettom.ace.ucmdb.domain.model.UserTypes.NodeBTransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeBType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture;
import com.nettom.ace.ucmdb.domain.model.network.Circuit;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.NetworkElementConnection;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.RadioAntenna;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QNodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Role3G;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCell;
import com.nettom.ace.ucmdb.domain.model.view.network.InvRadioAntenna;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementConnectionRepository;
import com.nettom.ace.ucmdb.domain.repository.version.NodeBRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.NodeBTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class NodeBService extends NetworkElementService<NodeB, String, NodeBRepository> {

	@Autowired
	RncService rncService;
	@Autowired
	private NetworkElementConnectionRepository networkElementConnectionRepository;
	@Autowired
	SiteService siteService;
	@Autowired
	private NepStatusAttributeService nepStatusAttributeService;
	@Autowired
	private NodeBTypeService nodeBTypeService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private ThreeGCellService threeGCellService;
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private LogicalConnectionService logicalConnectionService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private Level1LinkService level1LinkService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	private NetworkElementConnectionService networkElementConnectionService;
	@Autowired
	private RadioAntennaService radioAntennaService;
	@Autowired
	private RanLogicalInterfaceService ranLogicalInterfaceService;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;

	@Transactional
	public NodeB saveNodeB(InvNodeB invNode, String versionId, boolean csvImport) throws UcmdbException {

		NodeB nodeB = null;
		if (invNode.getId() != null) {
			nodeB = loadById(invNode.getId());
			if (nodeB == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "NodeB"));

			}

		} else {
			nodeB = new NodeB();
			nodeB.setId(getIdStatic());
			invNode.setId(nodeB.getId());
		}
		validateNameAndObjectId(invNode, versionId);
		String name = nodeB.getName();
		Set<String> modifiedNodes = new HashSet<String>();
		NodeBType aNodeBTypeBean = nodeBTypeService.loadById(invNode.getTypeId());
		NodeBType currentType = null;
		if (nodeB.getType() != null) {
			currentType = nodeBTypeService.loadById(nodeB.getType());
		}
		if(invNode.getId() != null)
			physicalConfigurationService.removePhysicalConfiguration(invNode, currentType, aNodeBTypeBean);
		NodeBTransmissionTechnology oldTrTechno = nodeBTypeService.getNodeBTransmissionTechnology(invNode.getTypeId());
		NodeBTransmissionTechnology newTrTechno = NodeBTransmissionTechnology.ATM_Ethernet;
		if (aNodeBTypeBean != null)
			newTrTechno = aNodeBTypeBean.getNodeBTransmissionTechnology();
		else {
			UcmdbException e = new UcmdbException(
					"NodeB Type: " + invNode.getTypeName() + " is undefined for NodeB: " + invNode.getName() + ".");
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
		}
		nodeB.setObjectId(invNode.getObjectId());
		nodeB.setName(invNode.getName());
		Site currentSite = versionService.getSite(versionId, nodeB.getSite());
		Site newSite = null;
		if (invNode.getSiteId() != null)
			newSite = siteService.loadById(invNode.getSiteId());

		siteService.updateSiteBean(nodeB, currentSite, newSite);
		if (newSite != null) {
			nodeB.setSite(newSite.getId());
			nodeB.setVersionId(newSite.getVersionId());
		}
		netStatusService.setStatus(nodeB, invNode.getInvNetStatus(), invNode.getProvisionedDate());

		nodeB.setNodeBType(aNodeBTypeBean.getId());
		Boolean isTypeChanged = false;
		if(currentType == null || !currentType.getId().equals(aNodeBTypeBean.getId())) {
			isTypeChanged = true;
		}
		if ((currentType == null && aNodeBTypeBean != null) || !aNodeBTypeBean.getId().equals(currentType.getId())) {
			nodeB.setType(aNodeBTypeBean.getId());
 				
		}

		try {
			nodeB.setEthVCMapping(invNode.getEthVcMapping());
		} catch (Exception e) {
			nodeB.setEthVCMapping(null);// auto
		}
		boolean shouldRedimension = false;
		if (newTrTechno != oldTrTechno) {
			TransmissionArchitecture newTrArch = TransmissionArchitecture.ALL_OVER_LEGACY;

			shouldRedimension = true;
			trafficManager.updateNodeBTransmissionTechnology(nodeB.getID_NPT(), oldTrTechno, newTrTechno, newTrArch,
					versionId);

		}
		if(csvImport) {
			
			nodeB.setMaxNbCells(invNode.getMaxNbCells());
			nodeB.setMaxNbErlangs(invNode.getMaxNbErlangs());
			nodeB.setMaxNbPsUsersSupp(invNode.getMaxNbPsUsersSupp());
			nodeB.setMaxNbCsUsersSupp(invNode.getMaxNbCsUsersSupp());
			nodeB.setMaxCsDLTrput(invNode.getMaxCsdltrPut());
			nodeB.setMaxCsULTrput(invNode.getMaxCsultrPut());
			nodeB.setMaxPsDLTrput(invNode.getMaxPsdltrPut());
			nodeB.setMaxDLTrput(invNode.getMaxDltrPut());
			nodeB.setMaxULTrput(invNode.getMaxUltrPut());
			nodeB.setMaxAvailableChannelDownlink(invNode.getMaxAvailableChannelDownlink());
			nodeB.setMaxAvailableChannelUplink(invNode.getMaxAvailableChannelUplink());
			nodeB.setAvailableCesPerCellinDownLink(invNode.getAvailableCesPerCellIndl());
			nodeB.setAvailableCesPerCellinUpLink(invNode.getAvailableCesPerCellInul());
			nodeB.setMaxTransmitPowerPerCell(invNode.getMaxTrPowerPerCell());
			nodeB.setMaxRtwpPerCell(invNode.getMaxRtwpPerCell());
			nodeB.setMaxTransmitPower(invNode.getMaxTrPower());
			nodeB.setOperator(invNode.getOperatorId());
			//nodeB.setRnc(invNode.getOldRnc());
			
		}
	   NodeB result = save(nodeB);

		if (!invNode.getName().equals(name) && !shouldRedimension) {

			trafficManager.renameTrafficUnitForNode(nodeB.getID_NPT(), name, invNode.getObjectId(), versionId, true);
			if (!csvImport)
				trafficManager.processAfterDimension(invNode, versionId);
		}
		if (shouldRedimension && !csvImport) {
			trafficManager.redimensionNodes(modifiedNodes, versionId);
			trafficManager.deleteTrafficRow(invNode, versionId);
			trafficManager.processAfterDimension(invNode, versionId);
		}
		if(isTypeChanged)
		physicalConfigurationService.useTemplateAndSave(invNode, versionId, aNodeBTypeBean.getTypeModel(), aNodeBTypeBean.getDefaultBoardType());
		return result ;
	}

	 

	@Transactional
	public void deleteNodeB(InvNodeB invNodeB) throws UcmdbException {
		NodeB nodeB = null;

		if (invNodeB.getId() != null) {
			nodeB = loadById(invNodeB.getId());
			if (nodeB == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "nodeb"));
			}
		}

		if (nodeB != null) {

			historyDeletedItemService.considerItem(nodeB);
			warehouseHistoryTrackerService.considerItem(nodeB);
			decomissionedItemService.considerDeleteNode(invNodeB, invNodeB.getVersionId());

			Set<String> modifiedNodes = new HashSet<String>();
			modifiedNodes.add(nodeB.getId());

			List<Level1Link> l1list = level1LinkService.getL1Link(nodeB.getId(), nodeB.getVersionId());// done

			if (nodeB.getRnc() != null) {
				Rnc rnc = rncService.findByObjectIdAndVersionId(nodeB.getObjectId(), nodeB.getVersionId());
				rncService.deleteById(nodeB.getRnc());
				// rnc.removeNodeB(nodeB); ??
			}

			// remove from network

			Iterator<Level1Link> l1iter = l1list.iterator();
			while (l1iter.hasNext()) {
				Level1Link l1 = (Level1Link) l1iter.next();
				if (l1 != null)
					level1LinkService.deleteL1Link(l1, nodeB.getVersionId());
			}

			List<Circuit> circuits = circuitService.findByVersionIdAndId(nodeB.getObjectId(), nodeB.getVersionId());
			for (Circuit circuit : circuits) {
				if(circuit != null) {
					circuitService.deleteCircuit(circuit.getID_NPT(), modifiedNodes, circuit.getVersionId());
				}
			}

			trafficManager.redimensionNodes(modifiedNodes, nodeB.getVersionId());
			trafficManager.deleteTrafficRow(invNodeB, nodeB.getVersionId());
			trafficManager.processAfterDimension(invNodeB, nodeB.getVersionId());
			ipAddressingService.deleteIpNode(nodeB.getID_NPT(), nodeB.getVersionId());

			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invNodeB, nodeB.getVersionId());// to be complete
																										// later
																										// (applyReRouting,findLinkForReRouting)

			// delete nodeb cells
			ThreeGCell threeGCell = threeGCellService.findByBtsOrNodeB(nodeB.getId());
			if (threeGCell != null)
				threeGCellService.delete3GCell(threeGCell.getID_NPT(), nodeB.getVersionId(), nodeB.getNeType());

			// delete antennas to be done later

			NetworkElementConnection connection = networkElementConnectionService
					.findByVersionIdAndId(nodeB.getVersionId(), nodeB.getId());
			if (connection != null) {
				RadioAntenna antenna = versionService.getRadioAntenna(connection.getVersionId(),
						connection.getDestinationElement());
				if (antenna != null) {
					radioAntennaService.delete(antenna);
				}
				networkElementConnectionService.delete(connection);
			}

			ranLogicalInterfaceService.deleteConnectedInterfaces(nodeB.getId(), nodeB.getVersionId(),
					nodeB.getNeType());

			// Delete logical connections and associated participants
			logicalConnectionService.deleteLogicalConnections(nodeB.getVersionId(), nodeB.getId());

			// deleteRelatedPointTemplateElements(nodeB.getID_NPT());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(nodeB.getID_NPT());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(nodeB.getId(), nodeB.getVersionId(),
					nodeB.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(nodeB,
					nodeB.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(nodeB.getVersionId(), nodeB.getId());

			delete(nodeB);
			siteComponentService.saveSiteComponent(nodeB, nodeB.getVersionId());
		} else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}

	List<NodeB> findByOldRncAndVersionId(String oldRnc, String versionId) {
		return getRepository().findByOldRncAndVersionId(oldRnc, versionId);
	}

	public void removeNodeBParentNodes(String rncId, String versionId) {
		List<NodeB> nodeBs = findAnyMatching(QNodeB.nodeB.rnc.eq(rncId).and(QNodeB.nodeB.versionId.eq(versionId)));
		for (NodeB nodeB : nodeBs) {
			nodeB.setRnc(null);
			save(nodeB);
		}
	}

	@Transactional
	public void saveDimensioningNodeB(InvNodeB invNode, String versionId) throws UcmdbException {
		validateInvNodeB(invNode);
		NodeB nodeb = null;
		if (invNode.getId() != null) {
			nodeb = loadById(invNode.getId());
			if (nodeb == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "NodeB"));
			}
		} else {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.node.id.not.found", "NodeB"));

		}

		nodeb.setMaxNbCells(invNode.getMaxNbCells() != null ? invNode.getMaxNbCells().longValue() : null);
		nodeb.setMaxNbErlangs(invNode.getMaxNbErlangs() != null ? invNode.getMaxNbErlangs().floatValue() : null);
		nodeb.setMaxNbPsUsersSupp(
				invNode.getMaxNbPsUsersSupp() != null ? invNode.getMaxNbPsUsersSupp().intValue() : null);
		nodeb.setMaxNbCsUsersSupp(
				invNode.getMaxNbCsUsersSupp() != null ? invNode.getMaxNbCsUsersSupp().intValue() : null);
		nodeb.setMaxCsDLTrput(invNode.getMaxCsdltrPut() != null ? invNode.getMaxCsdltrPut().floatValue() : null);
		nodeb.setMaxCsULTrput(invNode.getMaxCsultrPut() != null ? invNode.getMaxCsultrPut().floatValue() : null);
		nodeb.setMaxPsDLTrput(invNode.getMaxPsdltrPut() != null ? invNode.getMaxPsdltrPut().floatValue() : null);
		nodeb.setMaxPsULTrput(invNode.getMaxPsultrPut() != null ? invNode.getMaxPsultrPut().floatValue() : null);
		nodeb.setMaxDLTrput(invNode.getMaxDltrPut() != null ? invNode.getMaxDltrPut().floatValue() : null);
		nodeb.setMaxULTrput(invNode.getMaxUltrPut() != null ? invNode.getMaxUltrPut().floatValue() : null);
		nodeb.setMaxAvailableChannelDownlink(
				invNode.getMaxAvailableChannelDownlink() != null ? invNode.getMaxAvailableChannelDownlink().intValue()
						: null);
		nodeb.setMaxAvailableChannelUplink(
				invNode.getMaxAvailableChannelUplink() != null ? invNode.getMaxAvailableChannelUplink().intValue()
						: null);
		nodeb.setAvailableCesPerCellinDownLink(
				invNode.getAvailableCesPerCellIndl() != null ? invNode.getAvailableCesPerCellIndl().intValue() : null);
		nodeb.setAvailableCesPerCellinUpLink(
				invNode.getAvailableCesPerCellInul() != null ? invNode.getAvailableCesPerCellInul().intValue() : null);
		nodeb.setMaxTransmitPowerPerCell(
				invNode.getMaxTrPowerPerCell() != null ? invNode.getMaxTrPowerPerCell().floatValue() : null);
		nodeb.setMaxRtwpPerCell(invNode.getMaxRtwpPerCell() != null ? invNode.getMaxRtwpPerCell().floatValue() : null);
		nodeb.setMaxTransmitPower(invNode.getMaxTrPower() != null ? invNode.getMaxTrPower().floatValue() : null);

		save(nodeb);
	}

	private void validateInvNodeB(InvNodeB invNode) throws UcmdbException {
		if (invNode.getMaxNbCells() != null && invNode.getMaxNbCells() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Number of Cells"));
		}
		if (invNode.getMaxNbErlangs() != null && invNode.getMaxNbErlangs() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Number of Erlangs"));
		}
		if (invNode.getMaxNbPsUsersSupp() != null && invNode.getMaxNbPsUsersSupp() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Number of PS Users Supported"));
		}
		if (invNode.getMaxNbCsUsersSupp() != null && invNode.getMaxNbCsUsersSupp() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Number of CS Users Supported"));
		}
		if (invNode.getMaxCsdltrPut() != null && invNode.getMaxCsdltrPut() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max CS Downlink Throughput"));
		}
		if (invNode.getMaxCsultrPut() != null && invNode.getMaxCsultrPut() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max CS Uplink Throughput"));
		}
		if (invNode.getMaxPsdltrPut() != null && invNode.getMaxPsdltrPut() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max PS Downlink Throughput"));
		}
		if (invNode.getMaxPsultrPut() != null && invNode.getMaxPsultrPut() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max PS Uplink Throughput"));
		}
		if (invNode.getMaxDltrPut() != null && invNode.getMaxDltrPut() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Downlink Throughput"));
		}
		if (invNode.getMaxUltrPut() != null && invNode.getMaxUltrPut() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Uplink Throughput"));
		}
		if (invNode.getMaxAvailableChannelDownlink() != null && invNode.getMaxAvailableChannelDownlink() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Available Channel elements in Downlink"));
		}
		if (invNode.getMaxAvailableChannelUplink() != null && invNode.getMaxAvailableChannelUplink() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Available Channel elements in Uplink"));
		}
		if (invNode.getAvailableCesPerCellIndl() != null && invNode.getAvailableCesPerCellIndl() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Available CEs per cell in Downlink"));
		}
		if (invNode.getAvailableCesPerCellInul() != null && invNode.getAvailableCesPerCellInul() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Available CEs per cell in Uplink"));
		}
		if (invNode.getMaxTrPowerPerCell() != null && invNode.getMaxTrPowerPerCell() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Transmit Power per cell"));
		}
		if (invNode.getMaxRtwpPerCell() != null && invNode.getMaxRtwpPerCell() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max RTWP per Cell"));
		}
		if (invNode.getMaxTrPower() != null && invNode.getMaxTrPower() < 0) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero",
					"Max Transmit Power"));
		}
	}

	@Transactional
	public void saveNetworkingNodeB(InvNodeB invNode, String versionId) throws UcmdbException {
		NodeB nodeB = null;
		if (invNode.getId() != null) {
			nodeB = loadById(invNode.getId());
			if (nodeB == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "NodeB"));
			}
		} else {
			throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.node.id.not.found", "NodeB"));
		}

		if (invNode.getOperatorId() != null) {
			nodeB.setOperator(invNode.getOperatorId());
		}
		nodeB.setOldRnc(nodeB.getRnc());
		nodeB.setRnc(invNode.getParentNodeId());

		List<NetworkElementConnection> currentConnections = networkElementConnectionRepository
				.findBySourceElementAndVersionId(nodeB.getId(), versionId);

		Set<String> currentAntennaIds = invNode.getRadioAntennas().stream().map(InvRadioAntenna::getId)
				.collect(Collectors.toSet());

		for (InvRadioAntenna radioAntenna : invNode.getRadioAntennas()) {
			boolean exists = currentConnections.stream()
					.anyMatch(conn -> conn.getDestinationElement().equals(radioAntenna.getId()));

			if (!exists) {
				NetworkElementConnection connection = new NetworkElementConnection();
				connection.setId(getIdStatic());
				connection.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
				connection.setSourceElement(nodeB.getId());
				connection.setDestinationElement(radioAntenna.getId());
				connection.setVersionId(versionId);
				connection.setSourceType(PossibleNodeType.NodeB.toString());
				connection.setDestinationType(PossibleNodeType.RadioAntenna.toString());

				saveNetworkElementConnection(connection);
			}
		}

		for (NetworkElementConnection connection : currentConnections) {
			if (!currentAntennaIds.contains(connection.getDestinationElement())) {
				if (connection.getSourceElement().equals(nodeB.getId())
						&& connection.getVersionId().equals(versionId)) {
					networkElementConnectionRepository.delete(connection);
				}
			}
		}

		save(nodeB);
	}

	@Override
	protected void saveNetworkElementConnection(NetworkElementConnection connection) {
		networkElementConnectionRepository.save(connection);
	}

	public void saveNodeBThreeGGlobal(InvNodeB invNodeB, String versionId) {

	}

	public NodeB findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}

	public Role3G createRole3G(InvNodeB role3g, String versionId) throws UcmdbException {

		Role3G role3gBean = null; 
		try {
			role3gBean = (Role3G) createNodeBFactory(role3g, versionId, FactoryOptions.Role3G);
		} catch (Exception e) {
			getLogger().error("Error creating role3gBean:", e.getMessage());
		}
		return role3gBean;
	}

	private NodeB createNodeBFactory(InvNodeB role3g, String versionId, FactoryOptions option) throws UcmdbException {
		NodeB nodebBean;
		switch (option) {
		case Role3G:
			nodebBean = createNodeB(role3g, versionId, new Role3G());
			break;

		default:
			nodebBean = createNodeB(role3g, versionId, new NodeB());
			physicalConfigurationService.useTemplateAndSave(role3g, versionId, null);
			break;
		}
		return nodebBean;
	}

	private NodeB createNodeB(InvNodeB data, String versionId, NodeB nodeB) throws UcmdbException {
		NodeB nodeBBean = null;

		if (nodeB instanceof Role3G) {
			nodeBBean = (Role3G) nodeB;
			((Role3G) nodeB).setRoleContainer(data.getRoleContainer());
		}
			
		else
			nodeBBean = nodeB;

		nodeB.setVersionId(versionId);
		try {
			netStatusService.setStatus(nodeB, data.getInvNetStatus(), data.getProvisionedDate());
		} catch (UcmdbException e) {
			getLogger().error(e.getMessage());
		}
		validateNameAndObjectId(data, versionId);
		nodeB.setId(getIdStatic());
		nodeB.setName(data.getName());
		data.setId(nodeB.getId());
		nodeB.setObjectId(data.getObjectId());
		nodeB.setExternalCode(data.getExternalCode());
		nodeB.setBeBwPriority(20L);
		nodeB.setAf11BwPriority(50L);
		nodeB.setAf12BwPriority(30L);
		Site site = siteService.findByObjectIdAndVersionId(data.getSiteObjectId(), versionId);
		if (site.getNptView() != null) {
			nodeB.setSite(site.getId());
			nodeB.setVersionId(site.getVersionId());
		}
		NodeBType currentType = null;
		if (data.getTypeId()!= null) {
			currentType = nodeBTypeService.loadById(data.getTypeId());
		}
		if(currentType!=null)
			nodeB.setType(currentType.getId());
		else {
			UcmdbException e = new UcmdbException(
					"NodeB Type: " + data.getTypeName() + " is undefined for NodeB: " + data.getName() + ".");
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
		}
		save(nodeB);
		return nodeB;
	}



	public void testNodeB(String objectId, String name, Site aSite, String versionId) throws UcmdbException{
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.nodeb.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		NodeB existeNodeB = null;
		Site existeSite = UcmdbServiceProvider.getInstance().getSiteService().loadById(aSite.getID_NPT());
		existeNodeB = null;
		try {
			existeNodeB = findByObjectIdAndVersionId(objectId, versionId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if(existeNodeB != null)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.nodeb.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(existeSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.MFS);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.nodeb.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(objectId != null && objectId.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.nodeb.id.less.characters");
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

	public NodeB createNodeB(String id, String name, String siteObjectId, String type, String ethVcMappingStr,
	        String versionId) throws UcmdbException {
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvNodeB invNode = new InvNodeB();

		invNode.setName(name);
		invNode.setObjectId(id);
		invNode.setVersionId(versionId);
		invNode.setEthVcMapping(VCMapping.valueOf(ethVcMappingStr));

		if (site.getNptView() != null) {
			invNode.setSiteId(site.getNptView().getId());
			invNode.setSiteObjectId(site.getNptView().getObjectId());
			invNode.setSiteName(site.getNptView().getName());
			invNode.setVersionId(site.getVersionId());
		}

		NodeBType mfsType = nodeBTypeService.findNodeBTypeByName(type);

		if (mfsType != null) {
			invNode.setTypeCategory(mfsType.getTypeCategory());
			invNode.setTypeId(mfsType.getId());
		} else{
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.nodeBType.undefined.nodeB", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			}

		return saveNodeB(invNode, versionId, false);	
		

	}
	
	
	public List<NodeB> findByVersionIdAndSite(String versionId, String siteId){
		return getRepository().findByVersionIdAndSite(versionId,siteId);
	}
}
