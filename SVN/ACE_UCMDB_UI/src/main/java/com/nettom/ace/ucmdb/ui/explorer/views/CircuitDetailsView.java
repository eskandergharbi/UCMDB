package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.CircuitDetailsDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CIRCUIT_DETAILS, layout = InventoryLayout.class)
public class CircuitDetailsView extends GenericView<CircuitDetailsDto> {
	
	private static final long serialVersionUID = 1L;

	public CircuitDetailsView() {
		
	}

	@Override
	protected List<Expression<?>> getExpression() {
		return null;
	}

	@Override
	public long count(Predicate... filters) {
		return 0;
	}

	@Override
	public List<CircuitDetailsDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		return null;
	}

}
