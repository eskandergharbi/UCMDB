package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;

@Repository
public interface InvSiteRepository extends NetworkElementRepository<InvSite, String> {

	List<InvSite> findByParentHubSiteIDAndVersionId(String parentHubSiteId, String versionId);

	List<InvSite> findAllByVersionId(String versionId);
	Optional<InvSite> findByIdAndVersionId(String id, String versionId);
}
