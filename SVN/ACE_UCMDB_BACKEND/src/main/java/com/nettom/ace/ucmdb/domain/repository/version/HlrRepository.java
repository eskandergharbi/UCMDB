package com.nettom.ace.ucmdb.domain.repository.version;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.Hlr;

@Repository
public interface HlrRepository extends NetworkElementRepository<Hlr, String> {

}
