package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.Cell;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QTrx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.TrxArfcn;
import com.nettom.ace.ucmdb.domain.repository.version.TrxRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.dsl.BooleanExpression;

@Transactional(readOnly = true)
@Service
public class TrxService extends FollowedEntityService<Trx, String, TrxRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private TrxArfcnService trxArfcnService;
	
	public long getNbOfCarriers(String gsmcell) {
		BooleanExpression result = null;
		if(QTrx.trx.gsmcell != null)
			result = QTrx.trx.gsmcell.eq(gsmcell);
		return countAnyMatching(result);

	}
	
	public Integer getNbTrxsCarriers(Trx ent) {
 		return getRepository().countTrxByGsmcell(ent.getGsmcell());
	}
	public List<Trx> findTrxByGsmCell(Trx ent) {
 		return getRepository().findTrxByGsmcell(ent.getGsmcell());
	}
	
	public List<Trx> findTrxByGsm(String gsmCell){
		return findAnyMatching(QTrx.trx.gsmcell.eq(gsmCell));
	}
	public Trx findByGsmCell(String gsmcell) {
		if(gsmcell == null) return null;
		return findAnyMatching(QTrx.trx.gsmcell.eq(gsmcell)).stream().findAny().orElse(null);
	}
	public Integer getBcchArfcn(GsmCell cell) {
		if(cell != null)
		{
			Collection<Integer> arfcns = new ArrayList<Integer>();
			for (Trx trxBean : cell.getTrxTreeMap().values())
			{
				if((trxBean.getChanType1() != null && trxBean.getChanType1().equalsIgnoreCase(Trx.BCCH))
				        || (trxBean.getChanType2() != null && trxBean.getChanType2().equalsIgnoreCase(Trx.BCCH))
				        || (trxBean.getChanType3() != null && trxBean.getChanType3().equalsIgnoreCase(Trx.BCCH))
				        || (trxBean.getChanType4() != null && trxBean.getChanType4().equalsIgnoreCase(Trx.BCCH))
				        || (trxBean.getChanType5() != null && trxBean.getChanType5().equalsIgnoreCase(Trx.BCCH))
				        || (trxBean.getChanType6() != null && trxBean.getChanType6().equalsIgnoreCase(Trx.BCCH))
				        || (trxBean.getChanType7() != null && trxBean.getChanType7().equalsIgnoreCase(Trx.BCCH))
				        || (trxBean.getChanType8() != null && trxBean.getChanType8().equalsIgnoreCase(Trx.BCCH)))
				{
					for (Integer arfcn : trxBean.getArfcns())
					{
						arfcns.add(arfcn);
					}
				}
			}
			if(arfcns.size() > 0)
				return arfcns.iterator().next();
			
		}
		return null;
		
	}
	
	public Integer getBcchArfcn(String versionId, Cell cell) {
		if (cell != null) {
			try {
				
				List<Trx> trxGsmCells = new ArrayList<Trx>();
			

				Collection<Integer> arfcns = new ArrayList<>();
				for (Trx trxBean : trxGsmCells) {
					if ((trxBean.getChanType1() != null && trxBean.getChanType1().equalsIgnoreCase(Trx.BCCH))
							|| (trxBean.getChanType2() != null && trxBean.getChanType2().equalsIgnoreCase(Trx.BCCH))
							|| (trxBean.getChanType3() != null && trxBean.getChanType3().equalsIgnoreCase(Trx.BCCH))
							|| (trxBean.getChanType4() != null && trxBean.getChanType4().equalsIgnoreCase(Trx.BCCH))
							|| (trxBean.getChanType5() != null && trxBean.getChanType5().equalsIgnoreCase(Trx.BCCH))
							|| (trxBean.getChanType6() != null && trxBean.getChanType6().equalsIgnoreCase(Trx.BCCH))
							|| (trxBean.getChanType7() != null && trxBean.getChanType7().equalsIgnoreCase(Trx.BCCH))
							|| (trxBean.getChanType8() != null && trxBean.getChanType8().equalsIgnoreCase(Trx.BCCH))) {

						List<TrxArfcn> trxArfcns = UcmdbServiceProvider.getInstance().getArfcnService().findAll();
						List<String> trxIds = new ArrayList<String>();
						trxArfcns.forEach(trAr -> trxIds.add(trAr.getTrx()));
						if (!trxIds.isEmpty() && trxIds.contains(trxBean.getId())) {
							arfcns.addAll(trxBean.getArfcns());
						}

					}
				}

				if (!arfcns.isEmpty()) {
					return arfcns.iterator().next();
				}

				return null;
			} catch (Exception e) {
				getLogger().error("Error in getBcchArfcn", e);
				return null;
			}
		}
		return null;
	}

	private String getCellId(String gsmCellId) {
	
		return getRepository().getCellId(gsmCellId);
	}

	public String gsmcellObjectId(Trx ent) {
 		return getRepository().getGsmCellObjectId(ent.getId());
	}
	
	public String gsmcellObjectId(String gsmCellId) {
 		return getRepository().getGsmCellObjectId(gsmCellId);
	}
 
	@Transactional
	public void deleteTrx(String id, String versionId) throws UcmdbException {
		Trx trx = null;

		if (id != null) {
			trx = loadById(id);
			if (trx == null)
				throw new NoElementFoundException(
						UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "Trx"));
		}
		if (trx != null) {
			historyDeletedItemService.considerItem(trx);
			warehouseHistoryTrackerService.considerItem(trx);

//			if(trx.getGsmCell() != null)
//			{
//				trx.getGsmCell().getTrxTreeMap().remove(trx.getID_NPT());
//				Iterator<String> iterator = trx.getGsmCell().getFrequencyBandsMap().keySet().iterator();
//				while(iterator.hasNext())
//				{
//					String bandId = iterator.next();
//					trx.getGsmCell().getFrequencyBandsMap().get(bandId).remove(trxId);
//					if(trx.getGsmCell().getFrequencyBandsMap().get(bandId).isEmpty())
//						iterator.remove();
//				}
//			}
			
			UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(trx,
					versionId);
			delete(trx);
		}else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}
	@ToBeImplemented
	public Trx findByObjectIdAndVersionId(String objectId, String versionId) throws UcmdbException {
		return null;
	}

	public Trx findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QTrx.trx.objectId.eq(elementId))
				.stream()
				.findFirst()
				.orElse(null);
	}
}
