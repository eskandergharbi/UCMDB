package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.CellPreferences;
import com.nettom.ace.ucmdb.domain.model.QCellPreferences;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.repository.CellPreferencesRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class CellPreferencesService
		extends UcmdbGenericEntityService<CellPreferences, String, CellPreferencesRepository> {

	public boolean allowAddMoreThanOneThreeGCarrier(String cellId, String versionId) {
		CellPreferences cellPreferences = findCellPreferencesByNodeType(PossibleNodeType.ThreeGCell);
		return UcmdbServiceProvider.getInstance().getThreeGCarrierService().getNbOfCarriers(cellId) == 0
				|| (cellPreferences != null && cellPreferences.isAllowCarriers());
	}

	public CellPreferences findCellPreferencesByNodeType(PossibleNodeType nodeType) {
		for (CellPreferences cellPreferences : UcmdbServiceProvider.getInstance().getCellPreferencesService()
				.findAnyMatching(QCellPreferences.cellPreferences.nodeType.eq(nodeType)))
			return cellPreferences;
		return null;
	}
}
