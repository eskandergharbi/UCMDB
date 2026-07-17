package com.nettom.ace.ucmdb.domain.repository.version;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.threeg.AtmSwitch;

@Repository
public interface AtmSwitcheRepository extends NetworkElementRepository<AtmSwitch, String> {

}
