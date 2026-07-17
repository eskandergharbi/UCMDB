package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.QCircuitLabelMatching;
import com.nettom.ace.ucmdb.domain.model.dto.CircuitTrafficDto;
import com.nettom.ace.ucmdb.domain.model.network.QCircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.JPAExpressions;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ASSIGNEE_CIRCUITS, layout = InventoryLayout.class)
public class ShowAssignedCircuitView extends GenericView<CircuitTrafficDto> {

	private static final long serialVersionUID = 1L;

	private InvNode node;

	public ShowAssignedCircuitView(String objectId, PossibleNodeType nodeType) {
		node = UcmdbServiceProvider.getInstance().getVersionService().findByObjectIdAndNodeTypeAndVersionId(objectId,
				nodeType, getSelectedVersionId());

		exportItem(UcmdbActionConst.getAssigneeCircuitPermission(nodeType).get("export"));

	}

	@Override
	protected List<Expression<?>> getExpression() {
		return Arrays.asList(QCircuitTraffic.circuitTraffic.name, QCircuitTraffic.circuitTraffic.nodeType);
	}

	@Override
	public long count(Predicate... filters) {
		if(node == null) return 0L;
		QCircuitTraffic ct = QCircuitTraffic.circuitTraffic;
		QCircuitLabelMatching clm = QCircuitLabelMatching.circuitLabelMatching;

		BooleanBuilder predicate = new BooleanBuilder();
		predicate.and(ct.versionId.eq(getSelectedVersionId()));

		BooleanBuilder assignedElementMatch = new BooleanBuilder();
		assignedElementMatch.and(ct.assignedElementId.isNotNull());
		assignedElementMatch.and(ct.assignedElementId.eq(node.getObjectId()));

		BooleanBuilder descriptionMatch = new BooleanBuilder();
		descriptionMatch.and(ct.assignedElementId.isNull());
		descriptionMatch.and(ct.description.isNotNull());
		descriptionMatch.and(JPAExpressions.selectOne().from(clm)
				.where(clm.circuitLabel.equalsIgnoreCase(ct.description).and(clm.nodeType.isNotNull())
						.and(clm.nodeName.equalsIgnoreCase(node.getName())).and(clm.nodeType.eq(node.getNodeType()))
						.and(clm.versionId.eq(getSelectedVersionId())))
				.exists());

		predicate.and(assignedElementMatch.or(descriptionMatch));

		return UcmdbServiceProvider.getInstance().getCircuitTrafficService().getJPAQueryFactory()
				.from(QCircuitTraffic.circuitTraffic).leftJoin(QCircuitLabelMatching.circuitLabelMatching)
				.on(QCircuitTraffic.circuitTraffic.description
						.eq(QCircuitLabelMatching.circuitLabelMatching.circuitLabel))
				.where(predicate).fetchCount();
	}

	@Override
	public List<CircuitTrafficDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		QCircuitTraffic ct = QCircuitTraffic.circuitTraffic;
		QCircuitLabelMatching clm = QCircuitLabelMatching.circuitLabelMatching;

		BooleanBuilder predicate = new BooleanBuilder();
		predicate.and(ct.versionId.eq(getSelectedVersionId()));

		BooleanBuilder assignedElementMatch = new BooleanBuilder();
		assignedElementMatch.and(ct.assignedElementId.isNotNull());
		assignedElementMatch.and(ct.assignedElementId.eq(node.getObjectId()));

		BooleanBuilder descriptionMatch = new BooleanBuilder();
		descriptionMatch.and(ct.assignedElementId.isNull());
		descriptionMatch.and(ct.description.isNotNull());
		descriptionMatch.and(JPAExpressions.selectOne().from(clm)
				.where(clm.circuitLabel.equalsIgnoreCase(ct.description).and(clm.nodeType.isNotNull())
						.and(clm.nodeName.equalsIgnoreCase(node.getName())).and(clm.nodeType.eq(node.getNodeType()))
						.and(clm.versionId.eq(getSelectedVersionId())))
				.exists());

		predicate.and(assignedElementMatch.or(descriptionMatch));
		return UcmdbServiceProvider.getInstance().getCircuitTrafficService().getJPAQueryFactory()
				.select(Projections.constructor(CircuitTrafficDto.class, QCircuitTraffic.circuitTraffic.id,
						QCircuitTraffic.circuitTraffic.name, QCircuitTraffic.circuitTraffic.objectId,
						QCircuitTraffic.circuitTraffic.nodeId, QCircuitTraffic.circuitTraffic.nodeType))
				.from(QCircuitTraffic.circuitTraffic).leftJoin(QCircuitLabelMatching.circuitLabelMatching)
				.on(QCircuitTraffic.circuitTraffic.description
						.eq(QCircuitLabelMatching.circuitLabelMatching.circuitLabel))
				.where(predicate).fetch();
	}
}
