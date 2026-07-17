package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRouteHop;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface  LambdaRouteHopRepository  extends UcmdbAbstractEntityRepository<LambdaRouteHop, String>{
	List<LambdaRouteHop> findByInterface1KeyAndInterface2Key(String interface1Key,String interface2Key);

	List<LambdaRouteHop> findByLambdaRouteId(String routeId);
}
