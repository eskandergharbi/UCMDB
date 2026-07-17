package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.TrauBoard;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface TrauBoardRepository extends UcmdbAbstractEntityRepository<TrauBoard,String>{

	List<Bsc> getBscsByBsc(String bsc);

	TrauBoard findTrauBoardByObjectId(String objectId);

	TrauBoard findTrauBoardByTrau(String trau);

}
