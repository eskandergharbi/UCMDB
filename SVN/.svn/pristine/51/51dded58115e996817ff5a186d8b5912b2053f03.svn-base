package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NepStatusAttributeRepository extends UcmdbAbstractEntityRepository<NepStatusAttribute, String> {

	List<NepStatusAttribute> findByElementType(PointElementType elementType);

	List<NepStatusAttribute> findByElementTypeAndIsActiveAndNepStatusIsNotNull(PointElementType elementType,
			boolean isActive);

	boolean existsByNepStatus(String netStatusId);
	List<NepStatusAttribute> findByNepStatus(String netStatusId);
}
