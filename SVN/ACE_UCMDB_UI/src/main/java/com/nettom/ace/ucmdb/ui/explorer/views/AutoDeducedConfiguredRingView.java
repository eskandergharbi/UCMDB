package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAutoDeducedConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvAutoDeducedConfiguredRing;
import com.nettom.ace.ucmdb.domain.service.view.InvAutoDeducedConfiguredRingService;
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

@Route(value = AppRouteConstant.AUTO_DEDUCED_CONFIGURED_RING, layout = InventoryLayout.class)
public class AutoDeducedConfiguredRingView extends GenericEntityCrudView<InvAutoDeducedConfiguredRing, String> {

	private static final long serialVersionUID = -3709922376748852752L;

	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");

	public AutoDeducedConfiguredRingView(InvAutoDeducedConfiguredRingService service) {
		super(QInvAutoDeducedConfiguredRing.invAutoDeducedConfiguredRing, service);

		StringPath versionId = QInvAutoDeducedConfiguredRing.invAutoDeducedConfiguredRing.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_AUTO_DEDUCED_CONFIGURED_RING);
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addLocaleDateColumn(InvAutoDeducedConfiguredRing::getInsertDate, "insertDate", INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvAutoDeducedConfiguredRing.invAutoDeducedConfiguredRing.insertDate);
		addLocaleDateColumn(InvAutoDeducedConfiguredRing::getChangeDate, "changeDate", CHANGE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(),
				QInvAutoDeducedConfiguredRing.invAutoDeducedConfiguredRing.changeDate);
		exportItem("EXPORT_AUTO_DEDUCED_CONFIGURED_RING");
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.AUTO_DEDUCED_CONFIGURED_RING_SHOW_REPORT);
	}
}
