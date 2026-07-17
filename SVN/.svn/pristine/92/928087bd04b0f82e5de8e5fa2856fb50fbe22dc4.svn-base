package com.nettom.ace.ucmdb.domain.service.view;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeCabinet;
import com.nettom.ace.ucmdb.domain.repository.view.InvNodeCabinetRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Projections;

@Service
public class InvNodeCabinetService extends UcmdbGenericEntityService<InvNodeCabinet, String, InvNodeCabinetRepository> {

	@Autowired
	InvNodeCabinetRepository invNodeCabinetRepository;

	public InvNodeCabinetRepository getRepository() {
		return invNodeCabinetRepository;
	}

	public List<InvNodeCabinet> findListOfNodeCabinetsByCabinetTypeId(String version, String nodeObjectId) {

		List<InvNodeCabinet> list = getRepository().findByVersionIdAndObjectId(version, nodeObjectId);

		return list;
	}

	public Map<Integer, InvNodeCabinet> findByCabinetTypeId(String version, String nodeObjectId) {

		Map<Integer, InvNodeCabinet> nodeCabinets = new HashMap<Integer, InvNodeCabinet>();
//		List<InvNodeCabinet> list = getRepository().findByVersionIdAndObjectId(version, nodeObjectId);
		InvNodeCabinetService invNodeCabinetService = UcmdbServiceProvider.getInstance().getInvNodeCabinetService();
		QInvNodeCabinet invNodeCabinet = QInvNodeCabinet.invNodeCabinet;
		List<InvNodeCabinet> list = invNodeCabinetService.findAnyMatching(
				Projections.constructor(InvNodeCabinet.class,invNodeCabinet.id, invNodeCabinet.cabinetTypeId,
						invNodeCabinet.cabinetTypeCode, invNodeCabinet.numberRu, invNodeCabinet.height,
						invNodeCabinet.width, invNodeCabinet.versionId, invNodeCabinet.objectId,
						invNodeCabinet.nodeIndex, invNodeCabinet.nodeName, invNodeCabinet.typeCategory,
						invNodeCabinet.nodeType),

				invNodeCabinet.versionId.eq(version), invNodeCabinet.objectId.eq(nodeObjectId));

		if (list.isEmpty()) {
			return null;
		}
		for (InvNodeCabinet cabinet : list) {
			nodeCabinets.put(cabinet.getCabinetIndex(), cabinet);
		}

		return nodeCabinets;
	}
	
	public InvNodeCabinet findByObjectIdAndVersionId(String objectId,String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId,versionId);
	}
}
