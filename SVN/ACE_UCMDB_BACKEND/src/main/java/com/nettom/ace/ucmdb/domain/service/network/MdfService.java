package com.nettom.ace.ucmdb.domain.service.network;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.manager.ConnectionAndPortsManager;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.MultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.QMdf;
import com.nettom.ace.ucmdb.domain.model.network.ServiceTrail;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.mdf.InvMdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfCabinet;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.repository.network.MdfRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementDumpService;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.ServiceTrailService;
import com.nettom.ace.ucmdb.domain.service.SiteComponentService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.domain.service.catalog.CopperDistributionFrameTypeService;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class MdfService extends NetworkElementService<Mdf, String, MdfRepository> {
	@Autowired
	private SiteComponentService siteComponentService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private MdfCabinetService mdfCabinetService;
	@Autowired
	private MdfMagazineService mdfMagazineService;
	@Autowired
	private NetworkElementDumpService networkElementDumpService;
	@Autowired
	private ConnectionAndPortsManager connectionAndPortsManager;
	@Autowired
	private CopperDistributionFrameTypeService copperDistributionFrameTypeService;
	@Autowired
	private ServiceTrailService serviceTrailService;
	@Autowired
	private SiteService siteService;
	
	@Transactional
	public void removeParentIdByMta(MultiTechnologyAccess mta, String versionId) {
		Collection<Mdf> mdfs = findAnyMatching(QMdf.mdf.parentId.eq(mta.getId()));

		for (Mdf mdf : mdfs) {
			mdf.setParentId(null);
		}
		saveAll(mdfs);

	}
	
	@Transactional
	public Mdf saveMdf(InvCopperDistributionFrame invCopperDistributionFrame, String versionId,boolean csvImport) throws UcmdbException{
		
		Mdf mdfBean = null;
		if (invCopperDistributionFrame.getId() != null) {
			mdfBean = loadById(invCopperDistributionFrame.getId());

			if (mdfBean == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Copper Distribution Frame"));
			}
		} else {
			mdfBean = new Mdf(getIdStatic());
		}
		
		validateNameAndObjectId(invCopperDistributionFrame, versionId);
		mdfBean.setName(invCopperDistributionFrame.getName());
		mdfBean.setObjectId(invCopperDistributionFrame.getObjectId());
		netStatusService.setStatus(mdfBean, invCopperDistributionFrame.getInvNetStatus(),invCopperDistributionFrame.getProvisionedDate());
		mdfBean.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		
		CopperDistributionFrameType copperDistributionFrameType = null;
		if (invCopperDistributionFrame.getTypeId() != null)
			copperDistributionFrameType = copperDistributionFrameTypeService.loadById(invCopperDistributionFrame.getTypeId());
		if (copperDistributionFrameType == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.copperDistributionFrameType.undefined",
					invCopperDistributionFrame.getTypeName()));
		
		if(copperDistributionFrameType != null && mdfBean.getType() != null)
		{
			if(!mdfBean.getType().equals(copperDistributionFrameType.getId()))
			{
				List<ServiceTrail> trails = serviceTrailService.getServiceTrailsByNode(mdfBean.getID_NPT(), versionId);
				Set<String> subscriberIds = serviceTrailService.getSubscriberIdsByServiceTrails( trails,versionId);
				if(subscriberIds != null && subscriberIds.size() > 0)
				{
					throw new UcmdbException(mdfBean.getName() + ": model cannot be changed , it has reserved subscribers");
				}
			}
			
			mdfBean.setType(copperDistributionFrameType.getId());
		}
		
		String currentSiteId = mdfBean.getSite();
		Site currentSite = null;
		if (currentSiteId != null) {
			try {
				currentSite = versionService.getSite(versionId, currentSiteId);
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
		}

		Site newSite = null;
		if (invCopperDistributionFrame.getSiteId() != null) {
			try {
				newSite = siteService.loadById(invCopperDistributionFrame.getSiteId());
			} catch (Exception e) {
				getLogger().error(e.getMessage());
			}
		}
		
		if (newSite == null && invCopperDistributionFrame.getId() != null) {

			newSite = currentSite;
			invCopperDistributionFrame.setSiteId(currentSiteId);
		} else if (newSite == null) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.site.does.not.exist",invCopperDistributionFrame.getSiteId()));
		}
		
		if(invCopperDistributionFrame.getParentType() == null)
			mdfBean.setParentType(null);
		else
			mdfBean.setParentType(invCopperDistributionFrame.getParentType());
		mdfBean.setParentId(invCopperDistributionFrame.getParentNodeId());
		mdfBean.setCode(invCopperDistributionFrame.getCode());
		mdfBean.setCode2(invCopperDistributionFrame.getCode2());
		
		Exchange exchange = null;
		String exchangeCode = null;
		try {
			exchange = invCopperDistributionFrame.getExchange();
			exchangeCode = invCopperDistributionFrame.getExchangeCode();
			
			if (exchange != null &&  exchangeCode != null && !exchangeCode.trim().isEmpty()) {
				Collection<OspConnection> ospConnections = versionService.getOspConnectionByNode1OrNode2(
						mdfBean.getId(),versionId);
				if (ospConnections.size() == 0 || mdfBean.getExchangeCode() == null
						|| mdfBean.getExchangeCode().isEmpty())
					mdfBean.setExchangeCode(invCopperDistributionFrame.getExchangeCode());

			}
		} catch (Exception msg) {
			msg.printStackTrace();
		}
		
		

		siteService.updateSiteBean(mdfBean, currentSite, newSite);
		if(newSite != null)
		{
			mdfBean.setSite(newSite.getId());
			mdfBean.setVersionId(versionId);
			mdfBean.setSite(newSite.getId());
		}
		
		mdfBean.setChangedby(invCopperDistributionFrame.getChangedby());
		mdfBean.setWorkArea(invCopperDistributionFrame.getExchWarea());
		mdfBean.setWork(invCopperDistributionFrame.getWorkDate());
		mdfBean.setWorkBy(invCopperDistributionFrame.getWorkBy());
		mdfBean.setType(invCopperDistributionFrame.getTypeId());
		mdfBean=	save(mdfBean);

		return mdfBean;
	}
	@Transactional
	public void deleteMdf(InvCopperDistributionFrame invCopperDistributionFrame) throws UcmdbException{
		
		Mdf mdf = null;

		if (invCopperDistributionFrame.getId() != null) {
			mdf = loadById(invCopperDistributionFrame.getId());
			if (mdf == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Copper Distribution Frame"));
			}
		}
		
		if (mdf != null) {
			historyDeletedItemService.considerItem(mdf);
			warehouseHistoryTrackerService.considerItem(mdf);
			decomissionedItemService.considerDeleteNode(invCopperDistributionFrame, invCopperDistributionFrame.getVersionId());
			siteComponentService.saveSiteComponent(mdf, mdf.getVersionId());
			List<MdfCabinet> cabinets = mdfCabinetService.findByMdfId(mdf.getId());
			
			for (MdfCabinet cabinet : cabinets)
			{
				List<MdfMagazine> mdfMagazines = mdfMagazineService.findByCabinetId(cabinet.getId());
				for (MdfMagazine magazine : mdfMagazines)
					mdfMagazineService.delete(magazine);
				mdfCabinetService.delete(cabinet);
			}
			versionService.deleteRelatedTrLinkToNodeWithConfiguration(invCopperDistributionFrame, invCopperDistributionFrame.getVersionId());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(mdf,mdf.getVersionId());
			networkElementDumpService.deleteNetworkElementDumpByNode(mdf.getVersionId(),mdf.getId());
			
			List<Mdf> mdfs = UcmdbServiceProvider.getInstance().getMdfService()
					.findAnyMatching(QMdf.mdf.parentId.eq(invCopperDistributionFrame.getId()).and(QMdf.mdf.versionId.eq(invCopperDistributionFrame.getVersionId())));
			for (Mdf o : mdfs) {
				o.setParentId(null);
				o.setParentType(null);
			}
			
			delete(mdf);
			
			connectionAndPortsManager.deleteSubscriberConnectivity(mdf.getId(), mdf.getVersionId());
		}else {
			new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}
	
	private Integer getMaxPortsCount(Mdf mdf) {
		
		// Max ports count should be the minimum between Primary and secondary not the max
		Set<Integer> portsCounts = new HashSet<>();
		
		Collection<MdfCabinet> mdfCabinets = UcmdbServiceProvider.getInstance().getMdfCabinetService().findByMdfId(mdf.getId());
		
		if(mdfCabinets != null)
			for (MdfCabinet mdfCabinet : mdfCabinets)
			{
				Integer portsCount = mdfCabinet.getRowSize() * mdfCabinet.getColumnSize();
				portsCounts.add(portsCount);
			}
		
		if(portsCounts.size() > 0)
			return portsCounts.stream().mapToInt(i -> i).min().orElse(0);
		return 0;
		}
	
	private Integer calculateBswCount(Mdf mdf) {

		int bswCount = 0;
		Collection<MdfCabinet> mdfCabinets = UcmdbServiceProvider.getInstance().getMdfCabinetService()
				.findByMdfId(mdf.getId());

		Collection<MdfPort> mdfPorts = null; 
		Collection<MdfMagazine> mdfMagazines = null;

		if(mdfCabinets != null)
		{
			for (MdfCabinet mdfCabinet : mdfCabinets)
			{
				mdfMagazines = UcmdbServiceProvider.getInstance().getMdfMagazineService().findByCabinetId(mdfCabinet.getId());
				
				if(mdfCabinet != null && mdfMagazines != null)
				{
					for (MdfMagazine mag : mdfMagazines)
					{
						mdfPorts = UcmdbServiceProvider.getInstance().getMdfPortService().findByMagazine(mag.getName());
						if(mag != null && mdfPorts != null)
						{
							for (MdfPort port : mdfPorts)
								if(port != null && port.getBsw() != null && !port.getBsw().trim().isEmpty())
									bswCount++;
						}
					}
				}
			}
		}

		return bswCount;
	}
	public void updateMdfPortCount(Mdf mdf) {
		Collection<MdfCabinet> mdfCabinets = UcmdbServiceProvider.getInstance().getMdfCabinetService().findByMdfId(mdf.getId());
		if (mdf != null && mdfCabinets != null)
			mdf.setMaxPortCount(getMaxPortsCount(mdf));
		
		if (mdf != null && mdfCabinets != null)
			mdf.setBswCount(calculateBswCount(mdf));
			mdf.setBswCount(mdf.getBswCount());
			
		save(mdf);
		
	}

	public Mdf findByObjectId(String mdfId) {
		return getRepository().findByObjectId(mdfId);
	}

	public List<Mdf> getCabinetsByCodes(List<String> exchangeCodes, String versionId) {
		
		
		List<Mdf> list = findAnyMatching(QMdf.mdf.exchangeCode.in(exchangeCodes)
				.and(QMdf.mdf.versionId.eq(versionId)));
		return list.stream().filter(o -> CopperDistributionCategoryType.IDF.equals(
				CopperDistributionCategoryType.fromString(
						copperDistributionFrameTypeService
						.loadById(o.getType()).getTypeCategory())
				)).collect(Collectors.toList());
				
	}

	public Mdf getCabinetByCode(String cabinetCode, String exchangeCode, String versionId) throws UcmdbException {
		
		List<Mdf> list =findAnyMatching(QMdf.mdf.exchangeCode.equalsIgnoreCase(exchangeCode)
				.and(QMdf.mdf.versionId.eq(versionId))
				.and(QMdf.mdf.code.equalsIgnoreCase(cabinetCode))
				); 
		
		if(list != null && !list.isEmpty())
		{
			List<Mdf> cabinets = list.stream().filter(o -> CopperDistributionCategoryType.IDF.equals(
					CopperDistributionCategoryType.fromString(
							copperDistributionFrameTypeService
							.loadById(o.getType()).getTypeCategory())
					)).collect(Collectors.toList());
			if(cabinets.size() == 1)
				return cabinets.get(0);
			if(cabinets.size() > 1)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("error.osp.multiple_cabinet_found", cabinetCode, exchangeCode));
		}
		
		return null;
	}

	public Mdf getDpByCode(String dpCode, String cabinetCode, String exchangeCode, String versionId) throws UcmdbException{
		if(dpCode != null && cabinetCode!= null && exchangeCode != null)
		{
			Mdf cabinet = getCabinetByCode(cabinetCode, exchangeCode, versionId);
			
			List<Mdf> list =findAnyMatching(QMdf.mdf.exchangeCode.equalsIgnoreCase(exchangeCode)
					.and(QMdf.mdf.versionId.eq(versionId))
					.and(QMdf.mdf.code.equalsIgnoreCase(dpCode != null ? dpCode.toLowerCase() : null))
					); 
					
				
			
			if(list != null && !list.isEmpty())
			{
				List<Mdf> dps = list.stream().filter(o -> cabinet.getId().equals(o.getParentId())).filter(o -> CopperDistributionCategoryType.DP.equals(
						
						CopperDistributionCategoryType.fromString(
								copperDistributionFrameTypeService
								.loadById(o.getType()).getTypeCategory())
						)).collect(Collectors.toList());
				if(dps.size() == 1)
					return dps.get(0);
				if(dps.size() > 1)
					throw new UcmdbException(UcmdbI18nManager.getTextParam("error.osp.multiple_dp_found", dpCode, cabinetCode, exchangeCode));
			}
		}
		
		return null;
	}

	public List<Mdf> getMDFHByExchangeCode( String exchangeCode,String versionId) throws Exception {
		try
		{
			
			List<Mdf> mdfs = findAnyMatching(QMdf.mdf.versionId.eq(versionId).and(QMdf.mdf.exchangeCode.eq(exchangeCode)));
			mdfs = mdfs.stream().filter(mdf -> CopperDistributionCategoryType.MDF.equals(
					CopperDistributionCategoryType.fromString(
							copperDistributionFrameTypeService
							.loadById(mdf.getType()).getTypeCategory())
					) && mdf.getName()!=null && mdf.getName().endsWith("_MH") ).collect(Collectors.toList());
			return mdfs;
		}
		catch(Exception e)
		{
			throw e;
		}
	}
