package com.nettom.ace.ucmdb.domain.service.network;


import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;
import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;
import com.bilgi.geokit.kernel.feature.geom.GKPoint;
import com.bilgi.geokit.kernel.util.GKDistance;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.MDU;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;
import com.nettom.ace.ucmdb.domain.model.network.MultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.QExchange;
import com.nettom.ace.ucmdb.domain.model.network.QMDU;
import com.nettom.ace.ucmdb.domain.model.network.QMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.QOdf;
import com.nettom.ace.ucmdb.domain.model.network.QOpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvExchange;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvExchange;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.repository.network.ExchangeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ExchangeService extends UcmdbGenericEntityService<Exchange, String, ExchangeRepository> {

	public Exchange saveExchange(InvExchange invExchange, String versionId) throws UcmdbException {
		
		if(invExchange == null || versionId == null || versionId.trim().isEmpty()) {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.missing.fields"));
			e.setCat(Category.MISSING_DATA);
			throw e;
		};
		
		testExchange(invExchange.getCode(), invExchange.getArea(), invExchange.getInvSite() != null ? invExchange.getInvSite().getId() : "");
	
		Exchange exchange = null; 
			
		if (invExchange.getId() != null) {
			exchange = loadById(invExchange.getId());
			
			if(exchange == null)
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));
				e.setCat(Category.MISSING_OBJECT);
				throw e;
			}
		}
		else {
			exchange = new Exchange();
			exchange.setId(getIdStatic());
		}
		
		Exchange exchangeWithSameCode = findByCodeAndVersionId(invExchange.getCode(), versionId);
		
		if(exchangeWithSameCode != null)
		{
			if (invExchange.getId() == null || !exchangeWithSameCode.getId().equals(invExchange.getId()))
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.exchange.code.already.used",invExchange.getCode()));
				e.setCat(Category.DUPLICATE_EXCHANGE_CODE);
				throw e;
			}
		}
		
		Site site = versionService.getSite(versionId, invExchange.getInvSite().getId());
		if(site == null)
		{
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.site.notexist",invExchange.getInvSite() != null ? invExchange.getInvSite().getName() : ""));
			e.setCat(Category.MISSING_SITE);
			throw e;
		}
		
		if(invExchange.getMotherExc() != null && !invExchange.getMotherExc().isEmpty())
		{
			Exchange mother = findByCodeAndVersionId(invExchange.getMotherExc(), versionId);
			if(mother == null)
			{
				UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.exchange.mother.notFound", invExchange.getMotherExc()));
				e.setCat(Category.MISSING_DATA);
				throw e;
			}
		}
		
		if (invExchange.getNetStatus() != null)
			netStatusService.setStatus(exchange, invExchange.getInvNetStatus(), invExchange.getProvisionedDate()); 
		else
			exchange.setNetStatus(null);
		
		exchange.setName(invExchange.getName());
		exchange.setArea(invExchange.getArea());
		exchange.setCapacity(invExchange.getCapacity());
		exchange.setCode(invExchange.getCode());
		exchange.setExchangeLocation(invExchange.getExchLoc());
		exchange.setType(invExchange.getExchType());
		exchange.setExternalCode(invExchange.getFeatureType());
		exchange.setFeatureType(invExchange.getFeatureType());
		exchange.setG3eFid(invExchange.getG3eFid());
		exchange.setGdis(invExchange.getGdis());
		exchange.setGfname(invExchange.getGfname());		
		exchange.setInstallationDate(invExchange.getInstallationDate());
		exchange.setMotherExchange(invExchange.getMotherExc());
		exchange.setName(invExchange.getName());
		exchange.setNetworkOrder(invExchange.getNet());
		exchange.setNote1(invExchange.getNote());
		exchange.setNote2(invExchange.getNote2());
		exchange.setNote3(invExchange.getNote3());
		exchange.setNote4(invExchange.getNote4());
		exchange.setNote5(invExchange.getNote5());
		exchange.setDivision(invExchange.getDivision());
		exchange.setSingleOrder(invExchange.getSingord());
		
		exchange.setSite(site.getId());
		exchange.setMsan(invExchange.getSlmc());
		
		exchange.setSystem(invExchange.getSystem());
		exchange.setWorkArea(invExchange.getWarea());
		exchange.setVersionId(versionId);
		exchange.setZone(invExchange.getZone());
		exchange.setCompany(invExchange.getCompany());
		exchange.setRegion(invExchange.getExchRegion());
		exchange.setCode2(invExchange.getCode2());
		exchange.setJobState(invExchange.getJobState());
		exchange.setConnectedExchanges(invExchange.getConnectedExchanges());
		
		return save(exchange);
	}
	public void FNExchange(String exchangeCode, String exchangeName,
			String area, String siteObjectId, String region, String status, String g3EFid, String featureType, String jobState,
	        String activeNode,  String userName, String sdoY, String sdoX,String governorate, String wilayat, String town,String versionId) throws UcmdbException {
		try
		{
			Exchange existExchange =findAnyMatching(QExchange.exchange.code.equalsIgnoreCase(exchangeCode).and(QExchange.exchange.versionId.eq(versionId)))
					
				
				.stream().findFirst().orElse(null);
			
			InvExchange exchange = new InvExchange();
			if(existExchange!=null)
				exchange.setId(	existExchange.getId());
			exchange.setCode(exchangeCode);
			exchange.setName(exchangeName);
			exchange.setArea(area);
			InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(siteObjectId, versionId);
			exchange.setInvSite(site);
			exchange.setSiteId(site.getId());
			exchange.setNetStatusName(status);
			NetStatus exchangeStatus = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
			exchange.setInvNetStatus(exchangeStatus);
			exchange.setNetStatus(exchangeStatus.getId());
			
			exchange.setCode2(activeNode);
			exchange.setG3eFid(g3EFid);
			exchange.setFeatureType(featureType != null && featureType.isEmpty() ? null : featureType);
			exchange.setJobState(jobState);
			Exchange exchangeSaved = saveExchange(exchange, versionId);
			
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
			.saveAdditionalInfo(userName,exchangeSaved.getId(), ElementType.Exchange, g3EFid, featureType, sdoY, sdoX,governorate, wilayat, town, jobState, versionId);

		
			
		}
		catch(Exception e)
		{
			throw e;
		}
	}
	public void updateExchange(String code, String name, String area, String siteObjectId, String code2,
			String motherExchange, String installationDate, String featureType, String jobState, String region,
			String networkOrder, String singleOrder, String g3efid, String status, String type, String location,
			String note1, String note2, String note3, String note4, String note5, String system, Integer capacity,
			String msan, String division, String workArea, String gfname, String gdis, String zone, String company,
			 String userName,String versionId) throws UcmdbException {
		
		try
		{
			InvExchange existingExchange =UcmdbServiceProvider.getInstance().getInvExchangeService().findByCodeAndVersionId(code, versionId) ;
		
			existingExchange.setName(name);
			existingExchange.setArea(area);
			
			InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(siteObjectId, versionId);
			existingExchange.setInvSite(site);
			existingExchange.setSiteId(site.getId());
			existingExchange.setNetStatusName(status);
			NetStatus exchangeStatus = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
			existingExchange.setInvNetStatus(exchangeStatus);
			existingExchange.setNetStatus(exchangeStatus.getId());
			existingExchange.setCode2(code2);
			existingExchange.setMotherExc(motherExchange);
			existingExchange.setInstallationDate(installationDate != null ? LocalDateTime.parse(installationDate) : null);
			existingExchange.setFeatureType(featureType);
			existingExchange.setJobState(jobState);
			existingExchange.setExchRegion(region);
			existingExchange.setNet(networkOrder);
			existingExchange.setSingord(singleOrder);
			existingExchange.setG3eFid(g3efid);
			existingExchange.setExchType(type);
			existingExchange.setExchLoc(location);
			existingExchange.setNote(note1);
			existingExchange.setNote2(note2);
			existingExchange.setNote3(note3);
			existingExchange.setNote4(note4);
			existingExchange.setNote5(note5);
			existingExchange.setSystem(system);
			existingExchange.setCapacity(capacity);
			existingExchange.setSlmc(msan);
			existingExchange.setDivision(division);
			existingExchange.setWarea(workArea);
			existingExchange.setGfname(gfname);
			existingExchange.setGdis(gdis);
			existingExchange.setZone(zone);
			existingExchange.setCompany(company);

			saveExchange(existingExchange, versionId);
			
		}
		catch(Exception e1)
		{
			throw e1;
		}
		
	}
	public void testExchange(String exchangeCode, String area, String siteId) throws UcmdbException {
		String message = "";
		boolean added = true;

		if(exchangeCode == null  || exchangeCode.isEmpty())
		{
			message += UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Exchange Code")+" ";
			added = false;
		}
		
		if(area == null  || area.isEmpty())
		{
			message +=UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Area")+" ";
			added = false;
		}
		
		if(siteId == null  || siteId.isEmpty())
		{
			message +=UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.mandatory", "Site")+" ";
			added = false;
		}
		
		if(!added)
		{
			throw new UcmdbException(message,NeTypes.EXCHANGE,Category.MANDATORY_FIELD_MISSING);
		}
		
	}
	
	public Exchange findByCodeAndVersionId(String code, String versionId) {
		return getRepository().findByCodeAndVersionId(code, versionId).orElse(null);
	}

	public Exchange findByName(String name) {
		return getRepository().findByName(name).orElse(null);
	}
	
	public Exchange findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}

	public boolean checkExchangeByExchangeCode(String exchangeCode, String versionId) {
		
		return countAnyMatching(QExchange.exchange.code.equalsIgnoreCase(exchangeCode).and(QExchange.exchange.versionId.eq(versionId)))>0;
	}

	public List<Exchange> findByMotherExchangeCode(String motherExchangeCode, String versionId) {
		
		return findAnyMatching(QExchange.exchange.motherExchange.equalsIgnoreCase(motherExchangeCode).and(QExchange.exchange.versionId.eq(versionId)));
	}

	public Exchange findByNameAndVersionId(String name, String versionId) {
		return findAnyMatching(QExchange.exchange.name.equalsIgnoreCase(name).and(QExchange.exchange.versionId.eq(versionId)))
				.stream().findFirst().orElseGet(null)
				;
	}

	public Exchange getExchangeByExchangeCode(String newExchangeCode, String versionId) {
		return findAnyMatching
				(QExchange.exchange.code.equalsIgnoreCase(newExchangeCode)
						.and(QExchange.exchange.versionId.eq(versionId))).stream().findFirst().orElse(null);
				
		
	}
	public void deleteExchange(String exchangeCode, String versionId) throws UcmdbException {
		try
		{
			Exchange exchange = findByCodeAndVersionId(exchangeCode, versionId);
			if(exchange == null)
				throw new UcmdbException("Exchange not found");
			//setUser(null, versionId);
			deleteExchanges(Arrays.asList(exchange.getId()), versionId);
		}
		catch(UcmdbException e1)
		{
		//	log.error(e1.getMessage(), e1);
			throw e1;
		}
		
	}
	
	public void deleteExchanges(List<String> exchangeIds, String versionId) throws UcmdbException {

		for(String id : exchangeIds){

			Exchange exchange =  loadById(id);
			if(exchange != null)
			{
				
				
				if(_hasChildExchanges(exchange,versionId))
					throw  new UcmdbException("Exchange "+exchange.getCode()+" has child exchanges", NeTypes.EXCHANGE, Category.ALREADY_CONNECTED);
				
				if(_hasChildNodes( exchange,versionId))
					throw new UcmdbException("Exchange "+exchange.getCode()+" has child nodes", NeTypes.EXCHANGE, Category.ALREADY_CONNECTED);
				
				//getAddPersister().removeExchange(id);
				//getDeletePersister().addExchange(exchange);
				//VersionUpdateManager.getInstance().removeExchange(versionId, id);
				UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(exchange, versionId);
			}
		}
	}
	
	private boolean _hasChildExchanges(Exchange exchange,String versionId) {
		List<Exchange> childExchanges = findByMotherExchangeCode( exchange.getCode(),versionId);
		return childExchanges != null && !childExchanges.isEmpty();
		
	}
	
	private boolean _hasChildNodes( Exchange exchange,String versionId)  {
		
		List<Mdf> childMdfs = new ArrayList<>();
	//	try {
			childMdfs = UcmdbServiceProvider.getInstance()
					.getMdfService().getMdfsByExchangeCode(versionId, exchange.getCode());
		/*} catch (UcmdbException e) {
			throw new UcmdbException("Could not verify if exchange "+exchange.getCode()+" has child MDFs");
		}*/
		
		List<Odf> childOdfs = new ArrayList<>();
	//	try{
			childOdfs = UcmdbServiceProvider.getInstance()
					.getOdfService().findAnyMatching(QOdf.odf.code.eq(exchange.getCode()).and(QOdf.odf.versionId.eq(versionId)) );
	/*	} catch(UcmdbException e) {
			throw new UcmdbException("Could not verify if exchange "+exchange.getCode()+" has child ODFs");
		}*/
		
		List<MultiTechnologyAccess> childMSANs = new ArrayList<>();
		//try{
			childMSANs = UcmdbServiceProvider.getInstance()
					.getMultiTechnologyAccessService().findAnyMatching(QMultiTechnologyAccess.multiTechnologyAccess.exchangeCode.eq
							(exchange.getCode()).and(QMultiTechnologyAccess.multiTechnologyAccess.versionId.eq(versionId)) );
	/*	} catch(UcmdbException e) {
			throw new UcmdbException("Could not verify if exchange "+exchange.getCode()+" has child MultiTechnologyAccess");
		}*/
		
		List<MDU> childMDUs = new ArrayList<>();
	//	try{
			childMDUs = UcmdbServiceProvider.getInstance()
					.getMduService().findAnyMatching(QMDU.mDU.exchangeCode.eq(exchange.getCode()).and(QMDU.mDU.versionId.eq(versionId)) );
	/*	} catch(UcmdbException e) {
			throw new UcmdbException("Could not verify if exchange "+exchange.getCode()+" has child MDUs");
		}
		*/
		
		List<OpticalSplitter> opticalSplitters = new ArrayList<>();
		
		//try{
		opticalSplitters =  UcmdbServiceProvider.getInstance().getOpticalSplitterService()
				.findAnyMatching(QOpticalSplitter.opticalSplitter.exchangeCode.eq(exchange.getCode()).and(QOpticalSplitter.opticalSplitter.versionId.eq(versionId)) );
		/*} catch(UcmdbException e) {
			throw new UcmdbException("Could not verify if exchange "+exchange.getCode()+" has child OpticalSplitters");
		}*/
		
		return (childMdfs != null && !childMdfs.isEmpty()) || (childOdfs != null && !childOdfs.isEmpty()) || (childMSANs != null && !childMSANs.isEmpty()) || (opticalSplitters != null && !opticalSplitters.isEmpty() || (childMDUs!= null && !childMDUs.isEmpty()));
	}
	@Transactional
	public void createNewExchange(String id, String name, String code, String area, String site, String activeNode,
			String exchange, String installationDate, String featureType, String jobState, String region,
			String networkOrder, String singleOrder, String g3efid, String status, String type, String location,
			String note1, String note2, String note3, String note4, String note5, String system, Integer capacity,
			String msan, String division, String workArea, String gfname, String gdis, String zone, String company,
			String userName, String versionId) throws UcmdbException {
		Exchange newExchange = new Exchange();

		newExchange.setCompany(company);
		newExchange.setZone(zone);
		newExchange.setGdis(gdis);
		newExchange.setGfname(gfname);
		newExchange.setWorkArea(workArea);
		newExchange.setDivision(division);
		newExchange.setMsan(msan);
		newExchange.setCapacity(capacity);
		newExchange.setSystem(system);
		newExchange.setNote1(note1);
		newExchange.setNote2(note2);
		newExchange.setNote3(note3);
		newExchange.setNote4(note4);
		newExchange.setNote5(note5);
		newExchange.setExchangeLocation(location);
		newExchange.setType(type);
		newExchange.setSingleOrder(singleOrder);
		newExchange.setNetworkOrder(networkOrder);		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX");
		OffsetDateTime odt = OffsetDateTime.parse(installationDate, formatter);
		LocalDateTime ldt = odt.toLocalDateTime();
		
		newExchange.setInstallationDate(ldt != null ?ldt: null);
		newExchange.setMotherExchange(exchange);
		newExchange.setId(id);
		newExchange.setName(name);
		newExchange.setCode(code);
		newExchange.setArea(area);
		
		Site newSite = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(site, versionId);
		
		
		if(newSite == null)
		{
			throw new UcmdbException("site not found !");
			
		}
		else {
			newExchange.setSite(newSite.getId());
		}

		newExchange.setRegion(region);
		
		NetStatus exchangeStatus = UcmdbServiceProvider.getInstance().getNetStatusService().findNetStatusByName(status);
		
		List<NepStatusAttribute> attributes = exchangeStatus != null
		        ? new ArrayList<>(UcmdbServiceProvider.getInstance().getNepStatusAttributeService()
		        		.getNepStatusAttributesByElementTypeAndNetStatus(PointElementType.Exchange, exchangeStatus.toString()))
		        : new ArrayList<>();
		if(attributes != null && !attributes.isEmpty()) {
			newExchange.setNetStatus(exchangeStatus.getId());
			
		}
		newExchange.setCode2(activeNode);
		newExchange.setG3eFid(g3efid);
		newExchange.setFeatureType(featureType != null && featureType.isEmpty() ? null : featureType);
		newExchange.setJobState(jobState);
		
		testExchange(newExchange.getCode(), newExchange.getArea(), newExchange.getSite() != null ? newExchange.getSite() : "");
				
				
				Exchange exchangeWithSameCode = getExchangeByExchangeCode( newExchange.getCode(),versionId);
				if(exchangeWithSameCode != null)
				{
					UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.exchange.code.already.used",newExchange.getCode()));
					e.setCat(Category.DUPLICATE_EXCHANGE_CODE);
					throw e;
				}
				
				if(site == null)
				{
					UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.site.notexist",newExchange.getSite() != null ? newExchange.getSite() : ""));
					e.setCat(Category.MISSING_SITE);
					throw e;
				}
				
				if (newExchange.getNetStatus() != null) {
					
					netStatusService.setStatus(newExchange, exchangeStatus, LocalDateTime.now()); 
				}
				else {
					newExchange.setNetStatus(null);
				}
				
	
				newExchange.setId(getIdStatic());
				newExchange.setVersionId(versionId);
				newExchange.setSite(site);
				
				save(newExchange);
				
				if(newExchange.getMotherExchange() != null && !newExchange.getMotherExchange().isEmpty())
				{
					Exchange mother = getExchangeByExchangeCode(newExchange.getMotherExchange(),versionId);
					if(mother == null)
					{
						UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.exception.exchange.mother.notFound", newExchange.getMotherExchange()));
						e.setCat(Category.MISSING_DATA);
						throw e;
					}
				}
				
			
		
		
	


		
	}
	public void editExchange(String exchangeCode, String exchangeName, String area, String siteObjectId, String region, String g3EFid, String featureType, String jobState, String activeNode,
	         String userName, String sdoY, String sdoX,String governorate, String wilayat, String town,String versionId) throws UcmdbException {
		 
		try
		{
			InvExchange existingExchange = UcmdbServiceProvider.getInstance().getInvExchangeService().findAnyMatching(QInvExchange.invExchange.code.equalsIgnoreCase(exchangeCode).and(QInvExchange.invExchange.versionId.eq(versionId)))
					
				
				.stream().findFirst().orElse(null);
			existingExchange.setName(exchangeName);
			existingExchange.setExchRegion(region);
			existingExchange.setArea(area);
			
			existingExchange.setSiteObjectId(siteObjectId);
			existingExchange.setFeatureType(featureType);
			existingExchange.setG3eFid(g3EFid);
			existingExchange.setCode2(activeNode);
			existingExchange.setJobState(jobState);
			existingExchange.setCode(exchangeCode);
			existingExchange.setName(exchangeName);
			existingExchange.setArea(area);
			InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(siteObjectId, versionId);
			existingExchange.setInvSite(site);
			existingExchange.setSiteId(site.getId());
			
			existingExchange.setCode2(activeNode);
			existingExchange.setG3eFid(g3EFid);
			existingExchange.setFeatureType(featureType != null && featureType.isEmpty() ? null : featureType);
			existingExchange.setJobState(jobState);
			Exchange exchangeSaved = saveExchange(existingExchange, versionId);
			
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
			.saveAdditionalInfo(userName,exchangeSaved.getId(), ElementType.Exchange, g3EFid, featureType, sdoY, sdoX,governorate, wilayat, town, jobState, versionId);

			
			
				}
		catch(Exception e1)
		{
			throw e1;
		}
		
	}
	
	public double getDistanceToExc(String exc, String objectId, PossibleNodeType nodeType, String versionId)
			throws UcmdbException {

		InvNetworkElement lastMileNode1 = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.findNodeByVersionIdAndObjectId(versionId, objectId);

		Exchange exchange = getExchangeByExchangeCode(exc,versionId);

		ElementAdditionalInfo gLong = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.getAdditionalInfoByAttributeByElementId(lastMileNode1.getId(), "GLONG", versionId);
		ElementAdditionalInfo gLat = UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
				.getAdditionalInfoByAttributeByElementId(lastMileNode1.getId(), "GLAT", versionId);

		if (gLong != null && gLat != null) {
			Double long2 = null;
			if (gLong.getValue() != null)
				try {
					long2 = Double.valueOf(gLong.getValue().trim());
				} catch (Exception e) {

				}
			Double lat2 = null;
			if (gLat.getValue() != null)
				try {
					lat2 = Double.valueOf(gLat.getValue().trim());

				} catch (Exception e) {

				}

			if (long2 != null && lat2 != null) {
				GKICoordinateSystem coordSys = GKCoordSysWarehouse.getGeographicCoordinateSystem("geo_wgs84");
				Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(exchange.getSite());

				return GKDistance.distance(coordSys, new GKPoint(site.getLongitude(), site.getLongitude()),
						new GKPoint(long2, lat2));
			}
		}

		return 0;

	}

	public boolean isExchangeNearby(Double siteLat, Double siteLong, Double maxDistanceInMeters, String utmZone,
			String systemCoordinates, String versionId) throws UcmdbException {
		validateGeoInput(siteLat, siteLong, maxDistanceInMeters);
		for (Exchange exc : findAnyMatching(QExchange.exchange.versionId.eq(versionId))) {
			try {

				Site site = exc.getSite() == null ? null
						: UcmdbServiceProvider.getInstance().getSiteService().loadById(exc.getSite());
				if (exc.getSite() != null && isNearBy(siteLong, siteLat, site.getLongitude(), site.getLatitude(),
						maxDistanceInMeters, systemCoordinates))
					return true;
			} catch (Exception e) {
				continue;
			}
		}
		return false;
	}
	
	public List<Odf> getNearbyAp(Double longitude, Double lattitude, Double distance, String versionId) throws UcmdbException {
//		Map<String, Double> acceptableSites = new HashMap<>();
//		filterSites(longitude, lattitude, Float.valueOf(distance.toString()), versionId, acceptableSites);
//		OdfRepository odfRepository = NepRegistry.getVersion().getOdfRepository();
//		return acceptableSites.keySet().stream().map(siteId -> odfRepository.findApsBySite(versionId, siteId)).filter(list -> list != null).flatMap(list -> list.stream()).collect(Collectors.toList());
		
		
		
		getLogger().info("Start to get near by AP : lat "+lattitude+" long "+longitude);
		long startTime = System.currentTimeMillis();
		Set<String> attributes = new HashSet<>();
		List<Odf>  result = new ArrayList<>();
		attributes.add("GLONG");
		attributes.add("GLAT");
		Map<String, Map<String, String>> coordinatesMap =UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().getAdditionalInfoAttributesValuesByElementId(attributes, versionId);
		Collection<Odf> aps =  UcmdbServiceProvider.getInstance().getOdfService().getOdfByCategory(versionId, FiberDistributionCategoryType.AP);
		
		for(Odf ap : aps)
		{
			
			String longInfo = coordinatesMap.containsKey("GLONG") && coordinatesMap.get("GLONG").containsKey(ap.getID_NPT()) ?  coordinatesMap.get("GLONG").get(ap.getID_NPT())  : null;
			String latInfo = coordinatesMap.containsKey("GLAT") && coordinatesMap.get("GLAT").containsKey(ap.getID_NPT()) ?  coordinatesMap.get("GLAT").get(ap.getID_NPT()) : null;
			
			if(longInfo != null && latInfo != null)
			{
				Double long2 = null;
				try
				{
					long2 = Double.valueOf(longInfo.trim());
				}
				catch(Exception e)
				{
					
				}
				Double lat2 = null;
				try
				{
					lat2 = Double.valueOf(latInfo.trim());
					
				}
				catch(Exception e)
				{
					
				}
				
				if(long2 != null && lat2 != null)
				{
					if(isNearBy(longitude, lattitude, long2, lat2, distance))
						result.add(ap);
				}
			}
		}
		getLogger().info("Get near by AP : lat "+lattitude+" long "+longitude+" took "+(System.currentTimeMillis()-startTime));
		return result;
	}
	
	private boolean isNearBy(Double long1 , Double lat1, Double long2 , Double lat2, Double distanceLimit) {
		GKICoordinateSystem coordSys = GKCoordSysWarehouse.getGeographicCoordinateSystem("geo_wgs84");

		double distance = GKDistance.distance(coordSys, new GKPoint(long1, lat1), new GKPoint(long2, lat2));
		return distance <= distanceLimit;
	}

	private void validateGeoInput(Double longitude, Double latitude, Double distance) throws UcmdbException {
		if (longitude == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "longitude"));
		if (latitude == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "latitude"));
		if (distance == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "distance"));
	}

	private boolean isNearBy(Double long1, Double lat1, Double long2, Double lat2, Double distanceLimit,
			String utmZone) {
		GKICoordinateSystem coordSys = GKCoordSysWarehouse.getGeographicCoordinateSystem(utmZone);

		double distance = GKDistance.distance(coordSys, new GKPoint(long1, lat1), new GKPoint(long2, lat2));
		return distance <= distanceLimit;
	}

}
