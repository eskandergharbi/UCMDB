package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeB;

@Repository
public interface ENodeBRepository extends NetworkElementRepository<ENodeB, String> {
	Optional<ENodeB> findByIdAndVersionId(String id, String versionId);
}
