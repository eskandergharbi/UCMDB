package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.AtmSwitchType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.repository.catalog.AtmSwitchTypeRepository;
import com.nettom.ace.ucmdb.domain.service.SupportedProtocolService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class AtmSwitchTypeService extends UcmdbGenericEntityService<AtmSwitchType, String, AtmSwitchTypeRepository> {
	
	@Autowired
	private SupportedProtocolService supportedProtocolService;
	
	public boolean isSupportedProtocol(String atmSwitchTypeId,SupportedProtocols supportedProtocols) {
		return supportedProtocolService.findByAtmSwitchTypeIdTypeIdAndSupportedProtocol(atmSwitchTypeId, supportedProtocols)!=null ;
	}

	public AtmSwitchType findByName(String name) {
		return getRepository().findByName(name);
	}

	public AtmSwitchType findById(String id) {
		return getRepository().findById(id).orElse(null);
	}

	
}
