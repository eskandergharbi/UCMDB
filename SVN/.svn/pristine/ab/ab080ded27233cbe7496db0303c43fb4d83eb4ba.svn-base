package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvConfiguredRing;
import com.nettom.ace.ucmdb.domain.service.view.InvConfiguredRingService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ConfiguredRingCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;

public class ConfiguredRingView extends GenericEntityCrudView<InvConfiguredRing, String> {

	private static final long serialVersionUID = 3106465490464306007L;

	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");

	public ConfiguredRingView(InvConfiguredRingService service) {
		super(QInvConfiguredRing.invConfiguredRing, service);

		StringPath versionId = QInvConfiguredRing.invConfiguredRing.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_CONFIGURED_RING);
		addButtons();
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addLocaleDateColumn(InvConfiguredRing::getInsertdate, "insertdate", INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvConfiguredRing.invConfiguredRing.insertdate);
		addLocaleDateColumn(InvConfiguredRing::getChangedate, "changedate", CHANGE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvConfiguredRing.invConfiguredRing.changedate);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CONFIGURED_RING_SHOW_REPORT);
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(ConfiguredRingCsvImportContainer.class);
		super.addButtons();
	}
}
