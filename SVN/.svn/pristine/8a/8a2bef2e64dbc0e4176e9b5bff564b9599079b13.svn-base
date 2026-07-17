package com.nettom.ace.ucmdb.domain.service.cr;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.cr.view.InvCrLog;
import com.nettom.ace.ucmdb.domain.repository.cr.InvCrLogRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvCrLogService extends UcmdbGenericEntityService<InvCrLog, String, InvCrLogRepository>{

	public InvCrLog findByCrId(String crId) {
		return getRepository().findByCrId(crId).orElse(null);
	}
}
