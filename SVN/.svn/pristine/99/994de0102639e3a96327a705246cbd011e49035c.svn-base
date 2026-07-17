package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSupportedProtocol;
import com.nettom.ace.ucmdb.domain.repository.view.InvSupportedProtocolRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvSupportedProtocolService extends UcmdbGenericEntityService<InvSupportedProtocol, String, InvSupportedProtocolRepository> {
	
	public InvSupportedProtocol findByRouterTypeId(String routerTypeId, SupportedProtocols supportedProtocol) {
		return getRepository().findByRouterTypeId(routerTypeId, supportedProtocol);
	}
}
