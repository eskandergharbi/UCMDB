package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;

public interface NodeBRepository extends NetworkElementRepository<NodeB, String> {

	List<NodeB> findByOldRncAndVersionId(String oldRnc, String versionId);

	Optional<NodeB> findByIdAndVersionId(String id, String versionId);

	List<NodeB> findByVersionIdAndSite(String versionId, String siteId);

}
