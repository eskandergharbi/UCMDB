package com.nettom.ace.ucmdb.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.Command;

public interface CommandRepository extends UcmdbAbstractEntityRepository<Command, String>{

	@Query("select c from Command c " + "where lower(c.displayName) like lower(concat('%', :searchTerm, '%')) ")
	public List<Command> search(@Param("searchTerm") String searchTerm);
	

}
