package com.nettom.ace.ucmdb.domain.service.view;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTrackingArea;
import com.nettom.ace.ucmdb.domain.repository.view.InvTrackingAreaRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.network.TrackingAreaService;

@Service
public class InvTrackingAreaService extends UcmdbGenericEntityService<InvTrackingArea, String, InvTrackingAreaRepository> {
	
	@Autowired
	private TrackingAreaService trackingAreaService;
	
	public InvTrackingAreaService(InvTrackingAreaRepository catalogItemRepo) {
		super.getRepository();
	}
	
	public InvTrackingArea findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId);
	}

	public InvTrackingArea findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId);
	}

	public InvTrackingArea findByVersionIdAndElementId(String versionId, String elementId) {
		return getRepository().findByVersionIdAndId(versionId, elementId);
	}
	
	public InvTrackingArea findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}
	
	@Transactional
	public void deleteTrackingArea(String lacId, String versionId) throws UcmdbException {
		trackingAreaService.deleteTrackingArea(lacId, versionId);
	}

	@Override
	@Transactional
	public InvTrackingArea save(InvTrackingArea entity) {
		trackingAreaService.save(entity.toTrackingArea());
		return entity;
	}
	
	public Set<InvTrackingArea> findByVersionIdAndConnectedNode( String versionId,String nodeId,PossibleNodeType nodeType){
		return getRepository().findByVersionIdAndConnectedNode(versionId, nodeId, nodeType).stream().collect(Collectors.toSet());
	}
	
	public List<InvTrackingArea> findByVersionId(String versionId){
		return findAnyMatching(QInvTrackingArea.invTrackingArea.versionId.eq(versionId));
	}
}
