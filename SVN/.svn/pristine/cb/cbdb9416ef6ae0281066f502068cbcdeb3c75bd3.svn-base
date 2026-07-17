package com.nettom.ace.ucmdb.domain.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.common.subscriber.FixedLineDataServiceProfile;

public interface FixedLineDataServiceProfileRepository
		extends UcmdbAbstractEntityRepository<FixedLineDataServiceProfile, String> {

	@Query("Select p from FixedLineDataServiceProfile p where CONCAT(p.profileType, CASE WHEN p.downstreamMaximumRate IS NOT NULL THEN CAST(p.downstreamMaximumRate AS string) WHEN p.cirUnlimited = true THEN 'CIR_UNLIMITED' ELSE '' END, CASE WHEN p.downstreamMinimumRate IS NOT NULL THEN CAST(p.downstreamMinimumRate AS string)WHEN p.cbsUnlimited = true THEN 'CBS_UNLIMITED' ELSE '' END,CASE WHEN p.upstreamMaximumRate IS NOT NULL THEN CAST(p.upstreamMaximumRate AS string)WHEN p.pirUnlimited = true THEN 'PIR_UNLIMITED' ELSE '' END,CASE WHEN p.upstreamMinimumRate IS NOT NULL THEN CAST(p.upstreamMinimumRate AS string)WHEN p.pbsUnlimited = true THEN 'PBS_UNLIMITED' ELSE '' END)=:key")
	FixedLineDataServiceProfile findByKey(@Param("key")String key);

}
