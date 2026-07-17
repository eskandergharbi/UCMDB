package com.nettom.ace.ucmdb.ui.core;

import java.util.Optional;
import java.util.stream.Stream;

import com.mobinets.nep.client.backend.service.FiltrableEntityService;
import com.mobinets.nep.vaadin.custom.ui.provider.QuerydslDataProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.data.provider.Query;

/**
 * @author majouz
 *
 */
public class UcmdbFilterableQuerydslDataProvider<T> extends QuerydslDataProvider<T> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4792003743637522489L;
	private Predicate filter = null;
	
	
	public UcmdbFilterableQuerydslDataProvider(FiltrableEntityService<T> service) {
		super(service);
	}
	
	public UcmdbFilterableQuerydslDataProvider(Expression<T> projection, 
			FiltrableEntityService<T> service) {
		super(projection, service);
	}
	

	public void setFilter(Predicate filter) {
		this.filter = filter;
		refreshAll();
	}

	@Override
	public int size(Query<T, Predicate> query) {
		return super.size(getFilterQuery(query));
	}

	@Override
	public Stream<T> fetch(Query<T, Predicate> query) {
		return super.fetch(getFilterQuery(query));
	}

	private Query<T, Predicate> getFilterQuery(Query<T, Predicate> t) {
		return new Query<>(t.getOffset(), t.getLimit(), t.getSortOrders(), t.getInMemorySorting(), filter);
	}

	public Optional<Predicate> getOptionalFilter() {
		if (filter == null) {
			return Optional.empty();
		} else {
			return Optional.of(filter);
		}
	}
	public void addFilter(BooleanExpression additionalFilter) {
		if (this.filter == null) {
			this.filter = additionalFilter;
		} else {
			this.filter = additionalFilter.and(this.filter);
		}
		refreshAll();
	}
}
