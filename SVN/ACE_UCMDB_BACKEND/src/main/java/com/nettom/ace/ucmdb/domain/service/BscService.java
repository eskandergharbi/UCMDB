package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.HashSet;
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
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FactoryOptions;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.BscType;
import com.nettom.ace.ucmdb.domain.model.network.Msc;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Sgsn;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2GController;
import com.nettom.ace.ucmdb.domain.model.network.threeg.AtmSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.repository.version.BscRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.BscTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class BscService extends NetworkElementService<Bsc, String, BscRepository> {

	@Autowired
    LogicalConnectionParticipantService logicalConnectionParticipantService;
	@Autowired
	private NetStatusService netStatusService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private BscTypeService bscTypeService;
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
	private VersionService versionService;
	@Autowired
    private RanLogicalInterfaceService ranLogicalInterfaceService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private SgsnService sgsnService;
	
	@Autowired
	private OperatorService operatorService;
	
	public Bsc saveBsc(InvBsc invNode, String versionId) throws UcmdbException {
		Bsc bsc = null;
		if (invNode.getId() != null) {
			bsc = loadById(invNode.getId());
			if (bsc == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Bsc"));
			}
		} else {
			bsc = new Bsc(getIdStatic());
			invNode.setId(bsc.getId());
		}

		validateNameAndObjectId(invNode, versionId);

		bsc.setName(invNode.getName());
		bsc.setObjectId(invNode.getObjectId());
		bsc.setVersionId(versionId);
		netStatusService.setStatus(bsc, invNode.getInvNetStatus(), invNode.getProvisionedDate());
		bsc.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		Site site = null;
		if (invNode.getSiteId() != null) {
			try {
				site = siteService.loadById(invNode.getSiteId());
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		if (site != null) {
			BscType aBsctype = bscTypeService.loadById(invNode.getTypeId());

			if (aBsctype == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.nodeType.undefined", "Bsc"));
			BscType existingType = null;
			if (bsc.getType() != null) {
				existingType = bscTypeService.loadById(bsc.getType());
			}
			physicalConfigurationService.removePhysicalConfiguration(invNode, existingType, aBsctype);
			Boolean isTypeChanged = false;
			if(existingType == null || !existingType.getId().equals(aBsctype.getId())) {
				isTypeChanged = true;
			}
			if (!aBsctype.getId().equals(bsc.getType())) {
				bsc.setType(aBsctype.getId());
				
 			}
			bsc.setSite(invNode.getSiteId());

			bsc.setOperator(invNode.getOperatorId());
			bsc.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
			bsc= save(bsc);
			if (isTypeChanged) {
				physicalConfigurationService.useTemplateAndSave(invNode, versionId, aBsctype.getTypeModel(), aBsctype.getDefaultBoardType());
			}
			return bsc;
		}
		
		throw new UcmdbException(UcmdbI18nManager.getTextParam("error.updateSite.checkNotNull"));

	}

	@Transactional
	public void deleteBsc(InvBsc invBsc) throws UcmdbException {
		
		Bsc bsc = null;
		if (invBsc != null)
			bsc = loadById(invBsc.getId());
		if (bsc != null) {
			historyDeletedItemService.considerItem(bsc);
			warehouseHistoryTrackerService.considerItem(bsc);
			decomissionedItemService.considerDeleteNode(invBsc, invBsc.getVersionId());
			Set<String> modifiedNodes = new HashSet<String>();
			deleteRoute(invBsc.getId(), PossibleNodeType.BSC, invBsc.getVersionId());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invBsc, invBsc.getVersionId());
			logicalConnectionService.deleteLogicalConnections(invBsc.getVersionId(), invBsc.getId());
			deleteParentBsc(invBsc,invBsc.getVersionId(),modifiedNodes);
			deleteBscPieces(invBsc,invBsc.getVersionId());
			
			trafficManager.redimensionNodes(modifiedNodes, invBsc.getVersionId());
			trafficManager.deleteTrafficRow(invBsc,invBsc.getVersionId());
			trafficManager.processAfterDimension(invBsc,invBsc.getVersionId());
			circuitService.deleteNodeCircuitForNode(invBsc, invBsc.getVersionId());
			deletePcuCard(invBsc.getId(), invBsc.getVersionId());
			
			ranLogicalInterfaceService.deleteConnectedInterfaces(invBsc.getId(), invBsc.getVersionId(), invBsc.getNodeType());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(invBsc.getId());
			deleteLoopbackInterfacesForNode(invBsc.getId(), invBsc.getVersionId());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(bsc,
					invBsc.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(invBsc.getVersionId(), invBsc.getId());
			deleteById(bsc.getId());
			siteComponentService.saveSiteComponent(bsc,bsc.getVersionId());
		}
		

	}
	private void deleteLoopbackInterfacesForNode(String id_NPT, String versionId) {
		try {
			UcmdbServiceProvider.getInstance().getLogicalInterfaceService().deleteLoopbackInterfacesForNode(id_NPT,
					versionId, PossibleNodeType.BTS);
		} catch (UcmdbException e) {
			getLogger().error("error while deting loopback interface", e);
		}

	}
	private void deletePcuCard(String id, String versionId) {
		// TODO Auto-generated method stub
		
		/*
		 * PcuCard pcu = versionService.getPcuCard(versionId,pcuCardId); if(pcu != null)
		 * { if(pcu.getBsc() != null) { Bsc bsc =
		 * versionService.getBsc(versionId,pcu.getBsc().getID_NPT());
		 * bsc.getPcuCardMap().remove(pcuCardId); } else if (pcu.getMfs() !=null ) { Mfs
		 * mfs = versionService.getMfs(versionId,pcu.getMfs().getID_NPT());
		 * mfs.getPcuCardBeanMap().remove(pcuCardId); }
		 * 
		 * VersionUpdateManager.getInstance().deletePcuCard(versionId, pcu.getID_NPT());
		 * 
		 * getAddPersister().removePcuCard(pcu.getID_NPT());
		 * getDeletePersister().addPcu(pcu); } else throw new
		 * NptException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		 */
		
	}

	private void deleteBscPieces(InvBsc invBsc, String versionId) {
		// TODO Auto-generated method stub
//		for (BscPiece bscPieceBean : bsc.getBscPiecesTreemap().values())
//		{
//			result.addTraffic(trafficManager.deleteRoute(bscPieceBean, bsc.getID_NPT(), versionId));
//			ipAddressingService.deleteIpNode(bsc.getID_NPT(), versionId);
//			VersionUpdateManager.getInstance().removeNode(versionId, bscPieceBean);
//			
//			deleteParentBscForPieceAndTrauBoard(bscPieceBean.getID_NPT(), versionId, versionService);
//			
//			l1list = trafficManager.getL1Link(bscPieceBean.getID_NPT(), versionId, versionService);
//			l1iter = l1list.iterator();
//			while (l1iter.hasNext())
//			{
//				Level1Link l1 = (Level1Link) l1iter.next();
//				if(l1 != null)
//					trafficManager.deleteL1Link(l1, versionId, versionService);
//			}
//			
//			VersionUpdateManager.getInstance().deleteBscPiece(versionId, bscPieceBean.getID_NPT());
//		}
	}

	private void deleteParentBsc(InvBsc invBsc, String versionId, Set<String> modifiedNodes) {
		// TODO Auto-generated method stub
		
	}

	private void deleteRoute(String id, PossibleNodeType bsc, String versionId) {
		// TODO Auto-generated method stub
//		List<Level1Link> l1list = trafficManager.getL1Link(bsc.getID_NPT(), versionId, versionService);
//		while (l1iter.hasNext())
//		{
//			Level1Link l1 = (Level1Link) l1iter.next();
//			if(l1 != null)
//				trafficManager.deleteL1Link(l1, versionId, versionService);
//		}
	}
	
	public void removeSgsnsForBsc(String sgsnId,String versionId){
		List<Bsc> bscs = findAnyMatching(QBsc.bsc.sgsn.eq(sgsnId).and(QBsc.bsc.versionId.eq(versionId)));
		try {
			for(Bsc bsc :bscs) {
				bsc.setSgsn(null);
				save(bsc);
			}
		} catch (Exception e) {
			getLogger().error(e.getMessage());
		}
	}
	
	
	@Transactional
	public void saveDimensioningBsc(InvBsc invNode, String versionId) throws UcmdbException {
		validateInvBsc(invNode); 
		Bsc bsc = null;
		if (invNode.getId() != null) {
			bsc = loadById(invNode.getId());
			if (bsc == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Bsc"));
			}
		} else {
			throw new NoElementFoundException(
				UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Bsc"));
		}

		 bsc.setMaxNbPcuCards(invNode.getMaxNbPcuCards() != null ? invNode.getMaxNbPcuCards().longValue() : null);
		 bsc.setMaxNbBts(invNode.getMaxNbBts() != null ? invNode.getMaxNbBts().longValue() : null);
		 bsc.setMaxNbCells(invNode.getMaxNbCells() != null ? invNode.getMaxNbCells().longValue() : null);
		 bsc.setMaxNbTrxs(invNode.getMaxNbTrxs() != null ? invNode.getMaxNbTrxs().longValue() : null);
		 bsc.setMaxNbErlangs(invNode.getMaxNbErlangs() != null ? invNode.getMaxNbErlangs().floatValue() : null);
		 bsc.setMaxNbLapbd16KpbsChannels(invNode.getMaxNbLapbdChannels() != null ? invNode.getMaxNbLapbdChannels().floatValue() : null);
		 bsc.setMaxNbE1(invNode.getMaxNbE1() != null ? invNode.getMaxNbE1().intValue() : null);
		 bsc.setMaxNbStm(invNode.getMaxNbStm() != null ? invNode.getMaxNbStm().intValue() : null);
		 bsc.setMaxNbEth(invNode.getMaxNbEth() != null ? invNode.getMaxNbEth().intValue() : null);
		 bsc.setMaxNbPsUsersSupp(invNode.getMaxNbPsSubscribers() != null ? invNode.getMaxNbPsSubscribers().intValue() : null);
		 bsc.setMaxNbCsUsersSupp(invNode.getMaxNbcsSubscribers() != null ? invNode.getMaxNbcsSubscribers().intValue() : null);
		 bsc.setMaxThroughput(invNode.getMaxTrPut() != null ? invNode.getMaxTrPut().floatValue() : null);
		 bsc.setMaxUplinkThroughput(invNode.getMaxUpLinkThroughPut() != null ? invNode.getMaxUpLinkThroughPut().floatValue() : null);
		 bsc.setMaxNbAbisPorts(invNode.getMaxNbAbisPorts() != null ? invNode.getMaxNbAbisPorts().intValue() : null);
		 bsc.setMaxNbAterCsPorts(invNode.getMaxNbAterCsPorts() != null ? invNode.getMaxNbAterCsPorts().intValue() : null);
		 bsc.setMaxNbAterPsGbPorts(invNode.getMaxNbAterPsgbPorts() != null ? invNode.getMaxNbAterPsgbPorts().longValue() : null);
 		    
	    save(bsc);
	}
	
	private void validateInvBsc(InvBsc invNode) throws UcmdbException {
	    if (invNode.getMaxNbPcuCards() != null && invNode.getMaxNbPcuCards() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of PCU Cards"));
	    }
	    if (invNode.getMaxNbBts() != null && invNode.getMaxNbBts() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of BTSs"));
	    }
	    if (invNode.getMaxNbCells() != null && invNode.getMaxNbCells() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of Cells"));
	    }
	    if (invNode.getMaxNbTrxs() != null && invNode.getMaxNbTrxs() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of TRXs"));
	    }
	    if (invNode.getMaxNbErlangs() != null && invNode.getMaxNbErlangs() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of Erlangs"));
	    }
	    if (invNode.getMaxNbLapbdChannels() != null && invNode.getMaxNbLapbdChannels() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of LAPD 16 kpbs channels"));
	    }
	    if (invNode.getMaxNbE1() != null && invNode.getMaxNbE1() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of E1 Interfaces"));
	    }
	    if (invNode.getMaxNbStm() != null && invNode.getMaxNbStm() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of STM Interfaces"));
	    }
	    if (invNode.getMaxNbEth() != null && invNode.getMaxNbEth() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of Ethernet Interfaces"));
	    }
	    if (invNode.getMaxNbPsSubscribers() != null && invNode.getMaxNbPsSubscribers() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of PS Users Supported"));
	    }
	    if (invNode.getMaxNbcsSubscribers() != null && invNode.getMaxNbcsSubscribers() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of CS Users Supported"));
	    }
	    if (invNode.getMaxTrPut() != null && invNode.getMaxTrPut() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Downlink Throughput"));
	    }
	    if (invNode.getMaxUpLinkThroughPut() != null && invNode.getMaxUpLinkThroughPut() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Uplink Throughput"));
	    }
	    if (invNode.getMaxNbAbisPorts() != null && invNode.getMaxNbAbisPorts() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of Abis Ports"));
	    }
	    if (invNode.getMaxNbAterCsPorts() != null && invNode.getMaxNbAterCsPorts() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of Ater-CS Ports"));
	    }
	    if (invNode.getMaxNbAterPsgbPorts() != null && invNode.getMaxNbAterPsgbPorts() < 0) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max # of GB Ports"));
	    }
	}
	
	@Transactional
	public void saveNetworkingBsc(InvBsc invNode, String versionId) throws UcmdbException {
	    Bsc bsc = loadById(invNode.getId());
	    if (bsc == null) {
	        throw new NoElementFoundException(
	            UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Bsc"));
	    }

	    if (invNode.getOperatorId() != null) {
	        bsc.setOperator(invNode.getOperatorId());
	    }
	    
	    	Set<String> currentMssMscIds = invNode.getServingMssMsc().stream()
	    	    .map(node -> node.getId())
	    	    .collect(Collectors.toSet());


	    	System.out.println("Current MSS/MSC IDs: " + currentMssMscIds);

	    	manageLogicalConnections(
	    	    invNode,
	    	    versionId,
	    	    currentMssMscIds,
	    	    PossibleNodeType.BSC,
	    	    PossibleNodeType.MSC
	    	);

	    	manageLogicalConnections(
	    	    invNode,
	    	    versionId,
	    	    currentMssMscIds,
	    	    PossibleNodeType.BSC,
	    	    PossibleNodeType.MSS
	    	);
	    
	    Set<String> currentMgwIds = invNode.getServingMgw().stream()
	    	    .map(mgw -> mgw.getId())
	    	    .collect(Collectors.toSet());
	    
	    System.out.println("Current MGW IDs: " + currentMgwIds);
	    

	    manageLogicalConnections(
	        invNode,
	        versionId,
	        currentMgwIds,
	        PossibleNodeType.BSC,
	        PossibleNodeType.MGW
	    );
	    
	    Set<String> currentSgsnIds = invNode.getServingSgsn().stream()
	    	    .map(sgsn -> sgsn.getId())
	    	    .collect(Collectors.toSet());
	    
	    System.out.println("Current Sgsn IDs: " + currentSgsnIds);

	    	    manageLogicalConnections(
	    	        invNode,
	    	        versionId,
	    	        currentSgsnIds,
	    	        PossibleNodeType.BSC,
	    	        PossibleNodeType.SGSN
	    	    );

	    save(bsc);
	}
	
	
	public Bsc createBscFactory(InvBsc invBsc, String versionId, FactoryOptions option) throws UcmdbException {
		Bsc bscBean;
		switch (option)
		{
			case Role2GController:
				bscBean = createBsc(invBsc, versionId, new Role2GController());
				break;
			
			default:
				bscBean = createBsc(invBsc, versionId, new Bsc());
				// TODO add type
				UcmdbServiceProvider.getInstance().getPhysicalConfigurationService().useTemplateAndSave(invBsc,versionId, invBsc.getTypeModel());
				break;
		}
		return bscBean;
	}
	
	private Bsc createBsc(InvBsc invBsc, String versionId, Bsc bsc) throws UcmdbException {
		
		Bsc bscBean; 
		if(bsc instanceof Role2GController)
			bscBean = (Role2GController)bsc;		
		else
			bscBean =  bsc;
		bscBean.setVersionId(versionId);
		UcmdbServiceProvider.getInstance().getVersionService().fillFromMap(bscBean);
		String id = bscBean.getObjectId();
		String name = bscBean.getName();
		
		String siteObjectId = (bscBean.getSite() != null) ? bscBean.getSite() : "";
		String type = (bscBean.getType() != null) ? bscBean.getType() : "";
		String mscname = (bscBean != null) ? bscBean.getName() : "";
		//String sgsnname = (bscBean != null) ? bscBean.getSgsnBean().getName() : "";
		String operator = (bscBean.getOperator() != null) ? bscBean.getOperator().toString() : "";
		
		// VersionService versionService = NepServices.getVersionService();
		Site site = UcmdbServiceProvider.getInstance().getVersionService().getSite(versionId, siteObjectId);
		testBsc(id, name, site, versionId);
		// Bsc bsc = new Bsc();
		/*BscPiece bscpiece = new BscPiece(generateId());
		String idps = generateId();
		String idcs = generateId();
		bsc.setId(generateId());*/
		bsc.setName(name);
		
		bsc.setExternalCode(bsc.getExternalCode() == null ? id : bsc.getExternalCode());
		
		//bscpiece.setName(name);
		
		if(site.getNptView() != null)
		{
			bsc.setSite(site.getNptView().getId());
			bsc.setVersionId(site.getVersionId());
		}
		bsc.setObjectId(id);
		//bscpiece.setObjectId(id);
		BscType aBscTypeBean = null;
		
		try {
			aBscTypeBean = UcmdbServiceProvider.getInstance().getBscTypeService().loadById(id);
		} catch (Exception msg) {
			msg.printStackTrace();
		}
		
		if(aBscTypeBean != null)
		{
			bsc.setType(aBscTypeBean.getId());
		}
		else
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.bscType.undefined.bsc", type, id));
			throw e;
			
		}
		Msc msc = null;
		try {
			 msc = UcmdbServiceProvider.getInstance().getMscService().loadById(id);
		} catch (Exception msg) {
			msg.printStackTrace();
		}
		
		if(msc != null)
		{
			bsc.setMsc(msc.getId());
		}
		Sgsn sgsn = UcmdbServiceProvider.getInstance().getSgsnService().loadById(id);
		if(sgsn != null)
		{
			bsc.setSgsn(sgsn.getId());
		}
		/*Set<BscPiece> pieces = new HashSet<BscPiece>();
		bscpiece.setBsc(bsc);*/
		Operator anOperator = UcmdbServiceProvider.getInstance().getOperatorService().loadById(id);
		//pieces.add(bscpiece);
		//bsc.setPieces(pieces);
		bsc.setOperator(anOperator);
		// BscBean bscBean = new BscBean(versionId, bsc);
		//BscPiece bscPieceBean = bscpiece;
		/*bscPieceBean.setVersionId(versionId);
		bscPieceBean.setSite(site);
		BscPiece pspiece = bscPieceBean.copy();
		BscPiece cspiece = bscPieceBean.copy();*/
		//pspiece.setId(idps);
		String psPieceName = name + " AtermuxPS_1";
		if(psPieceName != null && psPieceName.length() > 100)
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.ps.bsc.piece.name.less.characters"));
			throw e;
			
		}
		String psPieceId = id + " AtermuxPS_1";
		if(psPieceId != null && psPieceId.length() > 100)
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.ps.bsc.piece.id.less.characters"));

			throw e;
			
		}
		/*pspiece.setObjectId(psPieceId);
		pspiece.setName(psPieceName);
		pspiece.setTrafficType(BscTrafficType.AtermuxPS);
		pspiece.setParentTelecomComponent(sgsn);
		cspiece.setId(idcs);*/
		String csPieceName = name + " AtermuxCS_1";
		if(csPieceName != null && csPieceName.length() > 100)
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.cs.bsc.piece.name.less.characters"));
			throw e;
			
		}
		String csPieceId = id + " AtermuxCS_1";
		if(csPieceId != null && csPieceId.length() > 100)
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.cs.bsc.piece.id.less.characters"));
			throw e;
			
		}
		/*cspiece.setObjectId(csPieceId);
		cspiece.setName(csPieceName);
		cspiece.setTrafficType(BscTrafficType.AtermuxCS);
		cspiece.setParentTelecomComponent(msc);*/
		/*bscBean.getBscPiecesTreemap().put(bscPieceBean.getID_NPT(), bscPieceBean);
		bscBean.getPieces().add(pspiece);
		bscBean.getPieces().add(cspiece);
		VersionUpdateManager.getInstance().addBscPiece(versionId, bscPieceBean);
		bscBean.getBscPiecesTreemap().put(pspiece.getID_NPT(), pspiece);
		VersionUpdateManager.getInstance().addBscPiece(versionId, pspiece);
		bscBean.getBscPiecesTreemap().put(cspiece.getID_NPT(), cspiece);
		VersionUpdateManager.getInstance().addBscPiece(versionId, cspiece);
		bscBean.setSite(site.getId());
		bscBean.setMscBean(msc);
		bscBean.setSgsnBean(sgsn);*/
		bscBean.setType(aBscTypeBean.getId());
		
		bscBean.setSite(site.getNptView().getId());
		bscBean.setType(aBscTypeBean.getId());
		
		//updateLogicalConnections(bscBean.getID_NPT(), PossibleNodeType.BSC, bscBean.getLogicalConnections().values());
		//logicalConnectionService.createLogicalConnections(new HashSet(bscBean.getLogicalConnections().values()), new HashMap<String, LogicalConnection>(), versionId);
		
		
		/*getAddPersister().addBsc(bscBean);
		VersionUpdateManager.getInstance().addNode(versionId, bscBean);
		VersionUpdateManager.getInstance().addNode(versionId, bscPieceBean);
		VersionUpdateManager.getInstance().addNode(versionId, cspiece);
		VersionUpdateManager.getInstance().addNode(versionId, pspiece);
		VersionUpdateManager.getInstance().addBsc(versionId, bscBean);
		VersionUpdateManager.getInstance().addBscPiece(versionId, bscPieceBean);
		*/
		/*bscBean.setOnSiteNumber(site.reserveIndex());
		if (errorBuff != null && errorBuff.length() > 0)
			throw new NptWarning(errorBuff, bscBean);*/
		
		return bscBean;
	}
	
	private void testBsc(String id, String name, Site aSite, String versionId) throws UcmdbException {

		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.bsc.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		boolean bscExist = UcmdbServiceProvider.getInstance().getVersionService().nodeExist(versionId, name, id);
		if(bscExist)
		{
			message += UcmdbI18nManager.getText("exception.bsc.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.BSC);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(UcmdbServiceProvider.getInstance().getVersionService().getSite(versionId,aSite.getID_NPT()) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.BSC);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.bsc.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("exception.bsc.id.less.characters");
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
	
	public Bsc createBsc(String id, String name, String siteObjectId, String type, String mscname, String sgsnname, String operator, String versionId)
	        throws UcmdbException {
		Site site = UcmdbServiceProvider.getInstance().getSiteService()
				.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId)))
				.stream()
				.findFirst()
				.orElse(null);
		
		InvBsc invBsc = new InvBsc();
		invBsc.setName(name);
		invBsc.setExternalCode(id);
		if(site == null)
			site = new Site(0, 0);
		invBsc.setName(name);
		invBsc.setObjectId(id);
		invBsc.setVersionId(versionId);

		if (site.getNptView() != null) {
			invBsc.setSiteId(site.getNptView().getId());
			invBsc.setSiteObjectId(site.getNptView().getObjectId());
			invBsc.setSiteName(site.getNptView().getName());
			invBsc.setVersionId(site.getVersionId());
		}

		
		BscType aBscTypeBean =  bscTypeService.findByName(type);
		
		if(aBscTypeBean != null)
		{
			invBsc.setTypeCategory(aBscTypeBean.getTypeCategory());
			invBsc.setTypeId(aBscTypeBean.getId());			}
		else
		{
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.bscType.undefined.bsc", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			throw e;
			
		}
    	Msc msc =  UcmdbServiceProvider.getInstance().getMscService().findByNameAndVersionId(mscname, versionId);
		if(msc != null)
		{
			invBsc.setMscId(msc.getObjectId());
			invBsc.setMscObjectId(msc.getObjectId());

		}
		Sgsn sgsn = sgsnService.findByNameAndVersionId(versionId, sgsnname);;
		if(sgsn != null)
		{
			invBsc.setSgsnId(sgsn.getObjectId());
			invBsc.setSgsnObjectId(sgsn.getObjectId());
	
		Operator anOperator = operatorService.findByName(operator);
		if(anOperator !=null)
			invBsc.setOperatorId(operator);

	

	
		}

		invBsc.setType(aBscTypeBean);
		return saveBsc(invBsc, versionId);

	}
	

	
}
