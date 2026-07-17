package com.nettom.ace.ucmdb.domain.repository.network;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;

@Repository
public interface OdfRepository extends NetworkElementRepository<Odf, String> {

	Odf findByName(String lowerCase);

	Odf findByObjectId(String lowerCase);

}
