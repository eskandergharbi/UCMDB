package com.nettom.ace.ucmdb.domain.repository.view;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSupportedProtocol;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvSupportedProtocolRepository extends UcmdbAbstractEntityRepository<InvSupportedProtocol, String>{

	 @Query("SELECT sp FROM InvSupportedProtocol sp WHERE sp.routerTypeId = :routerTypeId and sp.supportedProtocol = :supportedProtocol")
	 InvSupportedProtocol findByRouterTypeId(@Param("routerTypeId") String routerTypeId,@Param("supportedProtocol")SupportedProtocols supportedProtocol);

}
