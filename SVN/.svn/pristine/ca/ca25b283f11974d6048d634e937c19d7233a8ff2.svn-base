package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.gsm.QTrxArfcn;
import com.nettom.ace.ucmdb.domain.model.network.gsm.TrxArfcn;
import com.nettom.ace.ucmdb.domain.repository.version.TrxArfcnRepository;

@Service
public class TrxArfcnService extends FollowedEntityService<TrxArfcn, String, TrxArfcnRepository>{

	public List<TrxArfcn> findByArfcn(String trx){
		return findAnyMatching(QTrxArfcn.trxArfcn.trx.eq(trx));
	}
}
