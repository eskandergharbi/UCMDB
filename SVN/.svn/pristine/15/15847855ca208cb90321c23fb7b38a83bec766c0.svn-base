package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.domain.repository.view.InvMiscTrafficRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.network.MiscTrafficService;

@Service
public class InvMiscTrafficService extends UcmdbGenericEntityService<InvMiscTraffic, String, InvMiscTrafficRepository> {
	
	@Autowired
	private MiscTrafficService miscTrafficService;
	@Override
	public void delete(InvMiscTraffic invMiscTraffic) {
		try {
			miscTrafficService.deleteMiscTraffic(invMiscTraffic);
		}catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	public InvMiscTraffic findByObjectIdAndVersionId(String editedelementId, String selectedVersionId) {

		return getRepository().findByObjectIdAndVersionId(editedelementId,selectedVersionId);
	}
}
