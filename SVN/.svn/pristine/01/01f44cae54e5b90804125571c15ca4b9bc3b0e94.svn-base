package com.nettom.ace.ucmdb.ui.container.nodeTraffic;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.dto.NodeTrafficDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class NodeTrafficGrid extends GenericView<NodeTrafficDto> {

	private static final long serialVersionUID = 1L;
	private List<NodeTrafficDto> data;
	
	public NodeTrafficGrid(List<NodeTrafficDto> data) {
		this.data = data;
	}
	
	@Override
	protected List<Expression<?>> getExpression() {
		return new ArrayList<>();
	}

	@Override
	public long count(Predicate... filters) {
		return data.size();
	}

	@Override
	public List<NodeTrafficDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		return data;
	}

	@Override
	protected void setupGrid() {
		addColumn(NodeTrafficDto::getGroupName, "groupName", "Group Name", null);
		addColumn(NodeTrafficDto::getSourceObjectId, "sourceObjectId", "Source Object Id", null);
		addColumn(NodeTrafficDto::getSourceType, "sourceType", "Source Type", null);
		addColumn(NodeTrafficDto::getDestinationObjectId, "destinationObjectId", "Destination Object Id", null);
		addColumn(NodeTrafficDto::getDestinationType, "destinationType", "Destination Type", null);
		addColumn(NodeTrafficDto::getUnit, "unit", "Unit", null);
		addColumn(NodeTrafficDto::getTransmissionMode, "transmissionMode", "Transmission Mode", null);
		addColumn(NodeTrafficDto::getDemandTrafficType, "demandTrafficType", "Demand Traffic Type", null);
		addColumn(NodeTrafficDto::getBwRequirement, "bwRequirement", "Bandwidth Requirement", null);
		addColumn(NodeTrafficDto::getVlan, "vlan", "VLAN", null);
		addColumn(NodeTrafficDto::getOperator, "operator", "Operator", null);
		addColumn(NodeTrafficDto::getBackToBack, "backToBack", "Back To Back", null);

		super.setupGrid();
	}
}
