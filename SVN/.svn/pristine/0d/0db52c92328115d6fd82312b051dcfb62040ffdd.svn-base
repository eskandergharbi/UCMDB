package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
import com.nettom.ace.ucmdb.domain.repository.view.InvRoutingAreaRepository;
import com.nettom.ace.ucmdb.domain.service.GsmRoutingAreaService;
import com.nettom.ace.ucmdb.domain.service.ThreeGRoutingAreaService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvRoutingAreaService extends UcmdbGenericEntityService<InvRoutingArea, String, InvRoutingAreaRepository> {

	@Autowired
	private GsmRoutingAreaService gsmRoutingAreaService;
	@Autowired
	private ThreeGRoutingAreaService threeGRoutingAreaService;

	public InvRoutingArea findThreeGByObjectIdAndVersionId(String editedelementId, String selectedVersionId) {
		return getRepository().findByObjectIdAndVersionIdAndDType(editedelementId, selectedVersionId,
				"ThreeGRoutingArea");
	}

	public InvRoutingArea findTwoGByObjectIdAndVersionId(String editedelementId, String selectedVersionId) {
		return getRepository().findByObjectIdAndVersionIdAndDType(editedelementId, selectedVersionId, "GsmRoutingArea");
	}

	@Transactional
	public void deleteGsmRoutingArea(String lacId, String versionId) throws UcmdbException {
		gsmRoutingAreaService.delete(lacId, versionId);
	}

	@Transactional
	public void deleteThreeGRoutingArea(String lacId, String versionId) throws UcmdbException {
		threeGRoutingAreaService.delete(lacId, versionId);
	}
}