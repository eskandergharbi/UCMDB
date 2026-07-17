package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvIPPrefixRecord;
import com.nettom.ace.ucmdb.domain.repository.view.InvIPPrefixRecordRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvIPPrefixRecordService extends UcmdbGenericEntityService<InvIPPrefixRecord, String, InvIPPrefixRecordRepository> {
	
	@Transactional
	public void deleteIpPrefixList(String id, boolean forceDelete, String versionId) throws UcmdbException, UcmdbWarning {
		UcmdbServiceProvider.getInstance().getIpPrefixListService().deleteIpPrefixList(id, forceDelete, versionId);
	}
	
	public InvIPPrefixRecord findByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNodeIdAndVersionId(nodeId, versionId).orElse(null);
	}

	@Override
	@Transactional
	public InvIPPrefixRecord save(InvIPPrefixRecord entity) {
		try {
			UcmdbServiceProvider.getInstance().getIpPrefixListService().saveIpPrefixList(entity);
		} catch (UcmdbException e) {
			getLogger().error("Errr : ", e);
		} catch (UcmdbWarning e) {
			e.printStackTrace();
		}
		return entity;
	}
}
