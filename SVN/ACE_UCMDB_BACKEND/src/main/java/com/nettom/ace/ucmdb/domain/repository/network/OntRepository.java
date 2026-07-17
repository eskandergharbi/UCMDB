package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.ONT;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;

@Repository
public interface OntRepository extends NetworkElementRepository<ONT, String> {
	List<ONT> findFoCableByVersionId(String versionId);
}