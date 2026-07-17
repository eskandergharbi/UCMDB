package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.ipprotocol.HsrpRecordDto;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPData;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QHsrp;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QHsrpRecord;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QSubInterface;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvSubInterface;
import com.nettom.ace.ucmdb.domain.model.view.logical.QInvLogicalInterface;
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

@Route(value = AppRouteConstant.HSRP_REDUCTION, layout = InventoryLayout.class)
public class RedundancyView extends GenericView<HsrpRecordDto> {

	private static final long serialVersionUID = 1L;

	public RedundancyView() {

	}

	@Override
	protected List<Expression<?>> getExpression() {
		QHsrpRecord hsrpRecord = QHsrpRecord.hsrpRecord;
		return Arrays.asList(hsrpRecord.hsrpGroup, hsrpRecord.hsrpPriority, hsrpRecord.vlanId, hsrpRecord.hsrpType,
				hsrpRecord.track, hsrpRecord.reduction, hsrpRecord.authentication);
	}

	@Override
	public long count(Predicate... filters) {
		BooleanExpression predicate = QHsrpRecord.hsrpRecord.versionId.eq(getSelectedVersionId());

		for (int i = 0; i < filters.length; i++)
			predicate = predicate.and(filters[i]);

		return UcmdbServiceProvider.getInstance().getHsrpRecordService().findAnyMatching(predicate).size();
	}

	@Override
	public List<HsrpRecordDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		QHsrpRecord hsrpRecord = QHsrpRecord.hsrpRecord;

		BooleanExpression predicate = QHsrpRecord.hsrpRecord.versionId.eq(getSelectedVersionId());

		for (int i = 0; i < filters.length; i++)
			predicate = predicate.and(filters[i]);

		List<HsrpRecordDto> hrsp_Node_Subs = UcmdbServiceProvider.getInstance().getHsrpRecordService()
				.getJPAQueryFactory()
				.select(Projections.constructor(HsrpRecordDto.class, QInvNodeInterface.invNodeInterface.objectId,
						/* nodeType, */QInvNodeInterface.invNodeInterface.interfaceName,
						QSubInterface.subInterface.index, QIPData.iPData.ipAddress, QIPData.iPData.mask,
						QIPData.iPData.gateway, hsrpRecord.hsrpGroup, hsrpRecord.hsrpPriority, hsrpRecord.vlanId,
						hsrpRecord.netStatus, hsrpRecord.hsrpType, hsrpRecord.track, hsrpRecord.reduction,
						hsrpRecord.authentication))
				.from(hsrpRecord).leftJoin(QHsrp.hsrp).on(QHsrp.hsrp.id.eq(hsrpRecord.hsrpId)).leftJoin(QIPData.iPData)
				.on(QHsrp.hsrp.hsrpIp.eq(QIPData.iPData.id)).leftJoin(QInvNodeInterface.invNodeInterface)
				.on(QInvNodeInterface.invNodeInterface.id.eq(hsrpRecord.nepInterfaceId))
				.leftJoin(QSubInterface.subInterface)
				.on(QSubInterface.subInterface.nodeInterfaceId.eq(QInvNodeInterface.invNodeInterface.id))
				.where(predicate.and(QHsrp.hsrp.versionId.eq(getSelectedVersionId()))
						.and(QIPData.iPData.versionId.eq(getSelectedVersionId()))
						.and(QInvNodeInterface.invNodeInterface.versionId.eq(getSelectedVersionId())))
				.limit(pageable.getPageSize()).offset(pageable.getOffset()).fetch();

		List<HsrpRecordDto> hrsp_Logicals = UcmdbServiceProvider.getInstance().getHsrpRecordService()
				.getJPAQueryFactory()
				.select(Projections.constructor(HsrpRecordDto.class,
						QInvLogicalInterface.invLogicalInterface.nodeObjectId,
						/* nodeType, */QInvLogicalInterface.invLogicalInterface.interfaceName,
						QSubInterface.subInterface.index, QIPData.iPData.ipAddress, QIPData.iPData.mask,
						QIPData.iPData.gateway, hsrpRecord.hsrpGroup, hsrpRecord.hsrpPriority, hsrpRecord.vlanId,
						hsrpRecord.netStatus, hsrpRecord.hsrpType, hsrpRecord.track, hsrpRecord.reduction,
						hsrpRecord.authentication))
				.from(hsrpRecord).leftJoin(QHsrp.hsrp).on(QHsrp.hsrp.id.eq(hsrpRecord.hsrpId)).leftJoin(QIPData.iPData)
				.on(QHsrp.hsrp.hsrpIp.eq(QIPData.iPData.id)).leftJoin(QInvLogicalInterface.invLogicalInterface)
				.on(QInvLogicalInterface.invLogicalInterface.id.eq(hsrpRecord.nepInterfaceId))
				.leftJoin(QSubInterface.subInterface)
				.on(QSubInterface.subInterface.nodeInterfaceId.eq(QInvLogicalInterface.invLogicalInterface.id))
				.where(predicate.and(QHsrp.hsrp.versionId.eq(getSelectedVersionId()))
						.and(QIPData.iPData.versionId.eq(getSelectedVersionId()))
						.and(QInvLogicalInterface.invLogicalInterface.versionId.eq(getSelectedVersionId())))
				.limit(pageable.getPageSize()).offset(pageable.getOffset()).fetch();

