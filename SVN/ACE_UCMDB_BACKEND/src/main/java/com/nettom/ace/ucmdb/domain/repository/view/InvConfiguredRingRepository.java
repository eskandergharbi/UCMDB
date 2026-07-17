package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvConfiguredRing;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvConfiguredRingRepository extends UcmdbAbstractEntityRepository<InvConfiguredRing, String>{

	@Query("SELECT CR from ConfiguredRing CR , ConfiguredRingNeRelation CRR WHERE CR.id=CRR.configuredRing AND CRR.neId=:neId AND CRR.neType= :nodeType AND CRR.versionId= :versionId")
	InvConfiguredRing findConfiguredRingByNeIdAndNeTypeAndVersionId(@Param("neId") String neId,@Param("nodeType") PossibleNodeType nodeType,@Param("versionId") String versionId);

	Optional<InvConfiguredRing> findByRingIdAndVersionId(String ringId, String versionId);
}
