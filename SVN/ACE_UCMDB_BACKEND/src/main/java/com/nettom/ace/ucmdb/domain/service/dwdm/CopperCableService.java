package com.nettom.ace.ucmdb.domain.service.dwdm;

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
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.QOspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.TubePair;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCable;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.repository.dwdm.CopperCableRepository;
import com.nettom.ace.ucmdb.domain.service.DecomissionedItemService;
import com.nettom.ace.ucmdb.domain.service.HistoryDeletedItemService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.WarehouseHistoryTrackerService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Projections;

@Service
public class CopperCableService extends UcmdbGenericEntityService<CopperCable, String, CopperCableRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private CopperSubUnitService copperSubUnitService;
	@Autowired
	private CopperPairService copperPairService;
	@Autowired
	private CopperCableToOspPathwayMappingService copperCableToOspPathwayMappingService;

	List<CopperCable> findCopperCableByVersionId(String versionId) {
		return getRepository().findCopperCableByVersionId(versionId);
	}

	public CopperCable findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId);
	}

	@Transactional
	public void saveCopperCable(InvCopperCable invCopperCable, boolean csImport, List<InvOspPathway> ospPathways,
			String versionId) throws UcmdbException {

		CopperCable copperCable = null;

		LinkedList<CopperCableToOspPathwayMapping> cableToOspPathwayMappings = new LinkedList<CopperCableToOspPathwayMapping>();
		if (invCopperCable.getId() != null) {
			copperCable = loadById(invCopperCable.getId());
			if (copperCable == null) {
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("ucmd.exception.existing.node.not.found", "CopperCable"));
			}
		} else {
			copperCable = new CopperCable();
			copperCable.setId(getIdStatic());
		}
		copperCable.setVersionId(versionId);
		copperCable.setName(invCopperCable.getName());
		netStatusService.setStatus(copperCable, invCopperCable.getInvNetStatus(), invCopperCable.getProvisionedDate());
		copperCable.setInstallDate(invCopperCable.getInstallDate());
		copperCable.setOperator(invCopperCable.getOperator());
		copperCable.setWorkOrder(invCopperCable.getWorkOrder());
		int index = invCopperCable.getInnerDuct();
		copperCable.setInnerDuctIndex(index);
		copperCable.setType(invCopperCable.getTypeId());

		if (!csImport) {
			testCopperCable(copperCable.getName(), versionId, copperCable.getId());
		}

		CopperCableType copperCableType = null;
		if (copperCable != null) {
			Float maxDistance = 0f;

			InvSite site1 = null;
			InvSite site2 = null;
			if (copperCable.getType() != null) {
				copperCableType = UcmdbServiceProvider.getInstance().getCopperCableTypeService()
						.findCopperCableTypeByName(invCopperCable.getTypeName());
			}
			if (copperCableType != null && copperCableType.getCableLength() != null)
				maxDistance = copperCableType.getCableLength();

			if (maxDistance == null)
				maxDistance = 0f;
			Double ospPathwaysLength = 0d;

			for (InvOspPathway pathway : ospPathways) {
				if (pathway.getInvSite1().getId() != null) {
					site1 = pathway.getInvSite1();
				}

				if (pathway.getInvSite2().getId() != null) {
					site2 = pathway.getInvSite2();
				}
				if (site1 != null && site2 != null && site1.getLongitude() != null && site1.getLatitude() != null
						&& site2.getLongitude() != null && site2.getLatitude() != null)
					ospPathwaysLength += UcmdbServiceProvider.getInstance().getInvOspPathwayService()
							.getOspPathwayLength(pathway, site1.getLongitude(), site1.getLatitude(),
									site2.getLongitude(), site2.getLatitude());
			}

			if (ospPathwaysLength > maxDistance) {
				throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.CopperCable.maxdistanceexceeded"));
			}

			int count = 0;
			save(copperCable);
			if (ospPathways != null) {
				List<CopperCableToOspPathwayMapping> copperCableToOspPathwayMappings = UcmdbServiceProvider
						.getInstance().getCableToOspPathwayMappingService()
						.findCopperCableToOspPathwayMappingByCopperCable(copperCable.getId());
				for (CopperCableToOspPathwayMapping map : copperCableToOspPathwayMappings) {
					UcmdbServiceProvider.getInstance().getCableToOspPathwayMappingService().delete(map);
				}
			}
			for (InvOspPathway pathway : ospPathways) {

				CopperCableToOspPathwayMapping map = new CopperCableToOspPathwayMapping(getIdStatic(),
						copperCable.getElementId(), pathway.getId());
				map.setIndex(count);
				cableToOspPathwayMappings.add(map);
				count++;
			}

			UcmdbServiceProvider.getInstance().getCableToOspPathwayMappingService().saveAll(cableToOspPathwayMappings);

			Collection<CopperSubUnit> copperSubUnits = null;
			copperSubUnits = UcmdbServiceProvider.getInstance().getCopperSubUnitService()
					.findCopperSubUnitByCable(copperCable.getElementId());

			if (copperCable != null && (copperSubUnits == null || copperSubUnits.size() == 0)) {
				UcmdbServiceProvider.getInstance().getCopperSubUnitService().createSubUnits(copperCable);
			}
		}

	}

	private void testCopperCable(String name, String versionId, String copperCableId) throws UcmdbException {

		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.copperCable.missing.data", name);

		boolean added = true;
		if (name == null || name.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");

			added = false;
		}

		CopperCable copperCable = findByNameAndVersionId(name, versionId);
		if (copperCable != null && !copperCableId.equalsIgnoreCase(copperCable.getId())) {
			message += UcmdbI18nManager.getText("ucmdb.exception.copperCable.samename.exist");

			added = false;
		}
		if (name != null && name.length() > 255) {
			message = UcmdbI18nManager.getText("ucmdb.exception.copperCable.name.less.characters");

			added = false;
		}
		if (!added) {
			throw new UcmdbException(message);
		}

	}

	@Transactional
	public void deleteCopperCable(String copperCableId, boolean forceDelete) throws UcmdbException {
		CopperCable copperCable = null;
		if (copperCableId != null) {
			try {
				copperCable = loadById(copperCableId);
			} catch (Exception e) {
				getLogger().error("Error load copperCable", e);
			}
		}
		if (copperCable != null) {
			historyDeletedItemService.considerItem(copperCable);
			warehouseHistoryTrackerService.considerItem(copperCable);
			decomissionedItemService.considerDeleteNode(copperCable, copperCable.getVersionId());

			// delete Sub-units
			for (CopperSubUnit subUnit : copperSubUnitService.findCopperSubUnitByCable(copperCable.getId())) {

				// delete pairs
				for (CopperPair pair : copperPairService.findCopperPairByCableTube(subUnit.getId())) {
					removePairConnectivity(pair, pair.getVersionId());
					UcmdbServiceProvider.getInstance().getCopperPairService().delete(pair);
				}

				UcmdbServiceProvider.getInstance().getCopperSubUnitService().delete(subUnit);
			}
			List<CopperCableToOspPathwayMapping> ospPathwayMappings = copperCableToOspPathwayMappingService
					.findCopperCableToOspPathwayMappingByCopperCable(copperCable.getElementId());

			UcmdbServiceProvider.getInstance().getCableToOspPathwayMappingService().saveAll(ospPathwayMappings);

			UcmdbServiceProvider.getInstance().getLinePropertiesTemplateElementsService()
					.deleteRelatedLineTemplates(copperCable.getId());
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
					.deleteElementAdditionalInfo(copperCable, copperCable.getVersionId());
			delete(copperCable);
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));

	}

	private void removePairConnectivity(TubePair<?> pair, String versionId) throws UcmdbException {

		if (pair != null) {
			if (pair.getBackConnection() != null) {
				OspConnectionElement connectionNode = versionService.getOspConnectionElement(versionId,
						pair.getBackConnectionId());
				if (connectionNode.getBackConnection() != null
						&& connectionNode.getBackConnectionId().equals(pair.getId())) {
					UcmdbServiceProvider.getInstance().getOspConnectionService()
							.deleteOspConnection(connectionNode.getBackConnectionId(), false, versionId);
				}
				if (connectionNode.getFrontConnection() != null
						&& connectionNode.getFrontConnection().equals(pair.getId())) {
					UcmdbServiceProvider.getInstance().getOspConnectionService()
							.deleteOspConnection(connectionNode.getFrontConnectionId(), false, versionId);
				}

			}

			if (pair.getFrontConnection() != null) {
				OspConnectionElement connectionNode = versionService.getOspConnectionElement(versionId,
						pair.getFrontConnectionId());

				if (connectionNode.getBackConnection() != null
						&& connectionNode.getBackConnectionId().equals(pair.getId())) {
					UcmdbServiceProvider.getInstance().getOspConnectionService()
							.deleteOspConnection(connectionNode.getBackConnectionId(), false, versionId);
				}
				if (connectionNode.getFrontConnection() != null
						&& connectionNode.getFrontConnectionId().equals(pair.getId())) {
					UcmdbServiceProvider.getInstance().getOspConnectionService()
							.deleteOspConnection(connectionNode.getFrontConnectionId(), false, versionId);
				}
			}
		}
	}

	public List<LightNode> findOnSameSitebByNeId(String nodeId) {
		InvNetworkElement networkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.loadById(nodeId);
		List<LightNode> lightNes = getJPAQueryFactory()
				.select(Projections.constructor(LightNode.class, QCopperCable.copperCable.id,
						QCopperCable.copperCable.name, QCopperCable.copperCable.versionId))
				.from(QCopperCable.copperCable)
				.innerJoin(QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping)
				.on(QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping.copperCable
						.eq(QCopperCable.copperCable.id))
				.innerJoin(QOspPathway.ospPathway)
				.on(QCopperCableToOspPathwayMapping.copperCableToOspPathwayMapping.ospPathway
						.eq(QOspPathway.ospPathway.id))
				.where(QOspPathway.ospPathway.site1Id.eq(networkElement.getSiteId())
						.or(QOspPathway.ospPathway.site2Id.eq(networkElement.getSiteId())))
				.fetch();
		lightNes.stream().distinct().collect(Collectors.toList())
				.forEach(el -> el.setNodeType(PossibleNodeType.CopperCable));
		return lightNes;
	}
	
	public String getTypeName(CopperCable copperCable) {
		CopperCableType copperCableType = null;
		if (copperCable != null) {
			copperCableType = UcmdbServiceProvider.getInstance().getCopperCableTypeService()
					.loadById(copperCable.getType());
		}
		return copperCableType.getName();
	}
}