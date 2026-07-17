package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.mpls.MplsExplicitPath;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface MplsExplicitPathRepository extends UcmdbAbstractEntityRepository<MplsExplicitPath, String>{
	List<MplsExplicitPath> findByMplsConfigurationIdAndId(String mplsConfigurationI, String id);

}
