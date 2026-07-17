package com.nettom.ace.ucmdb.domain.service.network;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLinkVcCfg;
import com.nettom.ace.ucmdb.domain.model.network.VCNodeEntry;
import com.nettom.ace.ucmdb.domain.repository.network.TransmissionLinkVcCfgRepository;
import com.nettom.ace.ucmdb.domain.service.FollowedEntityService;

@Service
public class TransmissionLinkVcCfgService extends FollowedEntityService<TransmissionLinkVcCfg, String, TransmissionLinkVcCfgRepository> {
	public List<TransmissionLinkVcCfg> findByTrLinkId(String trLinkId) {
		return getRepository().findByTrLinkId(trLinkId);
	}

	@ToBeImplemented(by = "Nouha", comment = "")
	public void clearVcNodeForTrLink(TransmissionLink trlink) {
//		if (trlink != null) {
//			if (trlink.getVcNodeMap().size() > 0) { //sql query 
//				List<TransmissionLinkVcCfg> trVcList = new ArrayList<TransmissionLinkVcCfg>();
//				TransmissionLinkVcCfg vc = new TransmissionLinkVcCfg();
//				vc.setId(getIdStatic());
//				vc.setTrLinkId(trlink.getLinkId());
//				vc.setIndex(0);
//				vc.setLevel(0);
//				vc.setName(trlink.getNptName());
//				trVcList.add(vc);
//				saveAll(trVcList);
//			}
//		}
	}
	
	@ToBeImplemented(by = "Nouha",comment = "qd on va traviller a TrafficUnit model")
	public Map<String, ?> getNodesAddressAndVcMapping(String versionId) {
		/*
		 * equiv to 2541 class: VcCfgServiceImpl
	public Map<String, TrafficNodeInfo> getNodesAddressAndVcMapping(String versionId) {
	
		 * 
		 */
		return new HashMap<>();
	}

	public void autoUpdateVcCfg(String id_NPT, Map<String, ?> nodesAddresses, String versionId) {
		// TODO Auto-generated method stub

	}
	
	public Map<String, VCNodeEntry> getVcNodeMap(String trLinkId) {
			List<TransmissionLinkVcCfg> tls = getRepository().findByTrLinkId(trLinkId);
			
			Map<String, VCNodeEntry> map = new HashMap<String, VCNodeEntry>();
			for (TransmissionLinkVcCfg o: tls) {
				map.put(o.getIndex() + "_" + o.getTrLinkId(),
				        new VCNodeEntry(o.getIndex(), o.getLevel(), o.getName(), o.getTrafficSource(), o.getTrLinkId(), o.getStatus() == null ? 0 : o.getStatus()));
			}
			
			return map;
	}
	
}
