package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.slaconfiguration.InvSlaConfiguration;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvSlaConfigurationRepository extends UcmdbAbstractEntityRepository<InvSlaConfiguration,String>{

	@Query("SELECT SC from InvSlaConfiguration SC , SlaNERelation SR WHERE SC.id=SR.slaConfiguration AND SR.neId=:neId AND SR.neType= :nodeType AND SR.versionId= :versionId")
	InvSlaConfiguration findServiceAccountByNeIdAndNeTypeAndVersionId(@Param("neId") String neId,@Param("nodeType") PossibleNodeType nodeType,@Param("versionId") String versionId);

	List<InvSlaConfiguration> findByName(String name);
}
