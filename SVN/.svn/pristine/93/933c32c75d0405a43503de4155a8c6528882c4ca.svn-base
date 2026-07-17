package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.repository.view.InvServiceAccountRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvServiceAccountService extends UcmdbGenericEntityService<InvServiceAccount, String, InvServiceAccountRepository> {
	
	
	public InvServiceAccount findServiceAccountByNeIdAndNeTypeAndVersionId(String neId, PossibleNodeType nodeType, String versionId) {
		return getRepository().findServiceAccountByNeIdAndNeTypeAndVersionId(neId, nodeType, versionId);
	}
	
	@Override
	@Transactional
	public InvServiceAccount save(InvServiceAccount entity){
			UcmdbServiceProvider.getInstance().getServiceAccountService().saveServiceAccount(entity);
		return entity;
	}
}
