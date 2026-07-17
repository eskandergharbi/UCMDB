package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QThreeGCarrier;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCarrier;
import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCell;
import com.nettom.ace.ucmdb.domain.repository.version.ThreeGCarrieRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
@Transactional(readOnly = true)
public class ThreeGCarrierService extends FollowedEntityService<ThreeGCarrier, String, ThreeGCarrieRepository> {

	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;

	public long getNbOfCarriers(String threeGCellId) {
		return countAnyMatching(QThreeGCarrier.threeGCarrier.cell.eq(threeGCellId));

	}

	public List<ThreeGCarrier> findByCell(String cell) {
		return getRepository().findByCell(cell);
	}

	@Transactional
	public void delete3GCarrier(String carrierId, String versionId) throws UcmdbException {

		ThreeGCarrier carrier = loadById(carrierId);
		if (carrier != null) {
			historyDeletedItemService.considerItem(carrier);
			warehouseHistoryTrackerService.considerItem(carrier);

			if (carrier.getThreegcell() != null)
				delete(carrier);
		} else
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
	}

	public void testThreegCarrier(String id, String name, String acellId, Long uarfcnDownlink, String versionId)
			throws UcmdbException {
		ThreeGCell acell = versionService.getThreeGCell(versionId, acellId);

		String message = "";
		Category cat = null;
		boolean added = true;

		if (name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}

		if (acell != null)
			if (getRepository().findByNameOrObjectId(name, acellId) == null) {
				message = "ThreeG Carrier " + id + " with the same object id or name exits.\n";
				cat = Category.SAME_DATA;
				added = false;
			}

		if (acell == null) {
			message += "ThreeG Carrier " + id + " should have a CELL parent.\n";
			cat = Category.MISSING_DATA;
			added = false;
		} else if (versionService.getThreeGCell(versionId, acell.getId()) == null) {
			message += "ThreeG Carrier " + id + " not found.\n";
			cat = Category.MISSING_DATA;
			added = false;
		} else if (!UcmdbServiceProvider.getInstance().getCellPreferencesService()
				.allowAddMoreThanOneThreeGCarrier(acellId, versionId)) {
			message += UcmdbI18nManager.getTextParam("exception.importData.threeGMoreThanOneCarrier", id,
					acell.getObjectId());
			cat = Category.UNKNOWN_CATEGORY;
			added = false;
		}

		if (name != null && name.length() > 100) {
			message = UcmdbI18nManager.getText("exception.trx.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		if (id != null && id.length() > 100) {
			message = UcmdbI18nManager.getText("exception.trx.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
	}

	public ThreeGCarrier findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QThreeGCarrier.threeGCarrier.objectId.eq(elementId))
				.stream()
				.findFirst()
				.orElse(null);
	}
}
