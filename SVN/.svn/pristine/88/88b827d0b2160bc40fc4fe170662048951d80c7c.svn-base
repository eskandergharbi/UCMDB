package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.EthernetSwitchType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.repository.catalog.EthernetSwitchTypeRepository;
import com.nettom.ace.ucmdb.domain.service.SupportedProtocolService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class EthernetSwitchTypeService extends UcmdbGenericEntityService<EthernetSwitchType, String, EthernetSwitchTypeRepository> {
	
	@Autowired
	private SupportedProtocolService supportedProtocolService;
	
	public boolean isSupportedProtocol(String ethernetSwwitchTypeId,SupportedProtocols supportedProtocols) {
		return supportedProtocolService.findByEthernetSwitchTypeIdAndSupportedProtocol(ethernetSwwitchTypeId, supportedProtocols)!=null ;
	}

	public EthernetSwitchType findByName(String name) {
		return getRepository().findByName(name);
	}
	
	public EthernetSwitchType findById(String id) {
		return getRepository().findById(id).orElse(null);
	}

}
