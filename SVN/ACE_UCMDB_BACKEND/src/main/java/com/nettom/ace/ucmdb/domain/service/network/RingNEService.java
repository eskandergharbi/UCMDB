package com.nettom.ace.ucmdb.domain.service.network;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.QRingNE;
import com.nettom.ace.ucmdb.domain.model.network.RingNE;
import com.nettom.ace.ucmdb.domain.model.network.RingNE.RingNeRole;
import com.nettom.ace.ucmdb.domain.repository.network.RingNERepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class RingNEService extends UcmdbGenericEntityService<RingNE, String, RingNERepository> {

	public boolean hasBackUpNE(String configuredId) {
		List<RingNE> lst = findAnyMatching(QRingNE.ringNE.neId.eq(configuredId));

		if (lst == null || lst.size() == 0)
			return false;

		for (RingNE ringNe : lst)
			if (RingNeRole.Backup.equals(ringNe.getNeRole()))
				return true;

		return false;
	}

	public boolean hasMasterNE(String configuredId) {
		List<RingNE> lst = findAnyMatching(QRingNE.ringNE.neId.eq(configuredId));
		
		if (lst == null || lst.size() == 0)
			return false;
		
		for (RingNE ringNe : lst)
			if (RingNeRole.Master.equals(ringNe.getNeRole()))
				return true;
		
		return false;
	}
}