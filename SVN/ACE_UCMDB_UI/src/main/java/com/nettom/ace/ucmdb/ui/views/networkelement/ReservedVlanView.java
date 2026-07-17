package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dto.reversedvlan.ReservedVlanDto;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.view.QInvZone;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.vlan.QReservedVlan;
import com.nettom.ace.ucmdb.domain.model.vlan.QVlan;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ReservedVlanCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RESERVED_VLAN, layout = InventoryLayout.class)
public class ReservedVlanView extends GenericView<ReservedVlanDto> {

	private static final long serialVersionUID = 1L;
	private InvNetworkElement nodeElement;
	private PossibleNodeType nodeType;
	public ReservedVlanView() {
	}

	public ReservedVlanView(String elementObjectId, PossibleNodeType nodeType) {
		this.nodeType = nodeType;
		this.nodeElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService().findByObjectIdAndNodeType(elementObjectId, nodeType, getSelectedVersionId());
		addButtons();
	}

	public ReservedVlanView(String elementObjectId) {
		addButtons();
	}
	
	@Override
	protected List<Expression<?>> getExpression() {
		QReservedVlan reservedVlan = QReservedVlan.reservedVlan;
		return Arrays.asList(reservedVlan.id, reservedVlan.description, reservedVlan.requester,
				reservedVlan.assingnedBy, reservedVlan.date, reservedVlan.nodeType);
	}

	@Override
	public long count(Predicate... filters) {
		QReservedVlan reservedVlan = QReservedVlan.reservedVlan;
		BooleanExpression predicate = reservedVlan.versionId.eq(getSelectedVersionId())
				.and(reservedVlan.nodeType.eq(nodeType))
				.and(reservedVlan.nodeId.eq(nodeElement.getId()));

		if (filters != null && filters.length > 0) {
			for (Predicate f : filters) {
				predicate = predicate.and(f);
			}
		}

		return UcmdbServiceProvider.getInstance().getReservedVlanService().getJPAQueryFactory()
				.select(reservedVlan.count()).from(reservedVlan).where(predicate).fetchOne();
	}


	@Override
	public List<ReservedVlanDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {

	    QReservedVlan reservedVlan = QReservedVlan.reservedVlan;

	    BooleanExpression predicate =
	        reservedVlan.versionId.eq(getSelectedVersionId())
	        .and(reservedVlan.nodeType.eq(nodeType))
	        .and(reservedVlan.nodeId.eq(nodeElement.getId()));

	    List<ReservedVlanDto> results =
	        UcmdbServiceProvider.getInstance()
	            .getReservedVlanService()
	            .getJPAQueryFactory()
	            .select(Projections.constructor(
	                ReservedVlanDto.class,
	                reservedVlan.id,
	                QVlan.vlan.vlanTag,
	                reservedVlan.description,
	                reservedVlan.requester,
	                reservedVlan.assingnedBy,
	                reservedVlan.date,
	                reservedVlan.nodeType,
	                QInvZone.invZone.name,
	                QSite.site.name,
	                reservedVlan.versionId
	            ))
	            .from(reservedVlan)
	            .leftJoin(QVlan.vlan).on(QVlan.vlan.id.eq(reservedVlan.vlan))
	            .leftJoin(QSite.site).on(QSite.site.id.eq(reservedVlan.site))
	            .leftJoin(QInvZone.invZone).on(QInvZone.invZone.id.eq(QSite.site.zoneId))
	            .where(predicate)
	            .limit(pageable.getPageSize())
	            .offset(pageable.getOffset())
	            .fetch();

	    return results;
	}


	protected void setupGrid() {
		addColumn(ReservedVlanDto::getVlanTag, "vlan_tag", "Vlan Tag", QVlan.vlan.vlanTag);
		addColumn(ReservedVlanDto::getDescription, "description_Key", "Description",
				QReservedVlan.reservedVlan.description);
		addColumn(ReservedVlanDto::getAssingnedBy, "assignedByKey", "Assigned By",
				QReservedVlan.reservedVlan.assingnedBy);
		addColumn(ReservedVlanDto::getDate, "date_key", "Date", QReservedVlan.reservedVlan.date);
		addColumn(ReservedVlanDto::getNodeType, "node_type_key", "Node Type", QReservedVlan.reservedVlan.nodeType);
		addColumn(ReservedVlanDto::getZone, "zone_tag", "Zone", QInvZone.invZone.name);
		addColumn(ReservedVlanDto::getSite, "site_tag", "Site", QSite.site.name);

		super.setupGrid();
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.RESERVED_VALN_REPORT);
	}
	
	protected void addButtons() {
		Button importCsv = new Button("Import");
		importCsv.addClickListener(event -> UcmdbUIUtils.navigate(ReservedVlanCsvImportContainer.class));
		addToolbarButton(importCsv);
	}
}
