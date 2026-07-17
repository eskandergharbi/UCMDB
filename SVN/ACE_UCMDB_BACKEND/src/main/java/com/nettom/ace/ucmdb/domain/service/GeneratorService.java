package com.nettom.ace.ucmdb.domain.service;

import java.util.Collection;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.Generator;
import com.nettom.ace.ucmdb.domain.repository.version.GeneratorRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilder;

@Service
public class GeneratorService extends UcmdbGenericEntityService<Generator, String, GeneratorRepository> {

	public Generator findByVersionIdAndElementId(String versionId, String elementId) {
		return getRepository().findByVersionIdAndId(versionId, elementId);
	}

	public Generator findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId).orElse(null);
	}

	public Collection<Generator> findAll(Map<String, String> filters) {
		return findAnyMatching(buildPredicateFromMap(filters));
	}

	public Predicate buildPredicateFromMap(Map<String, String> filters) {
		BooleanBuilder builder = new BooleanBuilder();
		PathBuilder<Generator> pathBuilder = new PathBuilder<>(Generator.class, "generator");
		if (filters == null || filters.isEmpty())
			return null;
		for (Map.Entry<String, String> entry : filters.entrySet()) {
			String field = entry.getKey();
			String value = entry.getValue();

			if (value == null || value.trim().isEmpty())
				continue;
			builder.and(pathBuilder.getString(field).eq(value));
		}
		return builder;
	}
}
