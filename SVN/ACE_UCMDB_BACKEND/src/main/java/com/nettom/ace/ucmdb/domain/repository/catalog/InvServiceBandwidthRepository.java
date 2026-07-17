package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.QInvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.catalog.InvServiceBandwidth;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;
import com.querydsl.core.types.dsl.BooleanExpression;

public interface InvServiceBandwidthRepository  extends UcmdbAbstractEntityRepository<InvServiceBandwidth, String>{
	
	default boolean existsByBwNameAndNotId(String bwName, String id) {
	        QInvServiceBandwidth InvServiceBandwidth = QInvServiceBandwidth.invServiceBandwidth;

	        BooleanExpression predicate = InvServiceBandwidth.bwName.equalsIgnoreCase(bwName)
	                .and(InvServiceBandwidth.id.ne(id));

	        return exists(predicate);
	    }
}
