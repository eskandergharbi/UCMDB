package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.service.CsServiceForVersion;
import com.nettom.ace.ucmdb.domain.repository.network.CsServiceForVersionRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CsServiceForVersionService extends UcmdbGenericEntityService<CsServiceForVersion, String, CsServiceForVersionRepository> {

}
