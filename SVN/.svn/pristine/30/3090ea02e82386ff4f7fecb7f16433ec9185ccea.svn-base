package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.IduType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.repository.catalog.IduTypeRepository;
import com.nettom.ace.ucmdb.domain.service.SupportedProtocolService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class IduTypeService extends UcmdbGenericEntityService<IduType, String, IduTypeRepository> {
	@Autowired
	private SupportedProtocolService supportedProtocolService;

	public IduType findByName(String catalogTypeName) {
		return getRepository().findByName(catalogTypeName);
	}

	public boolean isSupportedProtocol(String iduTypeId,SupportedProtocols supportedProtocols) {
		return supportedProtocolService.findByIduTypeIdAndSupportedProtocol(iduTypeId, supportedProtocols)!=null ;
	}


}
