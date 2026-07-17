package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOLTSubscriber;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvOLTSubscriber;
import com.nettom.ace.ucmdb.domain.service.view.InvOLTSubscriberService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.OLT_SUBSCRIBER, layout = InventoryLayout.class)
public class OLTSubscriberView extends GenericEntityCrudView<InvOLTSubscriber, String> {

	private static final long serialVersionUID = -3745916250237096206L;

	public OLTSubscriberView(InvOLTSubscriberService service) {
		super(QInvOLTSubscriber.invOLTSubscriber, service);

		StringPath versionId = QInvOLTSubscriber.invOLTSubscriber.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_OLT_SUBSCRIBER);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.OLT_SUBSCRIBER_SHOW_REPORT);
	}
}
