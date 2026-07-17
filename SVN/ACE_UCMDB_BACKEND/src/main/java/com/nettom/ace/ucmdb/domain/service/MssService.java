package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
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
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.MssType;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.Mss;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.domain.repository.version.MssRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.MssTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class MssService extends NetworkElementService<Mss, String, MssRepository> {
	
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private VersionService versionService;
	@Autowired
	private Level1LinkService level1LinkService;
	@Autowired
	private IpAddressingService ipAddressingService;
	@Autowired
	private CircuitService circuitService;
	@Autowired
	private LogicalConnectionService logicalConnectionService;
	@Autowired
	private PointTemplateElementsService pointTemplateElementsService;
	@Autowired
	private LogicalInterfaceService logicalInterfaceService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private MssTypeService mssTypeService;
	@Autowired
	private PhysicalConfigurationService physicalConfigurationService;
	@Autowired
	private SiteService siteService;
	@Autowired
	private TrafficManager trafficManager;
	
	
	@Transactional
	public Mss saveMss(InvMss invMss, String versionId,boolean csImport) throws UcmdbException {

		Mss mssBean = null;
		if (invMss.getId() != null) {
			mssBean = loadById(invMss.getId());
			if (mssBean == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "mss"));
			}
		} else {
			mssBean = new Mss(getIdStatic());
			invMss.setId(mssBean.getId());
		}

		validateNameAndObjectId(invMss, versionId);
		mssBean.setName(invMss.getName());
		mssBean.setObjectId(invMss.getObjectId());
		mssBean.setVersionId(versionId);
		netStatusService.setStatus(mssBean, invMss.getInvNetStatus(), invMss.getProvisionedDate());
		mssBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());

		Site site = null;
		if (invMss.getSiteId() != null) {
			try {
				site = siteService.loadById(invMss.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}
		if (site != null) {
			MssType mssTypeBean = null;
			if (invMss.getTypeId() != null) {
				mssTypeBean = mssTypeService.loadById(invMss.getTypeId());
			}
			if (mssTypeBean == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.mssType.undefined.mss",invMss.getTypeName(), invMss.getObjectId()));

			MssType currentType = null;
			if (mssBean != null && mssBean.getType() != null) {
				currentType = mssTypeService.loadById(mssBean.getType());
			}
			if (invMss.getId() != null) {
				invMss.setVersionId(versionId);
				physicalConfigurationService.removePhysicalConfiguration(invMss, currentType, mssTypeBean);
			}
				
			Boolean isTypeChanged = false;
			if(currentType == null || !currentType.getId().equals(mssTypeBean.getId())) {
				isTypeChanged = true;
			}
			if (!mssTypeBean.getId().equals(mssBean.getType())) {
				mssBean.setType(mssTypeBean.getId());
				
			}
			mssBean= save(mssBean);
			if (!invMss.getName().equals(mssBean.getName())) {
				trafficManager.renameTrafficUnitForNode(mssBean.getID_NPT(), mssBean.getName(),invMss.getName(), versionId, true);
				if (!csImport)
					trafficManager.processAfterDimension(invMss, versionId);
			}
			versionService.validateAndCorrectMssValuesBasedOnCatalog(mssBean);
			
			if (csImport) {
				try {
					logicalInterfaceService.saveOamIp("oamIp", invMss, versionId);// to be complete
				} catch (UcmdbException e) {
					getLogger().error(e.getMessage());
				}
			}
			mssBean.setSite(invMss.getSiteId());
			mssBean.setVersionId(versionId);
			if(csImport) {
				mssBean.setMax2GCells(invMss.getMax2GCells());
				mssBean.setMax2GCells4EachLocArea(invMss.getMax2GCells4EachLocarea());
				mssBean.setMax2GErlangs(invMss.getMax2GErlangs());
				mssBean.setMax2GErlangs4EachLocArea(invMss.getMax2GErlangs4EachLocarea());
				mssBean.setMax2GSubscribers(invMss.getMax2GSubscribers());
				mssBean.setMax2GSubscribers4EachLocArea(invMss.getMax2GSubscribers4EachLocarea());
				mssBean.setMax3GCells(invMss.getMax3GCells());
				mssBean.setMax3GCells4EachLocArea(invMss.getMax3GCells4EachLocarea());
				mssBean.setMax3GErlangs(invMss.getMax3GErlangs());
				mssBean.setMax3GErlangs4EachLocArea(invMss.getMax3GErlangs4EachLocarea());
				mssBean.setMax3GSubscribers(invMss.getMax2GSubscribers());
				mssBean.setMax3GSubscribers4EachLocArea(invMss.getMax3GSubscribers4EachLocarea());
				mssBean.setMaxBcchSdcch(invMss.getMaxBcChSDcCh());
				mssBean.setMaxBcchSdcch4EachLocArea(invMss.getMaxBcChsDcch4EachLocarea());
				mssBean.setMaxTrxs(invMss.getMaxTrxs());
				mssBean.setMaxTrxs4EachLocArea(invMss.getMaxTrxs4EachLocarea());
				mssBean.setMaxBscs(invMss.getMaxBscs());
				mssBean.setMaxE1PerBoard(invMss.getMaxe1PerBoard());
            	
				mssBean.setMaxErlangs(invMss.getMaxerLangs());
				mssBean.setMaxInterfaceCards(invMss.getMaxInterfaceCards());
				mssBean.setMaxLinksInterfaceBoard(invMss.getMaxLinksInterfaceBoard());
				mssBean.setMaxLinksSignalingBoard(invMss.getMaxLinksSignalingBoard());
				mssBean.setMaxPagingCap(invMss.getMaxPagingCap());
            	
				mssBean.setMaxRncs(invMss.getMaxRncs());
				mssBean.setMaxSignalLinksPerBoard(invMss.getMaxSignalLinksPerBoard());
				mssBean.setMaxSignalingCards(invMss.getMaxSignalingCards());
				mssBean.setMaxStmPerBoard(invMss.getMaxsTmperBoard());
				mssBean.setMaxSubscribers(invMss.getMaxSubscribers());
				mssBean.setMssBhca(invMss.getMssBhCa());
			}
			mssBean= save(mssBean);
			if (isTypeChanged) {
				physicalConfigurationService.useTemplateAndSave(invMss, versionId, mssTypeBean.getTypeModel(), mssTypeBean.getDefaultBoardType());
			}	
			return mssBean;
		}

		return null;
	}
	
	@Transactional
	public void deleteMss(InvMss invMss) throws UcmdbException {

		Mss mss = null;
		if (invMss.getId() != null) {
			mss = loadById(invMss.getId());
			if (mss == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "mss"));
			}
		}
		if (mss != null) {

			historyDeletedItemService.considerItem(mss);
			warehouseHistoryTrackerService.considerItem(mss);
			decomissionedItemService.considerDeleteNode(invMss, mss.getVersionId());

			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invMss, invMss.getVersionId());
			versionService.removeNode(mss.getVersionId(), mss);

			List<Level1Link> l1list = level1LinkService.getL1Link(mss.getId(), mss.getVersionId());
			// remove from network
			Iterator<Level1Link> l1iter = l1list.iterator();
			while (l1iter.hasNext()) {
				Level1Link l1 = (Level1Link) l1iter.next();
				if (l1 != null)
					level1LinkService.deleteL1Link(l1, mss.getVersionId());
			}

			ipAddressingService.deleteIpNode(mss.getID_NPT(), mss.getVersionId());
			circuitService.deleteNodeCircuitForNode(mss.getId(), mss.getVersionId(), mss.getNeType());
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invMss, invMss.getVersionId());
			logicalConnectionService.deleteLogicalConnections(mss.getVersionId(), mss.getId());
			pointTemplateElementsService.deleteRelatedPointTemplateElements(mss.getID_NPT());
			logicalInterfaceService.deleteLoopbackInterfacesForNode(mss.getId(), mss.getVersionId(), mss.getNeType());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(mss,mss.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(mss.getVersionId(), mss.getId());

			delete(mss);

			siteComponentService.saveSiteComponent(mss, mss.getVersionId());

		} else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
		
	}
	
	@Transactional
	public void saveDimensioningMss(InvMss invNode, String versionId) throws UcmdbException {
		validateInvNode(invNode);
		Mss mss = null;
		if (invNode.getId() != null) {
			mss = loadById(invNode.getId());
			if (mss == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Mss"));
			}
		} else {
			throw new NoElementFoundException(
					UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Mss"));
		}
		
	    mss.setMaxErlangs(invNode.getMaxerLangs() != null ? invNode.getMaxerLangs().floatValue() : null);
	    mss.setMaxSubscribers(invNode.getMaxSubscribers() != null ? invNode.getMaxSubscribers() : null);
	    mss.setMaxBscs(invNode.getMaxBscs() != null ? invNode.getMaxBscs() : null);
	    mss.setMaxRncs(invNode.getMaxRncs() != null ? invNode.getMaxRncs() : null);
	    mss.setMaxPagingCap(invNode.getMaxPagingCap() != null ? invNode.getMaxPagingCap() : null);
	    mss.setMssBhca(invNode.getMssBhCa() != null ? invNode.getMssBhCa() : null);
	    
	    mss.setMax2GErlangs(invNode.getMax2GErlangs() != null ? invNode.getMax2GErlangs() : null);
	    mss.setMax2GCells(invNode.getMax2GCells() != null ? invNode.getMax2GCells() : null);
	    mss.setMax2GSubscribers(invNode.getMax2GSubscribers() != null ? invNode.getMax2GSubscribers() : null);
	    mss.setMaxBcchSdcch(invNode.getMaxBcChSDcCh() != null ? invNode.getMaxBcChSDcCh() : null);
	    mss.setMaxTrxs(invNode.getMaxTrxs() != null ? invNode.getMaxTrxs() : null);
	    mss.setMax2GErlangs4EachLocArea(invNode.getMax2GErlangs4EachLocarea() != null ? invNode.getMax2GErlangs4EachLocarea().intValue() : null);
	    mss.setMax2GCells4EachLocArea(invNode.getMax2GCells4EachLocarea() != null ? invNode.getMax2GCells4EachLocarea() : null);
	    mss.setMax2GSubscribers4EachLocArea(invNode.getMax2GSubscribers4EachLocarea() != null ? invNode.getMax2GSubscribers4EachLocarea() : null);
	    mss.setMaxBcchSdcch4EachLocArea(invNode.getMaxBcChsDcch4EachLocarea() != null ? invNode.getMaxBcChsDcch4EachLocarea() : null);
	    mss.setMaxTrxs4EachLocArea(invNode.getMaxTrxs4EachLocarea() != null ? invNode.getMaxTrxs4EachLocarea() : null);
	    
	    mss.setMax3GErlangs(invNode.getMax3GErlangs() != null ? invNode.getMax3GErlangs() : null);
	    mss.setMax3GCells(invNode.getMax3GCells() != null ? invNode.getMax3GCells() : null);
	    mss.setMax3GSubscribers(invNode.getMax3GSubscribers() != null ? invNode.getMax3GSubscribers() : null);
	    mss.setMax3GErlangs4EachLocArea(invNode.getMax3GErlangs4EachLocarea() != null ? invNode.getMax3GErlangs4EachLocarea() : null);
	    mss.setMax3GCells4EachLocArea(invNode.getMax3GCells4EachLocarea() != null ? invNode.getMax3GCells4EachLocarea() : null);
	    mss.setMax3GSubscribers4EachLocArea(invNode.getMax3GSubscribers4EachLocarea() != null ? invNode.getMax3GSubscribers4EachLocarea() : null);

		save(mss);
	}
	
	
	@Transactional
	public void saveMiscellaneousMss(InvMss invMss, String versionId) throws UcmdbException {
		validateInvNode(invMss);
		Mss mss = null;
		if (invMss.getId() != null) {
			mss = loadById(invMss.getId());
			if (mss == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Mss"));
			}
		} else {
			throw new NoElementFoundException(
					UcmdbI18nManager.getTextParam("exception.node.id.not.found", "Mss"));
		}
		
	    
	    mss.setMax3GErlangs(invMss.getMax3GErlangs() != null ? invMss.getMax3GErlangs() : null);
	    mss.setSoftwareVersion(invMss.getSoftwareVersion());
	    mss.setMssRange(invMss.getMssRange() != null ? invMss.getMssRange() : null);
		
	    mss.setCountryCode(invMss.getCountryCode() != null ? invMss.getCountryCode() : null);
	    mss.setNetworkCode(invMss.getNetworkCode() != null ? invMss.getNetworkCode() : null);
	    mss.setIPrefix(invMss.getiPrefix() != null ? invMss.getiPrefix() : null);
	    mss.setNPrefix(invMss.getnPrefix() != null ? invMss.getnPrefix() : null);
	    mss.setSubscribers(invMss.getSubscribers() != null ? invMss.getSubscribers() : null);
		
		save(mss);
	}
	private void validateInvNode(InvMss invMss) throws UcmdbException {
	    if (invMss.getMaxerLangs() != null && invMss.getMaxerLangs() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of Erlangs"));
	    }
	    if (invMss.getMaxSubscribers() != null && invMss.getMaxSubscribers() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of Subscribers"));
	    }
	    if (invMss.getMaxBscs() != null && invMss.getMaxBscs() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of BSCs"));
	    }
	    if (invMss.getMaxRncs() != null && invMss.getMaxRncs() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of RNCs"));
	    }
	    if (invMss.getMaxPagingCap() != null && invMss.getMaxPagingCap() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Paging Capacity"));
	    }
	    if (invMss.getMssBhCa() != null && invMss.getMssBhCa() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "MSS BHCA"));
	    }
	    if (invMss.getMax2GErlangs() != null && invMss.getMax2GErlangs() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 2G Erlangs"));
	    }
	    if (invMss.getMax2GCells() != null && invMss.getMax2GCells() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 2G Cells"));
	    }
	    if (invMss.getMax2GSubscribers() != null && invMss.getMax2GSubscribers() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 2G Cs Subscribers"));
	    }
	    if (invMss.getMaxBcChSDcCh() != null && invMss.getMaxBcChSDcCh() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of BCCH/SDCCH"));
	    }
	    if (invMss.getMaxTrxs() != null && invMss.getMaxTrxs() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of TRXs"));
	    }
	    if (invMss.getMax2GErlangs4EachLocarea() != null && invMss.getMax2GErlangs4EachLocarea() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 2G Erlangs for Each Location Area"));
	    }
	    if (invMss.getMax2GCells4EachLocarea() != null && invMss.getMax2GCells4EachLocarea() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 2G Cells for Each Location Area"));
	    }
	    if (invMss.getMax2GSubscribers4EachLocarea() != null && invMss.getMax2GSubscribers4EachLocarea() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 2G Subscribers for Each Location Area"));
	    }
	    if (invMss.getMaxBcChsDcch4EachLocarea() != null && invMss.getMaxBcChsDcch4EachLocarea() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of BCCH/SDCCH for Each Location Area"));
	    }
	    if (invMss.getMaxTrxs4EachLocarea() != null && invMss.getMaxTrxs4EachLocarea() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of TRXs for Each Location Area"));
	    }
	    if (invMss.getMax3GErlangs() != null && invMss.getMax3GErlangs() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 3G Erlangs"));
	    }
	    if (invMss.getMax3GCells() != null && invMss.getMax3GCells() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 3G Cells"));
	    }
	    if (invMss.getMax3GSubscribers() != null && invMss.getMax3GSubscribers() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 3G Cs Subscribers"));
	    }
	    if (invMss.getMax3GErlangs4EachLocarea() != null && invMss.getMax3GErlangs4EachLocarea() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 3G Erlangs for Each Location Area"));
	    }
	    if (invMss.getMax3GCells4EachLocarea() != null && invMss.getMax3GCells4EachLocarea() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 3G Cells for Each Location Area"));
	    }
	    if (invMss.getMax3GSubscribers4EachLocarea() != null && invMss.getMax3GSubscribers4EachLocarea() < 0) {
	        throw new UcmdbException(
	            UcmdbI18nManager.getTextParam("ucmdb.validation.dimensioning.higher_or_equal_zero", "Max Number of 3G Cs Subscribers for Each Location Area"));
	    }
	}
	
	@Transactional
	public void saveNetworkingMss(InvMss invNode, String versionId) throws UcmdbException {
	    Mss mss = loadById(invNode.getId());
	    if (mss == null) {
	        throw new NoElementFoundException(
	            UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Mss"));
	    }
	    
	    Set<String> current2GLacIds = invNode.getServing2GLac().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,current2GLacIds,PossibleNodeType.MSS,PossibleNodeType.GSM_LAC);
    	
	    Set<String> current3GLacIds = invNode.getServing3GLac().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,current3GLacIds,PossibleNodeType.MSS,PossibleNodeType.UMTS_LAC);
	    
    	Set<String> currentMscMssIds = invNode.getConnectedMscMss().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentMscMssIds,PossibleNodeType.MSS, PossibleNodeType.MSC);
	    manageLogicalConnections(invNode,versionId,currentMscMssIds,PossibleNodeType.MSS,PossibleNodeType.MSS);

	    Set<String> currentMgwIds = invNode.getServingMgw().stream().map(mgw -> mgw.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentMgwIds,PossibleNodeType.MSS,PossibleNodeType.MGW);
	    
	    Set<String> currentHlrHssIds = invNode.getServingHlrHss().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentHlrHssIds,PossibleNodeType.MSS, PossibleNodeType.HLR);
	    manageLogicalConnections(invNode,versionId,currentHlrHssIds,PossibleNodeType.MSS,PossibleNodeType.HSS);

	    Set<String> currentSgsnIds = invNode.getConnectedSgsn().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentSgsnIds,PossibleNodeType.MSS,PossibleNodeType.SGSN);

    	Set<String> currentMmeIds = invNode.getConnectedMme().stream().map(node -> node.getId()).collect(Collectors.toSet());
       	manageLogicalConnections(invNode,versionId,currentMmeIds,PossibleNodeType.MSS,PossibleNodeType.MME);

    	Set<String> currentBscIds = invNode.getServedBsc().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentBscIds,PossibleNodeType.MSS, PossibleNodeType.BSC);

    	Set<String> currentRncIds = invNode.getServedRnc().stream().map(node -> node.getId()).collect(Collectors.toSet());
	    manageLogicalConnections(invNode,versionId,currentRncIds,PossibleNodeType.MSS, PossibleNodeType.RNC);
	    
	    save(mss);
	}

	public void testMss(String objectId, String name, Site aSite, String versionId) throws UcmdbException{
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.mss.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		Mss existeMss = null;
		Site existeSite = UcmdbServiceProvider.getInstance().getSiteService().loadById(aSite.getID_NPT());
		existeMss = null;
		try {
			existeMss = findByObjectIdAndVersionId(objectId, versionId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		if(existeMss != null)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.mss.same.nameOrId");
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
			message = UcmdbI18nManager.getText("ucmdb.exception.mss.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(objectId != null && objectId.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.mss.id.less.characters");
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
	
	public Mss createMss(String id, String name, String siteObjectId, String type, String versionId)throws UcmdbException{
		try {
			Site site = UcmdbServiceProvider.getInstance().getSiteService()
					.findAnyMatching(QSite.site.objectId.eq(siteObjectId).and(QSite.site.versionId.eq(versionId))).stream()
					.findFirst().orElse(null);
			if (site == null)
				site = new Site(0, 0);

			InvMss invNode = new InvMss();

			invNode.setName(name);
			invNode.setObjectId(id);
			invNode.setVersionId(versionId);

			if (site.getNptView() != null) {
				invNode.setSiteId(site.getNptView().getId());
				invNode.setSiteObjectId(site.getNptView().getObjectId());
				invNode.setSiteName(site.getNptView().getName());
				invNode.setVersionId(site.getVersionId());
			}

			MssType nodeType = mssTypeService.findMssTypeByName(type);

			if (nodeType != null) {
				invNode.setTypeCategory(nodeType.getTypeCategory());
				invNode.setTypeId(nodeType.getId());
			}else {
				
				UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.mssType.undefined.mss", invNode.getType() !=  null ? invNode.getType().getName() : "", invNode.getObjectId()));
				e.setCat(Category.UNDEFINED_TYPE);
				throw e;
				
			}

			return saveMss(invNode, versionId, false);
		} catch (Exception e) {
			throw new UcmdbException(e.getMessage());
		}
	}

}
