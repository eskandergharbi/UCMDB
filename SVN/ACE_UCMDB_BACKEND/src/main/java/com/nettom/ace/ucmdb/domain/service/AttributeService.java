package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.QAttribute;
import com.nettom.ace.ucmdb.domain.repository.version.AttributeRepository;

@Service
public class AttributeService extends UcmdbGenericEntityService<Attribute, String, AttributeRepository> {

	public Attribute getAttributeByCategoryIdAndName(String categoryId, String name) {
		return findAnyMatching(QAttribute.attribute.category.eq(categoryId).and(QAttribute.attribute.name.eq(name))

		).stream().findFirst().orElse(null);
	}

	public Attribute getAttributeByCategoryAndName(String passiveNodeCategory, CategoryType node,
			String passiveNodeAttributeName) {
		return getRepository().findByCateogryNameAndAttributeName(passiveNodeAttributeName, node,
				passiveNodeAttributeName);
	}

	public List<Attribute> findAttributeByCategory(String category) {
		return findAnyMatching(QAttribute.attribute.category.eq(category));
	}

	public Attribute findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
}
