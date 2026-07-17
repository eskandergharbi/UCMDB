package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutePolicy;
import com.nettom.ace.ucmdb.domain.repository.view.InvRoutePolicyRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvRoutePolicyService extends UcmdbGenericEntityService<InvRoutePolicy, String, InvRoutePolicyRepository> {

	public InvRoutePolicy findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}

	public void deleteRouteMap(String id, String versionId) throws UcmdbException, UcmdbWarning {
		UcmdbServiceProvider.getInstance().getRouteMapService().deleteRouteMaps(id, false, versionId);
	}

	@Override
	public InvRoutePolicy save(InvRoutePolicy entity) {
		try {
			UcmdbServiceProvider.getInstance().getRouteMapService().saveRouteMap(entity);
		} catch (UcmdbException e) {
			getLogger().error("Errr : ", e);
			e.printStackTrace();
		} catch (UcmdbWarning e) {
			e.printStackTrace();
		}
		return entity;
	}
}
