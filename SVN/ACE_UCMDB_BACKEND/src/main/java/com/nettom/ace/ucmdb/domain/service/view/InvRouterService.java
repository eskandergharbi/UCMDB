package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSupportedProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.repository.view.InvRouterRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.RouterService;

@Service
public class InvRouterService extends NetworkElementService<InvRouter, String, InvRouterRepository> {

	@Autowired
	private InvSupportedProtocolService invSupportedProtocolService;
	@Autowired
	private RouterService routerService;

	public InvSupportedProtocol getSupportedProtocols(String routerTypeId, SupportedProtocols supportedProtocol) {
		if (routerTypeId == null || supportedProtocol == null) {
			throw new IllegalArgumentException("routerTypeId and supportedProtocol must not be null");
		}
		return invSupportedProtocolService.findByRouterTypeId(routerTypeId, supportedProtocol);
	}
	
	public String findManufacturerNameByRouterId(String routerId) {
		return getRepository().findManufacturerNameByRouterId(routerId);
	}
	
	
	@Override
	public void delete(InvRouter invRouter) {
		try {
			routerService.deleteRouter(invRouter);
		} catch (UcmdbException e) {
			e.printStackTrace();
		}
		
	}
}
