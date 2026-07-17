package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.api.config.DwdmConfigurationManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoBufferTube;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoStrand;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCable;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.repository.dwdm.FoCableRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Projections;

@Service
public class FoCableService extends UcmdbGenericEntityService<FoCable, String, FoCableRepository> {
	
	@Autowired
	private FoBufferTubeService bufferTubeService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private FoCableToOspPathwayMappingService foCableToOspPathwayMappingService;
	
	
	List<FoCable> findFoCableByVersionId(String versionId){
		return getRepository().findFoCableByVersionId(versionId);
	}

	public FoCable findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId);
	}
	
	@Transactional
	public void saveFoCable(InvFOCable invFoCable,String versionId,boolean csImport,List<InvOspPathway> ospPathways) throws UcmdbException {
		FoCable foCable = null;
		LinkedList<FoCableToOspPathwayMapping> focablesMap = new LinkedList<FoCableToOspPathwayMapping>();
		if (invFoCable.getId() != null) {
			foCable = loadById(invFoCable.getId());
			if (foCable == null) {
				throw new NoElementFoundException(UcmdbI18nManager.getTextParam("ucmd.exception.existing.node.not.found", "FoCable"));
			}
		} else {
			foCable = new FoCable();
			foCable.setId(getIdStatic());
		}
		
		foCable.setName(invFoCable.getName());
		netStatusService.setStatus(foCable, invFoCable.getInvNetStatus(), invFoCable.getProvisionedDate());
		foCable.setInstallDate(invFoCable.getInstallDate());
		foCable.setOperator(invFoCable.getOperator());
		foCable.setWorkOrder(invFoCable.getWorkOrder());
		int index = invFoCable.getInnerDuct();
		foCable.setInnerDuctIndex(index);
		foCable.setType(invFoCable.getTypeId());
		foCable.setVersionId(versionId);
			
		if(!csImport)
		{
			testFoCable(foCable.getName(), versionId,foCable.getId());
			
		}
		
		FoCableType foCableType = null;
		String typeName = invFoCable.getTypeName();
		Collection<FoBufferTube> foBufferTubes = new ArrayList<FoBufferTube>();
		foBufferTubes = UcmdbServiceProvider.getInstance().getFoBufferTubeService().findFoBufferTubeByCable(foCable.getId());
		if(foCable.getType() != null)
		{
			foCableType = UcmdbServiceProvider.getInstance().getFoCableTypeService().findFoCableTypeByName(typeName);
			if(foCable.getType()!= null && foCable.getType().compareTo(invFoCable.getTypeId()) != 0)
			{
				for (FoBufferTube bufferTube : foBufferTubes)
				{
					for (FoStrand strand : UcmdbServiceProvider.getInstance().getFoStrandService().findFoStrandByCableTube(bufferTube.getId()))
					{
						if(strand.getBackConnection() != null || strand.getFrontConnection() != null)
							throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.foCable.type.connected"));
					}
				}
				// changed type
				List<FoBufferTube> foBufferTubeToDelete = new ArrayList<FoBufferTube>();
				for (FoBufferTube entry : foBufferTubes)
				{
					if(entry.getCable() != null)
					{
						if(entry.getCable()!=null && entry.getCable().compareTo(foCable.getId()) == 0)
						{
							foBufferTubeToDelete.add(entry);
						}
					}
				}
				for (FoBufferTube tube : foBufferTubeToDelete)
				{
					UcmdbServiceProvider.getInstance().getFoBufferTubeService().deleteFoBufferTube(tube.getId());
				}
				
				// add Buffer Tubes and Strands.
				Iterator<Entry<String, Color>> colorIter = DwdmConfigurationManager.getInstance().getDwdmColorsTreeMap().entrySet().iterator();
				for (int tubeNb = 0; tubeNb < foCableType.getNbTubes(); tubeNb++)
				{
					FoBufferTube tube = new FoBufferTube();
					tube.setId(getIdStatic());
					tube.setCable(foCable.getId());
					String tubeName = "Buffer Tube" + (tubeNb + 1);
					if(tubeName != null && tubeName.length() > 100)
					{
						throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.buffer.tube.name.less.characters"));
					}
					tube.setName(tubeName);
					if(!colorIter.hasNext())
					{
						colorIter = DwdmConfigurationManager.getInstance().getDwdmColorsTreeMap().entrySet().iterator();
					}
					tube.setColorStr(((Map.Entry<String, Color>) colorIter.next()).getKey());
					
					UcmdbServiceProvider.getInstance().getFoBufferTubeService().save(tube);
					
					for (int strandNb = 0; strandNb < foCableType.getNbStrandsPerTube(); strandNb++)
					{
						FoStrand strand = new FoStrand();
						strand.setId(getIdStatic());
						String strandName = "FO Strand" + (strandNb + 1);
						if(strandName != null && strandName.length() > 100)
						{
							throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.strand.name.less.characters"));
						}
						strand.setName(strandName);
						strand.setCableTube(tube);
						if(!colorIter.hasNext())
						{
							colorIter = DwdmConfigurationManager.getInstance().getDwdmColorsTreeMap().entrySet().iterator();
						}
						strand.setColorStr(((Map.Entry<String, Color>) colorIter.next()).getKey());
						UcmdbServiceProvider.getInstance().getFoStrandService().save(strand);
					}
					
				}
				
			}
			
			if(invFoCable.getName() != null && invFoCable.getName().length() > 100)
			{
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.foCable.name.less.characters"));
			}
			
			if(invFoCable.getOperator() != null && invFoCable.getOperator().length() > 100)
			{
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.foCable.operator.less.characters"));
			}
			
			// validation for osppathways
			
			List<InvOspPathway> pathways = new ArrayList<InvOspPathway>();
			for(InvOspPathway invOspPathway : ospPathways) {
				if(invOspPathway != null && invOspPathway.getId() != null) {
					pathways.add(UcmdbServiceProvider.getInstance().getInvOspPathwayService().loadById(invOspPathway.getId()));
				}
			}
			
			save(foCable);
			if(pathways != null)
			{
				// update Pathways
				// Collection<OspPathway> ospPathways = NepServices.getVersionService().getOspPathwaysByName(versionId,ospPathwayName);
				List<FoCableToOspPathwayMapping> foCableToOspPathwayMappings = UcmdbServiceProvider
						.getInstance()
						.getFoCableToOspPathwayMappingService()
						.findFoCableToOspPathwayMappingByFoCable(foCable.getId());
				for (FoCableToOspPathwayMapping map : foCableToOspPathwayMappings)
				{
					UcmdbServiceProvider.getInstance().getFoCableToOspPathwayMappingService().delete(map);
				}
				
				Set<String> ospPathwayNames = new HashSet<>();
				
				int count = 0;
				for (InvOspPathway pathway : pathways)
				{
				
					if(ospPathwayNames.contains(pathway.getName()))
						continue;
					ospPathwayNames.add(pathway.getName());
					
					FoCableToOspPathwayMapping map = new FoCableToOspPathwayMapping(getIdStatic(), foCable.getId(), pathway.getId());
					map.setIndex(count);
					UcmdbServiceProvider.getInstance().getFoCableToOspPathwayMappingService().save(map);
					//focablesMap.add(map);
					
					count++;
				}
				
				/*try {
					UcmdbServiceProvider.getInstance().getFoCableToOspPathwayMappingService().saveAll(focablesMap);
				} catch (Exception e) {
					e.printStackTrace();
				}*/
				
			}
			Float maxDistance = foCableType.getCableLength();
			if(maxDistance == null)
				maxDistance = 0f;
			Double ospPathwaysLength = 0d;
			InvSite site1 = null;
			InvSite site2 = null;
			for (InvOspPathway pathway : pathways)
			{
				if(pathway.getInvSite1().getId() != null) {
					site1 = pathway.getInvSite1();
				}
				
				if(pathway.getInvSite2().getId() != null) {
					site2 = pathway.getInvSite2();
				}
				
				if(site1!= null && site2 != null && site1.getLongitude() != null && site1.getLatitude() != null && site2.getLongitude() != null && site2.getLatitude() != null) {
					ospPathwaysLength += UcmdbServiceProvider.getInstance().getInvOspPathwayService().getOspPathwayLength(pathway, site1.getLongitude(), site1.getLatitude(), site2.getLongitude(), site2.getLatitude());
				}
					
			}
			
			ospPathwaysLength = ospPathwaysLength /1000;
			
			if(ospPathwaysLength > maxDistance)
			{
				throw new UcmdbException("Max distance exceeded: [distance: " + ospPathwaysLength + "] [max distance: " + maxDistance + "]");
			}
		}
		
		
	}
	
	private void testFoCable(String name, String versionId,String focableId) throws UcmdbException {
		
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.foCable.missing.data", name);
		
		boolean added = true;
		if(name == null || name.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			
			added = false;
		}
		FoCable foCable = findByNameAndVersionId(name,versionId);
		if(foCable!=null && !focableId.equalsIgnoreCase(foCable.getId()))
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.foCable.samename.exist");
			
			added = false;
		}
		if(name != null && name.length() > 255)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.foCable.name.less.characters");
			
			added = false;
		}
		if(!added)
		{
		
			throw new UcmdbException(message);
		}
		
	}
	
	@Transactional
	public void deleteFoCable(String foCableId, boolean forceDelete) throws UcmdbException{
		FoCable foCable = null;
		if (foCableId != null)
			foCable = loadById(foCableId);
		
		if(!forceDelete)
		{
			checkDeleteFoCable(foCable);
		}
		
		if(foCable != null)
		{
			historyDeletedItemService.considerItem(foCable);
			warehouseHistoryTrackerService.considerItem(foCable);
			decomissionedItemService.considerDeleteNode(foCable, foCable.getVersionId());
			
			List<FoBufferTube> foBufferTubeToDelete = new ArrayList<FoBufferTube>();
			for (FoBufferTube entry :bufferTubeService.findFoBufferTubeByCable(foCable.getId()))
			{
				if(entry.getCable() != null)
				{
					if(entry.getId().compareTo(foCable.getId()) == 0)
					{
						foBufferTubeToDelete.add(entry);
					}
				}
			}
			for (FoBufferTube tube : foBufferTubeToDelete)
			{
				UcmdbServiceProvider.getInstance().getFoBufferTubeService().deleteFoBufferTube(tube.getId());
			}
			
			for (FoCableToOspPathwayMapping map : foCableToOspPathwayMappingService.findFoCableToOspPathwayMappingByFoCable(foCable.getElementId()))
			{
				foCableToOspPathwayMappingService.delete(map);
			}
			
		
			UcmdbServiceProvider.getInstance().getLinePropertiesTemplateElementsService().deleteRelatedLineTemplates(foCable.getId());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(foCable,foCable.getVersionId());
			
			delete(foCable);
			
		}else
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));
	}
	
	private void checkDeleteFoCable(FoCable cable) throws UcmdbException {
		
		Collection<FoBufferTube> tubes = bufferTubeService.findFoBufferTubeByCable(cable.getId());
		
		if(tubes != null)
		{
			for (FoBufferTube tube : tubes)
			{
				bufferTubeService.checkFoBufferTubeConnectivity(tube);
			}
		}
	}

	public List<LightNode> findOnSameSitebByNeId(String nodeId) {
		InvNetworkElement networkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.loadById(nodeId);
		List<LightNode> lightNes= getJPAQueryFactory()
				.select(Projections.constructor(LightNode.class, QFoCable.foCable.id, QFoCable.foCable.name,
						QFoCable.foCable.versionId))
				.from(QFoCable.foCable)
				.innerJoin(QFoCableToOspPathwayMapping.foCableToOspPathwayMapping)
				.on(QFoCableToOspPathwayMapping.foCableToOspPathwayMapping.foCable.eq(QFoCable.foCable.id))
				.innerJoin(QOspPathway.ospPathway)
				.on(QFoCableToOspPathwayMapping.foCableToOspPathwayMapping.ospPathway.eq(QOspPathway.ospPathway.id))
				.where(QOspPathway.ospPathway.site1Id.eq(networkElement.getSiteId())
						.or(QOspPathway.ospPathway.site2Id.eq(networkElement.getSiteId())))
				.fetch();
		lightNes.forEach(el-> el.setNodeType(PossibleNodeType.FoCable));
		return lightNes;
	}

	public FoCable findByVersionIdAndElementId(String versionId, String elementId) {
		return getRepository().findByVersionIdAndId(versionId, elementId);
	}
	
	public String getTypeName(FoCable foCable) {
		FoCableType foCableType = null;
		if (foCable != null) {
			foCableType = UcmdbServiceProvider.getInstance().getFoCableTypeService()
					.loadById(foCable.getType());
		}
		String name = foCableType.getName();
		return name;

	}
}
