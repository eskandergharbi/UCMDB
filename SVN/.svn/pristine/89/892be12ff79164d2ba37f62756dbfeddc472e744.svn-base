package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.network.ServiceTrail;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ServiceTrailRepository extends UcmdbAbstractEntityRepository<ServiceTrail, String>{

	List<ServiceTrail> getServiceTrailsByIdAndVersionId(String id, String versionId);
	
		 @Query("select  DISTINCT sub.subscribreNumber FROM ServiceTrail trail JOIN ServiceTrailHop hop ON hop.serviceTrailId = trail.id JOIN Subscriber sub ON sub.id = trail.subscriber  JOIN NetStatus status ON status.id = sub.status WHERE hop.ospConnectionId = :connectionId   AND LOWER(status.name) IN (:status1, :status2)  AND trail.versionId = :versionId AND sub.subscribreNumber <> :subNo")
		List<String> findActiveOrPendingSubscribersByConnectionAndVersion(
		        @Param("connectionId") String connectionId,
		        @Param("versionId") String versionId,
		        @Param("subNo") String subNo,
		        @Param("status1") String status1,
		        @Param("status2") String status2
		);


}
