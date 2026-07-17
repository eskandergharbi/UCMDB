package com.nettom.ace.ucmdb.ui.views.container.traffic;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.dto.TrafficReportDto;
import com.nettom.ace.ucmdb.domain.dto.TunnelWithoutPhysicalDto;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;

public class TunnelWithoutPhysicalGrid extends GenericView<TunnelWithoutPhysicalDto>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	List<TunnelWithoutPhysicalDto> data;

	public TunnelWithoutPhysicalGrid(List<TunnelWithoutPhysicalDto> data) {
		this.data = data;
	}
	
	@Override
	protected List<Expression<?>> getExpression() {
		return new ArrayList<Expression<?>>();
	}

	@Override
	public long count(Predicate... filters) {
		return data.size();
	}

	@Override
	public List<TunnelWithoutPhysicalDto> fetch(List<Expression<?>> projection, Pageable pageable,
			Predicate... filters) {
		return data;
	}
	
	protected void setupGrid() {
		addColumn(TunnelWithoutPhysicalDto::getLogicalCircuitName, "logicalCircuitName", "Logical Circuit Name", null);
		addColumn(TunnelWithoutPhysicalDto::getLogicalHopSequence, "logicalHopSequence", "Logical Hop Sequence", null);
		addColumn(TunnelWithoutPhysicalDto::getNode1Name, "node1Name", "Node 1 Name", null);
		addColumn(TunnelWithoutPhysicalDto::getNode2Name, "node2Name", "Node 2 Name", null);
		addColumn(TunnelWithoutPhysicalDto::getNode1Type, "node1Type", "Node 1 Type", null);
		addColumn(TunnelWithoutPhysicalDto::getNode2Type, "node2Type", "Node 2 Type", null);
		addColumn(TunnelWithoutPhysicalDto::getSite1Name, "site1Name", "Site 1 Name", null);
		addColumn(TunnelWithoutPhysicalDto::getSite2Name, "site2Name", "Site 2 Name", null);
		addColumn(TunnelWithoutPhysicalDto::getInterface1Name, "interface1Name", "Interface 1 Name", null);
		addColumn(TunnelWithoutPhysicalDto::getInterface2Name, "interface2Name", "Interface 2 Name", null);
		addColumn(TunnelWithoutPhysicalDto::getSubinterfaceIndex1, "subinterfaceIndex1", "Subinterface Index 1", null);
		addColumn(TunnelWithoutPhysicalDto::getSubinterfaceIndex2, "subinterfaceIndex2", "Subinterface Index 2", null);
		addColumn(TunnelWithoutPhysicalDto::getTribDetails, "tribDetails", "Trib Details", null);
		addColumn(TunnelWithoutPhysicalDto::getLogicalCircuitIdentifier, "logicalCircuitIdentifier", "Logical Circuit Identifier", null);
		addColumn(TunnelWithoutPhysicalDto::getLogicalCircuitDescription, "logicalCircuitDescription", "Logical Circuit Description", null);
		addColumn(TunnelWithoutPhysicalDto::getTrafficType, "trafficType", "Traffic Type", null);
		addColumn(TunnelWithoutPhysicalDto::getTrafficLoad, "trafficLoad", "Traffic Load", null);
		addColumn(TunnelWithoutPhysicalDto::getProtectionIdentifier, "protectionIdentifier", "Protection Identifier", null);
		addColumn(TunnelWithoutPhysicalDto::getAffinityId, "affinityId", "Affinity ID", null);
		addColumn(TunnelWithoutPhysicalDto::getAffinityName, "affinityName", "Affinity Name", null);
		addColumn(TunnelWithoutPhysicalDto::getCustomerName, "customerName", "Customer Name", null);
		addColumn(TunnelWithoutPhysicalDto::getServiceTypeName, "serviceTypeName", "Service Type Name", null);
		addColumn(TunnelWithoutPhysicalDto::getSiteComment, "siteComment", "Site Comment", null);


		super.setupGrid();
	}

}
