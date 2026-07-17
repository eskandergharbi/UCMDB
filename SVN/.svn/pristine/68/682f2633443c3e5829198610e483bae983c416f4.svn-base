package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FactoryOptions;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.network.NetworkElementConnection;
import com.nettom.ace.ucmdb.domain.model.network.QNetworkElementConnection;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2G;
import com.nettom.ace.ucmdb.domain.model.view.network.InvRadioAntenna;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.repository.version.BTSRepository;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementConnectionRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.BtsTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
@Transactional
public class BTSService extends NetworkElementService<Bts, String, BTSRepository> {

	@Autowired
    private NetworkElementConnectionRepository networkElementConnectionRepository;
	@Autowired
	private BscService bscService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private BtsTypeService btsTypeService;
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
	private GsmCellService gsmCellService;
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
    private RanLogicalInterfaceService ranLogicalInterfaceService;
    @Autowired
    private OperatorService operatorService;
    
	@Transactional(readOnly = false)
	public Bts saveBts(InvBts invNode, String versionId) throws UcmdbException {
		Bts bts = null;
		if (invNode.getId() != null) {
			bts = loadById(invNode.getId());
			if (bts == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Bts"));
			}
		} else {
			bts = new Bts(getIdStatic());
			invNode.setId(bts.getId());
		}
		
		validateNameAndObjectId(invNode,versionId);
		
		bts.setName(invNode.getName());
		bts.setObjectId(invNode.getObjectId());
		bts.setVersionId(versionId);
		netStatusService.setStatus(bts, invNode.getInvNetStatus(), invNode.getProvisionedDate());
 		Site site = null;
		if (invNode.getSiteId() != null)
			site = siteService.loadById(invNode.getSiteId());
		if (site != null) {
			BtsType aBtstype = null;
			if (invNode.getTypeId() != null)
				aBtstype = btsTypeService.loadById(invNode.getTypeId());

			if (aBtstype == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.btsType.undefined.bts",
						invNode.getTypeName(), invNode.getObjectId()));
			
			if (invNode.getId() == null && aBtstype.getTypeModel() == null && btsTypeService.getMaxPortTypeNb(aBtstype.getDefaultBoardType()) == 0) {
				UcmdbException e = new UcmdbException(
						UcmdbI18nManager.getTextParam("exception.btsType.ports.null", aBtstype, invNode.getObjectId()));
				e.setCat(Category.UNDEFINED_TYPE);
				throw e;
			}
			
			BtsType existingType = null;
			if (bts.getType() != null) {
				existingType = btsTypeService.loadById(bts.getType());
			}
			Boolean isTypeChanged = false;
			if(existingType == null || !existingType.getId().equals(aBtstype.getId())) {
				isTypeChanged = true;
			}
			 if(invNode.getId()!=null)
			 physicalConfigurationService.removePhysicalConfiguration(invNode, existingType,
			 aBtstype);
			if (!aBtstype.getId().equals(bts.getType())) {
				bts.setType(aBtstype.getId());
				invNode.setTypeModel(aBtstype.getTypeModel());				
 			}
			
			bts.setSite(invNode.getSiteId());
			Bsc bsc = null;
			if (invNode.getParentNodeId() != null) {
				bsc = bscService.loadById(invNode.getParentNodeId());
			}
			if (bts.getBsc() != null) {
				Bsc oldBsc = bscService.loadById(bts.getBsc());
				if (oldBsc != null)
					bts.setOldBsc(oldBsc.getName());
			}
			if(bsc!=null) bts.setBsc(bsc.getId());
 			
			
			Operator op = null;
			if (invNode.getOperatorId() != null) {
				op = operatorService.loadById(invNode.getOperatorId());				
				if (op != null) bts.setOperator(op.getId());
			}
			
			bts= save(bts);
			if (isTypeChanged) {
				physicalConfigurationService.useTemplateAndSave(invNode, versionId, aBtstype.getTypeModel(), aBtstype.getDefaultBoardType());
			}
			
			return bts ;
		}
		
