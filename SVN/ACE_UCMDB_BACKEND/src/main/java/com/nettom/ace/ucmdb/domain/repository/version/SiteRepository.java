package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.network.Site;

public interface SiteRepository extends NetworkElementRepository<Site, String> {

	List<Site> findByParentHubSiteIDAndVersionId(String parentHubSiteId, String versionId);

	Site findByIdAndVersionId(String id, String versionId);

	List<Site> findByExchangeCodeAndVersionId(String exchangeCode, String versionId);
	
	 Site findSiteByNameAndVersionId(String siteName, String versionId);
	 
	 Site findSiteByObjectIdAndVersionId(String objectId, String versionId);

	List<Site> findByVersionIdAndObjectIdIn(String versionId, Set<String> objectIds);

	Collection<Site> findByVersionIdAndNameIn(String versionId, Set<String> names);

	List<Site> findByNameAndObjectIdAndVersionId(String versionId, String siteName, String objectId);

	Site findByObjectId(String objectId);
	
	Collection<Site> findAllByVersionId(String versionId);
}
