package com.nettom.ace.ucmdb.domain.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.RadioAntennaTypeBand.BandTechnology;
import com.nettom.ace.ucmdb.domain.model.network.CellRadioBandwidth;
import com.nettom.ace.ucmdb.domain.model.network.InventoryNeighbor;
import com.nettom.ace.ucmdb.domain.model.network.QCellRadioBandwidth;
import com.nettom.ace.ucmdb.domain.model.network.QInventoryNeighbor;
import com.nettom.ace.ucmdb.domain.model.network.QRadioFreqChannelNum;
import com.nettom.ace.ucmdb.domain.model.network.RadioFreqChannelNum;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.TrackingArea;
import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell.DuplexMode;
import com.nettom.ace.ucmdb.domain.model.network.fourg.QRadioChannelBandwidth;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLteCell;
import com.nettom.ace.ucmdb.domain.repository.version.LteCellRepository;
import com.nettom.ace.ucmdb.domain.service.network.CellRadioBandwidthService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class LteCellService extends FollowedEntityService<LteCell, String, LteCellRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DeleteService deleteService;
	@Autowired
	private CellRadioBandwidthService cellRadioBandwidthService;

	
	
	public String getParentsiteID(String eNodeBId) {
		Site site = null;
		ENodeB eNodeB = UcmdbServiceProvider.getInstance().getEnodeBService().loadById(eNodeBId);
		if(eNodeB != null)
		site = UcmdbServiceProvider.getInstance().getSiteService().loadById(eNodeB.getSite());
		
		if(site != null) return site.getName();
		return "";
	}


	public String findTrackingAreaObjectIdByCellId(LteCell lteCell) {
		if (lteCell == null) return null;
		TrackingArea trackingArea = null;
		if(lteCell != null && lteCell.getTrackingArea() != null) {
			trackingArea = UcmdbServiceProvider.getInstance().getTrackingAreaService().loadById(lteCell.getTrackingArea());
		}
		if(trackingArea != null) return trackingArea.getName();
		return null;
	}
	
	public  String getLteCellFrequencyBand(LteCell cell,String versionId,ENodeB eNodeB)
	{

		if(cell != null)
		{
			HashMap<String, Set<Float>> fddsOrTdds = null;
			if(eNodeB != null && cell.getCellDuplexingMode() == DuplexMode.FDD)
			{
				fddsOrTdds = eNodeB.getFddBandList();
			}
			else
			{
				fddsOrTdds = eNodeB.getTddBandList();
			}
			if(fddsOrTdds != null)
			{
				for(String fdd: fddsOrTdds.keySet()){
					
					RadioFreqChannelNum earfcnData = UcmdbServiceProvider.getInstance().getRadioFreqChannelNumService().loadById(fdd + "_" + BandTechnology.FourGBand);
					if(earfcnData != null && cell.getDownlinkEarfcn() != null && earfcnData.getMinDownlinkEarfcn() != null &&cell.getDownlinkEarfcn() >= earfcnData.getMinDownlinkEarfcn() && (earfcnData.getMaxDownlinkEarfcn() == null ||cell.getDownlinkEarfcn() <= earfcnData.getMaxDownlinkEarfcn() )){
						return earfcnData.getName();
					}
				}
			}
		}
		return "";
	}

	
	public void delete4GCell(String nodeId, String versionId) {
		// TODO Auto-generated method stub

	}

	@Transactional
	public void deleteLteCell(InvLteCell invLteCell, String versionId) throws UcmdbException {
		LteCell lteCell = null;

		if (invLteCell.getId() != null) {
			lteCell = loadById(invLteCell.getId());
			if (lteCell == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "GsmCell"));
		}
		if (lteCell != null) {
			historyDeletedItemService.considerItem(lteCell);
			warehouseHistoryTrackerService.considerItem(lteCell);

			for (InventoryNeighbor neighbor : UcmdbServiceProvider.getInstance().getInventoryNeighborService()
					.findAnyMatching(QInventoryNeighbor.inventoryNeighbor.neighborCellId.eq(invLteCell.getId()))) {
//				CellBean<?> cell = (CellBean<?>) versionService.getIMTTypedObject(versionId,neighbor.getCellId(), CellBean.class);
//				if(cell != null)
//				{
//					cell.getCellNeighbors().remove(neighbor);
//					cell.getNeighborCell2Gs().remove(neighbor.getNeighborCellId());
//				}
				UcmdbServiceProvider.getInstance().getInventoryNeighborService().deleteCellNeighbor(neighbor.getId(),
						versionId);
			}

			Set<RadioFreqChannelNum> oldBands = new HashSet<RadioFreqChannelNum>();
			for (CellRadioBandwidth cellBand : cellRadioBandwidthService
					.findAnyMatching(QCellRadioBandwidth.cellRadioBandwidth.cell.eq(lteCell.getId()))) {

				List<RadioFreqChannelNum> radioFreqChannelNum = getJPAQueryFactory()
						.select(QRadioFreqChannelNum.radioFreqChannelNum).from(QRadioFreqChannelNum.radioFreqChannelNum)
						.innerJoin(QRadioChannelBandwidth.radioChannelBandwidth)
						.on(QRadioFreqChannelNum.radioFreqChannelNum.id
								.eq(QRadioChannelBandwidth.radioChannelBandwidth.earfcn))
						.innerJoin(QCellRadioBandwidth.cellRadioBandwidth)
						.on(QRadioChannelBandwidth.radioChannelBandwidth.id
								.eq(QCellRadioBandwidth.cellRadioBandwidth.radioChannelBandwidth))
						.where(QCellRadioBandwidth.cellRadioBandwidth.id.eq(cellBand.getId())).fetch();

				if (radioFreqChannelNum.size() > 0)
					oldBands.add(radioFreqChannelNum.get(0));
			}

			deleteService.deleteCellConnections(lteCell, oldBands, versionId);
			delete(lteCell);
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}

	@Transactional
	public LteCell saveLte(InvLteCell entity) throws UcmdbException {
		LteCell aLteCell = new LteCell();
		LteCell lteCellBean = aLteCell;

		lteCellBean = lteCellBean.toLteCell(entity);

//		String errorBuffer = validateAndUpdateStatusInfos(lteCellBean.getNptView(), entity.getNetStatus(),
//				entity.getSubNetStatus(), false);
//		BeanServices.getDefaultService().fillFromMap(lteCellBean,data);

		String tacId = lteCellBean.getTrackingArea();

		TrackingArea tacBean = UcmdbServiceProvider.getInstance().getTrackingAreaService().findByIdAndVersionId(tacId,
				entity.getVersionId());

		if (tacBean == null) {
			String error = tacId != null ? UcmdbI18nManager.getTextParam("exception.tac.notFound", tacId)
					: UcmdbI18nManager.getTextParam("exception.tac.cannotbenull", lteCellBean.getName());
			UcmdbException e = new UcmdbException(error);
			e.setCat(Category.NOT_FOUND_FOR);
			throw e;
		}

		ENodeB enodeb = UcmdbServiceProvider.getInstance().getEnodeBService()
				.findByIdAndVersionId(lteCellBean.getEnodeb(), entity.getVersionId());
		String id = lteCellBean.getObjectId();
		String name = lteCellBean.getName();

		testCell(entity, entity.getVersionId(), CellTechnology.LTE);

		aLteCell.setId(getIdStatic());
		lteCellBean.setName(name);
		lteCellBean.setObjectId(id);
		lteCellBean.setTrackingArea(tacBean.getId());
		if (enodeb != null)
			lteCellBean.setEnodeb(enodeb.getId());
		else {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getTextParam("exception.ltecell.enodeb.not.found", id));
			e.setCat(Category.NOT_FOUND_FOR);
			throw e;
		}

