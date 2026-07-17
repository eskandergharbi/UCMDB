package com.nettom.ace.ucmdb.ui.history;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.history.dto.ChangeLogEntryDto;
import com.nettom.ace.history.model.QChangeLog;
import com.nettom.ace.history.model.QChangeLogEntry;
import com.nettom.ace.history.service.ChangeLogService;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.router.Route;

@Route(value = "history", layout = InventoryLayout.class)
public class AceHistoryView extends GenericView<ChangeLogEntryDto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String elementObjectId;
	private Collection<String> elemenType;
	private Boolean isGlobalReport;

	public AceHistoryView(ChangeLogService changeLogService, Collection<String> elemenType, String elementObjectId,
			Boolean isGlobalReport) {
		this.elementObjectId = elementObjectId;
		this.elemenType = elemenType;
		this.isGlobalReport = isGlobalReport;
	}

	public AceHistoryView() {
	}

	@Override
	protected boolean canActivate() {
		return true;
	}

	@Override
	protected List<Expression<?>> getExpression() {
		return Arrays.asList();
	}

	@Override
	public long count(Predicate... filters) {
		BooleanExpression predicate = QChangeLog.changeLog.versionid.eq(getSelectedVersionId());
		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}
	    if (elemenType != null && !elemenType.isEmpty()
	            && (Boolean.TRUE.equals(isGlobalReport) || elementObjectId != null)) {

	        predicate = predicate.and(
	            QChangeLog.changeLog.elementtype.in(elemenType)
	        );

	        if (elementObjectId != null) {
	            predicate = predicate.and(
	                QChangeLog.changeLog.businessid.eq(elementObjectId)
	            );
	        }
	    }
		return UcmdbServiceProvider.getInstance().getChangeLogService().countChangeLogEntries(predicate);
	}

	@Override
	public List<ChangeLogEntryDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		BooleanExpression predicate = QChangeLog.changeLog.versionid.eq(getSelectedVersionId());
		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}
	    if (elemenType != null && !elemenType.isEmpty()
	            && (Boolean.TRUE.equals(isGlobalReport) || elementObjectId != null)) {

	        predicate = predicate.and(
	            QChangeLog.changeLog.elementtype.in(elemenType)
	        );

	        if (elementObjectId != null) {
	            predicate = predicate.and(
	                QChangeLog.changeLog.businessid.eq(elementObjectId)
	            );
	        }
	    }
		return UcmdbServiceProvider.getInstance().getChangeLogService().findAllChangeLogEntries(projection, pageable,
				predicate);
	}

	@Override
	protected void setupGrid() {
		addColumn(ChangeLogEntryDto::getElementType, "elementType", "Element Type", QChangeLog.changeLog.elementtype);
		addColumn(ChangeLogEntryDto::getElementName, "name", "Element Name", QChangeLog.changeLog.elementName);
		addColumn(ChangeLogEntryDto::getChangeType, "actionType", "Change Type", QChangeLog.changeLog.changetype);
		addLocaleDateColumn(ChangeLogEntryDto::getChangeTime, "changeTime", "Change Date",
				QChangeLog.changeLog.changetime, UcmdbConstant.MM_DD_YYYY_HH_MM_SS);
		addColumn(ChangeLogEntryDto::getAttribute, "Attribute ", "Attribute", QChangeLogEntry.changeLogEntry.attribute);
		addColumn(ChangeLogEntryDto::getOldvalue, "Old Value ", "Old Value", QChangeLogEntry.changeLogEntry.oldvalue);
		addColumn(ChangeLogEntryDto::getNewvalue, "New Value ", "New Value", QChangeLogEntry.changeLogEntry.newvalue);
		super.setupGrid();
	}

}
