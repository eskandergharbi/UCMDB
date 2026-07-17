package com.nettom.ace.ucmdb.domain.repository.dwdm.lambda;

import java.util.List;

import java.util.Optional;
import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface LambdaServiceRepository extends UcmdbAbstractEntityRepository<LambdaService, String>{

	List<LambdaService> findByVersionId(String versionId);

	LambdaService findFirstByDroppedService(String id);

    Optional<LambdaService> findByIdAndVersionId(String id, String versionId);
}
