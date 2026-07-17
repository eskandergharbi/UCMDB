package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvVpnRepository extends UcmdbAbstractEntityRepository<InvVpn, String> {
	Optional<InvVpn> findByNameAndVersionId(String versionId,String elementId);
}
