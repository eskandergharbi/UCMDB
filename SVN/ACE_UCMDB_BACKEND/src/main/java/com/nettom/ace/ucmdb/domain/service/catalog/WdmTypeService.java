package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.WdmType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.repository.catalog.WdmTypeRepository;
import com.nettom.ace.ucmdb.domain.service.SupportedProtocolService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class WdmTypeService extends UcmdbGenericEntityService<WdmType, String, WdmTypeRepository> {

	@Autowired
	private SupportedProtocolService supportedProtocolService;
	
	public boolean isSupportedProtocol(String id, SupportedProtocols supportedProtocols) {
 	 		return supportedProtocolService.findByWdmTypeIdAndSupportedProtocol(id, supportedProtocols)!=null ;
	}

	public WdmType findByName(String name) {
		return getRepository().findByName(name);
	}

	public WdmType findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
	
}