		throw new UcmdbException(UcmdbI18nManager.getTextParam("error.updateSite.checkNotNull"));

	}
	@Transactional
	public void editBts(InvBts editedElement) {
		Bts bts = null;
		if (editedElement.getId() != null) {
			bts = loadById(editedElement.getId());
			if (bts == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Bts"));
			}

			bts.setBsc(editedElement.getBscId());
			bts.setOperator(editedElement.getOperatorId());

		}
	}

	@Transactional(readOnly = true)
	public String findBtsSiteObjectId(String btsId) {
		return getRepository().findBtsSiteObjectId(btsId);
	}

	@Transactional
	public void deleteBts(InvBts invBts) throws UcmdbException {
		Bts bts = null;
		if (invBts != null)
			bts = loadById(invBts.getId());
		if (bts != null) {
			historyDeletedItemService.considerItem(bts);
			warehouseHistoryTrackerService.considerItem(bts);
			decomissionedItemService.considerDeleteNode(invBts, invBts.getVersionId());

			trafficManager.checkDeleteRoute(bts, bts.getVersionId());
			deleteRoute(invBts.getId(), PossibleNodeType.BTS, invBts.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invBts, bts.getVersionId());
			// delete bts cells
			Set<GsmCell> btsCells = null;
			try {
				btsCells = gsmCellService.findByBtsOrNodeB(bts.getID_NPT());
			} catch (Exception e) {
				getLogger().debug("Error GsmCell:",e);
				throw new UcmdbException("Failed to load GsmCells", e);
			}
			for (GsmCell cell : btsCells) {
				if(cell != null) {
					try {
						gsmCellService.delete2GCell(cell.getID_NPT(), bts.getVersionId());
					} catch (Exception e) {
						getLogger().debug("Error for delete GsmCell:",e);
					}
				}
			}
				

			// delete antennas
			List<NetworkElementConnection> elementConnections = networkElementConnectionService.findAnyMatching(
					QNetworkElementConnection.networkElementConnection.sourceElement.eq(bts.getObjectId())
							.and(QNetworkElementConnection.networkElementConnection.versionId.eq(bts.getVersionId()))
							.or(QNetworkElementConnection.networkElementConnection.destinationElement
									.eq(bts.getObjectId())
									.and(QNetworkElementConnection.networkElementConnection.versionId
											.eq(bts.getVersionId()))));

			for (NetworkElementConnection networkElementConnection : elementConnections) {
				networkElementConnectionService.delete(networkElementConnection);

			}

			deleteConnectedInterfaces(invBts, bts.getVersionId());
			deleteLogicalConnections(bts, bts.getVersionId());
			deleteLoopbackInterfacesForNode(bts.getID_NPT(), bts.getVersionId());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(bts,
					bts.getVersionId());
			deleteNetworkElementDumpByNode(bts, bts.getVersionId());
         
			deleteRelatedPointTemplateElements(bts.getID_NPT());
			siteComponentService.saveSiteComponent(bts, bts.getVersionId());
			getRepository().delete(bts);
            getLogger().info("BTS deleted successfully: {}", invBts.getId());
		} else

			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}

	@ToBeImplemented(comment = "RB")
	 private void deleteRoute(String id, PossibleNodeType bts, String versionId) {
		// to be completed

		/**
		 * 
		 * 
		 * 
		 * for (BtsPiece btspiece : bts.getBtsPiecesTreemap().values()) {
		 * result.addTraffic(trafficManager.deleteRoute(btspiece, bts.getID_NPT(),
		 * versionId));
		 * 
		 * // remove from network
		 * VersionUpdateManager.getInstance().removeNode(versionId, btspiece);
		 * 
		 * l1list = trafficManager.getL1Link(btspiece.getID_NPT(), versionId,
		 * versionService); Iterator<Level1Link> l1iter = l1list.iterator(); while
		 * (l1iter.hasNext()) { Level1Link l1 = (Level1Link) l1iter.next(); if(l1 !=
		 * null) trafficManager.deleteL1Link(l1, versionId, versionService); }
		 * VersionUpdateManager.getInstance().deleteBtsPiece(versionId,
		 * btspiece.getID_NPT());
		 * 
		 * } Iterator<Level1Link> l1iter = l1list.iterator(); while (l1iter.hasNext()) {
		 * Level1Link l1 = (Level1Link) l1iter.next(); if(l1 != null)
		 * trafficManager.deleteL1Link(l1, versionId, versionService); }
		 * 
		 * result.addTraffic(trafficManager.redimensionNodes(modifiedNodes, versionId,
		 * result.getTrafficRows(), result.getTrafficRowsToDelete()));
		 * result.addTraffic(trafficManager.deleteTrafficRow(result.getTrafficRowsToDelete(),
		 * versionId)); trafficManager.processAfterDimension(result, versionId);
		 * 
		 */

	}

	private void deleteLogicalConnections(Bts bts, String versionId) throws UcmdbException {
		logicalConnectionService.deleteLogicalConnections(versionId, bts.getId());

	}

	private void deleteLoopbackInterfacesForNode(String id_NPT, String versionId) {
		try {
			UcmdbServiceProvider.getInstance().getLogicalInterfaceService().deleteLoopbackInterfacesForNode(id_NPT,
					versionId, PossibleNodeType.BTS);
		} catch (UcmdbException e) {
			getLogger().error("error while deting loopback interface", e);
		}

	}

	private void deleteRelatedPointTemplateElements(String id_NPT) {
		pointTemplateElementsService.deleteRelatedPointTemplateElements(id_NPT);

	}

	private void deleteNetworkElementDumpByNode(Bts bts, String versionId) {
		try {
			networkElementDumpService.deleteNetworkElementDumpByNode(versionId, bts.getId());
		} catch (UcmdbException e) {
			e.printStackTrace();
		}

	}

	private void deleteConnectedInterfaces(InvBts invBts, String versionId) throws UcmdbException {
		ranLogicalInterfaceService.deleteConnectedInterfaces(invBts.getId(), versionId, invBts.getNodeType());
	}
 
	
	@Transactional
	public void saveDimensioningBts(InvBts invNode, String versionId) throws UcmdbException {
		validateInvNode(invNode);
		Bts bts = null;
		if (invNode.getId() != null) {
			bts = loadById(invNode.getId());
			if (bts == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Bts"));
			}
		} else {
			throw new NoElementFoundException(
					UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Bts"));
		}

	        bts.setMaxNbTrx(invNode.getMaxNbTrx() != null ? invNode.getMaxNbTrx().longValue() : null);
		    bts.setMaxNbcells(invNode.getMaxNbCells() != null ? invNode.getMaxNbCells().longValue() : null);
		    bts.setMaxNbTrx4eachCell(invNode.getMaxNbTrx4eachCell() != null ? invNode.getMaxNbTrx4eachCell().longValue() : null);
		    bts.setMaxNbAssignedPdchDownlink(invNode.getMaxNbAssignedPdchDownlink() != null ? invNode.getMaxNbAssignedPdchDownlink().longValue() : null);
		    bts.setMaxNbAssignedPdch4eachCellDownlink(invNode.getMaxNbAssignedPdch4eachCellDownlink() != null ? invNode.getMaxNbAssignedPdch4eachCellDownlink().longValue() : null);
		    bts.setMaxNbAssignedPdchUplink(invNode.getMaxNbAssignedPdchUplink() != null ? invNode.getMaxNbAssignedPdchUplink().intValue(): null);
		    bts.setMaxNbAssignedPdchPerCellUplink(invNode.getMaxNbAssignedPdchPerCellUplink() != null ? invNode.getMaxNbAssignedPdchPerCellUplink().intValue() : null);
		    bts.setMaxNbErlangs(invNode.getMaxNbErlangs() != null ? invNode.getMaxNbErlangs().floatValue() : null);
		    bts.setMaxNbErlangs4eachCell(invNode.getMaxNbErlangs4eachCell() != null ? invNode.getMaxNbErlangs4eachCell().floatValue() : null);
		    bts.setMaxGprsDLTrput(invNode.getMaxGprsDLTrput() != null ? invNode.getMaxGprsDLTrput().floatValue() : null);
		    bts.setMaxGprsDLTrput4eachCell(invNode.getMaxGprsDLTrput4eachCell() != null ? invNode.getMaxGprsDLTrput4eachCell().floatValue() : null);
		    bts.setMaxULThroughput(invNode.getMaxULThroughput() != null ? invNode.getMaxULThroughput().floatValue() : null);
		    bts.setMaxULThroughput4eachCell(invNode.getMaxULThroughput4eachCell() != null ? invNode.getMaxULThroughput4eachCell().floatValue() : null);
		    bts.setNbPcmChanPerTrx(invNode.getNbPcmChanPerTrx() != null ? invNode.getNbPcmChanPerTrx().intValue() : null);
		    bts.setNbPcmChan4Bts(invNode.getNbPcmChan4Bts() != null ? invNode.getNbPcmChan4Bts().intValue() : null);
		    bts.setMaxNbOutgoingPorts(invNode.getMaxNbOutgoingPorts() != null ? invNode.getMaxNbOutgoingPorts().longValue() : null);
		    bts.setDynamicAbisSupported(invNode.getDynamicAbisSupported() != null ? invNode.getDynamicAbisSupported() : null);
	    save(bts);
	}
	
	private void validateInvNode(InvBts invNode) throws UcmdbException {
		if (invNode.getMaxNbTrx() != null && invNode.getMaxNbTrx() < 0) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of TRXs"));
		}
	    if (invNode.getMaxNbCells() != null && invNode.getMaxNbCells() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of Cells"));
	    }
	    if (invNode.getMaxNbTrx4eachCell() != null && invNode.getMaxNbTrx4eachCell() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of TRXs for each cell"));
	    }
	    if (invNode.getMaxNbAssignedPdchDownlink() != null && invNode.getMaxNbAssignedPdchDownlink() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # Assigned PDCH"));
	    }
	    if (invNode.getMaxNbAssignedPdch4eachCellDownlink() != null && invNode.getMaxNbAssignedPdch4eachCellDownlink() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # assigned PDCH in Downlink"));
	    }
	    if (invNode.getMaxNbAssignedPdchUplink() != null && invNode.getMaxNbAssignedPdchUplink() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # assigned PDCH in Uplink"));
	    }
	    if (invNode.getMaxNbAssignedPdchPerCellUplink() != null && invNode.getMaxNbAssignedPdchPerCellUplink() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # assigned PDCH for each cell in Uplink"));
	    }
	    if (invNode.getMaxNbErlangs() != null && invNode.getMaxNbErlangs() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of Erlangs"));
	    }
	    if (invNode.getMaxNbErlangs4eachCell() != null && invNode.getMaxNbErlangs4eachCell() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of Erlangs for each cell"));
	    }
	    if (invNode.getMaxGprsDLTrput() != null && invNode.getMaxGprsDLTrput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max DL throughput (kbps)"));
	    }
	    if (invNode.getMaxGprsDLTrput4eachCell() != null && invNode.getMaxGprsDLTrput4eachCell() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max DL throughput for each cell (kbps)"));
	    }
	    if (invNode.getMaxULThroughput() != null && invNode.getMaxULThroughput() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max UL throughput (kbps)"));
	    }
	    if (invNode.getMaxULThroughput4eachCell() != null && invNode.getMaxULThroughput4eachCell() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max UL throughput for each cell (kbps)"));
	    }
	    if (invNode.getNbPcmChanPerTrx() != null && invNode.getNbPcmChanPerTrx() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "LAPD bandwidth(Kbps)"));
	    }
	    if (invNode.getNbPcmChan4Bts() != null && invNode.getNbPcmChan4Bts() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "OML bandwidth(Kbps)"));
	    }
	    if (invNode.getMaxNbOutgoingPorts() != null && invNode.getMaxNbOutgoingPorts() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # outgoing ports"));
	    }
	}
	
	
	
	@Transactional
	public void saveNetworkingBts(InvBts invNode, String versionId) throws UcmdbException {
	    Bts bts = null;
	    if (invNode.getId() != null) {
	        bts = loadById(invNode.getId());
	        if (bts == null) {
	            throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Bts"));
	        }
	    } else {
	        throw new NoElementFoundException(
	        		UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Bts"));
	    }
	    
	    if (invNode.getOperatorId() != null) {
	        bts.setOperator(invNode.getOperatorId());
	    }
	    bts.setOldBsc(bts.getBsc());
	    bts.setBsc(invNode.getParentNodeId());

	    List<NetworkElementConnection> currentConnections = networkElementConnectionRepository
	            .findBySourceElementAndVersionId(bts.getId(), versionId);
	    
	    Set<String> currentAntennaIds = invNode.getRadioAntennas().stream()
	        .map(InvRadioAntenna::getId)
	        .collect(Collectors.toSet());

	    for (InvRadioAntenna radioAntenna : invNode.getRadioAntennas()) {
	        boolean exists = currentConnections.stream()
	            .anyMatch(conn -> conn.getDestinationElement().equals(radioAntenna.getId()));

	        if (!exists) {
	            NetworkElementConnection connection = new NetworkElementConnection();
	            connection.setId(getIdStatic());
	            connection.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
	            connection.setSourceElement(bts.getId());
	            connection.setDestinationElement(radioAntenna.getId());
	            connection.setVersionId(versionId); 
	            connection.setSourceType(PossibleNodeType.BTS.toString());
	            connection.setDestinationType(PossibleNodeType.RadioAntenna.toString());

	            saveNetworkElementConnection(connection);
	        }
	    }

	    for (NetworkElementConnection connection : currentConnections) {
	        if (!currentAntennaIds.contains(connection.getDestinationElement())) {
	            if (connection.getSourceElement().equals(bts.getId()) && connection.getVersionId().equals(versionId)) {
	                networkElementConnectionRepository.delete(connection);
	            }
	        }
	    }

	    save(bts);
	}


	@Override
	protected void saveNetworkElementConnection(NetworkElementConnection connection) {
	    networkElementConnectionRepository.save(connection);
	}

	public Bts findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}
	public Role2G createRole2G(InvBts data, String versionId) throws UcmdbException, UcmdbWarning{
		Role2G role2gBean = null;
		try {
			 
			role2gBean = (Role2G) createBtsFactory(data, versionId, FactoryOptions.Role2G);
		} catch (Exception e) {
			getLogger().error(e.getMessage());
		}
		return role2gBean;
		
	}
	private Bts createBtsFactory(InvBts data, String versionId, FactoryOptions option)
			throws UcmdbException, UcmdbWarning {
		Bts btsBean = null;
		switch (option) {
		case Role2G:
			try {
				btsBean = createBts(data, versionId, new Role2G());
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
			break;

		default:
			btsBean = createBts(data, versionId, new Bts());
			break;
		}
		return btsBean;

	}

	private Bts createBts(InvBts data, String versionId, Bts bts) throws UcmdbException, UcmdbWarning {

		Bts btsBean = null;

		if (bts instanceof Role2G)
		{
			 btsBean = (Role2G) bts;
			if(data.getRoleContainer() != null) {
				((Role2G) bts).setRoleContainer(data.getRoleContainer());
			}
		}
		else
			btsBean = bts;

		bts.setVersionId(versionId);
		String errorBuff = versionService.validateAndUpdateStatusInfos(bts, data.getInvNetStatus(),
				data.getInvSubNetStatus(), false);

		String id = data.getObjectId();
		String name = data.getName();
		String siteObjectId = data.getSiteObjectId();
		String type = data.getTypeId() ;
		Site site = siteService.findByObjectIdAndVersionId(siteObjectId, versionId);
      
		validateNameAndObjectId(data, versionId);

		bts.setId(getIdStatic());
		bts.setName(name);
		data.setId(bts.getId());
		if (site.getNptView() != null) {
			bts.setSite(site.getId());
			bts.setVersionId(site.getVersionId());
		}

		bts.setObjectId(id);
		bts.setExternalCode(bts.getExternalCode() == null ? id : bts.getExternalCode());
		BtsType aBtstype = btsTypeService.loadById(type);

		if (aBtstype != null) {
			bts.setType(aBtstype.getId());
		} else {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getTextParam("exception.btsType.undefined.bts", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;

		}

		btsBean.setSite(site.getId());

		if (aBtstype.getTypeModel() == null && btsTypeService.getMaxPortTypeNb(aBtstype.getDefaultBoardType()) == 0) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getTextParam("exception.btsType.ports.null", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
		}
        save(bts);
		return bts;
	}
	
	
	public String getTypeName(Bts bts) {
		BtsType btsType = null;
		if (bts != null) {
			btsType = UcmdbServiceProvider.getInstance().getBtsTypeService()
					.loadById(bts.getType());
		}
		String name = btsType.getName();
		return name;

	}
	public Bts createBts(String id, String name, String siteObjectId, String type, String bscName, int nbpcmalloc,
			String operator, String pstechnology, String versionId) throws UcmdbException {

		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
				.findFirst().orElse(null);
		if (site == null)
			site = new Site(0, 0);

		InvBts invBts = new InvBts();

		invBts.setName(name);
		invBts.setObjectId(id);
		invBts.setVersionId(versionId);

		if (site.getNptView() != null) {
			invBts.setSiteId(site.getNptView().getId());
			invBts.setSiteObjectId(site.getNptView().getObjectId());
			invBts.setSiteName(site.getNptView().getName());
			invBts.setVersionId(site.getVersionId());
		}

		BtsType aBtstype = btsTypeService.findByName(type);

		if (aBtstype != null) {
			invBts.setTypeCategory(aBtstype.getTypeCategory());
			invBts.setTypeId(aBtstype.getId());
		} else {
			UcmdbException e = new UcmdbException(
					I18nManager.getTextParam("exception.btsType.undefined.bts", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;

		}

		Bsc bscmain = bscService.findByNameAndVersionId(bscName, versionId);
		if (bscmain != null) {
			invBts.setBscId(bscmain.getId());
			invBts.setBscObjectId(bscmain.getObjectId());
			invBts.setParentNodeObjectId(bscmain.getObjectId());
		}

		Operator anOper = operatorService.findByName(operator);
		if (anOper != null) {
			invBts.setOperatorId(anOper.getId());
			invBts.setOperator(anOper);
			invBts.setOperatorName(anOper.getName());
		}
		return saveBts(invBts, versionId);

	}
}

