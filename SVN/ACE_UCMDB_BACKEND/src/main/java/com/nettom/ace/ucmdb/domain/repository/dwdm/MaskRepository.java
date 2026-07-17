package com.nettom.ace.ucmdb.domain.repository.dwdm;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.dwdm.Mask;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;

@Repository
public interface MaskRepository extends NetworkElementRepository<Mask, String> {
	
}
