package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.DemarcationTypeView;
import com.nettom.ace.ucmdb.domain.repository.catalog.DemarcationTypeViewRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
@Service
public class DemarcationTypeViewService  extends UcmdbGenericEntityService<DemarcationTypeView, String, DemarcationTypeViewRepository> {

	public List<DemarcationTypeView> findByDType(String dtype) {
		return getRepository().findByDtype(dtype);
	}



}
