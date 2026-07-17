package com.nettom.ace.ucmdb.domain.service.network.ericsonidus;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.ericsonidus.EricssonIduIntermediateLink;
import com.nettom.ace.ucmdb.domain.repository.network.ericsonidus.EricssonIduIntermediateLinkRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class EricssonIduIntermediateLinkService
		extends UcmdbGenericEntityService<EricssonIduIntermediateLink, String, EricssonIduIntermediateLinkRepository> {

}
