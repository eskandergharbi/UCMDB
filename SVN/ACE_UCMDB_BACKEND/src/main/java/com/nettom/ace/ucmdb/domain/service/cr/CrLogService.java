package com.nettom.ace.ucmdb.domain.service.cr;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.cr.CrLog;
import com.nettom.ace.ucmdb.domain.repository.cr.CrLogRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CrLogService extends UcmdbGenericEntityService<CrLog, String, CrLogRepository>{
	public CrLog findByCrId(String crId) {
		return getRepository().findByCrId(crId).orElse(null);
	}
	public void saveCrLog(CrLog crLog) {
		getRepository().save(crLog);
	}
}