//		versionService.getTac(entity.getVersionId(),tacBean.getID_NPT()).getCells().add(lteCellBean);
//		VersionUpdateManager.getInstance().addLteCell(entity.getVersionId(), lteCellBean);
//		
//		getAddPersister().addLteCell(lteCellBean);

		if (entity.getId() == null)
			lteCellBean.setId(getIdStatic());
		else
			lteCellBean.setId(entity.getId());

		try {
			super.save(lteCellBean);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return lteCellBean;
	}

	public void testCell(InvLteCell entity, String versionId, CellTechnology type) throws UcmdbException {

		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.cell.missing.data", type.toString(), entity.getName());

		boolean added = true;

		if (entity.getName() == null || entity.getName().trim().isEmpty() || entity.getObjectId() == null
				|| entity.getObjectId().trim().isEmpty()) {
			message += UcmdbI18nManager.getText("exception.cell.fillNameAndId");
			added = false;
		}

		if (type == null || type == CellTechnology.NONE) {
			message += UcmdbI18nManager.getText("exception.cell.fillType");
			added = false;
		}

		if (validateLteCell(entity) == null) {
//			message += UcmdbI18nManager.getText("exception.cell.same.nameOrId");
			message += UcmdbI18nManager.getText("exception.cell.wrongType");
			added = false;
		}

//		else {
//			message += UcmdbI18nManager.getText("exception.cell.wrongType");
//			added = false;
//		}

		if (entity.getName() != null && entity.getName().length() > 100) {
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

	public InvLteCell validateLteCell(InvLteCell entity) throws UcmdbException {
		if (entity != null) {
			LteCell lteCellId = findByObjectId(entity.getObjectId(),entity.getVersionId());
			LteCell lteCellByName = findByName(entity.getName(),entity.getVersionId());

			String message = "";

			if (lteCellId != null && !lteCellId.getId().equals(entity.getId()))
				message += UcmdbI18nManager.getText("exception.id.already.exist");

			if (lteCellByName != null && !lteCellByName.getId().equals(entity.getId()))
				message += UcmdbI18nManager.getText("exception.name.already.exist");

			if (message.length() > 0)
				throw new UcmdbException(message);
		}
		return entity;
	}

	public LteCell findByObjectId(String objectId, String versionId) {
		return getRepository().findByObjectId(objectId).orElse(null);
	}

	public LteCell findByName(String name, String versionId) {
		return getRepository().findByName(name).orElse(null);
	}
	@ToBeImplemented
	public LteCell findByObjectIdAndVersionId(String objectId, String versionId) {
		return null;
	}
}