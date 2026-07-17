package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.mpls.MplsExplicitPath;
import com.nettom.ace.ucmdb.domain.repository.version.MplsExplicitPathRepository;

@Service
public class MplsExplicitPathService extends UcmdbGenericEntityService<MplsExplicitPath, String,MplsExplicitPathRepository>{

	public List<MplsExplicitPath> findByMplsConfigurationIdAndId(String mplsConfigurationI, String id) {
		return getRepository().findByMplsConfigurationIdAndId(mplsConfigurationI,id);
	}

}
