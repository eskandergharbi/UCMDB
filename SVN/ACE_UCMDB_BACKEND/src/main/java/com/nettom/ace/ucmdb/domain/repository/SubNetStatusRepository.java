package com.nettom.ace.ucmdb.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.SubNetStatus;

public interface SubNetStatusRepository extends UcmdbAbstractEntityRepository<SubNetStatus, String>{
	@Query("select sub from SubNetStatus sub INNER JOIN StatusAttributeSubNetStatusRelation statusAtt ON sub.id=statusAtt.subNetStatusId where statusAtt.nepStatusAttributeId=:nepStatusAttributeId order by name")
	List<SubNetStatus> findAllSubNetStatusByNepStatusAttribute(@Param("nepStatusAttributeId") String nepStatusAttributeId);

	SubNetStatus findSubNetStatusByName(String name);
}
