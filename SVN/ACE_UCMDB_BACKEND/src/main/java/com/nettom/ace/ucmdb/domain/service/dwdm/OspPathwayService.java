package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoStrand;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayPoint;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayType;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.repository.dwdm.OspPathwayRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;


@Service
public class OspPathwayService extends UcmdbGenericEntityService<OspPathway, String, OspPathwayRepository> {
	@Autowired
	private FoCableService foCableService;
	@Autowired
	private FoCableToOspPathwayMappingService foCableToOspPathwayMappingService;
	@Autowired
	private CopperCableService copperCableService;
	@Autowired
	private CopperCableToOspPathwayMappingService copperCableToOspPathwayMappingService;
	@Autowired
	private LinePropertiesTemplateElementsService linePropertiesTemplateElementsService;
	
	
	public OspPathway findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId);
	}

	@Transactional
	public void saveOspPathway(InvOspPathway invOspPathway, String versionId,boolean csImport) throws UcmdbException {
	
		OspPathway ospPathway = null;
		Set<OspPathwayPoint> ospPathwayPoints = new HashSet<OspPathwayPoint>();
		if (invOspPathway.getId() != null) {
			ospPathway = loadById(invOspPathway.getId());
			if (ospPathway == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmd.exception.existing.node.not.found", "OspPathway"));
			}
		} else {
			ospPathway = new OspPathway();
			ospPathway.setId(getIdStatic());
			
		}
		ospPathway.setName(invOspPathway.getName());
		ospPathway.setOperator(invOspPathway.getOperatorName());
		ospPathway.setWorkOrder(invOspPathway.getWorkOrder());
		netStatusService.setStatus(ospPathway, invOspPathway.getInvNetStatus(), invOspPathway.getProvisionedDate());
		ospPathway.setInstallDate(invOspPathway.getInstallDate());
		ospPathway.setVersionId(versionId);
		
		
		// Check Sites Changed
		String initialSite1Id = ospPathway.getSite1Id();
		String initialSite2Id = ospPathway.getSite2Id();
		
		String newSite1 = invOspPathway.getSite1Id();
		String newSite2 = invOspPathway.getSite2Id();
		
		if(ospPathway != null)
		{
			if(!csImport)
			{
	
				testOspPathway(ospPathway.getName(), versionId,ospPathway.getId());
				
			}
			
			if(invOspPathway.getName() != null && invOspPathway.getName().length() > 100)
			{
				throw new UcmdbException(UcmdbI18nManager.getText("ucmd.exception.ospPathway.name.less.characters"));
			}

			
			if(invOspPathway.getOperatorName()!= null && invOspPathway.getOperatorName().length() > 100)
			{
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.ospPathway.operator.less.characters"));
			}
			
			if(invOspPathway.getWorkOrder() != null && invOspPathway.getWorkOrder().length() > 100)
			{
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.ospPathway.workOrder.less.characters"));
			}
			
			
			if(newSite1 != null && newSite2 != null && initialSite1Id != null && initialSite2Id != null)
			{
				Site site1 = UcmdbServiceProvider
						.getInstance().getSiteService()
						.findAnyMatching(QSite.site.objectId.eq(newSite1)
						.and(QSite.site.versionId.eq(versionId)))
						.stream().findFirst().orElse(null);
						
			
				Site site2 = UcmdbServiceProvider
						.getInstance().getSiteService()
						.findAnyMatching(QSite.site.objectId.eq(newSite2)
								.and(QSite.site.versionId.eq(versionId)))
								.stream().findFirst().orElse(null);
				
				if(!site1.getID_NPT().equals(initialSite1Id) || !site2.getID_NPT().equals(initialSite2Id))
				{
					// Sites Changed Check If Strands Are Mapped
					
					Collection<FoCable> cables = UcmdbServiceProvider
							.getInstance().getFoCableService().findFoCableByVersionId(versionId);
					Collection<CopperCable> copperCables = UcmdbServiceProvider
							.getInstance().getCopperCableService().findCopperCableByVersionId(versionId);
	
					Collection<CoaxCable> coaxCables = UcmdbServiceProvider
							.getInstance().getCoaxCableService().findCoaxCableByVersionId(versionId);
						
					
					for (FoCable cable : cables)
					{
						Collection<FoStrand> strands = UcmdbServiceProvider
								.getInstance().getFoStrandService().findFoStrandByCableTube(cable.getElementId());
						
						for (FoStrand strand : strands)
						{
							if(strand.getFrontConnection() != null || strand.getBackConnection() != null)
								throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.ospPathway.changeSites.failure"));
						}
					}
					
					for (CopperCable cable : copperCables)
					{
						Collection<CopperPair> pairs = UcmdbServiceProvider
								.getInstance().getCopperPairService().findCopperPairByCableTube(cable.getElementId());
						
						for (CopperPair pair : pairs)
						{
							if(pair.getFrontConnection() != null || pair.getBackConnection() != null)
								throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.ospPathway.changeSites.failure"));
						}
					}
					
					for(CoaxCable cable : coaxCables)
					{
						Collection<CoaxPair>  pairs = UcmdbServiceProvider
								.getInstance().getCoaxPairService().findCoaxPairByCableTubeAndVersionId(cable.getElementId(), versionId);
						
						for(CoaxPair pair : pairs)
						{
							if(pair.getFrontConnection() != null || pair.getBackConnection() != null)
								throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.ospPathway.changeSites.failure"));
						}
					}
				}
				
				ospPathway.setSite1Id(site1.getID_NPT());
				ospPathway.setSite2Id(site2.getID_NPT());
			}else {
				ospPathway.setSite1Id(invOspPathway.getSite1Id());
				ospPathway.setSite2Id(invOspPathway.getSite2Id());
			}

			String type = invOspPathway.getOpType();
			OspPathwayType ospType = null;
			if(type != null)
			{
				ospType = UcmdbServiceProvider.getInstance().getOspPathwayTypeService().findOspPathwayTypeByName(type);
				
				if(ospType != null)
					ospPathway.setType(ospType.getId());
			}
			
			
			int index = 0;
			
			ospPathwayPoints = UcmdbServiceProvider
					.getInstance()
					.getOspPathwayPointService()
					.findOspPathwayPointByOspPathway(ospPathway.getId());
			for (OspPathwayPoint point : ospPathwayPoints)
			{
				UcmdbServiceProvider.getInstance().getOspPathwayPointService().delete(point);
			}
			
			if(ospPathwayPoints != null) {
				for (OspPathwayPoint point : ospPathwayPoints)
				{
					point.setOspPathway(ospPathway.getId());
					point.setIndex(index);
					point.setId(getIdStatic());
					index++;
				}
				UcmdbServiceProvider
				.getInstance()
				.getOspPathwayPointService().saveAll(ospPathwayPoints);
			}
			
			save(ospPathway);
			
		}
	}
	
	public void testOspPathway(String name, String versionId,String id) throws UcmdbException {
		
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.ospPathway.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			
			added = false;
		}
		OspPathway ospPathway = findByNameAndVersionId(name,versionId);
		if(ospPathway!=null && !id.equalsIgnoreCase(ospPathway.getId()))
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.ospPathway.samename.exist");
			
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.ospPathway.name.less.characters");
			
			added = false;
		}
		if(!added)
		{
			throw new UcmdbException(message);
		}
	}
	@Transactional
	public void deleteOspPathway(InvOspPathway invOspPathway, boolean forceDelete) throws UcmdbException {
		
		OspPathway ospPathway = null;
		if (invOspPathway != null)
			ospPathway = loadById(invOspPathway.getId());
		if(ospPathway != null) {
			
			List<FoCable> foCableToDelete = new ArrayList<FoCable>();
			List<CopperCable> copperCableToDelete = new ArrayList<CopperCable>();
			List<FoCable> foCables = new ArrayList<FoCable>();
			if(ospPathway.getVersionId() != null) {
				foCables = foCableService.findFoCableByVersionId(ospPathway.getVersionId());
			}
			for (FoCable cable : foCables)
			{
				
				for (FoCableToOspPathwayMapping map : foCableToOspPathwayMappingService.findFoCableToOspPathwayMappingByFoCable(cable.getId()))
				{
					if(map.getOspPathway() != null && map.getOspPathway().compareTo(ospPathway.getId()) == 0)
					{
						foCableToDelete.add(cable);
						break;
					}
					
				}
			}	
			for (CopperCable copperCable : copperCableService.findCopperCableByVersionId(ospPathway.getVersionId()))
			{
				
				for (CopperCableToOspPathwayMapping map : copperCableToOspPathwayMappingService.findCopperCableToOspPathwayMappingByCopperCable(copperCable.getElementId()))
				{
					if(map.getOspPathway().compareTo(ospPathway.getId()) == 0)
					{
						copperCableToDelete.add(copperCable);
						break;
					}
					
				}
			}
				
			String message = "";
			for (FoCable foCable : foCableToDelete)
			{
				try
				{
					foCableService.deleteFoCable(foCable.getId(), forceDelete);
				}
				catch(UcmdbException e)
				{
					message = message + e.getMessage() + "\n";
				}
			}
			
			for (CopperCable copperCable : copperCableToDelete)
			{
				try
				{
					copperCableService.deleteCopperCable(copperCable.getId(), forceDelete);
				}
				catch(UcmdbException e)
				{
					message = message + e.getMessage() + "\n";
				}
			}
				
			if(message.length() > 0)
			{
				throw new UcmdbException(message);
			}
			linePropertiesTemplateElementsService.deleteRelatedLineTemplates(ospPathway.getId());
			delete(ospPathway);
			
		}else
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));
		
	}

	public List<OspPathway> findByCoaxCable(String cableId, String versionId) {
		return getJPAQueryFactory().select(QOspPathway.ospPathway).from(QOspPathway.ospPathway)
				.innerJoin(QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping)
				.on(QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping.ospPathway.eq(QOspPathway.ospPathway.id))
				.where(QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping.coaxCable.eq(cableId)).fetch();
	}

	public List<OspPathway> findByCopperCable(String cableId, String versionId) {
		return getJPAQueryFactory().select(QOspPathway.ospPathway).from(QOspPathway.ospPathway)
				.innerJoin(QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping)
				.on(QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping.ospPathway.eq(QOspPathway.ospPathway.id))
				.where(QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping.copperCable.eq(cableId)).fetch();
	}


}