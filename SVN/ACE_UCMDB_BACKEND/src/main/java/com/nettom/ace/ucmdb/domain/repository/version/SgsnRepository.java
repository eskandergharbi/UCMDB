package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.Sgsn;

@Repository
public interface SgsnRepository extends NetworkElementRepository<Sgsn, String> {

	List<Sgsn> findSgsnByVersionId(String versionId);

}
