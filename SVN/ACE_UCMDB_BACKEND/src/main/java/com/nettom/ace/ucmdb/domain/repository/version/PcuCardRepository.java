package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.gsm.PcuCard;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface PcuCardRepository extends UcmdbAbstractEntityRepository<PcuCard, String>{
	Optional<PcuCard> findById(String id);
}
