package com.nettom.ace.ucmdb.domain.repository.view;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvCustomerRepository extends UcmdbAbstractEntityRepository<InvCustomer,String>{

	@Query("SELECT C from InvCustomer C , CustomerNERelation CNR WHERE C.id=CNR.customer AND CNR.neId=:neId AND CNR.neType= :nodeType AND CNR.versionId= :versionId")
	InvCustomer findCustomerByNeIdAndNeTypeAndVersionId(@Param("neId") String neId,@Param("nodeType") PossibleNodeType nodeType,@Param("versionId") String versionId);

}
