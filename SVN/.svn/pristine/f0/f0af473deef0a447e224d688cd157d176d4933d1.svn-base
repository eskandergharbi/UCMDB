package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Collection;

import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvIPDataRepository extends UcmdbAbstractEntityRepository<InvIPData, String> {

	InvIPData findByIpAddressAndVersionId(String ipAddress, String versionId);
	
//	String findByIpAndVersion(String ipAddress, String versionId);

	Collection<InvIPData> findByNodeId(String nodeId);

	Collection<InvIPData> findByNodeIdAndVersionId(String nodeId, String versionId);

}
