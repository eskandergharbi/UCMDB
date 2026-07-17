package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvServiceArea;
import com.nettom.ace.ucmdb.domain.repository.view.InvServiceAreaRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvServiceAreaService extends UcmdbGenericEntityService<InvServiceArea, String, InvServiceAreaRepository> {

	public InvServiceArea findByObjectIdAndVersionId(String editedelementId, String selectedVersionId) {
		return getRepository().findByObjectIdAndVersionId(editedelementId, selectedVersionId).orElse(null);
	}

	@Override
	@Transactional
	public InvServiceArea save(InvServiceArea entity) {
		try {
			UcmdbServiceProvider.getInstance().getServiceAreaService().saveServiceArea(entity);
		} catch (UcmdbException e) {
			 getLogger().error("Errr : ",e);
		}
		return entity;
	}

	@Transactional
	public void deleteSac(String lacId, String versionId) throws UcmdbException {
		UcmdbServiceProvider.getInstance().getServiceAreaService().deleteSac(lacId, versionId);
	}
}
