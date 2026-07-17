package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface TransmissionLinkRepository extends UcmdbAbstractEntityRepository<TransmissionLink, String>{

	List<TransmissionLink > findByNetStatusIn(List<String> netStatuses);
	List<TransmissionLink > findByNetStatus(String netStatus);
}
