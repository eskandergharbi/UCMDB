package com.nettom.ace.ucmdb.domain.repository;

import org.springframework.data.repository.NoRepositoryBean;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;

@NoRepositoryBean
public interface UcmdbAbstractEntityRepository<E,ID> extends AbstractEntityRepository<E,ID>{

}