		List<HsrpRecordDto> hrsp_Subs = UcmdbServiceProvider.getInstance().getHsrpRecordService().getJPAQueryFactory()
				.select(Projections.constructor(HsrpRecordDto.class, QInvSubInterface.invSubInterface.objectId,
						/* nodeType, */QInvLogicalInterface.invLogicalInterface.interfaceName,
						QSubInterface.subInterface.index, QIPData.iPData.ipAddress, QIPData.iPData.mask,
						QIPData.iPData.gateway, hsrpRecord.hsrpGroup, hsrpRecord.hsrpPriority, hsrpRecord.vlanId,
						hsrpRecord.netStatus, hsrpRecord.hsrpType, hsrpRecord.track, hsrpRecord.reduction,
						hsrpRecord.authentication))
				.from(hsrpRecord).leftJoin(QHsrp.hsrp).on(QHsrp.hsrp.id.eq(hsrpRecord.hsrpId)).leftJoin(QIPData.iPData)
				.on(QHsrp.hsrp.hsrpIp.eq(QIPData.iPData.id)).leftJoin(QInvSubInterface.invSubInterface)
				.on(QInvSubInterface.invSubInterface.id.eq(hsrpRecord.nepInterfaceId))
				/*
				 * .leftJoin(QSubInterface.subInterface)
				 * .on(QSubInterface.subInterface.nodeInterfaceId.eq(QInvLogicalInterface.
				 * invLogicalInterface.id))
				 */
				.where(predicate.and(QHsrp.hsrp.versionId.eq(getSelectedVersionId()))
						.and(QIPData.iPData.versionId.eq(getSelectedVersionId()))
						.and(QInvSubInterface.invSubInterface.versionId.eq(getSelectedVersionId())))
				.limit(pageable.getPageSize()).offset(pageable.getOffset()).fetch();

		List<HsrpRecordDto> results = new ArrayList<>();
		results.addAll(hrsp_Node_Subs);
		results.addAll(hrsp_Logicals);
		results.addAll(hrsp_Subs);

		return results;
	}

	protected void setupGrid() {
		addColumn(HsrpRecordDto::getIpAddress, "ip_address_key", "IP address", QIPData.iPData.ipAddress);
		addColumn(HsrpRecordDto::getMask, "subnet_mask_key", "Subnet mask", QIPData.iPData.mask);
		addColumn(HsrpRecordDto::getGateway, "gateway_key", "Gateway", QIPData.iPData.gateway);
		addColumn(HsrpRecordDto::getNetStatus, "net_status_key", "Status", QHsrpRecord.hsrpRecord.netStatus);
		addColumn(HsrpRecordDto::getHsrpGroup, "hsrpGroup_key", "Group", QHsrpRecord.hsrpRecord.hsrpGroup);
		addColumn(HsrpRecordDto::getHsrpPriority, "hsrpPriority_key", "Priority", QHsrpRecord.hsrpRecord.hsrpPriority);
		addColumn(HsrpRecordDto::getVlanId, "vlanId_key", "S-VLAN", QHsrpRecord.hsrpRecord.vlanId);
		addColumn(HsrpRecordDto::getHsrpType, "hsrpType_key", "Protocol", QHsrpRecord.hsrpRecord.hsrpType);
		addColumn(HsrpRecordDto::getTrack, "track_key", "Track", QHsrpRecord.hsrpRecord.track);
		addColumn(HsrpRecordDto::getReduction, "reduction_key", "Reduction/Decrement",
				QHsrpRecord.hsrpRecord.reduction);
		addColumn(HsrpRecordDto::getAuthentication, "authentication_key", "Authentication",
				QHsrpRecord.hsrpRecord.authentication);

		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.REDUNDANCY_SHOW_REPORT);
	}
}
