package com.nettom.ace.ucmdb.domain.service.network.threeg;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRegistrationArea;
import com.nettom.ace.ucmdb.domain.repository.network.threeg.InvRegistrationAreaRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvRegistrationAreaService extends UcmdbGenericEntityService<InvRegistrationArea, String, InvRegistrationAreaRepository> {
	
	public InvRegistrationArea findByObjectIdAndVersionId(String editedelementId, String selectedVersionId) {
		return getRepository().findByObjectIdAndVersionId(editedelementId, selectedVersionId).orElse(null);
	}

	@Override
	@Transactional
	public InvRegistrationArea save(InvRegistrationArea entity) {
		try {
			UcmdbServiceProvider.getInstance().getRegistrationAreaService().saveRegistrationArea(entity);
		} catch (UcmdbException e) {
			 getLogger().error("Errr : ",e);
		}
		return entity;
	}

	@Transactional
	public void deleteUra(String lacId, String versionId) throws UcmdbException {
		UcmdbServiceProvider.getInstance().getRegistrationAreaService().deleteUra(lacId, versionId);
	}
}
