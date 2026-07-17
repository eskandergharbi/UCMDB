package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.routereflector.BGPRouteReflectorRecordDto;
import com.nettom.ace.ucmdb.domain.model.routereflector.QBGPRouteReflectorRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.QInvRouter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BGP_ROUTE_REFLECTO_RECORD, layout = InventoryLayout.class)
public class BgpRouteReflectorsRecordView extends GenericView<BGPRouteReflectorRecordDto> {

	private static final long serialVersionUID = 7996816549493782209L;

	public BgpRouteReflectorsRecordView() {

	}

	@Override
	protected List<Expression<?>> getExpression() {
		QBGPRouteReflectorRecord bGPRouteReflectorRecord = QBGPRouteReflectorRecord.bGPRouteReflectorRecord;
		QInvRouter invRouter1 = QInvRouter.invRouter;
		QInvRouter invRouter2 = new QInvRouter("Router2");

		return Arrays.asList(bGPRouteReflectorRecord.id, invRouter1.name, invRouter1.objectId, invRouter2.name,
				invRouter2.objectId, bGPRouteReflectorRecord.group, bGPRouteReflectorRecord.clientLoopBackInterface,
				bGPRouteReflectorRecord.connectInterface, bGPRouteReflectorRecord.description);
	}

	@Override
	public long count(Predicate... filters) {
		BooleanExpression predicate = QBGPRouteReflectorRecord.bGPRouteReflectorRecord.versionId
				.eq(getSelectedVersionId());

		for (int i = 0; i < filters.length; i++)
			predicate = predicate.and(filters[i]);

		return (int) UcmdbServiceProvider.getInstance().getBGPRouteReflectorRecordService().getJPAQueryFactory()
				.from(QBGPRouteReflectorRecord.bGPRouteReflectorRecord).where(predicate).fetchCount();
	}

	@Override
	public List<BGPRouteReflectorRecordDto> fetch(List<Expression<?>> projection, Pageable pageable,
			Predicate... filters) {
		BooleanExpression predicate = QBGPRouteReflectorRecord.bGPRouteReflectorRecord.versionId
				.eq(getSelectedVersionId());

		QBGPRouteReflectorRecord bGPRouteReflectorRecord = QBGPRouteReflectorRecord.bGPRouteReflectorRecord;
		QInvRouter invRouter1 = QInvRouter.invRouter;
		QInvRouter invRouter2 = new QInvRouter("Router2");

		for (int i = 0; i < filters.length; i++)
			predicate = predicate.and(filters[i]);

		  List<BGPRouteReflectorRecordDto> results = UcmdbServiceProvider.getInstance()
		            .getBGPRouteReflectorRecordService().getJPAQueryFactory()
		            .select(Projections.constructor(BGPRouteReflectorRecordDto.class, bGPRouteReflectorRecord.id,
		                    invRouter1.name, invRouter1.objectId, invRouter2.name, invRouter2.objectId,
		                    bGPRouteReflectorRecord.group, bGPRouteReflectorRecord.clientLoopBackInterface,
		                    bGPRouteReflectorRecord.connectInterface, bGPRouteReflectorRecord.description))
		            .from(bGPRouteReflectorRecord)
		            .leftJoin(invRouter1).on(bGPRouteReflectorRecord.clientRouter.eq(invRouter1.id))
		            .leftJoin(invRouter2).on(bGPRouteReflectorRecord.reflector.eq(invRouter2.id))
		            .where(predicate)
		            .limit(pageable.getPageSize()).offset(pageable.getOffset()).fetch();

		return results;
	}

	@Override
	protected void setupGrid() {
		QInvRouter invRouter1 = QInvRouter.invRouter;
		QInvRouter invRouter2 = new QInvRouter("Router2");

		addColumn(BGPRouteReflectorRecordDto::getClientRouterName, "client_route_name_key", "Peer", invRouter1.name);
		addColumn(BGPRouteReflectorRecordDto::getClientRouterObjectId, "client_route_object_id_key", "Peer Id",
				invRouter1.objectId);
		addColumn(BGPRouteReflectorRecordDto::getReflectorName, "reflector_name_key", "Reflector", invRouter2.name);
		addColumn(BGPRouteReflectorRecordDto::getReflectorObjectId, "reflector_object_id_key", "Reflector Id",
				invRouter2.objectId);
		addColumn(BGPRouteReflectorRecordDto::getGroup, "group_key", "Group",
				QBGPRouteReflectorRecord.bGPRouteReflectorRecord.group);
		addColumn(BGPRouteReflectorRecordDto::getClientLoopBackInterface, "loopback0_key", "Loopback0",
				QBGPRouteReflectorRecord.bGPRouteReflectorRecord.clientLoopBackInterface);
		addColumn(BGPRouteReflectorRecordDto::getConnectInterface, "connect_nterface_key", "Connect Interface",
				QBGPRouteReflectorRecord.bGPRouteReflectorRecord.connectInterface);
		addColumn(BGPRouteReflectorRecordDto::getDescription, "description_key", "Description",
				QBGPRouteReflectorRecord.bGPRouteReflectorRecord.description);

		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.BGP_ROUTER_REFLECTOR_SHOW_REPORT);
	}
}
