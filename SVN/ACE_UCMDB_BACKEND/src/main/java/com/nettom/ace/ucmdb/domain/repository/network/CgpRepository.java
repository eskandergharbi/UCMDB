package com.nettom.ace.ucmdb.domain.repository.network;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.Cgp;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;

@Repository
public interface CgpRepository extends NetworkElementRepository<Cgp, String> {

}
