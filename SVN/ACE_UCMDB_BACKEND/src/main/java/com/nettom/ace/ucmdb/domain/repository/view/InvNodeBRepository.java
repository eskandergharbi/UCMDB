package com.nettom.ace.ucmdb.domain.repository.view;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;

public interface InvNodeBRepository extends NetworkElementRepository<InvNodeB, String> {

	InvNodeB findByRoleContainerAndVersionId(String roleContainer, String versionId);

}
