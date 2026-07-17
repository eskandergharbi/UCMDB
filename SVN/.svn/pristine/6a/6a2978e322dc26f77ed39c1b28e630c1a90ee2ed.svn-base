package com.nettom.ace.ucmdb.domain.service.autoImporter;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dto.ErrorSummaryRow;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ErrorAlarm;
import com.nettom.ace.ucmdb.domain.model.autoimporter.QErrorAlarm;
import com.nettom.ace.ucmdb.domain.repository.autoImporter.ErrorAlarmRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;

@Service
public class ErrorAlarmService extends UcmdbGenericEntityService<ErrorAlarm, String, ErrorAlarmRepository> {

	/**
	 * Build a predicate for a reportId and optional filters
	 */
	public BooleanExpression buildPredicate(String reportId, Predicate... filters) {
		BooleanExpression predicate = QErrorAlarm.errorAlarm.autoImporterReportId.eq(reportId);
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

	public List<ErrorAlarm> fetchByReportId(String reportId, int offset, int limit, Sort sort, Predicate... filters) {
		return findAnyMatching(offset, limit, sort, buildPredicate(reportId, filters));
	}

	public List<Expression<?>> getDefaultProjection() {
		QErrorAlarm q = QErrorAlarm.errorAlarm;
		return Arrays.<Expression<?>>asList(q.elementName, q.type, q.category, q.message, q.manufacturer, q.neType,
				q.occurrenceNb);
	}

	public List<ErrorSummaryRow> getSummaryForReport(String reportId) {
		List<ErrorAlarm> alarms = findAnyMatching(QErrorAlarm.errorAlarm.autoImporterReportId.eq(reportId));

		Map<String, ErrorSummaryRow> map = new HashMap<>();

		for (ErrorAlarm alarm : alarms) {
			String neType = alarm.getNeType();
			if (neType == null)
				neType = "UNKNOWN";

			ErrorSummaryRow row = map.computeIfAbsent(neType, ErrorSummaryRow::new);

			String type = alarm.getType();
			if (type == null)
				continue;

			if (type.equals(ErrorAlarm.INFORMATION_ADDED) || type.equals("Information Added")) {
				row.incrementAdded(1);
			} else if (type.equals(ErrorAlarm.INFORMATION_MISMATCHED) || type.equals("Information Mismatched")) {
				row.incrementMismatching(1);
			} else if (type.equals(ErrorAlarm.NETWORK_ERROR) || type.equals("Network")) {
				row.incrementErrors(1);
			} else if (type.equals(ErrorAlarm.NETWORK_WARN)) {
				row.incrementWarnings(1);
			}
		}

		return map.values().stream().sorted(Comparator.comparing(ErrorSummaryRow::getNeType))
				.collect(Collectors.toList());
	}
}