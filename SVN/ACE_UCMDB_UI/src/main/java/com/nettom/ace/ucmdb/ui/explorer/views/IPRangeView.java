package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIPRange;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvIPRange;
import com.nettom.ace.ucmdb.domain.service.view.InvIPRangeService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.IP_RANGE, layout = InventoryLayout.class)
public class IPRangeView extends GenericEntityCrudView<InvIPRange, String> {

	private static final long serialVersionUID = 814315296825017122L;

	public IPRangeView(InvIPRangeService invIPRangeService) {
		super(QInvIPRange.invIPRange, invIPRangeService);

		StringPath versionId = QInvIPRange.invIPRange.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_IP_RANGE);
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addColumn(InvIPRange::getFromIp, "fromIp", "From IP", QInvIPRange.invIPRange.fromIp);
		addColumn(InvIPRange::getToIp, "toIp", "To IP", QInvIPRange.invIPRange.toIp);
		addColumn(InvIPRange::getMask, "mask", "Mask", QInvIPRange.invIPRange.mask);
		addColumn(InvIPRange::getRangeStatus, "rangeStatus", "Status", QInvIPRange.invIPRange.rangeStatus);
		addColumn(InvIPRange::getDescription, "description", "Description", QInvIPRange.invIPRange.description);
		addColumn(InvIPRange::getRequester, "requester", "Requester", QInvIPRange.invIPRange.requester);
		addColumn(InvIPRange::getAssignedBy, "assignedBy", "Assigned By", QInvIPRange.invIPRange.assignedBy);
		addColumn(InvIPRange::getZoneName, "zoneName", "Zone", QInvIPRange.invIPRange.zoneName);
		addColumn(InvIPRange::getSiteName, "siteName", "Site", QInvIPRange.invIPRange.siteName);
		addLocaleDateColumn(InvIPRange::getIpRangeDate, "ipDate", "Date", UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvIPRange.invIPRange.ipRangeDate);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_RANGE_SHOW_REPORT);
	}
}
