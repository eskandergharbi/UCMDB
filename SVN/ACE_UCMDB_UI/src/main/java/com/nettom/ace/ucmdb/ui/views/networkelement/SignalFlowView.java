package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.signalflow.SignalFlowDto;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QSignalFlow;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvWdm;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeInterface;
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

@Route(value = AppRouteConstant.SIGNAL_FLOW, layout = InventoryLayout.class)
public class SignalFlowView extends GenericView<SignalFlowDto> {

	private static final long serialVersionUID = 1L;

	public SignalFlowView() {

	}

	@Override
	protected List<Expression<?>> getExpression() {
		QSignalFlow signalFlow = QSignalFlow.signalFlow;
		return Arrays.asList(QInvWdm.invWdm.name, QInvWdm.invWdm.objectId, QInvWdm.invWdm.siteName,
				QInvWdm.invWdm.manufacturerName, signalFlow.description, signalFlow.signalFlowRole);
	}

	@Override
	public long count(Predicate... filters) {
		return UcmdbServiceProvider.getInstance().getSignalFlowService()
				.findAnyMatching(QSignalFlow.signalFlow.versionId.eq(getSelectedVersionId())).size();
	}

	@Override
	public List<SignalFlowDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		BooleanExpression predicate = QSignalFlow.signalFlow.versionId.eq(getSelectedVersionId());
		QSignalFlow signalFlow = QSignalFlow.signalFlow;
		QNodeInterface invNodeInterface1 = QNodeInterface.nodeInterface;
		QNodeInterface invNodeInterface2 = new QNodeInterface("nodeInterface");
		QNodeBoard nodeBoard2 = new QNodeBoard("nodeBoard2");
		List<SignalFlowDto> results = UcmdbServiceProvider.getInstance().getSignalFlowService().getJPAQueryFactory()
				.select(Projections.constructor(SignalFlowDto.class, signalFlow.id, QInvWdm.invWdm.name,
						QInvWdm.invWdm.objectId, QInvWdm.invWdm.siteName, QInvWdm.invWdm.manufacturerName,
						invNodeInterface1.interfaceName, invNodeInterface1.interfaceIndex,
						QNodeBoard.nodeBoard.boardTypeCode, invNodeInterface2.interfaceName,
						invNodeInterface2.interfaceIndex, nodeBoard2.boardTypeCode, signalFlow.description,
						signalFlow.signalFlowRole))
				.from(signalFlow).leftJoin(invNodeInterface1).on(signalFlow.interface1Id.eq(invNodeInterface1.id))
				.leftJoin(QNodeBoard.nodeBoard).on(QNodeBoard.nodeBoard.id.eq(QNodeInterface.nodeInterface.nodeBoardId))
				.leftJoin(invNodeInterface2).on(signalFlow.interface2Id.eq(invNodeInterface2.id)).leftJoin(nodeBoard2)
				.on(nodeBoard2.id.eq(invNodeInterface2.nodeBoardId)).innerJoin(QInvWdm.invWdm)
				.on(signalFlow.nodeId.eq(QInvWdm.invWdm.id))
				.where(predicate.and(QInvWdm.invWdm.versionId.eq(getSelectedVersionId()))).limit(pageable.getPageSize())
				.offset(pageable.getOffset()).fetch();

		return results;
	}

	protected void setupGrid() {
		addColumn(SignalFlowDto::getName, "node_name", "NE Name", QInvWdm.invWdm.name);
		addColumn(SignalFlowDto::getObjectId, "Object_Id_Key", "NE ID", QInvWdm.invWdm.objectId);
		addColumn(SignalFlowDto::getSiteName, "site_Key", "Site", QInvWdm.invWdm.siteName);
		addColumn(SignalFlowDto::getManufacturerName, "manufacturer_key", "Vendor", QInvWdm.invWdm.manufacturerName);

		addColumn(SignalFlowDto::getCaption_1, "port_caption_1_key", "Port1 Caption",
				QInvNodeInterface.invNodeInterface.portCaption);
		addColumn(SignalFlowDto::getNodeIndex_1, "node_index_1_key", "Port1 Key",
				QInvNodeInterface.invNodeInterface.nodeIndex);
		addColumn(SignalFlowDto::getBoardTypeCode_2, "board_type_code_1_key", "Board1 Model",
				QInvNodeInterface.invNodeInterface.boardTypeCode);

		addColumn(SignalFlowDto::getCaption_2, "port_caption_2_key", "Port2 Caption",
				QInvNodeInterface.invNodeInterface.portCaption);
		addColumn(SignalFlowDto::getNodeIndex_2, "node_index_2_key", "Port2 Key",
				QInvNodeInterface.invNodeInterface.nodeIndex);
		addColumn(SignalFlowDto::getBoardTypeCode_2, "board_type_code_2_key", "Board2 Model",
				QInvNodeInterface.invNodeInterface.boardTypeCode);

		addColumn(SignalFlowDto::getDescription, "description_key", "Description", QSignalFlow.signalFlow.description);
		addColumn(SignalFlowDto::getSignalFlowRole, "role_key", "Role", QSignalFlow.signalFlow.signalFlowRole);

		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SIGNAL_FLOW_SHOW_REPORT);
	}
}
