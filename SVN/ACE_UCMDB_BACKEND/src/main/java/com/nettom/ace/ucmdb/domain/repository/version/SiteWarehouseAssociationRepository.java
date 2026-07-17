package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.SiteWarehouseAssociation;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface SiteWarehouseAssociationRepository extends UcmdbAbstractEntityRepository<SiteWarehouseAssociation, String>{
	public List<SiteWarehouseAssociation> findAllBySiteObjectIdAndVersionId(String siteObjectId,String versionId);
}

