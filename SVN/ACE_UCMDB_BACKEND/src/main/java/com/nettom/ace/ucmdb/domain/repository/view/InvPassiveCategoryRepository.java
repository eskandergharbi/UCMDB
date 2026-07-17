package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvPassiveCategoryRepository extends UcmdbAbstractEntityRepository<InvPassiveCategory, String>{

	InvPassiveCategory findPassiveCategoryByNameAndVertexCategory(String name, CategoryType categoryType);

	List<InvPassiveCategory> findCategoryByVertexCategory(CategoryType vertexCategory);

}
