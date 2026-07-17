package com.nettom.ace.ucmdb.ui.page;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.dto.CircuitTrafficDetailsDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class CircuitDetailsGrid extends GenericView<CircuitTrafficDetailsDto> {
private static final long serialVersionUID = 1L;
	
	List<CircuitTrafficDetailsDto> data = new ArrayList<CircuitTrafficDetailsDto>();
	int count = 0;
	
	public CircuitDetailsGrid(List<CircuitTrafficDetailsDto> data) {
		this.data = data;
		count = this.data.size();
	}
	
	@Override
	protected List<Expression<?>> getExpression() {
		return Arrays.asList();
	}

	@Override
	public long count(Predicate... filters) {
		return count;
	}

	@Override
	public List<CircuitTrafficDetailsDto> fetch(List<Expression<?>> projection, Pageable pageable,
			Predicate... filters) {

		return data;
	}
	
	@Override
	protected void setupGrid() {
		super.setupGrid();
		addColumn(CircuitTrafficDetailsDto::getLinkId, "linkId", "Link Id", null);
		addColumn(CircuitTrafficDetailsDto::getNode1, "node1", "From Node", null);
		addColumn(CircuitTrafficDetailsDto::getNode2, "node2", "To Node", null);
		addColumn(CircuitTrafficDetailsDto::getSite1, "sit11", "From Site", null);
		addColumn(CircuitTrafficDetailsDto::getSite2, "site2", "To Site", null);
		addColumn(CircuitTrafficDetailsDto::getBoard1, "board1", "From Board", null);
		addColumn(CircuitTrafficDetailsDto::getBoard2, "board2", "To Board", null);
		addColumn(CircuitTrafficDetailsDto::getDdfPort1, "ddfPort1",  "From Ddf Port", null);
		addColumn(CircuitTrafficDetailsDto::getDdfPort2, "ddfPort2", "To Ddf Port", null);
		addColumn(CircuitTrafficDetailsDto::getInterface1, "interface1", "From Interface", null);
		addColumn(CircuitTrafficDetailsDto::getInterface2, "interface2", "To Interface", null);
		addColumn(CircuitTrafficDetailsDto::getHopType, "hopType", "Hop Type", null);
		addColumn(CircuitTrafficDetailsDto::getSlot1, "slote1", "From Slot", null);
		addColumn(CircuitTrafficDetailsDto::getSlot2, "slote2", "To Slot", null);
		addColumn(CircuitTrafficDetailsDto::getTributary, "tributary", "Tributary", null);
	}
}
