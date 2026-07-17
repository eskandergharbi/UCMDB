package com.nettom.ace.ucmdb.domain.service.view;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dto.ConfigurationDTO;
import com.nettom.ace.ucmdb.domain.dto.PortFlowDirectionDTO;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkConfiguration;
import com.nettom.ace.ucmdb.domain.model.UserTypes.SignalFlowDirection;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypePort;
import com.nettom.ace.ucmdb.domain.model.catalog.InvBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.QBoardTypePort;
import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.PortType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.PortFlowDirection;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;
import com.nettom.ace.ucmdb.domain.model.preferences.SignalFlowPossibility;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvInterfaceAssociation;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.view.InvTransmissionLinkRepository;
import com.nettom.ace.ucmdb.domain.service.SignalFlowPossibilityService;
import com.nettom.ace.ucmdb.domain.service.SignalFlowService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.catalog.InvBoardTypeService;
import com.nettom.ace.ucmdb.domain.service.network.TrafficUnitService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvTransmissionLinkService
		extends UcmdbGenericEntityService<InvTransmissionLink, String, InvTransmissionLinkRepository> {
	@Autowired
	private InvNodeInterfaceService invNodeInterfaceService;
	@Autowired
	private InvInterfaceAssociationService invInterfaceAssociationService;
	@Autowired
	private InvBoardService invBoardService;
	@Autowired
	private InvTransmissionLinkTypeService invTransmissionLinkTypeService;
	@Autowired
	private TrafficUnitService trafficUnitService;
	@Autowired
	private InvWdmService invWdmService;
	@Autowired
	private SignalFlowService signalFlowService;
	@Autowired
	private SignalFlowPossibilityService signalFlowPossibilityService;
	@Autowired
	private InvBoardTypeService invBoardTypeService;

	public InvTransmissionLink findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId);
	}

	public String getLinkConfiguration(String versionId, String trLinkId) {
		String config = "";

		boolean isXpic = false, rlag = false;
		int protectionSize1 = 0;
		int protectionSize2 = 0;
		int size1 = 1;
		int size2 = 0;
		boolean xpic1 = false, xpic2 = false;
		List<String> interface1Protections = null;
		List<String> interface2Protections = null;
		InvTransmissionLink link = getRepository().findByVersionIdAndId(versionId, trLinkId);
		if (link != null && link.isConfigured()) {
			List<InvInterfaceAssociation> interface1Channels = null;
			List<InvInterfaceAssociation> interface2Channels = null;

			InvNodeInterface interface1 = invNodeInterfaceService.loadById(link.getNodeInterface1Id());

			interface1Channels = invInterfaceAssociationService.findByVersionIdAndNodeIdAndDtype(versionId,
					interface1.getNodeId(), "InterfaceChannel");
			if (interface1Channels != null) {
				interface1Protections = new ArrayList<String>();
				for (InvInterfaceAssociation o : interface1Channels) {
					List<String> oList = invInterfaceAssociationService.findAssociationInterfaceKey(versionId,
							interface1.getNodeId(), o.getMainInterfaceKey(), "InterfaceProtection");

					if (oList != null) {
						interface1Protections.addAll(oList);
					}
					if (invInterfaceAssociationService.findAssociationInterfaceKey(versionId, interface1.getNodeId(),
							o.getMainInterfaceKey(), "InterfaceXpic").size() > 0) {
						xpic1 = true;
					}
				}
			}
			List<String> oList = invInterfaceAssociationService.findAssociationInterfaceKey(versionId,
					interface1.getNodeId(), interface1.getNodeIndex(), "InterfaceProtection");
			if (oList != null) {
				interface1Protections.addAll(oList);
			}
			if (invInterfaceAssociationService.findAssociationInterfaceKey(versionId, interface1.getNodeId(),
					interface1.getNodeIndex(), "InterfaceXpic").size() > 0) {
				xpic1 = true;
			}

			InvBoard board1 = invBoardService.findByIdAndVersionId(interface1.getBoardId(), versionId);
			if (board1 != null && board1.getProtectionBoardId() != null)
				protectionSize1 = 1;
			InvNodeInterface interface2 = invNodeInterfaceService.loadById(link.getNodeInterface2Id());

			interface2Channels = invInterfaceAssociationService.findByVersionIdAndNodeIdAndDtype(versionId,
					interface2.getNodeId(), "InterfaceChannel");
			if (interface2Channels != null) {
				interface2Protections = new ArrayList<String>();
				for (InvInterfaceAssociation o : interface2Channels) {
					oList = invInterfaceAssociationService.findAssociationInterfaceKey(versionId,
							interface2.getNodeId(), o.getMainInterfaceKey(), "InterfaceProtection");
					if (oList != null) {
						interface2Protections.addAll(oList);
					}
					if (invInterfaceAssociationService.findAssociationInterfaceKey(versionId, interface1.getNodeId(),
							o.getMainInterfaceKey(), "InterfaceXpic").size() > 0) {
						xpic2 = true;
					}
				}
			}
			oList = invInterfaceAssociationService.findAssociationInterfaceKey(versionId, interface2.getNodeId(),
					interface2.getNodeIndex(), "InterfaceProtection");
			if (oList != null) {
				interface2Protections.addAll(oList);
			}
			if (invInterfaceAssociationService.findAssociationInterfaceKey(versionId, interface2.getNodeId(),
					interface2.getNodeIndex(), "InterfaceXpic").size() > 0) {
				xpic2 = true;
			}

			InvBoard board2 = invBoardService.findByIdAndVersionId(interface2.getBoardId(), versionId);
			if (board2 != null && board2.getProtectionBoardId() != null)
				protectionSize2 = 1;
			if (board1 != null && board1.getXpicBoardId() != null && board2 != null && board2.getXpicBoardId() != null)
				isXpic = true;

			if (invInterfaceAssociationService.getMainInterfaceKey(versionId, interface1.getNodeId(),
					interface1.getNodeIndex()))
				protectionSize1 = 1;
			if (invInterfaceAssociationService.getMainInterfaceKey(versionId, interface2.getNodeId(),
					interface2.getNodeIndex()))
				protectionSize2 = 1;

			size1 = interface1Channels.size();
			size2 = interface2Channels.size();

			rlag = link.isMwLinkAndEnabledRlag();

			if (interface1Protections != null && interface1Protections.size() > 0) {
				protectionSize1 = interface1Protections.size();
			}

			if (interface2Protections != null && interface2Protections.size() > 0) {
				protectionSize2 = interface2Protections.size();
			}

			if (!isXpic) {
				isXpic = xpic1 && xpic2;
			}
		}

		config = LinkConfiguration.getLinkConfigurationValue((size1 < size2 ? size1 : size2) + 1,
				(protectionSize1 < protectionSize2 ? protectionSize1 : protectionSize2), isXpic, rlag);

		return config;
	}

	public float getTrLinkMetric(String trLinkId, String linkTypeId, String versionId) {
		/*	float metricValue = 0f;
		try
		{*/
		float defaultValue = 100f * 1024f * 1024f;
		if (linkTypeId == null) {
			return defaultValue;
		}
		InvTransmissionLinkType trLinkType = invTransmissionLinkTypeService.loadById(linkTypeId);
		if (trLinkType == null)
			return defaultValue;
		Float capacity = trLinkType.getCapacity();
		Long e1Capacity = trLinkType.getMaxE1Capacity();
		if (trLinkId != null) {
			InvTransmissionLink trLink = getRepository().findByVersionIdAndId(versionId, trLinkId);
			if (trLink != null) {
				capacity = trLink.getCapacity();
				e1Capacity = trLink.getMaxE1Capacity();
			}
		}
		float freeKb;
		if (trLinkType.getTransmissionTechnology() == UserTypes.TransmissionTechnology.SDH)
			freeKb = (e1Capacity * 155 / 63) * 1024;
		else if (trLinkType.getTransmissionTechnology().compareTo(UserTypes.TransmissionTechnology.HYBRID) == 0)
			freeKb = capacity * 1024;
		else if (trLinkType.getTransmissionTechnology().hasEthernetRole())
			freeKb = capacity * 1024;
		else
			freeKb = e1Capacity * 2048;
		if (trLinkId != null)
			for (TrafficUnit trafUnit : trafficUnitService.findByVersionId(versionId)) {
				if (trafUnit.getTransmissionLinkId() != null)
					if (trafUnit.getTransmissionLinkId().equals(trLinkId))
						if (trafUnit.getTrafficType() != UserTypes.TrafficType.ETH_PORT) {
							freeKb = freeKb - trafUnit.getCapacity();
						}
			}

		if (freeKb > 0) {
			freeKb = freeKb * 1024; // in Kbps
			float metric = defaultValue / freeKb;
			if (metric < 1f)
				metric = 1;
			else {
				int metric1 = Math.round(metric);
				if (metric1 < metric)
					metric = metric1 + 1;
				else
					metric = metric1;
			}
			return metric;
		}

		
		/*	metricValue = UcmdbServices.getInstance().getInvTransmissionLinkService()
					.getTrLinkMetric(editedElement.getId(), listener.getValue().getId(), getSelectedVersionId());

		}
		catch(Exception e)
		{
			metricValue = 1;
		}*/
		return defaultValue;
	}

	public PortFlowDirection getFreePortDirection(InvNodeInterface nodeInterface, String intrusConnection,
			String versionId) {
		/**
		 * The nodeInterface contains only the name and ID on the UI.
		 * In EDIT mode, the nodeId is null, so we need to retrieve the node
		 * again from the database to get all its information.
		 * Otherwise, the nodeId will always remain null.
		 */
		nodeInterface=UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(nodeInterface.getId());
		String nodeId = nodeInterface.getNodeId();

		Collection<SignalFlow> flows = null;
		InvWdm invWdm = invWdmService.loadById(nodeId);
		if (invWdm != null)
			flows = signalFlowService.findAllByNodeIdAndVersionId(nodeId, versionId).values();

		if ((NodeInterfaceType.IF.equals(NodeInterfaceType.fromString(nodeInterface.getInterfaceType())))
				&& invBoardService.findByIdAndVersionId(nodeInterface.getBoardId(), versionId).isSupportPmp())
			return PortFlowDirection.TWO_Strands;
		if (nodeInterface.getNodeId() == null || !(invWdm != null))
			return PortFlowDirection.TWO_Strands;

		PortFlowDirection direction = getInterfaceDirection(nodeInterface, versionId);
		int nbConnections = 0;
		// check links
		if (nodeInterface.getTrlinkIds() != null) {
			for (String linkId : nodeInterface.getTrlinkIds()) {
				if (intrusConnection != null && intrusConnection.equals(linkId))
					continue;
				InvTransmissionLink link = getRepository().findByVersionIdAndId(versionId, linkId);
				if (link != null) {
					PortFlowDirection linkDirection = link.getDirection();
					nbConnections += (linkDirection == PortFlowDirection.TWO_Strands ? 2 : 1);
				}
			}
		}
		// check signal flow
		if (flows != null && nodeInterface.getId() != null) {
			for (SignalFlow flow : flows) {
				if (intrusConnection != null && intrusConnection.equals(flow.getId()))
					continue;
				if (flow.getInterface1Id().equals(nodeInterface.getId())
						|| flow.getInterface2Id().equals(nodeInterface.getId())
						|| flow.getInterface1Id().equals(nodeInterface.getNodeIndex())
						|| flow.getInterface2Id().equals(nodeInterface.getNodeIndex())) {
					String nextId = (flow.getInterface1Id().equals(nodeInterface.getId())
							|| flow.getInterface1Id().equals(nodeInterface.getNodeIndex())) ? flow.getInterface2Id()
									: flow.getInterface1Id();
					InvNodeInterface nextInterface = invNodeInterfaceService.loadById(nextId);
					if (nextInterface == null)
						nextInterface = invNodeInterfaceService.findByNodeIdAndNodeIndex(nodeInterface.getNodeId(),
								nextId);
					if (nextInterface != null)
						if (nodeInterface.getInterfaceType() != null && nextInterface.getInterfaceType() != null)
							if ((isLambdaClient(nodeInterface, versionId)
									|| NodeInterfaceType.fromString(nodeInterface.getInterfaceType()).isTranceiver())
									&& isLambdaLine(nextInterface, versionId))
								continue;
							else if ((isLambdaClient(nodeInterface, versionId)
									|| NodeInterfaceType.fromString(nodeInterface.getInterfaceType()).isTranceiver())
									&& isLambdaLine(nodeInterface, versionId))
								continue;
					if (flow.getPossibilityId() != null) {
						SignalFlowPossibility possibility = signalFlowPossibilityService
								.loadById(flow.getPossibilityId());
						if (possibility != null) {
							nbConnections += (possibility.getDirection() == SignalFlowDirection.BI ? 2 : 1);
						}
					} else
						nbConnections++;
				}
			}
		}
		if (nbConnections == 0)
			return direction;
		else if (nbConnections == 1 && direction == PortFlowDirection.TWO_Strands)
			return PortFlowDirection.ONE_Strand;
		else
			return null;
	}

	public PortFlowDirection getInterfaceDirection(InvNodeInterface nodeInterface, String boardTypeId) {
		PortFlowDirection direction = PortFlowDirection.TWO_Strands;
		if (boardTypeId != null) {
			List<InvBoardType> types = null;
			if (boardTypeId != null)
				types = invBoardTypeService.findByBoardTypeId(boardTypeId);
			if (types != null) {
				for (BoardTypePort type : UcmdbServiceProvider.getInstance().getBoardTypePortService()
						.findAnyMatching(QBoardTypePort.boardTypePort.boardTypeId.eq(boardTypeId)))
					if (type.getIndex().equals(nodeInterface.getInterfaceIndex().toString()))
						if (type.getPortFlowDirection() != null)
							return type.getPortFlowDirection();
			}

		}

		return direction;
	}

	public boolean isLambdaClient(InvNodeInterface invNodeInterface, String versionId) {
		String boardTypeId = invBoardService.findByIdAndVersionId(invNodeInterface.getBoardId(), versionId)
				.getBoardTypeId();

		if (boardTypeId != null && invNodeInterface.getInterfaceType() != null) {
			InvBoardType invBoardType = null;
			if (boardTypeId != null) {
				invBoardType = invBoardTypeService.findFirstByBoardTypeId(boardTypeId);

				if ((invBoardType.isTransponder() || invBoardType.isTributary()) && NodeInterfaceType
						.fromString(invNodeInterface.getInterfaceType()).getPortType().equals(PortType.Client))
					return true;
			}
		}
		return false;
	}

	public boolean isLambdaLine(InvNodeInterface invNodeInterface, String versionId) {
		String boardTypeId = invBoardService.findByIdAndVersionId(invNodeInterface.getBoardId(), versionId)
				.getBoardTypeId();

		if (boardTypeId != null && invNodeInterface.getInterfaceType() != null) {
			InvBoardType invBoardType = null;
			if (boardTypeId != null) {
				invBoardType = invBoardTypeService.findFirstByBoardTypeId(boardTypeId);

				if ((invBoardType.isTransponder() || invBoardType.isLine()) && NodeInterfaceType
						.fromString(invNodeInterface.getInterfaceType()).getPortType().equals(PortType.Line))
					return true;
			}
		}
		return false;
	}
	
	public InvTransmissionLink findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId);
	}
	
	public List<InvTransmissionLink> findBySiteIdAndVersionId(String siteId, String versionId) {
		QInvTransmissionLink trLink = QInvTransmissionLink.invTransmissionLink;
		return findAnyMatching(trLink.versionId.eq(versionId)
				.and(trLink.fromSite.eq(siteId).or(trLink.toSite.eq(siteId))));
	}

	public List<String> getIdsByInterfaceIds(Set<String> nodeInterfaceIds, String versionId) {
		QInvTransmissionLink trLink = QInvTransmissionLink.invTransmissionLink;
		return getJPAQueryFactory().select(trLink.id).from(trLink)
				.where(trLink.nodeInterface1Id.in(nodeInterfaceIds).or(trLink.nodeInterface2Id.in(nodeInterfaceIds))).fetch();
	}
	
	public InvTransmissionLink findByIdAndVersionId(String id, String versionId) {
		QInvTransmissionLink trLink = QInvTransmissionLink.invTransmissionLink;
		return getJPAQueryFactory().select(trLink).from(trLink)
				.where(trLink.id.eq(id).and(trLink.versionId.eq(versionId))).fetchOne();
	}
	
	public List<InvTransmissionLink> findbyIdsAndVersionId(Collection<String> ids, String versionId){
		QInvTransmissionLink trLink = QInvTransmissionLink.invTransmissionLink;
		return getJPAQueryFactory().select(trLink).from(trLink)
				.where(trLink.id.in(ids).and(trLink.versionId.eq(versionId))).fetch();
	}

	public List<InvTransmissionLink> getExternalLinksOfSite(String siteId) {
		QInvTransmissionLink trLink = QInvTransmissionLink.invTransmissionLink;
		return findAnyMatching(trLink.fromSiteId.eq(siteId).and(trLink.toSiteId.eq(siteId).not()));
	}
	
	public List<InvTransmissionLink> getInternalLinksOfSite(String siteId) {
		QInvTransmissionLink trLink = QInvTransmissionLink.invTransmissionLink;
		return findAnyMatching(trLink.fromSiteId.eq(siteId).and(trLink.toSiteId.eq(siteId)));
	}

	public PortFlowDirectionDTO checkStrandsStatus(InvTransmissionLinkType linkType, InvNodeInterface invInterface1,
			InvNodeInterface invInterface2,String elementId,String versionId) {
		PortFlowDirectionDTO	portFlowDirectionDTO=new PortFlowDirectionDTO();
		 if(linkType!=null && linkType.isDWDMLink()){
				PortFlowDirection direction1 =	getFreePortDirection(invInterface1, elementId, versionId);
				portFlowDirectionDTO.setDirection1(direction1);
				PortFlowDirection direction2 =getFreePortDirection(invInterface2, elementId, versionId);
				portFlowDirectionDTO.setDirection2(direction2);
				
			}
		 return portFlowDirectionDTO;
	
	}
	public ConfigurationDTO setConfiguration(boolean isProtection1,boolean isProtection2,boolean isXpic, InvNodeInterface interface1,InvNodeInterface interface2,String versionId) {
		
		ConfigurationDTO configurationDTO = new ConfigurationDTO();
		boolean xpic1 = false, xpic2 = false;

		List<InvInterfaceAssociation> interface1Channels = null;
		List<InvInterfaceAssociation> interface2Channels = null;
		List<String> interface1Protections = null;
		List<String> interface2Protections = null;
		
		if (interface1 != null) {
			InvNodeInterface interface1DB = invNodeInterfaceService.loadById(interface1.getId());

			String boardCaption =invBoardService.findByVersionIdAndNodeIdAndNodeIndex(
					versionId, interface1DB.getNodeId(), interface1DB.getNodeIndex());
			if (boardCaption != null) {
				isProtection1 = true;
				configurationDTO.setProtection1(boardCaption);
			}

			interface1Channels = invInterfaceAssociationService
					.findByVersionIdAndNodeIdAndDtype(versionId, interface1DB.getNodeId(),
							"InterfaceChannel");
			if (interface1Channels != null) {
				interface1Protections = new ArrayList<String>();
				for (InvInterfaceAssociation o : interface1Channels) {
					List<String> oList = invInterfaceAssociationService
							.findAssociationInterfaceKey(versionId, interface1DB.getNodeId(),
									o.getMainInterfaceKey(), "InterfaceProtection");

					if (oList != null) {
						interface1Protections.addAll(oList);
					}
					if (invInterfaceAssociationService
							.findAssociationInterfaceKey(versionId, interface1DB.getNodeId(),
									o.getMainInterfaceKey(), "InterfaceXpic")
							.size() > 0) {
						xpic1 = true;
					}
				}
			}

			List<String> oList =invInterfaceAssociationService
					.findAssociationInterfaceKey(versionId, interface1DB.getNodeId(),
							interface1DB.getNodeIndex(), "InterfaceProtection");
			if (oList != null) {
				interface1Protections.addAll(oList);
			}
			if (invInterfaceAssociationService
					.findAssociationInterfaceKey(versionId, interface1DB.getNodeId(),
							interface1DB.getNodeIndex(), "InterfaceXpic")
					.size() > 0) {
				xpic1 = true;
			}
		}

			if (interface2 != null) {
			InvNodeInterface interface2DB =invNodeInterfaceService.loadById(interface2.getId());

			String boardCaption = invBoardService.findByVersionIdAndNodeIdAndNodeIndex(
					versionId, interface2DB.getNodeId(), interface2DB.getNodeIndex());
			if (boardCaption != null) {
				isProtection2 = true;
				configurationDTO.setProtection2(boardCaption);
			}

			interface2Channels = invInterfaceAssociationService
					.findByVersionIdAndNodeIdAndDtype(versionId, interface2DB.getNodeId(),
							"InterfaceChannel");

			if (interface2Channels != null) {
				interface2Protections = new ArrayList<String>();
				for (InvInterfaceAssociation o : interface2Channels) {
					List<String> oList = invInterfaceAssociationService
							.findAssociationInterfaceKey(versionId, interface1.getNodeId(),
									o.getMainInterfaceKey(), "InterfaceProtection");

					if (oList != null) {
						interface2Protections.addAll(oList);
					}

					if (invInterfaceAssociationService
							.findAssociationInterfaceKey(versionId, interface2DB.getNodeId(),
									interface2DB.getNodeIndex(), "InterfaceXpic")
							.size() > 0) {
						xpic2 = true;
					}
				}
			}

			List<String> oList = invInterfaceAssociationService
					.findAssociationInterfaceKey(versionId, interface2DB.getNodeId(),
							interface2DB.getNodeIndex(), "InterfaceProtection");
			if (oList != null) {
				interface2Protections.addAll(oList);
			}
			if (invInterfaceAssociationService
					.findAssociationInterfaceKey(versionId, interface2DB.getNodeId(),
							interface2DB.getNodeIndex(), "InterfaceXpic")
					.size() > 0) {
				xpic2 = true;
			}
		}
		int psSize1 = isProtection1 ? 1 : 0;
		int psSize2 = isProtection2 ? 1 : 0;
		if (interface1Channels == null || interface2Channels == null) {
			configurationDTO.setConfiguration(LinkConfiguration.UNKNOWN.toString());
		} else {
			if (!isXpic) {
				isXpic = xpic1 && xpic2;
			}

			if (interface1Protections != null && interface1Protections.size() > 0) {
				psSize1 = interface1Protections.size();
			}

			if (interface2Protections != null && interface2Protections.size() > 0) {
				psSize2 = interface2Protections.size();
			}

			int size1 = interface1Channels.size();
			int size2 = interface2Channels.size();
			configurationDTO.setConfiguration(LinkConfiguration.getLinkConfigurationValue((size1 < size2 ? size1 : size2) + 1,
					psSize1 < psSize2 ? psSize1 : psSize2, isXpic, false));
		}
		return configurationDTO;
	}
}
