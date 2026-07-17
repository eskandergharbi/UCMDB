package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.hibernate.AntennaOnSite;
import com.nettom.ace.ucmdb.domain.model.hibernate.QAntennaOnSite;
import com.nettom.ace.ucmdb.domain.repository.network.AntennaOnSiteRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class AntennaOnSiteService extends UcmdbGenericEntityService<AntennaOnSite, String, AntennaOnSiteRepository>{

	public AntennaOnSite getAntennaOnSite(String versionId, String elementId) {
		return findAnyMatching(QAntennaOnSite.antennaOnSite.versionId.eq(versionId).and(QAntennaOnSite.antennaOnSite.id.eq(elementId)))
				.stream()
				.findFirst()
				.orElse(null);
	}

}
