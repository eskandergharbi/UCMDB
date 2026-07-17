package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.logical.PointCode;
import com.nettom.ace.ucmdb.domain.model.network.logical.RanInterfaceParticipant;
import com.nettom.ace.ucmdb.domain.model.network.logical.RanLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.network.logical.RanLogicalInterfacePort;
import com.nettom.ace.ucmdb.domain.repository.version.RanLogicalInterfaceRepository;

@Service
public class RanLogicalInterfaceService extends UcmdbGenericEntityService<RanLogicalInterface, String, RanLogicalInterfaceRepository> {

	@Autowired
	private RanInterfaceParticipantService ranInterfaceParticipantService;
	@Autowired
	private RanLogicalInterfacePortService ranLogicalInterfacePortService;
	@Autowired
	private PointCodeService pointCodeService;


	List<RanLogicalInterface> findByParticipants(String nodeId, PossibleNodeType nodeType, String versionId){
		return getRepository().findByParticipants(nodeId, nodeType, versionId);
	}

	@Transactional
	public void deleteConnectedInterfaces(String nodeId,String versionId,PossibleNodeType nodeType) throws UcmdbException
	{
		//delete connected interfaces on node level
		List<RanLogicalInterface> logicalInterfaces = findByParticipants(nodeId,nodeType,versionId);

		for(RanLogicalInterface logicalInterface : logicalInterfaces)
		{
			try {
				deleteRanLogicalInterface(logicalInterface.getId(), versionId);
			} catch (Exception msg) {
				getLogger().error(msg.getMessage());
			}
		}
	}

	@Transactional
	public void deleteRanLogicalInterface(String ranInterface, String versionId) throws UcmdbException {
		List<RanInterfaceParticipant> ranInterfaceParticipants = new ArrayList<RanInterfaceParticipant>();
		RanLogicalInterface ranLogicalInterface = loadById(ranInterface);
		if(ranLogicalInterface != null) {
			ranInterfaceParticipants = ranInterfaceParticipantService.findByInterfaceRef(ranInterface);
			for (RanInterfaceParticipant participant : ranInterfaceParticipants) {

				// physical and virtual ports
				List<RanLogicalInterfacePort> ports = ranLogicalInterfacePortService.findByParticipant(participant.getId());
				if (ports != null) {
					for (RanLogicalInterfacePort port : ports) {
						ranLogicalInterfacePortService.delete(port);
					}
				}

				List<PointCode> pointCodes = pointCodeService.findByParticipant(participant.getId());
				if (pointCodes != null) {
					for (PointCode pointCode : pointCodes) {
						pointCodeService.delete(pointCode);
					}
				}
				/*
				 * RanNEBean obj = versionService.getRanObject(versionId,
				 * participant.getInstanceId()); if (obj != null)
				 * obj.getRanLogicalInterfaces().remove(ranInterface.getID_NPT());
				 */

				ranInterfaceParticipantService.delete(participant);
			}

		}
		deleteById(ranInterface);

	}

}
