package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.domain.repository.view.InvLocationAreaRepository;
import com.nettom.ace.ucmdb.domain.service.GsmLocationAreaService;
import com.nettom.ace.ucmdb.domain.service.ThreeGLocationAreaService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvLocationAreaService
		extends UcmdbGenericEntityService<InvLocationArea, String, InvLocationAreaRepository> {

	public static final String GSM_LOCATION_AREA = "GsmLocationArea";
	public static final String THREEG_LOCATION_AREA = "ThreeGLocationArea";

	@Autowired
	private GsmLocationAreaService gsmLocationAreaService;
	@Autowired
	private ThreeGLocationAreaService threeGLocationAreaService;

	public InvLocationAreaService(InvLocationAreaRepository catalogItemRepo,
			GsmLocationAreaService gsmLocationAreaService) {
		super.getRepository();
		this.gsmLocationAreaService = gsmLocationAreaService;
	}

	public InvLocationArea findThreeGByObjectIdAndVersionId(String editedelementId, String selectedVersionId) {
		return getRepository().findByObjectIdAndVersionIdAndDType(editedelementId, selectedVersionId,
				THREEG_LOCATION_AREA);
	}

	public InvLocationArea findTwoGByObjectIdAndVersionId(String editedelementId, String selectedVersionId) {
		return getRepository().findByObjectIdAndVersionIdAndDType(editedelementId, selectedVersionId,
				GSM_LOCATION_AREA);
	}

	@Transactional
	public void deleteGsmLocationArea(String lacId, String versionId) throws UcmdbException {
		gsmLocationAreaService.delete(lacId, versionId);
	}

	@Transactional
	public void deleteThreeGLocationArea(String lacId, String versionId) throws UcmdbException {
		threeGLocationAreaService.delete(lacId, versionId);
	}

	@Override
	@Transactional
	public InvLocationArea save(InvLocationArea entity) {
		gsmLocationAreaService.save(entity.toGsmLocationArea());
		return entity;
	}

	public Set<InvLocationArea> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}
}
