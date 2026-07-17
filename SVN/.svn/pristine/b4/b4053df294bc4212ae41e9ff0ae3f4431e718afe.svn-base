package com.nettom.ace.ucmdb.domain.service.network.threeg;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.threeg.QSpusForRnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.SpusForRnc;
import com.nettom.ace.ucmdb.domain.repository.network.threeg.SpusForRncRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class SpusForRncService extends UcmdbGenericEntityService<SpusForRnc, String, SpusForRncRepository> {

	public SpusForRnc findByRncAndSlot(String rncId, String slot) {
		return getJPAQueryFactory().selectFrom(QSpusForRnc.spusForRnc)
				.where(QSpusForRnc.spusForRnc.rnc.eq(rncId)
						.and(QSpusForRnc.spusForRnc.slot.eq(slot))).fetchFirst();
	}

	public void save(Set<SpusForRnc> spusForRncList, String rncId) {
		if (rncId == null || spusForRncList == null) return;

		Set<String> ids = spusForRncList.stream().map(s -> s.getId()).collect(Collectors.toSet());
		
		List<SpusForRnc> oldSet = findAnyMatching(QSpusForRnc.spusForRnc.rnc.eq(rncId));

		for (SpusForRnc spu : oldSet) {
			if (!ids.contains(spu.getId()))
				getRepository().delete(spu);
		}
		
		
		for (SpusForRnc spu : spusForRncList) {
			if (spu.getId() == null)
				spu.setId(getIdStatic());
			spu.setRnc(rncId);
		
			save(spu);
		}
	}
	
}