package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvAccessListRecord;
import com.nettom.ace.ucmdb.domain.repository.view.InvAccessListRecordRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvAccessListRecordService
		extends UcmdbGenericEntityService<InvAccessListRecord, String, InvAccessListRecordRepository> {

	public void deleteAccessList(String id, boolean forceDelete, String versionId) throws UcmdbException, UcmdbWarning {
		UcmdbServiceProvider.getInstance().getAccessListService().deleteAccessList(id, forceDelete, versionId);
	}
	
	public List<InvAccessListRecord> findByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNodeIdAndVersionId(nodeId, versionId);
	}

	@Override
	public InvAccessListRecord save(InvAccessListRecord entity) {
		try {
			if (entity.getdType().equals("IpStandardAccessList"))
				UcmdbServiceProvider.getInstance().getAccessListService().saveStandardAccessLists(entity);
			else if (entity.getdType().equals("IpExtendedAccessList"))
				UcmdbServiceProvider.getInstance().getExtendedAccessListService().saveExtendedAccessLists(entity);
		} catch (UcmdbException e) {
			getLogger().error("Errr : ", e);
			e.printStackTrace();
		} catch (UcmdbWarning e) {
			e.printStackTrace();
		}
		return entity;
	}
}
