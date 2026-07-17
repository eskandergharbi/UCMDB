package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.QBGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.repository.version.BGPRoutingProtocolRepository;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;

@Service
public class BGPRoutingProtocolService
		extends UcmdbGenericEntityService<BGPRoutingProtocol, String, BGPRoutingProtocolRepository> {

	@Autowired
	private VpnV4FamilyService vpnV4FamilyService;
	@Autowired
	private VPNFamilyService vpnFamilyService;
	@Autowired
	private VplsAttributesFamilyService vplsAttributesFamilyService;
	@Autowired
	private L2VPNFamilyService l2vpnFamilyService;
	@Autowired
	private UnicastAttributesFamilyService unicastAttributesFamilyService;
	@Autowired
	private MulticastFamilyService multicastFamilyService;
	
	public BGPRoutingProtocol findByRouterIdAndVersionId(String routerId, String versionId) {
		return getRepository().findByRouterIdAndVersionId(routerId, versionId);
	}

	public BGPRoutingProtocol findByNodeIdAndVersionId(String nodeId, String versionId) {
//		return getRepository().findByNodeIdAndVersionId(nodeId,versionId);
		return findAnyMatching(QBGPRoutingProtocol.bGPRoutingProtocol.nodeId.eq(nodeId)
				.and(QBGPRoutingProtocol.bGPRoutingProtocol.versionId.eq(versionId))).stream().findFirst().orElse(null);
	}

	@Transactional
	public void deleteBgpProtocol(String bgpProtocolId) {
		if (bgpProtocolId == null)
			return;
		
		BGPRoutingProtocol protocolToDelete = loadById(bgpProtocolId);
		if (protocolToDelete == null)
			return;
		
		String bgpIdToDelete = protocolToDelete.getId();
		String versionId =  protocolToDelete.getVersionId();

		// delete vpnV4 family related to the protocol
		vpnV4FamilyService.deleteByBgpIdAndVersionId(bgpIdToDelete, versionId);

		// delete the vpn family related to the protocol
		vpnFamilyService.deleteByBgpIdAndVersionId(bgpIdToDelete, versionId);
		
		// delete vpls attributes family related to the protocol
		vplsAttributesFamilyService.deleteByBgpIdAndVersionId(bgpIdToDelete, versionId);
		
		// delete l2vpn family related to the protocol
		l2vpnFamilyService.deleteByBgpIdAndVersionId(bgpIdToDelete, versionId);
		
		// delete unicast attributes family related to the protocol
		unicastAttributesFamilyService.deleteByBgpIdAndVersiondId(bgpIdToDelete, versionId);
		
		// delete multicast family related to protocol
		multicastFamilyService.deleteByBgpIdAndVersiondId(bgpIdToDelete, versionId);
		
		// note: bgp peer related to this protocol are auto deleted in db
		delete(protocolToDelete);
	}

	@Transactional
	public BGPRoutingProtocol saveBGPProtocol(BGPRoutingProtocol protocol) {
		BGPRoutingProtocol protocolToSave = null;
		if (protocol.getId() == null) {
			protocolToSave = protocol;
			protocolToSave.setId(getIdStatic());
		} else {
			protocolToSave = loadById(protocol.getId());
		}
		protocolToSave.setBgp(protocol.getBgp());
		protocolToSave.setGraceFullRestrat(protocol.getGraceFullRestrat());
		protocolToSave.setGroup(protocol.getGroup());
		protocolToSave.setVpnv4Family(protocol.getVpnv4Family());
		protocolToSave.setVpnFamily(protocol.getVpnFamily());
		protocolToSave.setVplsAttributesFamily(protocol.getVplsAttributesFamily());
		protocolToSave.setL2vpnFamily(protocol.getL2vpnFamily());
		protocolToSave.setUnicastFamily(protocol.getUnicastFamily());
		protocolToSave.setMulticastFamily(protocol.getMulticastFamily());
		protocolToSave.setRouterId(protocol.getRouterId());
		protocolToSave.setVersionId(protocol.getVersionId());
		protocolToSave.setCommandLine(protocol.getCommandLine());
		protocolToSave.setNodeType(protocol.getNodeType());

		protocolToSave.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());

		return getRepository().save(protocolToSave);
	}
}
