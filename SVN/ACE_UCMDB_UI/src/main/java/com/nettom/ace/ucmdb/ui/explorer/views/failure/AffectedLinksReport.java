package com.nettom.ace.ucmdb.ui.explorer.views.failure;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.failure.AffectedLinksDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class AffectedLinksReport extends GenericView<AffectedLinksDto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4287098892487636119L;
	private List<AffectedLinksDto> affectedLinks;

	public AffectedLinksReport(Collection<AffectedLinksDto> affectedLinks) {
		this.affectedLinks = new ArrayList<AffectedLinksDto>();
		this.affectedLinks.addAll(affectedLinks);
		setSizeFull();
	}

	@Override
	protected List<Expression<?>> getExpression() {
		return Collections.emptyList();
	}

	@Override
	public long count(Predicate... filters) {
		return affectedLinks.size();
	}

	@Override
	public List<AffectedLinksDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		int start = Math.min((int) pageable.getOffset(), affectedLinks.size());
		int end = Math.min(start + pageable.getPageSize(), affectedLinks.size());
		return affectedLinks.subList(start, end);
	}

	@Override
	public void setupGrid() {
		if (getGrid().getColumns().isEmpty()) {
			addColumn(AffectedLinksDto::getLinkNptName, "linkNptName", "Transmission Link", null);
			addColumn(AffectedLinksDto::getLinkType, "linkType", "Transmission Link Type", null);
			addColumn(AffectedLinksDto::isInternalLink, "isInternalLink", "Internal Link", null);
			addColumn(AffectedLinksDto::getComment, "comment", "Comment", null);
			super.setupGrid();
		}
	}
}
