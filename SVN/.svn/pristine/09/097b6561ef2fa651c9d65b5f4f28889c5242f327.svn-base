package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.history.model.QChangeLog;
import com.nettom.ace.history.model.QChangeLogEntry;
import com.nettom.ace.ucmdb.domain.model.dto.sitehistory.SiteHistoryDto;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.JPQLQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;

public class SiteHistoryView extends GenericView<SiteHistoryDto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -749814919522569123L;
	private QChangeLog changeLog;
	private QChangeLogEntry changeLogEntry;

	public SiteHistoryView() {
		super();
		addFullScreenBtn();
		setPadding(false);
	}

	@Override
	protected List<Expression<?>> getExpression() {
		changeLog = QChangeLog.changeLog;
		changeLogEntry = QChangeLogEntry.changeLogEntry;
		return Arrays.asList(changeLog.changetime, changeLog.username, changeLog.businessid,
				changeLogEntry.newvalue, changeLogEntry.newvalue,
				changeLogEntry.newvalue, changeLogEntry.newvalue, changeLogEntry.newvalue,
				changeLogEntry.newvalue,changeLogEntry.newvalue, changeLogEntry.newvalue,
				changeLogEntry.newvalue, changeLogEntry.newvalue, changeLogEntry.newvalue,
				changeLogEntry.newvalue, changeLogEntry.newvalue,
				changeLogEntry.newvalue, changeLogEntry.newvalue);
	}

	@Override
	public long count(Predicate... filters) {
		JPAQueryFactory queryFactory = UcmdbServiceProvider.getInstance().getChangeLogService().getJPAQueryFactory();
		String versionId = getSelectedVersionId();

		BooleanExpression predicate = changeLog.versionid.eq(versionId)
				.and(changeLog.elementtype.eq(PointElementType.Site.toString()));

		for (Predicate filter : filters) {
			predicate = predicate.and(filter);
		}

		// each row in the grid represents a change Log with its according change log
		// entries
		return queryFactory
				.select(changeLog.changeid.countDistinct()).from(changeLog)
				.innerJoin(changeLogEntry).on(changeLog.changeid.eq(changeLogEntry.nepChangeLog.changeid))
				.where(predicate)
				.fetchOne();
	}

	@Override
	public List<SiteHistoryDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		JPAQueryFactory queryFactory = UcmdbServiceProvider.getInstance().getChangeLogService().getJPAQueryFactory();
		String versionId = getSelectedVersionId();

		BooleanExpression predicate = changeLog.versionid.eq(versionId)
				.and(changeLog.elementtype.eq(PointElementType.Site.toString()));
		
		for (Predicate filter : filters) {
			predicate = predicate.and(filter);
		}
		
		JPQLQuery<Long> idsForPage = JPAExpressions
			    .selectDistinct(changeLog.changeid)
			    .from(changeLog)
			    .innerJoin(changeLogEntry)
			    .on(changeLog.changeid.eq(changeLogEntry.nepChangeLog.changeid))
			    .where(predicate)
			    .limit(pageable.getPageSize())
			    .offset(pageable.getOffset());
		
		List<Tuple> dataTuples = queryFactory
				.select(changeLog.changeid, changeLog.changetime, changeLog.username, changeLog.businessid,
						changeLogEntry.attribute, changeLogEntry.newvalue)
				.from(changeLog)
			    .innerJoin(changeLogEntry)
			    .on(changeLog.changeid.eq(changeLogEntry.nepChangeLog.changeid))
			    .where(changeLog.changeid.in(idsForPage)
			    	.and(predicate))
			    .fetch();

		return getSiteHistoryData(dataTuples);
	}

	@Override
	protected void setupGrid() {
		addColumn(SiteHistoryDto::getChangeTime, "changetime", "Date", changeLog.changetime);
		addColumn(SiteHistoryDto::getUsername, "username", "Username", changeLog.username);
		addColumn(SiteHistoryDto::getObjectID, "businessid", "Object ID", changeLog.businessid);
		addColumn(SiteHistoryDto::getSiteName, "newvalue_0", "Site Name", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getLongitude, "newvalue_1", "Longitude", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getLatitude, "newvalue_2", "Latitude", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getAddress, "newvalue_3", "Address", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getOnAirDate, "newvalue_4", "onAirDate", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getIsHubSite, "newvalue_5", "isHubSite", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getSitePriority, "newvalue_6", "Site Priority", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getManagedBy, "newvalue_7", "Managed By", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getSiteCategory, "newvalue_8", "Site Category", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getInsertDate, "newvalue_9", "Insert Date", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getZone, "newvalue_10", "Zone", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getParentHubSiteID, "newvalue_11", "Parent Hub Site ID", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getStatusName, "newvalue_12", "Status", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getSubStatusName, "newvalue_13", "Sub Status", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getProvisionedDate, "newvalue_14", "Provisioned Date", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getActiveInactiveStatus, "newvalue_15", "Active_Inactive_Status", changeLogEntry.newvalue);
		addColumn(SiteHistoryDto::getDescription, "newValue_16", "Description", changeLogEntry.newvalue);
		
		super.setupGrid();
	}

	private List<SiteHistoryDto> getSiteHistoryData(List<Tuple> dataTuples) {
		QChangeLog changeLog = QChangeLog.changeLog;
		QChangeLogEntry changeLogEntry = QChangeLogEntry.changeLogEntry;
		
		Map<Long, SiteHistoryDto> logEntriesMap = new HashMap<Long, SiteHistoryDto>();
		for (Tuple tuple : dataTuples) {
			Long changeId = tuple.get(changeLog.changeid);
			if (logEntriesMap.get(changeId) == null)
				logEntriesMap.put(changeId, new SiteHistoryDto());
			Date changeTime = tuple.get(changeLog.changetime);
			String username = tuple.get(changeLog.username);
			String businessId = tuple.get(changeLog.businessid);
			String attribute = tuple.get(changeLogEntry.attribute);
			String newValue = tuple.get(changeLogEntry.newvalue);
			
			SiteHistoryDto siteHistoryDto = logEntriesMap.get(changeId);
			siteHistoryDto.setChangeTime(changeTime);
			siteHistoryDto.setUsername(username);
			siteHistoryDto.setObjectID(businessId);
			logEntriesMap.get(changeId).getAttributes().put(attribute, newValue);
		}
		
		return new ArrayList<>(logEntriesMap.values());
	}
}
