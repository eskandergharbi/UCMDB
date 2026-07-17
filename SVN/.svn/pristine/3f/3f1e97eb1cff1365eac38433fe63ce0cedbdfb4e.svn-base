package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.RadioAntennaTypeBand.BandTechnology;
import com.nettom.ace.ucmdb.domain.model.network.Cell;
import com.nettom.ace.ucmdb.domain.model.network.CellBean;
import com.nettom.ace.ucmdb.domain.model.network.InventoryNeighbor;
import com.nettom.ace.ucmdb.domain.model.network.QInventoryNeighbor;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.QVersion;
import com.nettom.ace.ucmdb.domain.model.network.RadioFreqChannelNum;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QNodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QThreeGCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.RegistrationArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ServiceArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCarrier;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCell;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGLocationArea;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGRoutingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.InvThreeGCell;
import com.nettom.ace.ucmdb.domain.repository.version.ThreeGCellRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
//@Transactional(readOnly = true)
public class ThreeGCellService extends UcmdbGenericEntityService<ThreeGCell, String, ThreeGCellRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private ThreeGCarrierService threeGCarrierService;
	@Autowired
	private InventoryNeighborService inventoryNeighborService;
	@Autowired
	private DeleteService deleteService;

	/*public String getCGI(String cellid, CellTechnology type) {
		if (type == CellTechnology.UMTS) {
			StringBuffer cgi = new StringBuffer();
			Version version = getVersion(cellid);
			ThreeGCell cell = loadById(cellid);
			cgi.append(CellUtil.getCGIFragment(version.getMcc(), 3));
			cgi.append("-");
			cgi.append(CellUtil.getCGIFragment(version.getMnc(), 2));
			cgi.append("-");
			cgi.append(CellUtil.getCGIFragment(findLocationAreaObjectIdByCellId(cellid), 5));
			cgi.append("-");
			String cid = cell.getElementNodeId() == null ? "" : cell.getElementNodeId();
			cid = cid.replaceFirst(findLocationAreaObjectIdByCellId(cellid) + "_", "");
			cgi.append(CellUtil.getCGIFragment(cid, 5));

			return cgi.toString();
		}

		return null;
	}*/

	//public String getParentsiteID(String id) {
		/*
		 * ThreeGCell threeGCell = loadById(id); String nodeBId = null; String siteId =
		 * null; NodeB nodeB = null; if(threeGCell != null) { nodeBId =
		 * threeGCell.getNodeB(); } if(nodeBId != null) { nodeB =
		 * UcmdbServiceProvider.getInstance().getNodeBService().loadById(nodeBId); }
		 * if(nodeB != null) siteId = nodeB.getSite();
		 */
		/*Site site = getJPAQueryFactory().select(QSite.site).from(QThreeGCell.threeGCell).innerJoin(QNodeB.nodeB)
				.on(QThreeGCell.threeGCell.nodeB.eq(QNodeB.nodeB.id)).innerJoin(QSite.site)
				.on(QSite.site.id.eq(QNodeB.nodeB.site)).where(QThreeGCell.threeGCell.id.eq(id)).fetchFirst();
		return site.getObjectId();
	}*/

	public int getNbOfCarriers(ThreeGCell threeGCell) {
		if(threeGCell != null)
		return threeGCell.getNbOfCarriers();
		return 0;

	}

	public Object getRoutingArea(String id) {
		// TODO Auto-generated method stub
		return null;
	}

	public String getCellSiteId(ThreeGCell ent) {
		// TODO Auto-generated method stub
		return null;
	}

	public Site getCellSite(ThreeGCell ent) {
		// TODO Auto-generated method stub
		return null;
	}

	public String getCellSiteName(ThreeGCell ent) {
		// TODO Auto-generated method stub
		return null;
	}

	public String getCellSiteObjectId(ThreeGCell ent) {
		// TODO Auto-generated method stub
		return null;
	}

	public Integer getCellsBySite(String siteId, PossibleNodeType type, String versionId) {
	    if (siteId == null || type == null) {
	        return 0;
	    }

	    Site site = UcmdbServiceProvider.getInstance().getSiteService().loadById(siteId);
	    Version version = versionId != null
	            ? UcmdbServiceProvider.getInstance().getVersionService().loadById(versionId)
	            : null;

	    if (site == null || version == null) {
	        return 0;
	    }

	    List<NodeB> nodeBs = UcmdbServiceProvider.getInstance()
	            .getNodeBService()
	            .findAnyMatching(QNodeB.nodeB.versionId.eq(version.getId()).and(QNodeB.nodeB.site.eq(site.getId())));

	    if (nodeBs == null || nodeBs.isEmpty()) {
	        return 0;
	    }

	    Integer count = 0;
	    for (NodeB nodeB : nodeBs) {
	        if (nodeB != null && PossibleNodeType.ThreeGCell.equals(type)) {
	            List<ThreeGCell> cells = UcmdbServiceProvider.getInstance()
	                    .getThreeGCellService()
	                    .findAnyMatching(QThreeGCell.threeGCell.nodeB.eq(nodeB.getId()));
	            count += (cells != null) ? cells.size() : 0;
	        }
	    }

	    return count;
	}




	private Map<PossibleNodeType, List<CellBean<?>>> getCellsBySiteMap(String versionId, String siteId) {
	    Map<PossibleNodeType, List<CellBean<?>>> cellMap = new HashMap<>();

	    if (siteId == null) {
	        return cellMap;
	    }
	    
	    List<CellBean<?>> threeGCells = new ArrayList<>();

	    cellMap.put(PossibleNodeType.ThreeGCell, threeGCells);
	    List<ThreeGCell> gCells = UcmdbServiceProvider.getInstance().getThreeGCellService().findAll();
	    // Remplissage 3G
	    for (ThreeGCell cell : gCells) {
	    	NodeB nodeB = UcmdbServiceProvider.getInstance().getNodeBService().loadById(cell.getNodeB());
	        if (nodeB != null
	                && nodeB.getSite() != null
	                && siteId.equals(nodeB.getSite())) {
	            threeGCells.add((CellBean<?>) cell);
	        }
	    }

	   

	    return cellMap;
	}


	public Object getBsicSac(String id) {
		return null;
	}

	public Version getVersion(String cellid) {
		Version version = getJPAQueryFactory().select(QVersion.version).from(QThreeGCell.threeGCell)
				.innerJoin(QNodeB.nodeB).on(QThreeGCell.threeGCell.nodeB.eq(QNodeB.nodeB.id))
				.innerJoin(QVersion.version).on(QVersion.version.id.eq(QNodeB.nodeB.versionId))
				.where(QThreeGCell.threeGCell.id.eq(cellid)).fetchFirst();
		return version;
	}

	private String findLocationAreaObjectIdByCellId(String cellid) {
		if (cellid == null)
			return null;
		return null;// getRepository().findLocationAreaObjectIdByCellId(cellid);
	}

	public ThreeGCell findByNodeB(String btsOrNodeB) {
		return findAnyMatching(QThreeGCell.threeGCell.nodeB.eq(btsOrNodeB)).stream().findAny().orElse(null);
	}

	public ThreeGCell findByBtsOrNodeB(String btsOrNodeB) {
		return getRepository().findByName(btsOrNodeB).orElse(null);
	}

	@Transactional
	public void deleteThreeGCell(InvThreeGCell invThreeGCell, String versionId) throws UcmdbException {

		ThreeGCell threegCellBean = loadById(invThreeGCell.getId());
		if (threegCellBean != null) {
			historyDeletedItemService.considerItem(threegCellBean);
			warehouseHistoryTrackerService.considerItem(threegCellBean);
			List<ThreeGCarrier> threeGCarriers = threeGCarrierService.findByCell(threegCellBean.getCellId());
			Collection<ThreeGCarrier> carriers = new ArrayList<ThreeGCarrier>(threeGCarriers);
			for (ThreeGCarrier carrier : carriers)
				threeGCarrierService.delete3GCarrier(carrier.getID_NPT(), versionId);

			for (InventoryNeighbor neighbor : UcmdbServiceProvider.getInstance().getInventoryNeighborService()
					.findAnyMatching(QInventoryNeighbor.inventoryNeighbor.neighborCellId.eq(invThreeGCell.getId())
							.and(QInventoryNeighbor.inventoryNeighbor.cellId.eq(invThreeGCell.getId())))) {
				/*
				 * CellBean<?> cell = (CellBean<?>) versionService.getIMTTypedObject(versionId,
				 * neighbor.getCellId(), CellBean.class); if (cell != null) {
				 * cell.getCellNeighbors().remove(neighbor);
				 * cell.getNeighborCell3Gs().remove(neighbor.getNeighborCellId()); }
				 */

				inventoryNeighborService.delete(neighbor);
			}

			Set<RadioFreqChannelNum> oldBands = new HashSet<RadioFreqChannelNum>();

			if (threegCellBean != null && threegCellBean.getFrequencyBand() != null) {
				oldBands.add(UcmdbServiceProvider.getInstance().getRadioFreqChannelNumService()
						.findById(threegCellBean.getFrequencyBand()));
				deleteService.deleteCellConnections(threegCellBean, oldBands, versionId);
			}
			
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
					.deleteElementAdditionalInfo(threegCellBean, versionId);

			delete(threegCellBean);
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}

	@Transactional
	public void delete3GCell(String cellId, String versionId, PossibleNodeType nodeType) throws UcmdbException {

		ThreeGCell threegCellBean = loadById(cellId);
		if (threegCellBean != null) {
			historyDeletedItemService.considerItem(threegCellBean);
			warehouseHistoryTrackerService.considerItem(threegCellBean);
			List<ThreeGCarrier> threeGCarriers = threeGCarrierService.findByCell(threegCellBean.getCellId());
			Collection<ThreeGCarrier> carriers = new ArrayList<ThreeGCarrier>(threeGCarriers);
			for (ThreeGCarrier carrier : carriers)
				threeGCarrierService.delete3GCarrier(carrier.getID_NPT(), versionId);
			List<InventoryNeighbor> inventoryNeighbors = inventoryNeighborService.findByCellIdAndVersionId(cellId,
					versionId);
			for (InventoryNeighbor neighbor : inventoryNeighbors) {
				/*
				 * CellBean<?> cell = (CellBean<?>) versionService.getIMTTypedObject(versionId,
				 * neighbor.getCellId(), CellBean.class); if (cell != null) {
				 * cell.getCellNeighbors().remove(neighbor);
				 * cell.getNeighborCell3Gs().remove(neighbor.getNeighborCellId()); }
				 */

				inventoryNeighborService.delete(neighbor);
			}
			if (threegCellBean.getNodeB() != null) {

				NodeB nodeB = versionService.getNodeB(versionId, threegCellBean.getNodeB());
				UcmdbServiceProvider.getInstance().getNodeBService().deleteById(nodeB.getId());
			}
			if (threegCellBean.getThreeGLocationArea() != null) {
				ThreeGLocationArea lac = versionService.getThreegLacBean(versionId,
						threegCellBean.getThreeGLocationArea());
				UcmdbServiceProvider.getInstance().getThreeGLocationAreaService().deleteById(lac.getId());
			}
			if (threegCellBean.getThreeGRoutingArea() != null) {
				ThreeGRoutingArea rac = versionService.getThreegRac(versionId, threegCellBean.getThreeGRoutingArea());
				UcmdbServiceProvider.getInstance().getThreeGRoutingAreaService().deleteById(rac.getId());
			}
			// delete antennas and accessories
			Set<RadioFreqChannelNum> oldBands = new HashSet<RadioFreqChannelNum>();
			// oldBands.add(threegCellBean.getFrequencyBand()) to be done later;
			// deleteCellConnections(threegCellBean, oldBands, versionId); to be done later;
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService()
					.deleteElementAdditionalInfo(threegCellBean, versionId);

			delete(threegCellBean);
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}

	@Transactional
	public ThreeGCell getThreeGCell(InvThreeGCell entity) throws UcmdbException {
		ThreeGCell cell = new ThreeGCell();
		ThreeGCell tempThree = cell;

		tempThree = tempThree.toThreeGCell(entity);
		// tempThree.fillFromMap(data);

//		String errorBuffer = validateAndUpdateStatusInfos(tempThree.getNptView(), entity.getNetStatus(),
//				entity.getSubNetStatus(), false);
//		BeanServices.getDefaultService().fillFromMap(tempThree,data);

		String id = tempThree.getObjectId();
		String name = tempThree.getName();
		String nodeBId = entity.getNodebId();
		float pagingCapacity = tempThree.getPagingCapacity();
		boolean supportsHspda = tempThree.getSupportsHspda();
		String lacId = tempThree.getLocationArea();
		String racId = tempThree.getRoutingArea();
		String sacId = tempThree.getServiceArea();
		String uraId = tempThree.getRegistrationArea();
		String frequencyBandName = tempThree.getFrequencyBand();

		NodeB nodeBBean = UcmdbServiceProvider.getInstance().getNodeBService().findByIdAndVersionId(nodeBId,
				entity.getVersionId());

		ThreeGLocationArea lacBean = UcmdbServiceProvider.getInstance().getThreeGLocationAreaService()
				.findByIdAndVersionId(lacId, entity.getVersionId());

		ThreeGRoutingArea racBean = UcmdbServiceProvider.getInstance().getThreeGRoutingAreaService()
				.findByIdAndVersionId(racId, entity.getVersionId());

		RadioFreqChannelNum frequencyBand = findRadioFreqChannelsByName(frequencyBandName, BandTechnology.ThreeGBand,
				entity.getVersionId());

		ServiceArea sacBean = null;
		RegistrationArea uraBean = null;

		if (lacBean != null)
			sacBean = UcmdbServiceProvider.getInstance().getServiceAreaService().findByIdAndVersionId(nodeBId,
					entity.getVersionId());

		if (racBean != null)
			uraBean = UcmdbServiceProvider.getInstance().getRegistrationAreaService().findByIdAndVersionId(nodeBId,
					entity.getVersionId());
		testCell(entity, entity.getVersionId(), CellTechnology.UMTS);

		cell.setId(getIdStatic());
		tempThree.setObjectId(id);
		tempThree.setName(name);
		cell.setPagingCapacity(pagingCapacity);
		tempThree.setSupportsHspda(supportsHspda);

		ThreeGCell cellbean = tempThree;

		if (nodeBBean != null)
			cellbean.setNodeB(nodeBBean.getId());

		else {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getTextParam("exception.threegcell.nodeb.not.found", id));
			e.setCat(Category.NOT_FOUND_FOR);
			throw e;
		}
//		if(lacBean != null)
//			lacBean.addCell(cellbean);
//		if(racBean != null)
//			racBean.addCell(cellbean);
		if (lacBean != null)
			cellbean.setLocationArea(lacBean.getId());
		if (racBean != null)
			cellbean.setRoutingArea(racBean.getId());
		if (sacBean != null)
			cellbean.setServiceArea(sacBean.getId());
		if (uraBean != null)
			cellbean.setRegistrationArea(uraBean.getId());
		if (frequencyBand != null)
			cellbean.setFrequencyBand(frequencyBand.getId());
//
//		if (entity.getId() != null) {
//			cellbean = versionService.getThreeGCell(entity.getVersionId(), entity.getId());
//
//			if (cellbean == null)
//				throw new NoElementFoundException(
//						UcmdbI18nManager.getTextParam("ucmdb.exception.existing.element.not.found", "GsmCell"));
//		} else
		if (entity.getId() == null)
			cellbean.setId(getIdStatic());

//		VersionUpdateManager.getInstance().addThreeGCell(versionId, cellbean);

//		if (errorBuffer != null && errorBuffer.length() > 0)
//			throw new UcmdbException(errorBuffer,cellbean);	

		try {
			super.save(cellbean);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return cellbean;
	}

	@Transactional
	public ThreeGCell saveThreeGCell(InvThreeGCell entity) throws UcmdbException {
		// create cell
		ThreeGCell cellbean = getThreeGCell(entity);

		// create carrier directly after the creation of cell is success
		ThreeGCarrier threeGCarrierBean = new ThreeGCarrier();
		threeGCarrierBean.setName(cellbean.getName());
		threeGCarrierBean.setThreegcell(cellbean.getId());
		createThreegCarrier(threeGCarrierBean, entity.getVersionId());

		try {
			super.save(cellbean);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return cellbean;

	}

	@Transactional
	public ThreeGCarrier createThreegCarrier(ThreeGCarrier entity, String versionId) throws UcmdbException {

		ThreeGCarrier threegcarrier = entity;
		threegcarrier.setId(getIdStatic());

		ThreeGCarrier acarrier = threegcarrier;
//		String errorBuffer = validateAndUpdateStatusInfos(tempThree.getNptView(), entity.getNetStatus(),
//				entity.getSubNetStatus(), false);

		ThreeGCell cellBean = versionService.getThreeGCell(versionId, entity.getThreegcell());

		String id = acarrier.getObjectId();
		String name = acarrier.getName();
		UcmdbServiceProvider.getInstance().getThreeGCarrierService().testThreegCarrier(id, name, cellBean.getID_NPT(),
				acarrier.getUarfcnDownlink(), versionId);
		acarrier.setThreegcell(cellBean.getId());

//		VersionUpdateManager.getInstance().addThreeGCarrier(entity.getVersionId(), acarrier);
//		if (errorBuff != null && errorBuff.length() > 0)
//			throw new NptWarning(errorBuff, acarrier);
		return acarrier;
	}

	@Transactional
	public RadioFreqChannelNum findRadioFreqChannelsByName(String name, BandTechnology technology, String versionId) {

		if (name != null)
			for (RadioFreqChannelNum freqChannelNum : UcmdbServiceProvider.getInstance().getRadioFreqChannelNumService()
					.findAnyMatching()) {
				String freqName = freqChannelNum.getName();
				if (freqName != null) {
					if (freqName.equals(name) && technology == freqChannelNum.getBandTechnology())
						return freqChannelNum;

					// used to replace "_" with "-" because old name is still saved with "_" instead
					// "-"
					String newName = name.replace("_", "-");

					if (freqName.equals(newName) && technology == freqChannelNum.getBandTechnology())
						return freqChannelNum;
				}

			}
		return null;
	}

	public String validateAndUpdateStatusInfos(Followed serverInstance, NetStatus netStatus, SubNetStatus subNetStatus,
			boolean csvImport) {
		StringBuffer errorBuffer = new StringBuffer();
		try {
			UcmdbServiceProvider.getInstance().getNetStatusService().updateStatusInfos(serverInstance, netStatus,
					subNetStatus, csvImport);

		} catch (Exception e) {
			errorBuffer.append(e.getMessage() + "\n");
		}
		return errorBuffer.toString();
	}

	public void testCell(InvThreeGCell entity, String versionId, CellTechnology type) throws UcmdbException {

		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.cell.missing.data", type.toString(), entity.getCellName());

		boolean added = true;

		if (entity.getCellName() == null || entity.getCellName().trim().isEmpty() || entity.getObjectId() == null
				|| entity.getObjectId().trim().isEmpty()) {
			message += UcmdbI18nManager.getText("exception.cell.fillNameAndId");
			added = false;
		}

		if (type == null || type == CellTechnology.NONE) {
			message += UcmdbI18nManager.getText("exception.cell.fillType");
			added = false;
		}

		if (validateThreeGCell(entity) == null) {
//			message += UcmdbI18nManager.getText("exception.cell.same.nameOrId");
			message += UcmdbI18nManager.getText("exception.cell.wrongType");
			added = false;
		}
//		} else if (type == CellTechnology.LTE) {
//			if (networkService.lteCellExist(versionId, name, objectId)) {
//				message += UcmdbI18nManager.getText("exception.cell.same.nameOrId");
//				added = false;
//			}
//		else {
//			message += UcmdbI18nManager.getText("exception.cell.wrongType");
//			added = false;
//		}

		if (entity.getCellName() != null && entity.getCellName().length() > 100) {
			message = UcmdbI18nManager.getText("exception.cell.name.less.characters");
			added = false;
		}

		if (entity.getObjectId() != null && entity.getObjectId().length() > 100) {
			message = UcmdbI18nManager.getText("exception.cell.id.less.characters");
			added = false;
		}

		if (!added)
			throw new UcmdbException(message);
	}

	public InvThreeGCell validateThreeGCell(InvThreeGCell entity) throws UcmdbException {
		if (entity != null) {
			ThreeGCell gsmCellId = findByObjectId(entity.getObjectId());
			ThreeGCell gsmCellByName = findByName(entity.getCellName());

			String message = "";

			if (gsmCellId != null && !gsmCellId.getId().equals(entity.getId()))
				message += UcmdbI18nManager.getText("exception.id.already.exist");

			if (gsmCellByName != null && !gsmCellByName.getId().equals(entity.getId()))
				message += UcmdbI18nManager.getText("exception.name.already.exist");

			if (message.length() > 0)
				throw new UcmdbException(message);
		}
		return entity;
	}

	public ThreeGCell findByObjectId(String objectId) {
		return getRepository().findByObjectId(objectId).orElse(null);
	}

	public ThreeGCell findByName(String name) {
		return getRepository().findByName(name).orElse(null);
	}
	@ToBeImplemented
	public ThreeGCell findByObjectIdAndVersionId(String objectId, String versionId) throws UcmdbException {
		return null;
	}
	
	public String findThreeGLocationAreaObjectIdByCell(ThreeGCell threeGCell) {
		ThreeGLocationArea threeGLocationArea = null;
		if(threeGCell != null && threeGCell.getLocationArea() != null) {
			threeGLocationArea = UcmdbServiceProvider.getInstance().getThreeGLocationAreaService().loadById(threeGCell.getLocationArea());
		}
		if(threeGLocationArea != null) return threeGLocationArea.getName();
		return null;
	}

	public String getParentsiteID(String nodeBId) {
		Site site = null;
		NodeB nodeB = UcmdbServiceProvider.getInstance().getNodeBService().loadById(nodeBId);
		if(nodeB != null)
		site = UcmdbServiceProvider.getInstance().getSiteService().loadById(nodeB.getSite());
		
		if(site != null) return site.getName();
		return "";
	}

	public ThreeGCell findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QThreeGCell.threeGCell.objectId.eq(elementId))
				.stream()
				.findFirst()
				.orElse(null);
	}

}
