package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDdf;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvDdf;
import com.nettom.ace.ucmdb.domain.service.view.InvDdfService;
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

@Route(value = AppRouteConstant.DDF, layout = InventoryLayout.class)
public class DdfView extends GenericEntityCrudView<InvDdf, String> {

	private static final long serialVersionUID = -8020044362167647880L;

	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");

	public DdfView(InvDdfService service) {
		super(QInvDdf.invDdf, service);

		StringPath versionId = QInvDdf.invDdf.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_DDF);
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addLocaleDateColumn(InvDdf::getInsertdate, "insertdate", INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvDdf.invDdf.insertdate);
		addLocaleDateColumn(InvDdf::getChangedate, "changedate", CHANGE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvDdf.invDdf.changedate);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.DDF_SHOW_REPORT);
	}
}
