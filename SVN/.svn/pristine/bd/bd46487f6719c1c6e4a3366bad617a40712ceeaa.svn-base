package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.LevelXLink;
import com.nettom.ace.ucmdb.domain.model.network.QLevelXLink;
import com.nettom.ace.ucmdb.domain.repository.version.LevelXLinkRepository;
@Service
public class LevelXLinkService extends UcmdbGenericEntityService<LevelXLink, String,LevelXLinkRepository>{

	public void deleteLxLink(String siteId, String versionId) {


		List<LevelXLink> lxLinkList = findAnyMatching(QLevelXLink.levelXLink.versionId.eq(versionId).and(
				QLevelXLink.levelXLink.site1id.eq(siteId).or(QLevelXLink.levelXLink.site1id.eq(siteId))));

		getRepository().deleteAll(lxLinkList);

	}

}
