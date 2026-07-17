package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.PathMw;
import com.nettom.ace.ucmdb.domain.model.QPathMw;
import com.nettom.ace.ucmdb.domain.repository.PathMwRepository;

@Service
public class PathMwService extends UcmdbGenericEntityService<PathMw, String, PathMwRepository>{

	public boolean isMwConfigured(String pathId) {

		return countAnyMatching(QPathMw.pathMw.isMwConfigured.isTrue().and(QPathMw.pathMw.pathidx.eq(pathId)))>0;
	}

}
