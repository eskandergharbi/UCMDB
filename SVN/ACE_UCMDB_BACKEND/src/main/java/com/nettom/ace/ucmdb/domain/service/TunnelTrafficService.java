package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.logicalCircuit.QTunnelTraffic;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.TunnelTraffic;
import com.nettom.ace.ucmdb.domain.repository.version.TunnelTrafficRepository;

@Service
public class TunnelTrafficService extends UcmdbGenericEntityService<TunnelTraffic, String, TunnelTrafficRepository>{
	public List<TunnelTraffic> getTunnelTrafficByTunnelId(String tunnelId){
		return getJPAQueryFactory().selectFrom(QTunnelTraffic.tunnelTraffic)
				.where(QTunnelTraffic.tunnelTraffic.tunnelId.eq(tunnelId))
				.fetch();
	}
}
