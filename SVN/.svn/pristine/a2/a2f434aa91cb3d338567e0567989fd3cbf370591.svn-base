package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface LambdaRouteRepository extends UcmdbAbstractEntityRepository<LambdaRoute, String>{

	List<LambdaRoute> findByStartNodeIdAndEndNodeIdAndVersionId(String startNodeId, String endNodeId, String versionId);

	Optional<LambdaRoute> findByIdAndVersionId(String id, String versionId);

    boolean existsByNameAndVersionIdAndIdNot(String name, String versionId, String id);
}