public Mdf getMdfByCode(String mdfCodeCode, String exchangeCode, String versionId)  throws UcmdbException{
	List<Mdf> list = findAnyMatching(QMdf.mdf.versionId.eq(versionId).and(QMdf.mdf.exchangeCode.eq(exchangeCode))
			.and(QMdf.mdf.code.eq(mdfCodeCode)));
	if(list != null && !list.isEmpty())
		{
			List<Mdf> mdfs = list.stream().filter(o -> CopperDistributionCategoryType.MDF.equals(CopperDistributionCategoryType.fromString(
					copperDistributionFrameTypeService
					.loadById(o.getType()).getTypeCategory()))).collect(Collectors.toList());
			if(mdfs.size() == 1)
				return mdfs.get(0);
			if(mdfs.size() > 1)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("error.osp.multiple_mdf_found", mdfCodeCode, exchangeCode));
		}
		
		return null;
	}
	public List<String> getCabinetByExchange(String exchangeCode,String versionId) {
		List<String> codes = new ArrayList<>();
		List<Mdf> mdfs = null;
	
			mdfs = findAnyMatching(QMdf.mdf.versionId.eq(versionId).and(QMdf.mdf.exchangeCode.eq(exchangeCode)));
	
		if(mdfs !=null && !mdfs.isEmpty())
		{
			codes = mdfs.stream().filter(mdf -> CopperDistributionCategoryType.IDF
					.equals(
							CopperDistributionCategoryType.fromString(
									copperDistributionFrameTypeService
									.loadById(mdf.getType()).getTypeCategory())
							)
					).map(cabinet -> cabinet.getCode()).collect(Collectors.toList());
		}
		return codes;
	}

		public void autocreateBswByMdfPortId( String portId,String versionId) {
		MdfPort mdfPort = UcmdbServiceProvider.getInstance().getMdfPortService().loadById(portId);
		if(mdfPort != null) {
			Mdf mdf = loadById(mdfPort.getId());
			autoCreateBSW(mdf, mdfPort);
		}
	}
	public void autoCreateBSW(Mdf mdf, MdfPort mdfPort) {
		if(mdfPort != null && mdf != null && CopperDistributionCategoryType.DP.equals(CopperDistributionCategoryType.fromString(copperDistributionFrameTypeService.loadById(mdf.getType()).getTypeCategory())))
		{
			CopperDistributionFrameType mdfType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().loadById(mdf.getType());
			if(mdfType != null)
				if(mdfPort.getBsw() == null || mdfPort.getBsw().isEmpty() || mdfPort.getBswPair() == null || mdfPort.getBswPair().isEmpty())
				{
					if(mdfType.isAutoCreateBsw())
					{
						List<MdfPort> ports = new ArrayList<>();
						
						if(mdfPort.getBsw() == null || mdfPort.getBsw().isEmpty())
							mdfPort.setBsw(mdfPort.getColumnIndex() + "");
						if(mdfPort.getBswPair() == null || mdfPort.getBswPair().isEmpty())
							mdfPort.setBswPair("1");
						ports.add(mdfPort);
						
						UcmdbServiceProvider.getInstance().getMdfPortService().updateMdfMagazinePorts(ports, mdf.getVersionId());
					}
				}
			
		}
		
	}

	public boolean hasNoCabinetsConfigured(String mdfId, String versionId) {
	    Mdf mdf = loadById(mdfId);
	    if (mdf == null) {
	        return true; // ou throw exception selon ton besoin
	    }
	    List<MdfCabinet> cabinets = mdfCabinetService.findByMdfId(mdfId);
	    return cabinets == null || cabinets.isEmpty();
	}
	public List<Mdf> getMdfsByExchangeCode(String newExchangeCode, String versionId) {
		 return findAnyMatching(QMdf.mdf.versionId.eq(versionId).and(QMdf.mdf.exchangeCode.eq(newExchangeCode)));
	}

	public Mdf findByNameOrObjectId(String mdfHId,String versionId) {
		Mdf mdf = findAnyMatching(QMdf.mdf.name.eq(mdfHId)
				.and(QMdf.mdf.versionId.eq(versionId))).stream().findFirst().orElse(null);
		if(mdf!=null) return mdf;
		return findAnyMatching(QMdf.mdf.objectId.eq(mdfHId)
				.and(QMdf.mdf.versionId.eq(versionId))).stream().findFirst().orElse(null);
	}
	
	public Mdf getNewMdf(Exchange newExchange, Mdf oldMdf, String newSiteId, String mdfhCode, String mdfhCode2,String versionId)
			throws UcmdbException{
		Mdf newMdf = getMdfByCode(versionId, newExchange.getCode(), mdfhCode);
		if (newMdf == null) {
			String id = getNewName(mdfhCode, oldMdf.getExchangeCode(), newExchange.getCode()) + "_MH";
			String name = getNewName(mdfhCode, oldMdf.getExchangeCode(), newExchange.getCode()) + "_MH";
			CopperDistributionFrameType defaultMdfType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService()
					.findByName(CopperDistributionFrameTypeService.DEFAULT_MDF_TYPE) ;
			InvCopperDistributionFrame frame = new InvCopperDistributionFrame(id, name, newSiteId, null, null, versionId, defaultMdfType.getId(),
					"cutover", oldMdf.getWorkArea(), oldMdf.getWork(), oldMdf.getWorkBy(), mdfhCode,
					newExchange.getCode(), null, mdfhCode2);
			
			
			newMdf = saveMdf(frame,versionId,false);
			
			copyMdfCabinetAndMagazineCfg(oldMdf.getID_NPT(), Arrays.asList(newMdf), versionId);
		}
		return newMdf;
	}
	public Mdf getNewDP(String versionId, Exchange newExchange, Mdf newCabinet, Mdf oldCabinet, Mdf oldDP)
			throws UcmdbException {
		Mdf newDP =getDpByCode( oldDP.getCode(), newCabinet.getCode(),
				newExchange.getCode(),versionId);
		if (newDP == null) {
			String id = getNewName(oldDP.getObjectId(), oldCabinet.getCode(), newCabinet.getCode());
			id = getNewName(id, oldDP.getExchangeCode(), newExchange.getCode());

			String name = getNewName(oldDP.getObjectId(), oldCabinet.getCode(), newCabinet.getCode());
			name = getNewName(name, oldDP.getExchangeCode(), newExchange.getCode());
			Site site = null;
			if(newExchange != null && newExchange.getSite() != null) {
				site = UcmdbServiceProvider.getInstance().getSiteService().loadById(newExchange.getSite());
			}
			InvCopperDistributionFrame frame = new InvCopperDistributionFrame(id, name, site.getObjectId(), newCabinet.getID_NPT(),
					OspParentType.CABINET, versionId, oldDP.getType(), "cutover", oldDP.getWorkArea(),
					oldDP.getWork(), oldDP.getWorkBy(), oldDP.getCode(), newExchange.getCode(), null, oldDP.getCode2());
			newDP =saveMdf(frame,versionId,false);
			copyMdfCabinetAndMagazineCfg(oldDP.getID_NPT(), Arrays.asList(newDP), versionId);

		}
		return newDP;
	}
	
	@Transactional
	public void copyMdfCabinetAndMagazineCfg(String srcMdfId, List<Mdf> destMdfs, String versionId) throws UcmdbException {
	   
	    System.out.println("[COPY] Début copyMdfCabinetAndMagazineCfg - source MDF ID = " + srcMdfId + ", version = " + versionId +
	                       ", nombre de cibles = " + (destMdfs != null ? destMdfs.size() : 0));

	    if (srcMdfId == null || destMdfs == null || versionId == null) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.error.invalid_parameters"));
	    }

	    Mdf srcMdfBean = versionService.getMdf(versionId, srcMdfId);
	    if (srcMdfBean == null) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.error.mdf_not_found", srcMdfId));
	    }

	    List<MdfCabinet> sourceCabinets = UcmdbServiceProvider.getInstance()
	            .getMdfCabinetService()
	            .findByMdfId(srcMdfBean.getId());

	    if (sourceCabinets == null || sourceCabinets.isEmpty()) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.error.no_cabinets_found", srcMdfBean.getName()));
	    }

	    System.out.println("[COPY] Nombre de cabinets sources à copier = " + sourceCabinets.size());

	    List<String> errors = new ArrayList<>();

	    for (Mdf targetMdf : destMdfs) {
	        System.out.println("[COPY] Traitement cible MDF = " + targetMdf.getName() + " (ID = " + targetMdf.getID_NPT() + ")");

	        try {
	            Mdf existingMdfBean = versionService.getMdf(versionId, targetMdf.getID_NPT());
	            if (existingMdfBean == null) {
	                errors.add(UcmdbI18nManager.getTextParam("ucmdb.general.error.target_mdf_missing", targetMdf.getName()));
	                continue;
	            }

	            for (MdfCabinet srcCab : sourceCabinets) {
	                System.out.println("[COPY] Copie du cabinet source = " + srcCab.getName() + " (ID source = " + srcCab.getId() + ")");

	                MdfCabinet newCab = new MdfCabinet();
	                newCab.setName(srcCab.getName());
	                newCab.setRowSize(srcCab.getRowSize());
	                newCab.setColumnSize(srcCab.getColumnSize());
	                newCab.setRowStartingIndex(srcCab.getRowStartingIndex());
	                newCab.setColumnStartingIndex(srcCab.getColumnStartingIndex());
	                newCab.setNamingRule(srcCab.getNamingRule());
	                newCab.setNamingRulePattern(srcCab.getNamingRulePattern());
	                newCab.setMdfId(existingMdfBean.getId());

	                if (srcCab.getCabinetType() != null && !srcCab.getCabinetType().trim().isEmpty()) {
	                    newCab.setCabinetType(srcCab.getCabinetType());
	                }

	                System.out.println("[COPY] Appel saveMdfCabinetCfg - cabinet name = " + newCab.getName() + ", ID avant = " + 
	                                   (newCab.getId() != null ? newCab.getId() : "NULL"));

	                try {
	                    MdfCabinet savedCabinet = UcmdbServiceProvider.getInstance().getMdfCabinetService().save(newCab);
	                    System.out.println("[COPY] Cabinet copié avec succès - nouveau ID = " + savedCabinet.getId());
	                    //savedCabinet = UcmdbServiceProvider.getInstance().getMdfCabinetService().loadById(savedCabinet.getId());
	                    // Magazines
	                    List<MdfMagazine> srcMagazines = UcmdbServiceProvider.getInstance()
	                            .getMdfMagazineService()
	                            .findByCabinetId(srcCab.getId());

	                    if (srcMagazines != null && !srcMagazines.isEmpty()) {
	                        System.out.println("[COPY] Nombre de magazines à copier = " + srcMagazines.size());
	                        for (MdfMagazine srcMag : srcMagazines) {
	                            try {
	                                InvMdfMagazine invMag = new InvMdfMagazine();
	                                invMag.setName(srcMag.getName());
	                                invMag.setMagazineType(srcMag.getMagazineType());
	                                invMag.setPortType(srcMag.getPortType());
	                                invMag.setStartRowIndex(srcMag.getStartRowIndex());
	                                invMag.setStartColumnIndex(srcMag.getStartColumnIndex());
	                                invMag.setRowSize(srcMag.getRowSize());
	                                invMag.setColumnSize(srcMag.getColumnSize());
	                                invMag.setSubscriber(srcMag.getSubscriber());
	                                invMag.setImpedance(srcMag.getImpedance());
	                                invMag.setNodeId(existingMdfBean.getId());    
	                                invMag.setCabinet(savedCabinet.getId());
	                                System.out.println("[COPY] Sauvegarde magazine = " + srcMag.getName() + 
	                                                   " lié au nouveau cabinet ID = " + savedCabinet.getId());

	                                UcmdbServiceProvider.getInstance().getMdfMagazineService()
	                                    .saveMdfMagazine(invMag);

	                                System.out.println("[COPY] Magazine sauvegardé avec succès");

	                            } catch (Exception magEx) {
	                                String msg = "Échec copie magazine '" + srcMag.getName() + 
	                                             "' depuis cabinet '" + srcCab.getName() + "': " + magEx.getMessage();
	                                errors.add(msg);
	                                magEx.printStackTrace();
	                            }
	                        }
	                    }

	                } catch (Exception cabEx) {
	                    String msg = "Échec copie cabinet '" + srcCab.getName() + 
	                                 "' vers MDF '" + targetMdf.getName() + "': " + cabEx.getMessage();
	                    errors.add(msg);
	                    cabEx.printStackTrace();
	                }
	            }

	        } catch (Exception mdfEx) {
	            String msg = "Erreur globale sur MDF cible '" + targetMdf.getName() + "': " + mdfEx.getMessage();
	            errors.add(msg);
	            mdfEx.printStackTrace();
	        }
	    }

	    if (!errors.isEmpty()) {
	        String allErrors = String.join("\n", errors);
	        System.out.println("[COPY ERROR] Erreurs détectées :\n" + allErrors);
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.error.copy_operation_failed", allErrors));
	    }

	    System.out.println("[COPY] Copie terminée avec succès pour toutes les cibles");
	}
	public void importMdfs(List<Mdf> mdfs, String versionId) throws UcmdbException{
		 sortCopperDistributionFrame(mdfs);
	 UcmdbServiceProvider.getInstance().getImportServiceImpl().importCopperDistributionFrames(mdfs, versionId);
	}
	private void sortCopperDistributionFrame(List<Mdf> mdfs) {
		
		try {
		if(mdfs != null && !mdfs.isEmpty())
		{
			
			mdfs.sort(new Comparator<Mdf>() {

				@Override
				public int compare(Mdf o1, Mdf o2) {
					
					if(o1 == null)
						return 1;
					if(o2 == null)
						return -1;
					
					CopperDistributionFrameType mdfType1 = copperDistributionFrameTypeService.loadById(o1 != null && o1.getType() != null ? o1.getType() : "");
					CopperDistributionFrameType mdfType2 = copperDistributionFrameTypeService.loadById(o2 != null && o2.getType() != null ? o2.getType(): "");
					
					CopperDistributionCategoryType categoryType1 = mdfType1 != null ? CopperDistributionCategoryType.fromString (mdfType1.getTypeCategory()) : null;
					CopperDistributionCategoryType categoryType2 = mdfType2 != null ? CopperDistributionCategoryType.fromString (mdfType2.getTypeCategory()) : null;
					
					
					if(o1.getParentId() == null && o2.getParentId() == null)
						return o1.toString().compareTo(o2.toString());
					else if(o1.getParentId() == null && o2.getParentId() != null)
						return -1;
					else if(o1.getParentId() != null && o2.getParentId() == null)
						return 1;
					
					if(categoryType1 != null && categoryType2 != null)
					{
						if(categoryType1 == categoryType2)
							return o1.toString().compareTo(o2.toString());
						else if(categoryType1 == CopperDistributionCategoryType.MDF)
							return -1;
						else if(categoryType2 == CopperDistributionCategoryType.MDF)
							return 1;
						else if(categoryType1 == CopperDistributionCategoryType.IDF)
							return -1;
						else if(categoryType2 == CopperDistributionCategoryType.IDF)
							return 1;
					}
					
					return o1.toString().compareTo(o2.toString());
				}
			});
		}
		}catch (Exception e) {
			getLogger().error(e.getMessage(),e);
		}
	}
	

