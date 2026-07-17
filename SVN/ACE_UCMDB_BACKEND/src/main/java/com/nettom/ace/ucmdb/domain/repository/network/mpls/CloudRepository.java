package com.nettom.ace.ucmdb.domain.repository.network.mpls;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.mpls.cloud.Cloud;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;

@Repository
public interface CloudRepository extends NetworkElementRepository<Cloud, String>{

}
