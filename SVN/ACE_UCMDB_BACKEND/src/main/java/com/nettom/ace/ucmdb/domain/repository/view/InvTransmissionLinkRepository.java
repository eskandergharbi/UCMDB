package com.nettom.ace.ucmdb.domain.repository.view;

import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvTransmissionLinkRepository extends UcmdbAbstractEntityRepository<InvTransmissionLink, String>{
	InvTransmissionLink findByObjectIdAndVersionId(String objectId,String versionId);
	InvTransmissionLink findByVersionIdAndId(String versionId,String trLinkId);
	InvTransmissionLink findByNameAndVersionId(String name,String versionId);
}
