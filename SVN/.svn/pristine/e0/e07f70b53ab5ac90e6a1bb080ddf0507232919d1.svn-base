package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.DeviceIpManagementDto;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPData;
import com.nettom.ace.ucmdb.domain.model.view.logical.QInvLogicalInterface;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.csvimport.containers.DeviceManagementCsvImportContainer;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;


public class DeviceIpManagementView extends GenericView<DeviceIpManagementDto> {

	private static final long serialVersionUID = 1L;

	public DeviceIpManagementView() {
		addImportCsvButton();
	}

	@Override
	protected List<Expression<?>> getExpression() {
		QInvLogicalInterface invLogicalInterface = QInvLogicalInterface.invLogicalInterface;

		return Arrays.asList(invLogicalInterface.id, invLogicalInterface.nodeObjectId, invLogicalInterface.nodeType,
				invLogicalInterface.interfaceName, QIPData.iPData.ipAddress, QIPData.iPData.mask,
				QIPData.iPData.gateway, invLogicalInterface.vlanSetTrunk, invLogicalInterface.description,
				invLogicalInterface.adminStatus, invLogicalInterface.nodeState);
	}

	@Override
	public long count(Predicate... filters) {
		BooleanExpression predicate = QInvLogicalInterface.invLogicalInterface.versionId.eq(getSelectedVersionId());

		for (int i = 0; i < filters.length; i++)
			predicate = predicate.and(filters[i]);

		return (int) UcmdbServiceProvider.getInstance().getInvLogicalInterfaceService().getJPAQueryFactory()
				.from(QInvLogicalInterface.invLogicalInterface)
				.where(predicate.and(QInvLogicalInterface.invLogicalInterface.isDeviceManagement.eq(true)))
				.fetchCount();
	}

	@Override
	public List<DeviceIpManagementDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		BooleanExpression predicate = QInvLogicalInterface.invLogicalInterface.versionId.eq(getSelectedVersionId());

		for (int i = 0; i < filters.length; i++)
			predicate = predicate.and(filters[i]);

		QInvLogicalInterface invLogicalInterface = QInvLogicalInterface.invLogicalInterface;

		List<DeviceIpManagementDto> results = UcmdbServiceProvider.getInstance().getInvLogicalInterfaceService()
				.getJPAQueryFactory()
				.select(Projections.constructor(DeviceIpManagementDto.class, invLogicalInterface.id,
						invLogicalInterface.nodeObjectId, invLogicalInterface.nodeType,
						invLogicalInterface.interfaceName, QIPData.iPData.ipAddress, QIPData.iPData.mask,
						QIPData.iPData.gateway, invLogicalInterface.vlanSetTrunk, invLogicalInterface.description,
						invLogicalInterface.adminStatus, invLogicalInterface.nodeState))
				.from(invLogicalInterface).leftJoin(QIPData.iPData)
				.on(QIPData.iPData.id.eq(invLogicalInterface.ipDataId))
				.where(predicate.and(QInvLogicalInterface.invLogicalInterface.isDeviceManagement.eq(true)))
				.limit(pageable.getPageSize()).offset(pageable.getOffset()).fetch();

		return results;
	}

	@Override
	protected void setupGrid() {
		addColumn(DeviceIpManagementDto::getNodeObjectId, "Object_id_key", "Object Id",
				QInvLogicalInterface.invLogicalInterface.nodeObjectId);
		addColumn(DeviceIpManagementDto::getNodeType, "Node_Type_key", "Node Type",
				QInvLogicalInterface.invLogicalInterface.nodeType);
		addColumn(DeviceIpManagementDto::getInterfaceName, "Node_Name_Key", "Node Name",
				QInvLogicalInterface.invLogicalInterface.interfaceName);
		addColumn(DeviceIpManagementDto::getIpAddress, "ip_address_key", "IP address", QIPData.iPData.ipAddress);
		addColumn(DeviceIpManagementDto::getMask, "mask_key", "Subnet Mask", QIPData.iPData.mask);
		addColumn(DeviceIpManagementDto::getGateway, "gateway_key", "Gateway", QIPData.iPData.gateway);
		addColumn(DeviceIpManagementDto::getVlanSetTrunk, "vlan_set_trunk_key", "VLan",
				QInvLogicalInterface.invLogicalInterface.vlanSetTrunk);
		addColumn(DeviceIpManagementDto::getDescription, "description_key", "Description",
				QInvLogicalInterface.invLogicalInterface.description);
		addColumn(DeviceIpManagementDto::getAdminStatus, "admin_status_key", "Admin Status",
				QInvLogicalInterface.invLogicalInterface.adminStatus);
		addColumn(DeviceIpManagementDto::getNodeState, "node_state_key", "Line State",
				QInvLogicalInterface.invLogicalInterface.nodeState);

		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DEVICE_MANAGEMENT_SHOW_REPORT);
	}
	
	
	protected Button addImportCsvButton() {
		Button importCsv = new Button("Import");
		importCsv.addClickListener(event -> UcmdbUIUtils.navigate(DeviceManagementCsvImportContainer.class));
		addToolbarButton(importCsv);

		if (importPermission != null) {
			if (!SecurityUtils.isAccessGranted(importPermission))
				importCsv.setEnabled(false);
			else
				importCsv.setEnabled(true);
		}

		return importCsv;
	}

}
