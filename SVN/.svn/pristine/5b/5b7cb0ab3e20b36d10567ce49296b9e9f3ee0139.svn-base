package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.ipprotocol.Vrf;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface VrfRepository extends UcmdbAbstractEntityRepository<Vrf, String>{

	List<Vrf> findByVersionIdAndId(String versionId, String id);

	Vrf findByNepInterfaceIdAndVersionIdAndId(String nepInterfaceId, String versionId, String id);
	
	Optional<Vrf> findByNepInterfaceIdAndVersionIdAndVpn(String nepInterfaceId, String versionId, String vpnId);
	
	Collection<Vrf> findByVersionIdAndNepInterfaceId(String versionId, String nepInterfaceId);
}
