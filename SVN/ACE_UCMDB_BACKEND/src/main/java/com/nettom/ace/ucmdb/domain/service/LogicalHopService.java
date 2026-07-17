package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalHop;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.QLogicalHop;
import com.nettom.ace.ucmdb.domain.repository.version.LogicalHopRepository;

@Service
public class LogicalHopService extends UcmdbGenericEntityService<LogicalHop, String, LogicalHopRepository> {

	public List<LogicalHop> findByLogicalCircuitId(String id) {
		return getJPAQueryFactory().selectFrom(QLogicalHop.logicalHop)
				.where(QLogicalHop.logicalHop.logicalCircuitId.eq(id)).fetch();
	}

}
