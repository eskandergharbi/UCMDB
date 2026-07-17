package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.model.catalog.QBoardTypePort;
import com.nettom.ace.ucmdb.domain.model.catalog.QBtsType;
import com.nettom.ace.ucmdb.domain.repository.catalog.BtsTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class BtsTypeService extends UcmdbGenericEntityService<BtsType, String, BtsTypeRepository> {

	public BtsType findByRoleTypeContainer(String roleTypeContainer) {
		if (roleTypeContainer == null)
			return null;
		return getRepository().findByRoleTypeContainer(roleTypeContainer);
	}

	public long getMaxPortTypeNb(String boardType) {
 		return getJPAQueryFactory().select(QBoardTypePort.boardTypePort.portType)
 				.where(QBoardTypePort.boardTypePort.boardTypeId.eq(boardType)).groupBy(QBoardTypePort.boardTypePort.portType).fetchCount();
	}

	public BtsType findByName(String name) {
			return getJPAQueryFactory().selectFrom(QBtsType.btsType).where(QBtsType.btsType.name.equalsIgnoreCase(name)).fetchFirst();
	}

}