public void importMdfPhysicalConfiguration(List<MdfCabinet> mdfCabinets, List<MdfMagazine> mdfMagazines, List<MdfPort> mdfPorts,
		String versionId) throws UcmdbException {
	try{
		if(mdfCabinets != null && !mdfCabinets.isEmpty())
		{
			
				UcmdbServiceProvider.getInstance().getMdfCabinetService().importMdfCabinet(mdfCabinets, versionId);
			
				
				UcmdbServiceProvider.getInstance().getMdfMagazineService().importMdfMagazine(mdfMagazines, versionId);
				
			
				
				UcmdbServiceProvider.getInstance().getMdfPortService().importMdfPort(mdfPorts, versionId);
			
		
	}
	}catch(Exception e)
	{
		getLogger().error("Error Occured while importing MDF Physical Configuration!!", e);
	}
	finally {
		getLogger().info("MDf PhysicalConfiguration Import");
	}
}

public void createDpoint(String objectId, String name, String siteObjectId, String idfCode, OspParentType parentType,
		String type, String code, String exchange, String status, String code2, String userName, String g3eFid,
		String featureType, String sdoY, String sdoX, String featureNbrSize, String governorate, String wilayat,
		String town, String jobState, String versionId) throws UcmdbException {
	CopperDistributionFrameType mdfType = copperDistributionFrameTypeService.findByName(type);
		Mdf cabinet = getCabinetByCode(exchange, idfCode, versionId);
		
		InvCopperDistributionFrame dp = new InvCopperDistributionFrame();
				dp.setObjectId(objectId);
				dp.setName(objectId);
				InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(siteObjectId, versionId);
				dp.setSiteId(site.getId());
				dp.setInvSite(site);
				dp.setSiteObjectId(siteObjectId);
				dp.setParentNodeId( cabinet != null ? cabinet.getID_NPT() : null);
				dp.setParentType(parentType);
				dp.setVersionId(versionId);
				dp.setTypeId(mdfType.getId());
			NetStatus netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
				dp.setInvNetStatus(netStatus);
				dp.setNetStatus(netStatus.getId());
				dp.setNetStatusName(netStatus.getName());
				dp.setInsertBy(userName);
				dp.setCode(code);
				dp.setCode2(code2);
				dp.setExchange(exchange);
				Mdf dp_ = saveMdf(dp, versionId, false);
		
		try {
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
			.saveAdditionalInfo(userName,  dp_.getID_NPT(), ElementType.MDF, g3eFid, featureType, null, sdoY, sdoX, featureNbrSize, governorate, wilayat, town, jobState,versionId);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	
	
}



public void createCabinet(String objectId, String siteId, String featureNbr, String exchange, String cabinetType, String status, String passiveNode, String user,  String g3EFid,
        String featureType, String sdoY, String sdoX, String featureNbrSize, String governorate, String wilayat, String town, String jobState,String versionId) throws UcmdbException {
	
	CopperDistributionFrameType mdfType = null;
	if("Indoor".equalsIgnoreCase(cabinetType))
	{
		mdfType = copperDistributionFrameTypeService.findByName("INTERNAL CABINET");  
		
	}
	else if("Outdoor".equalsIgnoreCase(cabinetType))
	{
		mdfType = copperDistributionFrameTypeService.findByName("EXTERNAL CABINET");  
	}
 
	
	InvCopperDistributionFrame dp = new InvCopperDistributionFrame();
	dp.setInsertBy(user);
	dp.setInsertdate(LocalDateTime.now());
			dp.setObjectId(objectId);
			dp.setName(objectId);
			InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(siteId, versionId);
			dp.setSiteId(site.getId());
			dp.setInvSite(site);
			dp.setSiteObjectId(siteId);
			//dp.setParentNodeId( cabinet != null ? cabinet.getID_NPT() : null);
			//dp.setParentType(parentType);
			dp.setVersionId(versionId);
			dp.setTypeId(mdfType.getId());
		NetStatus netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
			dp.setInvNetStatus(netStatus);
			dp.setNetStatus(netStatus.getId());
			dp.setNetStatusName(netStatus.getName());
			dp.setInsertBy(user);
			dp.setCode(featureNbr); 
			dp.setCode2(passiveNode);
			dp.setExchange(exchange);
			Mdf mdf = saveMdf(dp, versionId, false);
	
	try {
		UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
		.saveAdditionalInfo(user, mdf.getID_NPT(), "IDF", null, ElementType.MDF, g3EFid, featureType, cabinetType,
				sdoY, sdoX, featureNbrSize, governorate, wilayat, town, jobState, null, null,versionId);
		} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

	
}

public void editDP(String objectId, String accessPoint, String type, String g3eFid, String featureType, String glat,
		String glong, String size, String governorate, String wilayat, String town, String jobState, String status,
		String userName, String versionId) throws UcmdbException {
	Mdf existingDp = findByObjectIdAndVersionId(objectId, versionId);
	if(existingDp == null)
		throw new UcmdbException("DP not found");
	
	CopperDistributionFrameType dpType = null;
	CopperDistributionFrameType existingType = existingDp.getType() != null ? copperDistributionFrameTypeService.loadById(existingDp.getType()) : null;
	if(existingType==null || !existingType.getName().equalsIgnoreCase(type))
	{
		dpType = copperDistributionFrameTypeService.findByName(type);
	}
	InvCopperDistributionFrame dp = new InvCopperDistributionFrame();
	dp.setId(existingDp.getId());
	dp.setObjectId(objectId);
	dp.setName(existingDp.getNptName());
	InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().loadById(existingDp.getSite());
	dp.setSiteId(site.getId());
	dp.setInvSite(site);
	dp.setSiteObjectId(site.getObjectId());
	dp.setParentNodeId(existingDp.getParentId());
	dp.setParentType(existingDp.getParentType() != null ? existingDp.getParentType() : null);
	dp.setVersionId(versionId);
	dp.setTypeId(dpType != null ? dpType.getName() : existingType.getId());
NetStatus netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
	dp.setInvNetStatus(netStatus);
	dp.setNetStatus(netStatus.getId());
	dp.setNetStatusName(netStatus.getName());
	dp.setInsertBy(userName);
	dp.setCode(existingDp.getCode()); 
	dp.setCode2(accessPoint);
	dp.setExchange(existingDp.getExchangeCode());
	Mdf mdf = saveMdf(dp, versionId, false);
	
	
	
	try {
		UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().saveAdditionalInfo(userName, 
				existingDp.getID_NPT(), ElementType.MDF, g3eFid, featureType, null, glat, glong, size, governorate, wilayat, town, jobState,versionId);
	
		
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

}


public Mdf createMdf(String id, String name, String siteObjectId, String parentId, OspParentType parentType, String versionId, boolean csvImport, String mdftype, String changedBy,
        String workArea, LocalDateTime work, String workBy, String code, String exchange, NetStatus status, String code2) throws UcmdbException {	

	InvCopperDistributionFrame mdf = new InvCopperDistributionFrame();
	InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(siteObjectId, versionId);
	mdf.setName(name);
	mdf.setObjectId(id);
	mdf.setCode(code);
	mdf.setCode2(code2);
	mdf.setSiteId(site.getId());
	mdf.setInvSite(site);
	mdf.setSiteObjectId(siteObjectId);	
	mdf.setVersionId(site.getVersionId());
	mdf.setParentNodeId(parentId);
	mdf.setParentType(parentType);
	mdf.setTypeId(mdftype);
	mdf.setChangedby(changedBy);
	mdf.setExchWarea(workArea);
	mdf.setWorkDate(work);
	mdf.setWorkBy(workBy);
	mdf.setExchangeCode(exchange);
	mdf.setInvNetStatus(status);
	mdf.setNetStatus(status.getId());
	mdf.setNetStatusName(status.getName());
    return saveMdf(mdf, versionId, false);
}
public void editCabinet(String objectId, String passiveNode, String g3eFid, String cabinetType, String featureType,
		String glat, String glong, String size, String governorate, String wilayat, String town, String jobState,
		String status, String userName, String versionId) throws UcmdbException {

	Mdf existingCabinet = findByObjectIdAndVersionId(objectId, versionId);
	if(existingCabinet == null)
		throw new UcmdbException("Cabinet not found");
	CopperDistributionFrameType dpType = null;
	String type = "Indoor".equalsIgnoreCase(cabinetType) ? "INTERNAL CABINET" : "Outdoor".equalsIgnoreCase(cabinetType) ? "EXTERNAL CABINET" : "";
	
	CopperDistributionFrameType existingType = existingCabinet.getType() != null ? copperDistributionFrameTypeService.loadById(existingCabinet.getType()) : null;
	if(existingType==null || !existingType.getName().equalsIgnoreCase(type))
	{
	
		dpType = copperDistributionFrameTypeService.findByName(type);
	}
	InvCopperDistributionFrame dp = new InvCopperDistributionFrame();
	dp.setId(existingCabinet.getId());
	dp.setObjectId(objectId);
	dp.setName(existingCabinet.getNptName());
	InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().loadById(existingCabinet.getSite());
	dp.setSiteId(site.getId());
	dp.setInvSite(site);
	dp.setSiteObjectId(site.getObjectId());
	dp.setParentNodeId(existingCabinet.getParentId());
	dp.setParentType(existingCabinet.getParentType() != null ? existingCabinet.getParentType() : null);
	dp.setVersionId(versionId);
	dp.setTypeId(dpType != null ? dpType.getName() : existingType.getId());
NetStatus netStatus = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
	dp.setInvNetStatus(netStatus);
	dp.setNetStatus(netStatus.getId());
	dp.setNetStatusName(netStatus.getName());
	dp.setInsertBy(userName);
	dp.setCode(existingCabinet.getCode()); 
	dp.setCode2(passiveNode);
	dp.setExchange(existingCabinet.getExchangeCode());
	Mdf mdf = saveMdf(dp, versionId, false);
	
	
	
	try {
		UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().saveAdditionalInfo(userName, existingCabinet.getID_NPT(), "IDF", null, ElementType.MDF, g3eFid, featureType, cabinetType, glat, glong, size, governorate, wilayat, town, jobState,null,null, versionId);

	
		
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

	
	
	
	

	


}

public void updateBswForMdfPort(String new_Bsw, String new_BswPair, String newDpObjectId , String newDPPair,String versionId) throws UcmdbException {
	 
	Mdf newDp = findByObjectIdAndVersionId(newDpObjectId, versionId);
	MdfPort dpPort = UcmdbServiceProvider.getInstance().getMdfPortService().getMdfPortByKey(newDp.getID_NPT(), newDPPair,versionId);
	
	ElementAdditionalInfo additionalInfo = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getAdditionalInfoByAttributeByElementId(newDp.getID_NPT(), "Dipo_Type", versionId);
	CopperDistributionFrameType dpType =copperDistributionFrameTypeService.loadById(newDp.getType());
	if(new_Bsw != null && new_BswPair != null
	        && ((additionalInfo != null && additionalInfo.getValue() != null && additionalInfo.getValue().equals("PIL")) || (dpType != null && dpType.isAutoCreateBsw())))
	
	{
		dpPort.setBsw(new_Bsw);
		dpPort.setBswPair(new_BswPair);
		UcmdbServiceProvider.getInstance().getMdfPortService().updateMdfMagazinePorts(Arrays.asList(dpPort), versionId);
	}
}

public Mdf editMdf(String id, String[] data, boolean csImport, String versionId, NetStatus netStatus,
		LocalDateTime provisionedDate) throws UcmdbException {
	DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	InvCopperDistributionFrame invCopperDistributionFrame = UcmdbServiceProvider.getInstance()
			.getInvCopperDistributionFrameService().findByVersionIdAndElementId(versionId, id);
	if (invCopperDistributionFrame != null) {
		String name = invCopperDistributionFrame.getName();
		String objectid = invCopperDistributionFrame.getObjectId();

		CopperDistributionFrameType mdfType = null;
		if (data[3] != null && !data[3].isEmpty())
			mdfType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().findByName(data[3]);

		if (data.length > 10 && (data[10] == null || data[10].trim().isEmpty())) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("error.code.mandatory",
					mdfType.getCopperDistributionCategoryType(), name));
		}

		if (data.length > 12 && (data[12] == null || data[12].trim().isEmpty())) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("error.exchange.mandatory",
					mdfType.getCopperDistributionCategoryType(), name));
		}

		if (!csImport) {
			Category cat = null;
			String message = "";
			if (!data[0].equals(objectid))
				if (findByObjectIdAndVersionId(data[0], versionId) != null) {
					message += UcmdbI18nManager.getText("exception.id.already.exist");
					cat = Category.DATA_ALREADY_EXIST;
				}
			if (!data[1].equals(name))
				if (findByNameAndVersionId(data[1], versionId) != null) {
					message += UcmdbI18nManager.getText("exception.name.already.exist");
					cat = Category.DATA_ALREADY_EXIST;
				}
			if (message.length() > 0) {
				UcmdbException e = new UcmdbException(message);
				e.setCat(cat);
				throw e;

			}

		}
		if (data[1] != null && data[1].length() > 100) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.mdf.name.less.characters"));
			e.setCat(Category.LESS_CHARACTTERS);
			throw e;

		}
		if (data[0] != null && data[0].length() > 100) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.mdf.id.less.characters"));
			e.setCat(Category.LESS_CHARACTTERS);
			throw e;

		}
		invCopperDistributionFrame.setType(mdfType);
		invCopperDistributionFrame.setName(data[1]);
		invCopperDistributionFrame.setObjectId(data[0]);
		invCopperDistributionFrame.setInvNetStatus(netStatus);
		invCopperDistributionFrame.setProvisionedDate(provisionedDate);
		invCopperDistributionFrame.setSiteId(data[2]);

		if (data.length > 8) {
			if (data[8] != null && data[8].equals(invCopperDistributionFrame.getId())) {
				UcmdbException e = new UcmdbException("Invalid Parent.");
				e.setCat(Category.MISSING_DATA);
				throw e;
			}
			invCopperDistributionFrame.setParentNodeId(data[8]);
		}

		if (data.length > 9) {
			if (data[9] == null)
				invCopperDistributionFrame.setParentType(null);
			else
				invCopperDistributionFrame.setParentType(OspParentType.valueOfString(data[9]));
		}

		invCopperDistributionFrame.setCode(data[10]);
		invCopperDistributionFrame.setCode2(data[11]);

		invCopperDistributionFrame.setChangedby(data[4]);
		invCopperDistributionFrame.setExchWarea(data[5]);
		invCopperDistributionFrame.setWorkDate(data[6] != null ? LocalDateTime.parse(data[6], fmt) : null);

		invCopperDistributionFrame.setWorkBy(data[7]);

		return saveMdf(invCopperDistributionFrame, versionId, false);
	} else {
		UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		e.setCat(Category.MISSING_OBJECT);
		throw e;
	}

}

private List<Mdf> getPossibleCopyTargets(Mdf source) {
	List<Mdf> allInVersion = findAnyMatching(
	        QMdf.mdf.versionId.eq(source.getVersionId())
	    );
    if (allInVersion == null || allInVersion.isEmpty()) {
        return Collections.emptyList();
    }

    List<Mdf> candidates = new ArrayList<>();

    for (Mdf target : allInVersion) {
        if (target.getId().equals(source.getId())) {
            continue;
        }
        if (hasNoCabinetsConfigured(target.getId(), target.getVersionId())) {
            candidates.add(target);
        }
    }
    candidates.sort(Comparator.comparing(
        Mdf::getName,
        String.CASE_INSENSITIVE_ORDER
    ));

    return candidates;
}
}
