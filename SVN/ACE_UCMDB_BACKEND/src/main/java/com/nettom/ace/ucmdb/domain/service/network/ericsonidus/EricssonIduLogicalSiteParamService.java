package com.nettom.ace.ucmdb.domain.service.network.ericsonidus;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.ericsonidus.EricssonIduLogicalSiteParam;
import com.nettom.ace.ucmdb.domain.repository.network.ericsonidus.EricssonIduLogicalSiteParamRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class EricssonIduLogicalSiteParamService
		extends UcmdbGenericEntityService<EricssonIduLogicalSiteParam, String, EricssonIduLogicalSiteParamRepository> {

	public EricssonIduLogicalSiteParam findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}
}
