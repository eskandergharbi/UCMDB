package com.nettom.ace.ucmdb.domain.repository.view;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.serviceaccount.InvServiceAccount;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;


public interface InvServiceAccountRepository extends UcmdbAbstractEntityRepository<InvServiceAccount, String>{

	@Query("SELECT SA from InvServiceAccount SA , ServiceAccountNeRelation SAN WHERE SA.id=SAN.serviceAccount AND SAN.neId=:neId AND SAN.neType= :nodeType AND SAN.versionId= :versionId")
	InvServiceAccount findServiceAccountByNeIdAndNeTypeAndVersionId(@Param("neId") String neId,@Param("nodeType") PossibleNodeType nodeType,@Param("versionId") String versionId);
}
