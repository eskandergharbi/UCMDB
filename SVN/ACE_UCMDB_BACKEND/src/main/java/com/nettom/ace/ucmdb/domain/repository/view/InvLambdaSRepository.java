package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaService;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvLambdaSRepository extends UcmdbAbstractEntityRepository<InvLambdaService, String>{
	Optional<InvLambdaService> findByNameAndVersionId(String versionId,String elementId);
}
