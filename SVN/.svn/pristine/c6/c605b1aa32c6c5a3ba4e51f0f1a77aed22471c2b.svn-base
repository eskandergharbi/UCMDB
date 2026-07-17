package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dto.ne.CustomNeDto;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.utils.CustomNeMappingUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CUSTOM_NE, layout = InventoryLayout.class)
public class CustomNeView extends GenericView<CustomNeDto> {

	private static final long serialVersionUID = 1L;

	public CustomNeView() {

	}

	@Override
	protected List<Expression<?>> getExpression() {
		QInvNetworkElement invNetworkElement = QInvNetworkElement.invNetworkElement;
		return Arrays.asList(invNetworkElement.nodeName, invNetworkElement.objectId, invNetworkElement.nodeType,
				invNetworkElement.netStatusName, invNetworkElement.typeName, invNetworkElement.manufacturer,
				invNetworkElement.siteName, invNetworkElement.siteObjectId);
	}

	@Override
	public long count(Predicate... filters) {

		return UcmdbServiceProvider.getInstance().getInvNetworkElementService().getJPAQueryFactory()
				.from(QInvNetworkElement.invNetworkElement).where(
						QInvNetworkElement.invNetworkElement.versionId.eq(getSelectedVersionId())
								.and(QInvNetworkElement.invNetworkElement.nodeType
										.in(toPossibleNodeType(CustomNeMappingUtils.getCustomNeTypeValues()))))
				.fetchCount();
	}

	private Collection<? extends PossibleNodeType> toPossibleNodeType(List<ElementType> customNeTypeValues) {
		return customNeTypeValues.stream().map(e -> e.toPossibleNodeType()).collect(Collectors.toList());
	}

	@Override
	public List<CustomNeDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		BooleanExpression predicate = QInvNetworkElement.invNetworkElement.versionId.eq(getSelectedVersionId());
		predicate = predicate.and(QInvNetworkElement.invNetworkElement.nodeType
				.in(toPossibleNodeType(CustomNeMappingUtils.getCustomNeTypeValues())));
		for (int i = 0; i < filters.length; i++) {
			predicate = predicate.and(filters[i]);
		}
		QInvNetworkElement networkElement = QInvNetworkElement.invNetworkElement;
		List<CustomNeDto> results = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
				.getJPAQueryFactory()
				.select(Projections.constructor(CustomNeDto.class, networkElement.id, networkElement.nodeName,
						networkElement.objectId, networkElement.nodeType, networkElement.siteName,
						networkElement.siteObjectId))
				.from(networkElement).where(predicate).limit(pageable.getPageSize()).offset(pageable.getOffset())
				.fetch();

		return results;
	}

	@Override
	protected void setupGrid() {
		addColumn(CustomNeDto::getName, "node_name", "Name", QInvNetworkElement.invNetworkElement.nodeName);
		addColumn(CustomNeDto::getNodeType, "node_type", "Node Type", QInvNetworkElement.invNetworkElement.nodeType);
		addColumn(CustomNeDto::getObjectId, "node_object_id", "Object Id",
				QInvNetworkElement.invNetworkElement.objectId);
		addColumn(CustomNeDto::getNetStatusName, "node_status", "Status",
				QInvNetworkElement.invNetworkElement.netStatusName);
		addColumn(CustomNeDto::getTypeName, "node__cat_type", "NE Catalog Type",
				QInvNetworkElement.invNetworkElement.typeName);
		addColumn(CustomNeDto::getNeCatalogTypeCategory, "node_type_cat", "NE Catalog Type Category",
				QInvNetworkElement.invNetworkElement.typeName);
		addColumn(CustomNeDto::getSiteObjectId, "node_site_id", "Site Id",
				QInvNetworkElement.invNetworkElement.siteObjectId);
		addColumn(CustomNeDto::getSiteName, "node_site_name", "Site Name",
				QInvNetworkElement.invNetworkElement.siteName);

		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CUSTOM_NE_SHOW_REPORT);
	}
}
