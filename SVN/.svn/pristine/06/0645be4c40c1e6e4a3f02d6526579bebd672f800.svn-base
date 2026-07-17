package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.repository.view.InvBoardRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvBoardService extends UcmdbGenericEntityService<InvBoard, String, InvBoardRepository> {
	
	public String findByVersionIdAndNodeIdAndNodeIndex(String versionId, String nodeId, String nodeIndex) {
		return getRepository().findByVersionIdAndNodeIdAndNodeIndex(versionId, nodeId, nodeIndex);
	}
	
	public InvBoard findByIdAndVersionId(String boardId, String versionId) {
		return getRepository().findByIdAndVersionId(boardId, versionId);
	}
	
	
	public InvBoard findByNodeIndexAndObjectIdAndVersionId(String indexOnSlot, String objectId, String versionId) {
		return getRepository().findByNodeIndexAndObjectIdAndVersionId(indexOnSlot,objectId,versionId);
	}
	
	public InvBoard findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId,versionId);
	}
}
