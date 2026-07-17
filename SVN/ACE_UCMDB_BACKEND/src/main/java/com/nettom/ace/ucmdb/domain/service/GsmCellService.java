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
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.RadioAntennaTypeBand.BandTechnology;
import com.nettom.ace.ucmdb.domain.model.network.GsmCellBand;
import com.nettom.ace.ucmdb.domain.model.network.InventoryNeighbor;
import com.nettom.ace.ucmdb.domain.model.network.PsServiceForNetwork;
import com.nettom.ace.ucmdb.domain.model.network.QGsmCellBand;
import com.nettom.ace.ucmdb.domain.model.network.QInventoryNeighbor;
import com.nettom.ace.ucmdb.domain.model.network.QPsServiceForNetwork;
import com.nettom.ace.ucmdb.domain.model.network.RadioFreqChannelNum;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmLocationArea;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmRoutingArea;
import com.nettom.ace.ucmdb.domain.model.network.gsm.PcuCard;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QGsmCell;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QTrx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.TrxArfcn;
import com.nettom.ace.ucmdb.domain.model.network.service.CsService;
import com.nettom.ace.ucmdb.domain.model.network.service.CsServiceForCell;
import com.nettom.ace.ucmdb.domain.model.network.service.CsServiceForNetwork;
import com.nettom.ace.ucmdb.domain.model.network.service.CsServiceForVersion;
import com.nettom.ace.ucmdb.domain.model.network.service.PsService;
import com.nettom.ace.ucmdb.domain.model.network.service.PsServiceForCell;
import com.nettom.ace.ucmdb.domain.model.network.service.PsServiceForVersion;
import com.nettom.ace.ucmdb.domain.model.network.service.QCsService;
import com.nettom.ace.ucmdb.domain.model.network.service.QCsServiceForNetwork;
import com.nettom.ace.ucmdb.domain.model.network.service.QCsServiceForVersion;
import com.nettom.ace.ucmdb.domain.model.network.service.QPsService;
import com.nettom.ace.ucmdb.domain.model.network.service.QPsServiceForVersion;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGsmCell;
import com.nettom.ace.ucmdb.domain.repository.version.GsmCellRepository;
import com.nettom.ace.ucmdb.domain.service.network.GsmCellBandService;
import com.nettom.ace.ucmdb.domain.service.network.RadioFreqChannelNumService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Transactional(readOnly = true)
@Service
public class GsmCellService extends UcmdbGenericEntityService<GsmCell, String, GsmCellRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DeleteService deleteService;
	@Autowired
	private GsmCellBandService gsmCellBandService;
	@Autowired
	private RadioFreqChannelNumService radioFreqChannelNumService;
	@Autowired
	private TrxService trxService;
	@Autowired
	private TrxArfcnService trxArfcnService;

	public GsmCell findByObjectId(String objectId) {
		return getRepository().findByObjectId(objectId).orElse(null);
	}

	public GsmCell findByName(String name) {
		return getRepository().findByName(name).orElse(null);
	}

	/*public String getCGI(String btsId) {
		StringBuffer cgi = new StringBuffer();
		Version version = null;
		GsmCell cell = null;
		Bts bts = UcmdbServiceProvider.getInstance().getBtsService().loadById(btsId);
		if(bts != null) {
			version = UcmdbServiceProvider.getInstance().getVersionService().loadById(bts.getVersionId());
			try {
				cell = loadById(btsId);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}
		cgi.append(UcmdbServiceProvider.getInstance().getVersionService().getCGIFragment(version.getMcc(), 3));
		cgi.append("-");
		cgi.append(UcmdbServiceProvider.getInstance().getVersionService().getCGIFragment(version.getMnc(), 2));
		cgi.append("-");
		cgi.append(UcmdbServiceProvider.getInstance().getVersionService().getCGIFragment(findGsmLocationAreaObjectIdByCellId(bts), 5));
		cgi.append("-");
		String cid = (cell == null || cell.getElementNodeId() == null) ? "" : cell.getElementNodeId();
		cid = cid.replaceFirst(findGsmLocationAreaObjectIdByCellId(bts) + "_", "");
		cgi.append(UcmdbServiceProvider.getInstance().getVersionService().getCGIFragment(cid, 5));

		return cgi.toString();

	}*/

	public String findGsmLocationAreaObjectIdByCellId(GsmCell gsmCell,Bts bts) {
		if (bts == null || gsmCell == null) return null;
		GsmLocationArea gsmLocationArea = null;
		if(gsmCell != null && gsmCell.getGsmLocationArea() != null) {
			gsmLocationArea = UcmdbServiceProvider.getInstance().getGsmLocationAreaService().loadById(gsmCell.getGsmLocationArea());
		}
		if(gsmLocationArea != null) return gsmLocationArea.getName();
		return null;
	}

	

	
	public String getParentsiteID(String btsId) {
		Site site = null;
		/*	site = getJPAQueryFactory().select(QSite.site).from(QSite.site).innerJoin(QBts.bts)
					.on(QSite.site.id.eq(QBts.bts.site)).where(QBts.bts.id.eq(btsId)).fetchOne();
		if (site == null)
			return null;
		return site.getName();
		*/
		Bts bts = UcmdbServiceProvider.getInstance().getBtsService().loadById(btsId);
		if(bts != null)
		site = UcmdbServiceProvider.getInstance().getSiteService().loadById(bts.getSite());
		
		if(site != null) return site.getName();
		return null;
	}
	/*
	 * @Transactional(readOnly = true) public RadioFreqChannelNum
	 * getFrequencyBand1(String id) { if(id==null||id.isEmpty()) return null; String
	 * radioFreqChannelNumId = null; RadioFreqChannelNum radioFreqChannelNum = null;
	 * 
	 * List<GsmCellBand> gsmCellBands = null; try { gsmCellBands =
	 * gsmCellBandService.getFrequencyBand(id,0); } catch (Exception msg) {
	 * msg.printStackTrace(); } if(gsmCellBands != null && !gsmCellBands.isEmpty())
	 * { for(GsmCellBand band : gsmCellBands) { radioFreqChannelNumId =
	 * band.getFrequencyBand(); if(radioFreqChannelNumId != null)
	 * radioFreqChannelNum =
	 * radioFreqChannelNumService.loadById(radioFreqChannelNumId);
	 * if(radioFreqChannelNum != null) return radioFreqChannelNum;
	 * 
	 * } } return null; }
	 */

	/*
	 * public RadioFreqChannelNum getFrequencyBand2(String id) {
	 * if(id==null||id.isEmpty()) return null; String radioFreqChannelNumId = null;
	 * RadioFreqChannelNum radioFreqChannelNum = null;
	 * 
	 * List<GsmCellBand> gsmCellBands = null; try { gsmCellBands =
	 * gsmCellBandService.getFrequencyBand(id,1); } catch (Exception msg) {
	 * msg.printStackTrace(); } if(gsmCellBands != null && !gsmCellBands.isEmpty())
	 * { for(GsmCellBand band : gsmCellBands) { radioFreqChannelNumId =
	 * band.getFrequencyBand(); if(radioFreqChannelNumId != null)
	 * radioFreqChannelNum =
	 * radioFreqChannelNumService.loadById(radioFreqChannelNumId);
	 * if(radioFreqChannelNum != null) return radioFreqChannelNum;
	 * 
	 * } } return null; }
	 */
	public int getNbTrxs_carriers(String id) {
		// TODO Auto-generated method stub
		return -1;
	}


	public String getRoutingArea(GsmCell gsmCell) {
		GsmRoutingArea gsmRoutingArea = null;
		if(gsmCell != null && gsmCell.getGsmRoutingArea() != null) 
			gsmRoutingArea = UcmdbServiceProvider.getInstance().getGsmRoutingAreaService().loadById(gsmCell.getGsmRoutingArea());
		if(gsmRoutingArea != null)
		return gsmRoutingArea.getName();
		return null;
	}

	public Set<GsmCell> findByBtsOrNodeB(String nodeId) {
		return getRepository().findByBts(nodeId);
	}
	@Transactional
	public void delete2GCell(String id_NPT, String versionId) {
		GsmCell gsmCell = null;
		if(id_NPT != null) {
			gsmCell = loadById(id_NPT);
		}
		historyDeletedItemService.considerItem(gsmCell);

//		deleteTrx(gsmCell);

		Collection<Trx> trxs = UcmdbServiceProvider.getInstance().getTrxService()
				.findAnyMatching(QTrx.trx.gsmcell.eq(gsmCell.getId()));
		for (Trx trx : trxs)
			try {
				UcmdbServiceProvider.getInstance().getTrxService().deleteTrx(trx.getId(), versionId);
			} catch (UcmdbException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		InventoryNeighbor inventoryNeighbor = null;
		if(gsmCell != null) {
			try {
				inventoryNeighbor = UcmdbServiceProvider.getInstance().getInventoryNeighborService().loadById(gsmCell.getId());
			} catch (Exception e) {
				getLogger().debug("Error inventoryNeighbor: ",e);
			}
		}
		if(inventoryNeighbor != null)
		UcmdbServiceProvider.getInstance().getInventoryNeighborService().delete(inventoryNeighbor);
		// delete frequency bands
//		deleteService.deleteCellConnections(gsmCell, versionId);
		delete(gsmCell);

	}

	@Transactional
	public void deleteGsmCell(InvGsmCell invGsmCell, String versionId) throws UcmdbException {
		GsmCell gsmCell = null;

		if (invGsmCell.getId() != null) {
			gsmCell = loadById(invGsmCell.getId());
			if (gsmCell == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "GsmCell"));
		}
		if (gsmCell != null) {
			historyDeletedItemService.considerItem(gsmCell);
			warehouseHistoryTrackerService.considerItem(gsmCell);

			Collection<Trx> trxs = UcmdbServiceProvider.getInstance().getTrxService()
					.findAnyMatching(QTrx.trx.gsmcell.eq(invGsmCell.getId()));
			for (Trx trx : trxs)
				UcmdbServiceProvider.getInstance().getTrxService().deleteTrx(trx.getId(), versionId);

			for (InventoryNeighbor neighbor : UcmdbServiceProvider.getInstance().getInventoryNeighborService()
					.findAnyMatching(QInventoryNeighbor.inventoryNeighbor.neighborCellId.eq(invGsmCell.getId())
							.and(QInventoryNeighbor.inventoryNeighbor.cellId.eq(invGsmCell.getId())))) {

				UcmdbServiceProvider.getInstance().getInventoryNeighborService().delete(neighbor);
//				CellBean<?> cell = (CellBean<?>) versionService.getIMTTypedObject(versionId,neighbor.getCellId(), CellBean.class);
//				if(cell != null)
//				{
//					cell.getCellNeighbors().remove(neighbor);
//					cell.getNeighborCell2Gs().remove(neighbor.getNeighborCellId());
//				}
			}
//
			Set<RadioFreqChannelNum> oldBands = new HashSet<RadioFreqChannelNum>();
			for (GsmCellBand band : UcmdbServiceProvider.getInstance().getGsmCellBandService()
					.findAnyMatching(QGsmCellBand.gsmCellBand.gsmCell.eq(gsmCell.getId())))
				oldBands.add(UcmdbServiceProvider.getInstance().getRadioFreqChannelNumService()
						.findById(band.getFrequencyBand()));

			deleteService.deleteCellConnections(gsmCell, oldBands, versionId);

			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(gsmCell,
					versionId);

			delete(gsmCell);
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}

	@Transactional(readOnly = false)
	public GsmCell saveGsmCell(InvGsmCell entity) throws UcmdbException {
		GsmCell aGsmCell = new GsmCell();
		GsmCell gsmCellBean = aGsmCell;

//		String errorBuffer = validateAndUpdateStatusInfos(gsmCellBean.getNptView(), entity.getNetStatus(),
//				entity.getSubNetStatus(), false);
//		BeanServices.getDefaultService().fillFromMap(gsmCellBean,data);
//			gsmCellBean = aGsmCell;

		gsmCellBean = gsmCellBean.toGsmCell(entity);
		Bts bts = UcmdbServiceProvider.getInstance().getBtsService().findByIdAndVersionId(entity.getBtsId(),
				entity.getVersionId());
		String id = gsmCellBean.getObjectId();
		String name = gsmCellBean.getName();
		PcuCard pcuCard = aGsmCell.getPcuCard() == null ? null
				: UcmdbServiceProvider.getInstance().getPcuCardService().findById(aGsmCell.getPcuCard());

		GsmLocationArea lac = aGsmCell.getLocationArea() == null ? null
				: UcmdbServiceProvider.getInstance().getGsmLocationAreaService()
						.findByIdAndVersionId(gsmCellBean.getLocationArea(), entity.getVersionId());
		GsmRoutingArea rac = aGsmCell.getRoutingArea() == null ? null
				: UcmdbServiceProvider.getInstance().getGsmRoutingAreaService()
						.findByIdAndVersionId(gsmCellBean.getRoutingArea(), entity.getVersionId());

		if (pcuCard != null && pcuCard.getId() != null)
			gsmCellBean.setPcuCard(pcuCard.getId());

		testCell(entity, entity.getVersionId(), CellTechnology.GSM);

		aGsmCell = new GsmCell(getIdStatic());

		Map<String, GsmCellBand> bands = new HashMap<String, GsmCellBand>();

		if (entity != null && entity.getId() != null) {
			for (GsmCellBand band : UcmdbServiceProvider.getInstance().getGsmCellBandService()
					.findAnyMatching(QGsmCellBand.gsmCellBand.gsmCell.eq(entity.getId()))) {

				RadioFreqChannelNum freq = band.getFrequencyBand() == null ? null
						: findRadioFreqChannelsByName(
								UcmdbServiceProvider.getInstance().getRadioFreqChannelNumService()
										.findById(band.getFrequencyBand()).getName(),
								BandTechnology.TwoGBand, entity.getVersionId());
				if (freq != null && !bands.containsKey(freq.getName())) {
					band.setId(getIdStatic());
					band.setGsmCell(aGsmCell.getId());
					band.setFrequencyBand(freq.getId());
					band.setVersionId(entity.getVersionId());
					bands.put(freq.getName(), band);
				}

			}
		}
		if (bts != null) {
			gsmCellBean.setBts(bts.getId());
		} else {
			UcmdbException e = new UcmdbException(UcmdbI18nManager.getTextParam("exception.gsmcell.bts.not.found", id));
			e.setCat(Category.NOT_FOUND_FOR);
			throw e;
		}

		if (lac != null)
			gsmCellBean.setLocationArea(lac.getId());
		if (lac != null)
			gsmCellBean.setRoutingArea(rac.getId());

		if (entity != null && entity.getId() != null) {
			for (CsServiceForVersion csservice4version : UcmdbServiceProvider.getInstance()
					.getCsServiceForVersionService().getJPAQueryFactory()
					.select(QCsServiceForVersion.csServiceForVersion).from(QCsServiceForVersion.csServiceForVersion)
					.innerJoin(QCsServiceForNetwork.csServiceForNetwork)
					.on(QCsServiceForVersion.csServiceForVersion.service4Network
							.eq(QCsServiceForNetwork.csServiceForNetwork.id))
					.innerJoin(QCsService.csService)
					.on(QCsServiceForNetwork.csServiceForNetwork.service.eq(QCsService.csService.id))
					.where(QCsServiceForVersion.csServiceForVersion.versionId.eq(entity.getVersionId())
							.and(QCsService.csService.availableWithGsm.eq(true)))
					.fetch()) {
//					.findAnyMatching(QCsServiceForVersion.csServiceForVersion.versionId
//							.eq("9E124DFD89424097B6C882675E905911"))) {
				CsServiceForNetwork serviceForNetwork = UcmdbServiceProvider.getInstance()
						.getCsServiceForNetworkService().findById(csservice4version.getService4Network());
				CsService csservice = UcmdbServiceProvider.getInstance().getCsServiceService()
						.findById(serviceForNetwork.getService());

				if (csservice.isAvailableWithGsm()) {
					CsServiceForCell cellService = new CsServiceForCell(getIdStatic());
					cellService.setGsmCell(gsmCellBean.getId());
					cellService.setName(gsmCellBean.getName() + "/" + csservice.getName());
					cellService.setService4Version(csservice4version.getId());
					CsServiceForCell cellServiceBean = (cellService);
					cellServiceBean.setService4Version(csservice4version.getId());
//				gsmCellBean.getCsServices().add(cellServiceBean);
				}
			}
		}

		if (entity != null && entity.getId() != null) {
			for (PsServiceForVersion psService4version : UcmdbServiceProvider.getInstance()
					.getPsServiceForVersionService().getJPAQueryFactory()
					.select(QPsServiceForVersion.psServiceForVersion).from(QPsServiceForVersion.psServiceForVersion) // Explicitly
																														// specify
																														// the
																														// from
																														// clause
					.innerJoin(QPsServiceForNetwork.psServiceForNetwork)
					.on(QPsServiceForVersion.psServiceForVersion.service4Network
							.eq(QPsServiceForNetwork.psServiceForNetwork.id))
					.innerJoin(QPsService.psService)
					.on(QPsServiceForNetwork.psServiceForNetwork.service.eq(QPsService.psService.id))
					.where(QPsServiceForVersion.psServiceForVersion.versionId.eq(entity.getVersionId())
							.and(QPsService.psService.availableWithGprsEdge.eq(true)))
					.fetch()) {

//			for (PsServiceForVersion PsService4version : UcmdbServiceProvider.getInstance()
//					.getPsServiceForVersionService().findAnyMatching(QPsServiceForVersion.psServiceForVersion.versionId
//							.eq("9E124DFD89424097B6C882675E905911"))) {

				PsServiceForNetwork serviceForNetwork = UcmdbServiceProvider.getInstance()
						.getPsServiceForNetworkService().findById(psService4version.getService4Network());

				PsService PsService = UcmdbServiceProvider.getInstance().getPsServiceService()
						.findById(serviceForNetwork.getService());

				if (PsService.isAvailableWithGprsEdge()) {
					PsServiceForCell cellService = new PsServiceForCell(getIdStatic());
					cellService.setGsmCell(gsmCellBean.getId());
					cellService.setName(gsmCellBean.getName() + "/" + PsService.getName());
					cellService.setService4Version(psService4version.getId());
					PsServiceForCell cellServiceBean = (cellService);
					cellServiceBean.setService4Version(psService4version.getId());
//				gsmCellBean.getPsServices().add(cellServiceBean);
				}
			}
		}
		if (gsmCellBean.getHsn() != null && gsmCellBean.getHsn().length() > 1000) {
			String hsn = gsmCellBean.getHsn().substring(0, 1000);
			gsmCellBean.setHsn(hsn);
			gsmCellBean.setHsnList(gsmCellBean.getHsnList());
		}

		if (entity.getId() == null)
			gsmCellBean.setId(getIdStatic());
		else
			gsmCellBean.setId(entity.getId());
		try {
			super.save(gsmCellBean);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return gsmCellBean;
	}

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

	public void testCell(InvGsmCell entity, String versionId, CellTechnology type) throws UcmdbException {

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

		if (validateGsmCell(entity) == null) {
//			message += UcmdbI18nManager.getText("exception.cell.same.nameOrId");
			message += UcmdbI18nManager.getText("exception.cell.wrongType");
			added = false;
		}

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

	public Integer getBcchArfcn(GsmCell cell) {
		if (cell != null && cell.getId() != null) {
			List<TrxArfcn> trxArfcns = null;
			Collection<Integer> arfcns = new ArrayList<Integer>();
			List<Trx> trxs = trxService.findTrxByGsm(cell.getId());
			for (Trx trxBean : trxs) {
				if ((trxBean.getChanType1() != null && trxBean.getChanType1().equalsIgnoreCase(Trx.BCCH))
						|| (trxBean.getChanType2() != null && trxBean.getChanType2().equalsIgnoreCase(Trx.BCCH))
						|| (trxBean.getChanType3() != null && trxBean.getChanType3().equalsIgnoreCase(Trx.BCCH))
						|| (trxBean.getChanType4() != null && trxBean.getChanType4().equalsIgnoreCase(Trx.BCCH))
						|| (trxBean.getChanType5() != null && trxBean.getChanType5().equalsIgnoreCase(Trx.BCCH))
						|| (trxBean.getChanType6() != null && trxBean.getChanType6().equalsIgnoreCase(Trx.BCCH))
						|| (trxBean.getChanType7() != null && trxBean.getChanType7().equalsIgnoreCase(Trx.BCCH))
						|| (trxBean.getChanType8() != null && trxBean.getChanType8().equalsIgnoreCase(Trx.BCCH))) {
					if(trxBean != null && trxBean.getId() != null)
						trxArfcns = trxArfcnService.findByArfcn(trxBean.getId());
					for (TrxArfcn arfcn : trxArfcns) {
						arfcns.add(arfcn.getArfcn());
					}
				}
			}
			if (arfcns.size() > 0)
				return arfcns.iterator().next();

		}
		return null;

	}

	public InvGsmCell validateGsmCell(InvGsmCell entity) throws UcmdbException {
		if (entity != null) {
			GsmCell gsmCellId = findByObjectId(entity.getObjectId());
			GsmCell gsmCellByName = findByName(entity.getCellName());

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
	
	public GsmCell findGsmCellByBtsId(String btsId) {
		return findAnyMatching(QGsmCell.gsmCell.bts.eq(btsId)).stream().findFirst().orElseGet(null);
	}

	GsmCell getGsmCellByObjectId(String objectId) {
		return getRepository().getGsmCellByObjectId(objectId);
	}
	
}
