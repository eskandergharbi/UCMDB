package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IPRoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IpVrfRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface RoutingTableRecordRepository extends UcmdbAbstractEntityRepository<RoutingTableRecord, String>{
	
	@Query("SELECT r FROM IPRoutingTableRecord r WHERE r.nodeId = :nodeId AND r.versionid = :versionid " +
		       "AND r.destinationIP = :destinationIP " +
		       "AND r.mask = :mask " +
		       "AND r.nextHopIP = :nextHopIP")
		List<IPRoutingTableRecord> findIpRoutingTableDuplicateRecords(
		        @Param("nodeId") String nodeId, 
		        @Param("versionid") String versionid, 
		        @Param("destinationIP") String destinationIP, 
		        @Param("mask") String mask, 
		        @Param("nextHopIP") String nextHopIP);
	
	
	
	@Query("SELECT ipVrf FROM IpVrfRecord ipVrf WHERE ipVrf.nodeId = :nodeId AND ipVrf.versionid = :versionid " +
		       "AND ipVrf.destinationIP = :destinationIP " +
		       "AND ipVrf.mask = :mask " +
		       "AND ipVrf.nextHopIP = :nextHopIP " +
		       "AND ipVrf.vpnId = :vpnId")
		List<IpVrfRecord> findIpVrfDuplicateRecords(
		        @Param("nodeId") String nodeId, 
		        @Param("versionid") String versionid, 
		        @Param("destinationIP") String destinationIP, 
		        @Param("mask") String mask, 
		        @Param("nextHopIP") String nextHopIP,
		        @Param("vpnId") String vpnId);

	 List<RoutingTableRecord> findByVersionidAndNodeId(@Param("versionid") String versionid, @Param("nodeId") String nodeId);

	void deleteRoutingTableRecordsByNodeIdAndStatus(@Param("nodeId")String nodeId, @Param("status")DataStatus status);

	void deleteVrfRecordsByNodeIdAndStatus(@Param("nodeId")String nodeId, @Param("status")DataStatus status);


}
