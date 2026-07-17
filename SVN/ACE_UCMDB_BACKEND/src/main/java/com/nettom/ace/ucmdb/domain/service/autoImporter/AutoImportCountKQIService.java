package com.nettom.ace.ucmdb.domain.service.autoImporter;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.autoimporter.AutoImportCountKQI;
import com.nettom.ace.ucmdb.domain.model.autoimporter.QAutoImportCountKQI;
import com.nettom.ace.ucmdb.domain.repository.autoImporter.AutoImportCountKQIRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;

@Service
public class AutoImportCountKQIService
		extends UcmdbGenericEntityService<AutoImportCountKQI, String, AutoImportCountKQIRepository> {

	public BooleanExpression buildPredicate(String reportId, Predicate... filters) {
		BooleanExpression predicate = QAutoImportCountKQI.autoImportCountKQI.autoImporterReportId.eq(reportId);
		if (filters != null) {
			for (Predicate f : filters) {
				if (f instanceof BooleanExpression) {
					predicate = predicate.and((BooleanExpression) f);
				}
			}
		}
		return predicate;
	}

	public long countByReportId(String reportId, Predicate... filters) {
		return findAnyMatching(buildPredicate(reportId, filters)).size();
	}

	public List<AutoImportCountKQI> fetchByReportId(String reportId, int offset, int limit, Sort sort,
			Predicate... filters) {
		return findAnyMatching(offset, limit, sort, buildPredicate(reportId, filters));
	}

	public List<Expression<?>> getDefaultProjection() {
		QAutoImportCountKQI q = QAutoImportCountKQI.autoImportCountKQI;
		return Arrays.<Expression<?>>asList(q.kqi, q.vendor, q.domain, q.category, q.neType, q.dumpsCount, q.xmlCount,
				q.nepCount);
	}

}
