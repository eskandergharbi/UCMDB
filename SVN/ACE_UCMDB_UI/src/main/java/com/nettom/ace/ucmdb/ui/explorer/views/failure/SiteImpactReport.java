package com.nettom.ace.ucmdb.ui.explorer.views.failure;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.failure.SiteImpactDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class SiteImpactReport extends GenericView<SiteImpactDto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6606135804511036022L;
	private List<SiteImpactDto> siteImpactList;

	public SiteImpactReport(List<SiteImpactDto> siteImpactData) {
		this.siteImpactList = new ArrayList<SiteImpactDto>();
		this.siteImpactList.addAll(siteImpactList);
		setPadding(false);
		setMargin(false);
		setSizeFull();
	}

	@Override
	protected List<Expression<?>> getExpression() {
		return Collections.emptyList();
	}

	@Override
	public long count(Predicate... filters) {
		return siteImpactList.size();
	}

	@Override
	public List<SiteImpactDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		int start = Math.min((int) pageable.getOffset(), siteImpactList.size());
		int end = Math.min(start + pageable.getPageSize(), siteImpactList.size());
		return siteImpactList.subList(start, end);
	}

	@Override
	public void setupGrid() {
		if (getGrid().getColumns().isEmpty()) {
			addColumn(SiteImpactDto::getSiteName, "siteName", "Site Name", null);
			addColumn(SiteImpactDto::getFailureLevel, "failureLevel", "Status", null);

			super.setupGrid();
		}
	}
}
