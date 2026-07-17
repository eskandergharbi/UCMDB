package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.repository.view.InvPassiveCategoryRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvPassiveCategoryService extends UcmdbGenericEntityService<InvPassiveCategory, String, InvPassiveCategoryRepository> {

	public InvPassiveCategory findPassiveCategoryByNameAndVertexCategory(String name,CategoryType vertexCategory ) {
		return getRepository().findPassiveCategoryByNameAndVertexCategory(name,vertexCategory);
	}
	
	public List<InvPassiveCategory> findCategoryByVertexCategory(CategoryType vertexCategory) {
		return getRepository().findCategoryByVertexCategory(vertexCategory);
		
	}
}
