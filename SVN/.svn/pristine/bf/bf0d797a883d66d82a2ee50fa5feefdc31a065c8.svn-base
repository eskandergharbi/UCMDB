package com.nettom.ace.ucmdb.domain.repository.version;

import com.nettom.ace.ucmdb.domain.model.ipManagement.PublicIpPrefix;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface PublicIpPrefixRepository extends UcmdbAbstractEntityRepository<PublicIpPrefix, String> {

	boolean existsByIpAndIdNot(String ip, String id);

	boolean existsByProposalPrefixAndIdNot(String proposalPrefix, String id);

	boolean existsByDetailPrefixAndIdNot(String detailPrefix, String id);
}
