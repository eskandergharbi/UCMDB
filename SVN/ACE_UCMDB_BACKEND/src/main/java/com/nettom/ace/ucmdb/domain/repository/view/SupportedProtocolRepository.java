package com.nettom.ace.ucmdb.domain.repository.view;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.mpls.SupportedProtocol;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface SupportedProtocolRepository extends UcmdbAbstractEntityRepository<SupportedProtocol, String>{

	SupportedProtocol findByRouterTypeIdAndSupportedProtocol(String routerTypeId, SupportedProtocols tunnel);

}
