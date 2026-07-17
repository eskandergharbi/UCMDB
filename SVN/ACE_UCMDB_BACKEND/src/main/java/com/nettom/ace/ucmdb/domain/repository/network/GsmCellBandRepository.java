package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.GsmCellBand;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface GsmCellBandRepository extends UcmdbAbstractEntityRepository<GsmCellBand, String> {
	public List<GsmCellBand> findGsmCellBandByGsmCell(String gsmCell);
}
