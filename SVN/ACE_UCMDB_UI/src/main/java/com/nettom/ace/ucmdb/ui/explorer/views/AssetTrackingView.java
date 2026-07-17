package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.history.model.QAssetChangeLog;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dto.AssetTrackingDto;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.QAssetTrackingVw;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvBts;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ASSET_TRACKING, layout = InventoryLayout.class)
public class AssetTrackingView extends GenericView<AssetTrackingDto> {

	private static final long serialVersionUID = 1L;

	BooleanExpression predicate;
	PossibleNodeType nodeType;
	String nodeId;

	public AssetTrackingView() {

	}

	public AssetTrackingView(String assetId, PossibleNodeType nodeType) {
		this.nodeType = nodeType;
		this.nodeId = assetId;
		predicate = QAssetTrackingVw.assetTrackingVw.elementId.eq(assetId)
				.and(QAssetTrackingVw.assetTrackingVw.elementType.eq(nodeType.name()));
		StringPath versionId = QInvBts.invBts.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = predicate.and(versionId.eq(selectedVersion.getIdVersion()));
		exportItem(UcmdbActionConst.getAssetHistoryPermission(nodeType).get("export"));
	}

	@Override
	protected List<Expression<?>> getExpression() {
		return Arrays.asList(QAssetChangeLog.assetChangeLog.elementName, QAssetChangeLog.assetChangeLog.elementtype);
	}

	//to be checked later
	@Override
	public long count(Predicate... filters) {
		if (predicate != null) {
			filters = Arrays.copyOf(filters, filters.length + 1);
			filters[filters.length - 1] = predicate;
		}

		return UcmdbServiceProvider.getInstance().getChangeLogService().getJPAQueryFactory()
				.from(QAssetTrackingVw.assetTrackingVw)
				.where(QAssetTrackingVw.assetTrackingVw.versionId.eq(getSelectedVersionId()).and(predicate)
						.or(QAssetTrackingVw.assetTrackingVw.versionId.isNull())
						.and(QAssetTrackingVw.assetTrackingVw.elementType.eq(nodeType.name())).and(QAssetTrackingVw.assetTrackingVw.elementId.eq(nodeId)))
				.fetchCount();
	}

	@Override
	public List<AssetTrackingDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		if (predicate != null) {
			filters = Arrays.copyOf(filters, filters.length + 1);
			filters[filters.length - 1] = predicate;
		}
		List<AssetTrackingDto> assetTrackingDtos = UcmdbServiceProvider.getInstance().getChangeLogService()
				.getJPAQueryFactory()
				.select(Projections.constructor(AssetTrackingDto.class, QAssetTrackingVw.assetTrackingVw))
				.from(QAssetTrackingVw.assetTrackingVw)
				.where(QAssetTrackingVw.assetTrackingVw.versionId.eq(getSelectedVersionId()).and(predicate)
						.or(QAssetTrackingVw.assetTrackingVw.versionId.isNull())
						.and(QAssetTrackingVw.assetTrackingVw.elementType.eq(nodeType.name())).
								and(QAssetTrackingVw.assetTrackingVw.elementId.eq(nodeId)))
				.fetch().stream().distinct().collect(Collectors.toList());
		return assetTrackingDtos;
	}

	@Override
	protected void setupGrid() {
		addColumn(AssetTrackingDto::getAssetType, "elementType", "Element Type",
				QAssetTrackingVw.assetTrackingVw.elementType);
		addColumn(AssetTrackingDto::getName, "name", "Name", QAssetTrackingVw.assetTrackingVw.elementName);
		addColumn(AssetTrackingDto::getId, "elementId", "ID", QAssetTrackingVw.assetTrackingVw.elementName);
		addColumn(AssetTrackingDto::getSerialNumber, "serialNumber", "Serial Number",
				QAssetTrackingVw.assetTrackingVw.serialNumber);
		addColumn(AssetTrackingDto::getRfid, "rfid", "RFID", QAssetTrackingVw.assetTrackingVw.rfid);
		addColumn(AssetTrackingDto::getTag, "tag", "Tag", QAssetTrackingVw.assetTrackingVw.tag);
		addColumn(AssetTrackingDto::getSiteName, "siteName", "Site Name", QAssetTrackingVw.assetTrackingVw.siteName);
		addColumn(AssetTrackingDto::getSiteId, "siteId", "Site", QAssetTrackingVw.assetTrackingVw.siteId);
		addColumn(AssetTrackingDto::getChangeDate, "change_date", "Change Date",
				QAssetTrackingVw.assetTrackingVw.changeDate);
		addColumn(AssetTrackingDto::getNeStatus, "ne_status", "Status", QAssetTrackingVw.assetTrackingVw.actionType);

		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ASSET_TRACKING_SHOW_REPORT);
	}
}
