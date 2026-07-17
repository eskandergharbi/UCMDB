package com.nettom.ace.ucmdb.domain.repository.version;

import com.nettom.ace.ucmdb.domain.model.ipManagement.Ill;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface IllRepository extends UcmdbAbstractEntityRepository<Ill, String>{

	boolean existsByOmanTelIPAndIdNot(String ip , String id);
	boolean existsByCustomerIPAndIdNot(String customerIP , String id);
	boolean existsByAccountNumberAndIdNot(String accnb , String id);
	
}
