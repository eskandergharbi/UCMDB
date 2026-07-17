package com.nettom.ace.ucmdb.domain.repository.catalog;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.catalog.SitePriority;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;


@Repository
public interface SitePriorityRepository extends UcmdbAbstractEntityRepository<SitePriority, String>{

	SitePriority findByName(String name);

}

