package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPVRFRecords;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvIPVRFRecords;
import com.nettom.ace.ucmdb.domain.service.view.InvIPVRFRecordsService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.IP_VRF_RECORDS, layout = InventoryLayout.class)
public class IPVRFRecordsView extends GenericEntityCrudView<InvIPVRFRecords, String> {

	private static final long serialVersionUID = 7522422038619427073L;

	public IPVRFRecordsView(InvIPVRFRecordsService service) {
		super(QInvIPVRFRecords.invIPVRFRecords, service);

		StringPath versionId = QInvIPVRFRecords.invIPVRFRecords.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_IP_VRF_RECORDS);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_VRF_RECORDS_SHOW_REPORT);
	}
}
