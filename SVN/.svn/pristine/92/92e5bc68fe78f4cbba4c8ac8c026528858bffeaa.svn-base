package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.AdmType;
import com.nettom.ace.ucmdb.domain.model.catalog.QAdmType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.SupportedProtocols;
import com.nettom.ace.ucmdb.domain.repository.catalog.AdmTypeRepository;
import com.nettom.ace.ucmdb.domain.service.SupportedProtocolService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class AdmTypeService extends UcmdbGenericEntityService<AdmType, String, AdmTypeRepository> {

	@Autowired
	private SupportedProtocolService supportedProtocolService;
	
	public AdmType findByName(String catalogTypeName) {
 		return findAnyMatching(QAdmType.admType.name.eq(catalogTypeName)).stream().findAny().orElse(null);
	}

	public boolean isSupportedProtocol(String admTypeId,SupportedProtocols supportedProtocols) {
		return supportedProtocolService.findByAdmTypeIdAndSupportedProtocol(admTypeId, supportedProtocols)!=null ;
	}

	public AdmType findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
 
	
}
