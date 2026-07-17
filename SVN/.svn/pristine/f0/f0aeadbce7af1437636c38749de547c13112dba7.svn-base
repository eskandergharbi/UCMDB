package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.GlobalStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.StaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvStaticRoutingProtocol;
import com.nettom.ace.ucmdb.domain.repository.view.InvStaticRoutingProtocolRepository;
import com.nettom.ace.ucmdb.domain.service.StaticRoutingProtocolService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvStaticRoutingProtocolService extends UcmdbGenericEntityService<InvStaticRoutingProtocol, String, InvStaticRoutingProtocolRepository>{

	@Autowired
	private StaticRoutingProtocolService staticRoutingProtocolService;
	
	@Override
	public InvStaticRoutingProtocol save(InvStaticRoutingProtocol invStaticRoutingProtocol) {
		StaticRoutingProtocol staticRoutingProtocol = null;
		try {
			staticRoutingProtocol = staticRoutingProtocolService.saveStaticRoute(invStaticRoutingProtocol.toStaticRoutingProtocol(), true, invStaticRoutingProtocol.getVersionId());
		} catch (UcmdbException e) {
			getLogger().debug("Error",e);
		} catch (UcmdbWarning e) {
			e.printStackTrace();
		}
		return invStaticRoutingProtocol.fromStaticRoutingProtocol(staticRoutingProtocol);
	}
	
	/*@Override
	public void delete(InvStaticRoutingProtocol invStaticRoutingProtocol) {
		GlobalStaticRoutingProtocol globalStaticRoutingProtocol = null;
		
		if(invStaticRoutingProtocol != null && invStaticRoutingProtocol.getGlobalStaticRoutingProtocolId() != null)
			globalStaticRoutingProtocol = UcmdbServiceProvider.getInstance().
					getGlobalStaticRoutingProtocolService().loadById((invStaticRoutingProtocol.getGlobalStaticRoutingProtocolId()));
		
		staticRoutingProtocolService.deleteStaticRoute(invStaticRoutingProtocol.getId(),globalStaticRoutingProtocol,invStaticRoutingProtocol.getVersionId());
	}*/
}
