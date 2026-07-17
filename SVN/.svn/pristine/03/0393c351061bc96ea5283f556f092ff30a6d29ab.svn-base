package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvCoreElement;
import com.nettom.ace.ucmdb.domain.service.view.InvCoreElementService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CoreElementCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class CoreElementView extends GenericEntityCrudView<InvCoreElement, String> {

	private static final long serialVersionUID = 2974757956806909916L;

	private InvCoreElementService invCoreElementService;

	protected static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	protected static final String PROVISIONED_DATE = getTranslation("ucmdb.view.nodeb.provisioned.date.report");
	public static final String NEW_CORE_ELEMENT = getTranslation("ucmdb.page.tab.create.core.element");

	public CoreElementView(InvCoreElementService service) {
		super(QInvCoreElement.invCoreElement, service, PossibleNodeType.COREELEMENT,UcmdbServices.getInstance().getCoreElementLayerService());
		this.invCoreElementService = service;

		StringPath versionId = QInvCoreElement.invCoreElement.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_CORE_ELEMENT);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_CORE_ELEMENT);
		newBtn.setId("ADD_CORE_ELEMENT");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_CORE_ELEMENT))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_CORE_ELEMENT_GENERAL, param);
		});
		
		addImportCsvButton(CoreElementCsvImportContainer.class);
		addToolbarButton(newBtn);
		
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("inv/core-element/" + element.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), AppRouteConstant.INV_CORE_ELEMENT);
		}, (element) -> {
			delete(element);
		});
		super.setupGrid();
		addLocaleDateColumn(InvCoreElement::getInsertdate, "insertdate", INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvCoreElement.invCoreElement.insertdate);
		addLocaleDateColumn(InvCoreElement::getChangedate, "changedate", CHANGE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvCoreElement.invCoreElement.changedate);
		addLocaleDateColumn(InvCoreElement::getProvisionedDate, "provisionedDate", PROVISIONED_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvCoreElement.invCoreElement.provisionedDate);
	}

	private void delete(InvCoreElement invCoreElement) {
		try {
			this.invCoreElementService.delete(invCoreElement);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CORE_ELEMENT_SHOW_REPORT);
	}
}
