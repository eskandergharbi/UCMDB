package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCable;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.repository.dwdm.CoaxCableRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Projections;

@Service
public class CoaxCableService extends UcmdbGenericEntityService<CoaxCable, String, CoaxCableRepository> {
	
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	
	List<CoaxCable> findCoaxCableByVersionId(String versionId){
		return getRepository().findCoaxCableByVersionId(versionId);
	}
	
	public CoaxCable findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId);
	}

	public List<LightNode> findOnSameSitebByNeId(String nodeId) {
		InvNetworkElement networkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.loadById(nodeId);
		List<LightNode> lightNes= getJPAQueryFactory()
				.select(Projections.constructor(LightNode.class, QCoaxCable.coaxCable.id, QCoaxCable.coaxCable.name,
						QCoaxCable.coaxCable.versionId))
				.from(QCoaxCable.coaxCable)
				.innerJoin(QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping)
				.on(QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping.coaxCable.eq(QCoaxCable.coaxCable.id))
				.innerJoin(QOspPathway.ospPathway)
				.on(QCoaxCableToOspPathwayMapping.coaxCableToOspPathwayMapping.ospPathway.eq(QOspPathway.ospPathway.id))
				.where(QOspPathway.ospPathway.site1Id.eq(networkElement.getSiteId())
						.or(QOspPathway.ospPathway.site2Id.eq(networkElement.getSiteId())))
				.fetch();
		lightNes.stream().distinct().collect(Collectors.toList()).forEach(el-> el.setNodeType(PossibleNodeType.COAX_CABLE));
		return lightNes;
	}
	@Transactional
	public void deleteCoaxCable(String coaxCableId, boolean forceDelete, String versionId) throws UcmdbException{
		
		CoaxCable coaxCable = null;
		if(coaxCableId != null) {
		 coaxCable = loadById(coaxCableId);
		}
		if(coaxCable != null)
		{
			historyDeletedItemService.considerItem(coaxCable);
			warehouseHistoryTrackerService.considerItem(coaxCable);
			decomissionedItemService.considerDeleteNode(coaxCable, versionId);
			Collection<CoaxSubUnit> coaxSubUnits = UcmdbServiceProvider.getInstance().getCoaxSubUnitService().findCoaxSubUnitByCable(coaxCableId);
			Collection<CoaxPair> coaxPairs = null;
			Collection<CoaxCableToOspPathwayMapping> coaxCableToOspPathwayMappings = new ArrayList<CoaxCableToOspPathwayMapping>();
			for (CoaxSubUnit subUnit : coaxSubUnits)
			{
				coaxPairs = UcmdbServiceProvider.getInstance().getCoaxPairService().findCoaxPairByCableTubeAndVersionId(subUnit.getId(),versionId);
				// delete pairs
				for (CoaxPair pair : coaxPairs)
				{
					UcmdbServiceProvider.getInstance().getCoaxPairService().delete(pair);
				}
				
				UcmdbServiceProvider.getInstance().getCoaxSubUnitService().delete(subUnit);
			}
			coaxCableToOspPathwayMappings = UcmdbServiceProvider
					.getInstance()
					.getCoaxCableToOspPathwayMappingService().findCoaxCableToOspPathwayMappingByCoaxCable(coaxCable.getElementId());
			for (CoaxCableToOspPathwayMapping map : coaxCableToOspPathwayMappings)
			{
				UcmdbServiceProvider.getInstance().getCoaxCableToOspPathwayMappingService().save(map);
			}
			
			UcmdbServiceProvider.getInstance().getLinePropertiesTemplateElementsService().deleteRelatedLineTemplates(coaxCableId);
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(coaxCable,versionId);
			delete(coaxCable);
			
			
		}
		else
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));
			
	}

	@Transactional
	public void saveCoaxCable(InvCoaxCable invCoaxCable, boolean b, List<InvOspPathway> ospPathways,String versionId) throws UcmdbException{
		CoaxCable coaxCable = null;
		LinkedList<CoaxCableToOspPathwayMapping> coaxCableToOspPathwayMappings = new LinkedList<CoaxCableToOspPathwayMapping>();
		if (invCoaxCable.getId() != null) {
			coaxCable = loadById(invCoaxCable.getId());
			if (coaxCable == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmd.exception.existing.node.not.found", "CoaxCable"));
			}
		} else{
			coaxCable = new CoaxCable();
			coaxCable.setId(getIdStatic());
		}
		coaxCable.setVersionId(versionId);
		coaxCable.setName(invCoaxCable.getName());
		netStatusService.setStatus(coaxCable, invCoaxCable.getInvNetStatus(), invCoaxCable.getProvisionedDate());
		coaxCable.setInstallDate(invCoaxCable.getInstallDate());
		coaxCable.setOperator(invCoaxCable.getOperator());
		coaxCable.setWorkOrder(invCoaxCable.getWorkOrder());
		int index = invCoaxCable.getInnerDuct();
		coaxCable.setInnerDuctIndex(index);
		coaxCable.setType(invCoaxCable.getTypeId());
		
		
		testCoaxCable(coaxCable.getName(),versionId,coaxCable.getId());
		
		CoaxCableType coaxCableType = null;
		
		if(coaxCable != null) {
			
			Double maxDistance = 0d;
			
			InvSite site1 = null;
			InvSite site2 = null;
			if(coaxCable.getType() != null) {
				coaxCableType = UcmdbServiceProvider.getInstance().getCoaxCableTypeService().findCoaxCableTypeByName(invCoaxCable.getTypeName());
			}
			
			if(coaxCableType != null && coaxCableType.getCableReel() != null)
				maxDistance = coaxCableType.getCableReel();
			
			if(maxDistance == null)
				maxDistance = 0d;
			Double ospPathwaysLength = 0d;
			
			for (InvOspPathway pathway : ospPathways)
			{
				if(pathway.getInvSite1().getId() != null) {
					site1 = pathway.getInvSite1();
				}
				
				if(pathway.getInvSite2().getId() != null) {
					site2 = pathway.getInvSite2();
				}
				if(site1!= null && site2 != null && site1.getLongitude() != null && site1.getLatitude() != null && site2.getLongitude() != null && site2.getLatitude() != null)
					ospPathwaysLength += UcmdbServiceProvider.getInstance().getInvOspPathwayService().getOspPathwayLength(pathway, site1.getLongitude(), site1.getLatitude(), site2.getLongitude(), site2.getLatitude());
			}
			
			if(ospPathwaysLength > maxDistance)
			{
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.CoaxCable.maxdistanceexceeded"));
			}
			save(coaxCable);
			int count = 0;
			
			
			for (InvOspPathway pathway : ospPathways)
			{
				CoaxCableToOspPathwayMapping map = new CoaxCableToOspPathwayMapping(getIdStatic(), coaxCable.getElementId(), pathway.getId());
				map.setIndex(count);
				coaxCableToOspPathwayMappings.add(map);
				count++;
			}
		
			UcmdbServiceProvider.getInstance().getCoaxCableToOspPathwayMappingService().saveAll(coaxCableToOspPathwayMappings);
			
			
			Collection<CoaxSubUnit> coaxSubUnits = null;
			coaxSubUnits = UcmdbServiceProvider.getInstance().getCoaxSubUnitService().findCoaxSubUnitByCable(coaxCable.getElementId());
			if(coaxCable != null && (coaxSubUnits == null || coaxSubUnits.size() == 0))
			{
				UcmdbServiceProvider.getInstance().getCoaxSubUnitService().createSubUnits(coaxCable);
			}
			
		}
		
		
	}
	

	private void testCoaxCable(String name, String versionId,String coaxCableId) throws UcmdbException {

		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.coaxCable.missing.data", name);
		
		boolean added = true;
		if(name == null || name.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			
			added = false;
		}
		CoaxCable coaxCable = findByNameAndVersionId(name,versionId);
		if(coaxCable !=null && !coaxCableId.equalsIgnoreCase(coaxCable.getId()))
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.coaxCable.samename.exist");
			
			added = false;
		}
		if(name != null && name.length() > 255)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.coaxCable.name.less.characters");
			
			added = false;
		}
		if(!added)
		{
			throw new UcmdbException(message);
			
		}
		
	
		
	}

}