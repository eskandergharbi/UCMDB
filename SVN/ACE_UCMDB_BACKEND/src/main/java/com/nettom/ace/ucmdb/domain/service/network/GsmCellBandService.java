package com.nettom.ace.ucmdb.domain.service.network;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.network.GsmCellBand;
import com.nettom.ace.ucmdb.domain.model.network.QGsmCellBand;
import com.nettom.ace.ucmdb.domain.repository.network.GsmCellBandRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class GsmCellBandService extends UcmdbGenericEntityService<GsmCellBand, String, GsmCellBandRepository> {
	
	@Transactional(readOnly = true)
	public List<GsmCellBand> getFrequencyBand(String gsmCell){
		return findAnyMatching(QGsmCellBand.gsmCellBand.gsmCell.eq(gsmCell));
	}
}
